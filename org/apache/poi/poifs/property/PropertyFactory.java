/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.poifs.property;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.poifs.property.DirectoryProperty;
import org.apache.poi.poifs.property.DocumentProperty;
import org.apache.poi.poifs.property.Property;
import org.apache.poi.poifs.property.RootProperty;
import org.apache.poi.poifs.storage.ListManagedBlock;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
class PropertyFactory {
    private PropertyFactory() {
    }

    static List<Property> convertToProperties(ListManagedBlock[] blocks) throws IOException {
        ArrayList<Property> properties2 = new ArrayList<Property>();
        for (int j = 0; j < blocks.length; ++j) {
            byte[] data2 = blocks[j].getData();
            PropertyFactory.convertToProperties(data2, properties2);
        }
        return properties2;
    }

    static void convertToProperties(byte[] data2, List<Property> properties2) throws IOException {
        int property_count = data2.length / 128;
        int offset = 0;
        for (int k = 0; k < property_count; ++k) {
            switch (data2[offset + 66]) {
                case 1: {
                    properties2.add(new DirectoryProperty(properties2.size(), data2, offset));
                    break;
                }
                case 2: {
                    properties2.add(new DocumentProperty(properties2.size(), data2, offset));
                    break;
                }
                case 5: {
                    properties2.add(new RootProperty(properties2.size(), data2, offset));
                    break;
                }
                default: {
                    properties2.add(null);
                }
            }
            offset += 128;
        }
    }
}

