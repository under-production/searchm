/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.poifs.storage;

import java.io.IOException;
import org.apache.poi.poifs.storage.BlockAllocationTableReader;
import org.apache.poi.poifs.storage.BlockList;
import org.apache.poi.poifs.storage.ListManagedBlock;

abstract class BlockListImpl
implements BlockList {
    private ListManagedBlock[] _blocks = new ListManagedBlock[0];
    private BlockAllocationTableReader _bat = null;

    protected BlockListImpl() {
    }

    protected void setBlocks(ListManagedBlock[] blocks) {
        this._blocks = blocks;
    }

    public void zap(int index) {
        if (index >= 0 && index < this._blocks.length) {
            this._blocks[index] = null;
        }
    }

    protected ListManagedBlock get(int index) {
        return this._blocks[index];
    }

    public ListManagedBlock remove(int index) throws IOException {
        ListManagedBlock result = null;
        try {
            result = this._blocks[index];
            if (result == null) {
                throw new IOException("block[ " + index + " ] already removed - " + "does your POIFS have circular or duplicate block references?");
            }
            this._blocks[index] = null;
        }
        catch (ArrayIndexOutOfBoundsException ignored) {
            throw new IOException("Cannot remove block[ " + index + " ]; out of range[ 0 - " + (this._blocks.length - 1) + " ]");
        }
        return result;
    }

    public ListManagedBlock[] fetchBlocks(int startBlock, int headerPropertiesStartBlock) throws IOException {
        if (this._bat == null) {
            throw new IOException("Improperly initialized list: no block allocation table provided");
        }
        return this._bat.fetchBlocks(startBlock, headerPropertiesStartBlock, this);
    }

    public void setBAT(BlockAllocationTableReader bat) throws IOException {
        if (this._bat != null) {
            throw new IOException("Attempt to replace existing BlockAllocationTable");
        }
        this._bat = bat;
    }

    public int blockCount() {
        return this._blocks.length;
    }

    protected int remainingBlocks() {
        int c = 0;
        for (int i = 0; i < this._blocks.length; ++i) {
            if (this._blocks[i] == null) continue;
            ++c;
        }
        return c;
    }
}

