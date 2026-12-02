/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.openxml4j.opc;

import java.util.Date;
import org.apache.poi.openxml4j.util.Nullable;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface PackageProperties {
    public static final String NAMESPACE_DCTERMS = "http://purl.org/dc/terms/";
    public static final String NAMESPACE_DC = "http://purl.org/dc/elements/1.1/";

    public Nullable<String> getCategoryProperty();

    public void setCategoryProperty(String var1);

    public Nullable<String> getContentStatusProperty();

    public void setContentStatusProperty(String var1);

    public Nullable<String> getContentTypeProperty();

    public void setContentTypeProperty(String var1);

    public Nullable<Date> getCreatedProperty();

    public void setCreatedProperty(String var1);

    public void setCreatedProperty(Nullable<Date> var1);

    public Nullable<String> getCreatorProperty();

    public void setCreatorProperty(String var1);

    public Nullable<String> getDescriptionProperty();

    public void setDescriptionProperty(String var1);

    public Nullable<String> getIdentifierProperty();

    public void setIdentifierProperty(String var1);

    public Nullable<String> getKeywordsProperty();

    public void setKeywordsProperty(String var1);

    public Nullable<String> getLanguageProperty();

    public void setLanguageProperty(String var1);

    public Nullable<String> getLastModifiedByProperty();

    public void setLastModifiedByProperty(String var1);

    public Nullable<Date> getLastPrintedProperty();

    public void setLastPrintedProperty(String var1);

    public void setLastPrintedProperty(Nullable<Date> var1);

    public Nullable<Date> getModifiedProperty();

    public void setModifiedProperty(String var1);

    public void setModifiedProperty(Nullable<Date> var1);

    public Nullable<String> getRevisionProperty();

    public void setRevisionProperty(String var1);

    public Nullable<String> getSubjectProperty();

    public void setSubjectProperty(String var1);

    public Nullable<String> getTitleProperty();

    public void setTitleProperty(String var1);

    public Nullable<String> getVersionProperty();

    public void setVersionProperty(String var1);
}

