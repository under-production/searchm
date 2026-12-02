/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.xssf.util;

import java.util.Comparator;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCol;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class CTColComparator
implements Comparator<CTCol> {
    @Override
    public int compare(CTCol o1, CTCol o2) {
        if (o1.getMin() < o2.getMin()) {
            return -1;
        }
        if (o1.getMin() > o2.getMin()) {
            return 1;
        }
        if (o1.getMax() < o2.getMax()) {
            return -1;
        }
        if (o1.getMax() > o2.getMax()) {
            return 1;
        }
        return 0;
    }
}

