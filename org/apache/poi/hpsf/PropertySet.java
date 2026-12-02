/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.hpsf;

import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.hpsf.ClassID;
import org.apache.poi.hpsf.HPSFRuntimeException;
import org.apache.poi.hpsf.MarkUnsupportedException;
import org.apache.poi.hpsf.MissingSectionException;
import org.apache.poi.hpsf.NoPropertySetStreamException;
import org.apache.poi.hpsf.NoSingleSectionException;
import org.apache.poi.hpsf.Property;
import org.apache.poi.hpsf.Section;
import org.apache.poi.hpsf.Util;
import org.apache.poi.hpsf.wellknown.SectionIDMap;
import org.apache.poi.util.LittleEndian;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class PropertySet {
    static final byte[] BYTE_ORDER_ASSERTION = new byte[]{-2, -1};
    protected int byteOrder;
    static final byte[] FORMAT_ASSERTION = new byte[]{0, 0};
    protected int format;
    protected int osVersion;
    public static final int OS_WIN16 = 0;
    public static final int OS_MACINTOSH = 1;
    public static final int OS_WIN32 = 2;
    protected ClassID classID;
    protected List<Section> sections;

    public int getByteOrder() {
        return this.byteOrder;
    }

    public int getFormat() {
        return this.format;
    }

    public int getOSVersion() {
        return this.osVersion;
    }

    public ClassID getClassID() {
        return this.classID;
    }

    public int getSectionCount() {
        return this.sections.size();
    }

    public List<Section> getSections() {
        return this.sections;
    }

    protected PropertySet() {
    }

    public PropertySet(InputStream stream) throws NoPropertySetStreamException, MarkUnsupportedException, IOException, UnsupportedEncodingException {
        if (!PropertySet.isPropertySetStream(stream)) {
            throw new NoPropertySetStreamException();
        }
        int avail = stream.available();
        byte[] buffer = new byte[avail];
        stream.read(buffer, 0, buffer.length);
        this.init(buffer, 0, buffer.length);
    }

    public PropertySet(byte[] stream, int offset, int length) throws NoPropertySetStreamException, UnsupportedEncodingException {
        if (!PropertySet.isPropertySetStream(stream, offset, length)) {
            throw new NoPropertySetStreamException();
        }
        this.init(stream, offset, length);
    }

    public PropertySet(byte[] stream) throws NoPropertySetStreamException, UnsupportedEncodingException {
        this(stream, 0, stream.length);
    }

    public static boolean isPropertySetStream(InputStream stream) throws MarkUnsupportedException, IOException {
        int BUFFER_SIZE = 50;
        if (!stream.markSupported()) {
            throw new MarkUnsupportedException(stream.getClass().getName());
        }
        stream.mark(50);
        byte[] buffer = new byte[50];
        int bytes = stream.read(buffer, 0, Math.min(buffer.length, stream.available()));
        boolean isPropertySetStream = PropertySet.isPropertySetStream(buffer, 0, bytes);
        stream.reset();
        return isPropertySetStream;
    }

    public static boolean isPropertySetStream(byte[] src, int offset, int length) {
        int o = offset;
        int byteOrder = LittleEndian.getUShort(src, o);
        o += 2;
        byte[] temp = new byte[2];
        LittleEndian.putShort(temp, 0, (short)byteOrder);
        if (!Util.equal(temp, BYTE_ORDER_ASSERTION)) {
            return false;
        }
        int format = LittleEndian.getUShort(src, o);
        o += 2;
        temp = new byte[2];
        LittleEndian.putShort(temp, 0, (short)format);
        if (!Util.equal(temp, FORMAT_ASSERTION)) {
            return false;
        }
        o += 4;
        long sectionCount = LittleEndian.getUInt(src, o += 16);
        o += 4;
        return sectionCount >= 0L;
    }

    private void init(byte[] src, int offset, int length) throws UnsupportedEncodingException {
        int o = offset;
        this.byteOrder = LittleEndian.getUShort(src, o);
        this.format = LittleEndian.getUShort(src, o += 2);
        this.osVersion = (int)LittleEndian.getUInt(src, o += 2);
        this.classID = new ClassID(src, o += 4);
        int sectionCount = LittleEndian.getInt(src, o += 16);
        o += 4;
        if (sectionCount < 0) {
            throw new HPSFRuntimeException("Section count " + sectionCount + " is negative.");
        }
        this.sections = new ArrayList<Section>(sectionCount);
        for (int i = 0; i < sectionCount; ++i) {
            Section s = new Section(src, o);
            o += 20;
            this.sections.add(s);
        }
    }

    public boolean isSummaryInformation() {
        if (this.sections.size() <= 0) {
            return false;
        }
        return Util.equal(this.sections.get(0).getFormatID().getBytes(), SectionIDMap.SUMMARY_INFORMATION_ID);
    }

    public boolean isDocumentSummaryInformation() {
        if (this.sections.size() <= 0) {
            return false;
        }
        return Util.equal(this.sections.get(0).getFormatID().getBytes(), SectionIDMap.DOCUMENT_SUMMARY_INFORMATION_ID[0]);
    }

    public Property[] getProperties() throws NoSingleSectionException {
        return this.getFirstSection().getProperties();
    }

    protected Object getProperty(int id) throws NoSingleSectionException {
        return this.getFirstSection().getProperty(id);
    }

    protected boolean getPropertyBooleanValue(int id) throws NoSingleSectionException {
        return this.getFirstSection().getPropertyBooleanValue(id);
    }

    protected int getPropertyIntValue(int id) throws NoSingleSectionException {
        return this.getFirstSection().getPropertyIntValue(id);
    }

    public boolean wasNull() throws NoSingleSectionException {
        return this.getFirstSection().wasNull();
    }

    public Section getFirstSection() {
        if (this.getSectionCount() < 1) {
            throw new MissingSectionException("Property set does not contain any sections.");
        }
        return this.sections.get(0);
    }

    public Section getSingleSection() {
        int sectionCount = this.getSectionCount();
        if (sectionCount != 1) {
            throw new NoSingleSectionException("Property set contains " + sectionCount + " sections.");
        }
        return this.sections.get(0);
    }

    public boolean equals(Object o) {
        if (o == null || !(o instanceof PropertySet)) {
            return false;
        }
        PropertySet ps = (PropertySet)o;
        int byteOrder1 = ps.getByteOrder();
        int byteOrder2 = this.getByteOrder();
        ClassID classID1 = ps.getClassID();
        ClassID classID2 = this.getClassID();
        int format1 = ps.getFormat();
        int format2 = this.getFormat();
        int osVersion1 = ps.getOSVersion();
        int osVersion2 = this.getOSVersion();
        int sectionCount1 = ps.getSectionCount();
        int sectionCount2 = this.getSectionCount();
        if (byteOrder1 != byteOrder2 || !classID1.equals(classID2) || format1 != format2 || osVersion1 != osVersion2 || sectionCount1 != sectionCount2) {
            return false;
        }
        return Util.equals(this.getSections(), ps.getSections());
    }

    public int hashCode() {
        throw new UnsupportedOperationException("FIXME: Not yet implemented.");
    }

    public String toString() {
        StringBuffer b = new StringBuffer();
        int sectionCount = this.getSectionCount();
        b.append(this.getClass().getName());
        b.append('[');
        b.append("byteOrder: ");
        b.append(this.getByteOrder());
        b.append(", classID: ");
        b.append(this.getClassID());
        b.append(", format: ");
        b.append(this.getFormat());
        b.append(", OSVersion: ");
        b.append(this.getOSVersion());
        b.append(", sectionCount: ");
        b.append(sectionCount);
        b.append(", sections: [\n");
        for (Section section : this.getSections()) {
            b.append(section);
        }
        b.append(']');
        b.append(']');
        return b.toString();
    }
}

