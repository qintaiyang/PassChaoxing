package com.ksyun.media.streamer.filter;

import androidx.activity.C0264s;
import com.ksyun.media.streamer.framework.AVFrameBase;
import com.ksyun.media.streamer.framework.SinkPin;
import com.ksyun.media.streamer.framework.SrcPin;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AVPtsFilter<T extends AVFrameBase> {

    /* renamed from: a */
    private static final boolean f107476a = false;

    /* renamed from: b */
    private static final String f107477b = "AVPtsFilter";

    /* renamed from: c */
    private long f107478c = 0;

    /* renamed from: d */
    private float f107479d = 1.0f;

    /* renamed from: e */
    private float f107480e = 1.0f;
    public SrcPin<T> mSrcPin = new SrcPin<>();
    public SinkPin<T> mSinkPin = new PTSFilterSinkPin();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class PTSFilterSinkPin extends SinkPin<T> {
        public PTSFilterSinkPin() {
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        public void onFormatChanged(Object obj) {
            AVPtsFilter.this.mSrcPin.onFormatChanged(obj);
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        public void onDisconnect(boolean z11) {
            super.onDisconnect(z11);
            AVPtsFilter.this.onDisconnect(z11);
            if (z11) {
                AVPtsFilter.this.mSrcPin.disconnect(true);
            }
        }

        @Override // com.ksyun.media.streamer.framework.SinkPin
        public void onFrameAvailable(T t11) {
            if (C0264s.m968a(t11)) {
                t11.pts = AVPtsFilter.this.m114152a(t11.pts);
            }
            AVPtsFilter.this.mSrcPin.onFrameAvailable(t11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public long m114152a(long j11) {
        long j12;
        if (this.f107479d != 1.0d) {
            j12 = this.f107478c;
            if (j12 == 0) {
                this.f107478c = j11;
                return j11;
            }
            j11 = (long) ((j11 - j12) * this.f107480e);
        } else {
            j12 = this.f107478c;
        }
        return j11 + j12;
    }

    public long getPtsOffset() {
        return this.f107478c;
    }

    public void setPtsOffSet(long j11) {
        this.f107478c = j11;
    }

    public void setSpeed(float f11) {
        this.f107479d = f11;
        this.f107480e = 1.0f / f11;
    }

    public void onDisconnect(boolean z11) {
    }
}
