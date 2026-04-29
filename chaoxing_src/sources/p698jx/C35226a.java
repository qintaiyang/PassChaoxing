package p698jx;

import u20.InterfaceC40426f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: jx.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C35226a {

    /* renamed from: h */
    public static final C35226a f133064h = new C35226a(InterfaceC40426f.f147437C, 4096, 1);

    /* renamed from: i */
    public static final C35226a f133065i = new C35226a(1033, 1024, 1);

    /* renamed from: j */
    public static final C35226a f133066j;

    /* renamed from: k */
    public static final C35226a f133067k;

    /* renamed from: l */
    public static final C35226a f133068l;

    /* renamed from: m */
    public static final C35226a f133069m;

    /* renamed from: n */
    public static final C35226a f133070n;

    /* renamed from: o */
    public static final C35226a f133071o;

    /* renamed from: a */
    public final int[] f133072a;

    /* renamed from: b */
    public final int[] f133073b;

    /* renamed from: c */
    public final C35227b f133074c;

    /* renamed from: d */
    public final C35227b f133075d;

    /* renamed from: e */
    public final int f133076e;

    /* renamed from: f */
    public final int f133077f;

    /* renamed from: g */
    public final int f133078g;

    /* renamed from: a */
    public static int m140159a(int i11, int i12) {
        return i11 ^ i12;
    }

    static {
        C35226a c35226a = new C35226a(67, 64, 1);
        f133066j = c35226a;
        f133067k = new C35226a(19, 16, 1);
        f133068l = new C35226a(285, 256, 0);
        C35226a c35226a2 = new C35226a(301, 256, 1);
        f133069m = c35226a2;
        f133070n = c35226a2;
        f133071o = c35226a;
    }

    /* renamed from: b */
    public C35227b m140160b(int i11, int i12) {
        if (i11 < 0) {
            throw new IllegalArgumentException();
        }
        if (i12 == 0) {
            return this.f133074c;
        }
        int[] iArr = new int[i11 + 1];
        iArr[0] = i12;
        return new C35227b(this, iArr);
    }

    /* renamed from: c */
    public int m140161c(int i11) {
        return this.f133072a[i11];
    }

    /* renamed from: d */
    public int m140162d() {
        return this.f133078g;
    }

    /* renamed from: e */
    public C35227b m140163e() {
        return this.f133075d;
    }

    /* renamed from: f */
    public int m140164f() {
        return this.f133076e;
    }

    /* renamed from: g */
    public C35227b m140165g() {
        return this.f133074c;
    }

    /* renamed from: h */
    public int m140166h(int i11) {
        if (i11 != 0) {
            return this.f133072a[(this.f133076e - this.f133073b[i11]) - 1];
        }
        throw new ArithmeticException();
    }

    /* renamed from: i */
    public int m140167i(int i11) {
        if (i11 != 0) {
            return this.f133073b[i11];
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: j */
    public int m140168j(int i11, int i12) {
        if (i11 == 0 || i12 == 0) {
            return 0;
        }
        int[] iArr = this.f133072a;
        int[] iArr2 = this.f133073b;
        return iArr[(iArr2[i11] + iArr2[i12]) % (this.f133076e - 1)];
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f133077f) + ',' + this.f133076e + ')';
    }

    public C35226a(int i11, int i12, int i13) {
        this.f133077f = i11;
        this.f133076e = i12;
        this.f133078g = i13;
        this.f133072a = new int[i12];
        this.f133073b = new int[i12];
        int i14 = 1;
        for (int i15 = 0; i15 < i12; i15++) {
            this.f133072a[i15] = i14;
            i14 *= 2;
            if (i14 >= i12) {
                i14 = (i14 ^ i11) & (i12 - 1);
            }
        }
        for (int i16 = 0; i16 < i12 - 1; i16++) {
            this.f133073b[this.f133072a[i16]] = i16;
        }
        this.f133074c = new C35227b(this, new int[]{0});
        this.f133075d = new C35227b(this, new int[]{1});
    }
}
