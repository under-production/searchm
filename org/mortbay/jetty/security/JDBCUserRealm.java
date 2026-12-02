/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.jetty.security;

import java.io.IOException;
import java.security.Principal;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;
import org.mortbay.jetty.Request;
import org.mortbay.jetty.security.HashUserRealm;
import org.mortbay.jetty.security.UserRealm;
import org.mortbay.log.Log;
import org.mortbay.util.Loader;

public class JDBCUserRealm
extends HashUserRealm
implements UserRealm {
    private String _jdbcDriver;
    private String _url;
    private String _userName;
    private String _password;
    private String _userTable;
    private String _userTableKey;
    private String _userTableUserField;
    private String _userTablePasswordField;
    private String _roleTable;
    private String _roleTableKey;
    private String _roleTableRoleField;
    private String _userRoleTable;
    private String _userRoleTableUserKey;
    private String _userRoleTableRoleKey;
    private int _cacheTime;
    private long _lastHashPurge;
    private Connection _con;
    private String _userSql;
    private String _roleSql;

    public JDBCUserRealm() {
    }

    public JDBCUserRealm(String name) {
        super(name);
    }

    public JDBCUserRealm(String name, String config) throws IOException, ClassNotFoundException, InstantiationException, IllegalAccessException {
        super(name);
        this.setConfig(config);
        Loader.loadClass(this.getClass(), this._jdbcDriver).newInstance();
    }

    protected void loadConfig() throws IOException {
        Properties properties2 = new Properties();
        properties2.load(this.getConfigResource().getInputStream());
        this._jdbcDriver = properties2.getProperty("jdbcdriver");
        this._url = properties2.getProperty("url");
        this._userName = properties2.getProperty("username");
        this._password = properties2.getProperty("password");
        this._userTable = properties2.getProperty("usertable");
        this._userTableKey = properties2.getProperty("usertablekey");
        this._userTableUserField = properties2.getProperty("usertableuserfield");
        this._userTablePasswordField = properties2.getProperty("usertablepasswordfield");
        this._roleTable = properties2.getProperty("roletable");
        this._roleTableKey = properties2.getProperty("roletablekey");
        this._roleTableRoleField = properties2.getProperty("roletablerolefield");
        this._userRoleTable = properties2.getProperty("userroletable");
        this._userRoleTableUserKey = properties2.getProperty("userroletableuserkey");
        this._userRoleTableRoleKey = properties2.getProperty("userroletablerolekey");
        String cachetime = properties2.getProperty("cachetime");
        int n = this._cacheTime = cachetime != null ? new Integer(cachetime) : 30;
        if ((this._jdbcDriver == null || this._jdbcDriver.equals("") || this._url == null || this._url.equals("") || this._userName == null || this._userName.equals("") || this._password == null || this._cacheTime < 0) && Log.isDebugEnabled()) {
            Log.debug("UserRealm " + this.getName() + " has not been properly configured");
        }
        this._cacheTime *= 1000;
        this._lastHashPurge = 0L;
        this._userSql = "select " + this._userTableKey + "," + this._userTablePasswordField + " from " + this._userTable + " where " + this._userTableUserField + " = ?";
        this._roleSql = "select r." + this._roleTableRoleField + " from " + this._roleTable + " r, " + this._userRoleTable + " u where u." + this._userRoleTableUserKey + " = ?" + " and r." + this._roleTableKey + " = u." + this._userRoleTableRoleKey;
    }

    public void logout(Principal user) {
    }

    public void connectDatabase() {
        try {
            Class.forName(this._jdbcDriver);
            this._con = DriverManager.getConnection(this._url, this._userName, this._password);
        }
        catch (SQLException e) {
            Log.warn("UserRealm " + this.getName() + " could not connect to database; will try later", e);
        }
        catch (ClassNotFoundException e) {
            Log.warn("UserRealm " + this.getName() + " could not connect to database; will try later", e);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public Principal authenticate(String username, Object credentials, Request request) {
        JDBCUserRealm jDBCUserRealm = this;
        synchronized (jDBCUserRealm) {
            Principal user;
            long now = System.currentTimeMillis();
            if (now - this._lastHashPurge > (long)this._cacheTime || this._cacheTime == 0) {
                this._users.clear();
                this._roles.clear();
                this._lastHashPurge = now;
                this.closeConnection();
            }
            if ((user = super.getPrincipal(username)) == null) {
                this.loadUser(username);
                user = super.getPrincipal(username);
            }
        }
        return super.authenticate(username, credentials, request);
    }

    public synchronized boolean isUserInRole(Principal user, String roleName) {
        if (super.getPrincipal(user.getName()) == null) {
            this.loadUser(user.getName());
        }
        return super.isUserInRole(user, roleName);
    }

    private void loadUser(String username) {
        try {
            if (null == this._con) {
                this.connectDatabase();
            }
            if (null == this._con) {
                throw new SQLException("Can't connect to database");
            }
            PreparedStatement stat = this._con.prepareStatement(this._userSql);
            stat.setObject(1, username);
            ResultSet rs = stat.executeQuery();
            if (rs.next()) {
                int key = rs.getInt(this._userTableKey);
                this.put(username, rs.getString(this._userTablePasswordField));
                stat.close();
                stat = this._con.prepareStatement(this._roleSql);
                stat.setInt(1, key);
                rs = stat.executeQuery();
                while (rs.next()) {
                    this.addUserToRole(username, rs.getString(this._roleTableRoleField));
                }
                stat.close();
            }
        }
        catch (SQLException e) {
            Log.warn("UserRealm " + this.getName() + " could not load user information from database", e);
            this.closeConnection();
        }
    }

    private void closeConnection() {
        if (this._con != null) {
            if (Log.isDebugEnabled()) {
                Log.debug("Closing db connection for JDBCUserRealm");
            }
            try {
                this._con.close();
            }
            catch (Exception e) {
                Log.ignore(e);
            }
        }
        this._con = null;
    }
}

