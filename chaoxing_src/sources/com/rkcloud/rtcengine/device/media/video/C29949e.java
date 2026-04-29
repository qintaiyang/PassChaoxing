package com.rkcloud.rtcengine.device.media.video;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.rkcloud.rtcengine.device.media.video.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29949e {

    /* renamed from: a */
    public final int f113723a;

    /* renamed from: b */
    public final int f113724b;

    /* renamed from: c */
    public final int f113725c;

    /* renamed from: d */
    public final int f113726d;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C29949e)) {
            return false;
        }
        C29949e c29949e = (C29949e) obj;
        return this.f113723a == c29949e.f113723a && this.f113724b == c29949e.f113724b && this.f113725c == c29949e.f113725c && this.f113726d == c29949e.f113726d;
    }

    /* renamed from: a */
    public final int m121338a() {
        return this.f113725c;
    }

    /* renamed from: b */
    public final int m121339b() {
        return this.f113724b;
    }

    /* renamed from: c */
    public final int m121340c() {
        return this.f113726d;
    }

    /* renamed from: d */
    public final int m121341d() {
        return this.f113723a * this.f113724b;
    }

    public int hashCode() {
        return (((((this.f113723a * 31) + this.f113724b) * 31) + this.f113725c) * 31) + this.f113726d;
    }

    public String toString() {
        return "EncodeSize(width=" + this.f113723a + ", height=" + this.f113724b + ", fps=" + this.f113725c + ", maxBps=" + this.f113726d + ")";
    }

    public C29949e(int i11, int i12, int i13, int i14) {
        this.f113723a = i11;
        this.f113724b = i12;
        this.f113725c = i13;
        this.f113726d = i14;
    }
}
