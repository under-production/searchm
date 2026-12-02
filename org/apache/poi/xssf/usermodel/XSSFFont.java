/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.xssf.usermodel;

import org.apache.poi.POIXMLException;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.FontCharset;
import org.apache.poi.ss.usermodel.FontFamily;
import org.apache.poi.ss.usermodel.FontScheme;
import org.apache.poi.ss.usermodel.FontUnderline;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.util.Internal;
import org.apache.poi.xssf.model.StylesTable;
import org.apache.poi.xssf.model.ThemesTable;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTBooleanProperty;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTColor;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFont;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFontName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFontScheme;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFontSize;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTIntProperty;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTUnderlineProperty;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTVerticalAlignFontProperty;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STFontScheme;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STUnderlineValues;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STVerticalAlignRun;

public class XSSFFont
implements Font {
    public static final String DEFAULT_FONT_NAME = "Calibri";
    public static final short DEFAULT_FONT_SIZE = 11;
    public static final short DEFAULT_FONT_COLOR = IndexedColors.BLACK.getIndex();
    private ThemesTable _themes;
    private CTFont _ctFont;
    private short _index;

    public XSSFFont(CTFont font) {
        this._ctFont = font;
        this._index = 0;
    }

    public XSSFFont(CTFont font, int index) {
        this._ctFont = font;
        this._index = (short)index;
    }

    protected XSSFFont() {
        this._ctFont = CTFont.Factory.newInstance();
        this.setFontName(DEFAULT_FONT_NAME);
        this.setFontHeight(11.0);
    }

    @Internal
    public CTFont getCTFont() {
        return this._ctFont;
    }

    public boolean getBold() {
        CTBooleanProperty bold = this._ctFont.sizeOfBArray() == 0 ? null : this._ctFont.getBArray(0);
        return bold != null && bold.getVal();
    }

    public int getCharSet() {
        CTIntProperty charset = this._ctFont.sizeOfCharsetArray() == 0 ? null : this._ctFont.getCharsetArray(0);
        int val = charset == null ? FontCharset.ANSI.getValue() : FontCharset.valueOf(charset.getVal()).getValue();
        return val;
    }

    public short getColor() {
        CTColor color;
        CTColor cTColor = color = this._ctFont.sizeOfColorArray() == 0 ? null : this._ctFont.getColorArray(0);
        if (color == null) {
            return IndexedColors.BLACK.getIndex();
        }
        long index = color.getIndexed();
        if (index == (long)DEFAULT_FONT_COLOR) {
            return IndexedColors.BLACK.getIndex();
        }
        if (index == (long)IndexedColors.RED.getIndex()) {
            return IndexedColors.RED.getIndex();
        }
        return (short)index;
    }

    public XSSFColor getXSSFColor() {
        CTColor ctColor;
        CTColor cTColor = ctColor = this._ctFont.sizeOfColorArray() == 0 ? null : this._ctFont.getColorArray(0);
        if (ctColor != null) {
            XSSFColor color = new XSSFColor(ctColor);
            if (this._themes != null) {
                this._themes.inheritFromThemeAsRequired(color);
            }
            return color;
        }
        return null;
    }

    public short getThemeColor() {
        CTColor color = this._ctFont.sizeOfColorArray() == 0 ? null : this._ctFont.getColorArray(0);
        long index = color == null ? 0L : color.getTheme();
        return (short)index;
    }

    public short getFontHeight() {
        CTFontSize size;
        CTFontSize cTFontSize = size = this._ctFont.sizeOfSzArray() == 0 ? null : this._ctFont.getSzArray(0);
        if (size != null) {
            double fontHeight = size.getVal();
            return (short)(fontHeight * 20.0);
        }
        return 220;
    }

    public short getFontHeightInPoints() {
        return (short)(this.getFontHeight() / 20);
    }

    public String getFontName() {
        CTFontName name = this._ctFont.sizeOfNameArray() == 0 ? null : this._ctFont.getNameArray(0);
        return name == null ? DEFAULT_FONT_NAME : name.getVal();
    }

    public boolean getItalic() {
        CTBooleanProperty italic = this._ctFont.sizeOfIArray() == 0 ? null : this._ctFont.getIArray(0);
        return italic != null && italic.getVal();
    }

    public boolean getStrikeout() {
        CTBooleanProperty strike = this._ctFont.sizeOfStrikeArray() == 0 ? null : this._ctFont.getStrikeArray(0);
        return strike != null && strike.getVal();
    }

    public short getTypeOffset() {
        CTVerticalAlignFontProperty vAlign;
        CTVerticalAlignFontProperty cTVerticalAlignFontProperty = vAlign = this._ctFont.sizeOfVertAlignArray() == 0 ? null : this._ctFont.getVertAlignArray(0);
        if (vAlign == null) {
            return 0;
        }
        int val = vAlign.getVal().intValue();
        switch (val) {
            case 1: {
                return 0;
            }
            case 3: {
                return 2;
            }
            case 2: {
                return 1;
            }
        }
        throw new POIXMLException("Wrong offset value " + val);
    }

    public byte getUnderline() {
        CTUnderlineProperty underline;
        CTUnderlineProperty cTUnderlineProperty = underline = this._ctFont.sizeOfUArray() == 0 ? null : this._ctFont.getUArray(0);
        if (underline != null) {
            FontUnderline val = FontUnderline.valueOf(underline.getVal().intValue());
            return val.getByteValue();
        }
        return 0;
    }

    public void setBold(boolean bold) {
        if (bold) {
            CTBooleanProperty ctBold = this._ctFont.sizeOfBArray() == 0 ? this._ctFont.addNewB() : this._ctFont.getBArray(0);
            ctBold.setVal(bold);
        } else {
            this._ctFont.setBArray(null);
        }
    }

    public void setBoldweight(short boldweight) {
        this.setBold(boldweight == 700);
    }

    public short getBoldweight() {
        return this.getBold() ? (short)700 : 400;
    }

    public void setCharSet(byte charset) {
        int cs = charset;
        if (cs < 0) {
            cs += 256;
        }
        this.setCharSet(cs);
    }

    public void setCharSet(int charset) {
        FontCharset fontCharset = FontCharset.valueOf(charset);
        if (fontCharset == null) {
            throw new POIXMLException("Attention: an attempt to set a type of unknow charset and charset");
        }
        this.setCharSet(fontCharset);
    }

    public void setCharSet(FontCharset charSet) {
        CTIntProperty charsetProperty = this._ctFont.sizeOfCharsetArray() == 0 ? this._ctFont.addNewCharset() : this._ctFont.getCharsetArray(0);
        charsetProperty.setVal(charSet.getValue());
    }

    public void setColor(short color) {
        CTColor ctColor = this._ctFont.sizeOfColorArray() == 0 ? this._ctFont.addNewColor() : this._ctFont.getColorArray(0);
        switch (color) {
            case 32767: {
                ctColor.setIndexed(DEFAULT_FONT_COLOR);
                break;
            }
            case 10: {
                ctColor.setIndexed(IndexedColors.RED.getIndex());
                break;
            }
            default: {
                ctColor.setIndexed(color);
            }
        }
    }

    public void setColor(XSSFColor color) {
        if (color == null) {
            this._ctFont.setColorArray(null);
        } else {
            CTColor ctColor = this._ctFont.sizeOfColorArray() == 0 ? this._ctFont.addNewColor() : this._ctFont.getColorArray(0);
            ctColor.setRgb(color.getRgb());
        }
    }

    public void setFontHeight(short height) {
        this.setFontHeight((double)height / 20.0);
    }

    public void setFontHeight(double height) {
        CTFontSize fontSize = this._ctFont.sizeOfSzArray() == 0 ? this._ctFont.addNewSz() : this._ctFont.getSzArray(0);
        fontSize.setVal(height);
    }

    public void setFontHeightInPoints(short height) {
        this.setFontHeight((double)height);
    }

    public void setThemeColor(short theme) {
        CTColor ctColor = this._ctFont.sizeOfColorArray() == 0 ? this._ctFont.addNewColor() : this._ctFont.getColorArray(0);
        ctColor.setTheme(theme);
    }

    public void setFontName(String name) {
        CTFontName fontName = this._ctFont.sizeOfNameArray() == 0 ? this._ctFont.addNewName() : this._ctFont.getNameArray(0);
        fontName.setVal(name == null ? DEFAULT_FONT_NAME : name);
    }

    public void setItalic(boolean italic) {
        if (italic) {
            CTBooleanProperty bool = this._ctFont.sizeOfIArray() == 0 ? this._ctFont.addNewI() : this._ctFont.getIArray(0);
            bool.setVal(italic);
        } else {
            this._ctFont.setIArray(null);
        }
    }

    public void setStrikeout(boolean strikeout) {
        if (!strikeout) {
            this._ctFont.setStrikeArray(null);
        } else {
            CTBooleanProperty strike = this._ctFont.sizeOfStrikeArray() == 0 ? this._ctFont.addNewStrike() : this._ctFont.getStrikeArray(0);
            strike.setVal(strikeout);
        }
    }

    public void setTypeOffset(short offset) {
        if (offset == 0) {
            this._ctFont.setVertAlignArray(null);
        } else {
            CTVerticalAlignFontProperty offsetProperty = this._ctFont.sizeOfVertAlignArray() == 0 ? this._ctFont.addNewVertAlign() : this._ctFont.getVertAlignArray(0);
            switch (offset) {
                case 0: {
                    offsetProperty.setVal(STVerticalAlignRun.BASELINE);
                    break;
                }
                case 2: {
                    offsetProperty.setVal(STVerticalAlignRun.SUBSCRIPT);
                    break;
                }
                case 1: {
                    offsetProperty.setVal(STVerticalAlignRun.SUPERSCRIPT);
                }
            }
        }
    }

    public void setUnderline(byte underline) {
        this.setUnderline(FontUnderline.valueOf(underline));
    }

    public void setUnderline(FontUnderline underline) {
        if (underline == FontUnderline.NONE && this._ctFont.sizeOfUArray() > 0) {
            this._ctFont.setUArray(null);
        } else {
            CTUnderlineProperty ctUnderline = this._ctFont.sizeOfUArray() == 0 ? this._ctFont.addNewU() : this._ctFont.getUArray(0);
            STUnderlineValues.Enum val = STUnderlineValues.Enum.forInt(underline.getValue());
            ctUnderline.setVal(val);
        }
    }

    public String toString() {
        return this._ctFont.toString();
    }

    public long registerTo(StylesTable styles) {
        short idx;
        this._themes = styles.getTheme();
        this._index = idx = (short)styles.putFont(this, true);
        return idx;
    }

    public void setThemesTable(ThemesTable themes) {
        this._themes = themes;
    }

    public FontScheme getScheme() {
        CTFontScheme scheme = this._ctFont.sizeOfSchemeArray() == 0 ? null : this._ctFont.getSchemeArray(0);
        return scheme == null ? FontScheme.NONE : FontScheme.valueOf(scheme.getVal().intValue());
    }

    public void setScheme(FontScheme scheme) {
        CTFontScheme ctFontScheme = this._ctFont.sizeOfSchemeArray() == 0 ? this._ctFont.addNewScheme() : this._ctFont.getSchemeArray(0);
        STFontScheme.Enum val = STFontScheme.Enum.forInt(scheme.getValue());
        ctFontScheme.setVal(val);
    }

    public int getFamily() {
        CTIntProperty family = this._ctFont.sizeOfFamilyArray() == 0 ? this._ctFont.addNewFamily() : this._ctFont.getFamilyArray(0);
        return family == null ? FontFamily.NOT_APPLICABLE.getValue() : FontFamily.valueOf(family.getVal()).getValue();
    }

    public void setFamily(int value) {
        CTIntProperty family = this._ctFont.sizeOfFamilyArray() == 0 ? this._ctFont.addNewFamily() : this._ctFont.getFamilyArray(0);
        family.setVal(value);
    }

    public void setFamily(FontFamily family) {
        this.setFamily(family.getValue());
    }

    public short getIndex() {
        return this._index;
    }

    public int hashCode() {
        return this._ctFont.toString().hashCode();
    }

    public boolean equals(Object o) {
        if (!(o instanceof XSSFFont)) {
            return false;
        }
        XSSFFont cf = (XSSFFont)o;
        return this._ctFont.toString().equals(cf.getCTFont().toString());
    }
}

