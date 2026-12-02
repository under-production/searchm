/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.hssf.extractor;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.POIDocument;
import org.apache.poi.POIOLE2TextExtractor;
import org.apache.poi.hpsf.DocumentSummaryInformation;
import org.apache.poi.hpsf.SummaryInformation;
import org.apache.poi.hssf.eventusermodel.FormatTrackingHSSFListener;
import org.apache.poi.hssf.eventusermodel.HSSFEventFactory;
import org.apache.poi.hssf.eventusermodel.HSSFListener;
import org.apache.poi.hssf.eventusermodel.HSSFRequest;
import org.apache.poi.hssf.model.HSSFFormulaParser;
import org.apache.poi.hssf.record.BOFRecord;
import org.apache.poi.hssf.record.BoundSheetRecord;
import org.apache.poi.hssf.record.FormulaRecord;
import org.apache.poi.hssf.record.LabelRecord;
import org.apache.poi.hssf.record.LabelSSTRecord;
import org.apache.poi.hssf.record.NoteRecord;
import org.apache.poi.hssf.record.NumberRecord;
import org.apache.poi.hssf.record.Record;
import org.apache.poi.hssf.record.SSTRecord;
import org.apache.poi.hssf.record.StringRecord;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;

public class EventBasedExcelExtractor
extends POIOLE2TextExtractor {
    private DirectoryNode _dir;
    boolean _includeSheetNames = true;
    boolean _formulasNotResults = false;

    @Deprecated
    public EventBasedExcelExtractor(DirectoryNode dir, POIFSFileSystem fs) {
        this(dir);
    }

    public EventBasedExcelExtractor(DirectoryNode dir) {
        super((POIDocument)null);
        this._dir = dir;
    }

    public EventBasedExcelExtractor(POIFSFileSystem fs) {
        this(fs.getRoot());
    }

    public POIFSFileSystem getFileSystem() {
        return this._dir.getFileSystem();
    }

    public DocumentSummaryInformation getDocSummaryInformation() {
        throw new IllegalStateException("Metadata extraction not supported in streaming mode, please use ExcelExtractor");
    }

    public SummaryInformation getSummaryInformation() {
        throw new IllegalStateException("Metadata extraction not supported in streaming mode, please use ExcelExtractor");
    }

    public void setIncludeSheetNames(boolean includeSheetNames) {
        this._includeSheetNames = includeSheetNames;
    }

    public void setFormulasNotResults(boolean formulasNotResults) {
        this._formulasNotResults = formulasNotResults;
    }

    public String getText() {
        String text = null;
        try {
            TextListener tl = this.triggerExtraction();
            text = tl._text.toString();
            if (!text.endsWith("\n")) {
                text = text + "\n";
            }
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
        return text;
    }

    private TextListener triggerExtraction() throws IOException {
        FormatTrackingHSSFListener ft;
        TextListener tl = new TextListener();
        tl._ft = ft = new FormatTrackingHSSFListener(tl);
        HSSFEventFactory factory = new HSSFEventFactory();
        HSSFRequest request = new HSSFRequest();
        request.addListenerForAllRecords(ft);
        factory.processWorkbookEvents(request, this._dir);
        return tl;
    }

    private class TextListener
    implements HSSFListener {
        FormatTrackingHSSFListener _ft;
        private SSTRecord sstRecord;
        private final List<String> sheetNames;
        final StringBuffer _text = new StringBuffer();
        private int sheetNum = -1;
        private int rowNum;
        private boolean outputNextStringValue = false;
        private int nextRow = -1;

        public TextListener() {
            this.sheetNames = new ArrayList<String>();
        }

        public void processRecord(Record record) {
            String thisText = null;
            int thisRow = -1;
            switch (record.getSid()) {
                case 133: {
                    BoundSheetRecord sr = (BoundSheetRecord)record;
                    this.sheetNames.add(sr.getSheetname());
                    break;
                }
                case 2057: {
                    BOFRecord bof = (BOFRecord)record;
                    if (bof.getType() != 16) break;
                    ++this.sheetNum;
                    this.rowNum = -1;
                    if (!EventBasedExcelExtractor.this._includeSheetNames) break;
                    if (this._text.length() > 0) {
                        this._text.append("\n");
                    }
                    this._text.append(this.sheetNames.get(this.sheetNum));
                    break;
                }
                case 252: {
                    this.sstRecord = (SSTRecord)record;
                    break;
                }
                case 6: {
                    FormulaRecord frec = (FormulaRecord)record;
                    thisRow = frec.getRow();
                    if (EventBasedExcelExtractor.this._formulasNotResults) {
                        thisText = HSSFFormulaParser.toFormulaString(null, frec.getParsedExpression());
                        break;
                    }
                    if (frec.hasCachedResultString()) {
                        this.outputNextStringValue = true;
                        this.nextRow = frec.getRow();
                        break;
                    }
                    thisText = this._ft.formatNumberDateCell(frec);
                    break;
                }
                case 519: {
                    if (!this.outputNextStringValue) break;
                    StringRecord srec = (StringRecord)record;
                    thisText = srec.getString();
                    thisRow = this.nextRow;
                    this.outputNextStringValue = false;
                    break;
                }
                case 516: {
                    LabelRecord lrec = (LabelRecord)record;
                    thisRow = lrec.getRow();
                    thisText = lrec.getValue();
                    break;
                }
                case 253: {
                    LabelSSTRecord lsrec = (LabelSSTRecord)record;
                    thisRow = lsrec.getRow();
                    if (this.sstRecord == null) {
                        throw new IllegalStateException("No SST record found");
                    }
                    thisText = this.sstRecord.getString(lsrec.getSSTIndex()).toString();
                    break;
                }
                case 28: {
                    NoteRecord nrec = (NoteRecord)record;
                    thisRow = nrec.getRow();
                    break;
                }
                case 515: {
                    NumberRecord numrec = (NumberRecord)record;
                    thisRow = numrec.getRow();
                    thisText = this._ft.formatNumberDateCell(numrec);
                    break;
                }
            }
            if (thisText != null) {
                if (thisRow != this.rowNum) {
                    this.rowNum = thisRow;
                    if (this._text.length() > 0) {
                        this._text.append("\n");
                    }
                } else {
                    this._text.append("\t");
                }
                this._text.append(thisText);
            }
        }
    }
}

