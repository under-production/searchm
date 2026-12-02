/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.poifs.storage;

import java.util.List;
import org.apache.poi.poifs.storage.BlockListImpl;
import org.apache.poi.poifs.storage.SmallDocumentBlock;

public class SmallDocumentBlockList
extends BlockListImpl {
    public SmallDocumentBlockList(List blocks) {
        this.setBlocks(blocks.toArray(new SmallDocumentBlock[blocks.size()]));
    }
}

