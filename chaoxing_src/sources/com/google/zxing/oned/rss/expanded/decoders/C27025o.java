package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.rss.expanded.decoders.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27025o extends AbstractC27026p {

    /* renamed from: d */
    public static final int f101765d = 10;

    /* renamed from: b */
    public final int f101766b;

    /* renamed from: c */
    public final int f101767c;

    /* renamed from: b */
    public int m108716b() {
        return this.f101766b;
    }

    /* renamed from: c */
    public int m108717c() {
        return this.f101767c;
    }

    /* renamed from: d */
    public int m108718d() {
        return (this.f101766b * 10) + this.f101767c;
    }

    /* renamed from: e */
    public boolean m108719e() {
        return this.f101766b == 10;
    }

    /* renamed from: f */
    public boolean m108720f() {
        return this.f101767c == 10;
    }

    public C27025o(int i11, int i12, int i13) throws FormatException {
        super(i11);
        if (i12 >= 0 && i12 <= 10 && i13 >= 0 && i13 <= 10) {
            this.f101766b = i12;
            this.f101767c = i13;
            return;
        }
        throw FormatException.getFormatInstance();
    }
}
