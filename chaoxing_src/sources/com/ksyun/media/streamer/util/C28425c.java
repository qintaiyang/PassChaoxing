package com.ksyun.media.streamer.util;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.streamer.util.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28425c {

    /* renamed from: a */
    private static final String f108100a = "FpsLimiter";

    /* renamed from: b */
    private static final int f108101b = 15;

    /* renamed from: c */
    private float f108102c;

    /* renamed from: d */
    private long f108103d;

    /* renamed from: e */
    private int f108104e;

    /* renamed from: a */
    public void m114524a(float f11, long j11) {
        this.f108102c = f11;
        this.f108103d = j11;
        this.f108104e = 0;
    }

    /* renamed from: a */
    public boolean m114525a(long j11) {
        float f11 = this.f108104e * 1000;
        float f12 = this.f108102c;
        long j12 = (long) (f11 / f12);
        if (j11 - this.f108103d > j12 + (1000.0f / f12)) {
            this.f108103d = j11;
            this.f108104e = 0;
            j12 = 0;
        }
        if (j11 - this.f108103d < j12 - 15) {
            return true;
        }
        this.f108104e++;
        return false;
    }
}
