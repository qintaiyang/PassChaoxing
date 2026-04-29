package p970tx;

import sx.C40104a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tx.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C40386b {

    /* renamed from: f */
    public static final C40386b f147144f = new C40386b(C40104a.f146165a, 3);

    /* renamed from: a */
    public final int[] f147145a;

    /* renamed from: b */
    public final int[] f147146b;

    /* renamed from: c */
    public final C40387c f147147c;

    /* renamed from: d */
    public final C40387c f147148d;

    /* renamed from: e */
    public final int f147149e;

    /* renamed from: a */
    public int m164005a(int i11, int i12) {
        return (i11 + i12) % this.f147149e;
    }

    /* renamed from: b */
    public C40387c m164006b(int i11, int i12) {
        if (i11 < 0) {
            throw new IllegalArgumentException();
        }
        if (i12 == 0) {
            return this.f147147c;
        }
        int[] iArr = new int[i11 + 1];
        iArr[0] = i12;
        return new C40387c(this, iArr);
    }

    /* renamed from: c */
    public int m164007c(int i11) {
        return this.f147145a[i11];
    }

    /* renamed from: d */
    public C40387c m164008d() {
        return this.f147148d;
    }

    /* renamed from: e */
    public int m164009e() {
        return this.f147149e;
    }

    /* renamed from: f */
    public C40387c m164010f() {
        return this.f147147c;
    }

    /* renamed from: g */
    public int m164011g(int i11) {
        if (i11 != 0) {
            return this.f147145a[(this.f147149e - this.f147146b[i11]) - 1];
        }
        throw new ArithmeticException();
    }

    /* renamed from: h */
    public int m164012h(int i11) {
        if (i11 != 0) {
            return this.f147146b[i11];
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: i */
    public int m164013i(int i11, int i12) {
        if (i11 == 0 || i12 == 0) {
            return 0;
        }
        int[] iArr = this.f147145a;
        int[] iArr2 = this.f147146b;
        return iArr[(iArr2[i11] + iArr2[i12]) % (this.f147149e - 1)];
    }

    /* renamed from: j */
    public int m164014j(int i11, int i12) {
        int i13 = this.f147149e;
        return ((i11 + i13) - i12) % i13;
    }

    public C40386b(int i11, int i12) {
        this.f147149e = i11;
        this.f147145a = new int[i11];
        this.f147146b = new int[i11];
        int i13 = 1;
        for (int i14 = 0; i14 < i11; i14++) {
            this.f147145a[i14] = i13;
            i13 = (i13 * i12) % i11;
        }
        for (int i15 = 0; i15 < i11 - 1; i15++) {
            this.f147146b[this.f147145a[i15]] = i15;
        }
        this.f147147c = new C40387c(this, new int[]{0});
        this.f147148d = new C40387c(this, new int[]{1});
    }
}
