package com.ksyun.media.streamer.framework;

import com.ksyun.media.streamer.framework.AVFrameBase;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class PinAdapter<T extends AVFrameBase> {
    public SrcPin<T> mSrcPin = mo114233a();
    public SinkPin<T> mSinkPin = (SinkPin<T>) new SinkPin<T>() { // from class: com.ksyun.media.streamer.framework.PinAdapter.1
        @Override // com.ksyun.media.streamer.framework.SinkPin
        public void onFormatChanged(Object obj) {
            PinAdapter.this.mSrcPin.onFormatChanged(obj);
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        public void onFrameAvailable(T t11) {
            PinAdapter.this.mSrcPin.onFrameAvailable(t11);
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        public void onDisconnect(boolean z11) {
            super.onDisconnect(z11);
            PinAdapter.this.onDisconnect(z11);
            if (z11) {
                PinAdapter.this.mSrcPin.disconnect(true);
            }
        }
    };

    /* renamed from: a */
    public SrcPin<T> mo114233a() {
        return new SrcPin<>();
    }

    public void onDisconnect(boolean z11) {
    }
}
