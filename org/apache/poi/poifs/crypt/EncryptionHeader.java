/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.poifs.crypt;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import javax.xml.parsers.DocumentBuilderFactory;
import org.apache.commons.codec.binary.Base64;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.poifs.filesystem.DocumentInputStream;
import org.w3c.dom.NamedNodeMap;

public class EncryptionHeader {
    public static final int ALGORITHM_RC4 = 26625;
    public static final int ALGORITHM_AES_128 = 26126;
    public static final int ALGORITHM_AES_192 = 26127;
    public static final int ALGORITHM_AES_256 = 26128;
    public static final int HASH_SHA1 = 32772;
    public static final int PROVIDER_RC4 = 1;
    public static final int PROVIDER_AES = 24;
    public static final int MODE_ECB = 1;
    public static final int MODE_CBC = 2;
    public static final int MODE_CFB = 3;
    private final int flags;
    private final int sizeExtra;
    private final int algorithm;
    private final int hashAlgorithm;
    private final int keySize;
    private final int providerType;
    private final int cipherMode;
    private final byte[] keySalt;
    private final String cspName;

    public EncryptionHeader(DocumentInputStream is) throws IOException {
        char c;
        this.flags = is.readInt();
        this.sizeExtra = is.readInt();
        this.algorithm = is.readInt();
        this.hashAlgorithm = is.readInt();
        this.keySize = is.readInt();
        this.providerType = is.readInt();
        is.readLong();
        StringBuilder builder = new StringBuilder();
        while ((c = (char)is.readShort()) != '\u0000') {
            builder.append(c);
        }
        this.cspName = builder.toString();
        this.cipherMode = 1;
        this.keySalt = null;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public EncryptionHeader(String descriptor2) throws IOException {
        NamedNodeMap keyData;
        try {
            ByteArrayInputStream is = new ByteArrayInputStream(descriptor2.getBytes());
            keyData = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(is).getElementsByTagName("keyData").item(0).getAttributes();
        }
        catch (Exception e) {
            throw new EncryptedDocumentException("Unable to parse keyData");
        }
        this.keySize = Integer.parseInt(keyData.getNamedItem("keyBits").getNodeValue());
        this.flags = 0;
        this.sizeExtra = 0;
        this.cspName = null;
        int blockSize = Integer.parseInt(keyData.getNamedItem("blockSize").getNodeValue());
        String cipher = keyData.getNamedItem("cipherAlgorithm").getNodeValue();
        if (!"AES".equals(cipher)) throw new EncryptedDocumentException("Unsupported cipher");
        this.providerType = 24;
        if (blockSize == 16) {
            this.algorithm = 26126;
        } else if (blockSize == 24) {
            this.algorithm = 26127;
        } else {
            if (blockSize != 32) throw new EncryptedDocumentException("Unsupported key length");
            this.algorithm = 26128;
        }
        String chaining = keyData.getNamedItem("cipherChaining").getNodeValue();
        if ("ChainingModeCBC".equals(chaining)) {
            this.cipherMode = 2;
        } else {
            if (!"ChainingModeCFB".equals(chaining)) throw new EncryptedDocumentException("Unsupported chaining mode");
            this.cipherMode = 3;
        }
        String hashAlg = keyData.getNamedItem("hashAlgorithm").getNodeValue();
        int hashSize = Integer.parseInt(keyData.getNamedItem("hashSize").getNodeValue());
        if (!"SHA1".equals(hashAlg) || hashSize != 20) {
            throw new EncryptedDocumentException("Unsupported hash algorithm");
        }
        this.hashAlgorithm = 32772;
        String salt = keyData.getNamedItem("saltValue").getNodeValue();
        int saltLength = Integer.parseInt(keyData.getNamedItem("saltSize").getNodeValue());
        this.keySalt = Base64.decodeBase64(salt.getBytes());
        if (this.keySalt.length == saltLength) return;
        throw new EncryptedDocumentException("Invalid salt length");
    }

    public int getCipherMode() {
        return this.cipherMode;
    }

    public int getFlags() {
        return this.flags;
    }

    public int getSizeExtra() {
        return this.sizeExtra;
    }

    public int getAlgorithm() {
        return this.algorithm;
    }

    public int getHashAlgorithm() {
        return this.hashAlgorithm;
    }

    public int getKeySize() {
        return this.keySize;
    }

    public byte[] getKeySalt() {
        return this.keySalt;
    }

    public int getProviderType() {
        return this.providerType;
    }

    public String getCspName() {
        return this.cspName;
    }
}

