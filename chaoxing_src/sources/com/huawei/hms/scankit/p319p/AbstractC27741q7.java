package com.huawei.hms.scankit.p319p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.q7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC27741q7 extends AbstractC27639g5 {

    /* renamed from: c */
    public static final int[] f104617c = {1, 1, 1};

    /* renamed from: d */
    public static final int[] f104618d = {1, 1, 1, 1, 1};

    /* renamed from: e */
    public static final int[] f104619e = {1, 1, 1, 1, 1, 1};

    /* renamed from: f */
    public static final int[][] f104620f;

    /* renamed from: g */
    public static final int[][] f104621g;

    /* renamed from: a */
    private final StringBuilder f104622a = new StringBuilder(20);

    /* renamed from: b */
    private final C27731p7 f104623b = new C27731p7();

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        f104620f = iArr;
        int[][] iArr2 = new int[20][];
        f104621g = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i11 = 10; i11 < 20; i11++) {
            int[] iArr3 = f104620f[i11 - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i12 = 0; i12 < iArr3.length; i12++) {
                iArr4[i12] = iArr3[(iArr3.length - i12) - 1];
            }
            f104621g[i11] = iArr4;
        }
    }

    /* renamed from: a */
    public static int[] m111898a(C27742r c27742r) throws C27573a {
        return m111903b(c27742r, 0);
    }

    /* renamed from: b */
    public static ArrayList<int[]> m111902b(C27742r c27742r) throws C27573a {
        int iM111924e = c27742r.m111924e() / 2;
        ArrayList<int[]> arrayList = new ArrayList<>();
        int i11 = 0;
        while (i11 < iM111924e) {
            try {
                int[] iArrM111903b = m111903b(c27742r, i11);
                arrayList.add(iArrM111903b);
                i11 = iArrM111903b[0] + 1;
            } catch (C27573a unused) {
            }
        }
        if (arrayList.size() != 0) {
            return arrayList;
        }
        throw C27573a.m110993a();
    }

    /* renamed from: a */
    public abstract int mo111641a(C27742r c27742r, int[] iArr, StringBuilder sb2) throws C27573a;

    /* renamed from: a */
    public abstract BarcodeFormat mo111642a();

    /* renamed from: a */
    public abstract boolean mo111644a(int i11, int i12, C27742r c27742r);

    /* renamed from: a */
    public abstract boolean mo111645a(int[] iArr, int[] iArr2) throws C27573a;

    @Override // com.huawei.hms.scankit.p319p.AbstractC27639g5
    /* renamed from: a */
    public C27758s6 mo111091a(int i11, C27742r c27742r, Map<EnumC27685l1, ?> map) throws C27573a {
        return mo111643a(i11, c27742r, m111898a(c27742r), map);
    }

    /* renamed from: a */
    public C27758s6 mo111643a(int i11, C27742r c27742r, int[] iArr, Map<EnumC27685l1, ?> map) throws C27573a {
        InterfaceC27785v6 interfaceC27785v6 = map == null ? null : (InterfaceC27785v6) map.get(EnumC27685l1.f104406j);
        if (interfaceC27785v6 != null) {
            interfaceC27785v6.mo110856a(new C27776u6((iArr[0] + iArr[1]) / 2.0f, i11));
        }
        StringBuilder sb2 = this.f104622a;
        sb2.setLength(0);
        int iMo111641a = mo111641a(c27742r, iArr, sb2);
        if (interfaceC27785v6 != null) {
            interfaceC27785v6.mo110856a(new C27776u6(iMo111641a, i11));
        }
        int[] iArrMo111905a = mo111905a(c27742r, iMo111641a);
        if (iArrMo111905a[0] - iMo111641a <= 1) {
            if (interfaceC27785v6 != null) {
                interfaceC27785v6.mo110856a(new C27776u6((iArrMo111905a[0] + iArrMo111905a[1]) / 2.0f, i11));
            }
            if (mo111645a(iArr, iArrMo111905a)) {
                int i12 = iArrMo111905a[1];
                if ((i12 - iArrMo111905a[0]) + i12 < c27742r.m111924e() && mo111644a(iArrMo111905a[0], i12, c27742r)) {
                    String string = sb2.toString();
                    if (string.length() >= 8) {
                        if (mo111904a(string)) {
                            float f11 = i11;
                            C27758s6 c27758s6 = new C27758s6(string, null, new C27776u6[]{new C27776u6(iArr[0], f11), new C27776u6(iArrMo111905a[1], f11)}, mo111642a());
                            m111896a(c27758s6, iArrMo111905a, i11, c27742r, map);
                            return c27758s6;
                        }
                        throw C27573a.m110993a();
                    }
                    throw C27573a.m110993a();
                }
                throw C27573a.m110993a();
            }
            throw C27573a.m110993a();
        }
        throw C27573a.m110993a();
    }

    /* renamed from: b */
    public static int[] m111903b(C27742r c27742r, int i11) throws C27573a {
        int[] iArr = new int[f104617c.length];
        int[] iArrM111900a = null;
        boolean zM111914a = false;
        while (!zM111914a) {
            int[] iArr2 = f104617c;
            Arrays.fill(iArr, 0, iArr2.length, 0);
            iArrM111900a = m111900a(c27742r, i11, false, iArr2, iArr);
            int i12 = iArrM111900a[0];
            int i13 = iArrM111900a[1];
            int i14 = i12 - (i13 - i12);
            int i15 = i14 + 3;
            while (i14 <= i15 && (i14 < 0 || !(zM111914a = c27742r.m111914a(i14, i12, false, true)))) {
                i14++;
            }
            i11 = i13;
        }
        return iArrM111900a;
    }

    /* renamed from: b */
    public static int m111901b(CharSequence charSequence) throws C27573a {
        int length = charSequence.length();
        int i11 = 0;
        for (int i12 = length - 1; i12 >= 0; i12 -= 2) {
            int iCharAt = charSequence.charAt(i12) - '0';
            if (iCharAt < 0 || iCharAt > 9) {
                throw C27573a.m110993a();
            }
            i11 += iCharAt;
        }
        int i13 = i11 * 3;
        for (int i14 = length - 2; i14 >= 0; i14 -= 2) {
            int iCharAt2 = charSequence.charAt(i14) - '0';
            if (iCharAt2 < 0 || iCharAt2 > 9) {
                throw C27573a.m110993a();
            }
            i13 += iCharAt2;
        }
        return (1000 - i13) % 10;
    }

    /* renamed from: a */
    private void m111896a(C27758s6 c27758s6, int[] iArr, int i11, C27742r c27742r, Map<EnumC27685l1, ?> map) throws C27573a {
        int length;
        try {
            C27758s6 c27758s6M111857a = this.f104623b.m111857a(i11, c27742r, iArr[1]);
            c27758s6.m112029a(c27758s6M111857a.m112044j());
            length = c27758s6M111857a.m112045k().length();
        } catch (C27573a unused) {
            length = 0;
        }
        int[] iArr2 = map == null ? null : (int[]) map.get(EnumC27685l1.f104407k);
        if (iArr2 != null) {
            for (int i12 : iArr2) {
                if (length == i12) {
                    return;
                }
            }
            throw C27573a.m110993a();
        }
    }

    /* renamed from: a */
    public boolean mo111904a(String str) throws C27573a {
        return m111897a((CharSequence) str);
    }

    /* renamed from: a */
    public static boolean m111897a(CharSequence charSequence) throws C27573a {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i11 = length - 1;
        return m111901b(charSequence.subSequence(0, i11)) == Character.digit(charSequence.charAt(i11), 10);
    }

    /* renamed from: a */
    public int[] mo111905a(C27742r c27742r, int i11) throws C27573a {
        return m111899a(c27742r, i11, false, f104617c);
    }

    /* renamed from: a */
    public static int[] m111899a(C27742r c27742r, int i11, boolean z11, int[] iArr) throws C27573a {
        return m111900a(c27742r, i11, z11, iArr, new int[iArr.length]);
    }

    /* renamed from: a */
    private static int[] m111900a(C27742r c27742r, int i11, boolean z11, int[] iArr, int[] iArr2) throws C27573a {
        int iM111924e = c27742r.m111924e();
        int iM111922d = z11 ? c27742r.m111922d(i11) : c27742r.m111919c(i11);
        int length = iArr.length;
        boolean z12 = z11;
        int i12 = 0;
        int i13 = iM111922d;
        while (iM111922d < iM111924e) {
            if (c27742r.m111918b(iM111922d) != z12) {
                if (i12 >= 0 && i12 < iArr2.length) {
                    iArr2[i12] = iArr2[i12] + 1;
                } else {
                    throw C27573a.m110993a();
                }
            } else {
                if (i12 != length - 1) {
                    i12++;
                } else {
                    if (AbstractC27639g5.m111368a(iArr2, iArr, 0.8f) < 0.46f) {
                        return new int[]{i13, iM111922d};
                    }
                    i13 += iArr2[0] + iArr2[1];
                    int i14 = i12 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i14);
                    iArr2[i14] = 0;
                    iArr2[i12] = 0;
                    i12--;
                }
                iArr2[i12] = 1;
                z12 = !z12;
            }
            iM111922d++;
        }
        throw C27573a.m110993a();
    }

    /* renamed from: a */
    public static int m111895a(C27742r c27742r, int[] iArr, int i11, int[][] iArr2) throws C27573a {
        AbstractC27639g5.m111371a(c27742r, i11, iArr);
        int length = iArr2.length;
        float f11 = 0.46f;
        int i12 = -1;
        for (int i13 = 0; i13 < length; i13++) {
            float fM111368a = AbstractC27639g5.m111368a(iArr, iArr2[i13], 0.8f);
            if (fM111368a < f11) {
                i12 = i13;
                f11 = fM111368a;
            }
        }
        if (i12 >= 0) {
            return i12;
        }
        throw C27573a.m110993a();
    }
}
