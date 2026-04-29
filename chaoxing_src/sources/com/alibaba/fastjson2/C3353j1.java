package com.alibaba.fastjson2;

import com.alibaba.fastjson2.C3359l;
import com.alibaba.fastjson2.InterfaceC3351j;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C3749u0;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.j1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3353j1 extends C3349i1 {

    /* renamed from: Z */
    public static final long f6144Z = C3749u0.f7221a.arrayBaseOffset(byte[].class);

    /* JADX WARN: Failed to find 'out' block for switch in B:33:0x008a. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0288  */
    @Override // com.alibaba.fastjson2.C3349i1, com.alibaba.fastjson2.JSONReader
    /* renamed from: n2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String mo6850n2() {
        char c10;
        char c11;
        Charset charset;
        int i9;
        long j9;
        int i10;
        long j10;
        long j11;
        int i11;
        long j12;
        long j13;
        long j14;
        long j15;
        long j16;
        byte[] bArr = this.f6051N;
        int i12 = this.f5918c;
        byte b2 = bArr[i12];
        this.f6056S = b2;
        if (b2 == -81) {
            this.f5918c = i12 + 1;
            return null;
        }
        int i13 = i12 + 1;
        this.f5918c = i13;
        boolean z9 = b2 == Byte.MAX_VALUE;
        if (z9) {
            byte b10 = bArr[i13];
            this.f6056S = b10;
            if (b10 >= -16 && b10 <= 72) {
                int iMo6885x2 = mo6885x2();
                if (iMo6885x2 < 0) {
                    return this.f6060W.getName(-iMo6885x2);
                }
                long j17 = this.f6061X[(iMo6885x2 * 2) + 1];
                int i14 = (int) j17;
                this.f6056S = (byte) i14;
                this.f6055R = i14 >> 8;
                this.f6057T = (int) (j17 >> 32);
                return mo6751D0();
            }
            this.f5918c = i12 + 2;
        }
        int i15 = this.f5918c;
        this.f6057T = i15;
        byte b11 = this.f6056S;
        if (b11 < 73 || b11 > 121) {
            c10 = '\b';
            c11 = ' ';
            if (b11 == 122) {
                this.f6055R = m7304z3();
                this.f6057T = this.f5918c;
                charset = StandardCharsets.UTF_8;
            } else if (b11 == 123) {
                this.f6055R = m7304z3();
                this.f6057T = this.f5918c;
                charset = StandardCharsets.UTF_16;
            } else if (b11 == 124) {
                this.f6055R = m7304z3();
                this.f6057T = this.f5918c;
                charset = StandardCharsets.UTF_16LE;
            } else if (b11 == 125) {
                this.f6055R = m7304z3();
                this.f6057T = this.f5918c;
                charset = StandardCharsets.UTF_16BE;
            } else {
                charset = null;
            }
        } else {
            if (b11 == 121) {
                this.f6055R = m7304z3();
                this.f6057T = this.f5918c;
            } else {
                int i16 = b11 - 73;
                this.f6055R = i16;
                if (i15 + i16 >= bArr.length) {
                    throw new JSONException("illegal jsonb data");
                }
                switch (i16) {
                    case 1:
                        c10 = '\b';
                        c11 = ' ';
                        i9 = bArr[i15];
                        j11 = i9;
                        j12 = j11;
                        j13 = -1;
                        break;
                    case 2:
                        c10 = '\b';
                        c11 = ' ';
                        j9 = bArr[i15 + 1] << 8;
                        i10 = bArr[i15];
                        j10 = i10 & 255;
                        j11 = j10 + j9;
                        j12 = j11;
                        j13 = -1;
                        break;
                    case 3:
                        c10 = '\b';
                        c11 = ' ';
                        j9 = (bArr[i15 + 2] << 16) + ((bArr[i15 + 1] & 255) << 8);
                        i10 = bArr[i15];
                        j10 = i10 & 255;
                        j11 = j10 + j9;
                        j12 = j11;
                        j13 = -1;
                        break;
                    case 4:
                        c10 = '\b';
                        c11 = ' ';
                        i9 = C3749u0.f7221a.getInt(bArr, f6144Z + i15);
                        j11 = i9;
                        j12 = j11;
                        j13 = -1;
                        break;
                    case 5:
                        c10 = '\b';
                        c11 = ' ';
                        j9 = bArr[i15 + 4] << 32;
                        i11 = C3749u0.f7221a.getInt(bArr, f6144Z + i15);
                        j10 = i11 & 4294967295L;
                        j11 = j10 + j9;
                        j12 = j11;
                        j13 = -1;
                        break;
                    case 6:
                        c10 = '\b';
                        c11 = ' ';
                        j9 = (bArr[i15 + 5] << 40) + ((bArr[i15 + 4] & 255) << 32);
                        i11 = C3749u0.f7221a.getInt(bArr, f6144Z + i15);
                        j10 = i11 & 4294967295L;
                        j11 = j10 + j9;
                        j12 = j11;
                        j13 = -1;
                        break;
                    case 7:
                        c10 = '\b';
                        c11 = ' ';
                        j9 = (bArr[i15 + 6] << 48) + ((bArr[i15 + 5] & 255) << 40) + ((bArr[i15 + 4] & 255) << 32);
                        i11 = C3749u0.f7221a.getInt(bArr, f6144Z + i15);
                        j10 = i11 & 4294967295L;
                        j11 = j10 + j9;
                        j12 = j11;
                        j13 = -1;
                        break;
                    case 8:
                        c10 = '\b';
                        c11 = ' ';
                        j11 = C3749u0.f7221a.getLong(bArr, f6144Z + i15);
                        j12 = j11;
                        j13 = -1;
                        break;
                    case 9:
                        c10 = '\b';
                        c11 = ' ';
                        j14 = bArr[i15];
                        j15 = C3749u0.f7221a.getLong(bArr, f6144Z + i15 + 1);
                        j12 = j14;
                        j13 = j15;
                        break;
                    case 10:
                        c10 = '\b';
                        c11 = ' ';
                        Unsafe unsafe = C3749u0.f7221a;
                        long j18 = f6144Z;
                        j16 = unsafe.getShort(bArr, i15 + j18);
                        j15 = unsafe.getLong(this.f6051N, j18 + this.f5918c + 2);
                        j12 = j16;
                        j13 = j15;
                        break;
                    case 11:
                        c10 = '\b';
                        c11 = ' ';
                        j14 = (bArr[i15] << 16) + ((bArr[i15 + 1] & 255) << 8) + (bArr[i15 + 2] & 255);
                        j15 = C3749u0.f7221a.getLong(bArr, f6144Z + i15 + 3);
                        j12 = j14;
                        j13 = j15;
                        break;
                    case 12:
                        c10 = '\b';
                        c11 = ' ';
                        Unsafe unsafe2 = C3749u0.f7221a;
                        long j19 = f6144Z;
                        j16 = unsafe2.getInt(bArr, i15 + j19);
                        j15 = unsafe2.getLong(this.f6051N, j19 + this.f5918c + 4);
                        j12 = j16;
                        j13 = j15;
                        break;
                    case 13:
                        c10 = '\b';
                        c11 = ' ';
                        j16 = (r6.getInt(bArr, i15 + r7) & 4294967295L) + (bArr[i15 + 4] << 32);
                        j15 = C3749u0.f7221a.getLong(this.f6051N, f6144Z + this.f5918c + 5);
                        j12 = j16;
                        j13 = j15;
                        break;
                    case 14:
                        c10 = '\b';
                        c11 = ' ';
                        j16 = (r6.getInt(bArr, i15 + r7) & 4294967295L) + (bArr[i15 + 5] << 40) + ((bArr[i15 + 4] & 255) << 32);
                        j15 = C3749u0.f7221a.getLong(this.f6051N, f6144Z + this.f5918c + 6);
                        j12 = j16;
                        j13 = j15;
                        break;
                    case 15:
                        c10 = '\b';
                        c11 = ' ';
                        j16 = (r6.getInt(bArr, i15 + r7) & 4294967295L) + (bArr[i15 + 6] << 48) + ((bArr[i15 + 5] & 255) << 40) + ((bArr[i15 + 4] & 255) << 32);
                        j15 = C3749u0.f7221a.getLong(this.f6051N, f6144Z + this.f5918c + 7);
                        j12 = j16;
                        j13 = j15;
                        break;
                    case 16:
                        Unsafe unsafe3 = C3749u0.f7221a;
                        long j20 = f6144Z;
                        j12 = unsafe3.getLong(bArr, i15 + j20);
                        j13 = unsafe3.getLong(this.f6051N, j20 + this.f5918c + 8);
                        c10 = '\b';
                        c11 = ' ';
                        break;
                }
                if (j12 != -1) {
                    if (j13 != -1) {
                        C3359l.b[] bVarArr = C3359l.f6168m;
                        int length = ((int) j13) & (bVarArr.length - 1);
                        C3359l.b bVar = bVarArr[length];
                        if (bVar == null) {
                            String str = new String(this.f6051N, this.f5918c, this.f6055R, StandardCharsets.US_ASCII);
                            bVarArr[length] = new C3359l.b(str, j12, j13);
                            this.f5918c += this.f6055R;
                            return str;
                        }
                        if (bVar.f6183b == j12 && bVar.f6184c == j13) {
                            this.f5918c += this.f6055R;
                            return bVar.f6182a;
                        }
                    } else {
                        C3359l.c[] cVarArr = C3359l.f6167l;
                        int length2 = ((int) j12) & (cVarArr.length - 1);
                        C3359l.c cVar = cVarArr[length2];
                        if (cVar == null) {
                            String str2 = new String(this.f6051N, this.f5918c, this.f6055R, StandardCharsets.US_ASCII);
                            cVarArr[length2] = new C3359l.c(str2, j12);
                            this.f5918c += this.f6055R;
                            return str2;
                        }
                        if (cVar.f6186b == j12) {
                            this.f5918c += this.f6055R;
                            return cVar.f6185a;
                        }
                    }
                }
                charset = StandardCharsets.US_ASCII;
            }
            j12 = -1;
            j13 = -1;
            c10 = '\b';
            c11 = ' ';
            if (j12 != -1) {
            }
            charset = StandardCharsets.US_ASCII;
        }
        int i17 = this.f6055R;
        String name = i17 < 0 ? this.f6060W.getName(-i17) : null;
        if (name == null) {
            name = new String(this.f6051N, this.f5918c, this.f6055R, charset);
            this.f5918c += this.f6055R;
        }
        if (z9) {
            int iMo6885x22 = mo6885x2() * 2;
            int i18 = iMo6885x22 + 2;
            long[] jArr = this.f6061X;
            if (jArr.length < i18) {
                this.f6061X = Arrays.copyOf(jArr, jArr.length + 16);
            }
            this.f6061X[iMo6885x22 + 1] = (this.f6057T << c11) + (this.f6055R << c10) + this.f6056S;
        }
        return name;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d2  */
    @Override // com.alibaba.fastjson2.C3349i1, com.alibaba.fastjson2.JSONReader
    /* renamed from: o2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo6854o2() {
        boolean z9;
        char c10;
        long j9;
        long jMo7346e;
        int iMo6885x2;
        int iMo6885x22;
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        int i10 = i9 + 1;
        this.f5918c = i10;
        byte b2 = bArr[i9];
        this.f6056S = b2;
        boolean z10 = b2 == Byte.MAX_VALUE;
        if (z10) {
            byte b10 = bArr[i10];
            this.f6056S = b10;
            if (b10 >= -16 && b10 <= 72) {
                if (b10 < -16 || b10 > 47) {
                    iMo6885x22 = mo6885x2();
                } else {
                    this.f5918c = i9 + 2;
                    iMo6885x22 = b10;
                }
                if (iMo6885x22 < 0) {
                    return this.f6060W.mo7346e(-iMo6885x22);
                }
                int i11 = iMo6885x22 * 2;
                long[] jArr = this.f6061X;
                long j10 = jArr[i11 + 1];
                int i12 = (int) j10;
                this.f6056S = (byte) i12;
                this.f6055R = i12 >> 8;
                this.f6057T = (int) (j10 >> 32);
                return jArr[i11];
            }
            this.f5918c = i9 + 2;
        }
        this.f6057T = this.f5918c;
        byte b11 = this.f6056S;
        if (b11 >= 73 && b11 <= 120) {
            this.f6055R = b11 - 73;
        } else {
            if (b11 != 121 && b11 != 122) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("fieldName not support input type ");
                stringBuffer.append(C3347i.m7273M(this.f6056S));
                if (this.f6056S == -109) {
                    stringBuffer.append(" ");
                    stringBuffer.append(mo6819e3());
                }
                stringBuffer.append(", offset ");
                stringBuffer.append(this.f5918c);
                throw new JSONException(stringBuffer.toString());
            }
            this.f6055R = m7304z3();
            this.f6057T = this.f5918c;
        }
        int i13 = this.f6055R;
        if (i13 < 0) {
            jMo7346e = this.f6060W.mo7346e(-i13);
            z9 = z10;
            c10 = ' ';
        } else if (!C3359l.f6161f || i13 > 8) {
            z9 = z10;
            c10 = ' ';
            j9 = 0;
            jMo7346e = 0;
            if (jMo7346e == j9) {
                this.f5918c += this.f6055R;
            } else {
                jMo7346e = -3750763034362895579L;
                for (int i14 = 0; i14 < this.f6055R; i14++) {
                    byte[] bArr2 = this.f6051N;
                    this.f5918c = this.f5918c + 1;
                    jMo7346e = (jMo7346e ^ bArr2[r4]) * 1099511628211L;
                }
            }
        } else {
            int i15 = this.f5918c;
            int i16 = i15 + i13;
            byte[] bArr3 = this.f6051N;
            if (i16 < bArr3.length) {
                switch (i13) {
                    case 1:
                        z9 = z10;
                        c10 = ' ';
                        j9 = 0;
                        jMo7346e = bArr3[i15];
                        break;
                    case 2:
                        z9 = z10;
                        c10 = ' ';
                        j9 = 0;
                        jMo7346e = C3749u0.f7221a.getShort(bArr3, f6144Z + i15) & 65535;
                        break;
                    case 3:
                        z9 = z10;
                        c10 = ' ';
                        j9 = 0;
                        jMo7346e = (bArr3[i15 + 2] << InterfaceC3351j.a.f6093a0) + (C3749u0.f7221a.getShort(bArr3, f6144Z + i15) & 65535);
                        break;
                    case 4:
                        z9 = z10;
                        jMo7346e = C3749u0.f7221a.getInt(bArr3, f6144Z + i15);
                        c10 = ' ';
                        j9 = 0;
                        break;
                    case 5:
                        z9 = z10;
                        jMo7346e = (bArr3[i15 + 4] << 32) + (C3749u0.f7221a.getInt(bArr3, f6144Z + i15) & 4294967295L);
                        c10 = ' ';
                        j9 = 0;
                        break;
                    case 6:
                        z9 = z10;
                        Unsafe unsafe = C3749u0.f7221a;
                        long j11 = f6144Z;
                        jMo7346e = (unsafe.getShort(bArr3, (i15 + j11) + 4) << 32) + (unsafe.getInt(this.f6051N, j11 + this.f5918c) & 4294967295L);
                        c10 = ' ';
                        j9 = 0;
                        break;
                    case 7:
                        z9 = z10;
                        jMo7346e = (bArr3[i15 + 6] << 48) + ((bArr3[i15 + 5] & 255) << 40) + ((bArr3[i15 + 4] & 255) << 32) + (C3749u0.f7221a.getInt(bArr3, f6144Z + i15) & 4294967295L);
                        c10 = ' ';
                        j9 = 0;
                        break;
                    case 8:
                        jMo7346e = C3749u0.f7221a.getLong(bArr3, f6144Z + i15);
                        z9 = z10;
                        c10 = ' ';
                        j9 = 0;
                        break;
                }
                if (jMo7346e == j9) {
                }
            }
        }
        if (z9) {
            byte[] bArr4 = this.f6051N;
            int i17 = this.f5918c;
            byte b12 = bArr4[i17];
            this.f6054Q = b12;
            if (b12 < -16 || b12 > 47) {
                iMo6885x2 = mo6885x2();
            } else {
                this.f5918c = i17 + 1;
                iMo6885x2 = b12;
            }
            long j12 = (this.f6057T << c10) + (this.f6055R << 8) + this.f6056S;
            int i18 = iMo6885x2 * 2;
            int i19 = i18 + 2;
            long[] jArr2 = this.f6061X;
            if (jArr2.length < i19) {
                this.f6061X = Arrays.copyOf(jArr2, i18 + 18);
            }
            long[] jArr3 = this.f6061X;
            jArr3[i18] = jMo7346e;
            jArr3[i18 + 1] = j12;
        }
        return jMo7346e;
    }

    public C3353j1(JSONReader.C3311b c3311b, byte[] bArr, int i9, int i10) {
        super(c3311b, bArr, i9, i10);
    }
}
