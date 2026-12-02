/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ddf;

import org.apache.poi.ddf.AbstractEscherOptRecord;
import org.apache.poi.ddf.EscherProperty;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.Internal;

public class EscherOptRecord
extends AbstractEscherOptRecord {
    public static final String RECORD_DESCRIPTION = "msofbtOPT";
    public static final short RECORD_ID = -4085;

    public short getInstance() {
        this.setInstance((short)this.properties.size());
        return super.getInstance();
    }

    @Internal
    public short getOptions() {
        this.getInstance();
        this.getVersion();
        return super.getOptions();
    }

    public String getRecordName() {
        return "Opt";
    }

    public short getVersion() {
        this.setVersion((short)3);
        return super.getVersion();
    }

    public void setVersion(short value) {
        if (value != 3) {
            throw new IllegalArgumentException("msofbtOPT can have only '0x3' version");
        }
        super.setVersion(value);
    }

    public String toXml(String tab) {
        StringBuilder builder = new StringBuilder();
        builder.append(tab).append(this.formatXmlRecordHeader(this.getClass().getSimpleName(), HexDump.toHex(this.getRecordId()), HexDump.toHex(this.getVersion()), HexDump.toHex(this.getInstance())));
        for (EscherProperty property : this.getEscherProperties()) {
            builder.append(property.toXml(tab + "\t"));
        }
        builder.append(tab).append("</").append(this.getClass().getSimpleName()).append(">\n");
        return builder.toString();
    }
}

