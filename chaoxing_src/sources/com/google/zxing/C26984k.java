package com.google.zxing;

import java.util.EnumMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26984k {

    /* renamed from: a */
    public final String f101619a;

    /* renamed from: b */
    public final byte[] f101620b;

    /* renamed from: c */
    public final int f101621c;

    /* renamed from: d */
    public C26985l[] f101622d;

    /* renamed from: e */
    public final BarcodeFormat f101623e;

    /* renamed from: f */
    public Map<ResultMetadataType, Object> f101624f;

    /* renamed from: g */
    public final long f101625g;

    public C26984k(String str, byte[] bArr, C26985l[] c26985lArr, BarcodeFormat barcodeFormat) {
        this(str, bArr, c26985lArr, barcodeFormat, System.currentTimeMillis());
    }

    public C26984k(String str, byte[] bArr, C26985l[] c26985lArr, BarcodeFormat barcodeFormat, long j11) {
        this(str, bArr, bArr == null ? 0 : bArr.length * 8, c26985lArr, barcodeFormat, j11);
    }

    /* renamed from: a */
    public void m108607a(C26985l[] c26985lArr) {
        C26985l[] c26985lArr2 = this.f101622d;
        if (c26985lArr2 == null) {
            this.f101622d = c26985lArr;
            return;
        }
        if (c26985lArr == null || c26985lArr.length <= 0) {
            return;
        }
        C26985l[] c26985lArr3 = new C26985l[c26985lArr2.length + c26985lArr.length];
        System.arraycopy(c26985lArr2, 0, c26985lArr3, 0, c26985lArr2.length);
        System.arraycopy(c26985lArr, 0, c26985lArr3, c26985lArr2.length, c26985lArr.length);
        this.f101622d = c26985lArr3;
    }

    /* renamed from: b */
    public BarcodeFormat m108608b() {
        return this.f101623e;
    }

    /* renamed from: c */
    public int m108609c() {
        return this.f101621c;
    }

    /* renamed from: d */
    public byte[] m108610d() {
        return this.f101620b;
    }

    /* renamed from: e */
    public Map<ResultMetadataType, Object> m108611e() {
        return this.f101624f;
    }

    /* renamed from: f */
    public C26985l[] m108612f() {
        return this.f101622d;
    }

    /* renamed from: g */
    public String m108613g() {
        return this.f101619a;
    }

    /* renamed from: h */
    public long m108614h() {
        return this.f101625g;
    }

    /* renamed from: i */
    public void m108615i(Map<ResultMetadataType, Object> map) {
        if (map != null) {
            Map<ResultMetadataType, Object> map2 = this.f101624f;
            if (map2 == null) {
                this.f101624f = map;
            } else {
                map2.putAll(map);
            }
        }
    }

    /* renamed from: j */
    public void m108616j(ResultMetadataType resultMetadataType, Object obj) {
        if (this.f101624f == null) {
            this.f101624f = new EnumMap(ResultMetadataType.class);
        }
        this.f101624f.put(resultMetadataType, obj);
    }

    public String toString() {
        return this.f101619a;
    }

    public C26984k(String str, byte[] bArr, int i11, C26985l[] c26985lArr, BarcodeFormat barcodeFormat, long j11) {
        this.f101619a = str;
        this.f101620b = bArr;
        this.f101621c = i11;
        this.f101622d = c26985lArr;
        this.f101623e = barcodeFormat;
        this.f101624f = null;
        this.f101625g = j11;
    }
}
