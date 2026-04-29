package com.huawei.hms.scankit.p319p;

import com.alibaba.fastjson2.C3845b;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.google.zxing.oned.C26998f;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.p434rd.animation.type.AbstractC29915a;
import io.noties.markwon.ext.latex.C34207e;
import java.util.Arrays;
import java.util.Map;
import p794nx.C38027b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.v0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27779v0 extends AbstractC27639g5 {

    /* renamed from: c */
    private static final char[] f104786c = C26998f.f101706c.toCharArray();

    /* renamed from: d */
    public static final int[] f104787d;

    /* renamed from: e */
    private static final int f104788e;

    /* renamed from: a */
    private final StringBuilder f104789a = new StringBuilder(20);

    /* renamed from: b */
    private final int[] f104790b = new int[6];

    /* renamed from: b */
    private static int m112173b(int[] iArr) {
        int i11 = 0;
        for (int i12 : iArr) {
            i11 += i12;
        }
        int length = iArr.length;
        int i13 = 0;
        for (int i14 = 0; i14 < length; i14++) {
            int iRound = Math.round((iArr[i14] * 9.0f) / i11);
            if (iRound < 1 || iRound > 4) {
                return -1;
            }
            if ((i14 & 1) == 0) {
                for (int i15 = 0; i15 < iRound; i15++) {
                    i13 = (i13 << 1) | 1;
                }
            } else {
                i13 <<= iRound;
            }
        }
        return i13;
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27639g5
    /* renamed from: a */
    public C27758s6 mo111091a(int i11, C27742r c27742r, Map<EnumC27685l1, ?> map) throws C27573a {
        int iM111919c = c27742r.m111919c(m112172a(c27742r)[1]);
        int iM111924e = c27742r.m111924e();
        int[] iArr = this.f104790b;
        Arrays.fill(iArr, 0);
        StringBuilder sb2 = this.f104789a;
        sb2.setLength(0);
        while (true) {
            AbstractC27639g5.m111371a(c27742r, iM111919c, iArr);
            int iM112173b = m112173b(iArr);
            if (iM112173b < 0) {
                throw C27573a.m110993a();
            }
            char cM112169a = m112169a(iM112173b);
            sb2.append(cM112169a);
            int i12 = iM111919c;
            for (int i13 : iArr) {
                i12 += i13;
            }
            int iM111919c2 = c27742r.m111919c(i12);
            if (cM112169a == '*') {
                sb2.deleteCharAt(sb2.length() - 1);
                int i14 = 0;
                for (int i15 : iArr) {
                    i14 += i15;
                }
                if (iM111919c2 == iM111924e || !c27742r.m111918b(iM111919c2)) {
                    throw C27573a.m110993a();
                }
                if (sb2.length() < 2) {
                    throw C27573a.m110993a();
                }
                m112170a(sb2);
                sb2.setLength(sb2.length() - 2);
                float f11 = i11;
                return new C27758s6(m112174b(sb2), null, new C27776u6[]{new C27776u6(r14[0], f11), new C27776u6(iM111919c + ((i14 * 10) / 9), f11)}, BarcodeFormat.CODE_93);
            }
            iM111919c = iM111919c2;
        }
    }

    static {
        int[] iArr = {276, 328, C3845b.f7773x, 322, 296, 292, 290, 336, DefaultImageHeaderParser.f16155n, 266, 424, 420, 418, 404, 402, 394, 360, 356, 354, 308, 282, 344, 332, 326, 300, 278, 436, 434, 428, 422, 406, 410, 364, 358, 310, 314, 302, 468, 466, 458, 366, 374, 430, 294, 474, 470, 306, AbstractC29915a.f113386d};
        f104787d = iArr;
        f104788e = iArr[47];
    }

    /* renamed from: b */
    private static String m112174b(CharSequence charSequence) throws C27573a {
        int length = charSequence.length();
        StringBuilder sb2 = new StringBuilder(length);
        int i11 = 0;
        while (i11 < length) {
            char cCharAt = charSequence.charAt(i11);
            if (cCharAt < 'a' || cCharAt > 'd') {
                sb2.append(cCharAt);
            } else if (i11 < length - 1) {
                i11++;
                sb2.append(m112168a(cCharAt, charSequence.charAt(i11)));
            } else {
                throw C27573a.m110993a();
            }
            i11++;
        }
        return sb2.toString();
    }

    /* renamed from: a */
    private int[] m112172a(C27742r c27742r) throws C27573a {
        int iM111924e = c27742r.m111924e();
        int iM111919c = c27742r.m111919c(0);
        Arrays.fill(this.f104790b, 0);
        int[] iArr = this.f104790b;
        int length = iArr.length;
        int i11 = iM111919c;
        boolean z11 = false;
        int i12 = 0;
        while (iM111919c < iM111924e) {
            if (c27742r.m111918b(iM111919c) != z11) {
                if (i12 >= 0 && i12 < iArr.length) {
                    iArr[i12] = iArr[i12] + 1;
                } else {
                    throw C27573a.m110993a();
                }
            } else {
                if (i12 != length - 1) {
                    i12++;
                } else {
                    if (m112173b(iArr) == f104788e) {
                        return new int[]{i11, iM111919c};
                    }
                    i11 += iArr[0] + iArr[1];
                    int i13 = i12 - 1;
                    System.arraycopy(iArr, 2, iArr, 0, i13);
                    iArr[i13] = 0;
                    iArr[i12] = 0;
                    i12--;
                }
                iArr[i12] = 1;
                z11 = !z11;
            }
            iM111919c++;
        }
        throw C27573a.m110993a();
    }

    /* renamed from: a */
    private static char m112169a(int i11) throws C27573a {
        int i12 = 0;
        while (true) {
            int[] iArr = f104787d;
            if (i12 < iArr.length) {
                if (iArr[i12] == i11) {
                    return f104786c[i12];
                }
                i12++;
            } else {
                throw C27573a.m110993a();
            }
        }
    }

    /* renamed from: a */
    private static char m112168a(char c11, char c12) throws C27573a {
        int i11;
        switch (c11) {
            case 'a':
                if (c12 >= 'A' && c12 <= 'Z') {
                    i11 = c12 - '@';
                    break;
                } else {
                    throw C27573a.m110993a();
                }
            case 'b':
                if (c12 >= 'A' && c12 <= 'E') {
                    i11 = c12 - '&';
                    break;
                } else if (c12 >= 'F' && c12 <= 'J') {
                    i11 = c12 + C38027b.f140444f;
                    break;
                } else if (c12 >= 'K' && c12 <= 'O') {
                    i11 = c12 + 16;
                    break;
                } else if (c12 >= 'P' && c12 <= 'S') {
                    i11 = c12 + '+';
                    break;
                } else {
                    if (c12 < 'T' || c12 > 'Z') {
                        throw C27573a.m110993a();
                    }
                    return (char) 127;
                }
                break;
            case 'c':
                if (c12 >= 'A' && c12 <= 'O') {
                    i11 = c12 - ' ';
                    break;
                } else {
                    if (c12 == 'Z') {
                        return ':';
                    }
                    throw C27573a.m110993a();
                }
            case 'd':
                if (c12 >= 'A' && c12 <= 'Z') {
                    i11 = c12 + C34207e.f129636e;
                    break;
                } else {
                    throw C27573a.m110993a();
                }
            default:
                return (char) 0;
        }
        return (char) i11;
    }

    /* renamed from: a */
    private static void m112170a(CharSequence charSequence) throws C27573a {
        int length = charSequence.length();
        m112171a(charSequence, length - 2, 20);
        m112171a(charSequence, length - 1, 15);
    }

    /* renamed from: a */
    private static void m112171a(CharSequence charSequence, int i11, int i12) throws C27573a {
        int iIndexOf = 0;
        int i13 = 1;
        for (int i14 = i11 - 1; i14 >= 0; i14--) {
            iIndexOf += C26998f.f101706c.indexOf(charSequence.charAt(i14)) * i13;
            i13++;
            if (i13 > i12) {
                i13 = 1;
            }
        }
        if (charSequence.charAt(i11) != f104786c[iIndexOf % 47]) {
            throw C27573a.m110993a();
        }
    }
}
