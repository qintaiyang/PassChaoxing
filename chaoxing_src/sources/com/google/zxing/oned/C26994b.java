package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import java.util.Collection;
import java.util.Collections;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26994b extends AbstractC27010r {

    /* renamed from: b */
    public static final char[] f101679b;

    /* renamed from: c */
    public static final char[] f101680c = {'T', 'N', '*', 'E'};

    /* renamed from: d */
    public static final char[] f101681d = {'/', ':', '+', '.'};

    /* renamed from: e */
    public static final char f101682e;

    static {
        char[] cArr = {'A', 'B', 'C', 'D'};
        f101679b = cArr;
        f101682e = cArr[0];
    }

    @Override // com.google.zxing.oned.AbstractC27010r
    /* renamed from: h */
    public Collection<BarcodeFormat> mo108636h() {
        return Collections.singleton(BarcodeFormat.CODABAR);
    }

    @Override // com.google.zxing.oned.AbstractC27010r
    /* renamed from: e */
    public boolean[] mo108634e(String str) {
        int i11;
        if (str.length() < 2) {
            StringBuilder sb2 = new StringBuilder();
            char c11 = f101682e;
            sb2.append(c11);
            sb2.append(str);
            sb2.append(c11);
            str = sb2.toString();
        } else {
            char upperCase = Character.toUpperCase(str.charAt(0));
            char upperCase2 = Character.toUpperCase(str.charAt(str.length() - 1));
            char[] cArr = f101679b;
            boolean zM108643h = C26992a.m108643h(cArr, upperCase);
            boolean zM108643h2 = C26992a.m108643h(cArr, upperCase2);
            char[] cArr2 = f101680c;
            boolean zM108643h3 = C26992a.m108643h(cArr2, upperCase);
            boolean zM108643h4 = C26992a.m108643h(cArr2, upperCase2);
            if (zM108643h) {
                if (!zM108643h2) {
                    throw new IllegalArgumentException("Invalid start/end guards: " + str);
                }
            } else if (zM108643h3) {
                if (!zM108643h4) {
                    throw new IllegalArgumentException("Invalid start/end guards: " + str);
                }
            } else if (!zM108643h2 && !zM108643h4) {
                StringBuilder sb3 = new StringBuilder();
                char c12 = f101682e;
                sb3.append(c12);
                sb3.append(str);
                sb3.append(c12);
                str = sb3.toString();
            } else {
                throw new IllegalArgumentException("Invalid start/end guards: " + str);
            }
        }
        int i12 = 20;
        for (int i13 = 1; i13 < str.length() - 1; i13++) {
            if (!Character.isDigit(str.charAt(i13)) && str.charAt(i13) != '-' && str.charAt(i13) != '$') {
                if (C26992a.m108643h(f101681d, str.charAt(i13))) {
                    i12 += 10;
                } else {
                    throw new IllegalArgumentException("Cannot encode : '" + str.charAt(i13) + '\'');
                }
            } else {
                i12 += 9;
            }
        }
        boolean[] zArr = new boolean[i12 + (str.length() - 1)];
        int i14 = 0;
        for (int i15 = 0; i15 < str.length(); i15++) {
            char upperCase3 = Character.toUpperCase(str.charAt(i15));
            if (i15 == 0 || i15 == str.length() - 1) {
                if (upperCase3 != '*') {
                    if (upperCase3 != 'E') {
                        if (upperCase3 != 'N') {
                            if (upperCase3 == 'T') {
                                upperCase3 = 'A';
                            }
                        } else {
                            upperCase3 = 'B';
                        }
                    } else {
                        upperCase3 = 'D';
                    }
                } else {
                    upperCase3 = 'C';
                }
            }
            int i16 = 0;
            while (true) {
                char[] cArr3 = C26992a.f101671g;
                if (i16 < cArr3.length) {
                    if (upperCase3 == cArr3[i16]) {
                        i11 = C26992a.f101672h[i16];
                        break;
                    }
                    i16++;
                } else {
                    i11 = 0;
                    break;
                }
            }
            int i17 = 0;
            boolean z11 = true;
            while (true) {
                int i18 = 0;
                while (i17 < 7) {
                    zArr[i14] = z11;
                    i14++;
                    if (((i11 >> (6 - i17)) & 1) == 0 || i18 == 1) {
                        break;
                    }
                    i18++;
                }
                z11 = !z11;
                i17++;
            }
            if (i15 < str.length() - 1) {
                zArr[i14] = false;
                i14++;
            }
        }
        return zArr;
    }
}
