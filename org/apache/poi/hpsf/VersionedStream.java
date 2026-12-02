/*
 * Decompiled with CFR 0.152.
 */
package org.apache.poi.hpsf;

import org.apache.poi.hpsf.GUID;
import org.apache.poi.hpsf.IndirectPropertyName;
import org.apache.poi.util.Internal;

@Internal
class VersionedStream {
    private GUID _versionGuid;
    private IndirectPropertyName _streamName;

    VersionedStream(byte[] data2, int offset) {
        this._versionGuid = new GUID(data2, offset);
        this._streamName = new IndirectPropertyName(data2, offset + 16);
    }

    int getSize() {
        return 16 + this._streamName.getSize();
    }
}

