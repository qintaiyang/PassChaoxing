package p179d1;

import com.alibaba.fastjson2.InterfaceC3351j;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d1.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5678i {

    /* renamed from: a */
    public final byte[] f17337a;

    /* renamed from: b */
    public final int[] f17338b;

    /* renamed from: c */
    public final String[] f17339c;

    /* renamed from: d */
    public final int f17340d;

    /* renamed from: e */
    public final int f17341e;

    /* renamed from: f */
    public boolean f17342f;

    /* renamed from: e */
    public final String m19102e(int i9, int i10, char[] cArr) {
        int i11;
        int i12 = i10 + i9;
        byte[] bArr = this.f17337a;
        int i13 = 0;
        char c10 = 0;
        char c11 = 0;
        while (i9 < i12) {
            int i14 = i9 + 1;
            byte b2 = bArr[i9];
            if (c10 == 0) {
                int i15 = b2 & 255;
                if (i15 < 128) {
                    cArr[i13] = (char) i15;
                    i13++;
                } else if (i15 >= 224 || i15 <= 191) {
                    c11 = (char) (b2 & 15);
                    c10 = 2;
                } else {
                    i11 = b2 & 31;
                    c11 = (char) i11;
                    c10 = 1;
                }
            } else if (c10 == 1) {
                cArr[i13] = (char) ((b2 & InterfaceC3351j.a.f6103f0) | (c11 << 6));
                i13++;
                c10 = 0;
            } else if (c10 == 2) {
                i11 = (b2 & InterfaceC3351j.a.f6103f0) | (c11 << 6);
                c11 = (char) i11;
                c10 = 1;
            }
            i9 = i14;
        }
        return new String(cArr, 0, i13);
    }

    /* renamed from: a */
    public void m19098a(C5691v c5691v) {
        int i9;
        char[] cArr = new char[this.f17340d];
        if (this.f17342f) {
            int iM19099b = m19099b();
            for (int iM19104g = m19104g(iM19099b); iM19104g > 0; iM19104g--) {
                if ("RuntimeVisibleAnnotations".equals(m19103f(iM19099b + 2, cArr))) {
                    i9 = iM19099b + 8;
                    break;
                }
                iM19099b += m19100c(iM19099b + 4) + 6;
            }
            i9 = 0;
        } else {
            i9 = 0;
        }
        int i10 = this.f17341e;
        int iM19104g2 = m19104g(i10 + 6);
        int i11 = i10 + 8;
        for (int i12 = 0; i12 < iM19104g2; i12++) {
            i11 += 2;
        }
        int iM19100c = i11 + 2;
        int iM19100c2 = iM19100c;
        for (int iM19104g3 = m19104g(i11); iM19104g3 > 0; iM19104g3--) {
            iM19100c2 += 8;
            for (int iM19104g4 = m19104g(iM19100c2 + 6); iM19104g4 > 0; iM19104g4--) {
                iM19100c2 += m19100c(iM19100c2 + 2) + 6;
            }
        }
        int iM19100c3 = iM19100c2 + 2;
        for (int iM19104g5 = m19104g(iM19100c2); iM19104g5 > 0; iM19104g5--) {
            iM19100c3 += 8;
            for (int iM19104g6 = m19104g(iM19100c3 + 6); iM19104g6 > 0; iM19104g6--) {
                iM19100c3 += m19100c(iM19100c3 + 2) + 6;
            }
        }
        int iM19100c4 = iM19100c3 + 2;
        for (int iM19104g7 = m19104g(iM19100c3); iM19104g7 > 0; iM19104g7--) {
            iM19100c4 += m19100c(iM19100c4 + 2) + 6;
        }
        if (i9 != 0) {
            int i13 = i9 + 2;
            for (int iM19104g8 = m19104g(i9); iM19104g8 > 0; iM19104g8--) {
                c5691v.m19181c(m19103f(i13, cArr));
            }
        }
        for (int iM19104g9 = m19104g(i11); iM19104g9 > 0; iM19104g9--) {
            iM19100c += 8;
            for (int iM19104g10 = m19104g(iM19100c + 6); iM19104g10 > 0; iM19104g10--) {
                iM19100c += m19100c(iM19100c + 2) + 6;
            }
        }
        int iM19101d = iM19100c + 2;
        for (int iM19104g11 = m19104g(iM19100c); iM19104g11 > 0; iM19104g11--) {
            iM19101d = m19101d(c5691v, cArr, iM19101d);
        }
    }

    /* renamed from: b */
    public final int m19099b() {
        int i9 = this.f17341e;
        int iM19104g = i9 + 8 + (m19104g(i9 + 6) * 2);
        for (int iM19104g2 = m19104g(iM19104g); iM19104g2 > 0; iM19104g2--) {
            for (int iM19104g3 = m19104g(iM19104g + 8); iM19104g3 > 0; iM19104g3--) {
                iM19104g += m19100c(iM19104g + 12) + 6;
            }
            iM19104g += 8;
        }
        int iM19100c = iM19104g + 2;
        for (int iM19104g4 = m19104g(iM19100c); iM19104g4 > 0; iM19104g4--) {
            for (int iM19104g5 = m19104g(iM19100c + 8); iM19104g5 > 0; iM19104g5--) {
                iM19100c += m19100c(iM19100c + 12) + 6;
            }
            iM19100c += 8;
        }
        return iM19100c + 2;
    }

    /* renamed from: c */
    public final int m19100c(int i9) {
        byte[] bArr = this.f17337a;
        return (bArr[i9 + 3] & 255) | ((bArr[i9] & 255) << 24) | ((bArr[i9 + 1] & 255) << 16) | ((bArr[i9 + 2] & 255) << 8);
    }

    /* renamed from: g */
    public final int m19104g(int i9) {
        byte[] bArr = this.f17337a;
        return (bArr[i9 + 1] & 255) | ((bArr[i9] & 255) << 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C5678i(InputStream inputStream, boolean z9) throws IOException {
        int i9;
        this.f17342f = z9;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i10 = inputStream.read(bArr);
            i9 = 0;
            if (i10 == -1) {
                break;
            } else if (i10 > 0) {
                byteArrayOutputStream.write(bArr, 0, i10);
            }
        }
        inputStream.close();
        this.f17337a = byteArrayOutputStream.toByteArray();
        int[] iArr = new int[m19104g(8)];
        this.f17338b = iArr;
        int length = iArr.length;
        this.f17339c = new String[length];
        int i11 = 10;
        int i12 = 1;
        while (i12 < length) {
            int i13 = i11 + 1;
            this.f17338b[i12] = i13;
            byte b2 = this.f17337a[i11];
            int iM19104g = 3;
            if (b2 != 1) {
                if (b2 != 15) {
                    if (b2 != 18 && b2 != 3 && b2 != 4) {
                        if (b2 == 5 || b2 == 6) {
                            i12++;
                            iM19104g = 9;
                        } else {
                            switch (b2) {
                            }
                        }
                    } else {
                        iM19104g = 5;
                    }
                } else {
                    iM19104g = 4;
                }
            } else {
                iM19104g = 3 + m19104g(i13);
                if (iM19104g > i9) {
                    i9 = iM19104g;
                }
            }
            i11 += iM19104g;
            i12++;
        }
        this.f17340d = i9;
        this.f17341e = i11;
    }

    /* renamed from: d */
    public final int m19101d(C5691v c5691v, char[] cArr, int i9) {
        int iM19104g = m19104g(i9);
        String strM19103f = m19103f(i9 + 2, cArr);
        String strM19103f2 = m19103f(i9 + 4, cArr);
        int i10 = i9 + 8;
        int i11 = 0;
        int i12 = 0;
        for (int iM19104g2 = m19104g(i9 + 6); iM19104g2 > 0; iM19104g2--) {
            String strM19103f3 = m19103f(i10, cArr);
            int iM19100c = m19100c(i10 + 2);
            int i13 = i10 + 6;
            if (C5680k.f17355a.equals(strM19103f3)) {
                i12 = i13;
            }
            i10 = i13 + iM19100c;
        }
        C5685p c5685pM19182d = c5691v.m19182d(iM19104g, strM19103f, strM19103f2);
        if (c5685pM19182d != null && i12 != 0) {
            int iM19100c2 = i12 + 8 + m19100c(i12 + 4);
            int i14 = iM19100c2 + 2;
            for (int iM19104g3 = m19104g(iM19100c2); iM19104g3 > 0; iM19104g3--) {
                i14 += 8;
            }
            int iM19100c3 = i14 + 2;
            int i15 = 0;
            for (int iM19104g4 = m19104g(i14); iM19104g4 > 0; iM19104g4--) {
                String strM19103f4 = m19103f(iM19100c3, cArr);
                if ("LocalVariableTable".equals(strM19103f4)) {
                    i11 = iM19100c3 + 6;
                } else if ("LocalVariableTypeTable".equals(strM19103f4)) {
                    i15 = iM19100c3 + 6;
                }
                iM19100c3 += m19100c(iM19100c3 + 2) + 6;
            }
            if (i11 != 0) {
                if (i15 != 0) {
                    int iM19104g5 = m19104g(i15) * 3;
                    int i16 = i15 + 2;
                    int[] iArr = new int[iM19104g5];
                    while (iM19104g5 > 0) {
                        iArr[iM19104g5 - 1] = i16 + 6;
                        iArr[iM19104g5 - 2] = m19104g(i16 + 8);
                        iM19104g5 -= 3;
                        iArr[iM19104g5] = m19104g(i16);
                        i16 += 10;
                    }
                }
                int i17 = i11 + 2;
                for (int iM19104g6 = m19104g(i11); iM19104g6 > 0; iM19104g6--) {
                    c5685pM19182d.m19134b(m19103f(i17 + 4, cArr), m19104g(i17 + 8));
                    i17 += 10;
                }
            }
        }
        return i10;
    }

    /* renamed from: f */
    public final String m19103f(int i9, char[] cArr) {
        int iM19104g = m19104g(i9);
        String[] strArr = this.f17339c;
        String str = strArr[iM19104g];
        if (str != null) {
            return str;
        }
        int i10 = this.f17338b[iM19104g];
        String strM19102e = m19102e(i10 + 2, m19104g(i10), cArr);
        strArr[iM19104g] = strM19102e;
        return strM19102e;
    }
}
