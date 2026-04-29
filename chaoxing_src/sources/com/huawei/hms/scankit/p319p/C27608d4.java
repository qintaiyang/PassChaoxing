package com.huawei.hms.scankit.p319p;

import com.baidu.mapapi.UIMsg;
import com.google.zxing.datamatrix.encoder.C26974j;
import java.util.Arrays;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.d4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27608d4 {
    /* renamed from: a */
    private static char m111218a(char c11, int i11) {
        int i12 = c11 + ((i11 * InterfaceC32369r.f125137C0) % 253) + 1;
        if (i12 > 254) {
            i12 += UIMsg.m_AppUI.V_WM_LISTLISTUPDATE;
        }
        return (char) i12;
    }

    /* renamed from: h */
    private static boolean m111231h(char c11) {
        return false;
    }

    /* renamed from: a */
    public static String m111223a(String str, EnumC27621e7 enumC27621e7, C27686l2 c27686l2, C27686l2 c27686l22) {
        int iM112409e = 0;
        InterfaceC27781v2[] interfaceC27781v2Arr = {new C27583b(), new C27604d0(), new C27641g7(), new C27712n8(), new C27754s2(), new C27703n()};
        C27808y2 c27808y2 = new C27808y2(str);
        c27808y2.m112401a(enumC27621e7);
        c27808y2.m112402a(c27686l2, c27686l22);
        if (str.startsWith(C26974j.f101583l) && str.endsWith(C26974j.f101585n)) {
            c27808y2.m112399a(C26974j.f101576e);
            c27808y2.m112400a(2);
            c27808y2.f104938f += 7;
        } else if (str.startsWith(C26974j.f101584m) && str.endsWith(C26974j.f101585n)) {
            c27808y2.m112399a(C26974j.f101577f);
            c27808y2.m112400a(2);
            c27808y2.f104938f += 7;
        }
        while (c27808y2.m112412i()) {
            if (iM112409e >= 0 && iM112409e < 6) {
                interfaceC27781v2Arr[iM112409e].mo111070a(c27808y2);
            }
            if (c27808y2.m112409e() >= 0) {
                iM112409e = c27808y2.m112409e();
                c27808y2.m112413j();
            }
        }
        int iM112398a = c27808y2.m112398a();
        c27808y2.m112415l();
        int iM111245a = c27808y2.m112411g().m111245a();
        if (iM112398a < iM111245a && iM112409e != 0 && iM112409e != 5 && iM112409e != 4) {
            c27808y2.m112399a((char) 254);
        }
        StringBuilder sbM112404b = c27808y2.m112404b();
        if (sbM112404b.length() < iM111245a) {
            sbM112404b.append(C26974j.f101572a);
        }
        while (sbM112404b.length() < iM111245a) {
            sbM112404b.append(m111218a(C26974j.f101572a, sbM112404b.length() + 1));
        }
        return c27808y2.m112404b().toString();
    }

    /* renamed from: b */
    public static boolean m111225b(char c11) {
        return c11 >= '0' && c11 <= '9';
    }

    /* renamed from: c */
    public static boolean m111226c(char c11) {
        return c11 >= 128 && c11 <= 255;
    }

    /* renamed from: d */
    private static boolean m111227d(char c11) {
        if (c11 == ' ') {
            return true;
        }
        if (c11 < '0' || c11 > '9') {
            return c11 >= 'A' && c11 <= 'Z';
        }
        return true;
    }

    /* renamed from: e */
    private static boolean m111228e(char c11) {
        return c11 >= ' ' && c11 <= '^';
    }

    /* renamed from: f */
    private static boolean m111229f(char c11) {
        if (c11 == ' ') {
            return true;
        }
        if (c11 < '0' || c11 > '9') {
            return c11 >= 'a' && c11 <= 'z';
        }
        return true;
    }

    /* renamed from: i */
    private static boolean m111232i(char c11) {
        return c11 == '\r' || c11 == '*' || c11 == '>';
    }

    /* renamed from: g */
    private static boolean m111230g(char c11) {
        if (!m111232i(c11) && c11 != ' ') {
            if (c11 < '0' || c11 > '9') {
                if (c11 < 'A' || c11 > 'Z') {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x0200, code lost:
    
        return 5;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m111220a(CharSequence charSequence, int i11, int i12) {
        float[] fArr;
        if (i11 >= charSequence.length()) {
            return i12;
        }
        int i13 = 6;
        float f11 = 1.0f;
        if (i12 == 0) {
            fArr = new float[]{0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.25f};
        } else {
            fArr = new float[6];
            fArr[0] = 1.0f;
            fArr[1] = 2.0f;
            fArr[2] = 2.0f;
            fArr[3] = 2.0f;
            fArr[4] = 2.0f;
            fArr[5] = 2.25f;
            fArr[i12] = 0.0f;
        }
        int i14 = 0;
        while (true) {
            int i15 = i11 + i14;
            if (i15 == charSequence.length()) {
                byte[] bArr = new byte[i13];
                int[] iArr = new int[i13];
                int iM111222a = m111222a(fArr, iArr, Integer.MAX_VALUE, bArr);
                int iM111221a = m111221a(bArr);
                if (C27795w7.m112305a(iArr, 0) && iArr[0] == iM111222a) {
                    return 0;
                }
                if (iM111221a == 1 && C27795w7.m112303a(bArr, 5) && bArr[5] > 0) {
                    return 5;
                }
                if (iM111221a == 1 && C27795w7.m112303a(bArr, 4) && bArr[4] > 0) {
                    return 4;
                }
                if (iM111221a == 1 && C27795w7.m112303a(bArr, 2) && bArr[2] > 0) {
                    return 2;
                }
                return (iM111221a == 1 && C27795w7.m112303a(bArr, 3) && bArr[3] > 0) ? 3 : 1;
            }
            char cCharAt = charSequence.charAt(i15);
            i14++;
            if (m111225b(cCharAt)) {
                fArr[0] = fArr[0] + 0.5f;
            } else if (m111226c(cCharAt)) {
                float fCeil = (float) Math.ceil(fArr[0]);
                fArr[0] = fCeil;
                fArr[0] = fCeil + 2.0f;
            } else {
                float fCeil2 = (float) Math.ceil(fArr[0]);
                fArr[0] = fCeil2;
                fArr[0] = fCeil2 + f11;
            }
            if (1 < fArr.length) {
                if (m111227d(cCharAt)) {
                    fArr[1] = fArr[1] + 0.6666667f;
                } else if (m111226c(cCharAt)) {
                    fArr[1] = fArr[1] + 2.6666667f;
                } else {
                    fArr[1] = fArr[1] + 1.3333334f;
                }
            }
            if (2 < fArr.length) {
                if (m111229f(cCharAt)) {
                    fArr[2] = fArr[2] + 0.6666667f;
                } else if (m111226c(cCharAt)) {
                    fArr[2] = fArr[2] + 2.6666667f;
                } else {
                    fArr[2] = fArr[2] + 1.3333334f;
                }
            }
            if (3 < fArr.length) {
                if (m111230g(cCharAt)) {
                    fArr[3] = fArr[3] + 0.6666667f;
                } else if (m111226c(cCharAt)) {
                    fArr[3] = fArr[3] + 4.3333335f;
                } else {
                    fArr[3] = fArr[3] + 3.3333333f;
                }
            }
            if (4 < fArr.length) {
                if (m111228e(cCharAt)) {
                    fArr[4] = fArr[4] + 0.75f;
                } else if (m111226c(cCharAt)) {
                    fArr[4] = fArr[4] + 4.25f;
                } else {
                    fArr[4] = fArr[4] + 3.25f;
                }
            }
            if (5 < fArr.length) {
                if (m111231h(cCharAt)) {
                    fArr[5] = fArr[5] + 4.0f;
                } else {
                    fArr[5] = fArr[5] + f11;
                }
            }
            if (i14 >= 4) {
                int[] iArr2 = new int[6];
                byte[] bArr2 = new byte[6];
                m111222a(fArr, iArr2, Integer.MAX_VALUE, bArr2);
                int iM111221a2 = m111221a(bArr2);
                int i16 = iArr2[0];
                int i17 = iArr2[5];
                if (i16 < i17 && i16 < iArr2[1] && i16 < iArr2[2] && i16 < iArr2[3] && i16 < iArr2[4]) {
                    return 0;
                }
                if (i17 < i16) {
                    break;
                }
                byte b11 = bArr2[1];
                byte b12 = bArr2[2];
                byte b13 = bArr2[3];
                byte b14 = bArr2[4];
                if (b11 + b12 + b13 + b14 == 0) {
                    break;
                }
                if (iM111221a2 == 1 && b14 > 0) {
                    return 4;
                }
                if (iM111221a2 == 1 && b12 > 0) {
                    return 2;
                }
                if (iM111221a2 == 1 && b13 > 0) {
                    return 3;
                }
                int i18 = iArr2[1];
                if (i18 + 1 < i16 && i18 + 1 < i17 && i18 + 1 < iArr2[4] && i18 + 1 < iArr2[2]) {
                    int i19 = iArr2[3];
                    if (i18 < i19) {
                        return 1;
                    }
                    if (i18 == i19) {
                        for (int i21 = i11 + i14 + 1; i21 < charSequence.length(); i21++) {
                            char cCharAt2 = charSequence.charAt(i21);
                            if (m111232i(cCharAt2)) {
                                return 3;
                            }
                            if (!m111230g(cCharAt2)) {
                                break;
                            }
                        }
                        return 1;
                    }
                }
            }
            i13 = 6;
            f11 = 1.0f;
        }
    }

    /* renamed from: a */
    private static int m111222a(float[] fArr, int[] iArr, int i11, byte[] bArr) {
        Arrays.fill(bArr, (byte) 0);
        for (int i12 = 0; i12 < 6; i12++) {
            int iCeil = (int) Math.ceil(fArr[i12]);
            iArr[i12] = iCeil;
            if (i11 > iCeil) {
                Arrays.fill(bArr, (byte) 0);
                i11 = iCeil;
            }
            if (i11 == iCeil) {
                bArr[i12] = (byte) (bArr[i12] + 1);
            }
        }
        return i11;
    }

    /* renamed from: a */
    private static int m111221a(byte[] bArr) {
        int i11 = 0;
        for (int i12 = 0; i12 < 6; i12++) {
            i11 += bArr[i12];
        }
        return i11;
    }

    /* renamed from: a */
    public static int m111219a(CharSequence charSequence, int i11) {
        int length = charSequence.length();
        int i12 = 0;
        if (i11 < length) {
            char cCharAt = charSequence.charAt(i11);
            while (m111225b(cCharAt) && i11 < length) {
                i12++;
                i11++;
                if (i11 < length) {
                    cCharAt = charSequence.charAt(i11);
                }
            }
        }
        return i12;
    }

    /* renamed from: a */
    public static void m111224a(char c11) {
        String hexString = Integer.toHexString(c11);
        throw new IllegalArgumentException("Illegal character: " + c11 + " (0x" + ("0000".substring(0, 4 - hexString.length()) + hexString) + ')');
    }
}
