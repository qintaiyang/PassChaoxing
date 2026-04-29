package com.huawei.hms.scankit.p319p;

import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.w1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27789w1 {

    /* renamed from: a */
    private final byte[] f104822a;

    /* renamed from: b */
    private int f104823b;

    /* renamed from: c */
    private final String f104824c;

    /* renamed from: d */
    private final List<byte[]> f104825d;

    /* renamed from: e */
    private final String f104826e;

    /* renamed from: f */
    private Integer f104827f;

    /* renamed from: g */
    private Integer f104828g;

    /* renamed from: h */
    private Object f104829h;

    /* renamed from: i */
    private final int f104830i;

    /* renamed from: j */
    private final int f104831j;

    public C27789w1(byte[] bArr, String str, List<byte[]> list, String str2) {
        this(bArr, str, list, str2, -1, -1);
    }

    /* renamed from: a */
    public int m112197a() {
        return this.f104823b;
    }

    /* renamed from: b */
    public void m112202b(Integer num) {
        this.f104827f = num;
    }

    public C27789w1(byte[] bArr, String str, List<byte[]> list, String str2, int i11, int i12) {
        this.f104822a = bArr;
        this.f104823b = bArr == null ? 0 : bArr.length * 8;
        this.f104824c = str;
        this.f104825d = list;
        this.f104826e = str2;
        this.f104830i = i12;
        this.f104831j = i11;
    }

    /* renamed from: a */
    public void m112198a(int i11) {
        this.f104823b = i11;
    }

    /* renamed from: b */
    public Object m112201b() {
        return this.f104829h;
    }

    /* renamed from: c */
    public byte[] m112203c() {
        return this.f104822a;
    }

    /* renamed from: d */
    public String m112204d() {
        return this.f104824c;
    }

    /* renamed from: a */
    public void m112199a(Integer num) {
        this.f104828g = num;
    }

    /* renamed from: a */
    public void m112200a(Object obj) {
        this.f104829h = obj;
    }
}
