/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.ss.usermodel;

import org.apache.poi.ss.usermodel.ClientAnchor;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.Hyperlink;
import org.apache.poi.ss.usermodel.RichTextString;

public interface CreationHelper {
    public RichTextString createRichTextString(String var1);

    public DataFormat createDataFormat();

    public Hyperlink createHyperlink(int var1);

    public FormulaEvaluator createFormulaEvaluator();

    public ClientAnchor createClientAnchor();
}

