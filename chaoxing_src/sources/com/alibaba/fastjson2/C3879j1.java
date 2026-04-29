package com.alibaba.fastjson2;

import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C4275u0;
import io.noties.markwon.ext.latex.C34207e;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import okhttp3.internal.p819ws.WebSocketProtocol;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.j1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3879j1 extends C3875i1 {

    /* renamed from: Z */
    public static final long f7871Z = C4275u0.f8948a.arrayBaseOffset(byte[].class);

    /* JADX WARN: Failed to find 'out' block for switch in B:33:0x008a. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0288  */
    @Override // com.alibaba.fastjson2.C3875i1, com.alibaba.fastjson2.JSONReader
    /* renamed from: n2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String mo10132n2() {
        char c11;
        char c12;
        Charset charset;
        int i11;
        long j11;
        int i12;
        long j12;
        long j13;
        int i13;
        long j14;
        long j15;
        long j16;
        long j17;
        long j18;
        byte[] bArr = this.f7778N;
        int i14 = this.f7645c;
        byte b11 = bArr[i14];
        this.f7783S = b11;
        if (b11 == -81) {
            this.f7645c = i14 + 1;
            return null;
        }
        int i15 = i14 + 1;
        this.f7645c = i15;
        boolean z11 = b11 == Byte.MAX_VALUE;
        if (z11) {
            byte b12 = bArr[i15];
            this.f7783S = b12;
            if (b12 >= -16 && b12 <= 72) {
                int iMo10167x2 = mo10167x2();
                if (iMo10167x2 < 0) {
                    return this.f7787W.getName(-iMo10167x2);
                }
                long j19 = this.f7788X[(iMo10167x2 * 2) + 1];
                int i16 = (int) j19;
                this.f7783S = (byte) i16;
                this.f7782R = i16 >> 8;
                this.f7784T = (int) (j19 >> 32);
                return mo10033D0();
            }
            this.f7645c = i14 + 2;
        }
        int i17 = this.f7645c;
        this.f7784T = i17;
        byte b13 = this.f7783S;
        if (b13 < 73 || b13 > 121) {
            c11 = '\b';
            c12 = C34207e.f129636e;
            if (b13 == 122) {
                this.f7782R = m10586z3();
                this.f7784T = this.f7645c;
                charset = StandardCharsets.UTF_8;
            } else if (b13 == 123) {
                this.f7782R = m10586z3();
                this.f7784T = this.f7645c;
                charset = StandardCharsets.UTF_16;
            } else if (b13 == 124) {
                this.f7782R = m10586z3();
                this.f7784T = this.f7645c;
                charset = StandardCharsets.UTF_16LE;
            } else if (b13 == 125) {
                this.f7782R = m10586z3();
                this.f7784T = this.f7645c;
                charset = StandardCharsets.UTF_16BE;
            } else {
                charset = null;
            }
        } else {
            if (b13 == 121) {
                this.f7782R = m10586z3();
                this.f7784T = this.f7645c;
            } else {
                int i18 = b13 - 73;
                this.f7782R = i18;
                if (i17 + i18 >= bArr.length) {
                    throw new JSONException("illegal jsonb data");
                }
                switch (i18) {
                    case 1:
                        c11 = '\b';
                        c12 = C34207e.f129636e;
                        i11 = bArr[i17];
                        j13 = i11;
                        j14 = j13;
                        j15 = -1;
                        break;
                    case 2:
                        c11 = '\b';
                        c12 = C34207e.f129636e;
                        j11 = bArr[i17 + 1] << 8;
                        i12 = bArr[i17];
                        j12 = i12 & 255;
                        j13 = j12 + j11;
                        j14 = j13;
                        j15 = -1;
                        break;
                    case 3:
                        c11 = '\b';
                        c12 = C34207e.f129636e;
                        j11 = (bArr[i17 + 2] << 16) + ((bArr[i17 + 1] & 255) << 8);
                        i12 = bArr[i17];
                        j12 = i12 & 255;
                        j13 = j12 + j11;
                        j14 = j13;
                        j15 = -1;
                        break;
                    case 4:
                        c11 = '\b';
                        c12 = C34207e.f129636e;
                        i11 = C4275u0.f8948a.getInt(bArr, f7871Z + i17);
                        j13 = i11;
                        j14 = j13;
                        j15 = -1;
                        break;
                    case 5:
                        c11 = '\b';
                        c12 = C34207e.f129636e;
                        j11 = bArr[i17 + 4] << 32;
                        i13 = C4275u0.f8948a.getInt(bArr, f7871Z + i17);
                        j12 = i13 & 4294967295L;
                        j13 = j12 + j11;
                        j14 = j13;
                        j15 = -1;
                        break;
                    case 6:
                        c11 = '\b';
                        c12 = C34207e.f129636e;
                        j11 = (bArr[i17 + 5] << 40) + ((bArr[i17 + 4] & 255) << 32);
                        i13 = C4275u0.f8948a.getInt(bArr, f7871Z + i17);
                        j12 = i13 & 4294967295L;
                        j13 = j12 + j11;
                        j14 = j13;
                        j15 = -1;
                        break;
                    case 7:
                        c11 = '\b';
                        c12 = C34207e.f129636e;
                        j11 = (bArr[i17 + 6] << 48) + ((bArr[i17 + 5] & 255) << 40) + ((bArr[i17 + 4] & 255) << 32);
                        i13 = C4275u0.f8948a.getInt(bArr, f7871Z + i17);
                        j12 = i13 & 4294967295L;
                        j13 = j12 + j11;
                        j14 = j13;
                        j15 = -1;
                        break;
                    case 8:
                        c11 = '\b';
                        c12 = C34207e.f129636e;
                        j13 = C4275u0.f8948a.getLong(bArr, f7871Z + i17);
                        j14 = j13;
                        j15 = -1;
                        break;
                    case 9:
                        c11 = '\b';
                        c12 = C34207e.f129636e;
                        j16 = bArr[i17];
                        j17 = C4275u0.f8948a.getLong(bArr, f7871Z + i17 + 1);
                        j14 = j16;
                        j15 = j17;
                        break;
                    case 10:
                        c11 = '\b';
                        c12 = C34207e.f129636e;
                        Unsafe unsafe = C4275u0.f8948a;
                        long j21 = f7871Z;
                        j18 = unsafe.getShort(bArr, i17 + j21);
                        j17 = unsafe.getLong(this.f7778N, j21 + this.f7645c + 2);
                        j14 = j18;
                        j15 = j17;
                        break;
                    case 11:
                        c11 = '\b';
                        c12 = C34207e.f129636e;
                        j16 = (bArr[i17] << 16) + ((bArr[i17 + 1] & 255) << 8) + (bArr[i17 + 2] & 255);
                        j17 = C4275u0.f8948a.getLong(bArr, f7871Z + i17 + 3);
                        j14 = j16;
                        j15 = j17;
                        break;
                    case 12:
                        c11 = '\b';
                        c12 = C34207e.f129636e;
                        Unsafe unsafe2 = C4275u0.f8948a;
                        long j22 = f7871Z;
                        j18 = unsafe2.getInt(bArr, i17 + j22);
                        j17 = unsafe2.getLong(this.f7778N, j22 + this.f7645c + 4);
                        j14 = j18;
                        j15 = j17;
                        break;
                    case 13:
                        c11 = '\b';
                        c12 = C34207e.f129636e;
                        j18 = (r6.getInt(bArr, i17 + r7) & 4294967295L) + (bArr[i17 + 4] << 32);
                        j17 = C4275u0.f8948a.getLong(this.f7778N, f7871Z + this.f7645c + 5);
                        j14 = j18;
                        j15 = j17;
                        break;
                    case 14:
                        c11 = '\b';
                        c12 = C34207e.f129636e;
                        j18 = (r6.getInt(bArr, i17 + r7) & 4294967295L) + (bArr[i17 + 5] << 40) + ((bArr[i17 + 4] & 255) << 32);
                        j17 = C4275u0.f8948a.getLong(this.f7778N, f7871Z + this.f7645c + 6);
                        j14 = j18;
                        j15 = j17;
                        break;
                    case 15:
                        int i19 = bArr[i17 + 5];
                        c11 = '\b';
                        c12 = C34207e.f129636e;
                        long j23 = (bArr[i17 + 6] << 48) + ((i19 & 255) << 40) + ((bArr[i17 + 4] & 255) << 32);
                        j18 = (r6.getInt(bArr, i17 + r7) & 4294967295L) + j23;
                        j17 = C4275u0.f8948a.getLong(this.f7778N, f7871Z + this.f7645c + 7);
                        j14 = j18;
                        j15 = j17;
                        break;
                    case 16:
                        Unsafe unsafe3 = C4275u0.f8948a;
                        long j24 = f7871Z;
                        j14 = unsafe3.getLong(bArr, i17 + j24);
                        j15 = unsafe3.getLong(this.f7778N, j24 + this.f7645c + 8);
                        c11 = '\b';
                        c12 = C34207e.f129636e;
                        break;
                }
                if (j14 != -1) {
                    if (j15 != -1) {
                        C3885l.b[] bVarArr = C3885l.f7895m;
                        int length = ((int) j15) & (bVarArr.length - 1);
                        C3885l.b bVar = bVarArr[length];
                        if (bVar == null) {
                            String str = new String(this.f7778N, this.f7645c, this.f7782R, StandardCharsets.US_ASCII);
                            bVarArr[length] = new C3885l.b(str, j14, j15);
                            this.f7645c += this.f7782R;
                            return str;
                        }
                        if (bVar.f7910b == j14 && bVar.f7911c == j15) {
                            this.f7645c += this.f7782R;
                            return bVar.f7909a;
                        }
                    } else {
                        C3885l.c[] cVarArr = C3885l.f7894l;
                        int length2 = ((int) j14) & (cVarArr.length - 1);
                        C3885l.c cVar = cVarArr[length2];
                        if (cVar == null) {
                            String str2 = new String(this.f7778N, this.f7645c, this.f7782R, StandardCharsets.US_ASCII);
                            cVarArr[length2] = new C3885l.c(str2, j14);
                            this.f7645c += this.f7782R;
                            return str2;
                        }
                        if (cVar.f7913b == j14) {
                            this.f7645c += this.f7782R;
                            return cVar.f7912a;
                        }
                    }
                }
                charset = StandardCharsets.US_ASCII;
            }
            j14 = -1;
            j15 = -1;
            c11 = '\b';
            c12 = C34207e.f129636e;
            if (j14 != -1) {
            }
            charset = StandardCharsets.US_ASCII;
        }
        int i21 = this.f7782R;
        String name = i21 < 0 ? this.f7787W.getName(-i21) : null;
        if (name == null) {
            name = new String(this.f7778N, this.f7645c, this.f7782R, charset);
            this.f7645c += this.f7782R;
        }
        if (z11) {
            int iMo10167x22 = mo10167x2() * 2;
            int i22 = iMo10167x22 + 2;
            long[] jArr = this.f7788X;
            if (jArr.length < i22) {
                this.f7788X = Arrays.copyOf(jArr, jArr.length + 16);
            }
            this.f7788X[iMo10167x22 + 1] = (this.f7784T << c12) + (this.f7782R << c11) + this.f7783S;
        }
        return name;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01d2  */
    @Override // com.alibaba.fastjson2.C3875i1, com.alibaba.fastjson2.JSONReader
    /* renamed from: o2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo10136o2() {
        boolean z11;
        char c11;
        long j11;
        long jMo10628e;
        int iMo10167x2;
        int iMo10167x22;
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        int i12 = i11 + 1;
        this.f7645c = i12;
        byte b11 = bArr[i11];
        this.f7783S = b11;
        boolean z12 = b11 == Byte.MAX_VALUE;
        if (z12) {
            byte b12 = bArr[i12];
            this.f7783S = b12;
            if (b12 >= -16 && b12 <= 72) {
                if (b12 < -16 || b12 > 47) {
                    iMo10167x22 = mo10167x2();
                } else {
                    this.f7645c = i11 + 2;
                    iMo10167x22 = b12;
                }
                if (iMo10167x22 < 0) {
                    return this.f7787W.mo10628e(-iMo10167x22);
                }
                int i13 = iMo10167x22 * 2;
                long[] jArr = this.f7788X;
                long j12 = jArr[i13 + 1];
                int i14 = (int) j12;
                this.f7783S = (byte) i14;
                this.f7782R = i14 >> 8;
                this.f7784T = (int) (j12 >> 32);
                return jArr[i13];
            }
            this.f7645c = i11 + 2;
        }
        this.f7784T = this.f7645c;
        byte b13 = this.f7783S;
        if (b13 >= 73 && b13 <= 120) {
            this.f7782R = b13 - 73;
        } else {
            if (b13 != 121 && b13 != 122) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("fieldName not support input type ");
                stringBuffer.append(C3873i.m10555M(this.f7783S));
                if (this.f7783S == -109) {
                    stringBuffer.append(" ");
                    stringBuffer.append(mo10101e3());
                }
                stringBuffer.append(", offset ");
                stringBuffer.append(this.f7645c);
                throw new JSONException(stringBuffer.toString());
            }
            this.f7782R = m10586z3();
            this.f7784T = this.f7645c;
        }
        int i15 = this.f7782R;
        if (i15 < 0) {
            jMo10628e = this.f7787W.mo10628e(-i15);
            z11 = z12;
            c11 = C34207e.f129636e;
        } else if (!C3885l.f7888f || i15 > 8) {
            z11 = z12;
            c11 = C34207e.f129636e;
            j11 = 0;
            jMo10628e = 0;
            if (jMo10628e == j11) {
                this.f7645c += this.f7782R;
            } else {
                jMo10628e = -3750763034362895579L;
                for (int i16 = 0; i16 < this.f7782R; i16++) {
                    byte[] bArr2 = this.f7778N;
                    this.f7645c = this.f7645c + 1;
                    jMo10628e = (jMo10628e ^ bArr2[r4]) * 1099511628211L;
                }
            }
        } else {
            int i17 = this.f7645c;
            int i18 = i17 + i15;
            byte[] bArr3 = this.f7778N;
            if (i18 < bArr3.length) {
                switch (i15) {
                    case 1:
                        z11 = z12;
                        c11 = C34207e.f129636e;
                        j11 = 0;
                        jMo10628e = bArr3[i17];
                        break;
                    case 2:
                        z11 = z12;
                        c11 = C34207e.f129636e;
                        j11 = 0;
                        jMo10628e = C4275u0.f8948a.getShort(bArr3, f7871Z + i17) & WebSocketProtocol.PAYLOAD_SHORT_MAX;
                        break;
                    case 3:
                        z11 = z12;
                        long j13 = bArr3[i17 + 2] << 16;
                        Unsafe unsafe = C4275u0.f8948a;
                        long j14 = f7871Z;
                        c11 = C34207e.f129636e;
                        j11 = 0;
                        jMo10628e = j13 + (unsafe.getShort(bArr3, j14 + i17) & WebSocketProtocol.PAYLOAD_SHORT_MAX);
                        break;
                    case 4:
                        z11 = z12;
                        jMo10628e = C4275u0.f8948a.getInt(bArr3, f7871Z + i17);
                        c11 = C34207e.f129636e;
                        j11 = 0;
                        break;
                    case 5:
                        z11 = z12;
                        jMo10628e = (bArr3[i17 + 4] << 32) + (C4275u0.f8948a.getInt(bArr3, f7871Z + i17) & 4294967295L);
                        c11 = C34207e.f129636e;
                        j11 = 0;
                        break;
                    case 6:
                        z11 = z12;
                        Unsafe unsafe2 = C4275u0.f8948a;
                        long j15 = f7871Z;
                        jMo10628e = (unsafe2.getShort(bArr3, (i17 + j15) + 4) << 32) + (unsafe2.getInt(this.f7778N, j15 + this.f7645c) & 4294967295L);
                        c11 = C34207e.f129636e;
                        j11 = 0;
                        break;
                    case 7:
                        z11 = z12;
                        jMo10628e = (bArr3[i17 + 6] << 48) + ((bArr3[i17 + 5] & 255) << 40) + ((bArr3[i17 + 4] & 255) << 32) + (C4275u0.f8948a.getInt(bArr3, f7871Z + i17) & 4294967295L);
                        c11 = C34207e.f129636e;
                        j11 = 0;
                        break;
                    case 8:
                        jMo10628e = C4275u0.f8948a.getLong(bArr3, f7871Z + i17);
                        z11 = z12;
                        c11 = C34207e.f129636e;
                        j11 = 0;
                        break;
                }
                if (jMo10628e == j11) {
                }
            }
        }
        if (z11) {
            byte[] bArr4 = this.f7778N;
            int i19 = this.f7645c;
            byte b14 = bArr4[i19];
            this.f7781Q = b14;
            if (b14 < -16 || b14 > 47) {
                iMo10167x2 = mo10167x2();
            } else {
                this.f7645c = i19 + 1;
                iMo10167x2 = b14;
            }
            long j16 = (this.f7784T << c11) + (this.f7782R << 8) + this.f7783S;
            int i21 = iMo10167x2 * 2;
            int i22 = i21 + 2;
            long[] jArr2 = this.f7788X;
            if (jArr2.length < i22) {
                this.f7788X = Arrays.copyOf(jArr2, i21 + 18);
            }
            long[] jArr3 = this.f7788X;
            jArr3[i21] = jMo10628e;
            jArr3[i21 + 1] = j16;
        }
        return jMo10628e;
    }

    public C3879j1(JSONReader.C3837b c3837b, byte[] bArr, int i11, int i12) {
        super(c3837b, bArr, i11, i12);
    }
}
