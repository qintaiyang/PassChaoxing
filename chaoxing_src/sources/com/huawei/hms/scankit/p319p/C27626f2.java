package com.huawei.hms.scankit.p319p;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.f2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27626f2 {

    /* renamed from: a */
    private static final int[] f104150a = {0, 4, 1, 5};

    /* renamed from: b */
    private static final int[] f104151b = {6, 2, 7, 3};

    /* renamed from: c */
    private static final int[] f104152c = {8, 1, 1, 1, 1, 1, 1, 3};

    /* renamed from: d */
    private static final int[] f104153d = {7, 1, 1, 3, 1, 1, 1, 2, 1};

    /* renamed from: e */
    private static boolean f104154e;

    /* renamed from: a */
    public static C27719o5 m111326a(C27723p c27723p, Map<EnumC27685l1, ?> map, boolean z11) throws C27573a {
        C27751s c27751sM111811b = c27723p.m111811b();
        m111328a(false);
        List<C27776u6[]> listM111327a = m111327a(z11, c27751sM111811b);
        if (listM111327a.isEmpty()) {
            c27751sM111811b = c27751sM111811b.clone();
            c27751sM111811b.m111985f();
            listM111327a = m111327a(z11, c27751sM111811b);
            m111328a(true);
        }
        return new C27719o5(c27751sM111811b, listM111327a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
    
        if (r4 != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0020, code lost:
    
        r3 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
    
        if (r3.hasNext() == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002a, code lost:
    
        r4 = (com.huawei.hms.scankit.p319p.C27776u6[]) r3.next();
        r7 = r4[1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        if (r7 == null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
    
        r2 = (int) java.lang.Math.max(r2, r7.m112154c());
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003e, code lost:
    
        r4 = r4[3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0040, code lost:
    
        if (r4 == null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
    
        r2 = java.lang.Math.max(r2, (int) r4.m112154c());
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static List<C27776u6[]> m111327a(boolean z11, C27751s c27751s) {
        int iM112153b;
        float fM112154c;
        ArrayList arrayList = new ArrayList();
        int iMax = 0;
        loop0: while (true) {
            int i11 = 0;
            boolean z12 = false;
            while (true) {
                if (iMax >= c27751s.m111981c()) {
                    break loop0;
                }
                C27776u6[] c27776u6ArrM111332a = m111332a(c27751s, iMax, i11);
                if (c27776u6ArrM111332a[0] == null && c27776u6ArrM111332a[3] == null) {
                    break;
                }
                arrayList.add(c27776u6ArrM111332a);
                if (!z11) {
                    break loop0;
                }
                C27776u6 c27776u6 = c27776u6ArrM111332a[2];
                if (c27776u6 != null) {
                    iM112153b = (int) c27776u6.m112153b();
                    fM112154c = c27776u6ArrM111332a[2].m112154c();
                } else {
                    iM112153b = (int) c27776u6ArrM111332a[4].m112153b();
                    fM112154c = c27776u6ArrM111332a[4].m112154c();
                }
                iMax = (int) fM112154c;
                i11 = iM112153b;
                z12 = true;
            }
            iMax += 5;
        }
        return arrayList;
    }

    /* renamed from: a */
    private static C27776u6[] m111332a(C27751s c27751s, int i11, int i12) {
        int iM111981c = c27751s.m111981c();
        int iM111984e = c27751s.m111984e();
        C27776u6[] c27776u6Arr = new C27776u6[8];
        int iM112154c = i11;
        int i13 = i12;
        m111329a(c27776u6Arr, m111333a(c27751s, iM111981c, iM111984e, iM112154c, i13, f104152c), f104150a);
        C27776u6 c27776u6 = c27776u6Arr[4];
        if (c27776u6 != null) {
            int iM112153b = (int) c27776u6.m112153b();
            iM112154c = (int) c27776u6Arr[4].m112154c();
            i13 = iM112153b;
        }
        m111329a(c27776u6Arr, m111333a(c27751s, iM111981c, iM111984e, iM112154c, i13, f104153d), f104151b);
        return c27776u6Arr;
    }

    /* renamed from: a */
    private static void m111329a(C27776u6[] c27776u6Arr, C27776u6[] c27776u6Arr2, int[] iArr) {
        for (int i11 = 0; i11 < iArr.length; i11++) {
            c27776u6Arr[iArr[i11]] = c27776u6Arr2[i11];
        }
    }

    /* renamed from: a */
    private static C27776u6[] m111333a(C27751s c27751s, int i11, int i12, int i13, int i14, int[] iArr) {
        int i15;
        boolean z11;
        int[] iArr2;
        C27776u6[] c27776u6Arr = new C27776u6[4];
        int[] iArr3 = iArr;
        int[] iArr4 = new int[iArr3.length];
        int i16 = i13;
        while (true) {
            if (i16 >= i11) {
                i15 = i16;
                z11 = false;
                break;
            }
            int[] iArrM111331a = m111331a(c27751s, i14, i16, i12, false, iArr3, iArr4);
            if (iArrM111331a != null) {
                do {
                    i15 = i16;
                    iArr2 = iArrM111331a;
                    if (i15 <= 0) {
                        break;
                    }
                    i16 = i15 - 1;
                    iArrM111331a = m111331a(c27751s, i14, i16, i12, false, iArr, iArr4);
                } while (iArrM111331a != null);
                float f11 = i15;
                c27776u6Arr[0] = new C27776u6(iArr2[0], f11);
                c27776u6Arr[1] = new C27776u6(iArr2[1], f11);
                z11 = true;
            } else {
                i16 += 5;
                iArr3 = iArr;
            }
        }
        int i17 = i15 + 1;
        if (z11) {
            int[] iArr5 = {(int) c27776u6Arr[0].m112153b(), (int) c27776u6Arr[1].m112153b()};
            int i18 = i17;
            int i19 = 0;
            while (i18 < i11) {
                int[] iArrM111331a2 = m111331a(c27751s, iArr5[0], i18, i12, false, iArr, iArr4);
                if (iArrM111331a2 != null && Math.abs(iArr5[0] - iArrM111331a2[0]) < 5 && Math.abs(iArr5[1] - iArrM111331a2[1]) < 5) {
                    iArr5 = iArrM111331a2;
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
            c27776u6Arr[2] = new C27776u6(iArr5[0], f12);
            c27776u6Arr[3] = new C27776u6(iArr5[1], f12);
        }
        if (i17 - i15 < 10) {
            Arrays.fill(c27776u6Arr, (Object) null);
        }
        return c27776u6Arr;
    }

    /* renamed from: a */
    private static int[] m111331a(C27751s c27751s, int i11, int i12, int i13, boolean z11, int[] iArr, int[] iArr2) {
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        int i14 = 0;
        while (c27751s.m111980b(i11, i12) && i11 > 0) {
            int i15 = i14 + 1;
            if (i14 >= 3) {
                break;
            }
            i11--;
            i14 = i15;
        }
        int length = iArr.length;
        boolean z12 = z11;
        int i16 = 0;
        int i17 = i11;
        while (i11 < i13) {
            if (c27751s.m111980b(i11, i12) != z12) {
                iArr2[i16] = iArr2[i16] + 1;
            } else {
                if (i16 != length - 1) {
                    i16++;
                } else {
                    if (m111325a(iArr2, iArr, 0.8f) < 0.42f) {
                        return new int[]{i17, i11};
                    }
                    i17 += iArr2[0] + iArr2[1];
                    int i18 = i16 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i18);
                    iArr2[i18] = 0;
                    iArr2[i16] = 0;
                    i16--;
                }
                iArr2[i16] = 1;
                z12 = !z12;
            }
            i11++;
        }
        if (i16 != length - 1 || m111325a(iArr2, iArr, 0.8f) >= 0.42f) {
            return null;
        }
        return new int[]{i17, i11 - 1};
    }

    /* renamed from: a */
    private static float m111325a(int[] iArr, int[] iArr2, float f11) {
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
        float f12 = i11;
        float f13 = f12 / i12;
        float f14 = f11 * f13;
        float f15 = 0.0f;
        for (int i14 = 0; i14 < length; i14++) {
            float f16 = iArr2[i14] * f13;
            float f17 = iArr[i14];
            float f18 = f17 > f16 ? f17 - f16 : f16 - f17;
            if (f18 > f14) {
                return Float.POSITIVE_INFINITY;
            }
            f15 += f18;
        }
        return f15 / f12;
    }

    /* renamed from: a */
    public static void m111328a(boolean z11) {
        f104154e = z11;
    }

    /* renamed from: a */
    public static boolean m111330a() {
        return f104154e;
    }
}
