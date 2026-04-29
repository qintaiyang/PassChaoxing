package com.huawei.hms.scankit.p319p;

import com.google.zxing.oned.C26992a;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.p0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27724p0 extends AbstractC27639g5 {

    /* renamed from: e */
    public static final char[] f104568e = C26992a.f101670f.toCharArray();

    /* renamed from: f */
    public static final int[] f104569f = {3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};

    /* renamed from: g */
    private static final char[] f104570g = {'A', 'B', 'C', 'D'};

    /* renamed from: a */
    private final StringBuilder f104571a = new StringBuilder(20);

    /* renamed from: b */
    private int[] f104572b = new int[80];

    /* renamed from: c */
    private int f104573c = 0;

    /* renamed from: d */
    private int f104574d;

    /* renamed from: b */
    private int m111819b() throws C27573a {
        for (int i11 = 1; i11 < this.f104573c; i11 += 2) {
            int iM111820b = m111820b(i11);
            if (iM111820b != -1 && m111817a(f104570g, f104568e[iM111820b])) {
                int i12 = 0;
                for (int i13 = i11; i13 < i11 + 7; i13++) {
                    i12 += this.f104572b[i13];
                }
                if (i11 == 1 || this.f104572b[i11 - 1] >= i12 / 2) {
                    return i11;
                }
            }
        }
        throw C27573a.m110993a();
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27639g5
    /* renamed from: a */
    public C27758s6 mo111091a(int i11, C27742r c27742r, Map<EnumC27685l1, ?> map) throws C27573a {
        Arrays.fill(this.f104572b, 0);
        m111816a(c27742r);
        int[] iArrM111818a = m111818a();
        int i12 = iArrM111818a[0];
        int i13 = iArrM111818a[1];
        for (int i14 = 0; i14 < this.f104571a.length(); i14++) {
            StringBuilder sb2 = this.f104571a;
            sb2.setCharAt(i14, f104568e[sb2.charAt(i14)]);
        }
        char cCharAt = this.f104571a.charAt(0);
        char[] cArr = f104570g;
        if (!m111817a(cArr, cCharAt)) {
            throw C27573a.m110993a();
        }
        StringBuilder sb3 = this.f104571a;
        if (!m111817a(cArr, sb3.charAt(sb3.length() - 1))) {
            throw C27573a.m110993a();
        }
        if (this.f104571a.length() <= 3) {
            throw C27573a.m110993a();
        }
        int i15 = this.f104574d;
        for (int i16 = 0; i16 < i12; i16++) {
            i15 += this.f104572b[i16];
        }
        float f11 = i15;
        while (i12 < i13 - 1) {
            i15 += this.f104572b[i12];
            i12++;
        }
        float f12 = i11;
        return new C27758s6(this.f104571a.toString(), null, new C27776u6[]{new C27776u6(f11, f12), new C27776u6(i15, f12)}, BarcodeFormat.CODABAR);
    }

    /* renamed from: c */
    private void m111821c(int i11) throws C27573a {
        int[] iArr = new int[4];
        int i12 = 0;
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        int[] iArr2 = new int[4];
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int length = this.f104571a.length() - 1;
        int i13 = i11;
        int i14 = 0;
        while (true) {
            int i15 = f104569f[this.f104571a.charAt(i14)];
            for (int i16 = 6; i16 >= 0; i16--) {
                int i17 = (i16 & 1) + ((i15 & 1) * 2);
                iArr[i17] = iArr[i17] + this.f104572b[i13 + i16];
                iArr2[i17] = iArr2[i17] + 1;
                i15 >>= 1;
            }
            if (i14 >= length) {
                break;
            }
            i13 += 8;
            i14++;
        }
        float[] fArr = new float[4];
        float[] fArr2 = new float[4];
        for (int i18 = 0; i18 < 2; i18++) {
            fArr2[i18] = 0.0f;
            int i19 = i18 + 2;
            int i21 = iArr[i19];
            int i22 = iArr2[i19];
            float f11 = ((iArr[i18] / iArr2[i18]) + (i21 / i22)) / 2.0f;
            fArr2[i19] = f11;
            fArr[i18] = f11;
            fArr[i19] = ((i21 * 2.0f) + 1.5f) / i22;
        }
        int i23 = i11;
        loop3: while (true) {
            int i24 = f104569f[this.f104571a.charAt(i12)];
            for (int i25 = 6; i25 >= 0; i25--) {
                int i26 = (i25 & 1) + ((i24 & 1) * 2);
                float f12 = this.f104572b[i23 + i25];
                if (f12 < fArr2[i26] || f12 > fArr[i26]) {
                    break loop3;
                }
                i24 >>= 1;
            }
            if (i12 >= length) {
                return;
            }
            i23 += 8;
            i12++;
        }
        throw C27573a.m110993a();
    }

    /* renamed from: b */
    private int m111820b(int i11) {
        int i12 = i11 + 7;
        if (i12 >= this.f104573c) {
            return -1;
        }
        int[] iArr = this.f104572b;
        HashSet hashSet = new HashSet();
        for (int i13 = i11; i13 < i12; i13++) {
            hashSet.add(Integer.valueOf(iArr[i13]));
        }
        Iterator it = hashSet.iterator();
        int i14 = 0;
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += ((Integer) it.next()).intValue();
        }
        if (hashSet.size() > 0) {
            int size = iIntValue / hashSet.size();
            int i15 = 128;
            int i16 = 0;
            for (int i17 = 0; i17 < 7; i17++) {
                i15 >>= 1;
                if (iArr[i11 + i17] > size) {
                    i16 |= i15;
                }
            }
            while (true) {
                int[] iArr2 = f104569f;
                if (i14 >= iArr2.length) {
                    break;
                }
                if (iArr2[i14] == i16) {
                    return i14;
                }
                i14++;
            }
        }
        return -1;
    }

    /* renamed from: a */
    private int[] m111818a() throws C27573a {
        int i11;
        int iM111819b = m111819b();
        int i12 = 0;
        this.f104571a.setLength(0);
        int i13 = iM111819b;
        while (true) {
            int iM111820b = m111820b(i13);
            if (iM111820b != -1) {
                this.f104571a.append((char) iM111820b);
                i11 = i13 + 8;
                if ((this.f104571a.length() > 1 && m111817a(f104570g, f104568e[iM111820b])) || i11 >= this.f104573c) {
                    break;
                }
                i13 = i11;
            } else {
                throw C27573a.m110993a();
            }
        }
        int i14 = this.f104572b[i13 + 7];
        for (int i15 = -8; i15 < -1; i15++) {
            i12 += this.f104572b[i11 + i15];
        }
        if (i11 < this.f104573c && i14 < i12 / 2) {
            throw C27573a.m110993a();
        }
        m111821c(iM111819b);
        return new int[]{iM111819b, i11};
    }

    /* renamed from: a */
    private void m111816a(C27742r c27742r) throws C27573a {
        int i11 = 0;
        this.f104573c = 0;
        int iM111922d = c27742r.m111922d(0);
        this.f104574d = iM111922d;
        int iM111924e = c27742r.m111924e();
        if (iM111922d < iM111924e) {
            boolean z11 = true;
            while (iM111922d < iM111924e) {
                if (c27742r.m111918b(iM111922d) != z11) {
                    i11++;
                } else {
                    m111815a(i11);
                    z11 = !z11;
                    i11 = 1;
                }
                iM111922d++;
            }
            m111815a(i11);
            return;
        }
        throw C27573a.m110993a();
    }

    /* renamed from: a */
    private void m111815a(int i11) throws C27573a {
        try {
            int[] iArr = this.f104572b;
            int i12 = this.f104573c;
            iArr[i12] = i11;
            int i13 = i12 + 1;
            this.f104573c = i13;
            if (i13 >= iArr.length) {
                int[] iArr2 = new int[i13 * 2];
                System.arraycopy(iArr, 0, iArr2, 0, i13);
                this.f104572b = iArr2;
            }
        } catch (NumberFormatException unused) {
            throw C27573a.m110993a();
        }
    }

    /* renamed from: a */
    public static boolean m111817a(char[] cArr, char c11) {
        if (cArr != null) {
            for (char c12 : cArr) {
                if (c12 == c11) {
                    return true;
                }
            }
        }
        return false;
    }
}
