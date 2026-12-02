/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.xslf.model;

import org.apache.poi.xslf.model.ParagraphPropertyFetcher;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextCharacterProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextParagraphProperties;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public abstract class CharacterPropertyFetcher<T>
extends ParagraphPropertyFetcher<T> {
    public boolean isFetchingFromMaster = false;

    public CharacterPropertyFetcher(int level) {
        super(level);
    }

    @Override
    public boolean fetch(CTTextParagraphProperties props) {
        if (props.isSetDefRPr()) {
            return this.fetch(props.getDefRPr());
        }
        return false;
    }

    public abstract boolean fetch(CTTextCharacterProperties var1);
}

