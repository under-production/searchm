/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.jetty.security;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.security.Key;
import java.security.KeyStore;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Enumeration;

public class PKCS12Import {
    public static void main(String[] args) throws Exception {
        if (args.length < 1) {
            System.err.println("usage: java PKCS12Import {pkcs12file} [newjksfile]");
            System.exit(1);
        }
        File fileIn = new File(args[0]);
        File fileOut = args.length > 1 ? new File(args[1]) : new File("newstore.jks");
        if (!fileIn.canRead()) {
            System.err.println("Unable to access input keystore: " + fileIn.getPath());
            System.exit(2);
        }
        if (fileOut.exists() && !fileOut.canWrite()) {
            System.err.println("Output file is not writable: " + fileOut.getPath());
            System.exit(2);
        }
        KeyStore kspkcs12 = KeyStore.getInstance("pkcs12");
        KeyStore ksjks = KeyStore.getInstance("jks");
        System.out.print("Enter input keystore passphrase: ");
        char[] inphrase = PKCS12Import.readPassphrase();
        System.out.print("Enter output keystore passphrase: ");
        char[] outphrase = PKCS12Import.readPassphrase();
        kspkcs12.load(new FileInputStream(fileIn), inphrase);
        ksjks.load(fileOut.exists() ? new FileInputStream(fileOut) : null, outphrase);
        Enumeration<String> eAliases = kspkcs12.aliases();
        int n = 0;
        while (eAliases.hasMoreElements()) {
            String strAlias = eAliases.nextElement();
            System.err.println("Alias " + n++ + ": " + strAlias);
            if (!kspkcs12.isKeyEntry(strAlias)) continue;
            System.err.println("Adding key for alias " + strAlias);
            Key key = kspkcs12.getKey(strAlias, inphrase);
            Certificate[] chain = kspkcs12.getCertificateChain(strAlias);
            ksjks.setKeyEntry(strAlias, key, outphrase, chain);
        }
        FileOutputStream out = new FileOutputStream(fileOut);
        ksjks.store(out, outphrase);
        ((OutputStream)out).close();
    }

    static void dumpChain(Certificate[] chain) {
        for (int i = 0; i < chain.length; ++i) {
            Certificate cert = chain[i];
            if (!(cert instanceof X509Certificate)) continue;
            X509Certificate x509 = (X509Certificate)chain[i];
            System.err.println("subject: " + x509.getSubjectDN());
            System.err.println("issuer: " + x509.getIssuerDN());
        }
    }

    static char[] readPassphrase() throws IOException {
        InputStreamReader in = new InputStreamReader(System.in);
        char[] cbuf = new char[256];
        int i = 0;
        block4: while (i < cbuf.length) {
            char c = (char)in.read();
            switch (c) {
                case '\r': {
                    break block4;
                }
                case '\n': {
                    break block4;
                }
                default: {
                    cbuf[i++] = c;
                    continue block4;
                }
            }
        }
        char[] phrase = new char[i];
        System.arraycopy(cbuf, 0, phrase, 0, i);
        return phrase;
    }
}

