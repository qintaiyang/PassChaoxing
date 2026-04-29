package com.huawei.hms.scankit.p319p;

import sx.C40104a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.w4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27792w4 {

    /* renamed from: f */
    public static final C27792w4 f104868f = new C27792w4(C40104a.f146165a, 3);

    /* renamed from: a */
    private final int[] f104869a;

    /* renamed from: b */
    private final int[] f104870b;

    /* renamed from: c */
    private final C27801x4 f104871c;

    /* renamed from: d */
    private final C27801x4 f104872d;

    /* renamed from: e */
    private final int f104873e;

    /* renamed from: a */
    public C27801x4 m112267a() {
        return this.f104872d;
    }

    /* renamed from: b */
    public C27801x4 m112270b(int i11, int i12) {
        if (i11 < 0) {
            throw new IllegalArgumentException();
        }
        if (i12 == 0) {
            return this.f104871c;
        }
        int[] iArr = new int[i11 + 1];
        iArr[0] = i12;
        return new C27801x4(this, iArr);
    }

    /* renamed from: c */
    public C27801x4 m112273c() {
        return this.f104871c;
    }

    /* renamed from: a */
    public int m112266a(int i11, int i12) {
        return (i11 + i12) % this.f104873e;
    }

    /* renamed from: c */
    public int m112271c(int i11) {
        if (i11 != 0) {
            return this.f104870b[i11];
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: d */
    public int m112274d(int i11, int i12) {
        int i13 = this.f104873e;
        return ((i11 + i13) - i12) % i13;
    }

    private C27792w4(int i11, int i12) {
        this.f104873e = i11;
        this.f104869a = new int[i11];
        this.f104870b = new int[i11];
        int i13 = 1;
        for (int i14 = 0; i14 < i11; i14++) {
            this.f104869a[i14] = i13;
            i13 = (i13 * i12) % i11;
        }
        for (int i15 = 0; i15 < i11 - 1; i15++) {
            this.f104870b[this.f104869a[i15]] = i15;
        }
        this.f104871c = new C27801x4(this, new int[]{0});
        this.f104872d = new C27801x4(this, new int[]{1});
    }

    /* renamed from: a */
    public int m112265a(int i11) {
        return this.f104869a[i11];
    }

    /* renamed from: c */
    public int m112272c(int i11, int i12) {
        if (i11 <= 0 || i12 <= 0) {
            return 0;
        }
        int[] iArr = this.f104869a;
        int[] iArr2 = this.f104870b;
        return iArr[(iArr2[i11] + iArr2[i12]) % (this.f104873e - 1)];
    }

    /* renamed from: b */
    public int m112269b(int i11) {
        if (i11 != 0) {
            return this.f104869a[(this.f104873e - this.f104870b[i11]) - 1];
        }
        throw new ArithmeticException();
    }

    /* renamed from: b */
    public int m112268b() {
        return this.f104873e;
    }
}
