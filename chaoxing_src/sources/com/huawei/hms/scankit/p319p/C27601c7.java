package com.huawei.hms.scankit.p319p;

import java.nio.charset.Charset;
import java.util.Map;
import p637hx.C33715o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.c7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27601c7 {

    /* renamed from: a */
    private static final String f103983a;

    /* renamed from: b */
    private static final boolean f103984b;

    /* renamed from: a */
    public static String m111186a(byte[] bArr, Map<EnumC27685l1, ?> map) {
        int i11;
        int[] iArr;
        boolean z11;
        if (map != null) {
            EnumC27685l1 enumC27685l1 = EnumC27685l1.f104404h;
            if (map.containsKey(enumC27685l1)) {
                return map.get(enumC27685l1).toString();
            }
        }
        int[] iArr2 = new int[15];
        iArr2[0] = bArr.length;
        iArr2[1] = 1;
        iArr2[2] = 1;
        iArr2[3] = 1;
        boolean z12 = bArr.length > 3 && bArr[0] == -17 && bArr[1] == -69 && bArr[2] == -65;
        int i12 = 0;
        while (true) {
            i11 = iArr2[0];
            if (i12 >= i11 || !(iArr2[1] == 1 || iArr2[2] == 1 || iArr2[3] == 1)) {
                break;
            }
            int i13 = bArr[i12] & 255;
            m111190c(i13, iArr2);
            m111189b(i13, iArr2);
            m111188a(i13, iArr2);
            i12++;
        }
        if (iArr2[3] == 1) {
            iArr = iArr2;
            z11 = true;
        } else {
            iArr = iArr2;
            z11 = false;
        }
        return m111187a(bArr, z11, iArr[2] == 1, iArr[1] == 1, iArr[4], iArr[8], z12, iArr[5], iArr[6], iArr[7], iArr[12], iArr[13], iArr[9], iArr[14], i11);
    }

    /* renamed from: b */
    private static void m111189b(int i11, int[] iArr) {
        if (iArr[2] == 1) {
            int i12 = iArr[8];
            if (i12 > 0) {
                if (i11 < 64 || i11 == 127 || i11 > 252) {
                    iArr[2] = 0;
                    return;
                } else {
                    iArr[8] = i12 - 1;
                    return;
                }
            }
            if (i11 == 128 || i11 == 160 || i11 > 239) {
                iArr[2] = 0;
                return;
            }
            if (i11 > 160 && i11 < 224) {
                iArr[9] = iArr[9] + 1;
                iArr[11] = 0;
                int i13 = iArr[10] + 1;
                iArr[10] = i13;
                if (i13 > iArr[12]) {
                    iArr[12] = i13;
                    return;
                }
                return;
            }
            if (i11 <= 127) {
                iArr[10] = 0;
                iArr[11] = 0;
                return;
            }
            iArr[8] = i12 + 1;
            iArr[10] = 0;
            int i14 = iArr[11] + 1;
            iArr[11] = i14;
            if (i14 > iArr[13]) {
                iArr[13] = i14;
            }
        }
    }

    /* renamed from: c */
    private static void m111190c(int i11, int[] iArr) {
        if (iArr[3] == 1) {
            int i12 = iArr[4];
            if (i12 > 0) {
                if ((i11 & 128) == 0) {
                    iArr[3] = 0;
                    return;
                } else {
                    iArr[4] = i12 - 1;
                    return;
                }
            }
            if ((i11 & 128) != 0) {
                if ((i11 & 64) == 0) {
                    iArr[3] = 0;
                    return;
                }
                iArr[4] = i12 + 1;
                if ((i11 & 32) == 0) {
                    iArr[5] = iArr[5] + 1;
                    return;
                }
                iArr[4] = i12 + 2;
                if ((i11 & 16) == 0) {
                    iArr[6] = iArr[6] + 1;
                    return;
                }
                iArr[4] = i12 + 3;
                if ((i11 & 8) == 0) {
                    iArr[7] = iArr[7] + 1;
                } else {
                    iArr[3] = 0;
                }
            }
        }
    }

    static {
        boolean z11;
        String strName = Charset.defaultCharset().name();
        f103983a = strName;
        if (!C33715o.f129070f.equalsIgnoreCase(strName) && !"EUC_JP".equalsIgnoreCase(strName)) {
            z11 = false;
        } else {
            z11 = true;
        }
        f103984b = z11;
    }

    /* renamed from: a */
    private static void m111188a(int i11, int[] iArr) {
        if (iArr[1] == 1) {
            if (i11 > 127 && i11 < 160) {
                iArr[1] = 0;
                return;
            }
            if (i11 > 159) {
                if (i11 < 192 || i11 == 215 || i11 == 247) {
                    iArr[14] = iArr[14] + 1;
                }
            }
        }
    }

    /* renamed from: a */
    public static String m111187a(byte[] bArr, boolean z11, boolean z12, boolean z13, int i11, int i12, boolean z14, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i21) {
        if (z11 && i11 > 0) {
            z11 = false;
        }
        if (z12 && i12 > 0) {
            z12 = false;
        }
        if (z11 && (z14 || i13 + i14 + i15 > 0)) {
            return "UTF8";
        }
        if (m111185a(bArr).booleanValue()) {
            return "GBK";
        }
        if (z12 && (f103984b || i16 >= 3 || i17 >= 3)) {
            return C33715o.f129070f;
        }
        if (z13 && z12) {
            return (!(i16 == 2 && i18 == 2) && i19 * 10 < i21) ? "ISO8859_1" : C33715o.f129070f;
        }
        if (z13 && i19 * 10 < i21) {
            return "ISO8859_1";
        }
        if (z12) {
            return C33715o.f129070f;
        }
        if (z11) {
            return "UTF8";
        }
        if (!z11 && "UTF-8".equals(f103983a)) {
            return C33715o.f129071g;
        }
        return f103983a;
    }

    /* renamed from: a */
    public static Boolean m111185a(byte[] bArr) {
        int length = bArr.length;
        boolean z11 = false;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                z11 = true;
                break;
            }
            byte b11 = bArr[i11];
            if ((b11 & 128) != 0) {
                int i12 = b11 & 255;
                if ((i12 < 170 && i12 > 160) || (i12 < 248 && i12 > 175)) {
                    i11++;
                    if (i11 >= length) {
                        break;
                    }
                    byte b12 = bArr[i11];
                    if ((b12 & 255) >= 255 || (b12 & 255) <= 160 || (b12 & 255) == 127) {
                        break;
                    }
                } else if (i12 < 161 && i12 > 128) {
                    i11++;
                    if (i11 >= length) {
                        break;
                    }
                    byte b13 = bArr[i11];
                    if ((b13 & 255) >= 255 || (b13 & 255) <= 63 || (b13 & 255) == 127) {
                        break;
                    }
                } else {
                    if (((i12 >= 255 || i12 <= 169) && (i12 >= 170 || i12 <= 167)) || (i11 = i11 + 1) >= length) {
                        break;
                    }
                    byte b14 = bArr[i11];
                    if ((b14 & 255) >= 161 || (b14 & 255) <= 63 || (b14 & 255) == 127) {
                        break;
                    }
                }
            }
            i11++;
        }
        return Boolean.valueOf(z11);
    }
}
