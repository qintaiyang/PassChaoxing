package p179d1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d1.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5684o {

    /* renamed from: j */
    public static final int f17432j = 1;

    /* renamed from: k */
    public static final int f17433k = 2;

    /* renamed from: l */
    public static final int f17434l = 4;

    /* renamed from: m */
    public static final int f17435m = 8;

    /* renamed from: n */
    public static final int f17436n = 6;

    /* renamed from: o */
    public static final int f17437o = -268435456;

    /* renamed from: p */
    public static final int f17438p = 268435456;

    /* renamed from: q */
    public static final int f17439q = 536870912;

    /* renamed from: r */
    public static final int f17440r = 268435455;

    /* renamed from: s */
    public static final C5684o f17441s = new C5684o();

    /* renamed from: a */
    public Object f17442a;

    /* renamed from: b */
    public short f17443b;

    /* renamed from: c */
    public int f17444c;

    /* renamed from: d */
    public int[] f17445d;

    /* renamed from: e */
    public short f17446e;

    /* renamed from: f */
    public C5683n f17447f;

    /* renamed from: g */
    public C5684o f17448g;

    /* renamed from: h */
    public C5681l f17449h;

    /* renamed from: i */
    public C5684o f17450i;

    /* renamed from: a */
    public final void m19129a(int i9, int i10, int i11) {
        if (this.f17445d == null) {
            this.f17445d = new int[6];
        }
        int[] iArr = this.f17445d;
        int i12 = iArr[0];
        if (i12 + 2 >= iArr.length) {
            int[] iArr2 = new int[iArr.length + 6];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.f17445d = iArr2;
        }
        int[] iArr3 = this.f17445d;
        iArr3[i12 + 1] = i9;
        int i13 = i12 + 2;
        iArr3[i13] = i10 | i11;
        iArr3[0] = i13;
    }

    /* renamed from: b */
    public final C5684o m19130b() {
        C5683n c5683n = this.f17447f;
        return c5683n == null ? this : c5683n.f17423a;
    }

    /* renamed from: c */
    public final void m19131c(C5677h c5677h, int i9, boolean z9) {
        if ((this.f17443b & 4) != 0) {
            if (z9) {
                c5677h.m19094h(this.f17444c - i9);
                return;
            } else {
                c5677h.m19096j(this.f17444c - i9);
                return;
            }
        }
        if (z9) {
            m19129a(i9, 536870912, c5677h.f17336b);
            c5677h.m19094h(-1);
        } else {
            m19129a(i9, f17438p, c5677h.f17336b);
            c5677h.m19096j(-1);
        }
    }

    /* renamed from: d */
    public final boolean m19132d(byte[] bArr, int i9) {
        this.f17443b = (short) (this.f17443b | 4);
        this.f17444c = i9;
        int[] iArr = this.f17445d;
        boolean z9 = false;
        if (iArr == null) {
            return false;
        }
        for (int i10 = iArr[0]; i10 > 0; i10 -= 2) {
            int[] iArr2 = this.f17445d;
            int i11 = iArr2[i10 - 1];
            int i12 = iArr2[i10];
            int i13 = i9 - i11;
            int i14 = 268435455 & i12;
            if ((i12 & f17437o) == 268435456) {
                if (i13 < -32768 || i13 > 32767) {
                    int i15 = bArr[i11] & 255;
                    if (i15 < 198) {
                        bArr[i11] = (byte) (i15 + 49);
                    } else {
                        bArr[i11] = (byte) (i15 + 20);
                    }
                    z9 = true;
                }
                bArr[i14] = (byte) (i13 >>> 8);
                bArr[i14 + 1] = (byte) i13;
            } else {
                bArr[i14] = (byte) (i13 >>> 24);
                bArr[i14 + 1] = (byte) (i13 >>> 16);
                bArr[i14 + 2] = (byte) (i13 >>> 8);
                bArr[i14 + 3] = (byte) i13;
            }
        }
        return z9;
    }
}
