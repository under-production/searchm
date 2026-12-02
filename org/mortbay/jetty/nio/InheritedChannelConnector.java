/*
 * Decompiled with CFR 0.152.
 */
package org.mortbay.jetty.nio;

import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.channels.Channel;
import java.nio.channels.ServerSocketChannel;
import org.mortbay.jetty.nio.SelectChannelConnector;
import org.mortbay.log.Log;

public class InheritedChannelConnector
extends SelectChannelConnector {
    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void open() throws IOException {
        InheritedChannelConnector inheritedChannelConnector = this;
        synchronized (inheritedChannelConnector) {
            try {
                Channel channel;
                Method m = System.class.getMethod("inheritedChannel", null);
                if (m != null && (channel = (Channel)m.invoke(null, null)) instanceof ServerSocketChannel) {
                    this._acceptChannel = (ServerSocketChannel)channel;
                }
                if (this._acceptChannel != null) {
                    this._acceptChannel.configureBlocking(false);
                }
            }
            catch (Exception e) {
                Log.warn(e);
            }
            if (this._acceptChannel != null) {
                throw new IOException("No System.inheritedChannel()");
            }
            super.open();
        }
    }
}

