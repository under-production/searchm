/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.jetty;

import java.io.IOException;
import org.mortbay.component.LifeCycle;
import org.mortbay.io.Buffers;
import org.mortbay.io.EndPoint;
import org.mortbay.jetty.Request;
import org.mortbay.jetty.Server;
import org.mortbay.util.ajax.Continuation;

public interface Connector
extends LifeCycle,
Buffers {
    public String getName();

    public void open() throws IOException;

    public void close() throws IOException;

    public void setServer(Server var1);

    public Server getServer();

    public int getHeaderBufferSize();

    public void setHeaderBufferSize(int var1);

    public int getRequestBufferSize();

    public void setRequestBufferSize(int var1);

    public int getResponseBufferSize();

    public void setResponseBufferSize(int var1);

    public int getIntegralPort();

    public String getIntegralScheme();

    public boolean isIntegral(Request var1);

    public int getConfidentialPort();

    public String getConfidentialScheme();

    public boolean isConfidential(Request var1);

    public void customize(EndPoint var1, Request var2) throws IOException;

    public void persist(EndPoint var1) throws IOException;

    public Continuation newContinuation();

    public String getHost();

    public void setHost(String var1);

    public void setPort(int var1);

    public int getPort();

    public int getLocalPort();

    public int getMaxIdleTime();

    public void setMaxIdleTime(int var1);

    public int getLowResourceMaxIdleTime();

    public void setLowResourceMaxIdleTime(int var1);

    public Object getConnection();

    public boolean getResolveNames();

    public int getRequests();

    public long getConnectionsDurationMin();

    public long getConnectionsDurationTotal();

    public int getConnectionsOpenMin();

    public int getConnectionsRequestsMin();

    public int getConnections();

    public int getConnectionsOpen();

    public int getConnectionsOpenMax();

    public long getConnectionsDurationAve();

    public long getConnectionsDurationMax();

    public int getConnectionsRequestsAve();

    public int getConnectionsRequestsMax();

    public void statsReset();

    public void setStatsOn(boolean var1);

    public boolean getStatsOn();

    public long getStatsOnMs();
}

