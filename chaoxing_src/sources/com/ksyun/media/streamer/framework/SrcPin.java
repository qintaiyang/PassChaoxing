package com.ksyun.media.streamer.framework;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ksyun.media.streamer.framework.AVFrameBase;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SrcPin<T extends AVFrameBase> {

    /* renamed from: b */
    protected List<SinkPin<T>> f107839b = new LinkedList();

    /* renamed from: c */
    protected Map<SinkPin, Boolean> f107840c = new LinkedHashMap();

    /* renamed from: d */
    protected Object f107841d;

    public synchronized void connect(@NonNull SinkPin<T> sinkPin) {
        if (this.f107839b.contains(sinkPin)) {
            return;
        }
        this.f107839b.add(sinkPin);
        this.f107840c.put(sinkPin, Boolean.FALSE);
        sinkPin.onConnected(this);
    }

    public synchronized void disconnect(boolean z11) {
        disconnect(null, z11);
    }

    public synchronized boolean isConnected() {
        return !this.f107839b.isEmpty();
    }

    public synchronized void onFormatChanged(Object obj) {
        this.f107841d = obj;
        for (SinkPin<T> sinkPin : this.f107839b) {
            sinkPin.onFormatChanged(obj);
            this.f107840c.put(sinkPin, Boolean.TRUE);
        }
    }

    public synchronized void onFrameAvailable(T t11) {
        try {
            for (SinkPin<T> sinkPin : this.f107839b) {
                if (!this.f107840c.get(sinkPin).booleanValue()) {
                    sinkPin.onFormatChanged(this.f107841d);
                    this.f107840c.put(sinkPin, Boolean.TRUE);
                }
                sinkPin.onFrameAvailable(t11);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void disconnect(@Nullable SinkPin<T> sinkPin, boolean z11) {
        try {
            if (sinkPin != null) {
                sinkPin.onDisconnect(this, z11);
                this.f107839b.remove(sinkPin);
                this.f107840c.remove(sinkPin);
            } else {
                Iterator<SinkPin<T>> it = this.f107839b.iterator();
                while (it.hasNext()) {
                    it.next().onDisconnect(this, z11);
                }
                this.f107839b.clear();
                this.f107840c.clear();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
