package com.ksyun.media.streamer.framework;

import com.ksyun.media.streamer.framework.AVFrameBase;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class SinkPin<T extends AVFrameBase> {
    protected boolean mIsConnected = false;
    protected List<SrcPin<T>> mSrcPins = new LinkedList();

    public synchronized void onConnected() {
        this.mIsConnected = true;
    }

    public synchronized void onDisconnect(boolean z11) {
        this.mIsConnected = false;
    }

    public abstract void onFormatChanged(Object obj);

    public abstract void onFrameAvailable(T t11);

    public boolean isConnected() {
        return this.mIsConnected;
    }

    public synchronized void onConnected(SrcPin<T> srcPin) {
        if (this.mSrcPins.contains(srcPin)) {
            return;
        }
        this.mSrcPins.add(srcPin);
        onConnected();
    }

    public synchronized void onDisconnect(SrcPin<T> srcPin, boolean z11) {
        this.mSrcPins.remove(srcPin);
        if (this.mSrcPins.isEmpty()) {
            onDisconnect(z11);
        }
    }
}
