/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.hssf.model;

import java.util.Iterator;
import java.util.List;
import org.apache.poi.ddf.EscherOptRecord;
import org.apache.poi.ddf.EscherProperty;
import org.apache.poi.ddf.EscherSimpleProperty;
import org.apache.poi.hssf.model.TextboxShape;
import org.apache.poi.hssf.record.CommonObjectDataSubRecord;
import org.apache.poi.hssf.record.NoteRecord;
import org.apache.poi.hssf.record.NoteStructureSubRecord;
import org.apache.poi.hssf.record.ObjRecord;
import org.apache.poi.hssf.record.SubRecord;
import org.apache.poi.hssf.usermodel.HSSFComment;
import org.apache.poi.hssf.usermodel.HSSFShape;

@Deprecated
public final class CommentShape
extends TextboxShape {
    private NoteRecord _note;

    public CommentShape(HSSFComment hssfShape, int shapeId) {
        super(hssfShape, shapeId);
        this._note = this.createNoteRecord(hssfShape, shapeId);
        ObjRecord obj = this.getObjRecord();
        List<SubRecord> records = obj.getSubRecords();
        int cmoIdx = 0;
        for (int i = 0; i < records.size(); ++i) {
            SubRecord r = records.get(i);
            if (!(r instanceof CommonObjectDataSubRecord)) continue;
            CommonObjectDataSubRecord cmo = (CommonObjectDataSubRecord)r;
            cmo.setAutofill(false);
            cmoIdx = i;
        }
        NoteStructureSubRecord u = new NoteStructureSubRecord();
        obj.addSubRecord(cmoIdx + 1, u);
    }

    private NoteRecord createNoteRecord(HSSFComment shape, int shapeId) {
        NoteRecord note = new NoteRecord();
        note.setColumn(shape.getColumn());
        note.setRow(shape.getRow());
        note.setFlags(shape.isVisible() ? (short)2 : 0);
        note.setShapeId(shapeId);
        note.setAuthor(shape.getAuthor() == null ? "" : shape.getAuthor());
        return note;
    }

    protected int addStandardOptions(HSSFShape shape, EscherOptRecord opt) {
        super.addStandardOptions(shape, opt);
        List<EscherProperty> props = opt.getEscherProperties();
        Iterator<EscherProperty> iterator2 = props.iterator();
        while (iterator2.hasNext()) {
            EscherProperty prop = iterator2.next();
            switch (prop.getId()) {
                case 129: 
                case 130: 
                case 131: 
                case 132: 
                case 387: 
                case 448: 
                case 959: {
                    iterator2.remove();
                }
            }
        }
        HSSFComment comment = (HSSFComment)shape;
        opt.addEscherProperty(new EscherSimpleProperty(959, comment.isVisible() ? 655360 : 655362));
        opt.addEscherProperty(new EscherSimpleProperty(575, 196611));
        opt.addEscherProperty(new EscherSimpleProperty(513, 0));
        opt.sortProperties();
        return opt.getEscherProperties().size();
    }

    public NoteRecord getNoteRecord() {
        return this._note;
    }

    int getCmoObjectId(int shapeId) {
        return shapeId;
    }
}

