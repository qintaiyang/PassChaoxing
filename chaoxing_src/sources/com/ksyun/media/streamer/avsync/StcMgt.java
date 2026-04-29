package com.ksyun.media.streamer.avsync;

import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class StcMgt {

    /* renamed from: a */
    private static final String f106800a = "StcMgt";

    /* renamed from: b */
    private static final boolean f106801b = true;

    /* renamed from: c */
    private long f106802c;

    /* renamed from: d */
    private long f106803d;

    /* renamed from: e */
    private boolean f106804e;

    /* renamed from: f */
    private long f106805f;

    public void updateStc(long j11) {
        updateStc(System.currentTimeMillis(), j11, false);
    }

    public boolean isValid() {
        return (this.f106802c == Long.MIN_VALUE || this.f106803d == Long.MIN_VALUE) ? false : true;
    }

    public void reset() {
        this.f106802c = Long.MIN_VALUE;
        this.f106803d = Long.MIN_VALUE;
        this.f106804e = false;
        this.f106805f = Long.MIN_VALUE;
    }

    public void updateStc(long j11, boolean z11) {
        updateStc(System.currentTimeMillis(), j11, z11);
    }

    public StcMgt() {
        reset();
    }

    public long getCurrentStc() {
        long jCurrentTimeMillis;
        long j11;
        if (!isValid()) {
            return 0L;
        }
        if (this.f106804e) {
            jCurrentTimeMillis = this.f106805f - this.f106802c;
            j11 = this.f106803d;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis() - this.f106802c;
            j11 = this.f106803d;
        }
        return jCurrentTimeMillis + j11;
    }

    public void pause() {
        if (isValid() && !this.f106804e) {
            this.f106804e = true;
            this.f106805f = System.currentTimeMillis();
        }
    }

    public void start() {
        if (isValid() && this.f106804e) {
            this.f106804e = false;
            this.f106802c += System.currentTimeMillis() - this.f106805f;
        }
    }

    public void updateStc(long j11, long j12) {
        updateStc(j11, j12, false);
    }

    public void updateStc(long j11, long j12, boolean z11) {
        if (!isValid()) {
            long j13 = (j12 - this.f106803d) - (j11 - this.f106802c);
            if (Math.abs(j13) > 5) {
                Log.d(f106800a, "stc update with offset " + j13);
            } else {
                Log.d(f106800a, "stc update with offset " + j13);
            }
        }
        this.f106802c = j11;
        this.f106803d = j12;
        this.f106805f = j11;
        if (z11) {
            this.f106804e = false;
        }
    }
}
