package p501d1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d1.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32360i {

    /* renamed from: a */
    public final byte[] f124994a;

    /* renamed from: b */
    public final int[] f124995b;

    /* renamed from: c */
    public final String[] f124996c;

    /* renamed from: d */
    public final int f124997d;

    /* renamed from: e */
    public final int f124998e;

    /* renamed from: f */
    public boolean f124999f;

    /* renamed from: e */
    public final String m131857e(int i11, int i12, char[] cArr) {
        int i13;
        int i14 = i12 + i11;
        byte[] bArr = this.f124994a;
        int i15 = 0;
        char c11 = 0;
        char c12 = 0;
        while (i11 < i14) {
            int i16 = i11 + 1;
            byte b11 = bArr[i11];
            if (c11 == 0) {
                int i17 = b11 & 255;
                if (i17 < 128) {
                    cArr[i15] = (char) i17;
                    i15++;
                } else if (i17 >= 224 || i17 <= 191) {
                    c12 = (char) (b11 & 15);
                    c11 = 2;
                } else {
                    i13 = b11 & 31;
                    c12 = (char) i13;
                    c11 = 1;
                }
            } else if (c11 == 1) {
                cArr[i15] = (char) ((b11 & 63) | (c12 << 6));
                i15++;
                c11 = 0;
            } else if (c11 == 2) {
                i13 = (b11 & 63) | (c12 << 6);
                c12 = (char) i13;
                c11 = 1;
            }
            i11 = i16;
        }
        return new String(cArr, 0, i15);
    }

    /* renamed from: a */
    public void m131853a(C32373v c32373v) {
        int i11;
        char[] cArr = new char[this.f124997d];
        if (this.f124999f) {
            int iM131854b = m131854b();
            for (int iM131859g = m131859g(iM131854b); iM131859g > 0; iM131859g--) {
                if ("RuntimeVisibleAnnotations".equals(m131858f(iM131854b + 2, cArr))) {
                    i11 = iM131854b + 8;
                    break;
                }
                iM131854b += m131855c(iM131854b + 4) + 6;
            }
            i11 = 0;
        } else {
            i11 = 0;
        }
        int i12 = this.f124998e;
        int iM131859g2 = m131859g(i12 + 6);
        int i13 = i12 + 8;
        for (int i14 = 0; i14 < iM131859g2; i14++) {
            i13 += 2;
        }
        int iM131855c = i13 + 2;
        int iM131855c2 = iM131855c;
        for (int iM131859g3 = m131859g(i13); iM131859g3 > 0; iM131859g3--) {
            iM131855c2 += 8;
            for (int iM131859g4 = m131859g(iM131855c2 + 6); iM131859g4 > 0; iM131859g4--) {
                iM131855c2 += m131855c(iM131855c2 + 2) + 6;
            }
        }
        int iM131855c3 = iM131855c2 + 2;
        for (int iM131859g5 = m131859g(iM131855c2); iM131859g5 > 0; iM131859g5--) {
            iM131855c3 += 8;
            for (int iM131859g6 = m131859g(iM131855c3 + 6); iM131859g6 > 0; iM131859g6--) {
                iM131855c3 += m131855c(iM131855c3 + 2) + 6;
            }
        }
        int iM131855c4 = iM131855c3 + 2;
        for (int iM131859g7 = m131859g(iM131855c3); iM131859g7 > 0; iM131859g7--) {
            iM131855c4 += m131855c(iM131855c4 + 2) + 6;
        }
        if (i11 != 0) {
            int i15 = i11 + 2;
            for (int iM131859g8 = m131859g(i11); iM131859g8 > 0; iM131859g8--) {
                c32373v.m131936c(m131858f(i15, cArr));
            }
        }
        for (int iM131859g9 = m131859g(i13); iM131859g9 > 0; iM131859g9--) {
            iM131855c += 8;
            for (int iM131859g10 = m131859g(iM131855c + 6); iM131859g10 > 0; iM131859g10--) {
                iM131855c += m131855c(iM131855c + 2) + 6;
            }
        }
        int iM131856d = iM131855c + 2;
        for (int iM131859g11 = m131859g(iM131855c); iM131859g11 > 0; iM131859g11--) {
            iM131856d = m131856d(c32373v, cArr, iM131856d);
        }
    }

    /* renamed from: b */
    public final int m131854b() {
        int i11 = this.f124998e;
        int iM131859g = i11 + 8 + (m131859g(i11 + 6) * 2);
        for (int iM131859g2 = m131859g(iM131859g); iM131859g2 > 0; iM131859g2--) {
            for (int iM131859g3 = m131859g(iM131859g + 8); iM131859g3 > 0; iM131859g3--) {
                iM131859g += m131855c(iM131859g + 12) + 6;
            }
            iM131859g += 8;
        }
        int iM131855c = iM131859g + 2;
        for (int iM131859g4 = m131859g(iM131855c); iM131859g4 > 0; iM131859g4--) {
            for (int iM131859g5 = m131859g(iM131855c + 8); iM131859g5 > 0; iM131859g5--) {
                iM131855c += m131855c(iM131855c + 12) + 6;
            }
            iM131855c += 8;
        }
        return iM131855c + 2;
    }

    /* renamed from: c */
    public final int m131855c(int i11) {
        byte[] bArr = this.f124994a;
        return (bArr[i11 + 3] & 255) | ((bArr[i11] & 255) << 24) | ((bArr[i11 + 1] & 255) << 16) | ((bArr[i11 + 2] & 255) << 8);
    }

    /* renamed from: g */
    public final int m131859g(int i11) {
        byte[] bArr = this.f124994a;
        return (bArr[i11 + 1] & 255) | ((bArr[i11] & 255) << 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C32360i(InputStream inputStream, boolean z11) throws IOException {
        int i11;
        this.f124999f = z11;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i12 = inputStream.read(bArr);
            i11 = 0;
            if (i12 == -1) {
                break;
            } else if (i12 > 0) {
                byteArrayOutputStream.write(bArr, 0, i12);
            }
        }
        inputStream.close();
        this.f124994a = byteArrayOutputStream.toByteArray();
        int[] iArr = new int[m131859g(8)];
        this.f124995b = iArr;
        int length = iArr.length;
        this.f124996c = new String[length];
        int i13 = 10;
        int i14 = 1;
        while (i14 < length) {
            int i15 = i13 + 1;
            this.f124995b[i14] = i15;
            byte b11 = this.f124994a[i13];
            int iM131859g = 3;
            if (b11 != 1) {
                if (b11 != 15) {
                    if (b11 != 18 && b11 != 3 && b11 != 4) {
                        if (b11 == 5 || b11 == 6) {
                            i14++;
                            iM131859g = 9;
                        } else {
                            switch (b11) {
                            }
                        }
                    } else {
                        iM131859g = 5;
                    }
                } else {
                    iM131859g = 4;
                }
            } else {
                iM131859g = 3 + m131859g(i15);
                if (iM131859g > i11) {
                    i11 = iM131859g;
                }
            }
            i13 += iM131859g;
            i14++;
        }
        this.f124997d = i11;
        this.f124998e = i13;
    }

    /* renamed from: d */
    public final int m131856d(C32373v c32373v, char[] cArr, int i11) {
        int iM131859g = m131859g(i11);
        String strM131858f = m131858f(i11 + 2, cArr);
        String strM131858f2 = m131858f(i11 + 4, cArr);
        int i12 = i11 + 8;
        int i13 = 0;
        int i14 = 0;
        for (int iM131859g2 = m131859g(i11 + 6); iM131859g2 > 0; iM131859g2--) {
            String strM131858f3 = m131858f(i12, cArr);
            int iM131855c = m131855c(i12 + 2);
            int i15 = i12 + 6;
            if (C32362k.f125012a.equals(strM131858f3)) {
                i14 = i15;
            }
            i12 = i15 + iM131855c;
        }
        C32367p c32367pM131937d = c32373v.m131937d(iM131859g, strM131858f, strM131858f2);
        if (c32367pM131937d != null && i14 != 0) {
            int iM131855c2 = i14 + 8 + m131855c(i14 + 4);
            int i16 = iM131855c2 + 2;
            for (int iM131859g3 = m131859g(iM131855c2); iM131859g3 > 0; iM131859g3--) {
                i16 += 8;
            }
            int iM131855c3 = i16 + 2;
            int i17 = 0;
            for (int iM131859g4 = m131859g(i16); iM131859g4 > 0; iM131859g4--) {
                String strM131858f4 = m131858f(iM131855c3, cArr);
                if ("LocalVariableTable".equals(strM131858f4)) {
                    i13 = iM131855c3 + 6;
                } else if ("LocalVariableTypeTable".equals(strM131858f4)) {
                    i17 = iM131855c3 + 6;
                }
                iM131855c3 += m131855c(iM131855c3 + 2) + 6;
            }
            if (i13 != 0) {
                if (i17 != 0) {
                    int iM131859g5 = m131859g(i17) * 3;
                    int i18 = i17 + 2;
                    int[] iArr = new int[iM131859g5];
                    while (iM131859g5 > 0) {
                        iArr[iM131859g5 - 1] = i18 + 6;
                        iArr[iM131859g5 - 2] = m131859g(i18 + 8);
                        iM131859g5 -= 3;
                        iArr[iM131859g5] = m131859g(i18);
                        i18 += 10;
                    }
                }
                int i19 = i13 + 2;
                for (int iM131859g6 = m131859g(i13); iM131859g6 > 0; iM131859g6--) {
                    c32367pM131937d.m131889b(m131858f(i19 + 4, cArr), m131859g(i19 + 8));
                    i19 += 10;
                }
            }
        }
        return i12;
    }

    /* renamed from: f */
    public final String m131858f(int i11, char[] cArr) {
        int iM131859g = m131859g(i11);
        String[] strArr = this.f124996c;
        String str = strArr[iM131859g];
        if (str != null) {
            return str;
        }
        int i12 = this.f124995b[iM131859g];
        String strM131857e = m131857e(i12 + 2, m131859g(i12), cArr);
        strArr[iM131859g] = strM131857e;
        return strM131857e;
    }
}
