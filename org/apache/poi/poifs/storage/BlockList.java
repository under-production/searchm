/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.poifs.storage;

import java.io.IOException;
import org.apache.poi.poifs.storage.BlockAllocationTableReader;
import org.apache.poi.poifs.storage.ListManagedBlock;

public interface BlockList {
    public void zap(int var1);

    public ListManagedBlock remove(int var1) throws IOException;

    public ListManagedBlock[] fetchBlocks(int var1, int var2) throws IOException;

    public void setBAT(BlockAllocationTableReader var1) throws IOException;

    public int blockCount();
}

