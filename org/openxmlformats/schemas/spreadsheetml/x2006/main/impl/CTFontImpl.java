/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.openxmlformats.schemas.spreadsheetml.x2006.main.impl.CTFontImpl$1CharsetList
 *  org.openxmlformats.schemas.spreadsheetml.x2006.main.impl.CTFontImpl$1ColorList
 *  org.openxmlformats.schemas.spreadsheetml.x2006.main.impl.CTFontImpl$1CondenseList
 *  org.openxmlformats.schemas.spreadsheetml.x2006.main.impl.CTFontImpl$1ExtendList
 *  org.openxmlformats.schemas.spreadsheetml.x2006.main.impl.CTFontImpl$1FamilyList
 *  org.openxmlformats.schemas.spreadsheetml.x2006.main.impl.CTFontImpl$1NameList
 *  org.openxmlformats.schemas.spreadsheetml.x2006.main.impl.CTFontImpl$1OutlineList
 *  org.openxmlformats.schemas.spreadsheetml.x2006.main.impl.CTFontImpl$1SchemeList
 *  org.openxmlformats.schemas.spreadsheetml.x2006.main.impl.CTFontImpl$1ShadowList
 *  org.openxmlformats.schemas.spreadsheetml.x2006.main.impl.CTFontImpl$1SzList
 *  org.openxmlformats.schemas.spreadsheetml.x2006.main.impl.CTFontImpl$1VertAlignList
 */
