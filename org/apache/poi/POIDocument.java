/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import org.apache.poi.hpsf.DocumentSummaryInformation;
import org.apache.poi.hpsf.HPSFException;
import org.apache.poi.hpsf.MutablePropertySet;
import org.apache.poi.hpsf.PropertySet;
import org.apache.poi.hpsf.PropertySetFactory;
import org.apache.poi.hpsf.SummaryInformation;
import org.apache.poi.hpsf.WritingNotSupportedException;
import org.apache.poi.poifs.filesystem.DirectoryEntry;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import org.apache.poi.poifs.filesystem.DocumentInputStream;
import org.apache.poi.poifs.filesystem.Entry;
import org.apache.poi.poifs.filesystem.EntryUtils;
import org.apache.poi.poifs.filesystem.NPOIFSFileSystem;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.util.Internal;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public abstract class POIDocument {
    private SummaryInformation sInf;
    private DocumentSummaryInformation dsInf;
    protected DirectoryNode directory;
    private static final POILogger logger = POILogFactory.getLogger(POIDocument.class);
    private boolean initialized = false;

    protected POIDocument(DirectoryNode dir) {
        this.directory = dir;
    }

    @Deprecated
    protected POIDocument(DirectoryNode dir, POIFSFileSystem fs) {
        this.directory = dir;
    }

    protected POIDocument(POIFSFileSystem fs) {
        this(fs.getRoot());
    }

    protected POIDocument(NPOIFSFileSystem fs) {
        this(fs.getRoot());
    }

    public DocumentSummaryInformation getDocumentSummaryInformation() {
        if (!this.initialized) {
            this.readProperties();
        }
        return this.dsInf;
    }

    public SummaryInformation getSummaryInformation() {
        if (!this.initialized) {
            this.readProperties();
        }
        return this.sInf;
    }

    public void createInformationProperties() {
        if (!this.initialized) {
            this.readProperties();
        }
        if (this.sInf == null) {
            this.sInf = PropertySetFactory.newSummaryInformation();
        }
        if (this.dsInf == null) {
            this.dsInf = PropertySetFactory.newDocumentSummaryInformation();
        }
    }

    protected void readProperties() {
        PropertySet ps = this.getPropertySet("\u0005DocumentSummaryInformation");
        if (ps != null && ps instanceof DocumentSummaryInformation) {
            this.dsInf = (DocumentSummaryInformation)ps;
        } else if (ps != null) {
            logger.log(5, (Object)"DocumentSummaryInformation property set came back with wrong class - ", ps.getClass());
        }
        ps = this.getPropertySet("\u0005SummaryInformation");
        if (ps instanceof SummaryInformation) {
            this.sInf = (SummaryInformation)ps;
        } else if (ps != null) {
            logger.log(5, (Object)"SummaryInformation property set came back with wrong class - ", ps.getClass());
        }
        this.initialized = true;
    }

    protected PropertySet getPropertySet(String setName) {
        DocumentInputStream dis;
        if (this.directory == null || !this.directory.hasEntry(setName)) {
            return null;
        }
        try {
            dis = this.directory.createDocumentInputStream(this.directory.getEntry(setName));
        }
        catch (IOException ie) {
            logger.log(5, "Error getting property set with name " + setName + "\n" + ie);
            return null;
        }
        try {
            PropertySet set = PropertySetFactory.create(dis);
            return set;
        }
        catch (IOException ie) {
            logger.log(5, "Error creating property set with name " + setName + "\n" + ie);
        }
        catch (HPSFException he) {
            logger.log(5, "Error creating property set with name " + setName + "\n" + he);
        }
        return null;
    }

    protected void writeProperties(POIFSFileSystem outFS) throws IOException {
        this.writeProperties(outFS, null);
    }

    protected void writeProperties(POIFSFileSystem outFS, List<String> writtenEntries) throws IOException {
        DocumentSummaryInformation dsi;
        SummaryInformation si = this.getSummaryInformation();
        if (si != null) {
            this.writePropertySet("\u0005SummaryInformation", si, outFS);
            if (writtenEntries != null) {
                writtenEntries.add("\u0005SummaryInformation");
            }
        }
        if ((dsi = this.getDocumentSummaryInformation()) != null) {
            this.writePropertySet("\u0005DocumentSummaryInformation", dsi, outFS);
            if (writtenEntries != null) {
                writtenEntries.add("\u0005DocumentSummaryInformation");
            }
        }
    }

    protected void writePropertySet(String name, PropertySet set, POIFSFileSystem outFS) throws IOException {
        try {
            MutablePropertySet mSet = new MutablePropertySet(set);
            ByteArrayOutputStream bOut = new ByteArrayOutputStream();
            mSet.write(bOut);
            byte[] data2 = bOut.toByteArray();
            ByteArrayInputStream bIn = new ByteArrayInputStream(data2);
            outFS.createDocument(bIn, name);
            logger.log(3, "Wrote property set " + name + " of size " + data2.length);
        }
        catch (WritingNotSupportedException wnse) {
            logger.log(7, "Couldn't write property set with name " + name + " as not supported by HPSF yet");
        }
    }

    public abstract void write(OutputStream var1) throws IOException;

    @Deprecated
    protected void copyNodes(POIFSFileSystem source, POIFSFileSystem target, List<String> excepts) throws IOException {
        EntryUtils.copyNodes(source, target, excepts);
    }

    @Deprecated
    protected void copyNodes(DirectoryNode sourceRoot, DirectoryNode targetRoot, List<String> excepts) throws IOException {
        EntryUtils.copyNodes(sourceRoot, targetRoot, excepts);
    }

    @Internal
    @Deprecated
    protected void copyNodeRecursively(Entry entry, DirectoryEntry target) throws IOException {
        EntryUtils.copyNodeRecursively(entry, target);
    }
}

