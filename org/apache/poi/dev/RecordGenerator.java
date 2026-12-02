/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.dev;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Properties;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class RecordGenerator {
    public static void main(String[] args) throws Exception {
        Class.forName("org.apache.poi.generator.FieldIterator");
        if (args.length != 4) {
            System.out.println("Usage:");
            System.out.println("  java org.apache.poi.hssf.util.RecordGenerator RECORD_DEFINTIONS RECORD_STYLES DEST_SRC_PATH TEST_SRC_PATH");
        } else {
            RecordGenerator.generateRecords(args[0], args[1], args[2], args[3]);
        }
    }

    private static void generateRecords(String defintionsDir, String recordStyleDir, String destSrcPathDir, String testSrcPathDir) throws Exception {
        File definitionsFile = new File(defintionsDir);
        for (int i = 0; i < definitionsFile.listFiles().length; ++i) {
            File file = definitionsFile.listFiles()[i];
            if (!file.isFile() || !file.getName().endsWith("_record.xml") && !file.getName().endsWith("_type.xml")) continue;
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(file);
            Element record = document.getDocumentElement();
            String extendstg = record.getElementsByTagName("extends").item(0).getFirstChild().getNodeValue();
            String suffix = record.getElementsByTagName("suffix").item(0).getFirstChild().getNodeValue();
            String recordName = record.getAttributes().getNamedItem("name").getNodeValue();
            String packageName = record.getAttributes().getNamedItem("package").getNodeValue();
            packageName = packageName.replace('.', '/');
            String destinationPath = destSrcPathDir + "/" + packageName;
            File destinationPathFile = new File(destinationPath);
            destinationPathFile.mkdirs();
            String destinationFilepath = destinationPath + "/" + recordName + suffix + ".java";
            RecordGenerator.transform(file, new File(destinationFilepath), new File(recordStyleDir + "/" + extendstg.toLowerCase() + ".xsl"));
            System.out.println("Generated " + suffix + ": " + destinationFilepath);
            destinationPath = testSrcPathDir + "/" + packageName;
            destinationPathFile = new File(destinationPath);
            destinationPathFile.mkdirs();
            destinationFilepath = destinationPath + "/Test" + recordName + suffix + ".java";
            if (!new File(destinationFilepath).exists()) {
                String temp = recordStyleDir + "/" + extendstg.toLowerCase() + "_test.xsl";
                RecordGenerator.transform(file, new File(destinationFilepath), new File(temp));
                System.out.println("Generated test: " + destinationFilepath);
                continue;
            }
            System.out.println("Skipped test generation: " + destinationFilepath);
        }
    }

    private static void transform(File in, File out, File xslt) throws FileNotFoundException, TransformerException {
        Transformer t;
        FileReader r = new FileReader(xslt);
        StreamSource ss = new StreamSource(r);
        TransformerFactory tf = TransformerFactory.newInstance();
        try {
            t = tf.newTransformer(ss);
        }
        catch (TransformerException ex) {
            System.err.println("Error compiling XSL style sheet " + xslt);
            throw ex;
        }
        Properties p = new Properties();
        p.setProperty("method", "text");
        t.setOutputProperties(p);
        StreamResult result = new StreamResult(out);
        t.transform(new StreamSource(in), result);
    }
}