package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTBooleanProperty;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTColor;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFont;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFontName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFontScheme;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFontSize;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTIntProperty;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTUnderlineProperty;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTVerticalAlignFontProperty;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.impl.CTFontImpl;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class CTFontImpl
extends XmlComplexContentImpl
implements CTFont {
    private static final QName NAME$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "name");
    private static final QName CHARSET$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "charset");
    private static final QName FAMILY$4 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "family");
    private static final QName B$6 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "b");
    private static final QName I$8 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "i");
    private static final QName STRIKE$10 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "strike");
    private static final QName OUTLINE$12 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "outline");
    private static final QName SHADOW$14 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "shadow");
    private static final QName CONDENSE$16 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "condense");
    private static final QName EXTEND$18 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extend");
    private static final QName COLOR$20 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "color");
    private static final QName SZ$22 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "sz");
    private static final QName U$24 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "u");
    private static final QName VERTALIGN$26 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "vertAlign");
    private static final QName SCHEME$28 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "scheme");

    public CTFontImpl(SchemaType schemaType) {
        super(schemaType);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTFontName> getNameList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new NameList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTFontName[] getNameArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(NAME$0, arrayList);
            CTFontName[] cTFontNameArray = new CTFontName[arrayList.size()];
            arrayList.toArray(cTFontNameArray);
            return cTFontNameArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTFontName getNameArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFontName cTFontName = null;
            cTFontName = (CTFontName)((Object)this.get_store().find_element_user(NAME$0, n));
            if (cTFontName == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTFontName;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfNameArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(NAME$0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setNameArray(CTFontName[] cTFontNameArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTFontNameArray, NAME$0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setNameArray(int n, CTFontName cTFontName) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFontName cTFontName2 = null;
            cTFontName2 = (CTFontName)((Object)this.get_store().find_element_user(NAME$0, n));
            if (cTFontName2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTFontName2.set(cTFontName);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTFontName insertNewName(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFontName cTFontName = null;
            cTFontName = (CTFontName)((Object)this.get_store().insert_element_user(NAME$0, n));
            return cTFontName;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTFontName addNewName() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFontName cTFontName = null;
            cTFontName = (CTFontName)((Object)this.get_store().add_element_user(NAME$0));
            return cTFontName;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeName(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(NAME$0, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTIntProperty> getCharsetList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new CharsetList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTIntProperty[] getCharsetArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(CHARSET$2, arrayList);
            CTIntProperty[] cTIntPropertyArray = new CTIntProperty[arrayList.size()];
            arrayList.toArray(cTIntPropertyArray);
            return cTIntPropertyArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTIntProperty getCharsetArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTIntProperty cTIntProperty = null;
            cTIntProperty = (CTIntProperty)((Object)this.get_store().find_element_user(CHARSET$2, n));
            if (cTIntProperty == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTIntProperty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfCharsetArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(CHARSET$2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setCharsetArray(CTIntProperty[] cTIntPropertyArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTIntPropertyArray, CHARSET$2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setCharsetArray(int n, CTIntProperty cTIntProperty) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTIntProperty cTIntProperty2 = null;
            cTIntProperty2 = (CTIntProperty)((Object)this.get_store().find_element_user(CHARSET$2, n));
            if (cTIntProperty2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTIntProperty2.set(cTIntProperty);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTIntProperty insertNewCharset(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTIntProperty cTIntProperty = null;
            cTIntProperty = (CTIntProperty)((Object)this.get_store().insert_element_user(CHARSET$2, n));
            return cTIntProperty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTIntProperty addNewCharset() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTIntProperty cTIntProperty = null;
            cTIntProperty = (CTIntProperty)((Object)this.get_store().add_element_user(CHARSET$2));
            return cTIntProperty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeCharset(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(CHARSET$2, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTIntProperty> getFamilyList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new FamilyList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTIntProperty[] getFamilyArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(FAMILY$4, arrayList);
            CTIntProperty[] cTIntPropertyArray = new CTIntProperty[arrayList.size()];
            arrayList.toArray(cTIntPropertyArray);
            return cTIntPropertyArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTIntProperty getFamilyArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTIntProperty cTIntProperty = null;
            cTIntProperty = (CTIntProperty)((Object)this.get_store().find_element_user(FAMILY$4, n));
            if (cTIntProperty == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTIntProperty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfFamilyArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(FAMILY$4);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setFamilyArray(CTIntProperty[] cTIntPropertyArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTIntPropertyArray, FAMILY$4);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setFamilyArray(int n, CTIntProperty cTIntProperty) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTIntProperty cTIntProperty2 = null;
            cTIntProperty2 = (CTIntProperty)((Object)this.get_store().find_element_user(FAMILY$4, n));
            if (cTIntProperty2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTIntProperty2.set(cTIntProperty);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTIntProperty insertNewFamily(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTIntProperty cTIntProperty = null;
            cTIntProperty = (CTIntProperty)((Object)this.get_store().insert_element_user(FAMILY$4, n));
            return cTIntProperty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTIntProperty addNewFamily() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTIntProperty cTIntProperty = null;
            cTIntProperty = (CTIntProperty)((Object)this.get_store().add_element_user(FAMILY$4));
            return cTIntProperty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeFamily(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(FAMILY$4, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTBooleanProperty> getBList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            /*
             * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
             */
            final class BList
            extends AbstractList<CTBooleanProperty> {
                BList() {
                }

                @Override
                public CTBooleanProperty get(int n) {
                    return CTFontImpl.this.getBArray(n);
                }

                @Override
                public CTBooleanProperty set(int n, CTBooleanProperty cTBooleanProperty) {
                    CTBooleanProperty cTBooleanProperty2 = CTFontImpl.this.getBArray(n);
                    CTFontImpl.this.setBArray(n, cTBooleanProperty);
                    return cTBooleanProperty2;
                }

                @Override
                public void add(int n, CTBooleanProperty cTBooleanProperty) {
                    CTFontImpl.this.insertNewB(n).set(cTBooleanProperty);
                }

                @Override
                public CTBooleanProperty remove(int n) {
                    CTBooleanProperty cTBooleanProperty = CTFontImpl.this.getBArray(n);
                    CTFontImpl.this.removeB(n);
                    return cTBooleanProperty;
                }

                @Override
                public int size() {
                    return CTFontImpl.this.sizeOfBArray();
                }
            }
            return new BList();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBooleanProperty[] getBArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(B$6, arrayList);
            CTBooleanProperty[] cTBooleanPropertyArray = new CTBooleanProperty[arrayList.size()];
            arrayList.toArray(cTBooleanPropertyArray);
            return cTBooleanPropertyArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBooleanProperty getBArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBooleanProperty cTBooleanProperty = null;
            cTBooleanProperty = (CTBooleanProperty)((Object)this.get_store().find_element_user(B$6, n));
            if (cTBooleanProperty == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTBooleanProperty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfBArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(B$6);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setBArray(CTBooleanProperty[] cTBooleanPropertyArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTBooleanPropertyArray, B$6);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setBArray(int n, CTBooleanProperty cTBooleanProperty) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBooleanProperty cTBooleanProperty2 = null;
            cTBooleanProperty2 = (CTBooleanProperty)((Object)this.get_store().find_element_user(B$6, n));
            if (cTBooleanProperty2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTBooleanProperty2.set(cTBooleanProperty);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBooleanProperty insertNewB(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBooleanProperty cTBooleanProperty = null;
            cTBooleanProperty = (CTBooleanProperty)((Object)this.get_store().insert_element_user(B$6, n));
            return cTBooleanProperty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBooleanProperty addNewB() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBooleanProperty cTBooleanProperty = null;
            cTBooleanProperty = (CTBooleanProperty)((Object)this.get_store().add_element_user(B$6));
            return cTBooleanProperty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeB(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(B$6, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTBooleanProperty> getIList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            /*
             * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
             */
            final class IList
            extends AbstractList<CTBooleanProperty> {
                IList() {
                }

                @Override
                public CTBooleanProperty get(int n) {
                    return CTFontImpl.this.getIArray(n);
                }

                @Override
                public CTBooleanProperty set(int n, CTBooleanProperty cTBooleanProperty) {
                    CTBooleanProperty cTBooleanProperty2 = CTFontImpl.this.getIArray(n);
                    CTFontImpl.this.setIArray(n, cTBooleanProperty);
                    return cTBooleanProperty2;
                }

                @Override
                public void add(int n, CTBooleanProperty cTBooleanProperty) {
                    CTFontImpl.this.insertNewI(n).set(cTBooleanProperty);
                }

                @Override
                public CTBooleanProperty remove(int n) {
                    CTBooleanProperty cTBooleanProperty = CTFontImpl.this.getIArray(n);
                    CTFontImpl.this.removeI(n);
                    return cTBooleanProperty;
                }

                @Override
                public int size() {
                    return CTFontImpl.this.sizeOfIArray();
                }
            }
            return new IList();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBooleanProperty[] getIArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(I$8, arrayList);
            CTBooleanProperty[] cTBooleanPropertyArray = new CTBooleanProperty[arrayList.size()];
            arrayList.toArray(cTBooleanPropertyArray);
            return cTBooleanPropertyArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBooleanProperty getIArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBooleanProperty cTBooleanProperty = null;
            cTBooleanProperty = (CTBooleanProperty)((Object)this.get_store().find_element_user(I$8, n));
            if (cTBooleanProperty == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTBooleanProperty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfIArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(I$8);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setIArray(CTBooleanProperty[] cTBooleanPropertyArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTBooleanPropertyArray, I$8);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setIArray(int n, CTBooleanProperty cTBooleanProperty) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBooleanProperty cTBooleanProperty2 = null;
            cTBooleanProperty2 = (CTBooleanProperty)((Object)this.get_store().find_element_user(I$8, n));
            if (cTBooleanProperty2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTBooleanProperty2.set(cTBooleanProperty);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBooleanProperty insertNewI(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBooleanProperty cTBooleanProperty = null;
            cTBooleanProperty = (CTBooleanProperty)((Object)this.get_store().insert_element_user(I$8, n));
            return cTBooleanProperty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBooleanProperty addNewI() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBooleanProperty cTBooleanProperty = null;
            cTBooleanProperty = (CTBooleanProperty)((Object)this.get_store().add_element_user(I$8));
            return cTBooleanProperty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeI(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(I$8, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTBooleanProperty> getStrikeList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            /*
             * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
             */
            final class StrikeList
            extends AbstractList<CTBooleanProperty> {
                StrikeList() {
                }

                @Override
                public CTBooleanProperty get(int n) {
                    return CTFontImpl.this.getStrikeArray(n);
                }

                @Override
                public CTBooleanProperty set(int n, CTBooleanProperty cTBooleanProperty) {
                    CTBooleanProperty cTBooleanProperty2 = CTFontImpl.this.getStrikeArray(n);
                    CTFontImpl.this.setStrikeArray(n, cTBooleanProperty);
                    return cTBooleanProperty2;
                }

                @Override
                public void add(int n, CTBooleanProperty cTBooleanProperty) {
                    CTFontImpl.this.insertNewStrike(n).set(cTBooleanProperty);
                }

                @Override
                public CTBooleanProperty remove(int n) {
                    CTBooleanProperty cTBooleanProperty = CTFontImpl.this.getStrikeArray(n);
                    CTFontImpl.this.removeStrike(n);
                    return cTBooleanProperty;
                }

                @Override
                public int size() {
                    return CTFontImpl.this.sizeOfStrikeArray();
                }
            }
            return new StrikeList();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBooleanProperty[] getStrikeArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(STRIKE$10, arrayList);
            CTBooleanProperty[] cTBooleanPropertyArray = new CTBooleanProperty[arrayList.size()];
            arrayList.toArray(cTBooleanPropertyArray);
            return cTBooleanPropertyArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBooleanProperty getStrikeArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBooleanProperty cTBooleanProperty = null;
            cTBooleanProperty = (CTBooleanProperty)((Object)this.get_store().find_element_user(STRIKE$10, n));
            if (cTBooleanProperty == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTBooleanProperty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfStrikeArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(STRIKE$10);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setStrikeArray(CTBooleanProperty[] cTBooleanPropertyArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTBooleanPropertyArray, STRIKE$10);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setStrikeArray(int n, CTBooleanProperty cTBooleanProperty) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBooleanProperty cTBooleanProperty2 = null;
            cTBooleanProperty2 = (CTBooleanProperty)((Object)this.get_store().find_element_user(STRIKE$10, n));
            if (cTBooleanProperty2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTBooleanProperty2.set(cTBooleanProperty);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBooleanProperty insertNewStrike(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBooleanProperty cTBooleanProperty = null;
            cTBooleanProperty = (CTBooleanProperty)((Object)this.get_store().insert_element_user(STRIKE$10, n));
            return cTBooleanProperty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBooleanProperty addNewStrike() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBooleanProperty cTBooleanProperty = null;
            cTBooleanProperty = (CTBooleanProperty)((Object)this.get_store().add_element_user(STRIKE$10));
            return cTBooleanProperty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeStrike(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(STRIKE$10, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTBooleanProperty> getOutlineList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new OutlineList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBooleanProperty[] getOutlineArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(OUTLINE$12, arrayList);
            CTBooleanProperty[] cTBooleanPropertyArray = new CTBooleanProperty[arrayList.size()];
            arrayList.toArray(cTBooleanPropertyArray);
            return cTBooleanPropertyArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBooleanProperty getOutlineArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBooleanProperty cTBooleanProperty = null;
            cTBooleanProperty = (CTBooleanProperty)((Object)this.get_store().find_element_user(OUTLINE$12, n));
            if (cTBooleanProperty == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTBooleanProperty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfOutlineArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(OUTLINE$12);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setOutlineArray(CTBooleanProperty[] cTBooleanPropertyArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTBooleanPropertyArray, OUTLINE$12);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setOutlineArray(int n, CTBooleanProperty cTBooleanProperty) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBooleanProperty cTBooleanProperty2 = null;
            cTBooleanProperty2 = (CTBooleanProperty)((Object)this.get_store().find_element_user(OUTLINE$12, n));
            if (cTBooleanProperty2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTBooleanProperty2.set(cTBooleanProperty);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBooleanProperty insertNewOutline(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBooleanProperty cTBooleanProperty = null;
            cTBooleanProperty = (CTBooleanProperty)((Object)this.get_store().insert_element_user(OUTLINE$12, n));
            return cTBooleanProperty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBooleanProperty addNewOutline() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBooleanProperty cTBooleanProperty = null;
            cTBooleanProperty = (CTBooleanProperty)((Object)this.get_store().add_element_user(OUTLINE$12));
            return cTBooleanProperty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeOutline(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(OUTLINE$12, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTBooleanProperty> getShadowList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new ShadowList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBooleanProperty[] getShadowArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(SHADOW$14, arrayList);
            CTBooleanProperty[] cTBooleanPropertyArray = new CTBooleanProperty[arrayList.size()];
            arrayList.toArray(cTBooleanPropertyArray);
            return cTBooleanPropertyArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBooleanProperty getShadowArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBooleanProperty cTBooleanProperty = null;
            cTBooleanProperty = (CTBooleanProperty)((Object)this.get_store().find_element_user(SHADOW$14, n));
            if (cTBooleanProperty == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTBooleanProperty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfShadowArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(SHADOW$14);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setShadowArray(CTBooleanProperty[] cTBooleanPropertyArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTBooleanPropertyArray, SHADOW$14);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setShadowArray(int n, CTBooleanProperty cTBooleanProperty) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBooleanProperty cTBooleanProperty2 = null;
            cTBooleanProperty2 = (CTBooleanProperty)((Object)this.get_store().find_element_user(SHADOW$14, n));
            if (cTBooleanProperty2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTBooleanProperty2.set(cTBooleanProperty);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBooleanProperty insertNewShadow(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBooleanProperty cTBooleanProperty = null;
            cTBooleanProperty = (CTBooleanProperty)((Object)this.get_store().insert_element_user(SHADOW$14, n));
            return cTBooleanProperty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBooleanProperty addNewShadow() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBooleanProperty cTBooleanProperty = null;
            cTBooleanProperty = (CTBooleanProperty)((Object)this.get_store().add_element_user(SHADOW$14));
            return cTBooleanProperty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeShadow(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(SHADOW$14, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTBooleanProperty> getCondenseList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new CondenseList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBooleanProperty[] getCondenseArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(CONDENSE$16, arrayList);
            CTBooleanProperty[] cTBooleanPropertyArray = new CTBooleanProperty[arrayList.size()];
            arrayList.toArray(cTBooleanPropertyArray);
            return cTBooleanPropertyArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBooleanProperty getCondenseArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBooleanProperty cTBooleanProperty = null;
            cTBooleanProperty = (CTBooleanProperty)((Object)this.get_store().find_element_user(CONDENSE$16, n));
            if (cTBooleanProperty == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTBooleanProperty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfCondenseArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(CONDENSE$16);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setCondenseArray(CTBooleanProperty[] cTBooleanPropertyArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTBooleanPropertyArray, CONDENSE$16);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setCondenseArray(int n, CTBooleanProperty cTBooleanProperty) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBooleanProperty cTBooleanProperty2 = null;
            cTBooleanProperty2 = (CTBooleanProperty)((Object)this.get_store().find_element_user(CONDENSE$16, n));
            if (cTBooleanProperty2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTBooleanProperty2.set(cTBooleanProperty);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBooleanProperty insertNewCondense(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBooleanProperty cTBooleanProperty = null;
            cTBooleanProperty = (CTBooleanProperty)((Object)this.get_store().insert_element_user(CONDENSE$16, n));
            return cTBooleanProperty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBooleanProperty addNewCondense() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBooleanProperty cTBooleanProperty = null;
            cTBooleanProperty = (CTBooleanProperty)((Object)this.get_store().add_element_user(CONDENSE$16));
            return cTBooleanProperty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeCondense(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(CONDENSE$16, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTBooleanProperty> getExtendList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new ExtendList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBooleanProperty[] getExtendArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(EXTEND$18, arrayList);
            CTBooleanProperty[] cTBooleanPropertyArray = new CTBooleanProperty[arrayList.size()];
            arrayList.toArray(cTBooleanPropertyArray);
            return cTBooleanPropertyArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBooleanProperty getExtendArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBooleanProperty cTBooleanProperty = null;
            cTBooleanProperty = (CTBooleanProperty)((Object)this.get_store().find_element_user(EXTEND$18, n));
            if (cTBooleanProperty == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTBooleanProperty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfExtendArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(EXTEND$18);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setExtendArray(CTBooleanProperty[] cTBooleanPropertyArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTBooleanPropertyArray, EXTEND$18);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setExtendArray(int n, CTBooleanProperty cTBooleanProperty) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBooleanProperty cTBooleanProperty2 = null;
            cTBooleanProperty2 = (CTBooleanProperty)((Object)this.get_store().find_element_user(EXTEND$18, n));
            if (cTBooleanProperty2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTBooleanProperty2.set(cTBooleanProperty);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBooleanProperty insertNewExtend(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBooleanProperty cTBooleanProperty = null;
            cTBooleanProperty = (CTBooleanProperty)((Object)this.get_store().insert_element_user(EXTEND$18, n));
            return cTBooleanProperty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTBooleanProperty addNewExtend() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTBooleanProperty cTBooleanProperty = null;
            cTBooleanProperty = (CTBooleanProperty)((Object)this.get_store().add_element_user(EXTEND$18));
            return cTBooleanProperty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeExtend(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(EXTEND$18, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTColor> getColorList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new ColorList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTColor[] getColorArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(COLOR$20, arrayList);
            CTColor[] cTColorArray = new CTColor[arrayList.size()];
            arrayList.toArray(cTColorArray);
            return cTColorArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTColor getColorArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTColor cTColor = null;
            cTColor = (CTColor)((Object)this.get_store().find_element_user(COLOR$20, n));
            if (cTColor == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTColor;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfColorArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(COLOR$20);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setColorArray(CTColor[] cTColorArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTColorArray, COLOR$20);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setColorArray(int n, CTColor cTColor) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTColor cTColor2 = null;
            cTColor2 = (CTColor)((Object)this.get_store().find_element_user(COLOR$20, n));
            if (cTColor2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTColor2.set(cTColor);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTColor insertNewColor(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTColor cTColor = null;
            cTColor = (CTColor)((Object)this.get_store().insert_element_user(COLOR$20, n));
            return cTColor;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTColor addNewColor() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTColor cTColor = null;
            cTColor = (CTColor)((Object)this.get_store().add_element_user(COLOR$20));
            return cTColor;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeColor(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(COLOR$20, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTFontSize> getSzList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new SzList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTFontSize[] getSzArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(SZ$22, arrayList);
            CTFontSize[] cTFontSizeArray = new CTFontSize[arrayList.size()];
            arrayList.toArray(cTFontSizeArray);
            return cTFontSizeArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTFontSize getSzArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFontSize cTFontSize = null;
            cTFontSize = (CTFontSize)((Object)this.get_store().find_element_user(SZ$22, n));
            if (cTFontSize == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTFontSize;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfSzArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(SZ$22);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setSzArray(CTFontSize[] cTFontSizeArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTFontSizeArray, SZ$22);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setSzArray(int n, CTFontSize cTFontSize) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFontSize cTFontSize2 = null;
            cTFontSize2 = (CTFontSize)((Object)this.get_store().find_element_user(SZ$22, n));
            if (cTFontSize2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTFontSize2.set(cTFontSize);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTFontSize insertNewSz(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFontSize cTFontSize = null;
            cTFontSize = (CTFontSize)((Object)this.get_store().insert_element_user(SZ$22, n));
            return cTFontSize;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTFontSize addNewSz() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFontSize cTFontSize = null;
            cTFontSize = (CTFontSize)((Object)this.get_store().add_element_user(SZ$22));
            return cTFontSize;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeSz(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(SZ$22, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTUnderlineProperty> getUList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            /*
             * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
             */
            final class UList
            extends AbstractList<CTUnderlineProperty> {
                UList() {
                }

                @Override
                public CTUnderlineProperty get(int n) {
                    return CTFontImpl.this.getUArray(n);
                }

                @Override
                public CTUnderlineProperty set(int n, CTUnderlineProperty cTUnderlineProperty) {
                    CTUnderlineProperty cTUnderlineProperty2 = CTFontImpl.this.getUArray(n);
                    CTFontImpl.this.setUArray(n, cTUnderlineProperty);
                    return cTUnderlineProperty2;
                }

                @Override
                public void add(int n, CTUnderlineProperty cTUnderlineProperty) {
                    CTFontImpl.this.insertNewU(n).set(cTUnderlineProperty);
                }

                @Override
                public CTUnderlineProperty remove(int n) {
                    CTUnderlineProperty cTUnderlineProperty = CTFontImpl.this.getUArray(n);
                    CTFontImpl.this.removeU(n);
                    return cTUnderlineProperty;
                }

                @Override
                public int size() {
                    return CTFontImpl.this.sizeOfUArray();
                }
            }
            return new UList();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTUnderlineProperty[] getUArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(U$24, arrayList);
            CTUnderlineProperty[] cTUnderlinePropertyArray = new CTUnderlineProperty[arrayList.size()];
            arrayList.toArray(cTUnderlinePropertyArray);
            return cTUnderlinePropertyArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTUnderlineProperty getUArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTUnderlineProperty cTUnderlineProperty = null;
            cTUnderlineProperty = (CTUnderlineProperty)((Object)this.get_store().find_element_user(U$24, n));
            if (cTUnderlineProperty == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTUnderlineProperty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfUArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(U$24);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setUArray(CTUnderlineProperty[] cTUnderlinePropertyArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTUnderlinePropertyArray, U$24);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setUArray(int n, CTUnderlineProperty cTUnderlineProperty) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTUnderlineProperty cTUnderlineProperty2 = null;
            cTUnderlineProperty2 = (CTUnderlineProperty)((Object)this.get_store().find_element_user(U$24, n));
            if (cTUnderlineProperty2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTUnderlineProperty2.set(cTUnderlineProperty);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTUnderlineProperty insertNewU(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTUnderlineProperty cTUnderlineProperty = null;
            cTUnderlineProperty = (CTUnderlineProperty)((Object)this.get_store().insert_element_user(U$24, n));
            return cTUnderlineProperty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTUnderlineProperty addNewU() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTUnderlineProperty cTUnderlineProperty = null;
            cTUnderlineProperty = (CTUnderlineProperty)((Object)this.get_store().add_element_user(U$24));
            return cTUnderlineProperty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeU(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(U$24, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTVerticalAlignFontProperty> getVertAlignList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new VertAlignList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTVerticalAlignFontProperty[] getVertAlignArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(VERTALIGN$26, arrayList);
            CTVerticalAlignFontProperty[] cTVerticalAlignFontPropertyArray = new CTVerticalAlignFontProperty[arrayList.size()];
            arrayList.toArray(cTVerticalAlignFontPropertyArray);
            return cTVerticalAlignFontPropertyArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTVerticalAlignFontProperty getVertAlignArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTVerticalAlignFontProperty cTVerticalAlignFontProperty = null;
            cTVerticalAlignFontProperty = (CTVerticalAlignFontProperty)((Object)this.get_store().find_element_user(VERTALIGN$26, n));
            if (cTVerticalAlignFontProperty == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTVerticalAlignFontProperty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfVertAlignArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(VERTALIGN$26);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setVertAlignArray(CTVerticalAlignFontProperty[] cTVerticalAlignFontPropertyArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTVerticalAlignFontPropertyArray, VERTALIGN$26);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setVertAlignArray(int n, CTVerticalAlignFontProperty cTVerticalAlignFontProperty) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTVerticalAlignFontProperty cTVerticalAlignFontProperty2 = null;
            cTVerticalAlignFontProperty2 = (CTVerticalAlignFontProperty)((Object)this.get_store().find_element_user(VERTALIGN$26, n));
            if (cTVerticalAlignFontProperty2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTVerticalAlignFontProperty2.set(cTVerticalAlignFontProperty);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTVerticalAlignFontProperty insertNewVertAlign(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTVerticalAlignFontProperty cTVerticalAlignFontProperty = null;
            cTVerticalAlignFontProperty = (CTVerticalAlignFontProperty)((Object)this.get_store().insert_element_user(VERTALIGN$26, n));
            return cTVerticalAlignFontProperty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTVerticalAlignFontProperty addNewVertAlign() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTVerticalAlignFontProperty cTVerticalAlignFontProperty = null;
            cTVerticalAlignFontProperty = (CTVerticalAlignFontProperty)((Object)this.get_store().add_element_user(VERTALIGN$26));
            return cTVerticalAlignFontProperty;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeVertAlign(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(VERTALIGN$26, n);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public List<CTFontScheme> getSchemeList() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return new SchemeList(this);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTFontScheme[] getSchemeArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            ArrayList arrayList = new ArrayList();
            this.get_store().find_all_element_users(SCHEME$28, arrayList);
            CTFontScheme[] cTFontSchemeArray = new CTFontScheme[arrayList.size()];
            arrayList.toArray(cTFontSchemeArray);
            return cTFontSchemeArray;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTFontScheme getSchemeArray(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFontScheme cTFontScheme = null;
            cTFontScheme = (CTFontScheme)((Object)this.get_store().find_element_user(SCHEME$28, n));
            if (cTFontScheme == null) {
                throw new IndexOutOfBoundsException();
            }
            return cTFontScheme;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public int sizeOfSchemeArray() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            return this.get_store().count_elements(SCHEME$28);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setSchemeArray(CTFontScheme[] cTFontSchemeArray) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.arraySetterHelper(cTFontSchemeArray, SCHEME$28);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void setSchemeArray(int n, CTFontScheme cTFontScheme) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFontScheme cTFontScheme2 = null;
            cTFontScheme2 = (CTFontScheme)((Object)this.get_store().find_element_user(SCHEME$28, n));
            if (cTFontScheme2 == null) {
                throw new IndexOutOfBoundsException();
            }
            cTFontScheme2.set(cTFontScheme);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTFontScheme insertNewScheme(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFontScheme cTFontScheme = null;
            cTFontScheme = (CTFontScheme)((Object)this.get_store().insert_element_user(SCHEME$28, n));
            return cTFontScheme;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CTFontScheme addNewScheme() {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            CTFontScheme cTFontScheme = null;
            cTFontScheme = (CTFontScheme)((Object)this.get_store().add_element_user(SCHEME$28));
            return cTFontScheme;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void removeScheme(int n) {
        Object object = this.monitor();
        synchronized (object) {
            this.check_orphaned();
            this.get_store().remove_element(SCHEME$28, n);
        }
    }
}

