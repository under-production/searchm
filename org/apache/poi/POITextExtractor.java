/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi;

import org.apache.poi.POIDocument;

public abstract class POITextExtractor {
    protected POIDocument document;

    public POITextExtractor(POIDocument document) {
        this.document = document;
    }

    protected POITextExtractor(POITextExtractor otherExtractor) {
        this.document = otherExtractor.document;
    }

    public abstract String getText();

    public abstract POITextExtractor getMetadataTextExtractor();
}

