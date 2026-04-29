package com.huawei.hms.scankit.p319p;

import u20.InterfaceC40426f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.o3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27717o3 {

    /* renamed from: h */
    public static final C27717o3 f104545h = new C27717o3(InterfaceC40426f.f147437C, 4096, 1);

    /* renamed from: i */
    public static final C27717o3 f104546i = new C27717o3(1033, 1024, 1);

    /* renamed from: j */
    public static final C27717o3 f104547j;

    /* renamed from: k */
    public static final C27717o3 f104548k;

    /* renamed from: l */
    public static final C27717o3 f104549l;

    /* renamed from: m */
    public static final C27717o3 f104550m;

    /* renamed from: n */
    public static final C27717o3 f104551n;

    /* renamed from: o */
    public static final C27717o3 f104552o;

    /* renamed from: a */
    private final int[] f104553a;

    /* renamed from: b */
    private final int[] f104554b;

    /* renamed from: c */
    private final C27727p3 f104555c;

    /* renamed from: d */
    private final C27727p3 f104556d;

    /* renamed from: e */
    private final int f104557e;

    /* renamed from: f */
    private final int f104558f;

    /* renamed from: g */
    private final int f104559g;

    /* renamed from: a */
    public static int m111776a(int i11, int i12) {
        return i11 ^ i12;
    }

    /* renamed from: b */
    public C27727p3 m111780b() {
        return this.f104556d;
    }

    /* renamed from: c */
    public int m111783c(int i11) {
        if (i11 != 0) {
            return this.f104554b[i11];
        }
        throw new IllegalArgumentException();
    }

    static {
        C27717o3 c27717o3 = new C27717o3(67, 64, 1);
        f104547j = c27717o3;
        f104548k = new C27717o3(19, 16, 1);
        f104549l = new C27717o3(285, 256, 0);
        C27717o3 c27717o32 = new C27717o3(301, 256, 1);
        f104550m = c27717o32;
        f104551n = c27717o32;
        f104552o = c27717o3;
    }

    /* renamed from: a */
    public int m111778a(int i11) {
        if (C27795w7.m112305a(this.f104553a, i11)) {
            return this.f104553a[i11];
        }
        return -1;
    }

    /* renamed from: b */
    public C27727p3 m111781b(int i11, int i12) {
        if (i11 < 0) {
            throw new IllegalArgumentException();
        }
        if (i12 == 0) {
            return this.f104555c;
        }
        int[] iArr = new int[i11 + 1];
        iArr[0] = i12;
        return new C27727p3(this, iArr);
    }

    /* renamed from: d */
    public C27727p3 m111785d() {
        return this.f104555c;
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f104558f) + ',' + this.f104557e + ')';
    }

    public C27717o3(int i11, int i12, int i13) {
        this.f104558f = i11;
        this.f104557e = i12;
        this.f104559g = i13;
        this.f104553a = new int[i12];
        this.f104554b = new int[i12];
        int i14 = 1;
        for (int i15 = 0; i15 < i12; i15++) {
            this.f104553a[i15] = i14;
            i14 *= 2;
            if (i14 >= i12) {
                i14 = (i14 ^ i11) & (i12 - 1);
            }
        }
        for (int i16 = 0; i16 < i12 - 1; i16++) {
            this.f104554b[this.f104553a[i16]] = i16;
        }
        this.f104555c = new C27727p3(this, new int[]{0});
        this.f104556d = new C27727p3(this, new int[]{1});
    }

    /* renamed from: c */
    public int m111784c(int i11, int i12) {
        if (i11 == 0 || i12 == 0) {
            return 0;
        }
        int[] iArr = this.f104553a;
        int[] iArr2 = this.f104554b;
        return iArr[(iArr2[i11] + iArr2[i12]) % (this.f104557e - 1)];
    }

    /* renamed from: a */
    public int m111777a() {
        return this.f104559g;
    }

    /* renamed from: c */
    public int m111782c() {
        return this.f104557e;
    }

    /* renamed from: b */
    public int m111779b(int i11) {
        if (i11 != 0) {
            return this.f104553a[(this.f104557e - this.f104554b[i11]) - 1];
        }
        throw new ArithmeticException();
    }
}
