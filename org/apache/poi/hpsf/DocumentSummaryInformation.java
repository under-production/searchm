/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.hpsf;

import java.util.Map;
import org.apache.poi.hpsf.CustomProperties;
import org.apache.poi.hpsf.CustomProperty;
import org.apache.poi.hpsf.HPSFRuntimeException;
import org.apache.poi.hpsf.MutableSection;
import org.apache.poi.hpsf.Property;
import org.apache.poi.hpsf.PropertySet;
import org.apache.poi.hpsf.Section;
import org.apache.poi.hpsf.SpecialPropertySet;
import org.apache.poi.hpsf.UnexpectedPropertySetTypeException;
import org.apache.poi.hpsf.wellknown.PropertyIDMap;
import org.apache.poi.hpsf.wellknown.SectionIDMap;

public class DocumentSummaryInformation
extends SpecialPropertySet {
    public static final String DEFAULT_STREAM_NAME = "\u0005DocumentSummaryInformation";

    public PropertyIDMap getPropertySetIDMap() {
        return PropertyIDMap.getDocumentSummaryInformationProperties();
    }

    public DocumentSummaryInformation(PropertySet ps) throws UnexpectedPropertySetTypeException {
        super(ps);
        if (!this.isDocumentSummaryInformation()) {
            throw new UnexpectedPropertySetTypeException("Not a " + this.getClass().getName());
        }
    }

    public String getCategory() {
        return (String)this.getProperty(2);
    }

    public void setCategory(String category) {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.setProperty(2, category);
    }

    public void removeCategory() {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.removeProperty(2L);
    }

    public String getPresentationFormat() {
        return (String)this.getProperty(3);
    }

    public void setPresentationFormat(String presentationFormat) {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.setProperty(3, presentationFormat);
    }

    public void removePresentationFormat() {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.removeProperty(3L);
    }

    public int getByteCount() {
        return this.getPropertyIntValue(4);
    }

    public void setByteCount(int byteCount) {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.setProperty(4, byteCount);
    }

    public void removeByteCount() {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.removeProperty(4L);
    }

    public int getLineCount() {
        return this.getPropertyIntValue(5);
    }

    public void setLineCount(int lineCount) {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.setProperty(5, lineCount);
    }

    public void removeLineCount() {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.removeProperty(5L);
    }

    public int getParCount() {
        return this.getPropertyIntValue(6);
    }

    public void setParCount(int parCount) {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.setProperty(6, parCount);
    }

    public void removeParCount() {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.removeProperty(6L);
    }

    public int getSlideCount() {
        return this.getPropertyIntValue(7);
    }

    public void setSlideCount(int slideCount) {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.setProperty(7, slideCount);
    }

    public void removeSlideCount() {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.removeProperty(7L);
    }

    public int getNoteCount() {
        return this.getPropertyIntValue(8);
    }

    public void setNoteCount(int noteCount) {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.setProperty(8, noteCount);
    }

    public void removeNoteCount() {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.removeProperty(8L);
    }

    public int getHiddenCount() {
        return this.getPropertyIntValue(9);
    }

    public void setHiddenCount(int hiddenCount) {
        MutableSection s = (MutableSection)this.getSections().get(0);
        s.setProperty(9, hiddenCount);
    }

    public void removeHiddenCount() {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.removeProperty(9L);
    }

    public int getMMClipCount() {
        return this.getPropertyIntValue(10);
    }

    public void setMMClipCount(int mmClipCount) {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.setProperty(10, mmClipCount);
    }

    public void removeMMClipCount() {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.removeProperty(10L);
    }

    public boolean getScale() {
        return this.getPropertyBooleanValue(11);
    }

    public void setScale(boolean scale) {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.setProperty(11, scale);
    }

    public void removeScale() {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.removeProperty(11L);
    }

    public byte[] getHeadingPair() {
        this.notYetImplemented("Reading byte arrays ");
        return (byte[])this.getProperty(12);
    }

    public void setHeadingPair(byte[] headingPair) {
        this.notYetImplemented("Writing byte arrays ");
    }

    public void removeHeadingPair() {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.removeProperty(12L);
    }

    public byte[] getDocparts() {
        this.notYetImplemented("Reading byte arrays");
        return (byte[])this.getProperty(13);
    }

    public void setDocparts(byte[] docparts) {
        this.notYetImplemented("Writing byte arrays");
    }

    public void removeDocparts() {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.removeProperty(13L);
    }

    public String getManager() {
        return (String)this.getProperty(14);
    }

    public void setManager(String manager) {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.setProperty(14, manager);
    }

    public void removeManager() {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.removeProperty(14L);
    }

    public String getCompany() {
        return (String)this.getProperty(15);
    }

    public void setCompany(String company) {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.setProperty(15, company);
    }

    public void removeCompany() {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.removeProperty(15L);
    }

    public boolean getLinksDirty() {
        return this.getPropertyBooleanValue(16);
    }

    public void setLinksDirty(boolean linksDirty) {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.setProperty(16, linksDirty);
    }

    public void removeLinksDirty() {
        MutableSection s = (MutableSection)this.getFirstSection();
        s.removeProperty(16L);
    }

    public CustomProperties getCustomProperties() {
        CustomProperties cps = null;
        if (this.getSectionCount() >= 2) {
            cps = new CustomProperties();
            Section section = (Section)this.getSections().get(1);
            Map<Long, String> dictionary = section.getDictionary();
            Property[] properties2 = section.getProperties();
            int propertyCount = 0;
            for (int i = 0; i < properties2.length; ++i) {
                Property p = properties2[i];
                long id = p.getID();
                if (id == 0L || id == 1L) continue;
                ++propertyCount;
                CustomProperty cp = new CustomProperty(p, dictionary.get(id));
                cps.put(cp.getName(), cp);
            }
            if (cps.size() != propertyCount) {
                cps.setPure(false);
            }
        }
        return cps;
    }

    public void setCustomProperties(CustomProperties customProperties) {
        this.ensureSection2();
        MutableSection section = (MutableSection)this.getSections().get(1);
        Map<Long, String> dictionary = customProperties.getDictionary();
        section.clear();
        int cpCodepage = customProperties.getCodepage();
        if (cpCodepage < 0) {
            cpCodepage = section.getCodepage();
        }
        if (cpCodepage < 0) {
            cpCodepage = 1200;
        }
        customProperties.setCodepage(cpCodepage);
        section.setCodepage(cpCodepage);
        section.setDictionary(dictionary);
        for (Property p : customProperties.values()) {
            section.setProperty(p);
        }
    }

    private void ensureSection2() {
        if (this.getSectionCount() < 2) {
            MutableSection s2 = new MutableSection();
            s2.setFormatID(SectionIDMap.DOCUMENT_SUMMARY_INFORMATION_ID[1]);
            this.addSection(s2);
        }
    }

    public void removeCustomProperties() {
        if (this.getSectionCount() < 2) {
            throw new HPSFRuntimeException("Illegal internal format of Document SummaryInformation stream: second section is missing.");
        }
        this.getSections().remove(1);
    }

    private void notYetImplemented(String msg) {
        throw new UnsupportedOperationException(msg + " is not yet implemented.");
    }
}

