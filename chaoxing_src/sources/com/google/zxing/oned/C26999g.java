package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import io.noties.markwon.ext.latex.C34207e;
import java.util.Collection;
import java.util.Collections;
import kotlin.text.C36700v0;
import p794nx.C38027b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26999g extends AbstractC27010r {
    @Deprecated
    /* renamed from: c */
    public static int m108664c(boolean[] zArr, int i11, int[] iArr, boolean z11) {
        int length = iArr.length;
        int i12 = 0;
        while (i12 < length) {
            int i13 = i11 + 1;
            zArr[i11] = iArr[i12] != 0;
            i12++;
            i11 = i13;
        }
        return 9;
    }

    /* renamed from: j */
    public static int m108665j(boolean[] zArr, int i11, int i12) {
        for (int i13 = 0; i13 < 9; i13++) {
            boolean z11 = true;
            int i14 = i11 + i13;
            if (((1 << (8 - i13)) & i12) == 0) {
                z11 = false;
            }
            zArr[i14] = z11;
        }
        return 9;
    }

    @Override // com.google.zxing.oned.AbstractC27010r
    /* renamed from: h */
    public Collection<BarcodeFormat> mo108636h() {
        return Collections.singleton(BarcodeFormat.CODE_93);
    }

    /* renamed from: k */
    public static int m108666k(String str, int i11) {
        int iIndexOf = 0;
        int i12 = 1;
        for (int length = str.length() - 1; length >= 0; length--) {
            iIndexOf += C26998f.f101706c.indexOf(str.charAt(length)) * i12;
            i12++;
            if (i12 > i11) {
                i12 = 1;
            }
        }
        return iIndexOf % 47;
    }

    /* renamed from: l */
    public static String m108667l(String str) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(length * 2);
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt == 0) {
                sb2.append("bU");
            } else if (cCharAt <= 26) {
                sb2.append('a');
                sb2.append((char) (cCharAt + '@'));
            } else if (cCharAt <= 31) {
                sb2.append('b');
                sb2.append((char) (cCharAt + C36700v0.f136560d));
            } else if (cCharAt != ' ' && cCharAt != '$' && cCharAt != '%' && cCharAt != '+') {
                if (cCharAt <= ',') {
                    sb2.append('c');
                    sb2.append((char) (cCharAt + C34207e.f129636e));
                } else if (cCharAt <= '9') {
                    sb2.append(cCharAt);
                } else if (cCharAt == ':') {
                    sb2.append("cZ");
                } else if (cCharAt <= '?') {
                    sb2.append('b');
                    sb2.append((char) (cCharAt + 11));
                } else if (cCharAt == '@') {
                    sb2.append("bV");
                } else if (cCharAt <= 'Z') {
                    sb2.append(cCharAt);
                } else if (cCharAt <= '_') {
                    sb2.append('b');
                    sb2.append((char) (cCharAt + C38027b.f140439a));
                } else if (cCharAt == '`') {
                    sb2.append("bW");
                } else if (cCharAt <= 'z') {
                    sb2.append('d');
                    sb2.append((char) (cCharAt - ' '));
                } else if (cCharAt <= 127) {
                    sb2.append('b');
                    sb2.append((char) (cCharAt - '+'));
                } else {
                    throw new IllegalArgumentException("Requested content contains a non-encodable character: '" + cCharAt + "'");
                }
            } else {
                sb2.append(cCharAt);
            }
        }
        return sb2.toString();
    }

    @Override // com.google.zxing.oned.AbstractC27010r
    /* renamed from: e */
    public boolean[] mo108634e(String str) {
        String strM108667l = m108667l(str);
        int length = strM108667l.length();
        if (length <= 80) {
            boolean[] zArr = new boolean[((strM108667l.length() + 4) * 9) + 1];
            int iM108665j = m108665j(zArr, 0, C26998f.f101709f);
            for (int i11 = 0; i11 < length; i11++) {
                iM108665j += m108665j(zArr, iM108665j, C26998f.f101708e[C26998f.f101706c.indexOf(strM108667l.charAt(i11))]);
            }
            int iM108666k = m108666k(strM108667l, 20);
            int[] iArr = C26998f.f101708e;
            int iM108665j2 = iM108665j + m108665j(zArr, iM108665j, iArr[iM108666k]);
            int iM108665j3 = iM108665j2 + m108665j(zArr, iM108665j2, iArr[m108666k(strM108667l + C26998f.f101706c.charAt(iM108666k), 15)]);
            zArr[iM108665j3 + m108665j(zArr, iM108665j3, C26998f.f101709f)] = true;
            return zArr;
        }
        throw new IllegalArgumentException("Requested contents should be less than 80 digits long after converting to extended encoding, but got " + length);
    }
}
