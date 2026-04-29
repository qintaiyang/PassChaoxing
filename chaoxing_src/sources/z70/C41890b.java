package z70;

import e80.C32760j0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z70.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C41890b {

    /* renamed from: b */
    public static final int[] f152001b = new int[256];

    /* renamed from: a */
    public final int[] f152002a = new int[3];

    static {
        for (int i11 = 0; i11 < 256; i11++) {
            int i12 = i11;
            for (int i13 = 0; i13 < 8; i13++) {
                i12 = (i12 & 1) == 1 ? (i12 >>> 1) ^ (-306674912) : i12 >>> 1;
            }
            f152001b[i11] = i12;
        }
    }

    /* renamed from: a */
    public final int m169346a(int i11, byte b11) {
        return f152001b[(i11 ^ b11) & 255] ^ (i11 >>> 8);
    }

    /* renamed from: b */
    public byte m169347b() {
        int i11 = this.f152002a[2] | 2;
        return (byte) ((i11 * (i11 ^ 1)) >>> 8);
    }

    /* renamed from: c */
    public void m169348c(char[] cArr, boolean z11) {
        int[] iArr = this.f152002a;
        iArr[0] = 305419896;
        iArr[1] = 591751049;
        iArr[2] = 878082192;
        for (byte b11 : C32760j0.m133211a(cArr, z11)) {
            m169349d((byte) (b11 & 255));
        }
    }

    /* renamed from: d */
    public void m169349d(byte b11) {
        int[] iArr = this.f152002a;
        iArr[0] = m169346a(iArr[0], b11);
        int[] iArr2 = this.f152002a;
        int i11 = iArr2[1] + (iArr2[0] & 255);
        iArr2[1] = i11;
        int i12 = (i11 * 134775813) + 1;
        iArr2[1] = i12;
        iArr2[2] = m169346a(iArr2[2], (byte) (i12 >> 24));
    }
}
