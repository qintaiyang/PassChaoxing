package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import io.noties.markwon.ext.latex.C34207e;
import java.util.Collection;
import java.util.Collections;
import kotlin.text.C36700v0;
import p794nx.C38027b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.oned.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26997e extends AbstractC27010r {
    /* renamed from: j */
    public static void m108656j(int i11, int[] iArr) {
        for (int i12 = 0; i12 < 9; i12++) {
            int i13 = 1;
            if (((1 << (8 - i12)) & i11) != 0) {
                i13 = 2;
            }
            iArr[i12] = i13;
        }
    }

    @Override // com.google.zxing.oned.AbstractC27010r
    /* renamed from: h */
    public Collection<BarcodeFormat> mo108636h() {
        return Collections.singleton(BarcodeFormat.CODE_39);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00dc  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m108657k(String str) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt != 0) {
                if (cCharAt != ' ') {
                    if (cCharAt != '@') {
                        if (cCharAt != '`') {
                            if (cCharAt != '-' && cCharAt != '.') {
                                if (cCharAt <= 26) {
                                    sb2.append('$');
                                    sb2.append((char) (cCharAt + '@'));
                                } else if (cCharAt < ' ') {
                                    sb2.append('%');
                                    sb2.append((char) (cCharAt + C36700v0.f136560d));
                                } else if (cCharAt > ',' && cCharAt != '/' && cCharAt != ':') {
                                    if (cCharAt <= '9') {
                                        sb2.append(cCharAt);
                                    } else if (cCharAt <= '?') {
                                        sb2.append('%');
                                        sb2.append((char) (cCharAt + 11));
                                    } else if (cCharAt <= 'Z') {
                                        sb2.append(cCharAt);
                                    } else if (cCharAt <= '_') {
                                        sb2.append('%');
                                        sb2.append((char) (cCharAt + C38027b.f140439a));
                                    } else if (cCharAt <= 'z') {
                                        sb2.append('+');
                                        sb2.append((char) (cCharAt - ' '));
                                    } else if (cCharAt <= 127) {
                                        sb2.append('%');
                                        sb2.append((char) (cCharAt - '+'));
                                    } else {
                                        throw new IllegalArgumentException("Requested content contains a non-encodable character: '" + str.charAt(i11) + "'");
                                    }
                                } else {
                                    sb2.append('/');
                                    sb2.append((char) (cCharAt + C34207e.f129636e));
                                }
                            }
                        } else {
                            sb2.append("%W");
                        }
                    } else {
                        sb2.append("%V");
                    }
                } else {
                    sb2.append(cCharAt);
                }
            } else {
                sb2.append("%U");
            }
        }
        return sb2.toString();
    }

    @Override // com.google.zxing.oned.AbstractC27010r
    /* renamed from: e */
    public boolean[] mo108634e(String str) {
        int length = str.length();
        if (length <= 80) {
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    break;
                }
                if (C26996d.f101699e.indexOf(str.charAt(i11)) < 0) {
                    str = m108657k(str);
                    length = str.length();
                    if (length > 80) {
                        throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got " + length + " (extended full ASCII mode)");
                    }
                } else {
                    i11++;
                }
            }
            int[] iArr = new int[9];
            boolean[] zArr = new boolean[(length * 13) + 25];
            m108656j(148, iArr);
            int iM108685c = AbstractC27010r.m108685c(zArr, 0, iArr, true);
            int[] iArr2 = {1};
            int iM108685c2 = iM108685c + AbstractC27010r.m108685c(zArr, iM108685c, iArr2, false);
            for (int i12 = 0; i12 < length; i12++) {
                m108656j(C26996d.f101700f[C26996d.f101699e.indexOf(str.charAt(i12))], iArr);
                int iM108685c3 = iM108685c2 + AbstractC27010r.m108685c(zArr, iM108685c2, iArr, true);
                iM108685c2 = iM108685c3 + AbstractC27010r.m108685c(zArr, iM108685c3, iArr2, false);
            }
            m108656j(148, iArr);
            AbstractC27010r.m108685c(zArr, iM108685c2, iArr, true);
            return zArr;
        }
        throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got " + length);
    }
}
