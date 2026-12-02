/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.poifs.crypt;

import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.poifs.crypt.AgileDecryptor;
import org.apache.poi.poifs.crypt.EcmaDecryptor;
import org.apache.poi.poifs.crypt.EncryptionInfo;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import org.apache.poi.poifs.filesystem.NPOIFSFileSystem;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.util.LittleEndian;

public abstract class Decryptor {
    public static final String DEFAULT_PASSWORD = "VelvetSweatshop";

    public abstract InputStream getDataStream(DirectoryNode var1) throws IOException, GeneralSecurityException;

    public abstract boolean verifyPassword(String var1) throws GeneralSecurityException;

    public abstract long getLength();

    public static Decryptor getInstance(EncryptionInfo info) {
        int major = info.getVersionMajor();
        int minor = info.getVersionMinor();
        if (major == 4 && minor == 4) {
            return new AgileDecryptor(info);
        }
        if (minor == 2 && (major == 3 || major == 4)) {
            return new EcmaDecryptor(info);
        }
        throw new EncryptedDocumentException("Unsupported version");
    }

    public InputStream getDataStream(NPOIFSFileSystem fs) throws IOException, GeneralSecurityException {
        return this.getDataStream(fs.getRoot());
    }

    public InputStream getDataStream(POIFSFileSystem fs) throws IOException, GeneralSecurityException {
        return this.getDataStream(fs.getRoot());
    }

    protected static int getBlockSize(int algorithm) {
        switch (algorithm) {
            case 26126: {
                return 16;
            }
            case 26127: {
                return 24;
            }
            case 26128: {
                return 32;
            }
        }
        throw new EncryptedDocumentException("Unknown block size");
    }

    protected byte[] hashPassword(EncryptionInfo info, String password) throws NoSuchAlgorithmException {
        byte[] bytes;
        MessageDigest sha1 = MessageDigest.getInstance("SHA-1");
        try {
            bytes = password.getBytes("UTF-16LE");
        }
        catch (UnsupportedEncodingException e) {
            throw new EncryptedDocumentException("UTF16 not supported");
        }
        sha1.update(info.getVerifier().getSalt());
        byte[] hash = sha1.digest(bytes);
        byte[] iterator2 = new byte[4];
        for (int i = 0; i < info.getVerifier().getSpinCount(); ++i) {
            sha1.reset();
            LittleEndian.putInt(iterator2, 0, i);
            sha1.update(iterator2);
            hash = sha1.digest(hash);
        }
        return hash;
    }
}

