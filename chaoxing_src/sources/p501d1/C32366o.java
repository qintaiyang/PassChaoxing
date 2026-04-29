package p501d1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d1.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32366o {

    /* renamed from: j */
    public static final int f125089j = 1;

    /* renamed from: k */
    public static final int f125090k = 2;

    /* renamed from: l */
    public static final int f125091l = 4;

    /* renamed from: m */
    public static final int f125092m = 8;

    /* renamed from: n */
    public static final int f125093n = 6;

    /* renamed from: o */
    public static final int f125094o = -268435456;

    /* renamed from: p */
    public static final int f125095p = 268435456;

    /* renamed from: q */
    public static final int f125096q = 536870912;

    /* renamed from: r */
    public static final int f125097r = 268435455;

    /* renamed from: s */
    public static final C32366o f125098s = new C32366o();

    /* renamed from: a */
    public Object f125099a;

    /* renamed from: b */
    public short f125100b;

    /* renamed from: c */
    public int f125101c;

    /* renamed from: d */
    public int[] f125102d;

    /* renamed from: e */
    public short f125103e;

    /* renamed from: f */
    public C32365n f125104f;

    /* renamed from: g */
    public C32366o f125105g;

    /* renamed from: h */
    public C32363l f125106h;

    /* renamed from: i */
    public C32366o f125107i;

    /* renamed from: a */
    public final void m131884a(int i11, int i12, int i13) {
        if (this.f125102d == null) {
            this.f125102d = new int[6];
        }
        int[] iArr = this.f125102d;
        int i14 = iArr[0];
        if (i14 + 2 >= iArr.length) {
            int[] iArr2 = new int[iArr.length + 6];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.f125102d = iArr2;
        }
        int[] iArr3 = this.f125102d;
        iArr3[i14 + 1] = i11;
        int i15 = i14 + 2;
        iArr3[i15] = i12 | i13;
        iArr3[0] = i15;
    }

    /* renamed from: b */
    public final C32366o m131885b() {
        C32365n c32365n = this.f125104f;
        return c32365n == null ? this : c32365n.f125080a;
    }

    /* renamed from: c */
    public final void m131886c(C32359h c32359h, int i11, boolean z11) {
        if ((this.f125100b & 4) != 0) {
            if (z11) {
                c32359h.m131849h(this.f125101c - i11);
                return;
            } else {
                c32359h.m131851j(this.f125101c - i11);
                return;
            }
        }
        if (z11) {
            m131884a(i11, 536870912, c32359h.f124993b);
            c32359h.m131849h(-1);
        } else {
            m131884a(i11, 268435456, c32359h.f124993b);
            c32359h.m131851j(-1);
        }
    }

    /* renamed from: d */
    public final boolean m131887d(byte[] bArr, int i11) {
        this.f125100b = (short) (this.f125100b | 4);
        this.f125101c = i11;
        int[] iArr = this.f125102d;
        boolean z11 = false;
        if (iArr == null) {
            return false;
        }
        for (int i12 = iArr[0]; i12 > 0; i12 -= 2) {
            int[] iArr2 = this.f125102d;
            int i13 = iArr2[i12 - 1];
            int i14 = iArr2[i12];
            int i15 = i11 - i13;
            int i16 = 268435455 & i14;
            if ((i14 & f125094o) == 268435456) {
                if (i15 < -32768 || i15 > 32767) {
                    int i17 = bArr[i13] & 255;
                    if (i17 < 198) {
                        bArr[i13] = (byte) (i17 + 49);
                    } else {
                        bArr[i13] = (byte) (i17 + 20);
                    }
                    z11 = true;
                }
                bArr[i16] = (byte) (i15 >>> 8);
                bArr[i16 + 1] = (byte) i15;
            } else {
                bArr[i16] = (byte) (i15 >>> 24);
                bArr[i16 + 1] = (byte) (i15 >>> 16);
                bArr[i16 + 2] = (byte) (i15 >>> 8);
                bArr[i16 + 3] = (byte) i15;
            }
        }
        return z11;
    }
}
