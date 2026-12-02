/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.jetty;

import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.mortbay.component.AbstractLifeCycle;
import org.mortbay.io.Buffer;
import org.mortbay.io.ByteArrayBuffer;
import org.mortbay.io.View;
import org.mortbay.jetty.HttpContent;
import org.mortbay.jetty.HttpFields;
import org.mortbay.jetty.MimeTypes;
import org.mortbay.resource.Resource;
import org.mortbay.resource.ResourceFactory;

public class ResourceCache
extends AbstractLifeCycle
implements Serializable {
    private int _maxCachedFileSize = 0x100000;
    private int _maxCachedFiles = 2048;
    private int _maxCacheSize = 0x1000000;
    private MimeTypes _mimeTypes;
    protected transient Map _cache;
    protected transient int _cachedSize;
    protected transient int _cachedFiles;
    protected transient Content _mostRecentlyUsed;
    protected transient Content _leastRecentlyUsed;

    public ResourceCache(MimeTypes mimeTypes) {
        this._mimeTypes = mimeTypes;
    }

    public int getCachedSize() {
        return this._cachedSize;
    }

    public int getCachedFiles() {
        return this._cachedFiles;
    }

    public int getMaxCachedFileSize() {
        return this._maxCachedFileSize;
    }

    public void setMaxCachedFileSize(int maxCachedFileSize) {
        this._maxCachedFileSize = maxCachedFileSize;
        this.flushCache();
    }

    public int getMaxCacheSize() {
        return this._maxCacheSize;
    }

    public void setMaxCacheSize(int maxCacheSize) {
        this._maxCacheSize = maxCacheSize;
        this.flushCache();
    }

    public int getMaxCachedFiles() {
        return this._maxCachedFiles;
    }

    public void setMaxCachedFiles(int maxCachedFiles) {
        this._maxCachedFiles = maxCachedFiles;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void flushCache() {
        if (this._cache != null) {
            ResourceCache resourceCache = this;
            synchronized (resourceCache) {
                ArrayList values2 = new ArrayList(this._cache.values());
                Iterator iter = values2.iterator();
                while (iter.hasNext()) {
                    Content content = (Content)iter.next();
                    content.invalidate();
                }
                this._cache.clear();
                this._cachedSize = 0;
                this._cachedFiles = 0;
                this._mostRecentlyUsed = null;
                this._leastRecentlyUsed = null;
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public Content lookup(String pathInContext, ResourceFactory factory) throws IOException {
        Content content = null;
        Map map2 = this._cache;
        synchronized (map2) {
            content = (Content)this._cache.get(pathInContext);
            if (content != null && content.isValid()) {
                return content;
            }
        }
        Resource resource = factory.getResource(pathInContext);
        return this.load(pathInContext, resource);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public Content lookup(String pathInContext, Resource resource) throws IOException {
        Content content = null;
        Map map2 = this._cache;
        synchronized (map2) {
            content = (Content)this._cache.get(pathInContext);
            if (content != null && content.isValid()) {
                return content;
            }
        }
        return this.load(pathInContext, resource);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private Content load(String pathInContext, Resource resource) throws IOException {
        long len;
        Content content = null;
        if (resource != null && resource.exists() && !resource.isDirectory() && (len = resource.length()) > 0L && len < (long)this._maxCachedFileSize && len < (long)this._maxCacheSize) {
            content = new Content(resource);
            this.fill(content);
            Map map2 = this._cache;
            synchronized (map2) {
                Content content2 = (Content)this._cache.get(pathInContext);
                if (content2 != null) {
                    content.release();
                    return content2;
                }
                int must_be_smaller_than = this._maxCacheSize - (int)len;
                while (this._cachedSize > must_be_smaller_than || this._maxCachedFiles > 0 && this._cachedFiles >= this._maxCachedFiles) {
                    this._leastRecentlyUsed.invalidate();
                }
                content.cache(pathInContext);
                return content;
            }
        }
        return null;
    }

    public synchronized void doStart() throws Exception {
        this._cache = new HashMap();
        this._cachedSize = 0;
        this._cachedFiles = 0;
    }

    public void doStop() throws InterruptedException {
        this.flushCache();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected void fill(Content content) throws IOException {
        try {
            InputStream in = content.getResource().getInputStream();
            int len = (int)content.getResource().length();
            ByteArrayBuffer buffer = new ByteArrayBuffer(len);
            buffer.readFrom(in, len);
            in.close();
            content.setBuffer(buffer);
        }
        finally {
            content.getResource().release();
        }
    }

    public class Content
    implements HttpContent {
        String _key;
        Resource _resource;
        long _lastModified;
        Content _prev;
        Content _next;
        Buffer _lastModifiedBytes;
        Buffer _contentType;
        Buffer _buffer;

        Content(Resource resource) {
            this._resource = resource;
            this._next = this;
            this._prev = this;
            this._contentType = ResourceCache.this._mimeTypes.getMimeByExtension(this._resource.toString());
            this._lastModified = resource.lastModified();
        }

        void cache(String pathInContext) {
            this._key = pathInContext;
            this._next = ResourceCache.this._mostRecentlyUsed;
            ResourceCache.this._mostRecentlyUsed = this;
            if (this._next != null) {
                this._next._prev = this;
            }
            this._prev = null;
            if (ResourceCache.this._leastRecentlyUsed == null) {
                ResourceCache.this._leastRecentlyUsed = this;
            }
            ResourceCache.this._cache.put(this._key, this);
            ResourceCache.this._cachedSize += this._buffer.length();
            ++ResourceCache.this._cachedFiles;
            if (this._lastModified != -1L) {
                this._lastModifiedBytes = new ByteArrayBuffer(HttpFields.formatDate(this._lastModified, false));
            }
        }

        public String getKey() {
            return this._key;
        }

        public boolean isCached() {
            return this._key != null;
        }

        public Resource getResource() {
            return this._resource;
        }

        boolean isValid() {
            if (this._lastModified == this._resource.lastModified()) {
                if (ResourceCache.this._mostRecentlyUsed != this) {
                    Content tp = this._prev;
                    Content tn = this._next;
                    this._next = ResourceCache.this._mostRecentlyUsed;
                    ResourceCache.this._mostRecentlyUsed = this;
                    if (this._next != null) {
                        this._next._prev = this;
                    }
                    this._prev = null;
                    if (tp != null) {
                        tp._next = tn;
                    }
                    if (tn != null) {
                        tn._prev = tp;
                    }
                    if (ResourceCache.this._leastRecentlyUsed == this && tp != null) {
                        ResourceCache.this._leastRecentlyUsed = tp;
                    }
                }
                return true;
            }
            this.invalidate();
            return false;
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void invalidate() {
            Content content = this;
            synchronized (content) {
                ResourceCache.this._cache.remove(this._key);
                this._key = null;
                ResourceCache.this._cachedSize -= this._buffer.length();
                --ResourceCache.this._cachedFiles;
                if (ResourceCache.this._mostRecentlyUsed == this) {
                    ResourceCache.this._mostRecentlyUsed = this._next;
                } else {
                    this._prev._next = this._next;
                }
                if (ResourceCache.this._leastRecentlyUsed == this) {
                    ResourceCache.this._leastRecentlyUsed = this._prev;
                } else {
                    this._next._prev = this._prev;
                }
                this._prev = null;
                this._next = null;
                if (this._resource != null) {
                    this._resource.release();
                }
                this._resource = null;
            }
        }

        public Buffer getLastModified() {
            return this._lastModifiedBytes;
        }

        public Buffer getContentType() {
            return this._contentType;
        }

        public void setContentType(Buffer type2) {
            this._contentType = type2;
        }

        public void release() {
        }

        public Buffer getBuffer() {
            if (this._buffer == null) {
                return null;
            }
            return new View(this._buffer);
        }

        public void setBuffer(Buffer buffer) {
            this._buffer = buffer;
        }

        public long getContentLength() {
            if (this._buffer == null) {
                if (this._resource != null) {
                    return this._resource.length();
                }
                return -1L;
            }
            return this._buffer.length();
        }

        public InputStream getInputStream() throws IOException {
            return this._resource.getInputStream();
        }
    }
}

