package com.huawei.hms.scankit.p319p;

import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.chaoxing.mobile.resource.ResourceAdapter;
import com.google.zxing.oned.C26996d;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import io.noties.markwon.ext.latex.C34207e;
import java.util.Arrays;
import java.util.Map;
import org.joda.time.DateTimeConstants;
import p501d1.C32362k;
import p794nx.C38027b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.t0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27761t0 extends AbstractC27639g5 {

    /* renamed from: e */
    public static final int[] f104719e = {52, 289, 97, 352, 49, 304, 112, 37, 292, 100, 265, 73, 328, 25, 280, 88, 13, 268, 76, 28, 259, 67, 322, 19, DefaultImageHeaderParser.f16155n, 82, 7, 262, 70, 22, 385, 193, ResourceAdapter.f76802y, 145, 400, 208, 133, 388, C32362k.f125020i, DateTimeConstants.HOURS_PER_WEEK, 162, 138, 42};

    /* renamed from: a */
    private final boolean f104720a;

    /* renamed from: b */
    private final boolean f104721b;

    /* renamed from: c */
    private final StringBuilder f104722c;

    /* renamed from: d */
    private final int[] f104723d;

    public C27761t0() {
        this(false);
    }

    /* renamed from: b */
    private static boolean m112068b(int[] iArr) {
        int i11 = Integer.MAX_VALUE;
        int i12 = 0;
        for (int i13 : iArr) {
            if (i13 < i11) {
                i11 = i13;
            }
            if (i13 > i12) {
                i12 = i13;
            }
        }
        return i12 / i11 > 6;
    }

    /* renamed from: c */
    private static int m112069c(int[] iArr) {
        int length = iArr.length;
        if (m112068b(iArr)) {
            return -1;
        }
        int i11 = 0;
        while (true) {
            int i12 = Integer.MAX_VALUE;
            for (int i13 : iArr) {
                if (i13 < i12 && i13 > i11) {
                    i12 = i13;
                }
            }
            int i14 = 0;
            int i15 = 0;
            int i16 = 0;
            for (int i17 = 0; i17 < length; i17++) {
                int i18 = iArr[i17];
                if (i18 > i12) {
                    i16 |= 1 << ((length - 1) - i17);
                    i14++;
                    i15 += i18;
                }
            }
            if (i14 == 3) {
                for (int i19 = 0; i19 < length && i14 > 0; i19++) {
                    int i21 = iArr[i19];
                    if (i21 > i12) {
                        i14--;
                        if (i21 * 2 >= i15) {
                            return -1;
                        }
                    }
                }
                return i16;
            }
            if (i14 <= 3) {
                return -1;
            }
            i11 = i12;
        }
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27639g5
    /* renamed from: a */
    public C27758s6 mo111091a(int i11, C27742r c27742r, Map<EnumC27685l1, ?> map) throws C27573a {
        int[] iArr = this.f104723d;
        Arrays.fill(iArr, 0);
        StringBuilder sb2 = this.f104722c;
        sb2.setLength(0);
        int[] iArrM112067a = m112067a(c27742r, iArr);
        int iM111919c = c27742r.m111919c(iArrM112067a[1]);
        int iM111924e = c27742r.m111924e();
        while (true) {
            AbstractC27639g5.m111371a(c27742r, iM111919c, iArr);
            int iM112069c = m112069c(iArr);
            if (iM112069c < 0) {
                throw C27573a.m110993a();
            }
            char cM112064a = m112064a(iM112069c);
            sb2.append(cM112064a);
            int i12 = iM111919c;
            for (int i13 : iArr) {
                i12 += i13;
            }
            int iM111919c2 = c27742r.m111919c(i12);
            if (cM112064a == '*') {
                sb2.setLength(sb2.length() - 1);
                int i14 = 0;
                for (int i15 : iArr) {
                    i14 += i15;
                }
                int i16 = (iM111919c2 - iM111919c) - i14;
                if (iM111919c2 == iM111924e || i16 * 5 >= i14) {
                    return m112065a(sb2, iArrM112067a, iM111919c, i14, i11);
                }
                throw C27573a.m110993a();
            }
            iM111919c = iM111919c2;
        }
    }

    public C27761t0(boolean z11) {
        this(z11, false);
    }

    public C27761t0(boolean z11, boolean z12) {
        this.f104720a = z11;
        this.f104721b = z12;
        this.f104722c = new StringBuilder(20);
        this.f104723d = new int[9];
    }

    /* renamed from: a */
    private C27758s6 m112065a(StringBuilder sb2, int[] iArr, int i11, int i12, int i13) throws C27573a {
        String string;
        if (this.f104720a) {
            int length = sb2.length() - 1;
            int iIndexOf = 0;
            for (int i14 = 0; i14 < length; i14++) {
                iIndexOf += C26996d.f101699e.indexOf(this.f104722c.charAt(i14));
            }
            if (sb2.charAt(length) == C26996d.f101699e.charAt(iIndexOf % 43)) {
                sb2.setLength(length);
            } else {
                throw C27573a.m110993a();
            }
        }
        if (sb2.length() != 0) {
            if (this.f104721b) {
                string = m112066a(sb2);
            } else {
                string = sb2.toString();
            }
            float f11 = i13;
            return new C27758s6(string, null, new C27776u6[]{new C27776u6(iArr[0], f11), new C27776u6(i11 + i12, f11)}, BarcodeFormat.CODE_39);
        }
        throw C27573a.m110993a();
    }

    /* renamed from: a */
    private static int[] m112067a(C27742r c27742r, int[] iArr) throws C27573a {
        int iM111924e = c27742r.m111924e();
        int iM111919c = c27742r.m111919c(0);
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
                    if (m112069c(iArr) == 148 && c27742r.m111914a(Math.max(0, i11 - ((iM111919c - i11) / 5)), i11, false, true)) {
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
    private static char m112064a(int i11) throws C27573a {
        int i12 = 0;
        while (true) {
            int[] iArr = f104719e;
            if (i12 >= iArr.length) {
                if (i11 == 148) {
                    return '*';
                }
                throw C27573a.m110993a();
            }
            if (iArr[i12] == i11) {
                return C26996d.f101699e.charAt(i12);
            }
            i12++;
        }
    }

    /* renamed from: a */
    private static String m112066a(CharSequence charSequence) throws C27573a {
        int length = charSequence.length();
        StringBuilder sb2 = new StringBuilder(length);
        int i11 = 0;
        while (i11 < length) {
            char cCharAt = charSequence.charAt(i11);
            if (cCharAt != '+' && cCharAt != '$' && cCharAt != '%' && cCharAt != '/') {
                sb2.append(cCharAt);
            } else {
                i11++;
                sb2.append(m112063a(cCharAt, charSequence.charAt(i11)));
            }
            i11++;
        }
        return sb2.toString();
    }

    /* renamed from: a */
    private static char m112063a(char c11, char c12) throws C27573a {
        int i11;
        if (c11 != '$') {
            if (c11 != '%') {
                if (c11 != '+') {
                    if (c11 != '/') {
                        return (char) 0;
                    }
                    if (c12 < 'A' || c12 > 'O') {
                        if (c12 == 'Z') {
                            return ':';
                        }
                        throw C27573a.m110993a();
                    }
                    i11 = c12 - ' ';
                } else {
                    if (c12 < 'A' || c12 > 'Z') {
                        throw C27573a.m110993a();
                    }
                    i11 = c12 + C34207e.f129636e;
                }
            } else if (c12 >= 'A' && c12 <= 'E') {
                i11 = c12 - '&';
            } else if (c12 >= 'F' && c12 <= 'J') {
                i11 = c12 + C38027b.f140444f;
            } else if (c12 >= 'K' && c12 <= 'O') {
                i11 = c12 + 16;
            } else {
                if (c12 < 'P' || c12 > 'T') {
                    if (c12 == 'U') {
                        return (char) 0;
                    }
                    if (c12 == 'V') {
                        return '@';
                    }
                    if (c12 == 'W') {
                        return '`';
                    }
                    if (c12 == 'X' || c12 == 'Y' || c12 == 'Z') {
                        return (char) 127;
                    }
                    throw C27573a.m110993a();
                }
                i11 = c12 + '+';
            }
        } else {
            if (c12 < 'A' || c12 > 'Z') {
                throw C27573a.m110993a();
            }
            i11 = c12 - '@';
        }
        return (char) i11;
    }
}
