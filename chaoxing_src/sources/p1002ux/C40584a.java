package p1002ux;

import com.google.zxing.C26953b;
import com.google.zxing.C26985l;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import p637hx.C33702b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ux.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C40584a {

    /* renamed from: c */
    public static final float f148067c = 0.42f;

    /* renamed from: d */
    public static final float f148068d = 0.8f;

    /* renamed from: g */
    public static final int f148071g = 3;

    /* renamed from: h */
    public static final int f148072h = 5;

    /* renamed from: i */
    public static final int f148073i = 25;

    /* renamed from: j */
    public static final int f148074j = 5;

    /* renamed from: k */
    public static final int f148075k = 10;

    /* renamed from: a */
    public static final int[] f148065a = {0, 4, 1, 5};

    /* renamed from: b */
    public static final int[] f148066b = {6, 2, 7, 3};

    /* renamed from: e */
    public static final int[] f148069e = {8, 1, 1, 1, 1, 1, 1, 3};

    /* renamed from: f */
    public static final int[] f148070f = {7, 1, 1, 3, 1, 1, 1, 2, 1};

    /* renamed from: l */
    public static final int[] f148076l = {0, 180, 270, 90};

    /* renamed from: b */
    public static void m165152b(C26985l[] c26985lArr, C26985l[] c26985lArr2, int[] iArr) {
        for (int i11 = 0; i11 < iArr.length; i11++) {
            c26985lArr[iArr[i11]] = c26985lArr2[i11];
        }
    }

    /* renamed from: e */
    public static int[] m165155e(C33702b c33702b, int i11, int i12, int i13, int[] iArr, int[] iArr2) {
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        int i14 = 0;
        while (c33702b.m136467f(i11, i12) && i11 > 0) {
            int i15 = i14 + 1;
            if (i14 >= 3) {
                break;
            }
            i11--;
            i14 = i15;
        }
        int length = iArr.length;
        int i16 = i11;
        int i17 = 0;
        boolean z11 = false;
        while (i11 < i13) {
            if (c33702b.m136467f(i11, i12) != z11) {
                iArr2[i17] = iArr2[i17] + 1;
            } else {
                if (i17 != length - 1) {
                    i17++;
                } else {
                    if (m165158h(iArr2, iArr) < 0.42f) {
                        return new int[]{i16, i11};
                    }
                    i16 += iArr2[0] + iArr2[1];
                    int i18 = i17 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i18);
                    iArr2[i18] = 0;
                    iArr2[i17] = 0;
                    i17--;
                }
                iArr2[i17] = 1;
                z11 = !z11;
            }
            i11++;
        }
        if (i17 != length - 1 || m165158h(iArr2, iArr) >= 0.42f) {
            return null;
        }
        return new int[]{i16, i11 - 1};
    }

    /* renamed from: f */
    public static C26985l[] m165156f(C33702b c33702b, int i11, int i12, int i13, int i14, int[] iArr) {
        int i15;
        boolean z11;
        int[] iArrM165155e;
        C26985l[] c26985lArr = new C26985l[4];
        int[] iArr2 = iArr;
        int[] iArr3 = new int[iArr2.length];
        int i16 = i13;
        while (true) {
            if (i16 >= i11) {
                i15 = i16;
                z11 = false;
                break;
            }
            int[] iArrM165155e2 = m165155e(c33702b, i14, i16, i12, iArr2, iArr3);
            if (iArrM165155e2 != null) {
                int[] iArr4 = iArrM165155e2;
                while (true) {
                    i15 = i16;
                    if (i15 <= 0 || (iArrM165155e = m165155e(c33702b, i14, i15 - 1, i12, iArr, iArr3)) == null) {
                        break;
                    }
                    iArr4 = iArrM165155e;
                }
                float f11 = i15;
                c26985lArr[0] = new C26985l(iArr4[0], f11);
                c26985lArr[1] = new C26985l(iArr4[1], f11);
                z11 = true;
            } else {
                i16 += 5;
                iArr2 = iArr;
            }
        }
        int i17 = i15 + 1;
        if (z11) {
            int[] iArr5 = {(int) c26985lArr[0].m108620c(), (int) c26985lArr[1].m108620c()};
            int i18 = i17;
            int i19 = 0;
            while (i18 < i11) {
                int[] iArrM165155e3 = m165155e(c33702b, iArr5[0], i18, i12, iArr, iArr3);
                if (iArrM165155e3 != null && Math.abs(iArr5[0] - iArrM165155e3[0]) < 5 && Math.abs(iArr5[1] - iArrM165155e3[1]) < 5) {
                    iArr5 = iArrM165155e3;
                    i19 = 0;
                } else {
                    if (i19 > 25) {
                        break;
                    }
                    i19++;
                }
                i18++;
            }
            i17 = i18 - (i19 + 1);
            float f12 = i17;
            c26985lArr[2] = new C26985l(iArr5[0], f12);
            c26985lArr[3] = new C26985l(iArr5[1], f12);
        }
        if (i17 - i15 < 10) {
            Arrays.fill(c26985lArr, (Object) null);
        }
        return c26985lArr;
    }

    /* renamed from: h */
    public static float m165158h(int[] iArr, int[] iArr2) {
        int length = iArr.length;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            i11 += iArr[i13];
            i12 += iArr2[i13];
        }
        if (i11 < i12) {
            return Float.POSITIVE_INFINITY;
        }
        float f11 = i11;
        float f12 = f11 / i12;
        float f13 = 0.8f * f12;
        float f14 = 0.0f;
        for (int i14 = 0; i14 < length; i14++) {
            float f15 = iArr2[i14] * f12;
            float f16 = iArr[i14];
            float f17 = f16 > f15 ? f16 - f15 : f15 - f16;
            if (f17 > f13) {
                return Float.POSITIVE_INFINITY;
            }
            f14 += f17;
        }
        return f14 / f11;
    }

    /* renamed from: a */
    public static C33702b m165151a(C33702b c33702b, int i11) {
        if (i11 % 360 == 0) {
            return c33702b;
        }
        C33702b c33702bClone = c33702b.clone();
        c33702bClone.m136475r(i11);
        return c33702bClone;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
    
        if (r4 != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0020, code lost:
    
        r3 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
    
        if (r3.hasNext() == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002a, code lost:
    
        r4 = (com.google.zxing.C26985l[]) r3.next();
        r7 = r4[1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        if (r7 == null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
    
        r2 = (int) java.lang.Math.max(r2, r7.m108621d());
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003e, code lost:
    
        r4 = r4[3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0040, code lost:
    
        if (r4 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
    
        r2 = java.lang.Math.max(r2, (int) r4.m108621d());
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List<C26985l[]> m165153c(boolean z11, C33702b c33702b) {
        int iM108620c;
        float fM108621d;
        ArrayList arrayList = new ArrayList();
        int iMax = 0;
        loop0: while (true) {
            int i11 = 0;
            boolean z12 = false;
            while (true) {
                if (iMax >= c33702b.m136470k()) {
                    break loop0;
                }
                C26985l[] c26985lArrM165157g = m165157g(c33702b, iMax, i11);
                if (c26985lArrM165157g[0] == null && c26985lArrM165157g[3] == null) {
                    break;
                }
                arrayList.add(c26985lArrM165157g);
                if (!z11) {
                    break loop0;
                }
                C26985l c26985l = c26985lArrM165157g[2];
                if (c26985l != null) {
                    iM108620c = (int) c26985l.m108620c();
                    fM108621d = c26985lArrM165157g[2].m108621d();
                } else {
                    iM108620c = (int) c26985lArrM165157g[4].m108620c();
                    fM108621d = c26985lArrM165157g[4].m108621d();
                }
                iMax = (int) fM108621d;
                i11 = iM108620c;
                z12 = true;
            }
            iMax += 5;
        }
        return arrayList;
    }

    /* renamed from: d */
    public static C40585b m165154d(C26953b c26953b, Map<DecodeHintType, ?> map, boolean z11) throws NotFoundException {
        C33702b c33702bM108402b = c26953b.m108402b();
        for (int i11 : f148076l) {
            C33702b c33702bM165151a = m165151a(c33702bM108402b, i11);
            List<C26985l[]> listM165153c = m165153c(z11, c33702bM165151a);
            if (!listM165153c.isEmpty()) {
                return new C40585b(c33702bM165151a, listM165153c, i11);
            }
        }
        return new C40585b(c33702bM108402b, new ArrayList(), 0);
    }

    /* renamed from: g */
    public static C26985l[] m165157g(C33702b c33702b, int i11, int i12) {
        int iM136470k = c33702b.m136470k();
        int iM136474o = c33702b.m136474o();
        C26985l[] c26985lArr = new C26985l[8];
        int iM108621d = i11;
        int i13 = i12;
        m165152b(c26985lArr, m165156f(c33702b, iM136470k, iM136474o, iM108621d, i13, f148069e), f148065a);
        C26985l c26985l = c26985lArr[4];
        if (c26985l != null) {
            int iM108620c = (int) c26985l.m108620c();
            iM108621d = (int) c26985lArr[4].m108621d();
            i13 = iM108620c;
        }
        m165152b(c26985lArr, m165156f(c33702b, iM136470k, iM136474o, iM108621d, i13, f148070f), f148066b);
        return c26985lArr;
    }
}
