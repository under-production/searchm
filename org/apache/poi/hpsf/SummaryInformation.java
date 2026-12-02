/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.hpsf;

import java.util.Date;
import org.apache.poi.hpsf.MutableSection;
import org.apache.poi.hpsf.PropertySet;
import org.apache.poi.hpsf.SpecialPropertySet;
import org.apache.poi.hpsf.UnexpectedPropertySetTypeException;
import org.apache.poi.hpsf.Util;
import org.apache.poi.hpsf.wellknown.PropertyIDMap;

public final class SummaryInformation
extends SpecialPropertySet {
    public static final String DEFAULT_STREAM_NAME = "\u0005SummaryInformation";

    public PropertyIDMap getPropertySetIDMap() {
        return PropertyIDMap.getSummaryInformationProperties();
    }

    public SummaryInformation(PropertySet ps) throws UnexpectedPropertySetTypeException {
        super(ps);
        if (!this.isSummaryInformation()) {
            throw new UnexpectedPropertySetTypeException("Not a " + this.getClass().getName());
        }
    }

    public String getTitle() {
        return (String)this.getProperty(2);
    }

    public void setTitle(String title) {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.setProperty(2, title);
    }

    public void removeTitle() {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.removeProperty(2L);
    }

    public String getSubject() {
        return (String)this.getProperty(3);
    }

    public void setSubject(String subject) {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.setProperty(3, subject);
    }

    public void removeSubject() {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.removeProperty(3L);
    }

    public String getAuthor() {
        return (String)this.getProperty(4);
    }

    public void setAuthor(String author) {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.setProperty(4, author);
    }

    public void removeAuthor() {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.removeProperty(4L);
    }

    public String getKeywords() {
        return (String)this.getProperty(5);
    }

    public void setKeywords(String keywords) {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.setProperty(5, keywords);
    }

    public void removeKeywords() {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.removeProperty(5L);
    }

    public String getComments() {
        return (String)this.getProperty(6);
    }

    public void setComments(String comments) {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.setProperty(6, comments);
    }

    public void removeComments() {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.removeProperty(6L);
    }

    public String getTemplate() {
        return (String)this.getProperty(7);
    }

    public void setTemplate(String template) {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.setProperty(7, template);
    }

    public void removeTemplate() {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.removeProperty(7L);
    }

    public String getLastAuthor() {
        return (String)this.getProperty(8);
    }

    public void setLastAuthor(String lastAuthor) {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.setProperty(8, lastAuthor);
    }

    public void removeLastAuthor() {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.removeProperty(8L);
    }

    public String getRevNumber() {
        return (String)this.getProperty(9);
    }

    public void setRevNumber(String revNumber) {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.setProperty(9, revNumber);
    }

    public void removeRevNumber() {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.removeProperty(9L);
    }

    public long getEditTime() {
        Date d = (Date)this.getProperty(10);
        if (d == null) {
            return 0L;
        }
        return Util.dateToFileTime(d);
    }

    public void setEditTime(long time) {
        Date d = Util.filetimeToDate(time);
        MutableSection s = (MutableSection)this.getFirstSection();
        s.setProperty(10, 64L, d);
    }

    public void removeEditTime() {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.removeProperty(10L);
    }

    public Date getLastPrinted() {
        return (Date)this.getProperty(11);
    }

    public void setLastPrinted(Date lastPrinted) {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.setProperty(11, 64L, lastPrinted);
    }

    public void removeLastPrinted() {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.removeProperty(11L);
    }

    public Date getCreateDateTime() {
        return (Date)this.getProperty(12);
    }

    public void setCreateDateTime(Date createDateTime) {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.setProperty(12, 64L, createDateTime);
    }

    public void removeCreateDateTime() {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.removeProperty(12L);
    }

    public Date getLastSaveDateTime() {
        return (Date)this.getProperty(13);
    }

    public void setLastSaveDateTime(Date time) {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.setProperty(13, 64L, time);
    }

    public void removeLastSaveDateTime() {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.removeProperty(13L);
    }

    public int getPageCount() {
        return this.getPropertyIntValue(14);
    }

    public void setPageCount(int pageCount) {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.setProperty(14, pageCount);
    }

    public void removePageCount() {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.removeProperty(14L);
    }

    public int getWordCount() {
        return this.getPropertyIntValue(15);
    }

    public void setWordCount(int wordCount) {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.setProperty(15, wordCount);
    }

    public void removeWordCount() {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.removeProperty(15L);
    }

    public int getCharCount() {
        return this.getPropertyIntValue(16);
    }

    public void setCharCount(int charCount) {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.setProperty(16, charCount);
    }

    public void removeCharCount() {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.removeProperty(16L);
    }

    public byte[] getThumbnail() {
        return (byte[])this.getProperty(17);
    }

    public void setThumbnail(byte[] thumbnail) {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.setProperty(17, 30L, thumbnail);
    }

    public void removeThumbnail() {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.removeProperty(17L);
    }

    public String getApplicationName() {
        return (String)this.getProperty(18);
    }

    public void setApplicationName(String applicationName) {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.setProperty(18, applicationName);
    }

    public void removeApplicationName() {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.removeProperty(18L);
    }

    public int getSecurity() {
        return this.getPropertyIntValue(19);
    }

    public void setSecurity(int security) {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.setProperty(19, security);
    }

    public void removeSecurity() {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.removeProperty(19L);
    }
}

