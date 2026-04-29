package com.alibaba.fastjson2;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4255k0;
import com.alibaba.fastjson2.util.C4257l0;
import com.alibaba.fastjson2.util.C4281z;
import com.huawei.hms.framework.common.ExceptionCode;
import io.noties.markwon.ext.latex.C34207e;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.text.C36700v0;
import p1136yw.C41784a;
import p563f2.C32947a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.r2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3912r2 extends JSONWriter {

    /* renamed from: q */
    public static final char[] f7951q = "{\"$ref\":".toCharArray();

    /* renamed from: o */
    public char[] f7952o;

    /* renamed from: p */
    public final int f7953p;

    /* renamed from: A2 */
    public static void m10653A2(long j11, char[] cArr, int i11, int i12) {
        int i13 = i12 + i11;
        do {
            i13--;
            cArr[i13] = JSONWriter.f7693n[((int) j11) & 15];
            j11 >>>= 4;
        } while (i13 > i11);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: D */
    public byte[] mo10225D(Charset charset) {
        int i11;
        int i12 = 0;
        while (true) {
            i11 = this.f7700g;
            if (i12 < i11) {
                if (this.f7952o[i12] >= 128) {
                    break;
                }
                i12++;
            } else if (charset == StandardCharsets.UTF_8 || charset == StandardCharsets.ISO_8859_1 || charset == StandardCharsets.US_ASCII) {
                byte[] bArr = new byte[i11];
                for (int i13 = 0; i13 < this.f7700g; i13++) {
                    bArr[i13] = (byte) this.f7952o[i13];
                }
                return bArr;
            }
        }
        return new String(this.f7952o, 0, i11).getBytes(charset);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: v */
    public byte[] mo10322v() {
        int i11 = 0;
        while (true) {
            int i12 = this.f7700g;
            if (i11 >= i12) {
                byte[] bArr = new byte[i12];
                for (int i13 = 0; i13 < this.f7700g; i13++) {
                    bArr[i13] = (byte) this.f7952o[i13];
                }
                return bArr;
            }
            char[] cArr = this.f7952o;
            if (cArr[i11] >= 128) {
                byte[] bArr2 = new byte[i12 * 3];
                return Arrays.copyOf(bArr2, C4281z.m11259e(cArr, 0, i12, bArr2, 0));
            }
            i11++;
        }
    }

    public C3912r2(JSONWriter.C3839a c3839a) {
        super(c3839a, StandardCharsets.UTF_16);
        int iIdentityHashCode = System.identityHashCode(Thread.currentThread()) & 3;
        this.f7953p = iIdentityHashCode;
        char[] cArrM10599c = C3885l.m10599c(iIdentityHashCode);
        this.f7952o = cArrM10599c;
        if (cArrM10599c == null) {
            this.f7952o = new char[1024];
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: A1 */
    public void mo10220A1(int i11, int i12, int i13) {
        m10654z2(this.f7700g + 12);
        char[] cArr = this.f7952o;
        int i14 = this.f7700g;
        char c11 = this.f7705l;
        cArr[i14] = c11;
        cArr[i14 + 1] = (char) ((i11 / 1000) + 48);
        cArr[i14 + 2] = (char) (((i11 / 100) % 10) + 48);
        cArr[i14 + 3] = (char) (((i11 / 10) % 10) + 48);
        cArr[i14 + 4] = (char) ((i11 % 10) + 48);
        cArr[i14 + 5] = '-';
        cArr[i14 + 6] = (char) ((i12 / 10) + 48);
        cArr[i14 + 7] = (char) ((i12 % 10) + 48);
        cArr[i14 + 8] = '-';
        cArr[i14 + 9] = (char) ((i13 / 10) + 48);
        cArr[i14 + 10] = (char) ((i13 % 10) + 48);
        cArr[i14 + 11] = c11;
        this.f7700g = i14 + 12;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: B1 */
    public void mo10222B1(int i11, int i12, int i13) {
        m10654z2(this.f7700g + 10);
        char[] cArr = this.f7952o;
        int i14 = this.f7700g;
        char c11 = this.f7705l;
        cArr[i14] = c11;
        cArr[i14 + 1] = (char) ((i11 / 1000) + 48);
        cArr[i14 + 2] = (char) (((i11 / 100) % 10) + 48);
        cArr[i14 + 3] = (char) (((i11 / 10) % 10) + 48);
        cArr[i14 + 4] = (char) ((i11 % 10) + 48);
        cArr[i14 + 5] = (char) ((i12 / 10) + 48);
        cArr[i14 + 6] = (char) ((i12 % 10) + 48);
        cArr[i14 + 7] = (char) ((i13 / 10) + 48);
        cArr[i14 + 8] = (char) ((i13 % 10) + 48);
        cArr[i14 + 9] = c11;
        this.f7700g = i14 + 10;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: C1 */
    public void mo10224C1(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            mo10277g2();
            return;
        }
        String string = bigDecimal.toString();
        if ((this.f7694a.f7718k & JSONWriter.Feature.BrowserCompatible.mask) == 0 || (bigDecimal.compareTo(C3885l.f7896n) >= 0 && bigDecimal.compareTo(C3885l.f7897o) <= 0)) {
            int length = string.length();
            m10654z2(this.f7700g + length);
            string.getChars(0, length, this.f7952o, this.f7700g);
            this.f7700g += length;
            return;
        }
        int length2 = string.length();
        m10654z2(this.f7700g + length2 + 2);
        char[] cArr = this.f7952o;
        int i11 = this.f7700g;
        int i12 = i11 + 1;
        this.f7700g = i12;
        cArr[i11] = C36700v0.f136558b;
        string.getChars(0, length2, cArr, i12);
        int i13 = this.f7700g + length2;
        char[] cArr2 = this.f7952o;
        this.f7700g = i13 + 1;
        cArr2[i13] = C36700v0.f136558b;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: F1 */
    public void mo10231F1(double[] dArr) {
        if (dArr == null) {
            mo10277g2();
            return;
        }
        int length = (dArr.length * 25) + 1;
        char[] cArr = this.f7952o;
        if (length - cArr.length > 0) {
            int length2 = cArr.length;
            int i11 = length2 + (length2 >> 1);
            if (i11 - length >= 0) {
                length = i11;
            }
            if (length - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7952o = Arrays.copyOf(cArr, length);
        }
        char[] cArr2 = this.f7952o;
        int i12 = this.f7700g;
        this.f7700g = i12 + 1;
        cArr2[i12] = '[';
        for (int i13 = 0; i13 < dArr.length; i13++) {
            if (i13 != 0) {
                char[] cArr3 = this.f7952o;
                int i14 = this.f7700g;
                this.f7700g = i14 + 1;
                cArr3[i14] = ',';
            }
            double d11 = dArr[i13];
            if (Double.isNaN(d11) || Double.isInfinite(d11)) {
                char[] cArr4 = this.f7952o;
                int i15 = this.f7700g;
                cArr4[i15] = 'n';
                cArr4[i15 + 1] = 'u';
                cArr4[i15 + 2] = 'l';
                cArr4[i15 + 3] = 'l';
                this.f7700g = i15 + 4;
            } else {
                this.f7700g += C4255k0.m11160b(d11, this.f7952o, this.f7700g);
            }
        }
        char[] cArr5 = this.f7952o;
        int i16 = this.f7700g;
        this.f7700g = i16 + 1;
        cArr5[i16] = ']';
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: G1 */
    public void mo10233G1(double d11, double d12) {
        boolean z11 = (this.f7694a.f7718k & JSONWriter.Feature.WriteNonStringValueAsString.mask) != 0;
        int i11 = this.f7700g;
        int i12 = i11 + 51;
        if (z11) {
            i12 = i11 + 53;
        }
        m10654z2(i12);
        char[] cArr = this.f7952o;
        int i13 = this.f7700g;
        int i14 = i13 + 1;
        this.f7700g = i14;
        cArr[i13] = '[';
        if (z11) {
            this.f7700g = i13 + 2;
            cArr[i14] = C36700v0.f136558b;
        }
        int iM11160b = this.f7700g + C4255k0.m11160b(d11, cArr, this.f7700g);
        this.f7700g = iM11160b;
        if (z11) {
            char[] cArr2 = this.f7952o;
            this.f7700g = iM11160b + 1;
            cArr2[iM11160b] = C36700v0.f136558b;
        }
        char[] cArr3 = this.f7952o;
        int i15 = this.f7700g;
        int i16 = i15 + 1;
        this.f7700g = i16;
        cArr3[i15] = ',';
        if (z11) {
            this.f7700g = i15 + 2;
            cArr3[i16] = C36700v0.f136558b;
        }
        int iM11160b2 = this.f7700g + C4255k0.m11160b(d12, cArr3, this.f7700g);
        this.f7700g = iM11160b2;
        if (z11) {
            char[] cArr4 = this.f7952o;
            this.f7700g = iM11160b2 + 1;
            cArr4[iM11160b2] = C36700v0.f136558b;
        }
        char[] cArr5 = this.f7952o;
        int i17 = this.f7700g;
        this.f7700g = i17 + 1;
        cArr5[i17] = ']';
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: J1 */
    public void mo10239J1(float[] fArr) {
        if (fArr == null) {
            mo10294m1();
            return;
        }
        int length = this.f7700g + (fArr.length * 16) + 1;
        char[] cArr = this.f7952o;
        if (length - cArr.length > 0) {
            int length2 = cArr.length;
            int i11 = length2 + (length2 >> 1);
            if (i11 - length >= 0) {
                length = i11;
            }
            if (length - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7952o = Arrays.copyOf(cArr, length);
        }
        char[] cArr2 = this.f7952o;
        int i12 = this.f7700g;
        this.f7700g = i12 + 1;
        cArr2[i12] = '[';
        for (int i13 = 0; i13 < fArr.length; i13++) {
            if (i13 != 0) {
                char[] cArr3 = this.f7952o;
                int i14 = this.f7700g;
                this.f7700g = i14 + 1;
                cArr3[i14] = ',';
            }
            float f11 = fArr[i13];
            if (Float.isNaN(f11) || Float.isInfinite(f11)) {
                char[] cArr4 = this.f7952o;
                int i15 = this.f7700g;
                cArr4[i15] = 'n';
                cArr4[i15 + 1] = 'u';
                cArr4[i15 + 2] = 'l';
                cArr4[i15 + 3] = 'l';
                this.f7700g = i15 + 4;
            } else {
                this.f7700g += C4257l0.m11164b(f11, this.f7952o, this.f7700g);
            }
        }
        char[] cArr5 = this.f7952o;
        int i16 = this.f7700g;
        this.f7700g = i16 + 1;
        cArr5[i16] = ']';
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: K1 */
    public void mo10240K1(byte[] bArr) {
        if (bArr == null) {
            mo10277g2();
            return;
        }
        m10654z2(this.f7700g + (bArr.length * 2) + 3 + 2);
        char[] cArr = this.f7952o;
        int i11 = this.f7700g;
        int i12 = i11 + 1;
        this.f7700g = i12;
        cArr[i11] = 'x';
        this.f7700g = i11 + 2;
        cArr[i12] = '\'';
        for (byte b11 : bArr) {
            int i13 = (b11 & 255) >> 4;
            int i14 = b11 & 15;
            char[] cArr2 = this.f7952o;
            int i15 = this.f7700g;
            int i16 = i15 + 1;
            this.f7700g = i16;
            int i17 = 55;
            cArr2[i15] = (char) (i13 + (i13 < 10 ? 48 : 55));
            this.f7700g = i15 + 2;
            if (i14 < 10) {
                i17 = 48;
            }
            cArr2[i16] = (char) (i14 + i17);
        }
        char[] cArr3 = this.f7952o;
        int i18 = this.f7700g;
        this.f7700g = i18 + 1;
        cArr3[i18] = '\'';
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: O1 */
    public void mo10244O1(int i11) {
        char c11;
        char[] cArr;
        if ((this.f7694a.f7718k & JSONWriter.Feature.WriteNonStringValueAsString.mask) != 0) {
            mo10305p2(Integer.toString(i11));
            return;
        }
        if (i11 == Integer.MIN_VALUE) {
            mo10289k2("-2147483648");
            return;
        }
        int i12 = i11 < 0 ? -i11 : i11;
        int i13 = 9;
        if (i12 <= 9) {
            i13 = 1;
        } else if (i12 <= 99) {
            i13 = 2;
        } else if (i12 <= 999) {
            i13 = 3;
        } else if (i12 <= 9999) {
            i13 = 4;
        } else if (i12 <= 99999) {
            i13 = 5;
        } else if (i12 <= 999999) {
            i13 = 6;
        } else if (i12 <= 9999999) {
            i13 = 7;
        } else if (i12 <= 99999999) {
            i13 = 8;
        } else if (i12 > 999999999) {
            i13 = 10;
        }
        if (i11 < 0) {
            i13++;
        }
        int i14 = this.f7700g + i13;
        char[] cArr2 = this.f7952o;
        if (i14 - cArr2.length > 0) {
            int length = cArr2.length;
            int i15 = length + (length >> 1);
            if (i15 - i14 >= 0) {
                i14 = i15;
            }
            if (i14 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7952o = Arrays.copyOf(cArr2, i14);
        }
        int i16 = this.f7700g + i13;
        if (i11 < 0) {
            i11 = -i11;
            c11 = '-';
        } else {
            c11 = 0;
        }
        while (i11 >= 65536) {
            int i17 = i11 / 100;
            int i18 = i11 - (((i17 << 6) + (i17 << 5)) + (i17 << 2));
            char[] cArr3 = this.f7952o;
            cArr3[i16 - 1] = (char) C4281z.f8978c[i18];
            i16 -= 2;
            cArr3[i16] = (char) C4281z.f8977b[i18];
            i11 = i17;
        }
        while (true) {
            int i19 = (52429 * i11) >>> 19;
            cArr = this.f7952o;
            int i21 = i16 - 1;
            cArr[i21] = (char) C4281z.f8976a[i11 - ((i19 << 3) + (i19 << 1))];
            if (i19 == 0) {
                break;
            }
            i11 = i19;
            i16 = i21;
        }
        if (c11 != 0) {
            cArr[i16 - 2] = c11;
        }
        this.f7700g += i13;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: Q1 */
    public void mo10246Q1(long j11) {
        char[] cArr;
        long j12 = j11;
        long j13 = this.f7694a.f7718k;
        char c11 = 0;
        boolean z11 = ((JSONWriter.Feature.WriteNonStringValueAsString.mask | JSONWriter.Feature.WriteLongAsString.mask) & j13) != 0 || ((j13 & JSONWriter.Feature.BrowserCompatible.mask) != 0 && (j12 > 9007199254740991L || j12 < -9007199254740991L));
        if (j12 == Long.MIN_VALUE) {
            mo10289k2("-9223372036854775808");
            return;
        }
        long j14 = j12 < 0 ? -j12 : j12;
        int i11 = j14 > 9 ? j14 <= 99 ? 2 : j14 <= 999 ? 3 : j14 <= 9999 ? 4 : j14 <= 99999 ? 5 : j14 <= 999999 ? 6 : j14 <= 9999999 ? 7 : j14 <= 99999999 ? 8 : j14 <= 999999999 ? 9 : j14 <= 9999999999L ? 10 : j14 <= 99999999999L ? 11 : j14 <= 999999999999L ? 12 : j14 <= 9999999999999L ? 13 : j14 <= 99999999999999L ? 14 : j14 <= 999999999999999L ? 15 : j14 <= 9999999999999999L ? 16 : j14 <= 99999999999999999L ? 17 : j14 <= 999999999999999999L ? 18 : 19 : 1;
        if (j12 < 0) {
            i11++;
        }
        int i12 = this.f7700g + i11;
        if (z11) {
            i12 += 2;
        }
        char[] cArr2 = this.f7952o;
        if (i12 - cArr2.length > 0) {
            int length = cArr2.length;
            int i13 = length + (length >> 1);
            if (i13 - i12 >= 0) {
                i12 = i13;
            }
            if (i12 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7952o = Arrays.copyOf(cArr2, i12);
        }
        if (z11) {
            char[] cArr3 = this.f7952o;
            int i14 = this.f7700g;
            this.f7700g = i14 + 1;
            cArr3[i14] = C36700v0.f136558b;
        }
        int i15 = this.f7700g + i11;
        if (j12 < 0) {
            j12 = -j12;
            c11 = '-';
        }
        while (j12 > 2147483647L) {
            long j15 = j12 / 100;
            int i16 = (int) (j12 - (((j15 << 6) + (j15 << 5)) + (j15 << 2)));
            char[] cArr4 = this.f7952o;
            cArr4[i15 - 1] = (char) C4281z.f8978c[i16];
            i15 -= 2;
            cArr4[i15] = (char) C4281z.f8977b[i16];
            j12 = j15;
        }
        int i17 = (int) j12;
        while (i17 >= 65536) {
            int i18 = i17 / 100;
            int i19 = i17 - (((i18 << 6) + (i18 << 5)) + (i18 << 2));
            char[] cArr5 = this.f7952o;
            cArr5[i15 - 1] = (char) C4281z.f8978c[i19];
            i15 -= 2;
            cArr5[i15] = (char) C4281z.f8977b[i19];
            i17 = i18;
        }
        while (true) {
            int i21 = (52429 * i17) >>> 19;
            cArr = this.f7952o;
            int i22 = i15 - 1;
            cArr[i22] = (char) C4281z.f8976a[i17 - ((i21 << 3) + (i21 << 1))];
            if (i21 == 0) {
                break;
            }
            i17 = i21;
            i15 = i22;
        }
        if (c11 != 0) {
            cArr[i15 - 2] = c11;
        }
        int i23 = this.f7700g + i11;
        this.f7700g = i23;
        if (z11) {
            this.f7700g = i23 + 1;
            cArr[i23] = C36700v0.f136558b;
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: b2 */
    public void mo10264b2(byte[] bArr) {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C3885l.m10619w(this.f7953p, this.f7952o);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: d1 */
    public void mo10268d1() {
        this.f7699f++;
        int i11 = this.f7700g;
        char[] cArr = this.f7952o;
        if (i11 == cArr.length) {
            int i12 = i11 + 1;
            int length = cArr.length;
            int i13 = length + (length >> 1);
            if (i13 - i12 >= 0) {
                i12 = i13;
            }
            if (i12 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7952o = Arrays.copyOf(cArr, i12);
        }
        char[] cArr2 = this.f7952o;
        int i14 = this.f7700g;
        this.f7700g = i14 + 1;
        cArr2[i14] = '[';
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: e2 */
    public void mo10271e2(char[] cArr) {
        int length = this.f7700g + cArr.length + (!this.f7698e ? 1 : 0);
        char[] cArr2 = this.f7952o;
        if (length - cArr2.length > 0) {
            int length2 = cArr2.length;
            int i11 = length2 + (length2 >> 1);
            if (i11 - length >= 0) {
                length = i11;
            }
            if (length - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7952o = Arrays.copyOf(cArr2, length);
        }
        if (this.f7698e) {
            this.f7698e = false;
        } else {
            char[] cArr3 = this.f7952o;
            int i12 = this.f7700g;
            this.f7700g = i12 + 1;
            cArr3[i12] = ',';
        }
        System.arraycopy(cArr, 0, this.f7952o, this.f7700g, cArr.length);
        this.f7700g += cArr.length;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: f2 */
    public void mo10274f2(char[] cArr, int i11, int i12) {
        int i13 = this.f7700g + i12 + (!this.f7698e ? 1 : 0);
        char[] cArr2 = this.f7952o;
        if (i13 - cArr2.length > 0) {
            int length = cArr2.length;
            int i14 = length + (length >> 1);
            if (i14 - i13 >= 0) {
                i13 = i14;
            }
            if (i13 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7952o = Arrays.copyOf(cArr2, i13);
        }
        if (this.f7698e) {
            this.f7698e = false;
        } else {
            char[] cArr3 = this.f7952o;
            int i15 = this.f7700g;
            this.f7700g = i15 + 1;
            cArr3[i15] = ',';
        }
        System.arraycopy(cArr, i11, this.f7952o, this.f7700g, i12);
        this.f7700g += i12;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: g1 */
    public void mo10276g1() {
        this.f7699f++;
        this.f7698e = true;
        int i11 = this.f7700g;
        char[] cArr = this.f7952o;
        if (i11 == cArr.length) {
            int i12 = i11 + 1;
            int length = cArr.length;
            int i13 = length + (length >> 1);
            if (i13 - i12 >= 0) {
                i12 = i13;
            }
            if (i12 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7952o = Arrays.copyOf(cArr, i12);
        }
        char[] cArr2 = this.f7952o;
        int i14 = this.f7700g;
        this.f7700g = i14 + 1;
        cArr2[i14] = '{';
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: h */
    public void mo10278h() {
        this.f7699f--;
        int i11 = this.f7700g;
        char[] cArr = this.f7952o;
        if (i11 == cArr.length) {
            int i12 = i11 + 1;
            int length = cArr.length;
            int i13 = length + (length >> 1);
            if (i13 - i12 >= 0) {
                i12 = i13;
            }
            if (i12 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7952o = Arrays.copyOf(cArr, i12);
        }
        char[] cArr2 = this.f7952o;
        int i14 = this.f7700g;
        this.f7700g = i14 + 1;
        cArr2[i14] = ']';
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: h1 */
    public final void mo10279h1(JSONObject jSONObject) {
        if (jSONObject == null) {
            mo10277g2();
            return;
        }
        long j11 = JSONWriter.Feature.ReferenceDetection.mask | JSONWriter.Feature.PrettyFormat.mask | JSONWriter.Feature.NotWriteEmptyArray.mask | JSONWriter.Feature.NotWriteDefaultValue.mask;
        JSONWriter.C3839a c3839a = this.f7694a;
        if ((j11 & c3839a.f7718k) != 0) {
            c3839a.m10361m(jSONObject.getClass()).mo9787c(this, jSONObject, null, null, 0L);
            return;
        }
        int i11 = this.f7700g;
        char[] cArr = this.f7952o;
        if (i11 == cArr.length) {
            int i12 = i11 + 1;
            int length = cArr.length;
            int i13 = length + (length >> 1);
            if (i13 - i12 >= 0) {
                i12 = i13;
            }
            if (i12 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7952o = Arrays.copyOf(cArr, i12);
        }
        char[] cArr2 = this.f7952o;
        int i14 = this.f7700g;
        this.f7700g = i14 + 1;
        cArr2[i14] = '{';
        boolean z11 = true;
        for (Map.Entry<String, Object> entry : jSONObject.entrySet()) {
            Object value = entry.getValue();
            if (value != null || (this.f7694a.f7718k & JSONWriter.Feature.WriteMapNullValue.mask) != 0) {
                if (!z11) {
                    int i15 = this.f7700g;
                    char[] cArr3 = this.f7952o;
                    if (i15 == cArr3.length) {
                        int i16 = i15 + 1;
                        int length2 = cArr3.length;
                        int i17 = length2 + (length2 >> 1);
                        if (i17 - i16 >= 0) {
                            i16 = i17;
                        }
                        if (i16 - this.f7706m > 0) {
                            throw new OutOfMemoryError();
                        }
                        this.f7952o = Arrays.copyOf(cArr3, i16);
                    }
                    char[] cArr4 = this.f7952o;
                    int i18 = this.f7700g;
                    this.f7700g = i18 + 1;
                    cArr4[i18] = ',';
                }
                mo10305p2(entry.getKey());
                int i19 = this.f7700g;
                char[] cArr5 = this.f7952o;
                if (i19 == cArr5.length) {
                    int i21 = i19 + 1;
                    int length3 = cArr5.length;
                    int i22 = length3 + (length3 >> 1);
                    if (i22 - i21 >= 0) {
                        i21 = i22;
                    }
                    if (i21 - this.f7706m > 0) {
                        throw new OutOfMemoryError();
                    }
                    this.f7952o = Arrays.copyOf(cArr5, i21);
                }
                char[] cArr6 = this.f7952o;
                int i23 = this.f7700g;
                this.f7700g = i23 + 1;
                cArr6[i23] = ':';
                if (value == null) {
                    mo10277g2();
                } else {
                    Class<?> cls = value.getClass();
                    if (cls == String.class) {
                        mo10305p2((String) value);
                    } else if (cls == Integer.class) {
                        mo10244O1(((Integer) value).intValue());
                    } else if (cls == Long.class) {
                        mo10246Q1(((Long) value).longValue());
                    } else if (cls == Boolean.class) {
                        mo10311r1(((Boolean) value).booleanValue());
                    } else if (cls == BigDecimal.class) {
                        mo10224C1((BigDecimal) value);
                    } else if (cls == JSONArray.class) {
                        mo10283i1((JSONArray) value);
                    } else if (cls == JSONObject.class) {
                        mo10279h1((JSONObject) value);
                    } else {
                        this.f7694a.m10362n(cls, cls).mo9787c(this, value, null, null, 0L);
                    }
                }
                z11 = false;
            }
        }
        int i24 = this.f7700g;
        char[] cArr7 = this.f7952o;
        if (i24 == cArr7.length) {
            int i25 = i24 + 1;
            int length4 = cArr7.length;
            int i26 = length4 + (length4 >> 1);
            if (i26 - i25 >= 0) {
                i25 = i26;
            }
            if (i25 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7952o = Arrays.copyOf(cArr7, i25);
        }
        char[] cArr8 = this.f7952o;
        int i27 = this.f7700g;
        this.f7700g = i27 + 1;
        cArr8[i27] = '}';
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: i */
    public void mo10281i() {
        this.f7699f--;
        int i11 = this.f7700g;
        char[] cArr = this.f7952o;
        if (i11 == cArr.length) {
            int i12 = i11 + 1;
            int length = cArr.length;
            int i13 = length + (length >> 1);
            if (i13 - i12 >= 0) {
                i12 = i13;
            }
            if (i12 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7952o = Arrays.copyOf(cArr, i12);
        }
        char[] cArr2 = this.f7952o;
        int i14 = this.f7700g;
        this.f7700g = i14 + 1;
        cArr2[i14] = '}';
        this.f7698e = false;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: i1 */
    public final void mo10283i1(List list) {
        if (list == null) {
            mo10294m1();
            return;
        }
        long j11 = JSONWriter.Feature.ReferenceDetection.mask | JSONWriter.Feature.PrettyFormat.mask | JSONWriter.Feature.NotWriteEmptyArray.mask | JSONWriter.Feature.NotWriteDefaultValue.mask;
        JSONWriter.C3839a c3839a = this.f7694a;
        if ((j11 & c3839a.f7718k) != 0) {
            c3839a.m10361m(list.getClass()).mo9787c(this, list, null, null, 0L);
            return;
        }
        int i11 = this.f7700g;
        char[] cArr = this.f7952o;
        if (i11 == cArr.length) {
            int i12 = i11 + 1;
            int length = cArr.length;
            int i13 = length + (length >> 1);
            if (i13 - i12 >= 0) {
                i12 = i13;
            }
            if (i12 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7952o = Arrays.copyOf(cArr, i12);
        }
        char[] cArr2 = this.f7952o;
        int i14 = this.f7700g;
        this.f7700g = i14 + 1;
        cArr2[i14] = '[';
        int size = list.size();
        boolean z11 = true;
        int i15 = 0;
        while (i15 < size) {
            if (!z11) {
                int i16 = this.f7700g;
                char[] cArr3 = this.f7952o;
                if (i16 == cArr3.length) {
                    int i17 = i16 + 1;
                    int length2 = cArr3.length;
                    int i18 = length2 + (length2 >> 1);
                    if (i18 - i17 >= 0) {
                        i17 = i18;
                    }
                    if (i17 - this.f7706m > 0) {
                        throw new OutOfMemoryError();
                    }
                    this.f7952o = Arrays.copyOf(cArr3, i17);
                }
                char[] cArr4 = this.f7952o;
                int i19 = this.f7700g;
                this.f7700g = i19 + 1;
                cArr4[i19] = ',';
            }
            Object obj = list.get(i15);
            if (obj == null) {
                mo10277g2();
            } else {
                Class<?> cls = obj.getClass();
                if (cls == String.class) {
                    mo10305p2((String) obj);
                } else if (cls == Integer.class) {
                    mo10244O1(((Integer) obj).intValue());
                } else if (cls == Long.class) {
                    mo10246Q1(((Long) obj).longValue());
                } else if (cls == Boolean.class) {
                    mo10311r1(((Boolean) obj).booleanValue());
                } else if (cls == BigDecimal.class) {
                    mo10224C1((BigDecimal) obj);
                } else if (cls == JSONArray.class) {
                    mo10283i1((JSONArray) obj);
                } else if (cls == JSONObject.class) {
                    mo10279h1((JSONObject) obj);
                } else {
                    this.f7694a.m10362n(cls, cls).mo9787c(this, obj, null, null, 0L);
                }
            }
            i15++;
            z11 = false;
        }
        int i21 = this.f7700g;
        char[] cArr5 = this.f7952o;
        if (i21 == cArr5.length) {
            int i22 = i21 + 1;
            int length3 = cArr5.length;
            int i23 = length3 + (length3 >> 1);
            if (i23 - i22 >= 0) {
                i22 = i23;
            }
            if (i22 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7952o = Arrays.copyOf(cArr5, i22);
        }
        char[] cArr6 = this.f7952o;
        int i24 = this.f7700g;
        this.f7700g = i24 + 1;
        cArr6[i24] = ']';
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: j */
    public int mo10285j(OutputStream outputStream) throws IOException {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: j2 */
    public void mo10287j2(char c11) {
        int i11 = this.f7700g;
        char[] cArr = this.f7952o;
        if (i11 == cArr.length) {
            int i12 = i11 + 1;
            int length = cArr.length;
            int i13 = length + (length >> 1);
            if (i13 - i12 >= 0) {
                i12 = i13;
            }
            if (i12 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7952o = Arrays.copyOf(cArr, i12);
        }
        char[] cArr2 = this.f7952o;
        int i14 = this.f7700g;
        this.f7700g = i14 + 1;
        cArr2[i14] = c11;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: k1 */
    public final void mo10288k1(char c11) {
        int i11 = this.f7700g;
        char[] cArr = this.f7952o;
        if (i11 == cArr.length) {
            int i12 = i11 + 1;
            int length = cArr.length;
            int i13 = length + (length >> 1);
            if (i13 - i12 >= 0) {
                i12 = i13;
            }
            if (i12 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7952o = Arrays.copyOf(cArr, i12);
        }
        char[] cArr2 = this.f7952o;
        int i14 = this.f7700g;
        this.f7700g = i14 + 1;
        cArr2[i14] = c11;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: k2 */
    public void mo10289k2(String str) {
        m10654z2(this.f7700g + str.length());
        str.getChars(0, str.length(), this.f7952o, this.f7700g);
        this.f7700g += str.length();
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: l2 */
    public void mo10292l2(byte[] bArr) {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: m2 */
    public void mo10295m2(char[] cArr) {
        int length = this.f7700g + cArr.length;
        char[] cArr2 = this.f7952o;
        if (length - cArr2.length > 0) {
            int length2 = cArr2.length;
            int i11 = length2 + (length2 >> 1);
            if (i11 - length >= 0) {
                length = i11;
            }
            if (length - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7952o = Arrays.copyOf(cArr2, length);
        }
        System.arraycopy(cArr, 0, this.f7952o, this.f7700g, cArr.length);
        this.f7700g += cArr.length;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: n1 */
    public void mo10297n1(byte[] bArr) {
        if (bArr == null) {
            mo10294m1();
            return;
        }
        m10654z2(this.f7700g + ((((bArr.length - 1) / 3) + 1) << 2) + 2);
        char[] cArr = this.f7952o;
        int i11 = this.f7700g;
        this.f7700g = i11 + 1;
        cArr[i11] = this.f7705l;
        int length = (bArr.length / 3) * 3;
        int i12 = 0;
        while (i12 < length) {
            int i13 = i12 + 2;
            int i14 = ((bArr[i12 + 1] & 255) << 8) | ((bArr[i12] & 255) << 16);
            i12 += 3;
            int i15 = i14 | (bArr[i13] & 255);
            char[] cArr2 = this.f7952o;
            int i16 = this.f7700g;
            int i17 = i16 + 1;
            this.f7700g = i17;
            char[] cArr3 = C3885l.f7900r;
            cArr2[i16] = cArr3[(i15 >>> 18) & 63];
            int i18 = i16 + 2;
            this.f7700g = i18;
            cArr2[i17] = cArr3[(i15 >>> 12) & 63];
            int i19 = i16 + 3;
            this.f7700g = i19;
            cArr2[i18] = cArr3[(i15 >>> 6) & 63];
            this.f7700g = i16 + 4;
            cArr2[i19] = cArr3[i15 & 63];
        }
        int length2 = bArr.length - length;
        if (length2 > 0) {
            int i21 = ((bArr[length] & 255) << 10) | (length2 == 2 ? (bArr[bArr.length - 1] & 255) << 2 : 0);
            char[] cArr4 = this.f7952o;
            int i22 = this.f7700g;
            int i23 = i22 + 1;
            this.f7700g = i23;
            char[] cArr5 = C3885l.f7900r;
            cArr4[i22] = cArr5[i21 >> 12];
            int i24 = i22 + 2;
            this.f7700g = i24;
            cArr4[i23] = cArr5[(i21 >>> 6) & 63];
            int i25 = i22 + 3;
            this.f7700g = i25;
            cArr4[i24] = length2 == 2 ? cArr5[i21 & 63] : C32947a.f126952h;
            this.f7700g = i22 + 4;
            cArr4[i25] = C32947a.f126952h;
        }
        char[] cArr6 = this.f7952o;
        int i26 = this.f7700g;
        this.f7700g = i26 + 1;
        cArr6[i26] = this.f7705l;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: n2 */
    public void mo10298n2(String str) {
        this.f7704k = str;
        mo10295m2(f7951q);
        mo10305p2(str);
        int i11 = this.f7700g;
        char[] cArr = this.f7952o;
        if (i11 == cArr.length) {
            int length = cArr.length;
            int i12 = length + (length >> 1);
            if (i12 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7952o = Arrays.copyOf(cArr, i12);
        }
        char[] cArr2 = this.f7952o;
        int i13 = this.f7700g;
        this.f7700g = i13 + 1;
        cArr2[i13] = '}';
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: p */
    public int mo10302p(OutputStream outputStream, Charset charset) throws IOException {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: p1 */
    public void mo10304p1(BigInteger bigInteger, long j11) {
        if (bigInteger == null) {
            m10280h2();
            return;
        }
        String string = bigInteger.toString(10);
        if (((j11 | this.f7694a.f7718k) & JSONWriter.Feature.BrowserCompatible.mask) == 0 || (bigInteger.compareTo(C3885l.f7898p) >= 0 && bigInteger.compareTo(C3885l.f7899q) <= 0)) {
            int length = string.length();
            m10654z2(this.f7700g + length);
            string.getChars(0, length, this.f7952o, this.f7700g);
            this.f7700g += length;
            return;
        }
        int length2 = string.length();
        m10654z2(this.f7700g + length2 + 2);
        char[] cArr = this.f7952o;
        int i11 = this.f7700g;
        int i12 = i11 + 1;
        this.f7700g = i12;
        cArr[i11] = C36700v0.f136558b;
        string.getChars(0, length2, cArr, i12);
        int i13 = this.f7700g + length2;
        char[] cArr2 = this.f7952o;
        this.f7700g = i13 + 1;
        cArr2[i13] = C36700v0.f136558b;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: p2 */
    public void mo10305p2(String str) {
        boolean z11;
        int i11;
        char c11;
        if (str == null) {
            if (m10310r0(JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullStringAsEmpty.mask)) {
                mo10305p2("");
                return;
            } else {
                mo10277g2();
                return;
            }
        }
        boolean z12 = (this.f7694a.f7718k & JSONWriter.Feature.EscapeNoneAscii.mask) != 0;
        int length = str.length();
        int i12 = 0;
        while (true) {
            int i13 = i12 + 8;
            if (i13 > length) {
                z11 = false;
                break;
            }
            char cCharAt = str.charAt(i12);
            char cCharAt2 = str.charAt(i12 + 1);
            char cCharAt3 = str.charAt(i12 + 2);
            char cCharAt4 = str.charAt(i12 + 3);
            char cCharAt5 = str.charAt(i12 + 4);
            char cCharAt6 = str.charAt(i12 + 5);
            char cCharAt7 = str.charAt(i12 + 6);
            char cCharAt8 = str.charAt(i12 + 7);
            if (cCharAt == '\\' || cCharAt2 == '\\' || cCharAt3 == '\\' || cCharAt4 == '\\' || cCharAt5 == '\\' || cCharAt6 == '\\' || cCharAt7 == '\\' || cCharAt8 == '\\' || cCharAt == (c11 = this.f7705l) || cCharAt2 == c11 || cCharAt3 == c11 || cCharAt4 == c11 || cCharAt5 == c11 || cCharAt6 == c11 || cCharAt7 == c11 || cCharAt8 == c11 || cCharAt < ' ' || cCharAt2 < ' ' || cCharAt3 < ' ' || cCharAt4 < ' ' || cCharAt5 < ' ' || cCharAt6 < ' ' || cCharAt7 < ' ' || cCharAt8 < ' ' || (z12 && (cCharAt > 127 || cCharAt2 > 127 || cCharAt3 > 127 || cCharAt4 > 127 || cCharAt5 > 127 || cCharAt6 > 127 || cCharAt7 > 127 || cCharAt8 > 127))) {
                break;
            } else {
                i12 = i13;
            }
        }
        z11 = true;
        if (!z11) {
            while (true) {
                int i14 = i12 + 4;
                if (i14 > length) {
                    break;
                }
                char cCharAt9 = str.charAt(i12);
                char cCharAt10 = str.charAt(i12 + 1);
                char cCharAt11 = str.charAt(i12 + 2);
                char cCharAt12 = str.charAt(i12 + 3);
                char c12 = this.f7705l;
                if (cCharAt9 == c12 || cCharAt10 == c12 || cCharAt11 == c12 || cCharAt12 == c12 || cCharAt9 == '\\' || cCharAt10 == '\\' || cCharAt11 == '\\' || cCharAt12 == '\\' || cCharAt9 < ' ' || cCharAt10 < ' ' || cCharAt11 < ' ' || cCharAt12 < ' ' || (z12 && (cCharAt9 > 127 || cCharAt10 > 127 || cCharAt11 > 127 || cCharAt12 > 127))) {
                    break;
                } else {
                    i12 = i14;
                }
            }
            z11 = true;
        }
        if (!z11 && (i11 = i12 + 2) <= length) {
            char cCharAt13 = str.charAt(i12);
            char cCharAt14 = str.charAt(i12 + 1);
            char c13 = this.f7705l;
            if (cCharAt13 == c13 || cCharAt14 == c13 || cCharAt13 == '\\' || cCharAt14 == '\\' || cCharAt13 < ' ' || cCharAt14 < ' ' || (z12 && (cCharAt13 > 127 || cCharAt14 > 127))) {
                z11 = true;
            } else {
                i12 = i11;
            }
        }
        if (!z11 && i12 + 1 == length) {
            char cCharAt15 = str.charAt(i12);
            z11 = cCharAt15 == '\"' || cCharAt15 == '\\' || cCharAt15 < ' ' || (z12 && cCharAt15 > 127);
        }
        if (!z11) {
            int i15 = this.f7700g + length + 2;
            char[] cArr = this.f7952o;
            if (i15 - cArr.length > 0) {
                int length2 = cArr.length;
                int i16 = length2 + (length2 >> 1);
                if (i16 - i15 >= 0) {
                    i15 = i16;
                }
                if (i15 - this.f7706m > 0) {
                    throw new OutOfMemoryError();
                }
                this.f7952o = Arrays.copyOf(cArr, i15);
            }
            char[] cArr2 = this.f7952o;
            int i17 = this.f7700g;
            int i18 = i17 + 1;
            this.f7700g = i18;
            cArr2[i17] = this.f7705l;
            str.getChars(0, length, cArr2, i18);
            int i19 = this.f7700g + length;
            char[] cArr3 = this.f7952o;
            this.f7700g = i19 + 1;
            cArr3[i19] = this.f7705l;
            return;
        }
        if (z12) {
            m10654z2(this.f7700g + (length * 6) + 2);
        } else {
            m10654z2(this.f7700g + (length * 2) + 2);
        }
        char[] cArr4 = this.f7952o;
        int i21 = this.f7700g;
        this.f7700g = i21 + 1;
        cArr4[i21] = this.f7705l;
        for (int i22 = 0; i22 < length; i22++) {
            char cCharAt16 = str.charAt(i22);
            if (cCharAt16 == '\"' || cCharAt16 == '\'') {
                if (cCharAt16 == this.f7705l) {
                    char[] cArr5 = this.f7952o;
                    int i23 = this.f7700g;
                    this.f7700g = i23 + 1;
                    cArr5[i23] = '\\';
                }
                char[] cArr6 = this.f7952o;
                int i24 = this.f7700g;
                this.f7700g = i24 + 1;
                cArr6[i24] = cCharAt16;
            } else if (cCharAt16 != '\\') {
                switch (cCharAt16) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        char[] cArr7 = this.f7952o;
                        int i25 = this.f7700g;
                        int i26 = i25 + 1;
                        this.f7700g = i26;
                        cArr7[i25] = '\\';
                        int i27 = i25 + 2;
                        this.f7700g = i27;
                        cArr7[i26] = 'u';
                        int i28 = i25 + 3;
                        this.f7700g = i28;
                        cArr7[i27] = '0';
                        int i29 = i25 + 4;
                        this.f7700g = i29;
                        cArr7[i28] = '0';
                        int i31 = i25 + 5;
                        this.f7700g = i31;
                        cArr7[i29] = '0';
                        this.f7700g = i25 + 6;
                        cArr7[i31] = (char) (cCharAt16 + '0');
                        break;
                    case '\b':
                        char[] cArr8 = this.f7952o;
                        int i32 = this.f7700g;
                        int i33 = i32 + 1;
                        this.f7700g = i33;
                        cArr8[i32] = '\\';
                        this.f7700g = i32 + 2;
                        cArr8[i33] = 'b';
                        continue;
                    case '\t':
                        char[] cArr9 = this.f7952o;
                        int i34 = this.f7700g;
                        int i35 = i34 + 1;
                        this.f7700g = i35;
                        cArr9[i34] = '\\';
                        this.f7700g = i34 + 2;
                        cArr9[i35] = 't';
                        continue;
                    case '\n':
                        char[] cArr10 = this.f7952o;
                        int i36 = this.f7700g;
                        int i37 = i36 + 1;
                        this.f7700g = i37;
                        cArr10[i36] = '\\';
                        this.f7700g = i36 + 2;
                        cArr10[i37] = 'n';
                        continue;
                    case 11:
                    case 14:
                    case 15:
                        char[] cArr11 = this.f7952o;
                        int i38 = this.f7700g;
                        int i39 = i38 + 1;
                        this.f7700g = i39;
                        cArr11[i38] = '\\';
                        int i41 = i38 + 2;
                        this.f7700g = i41;
                        cArr11[i39] = 'u';
                        int i42 = i38 + 3;
                        this.f7700g = i42;
                        cArr11[i41] = '0';
                        int i43 = i38 + 4;
                        this.f7700g = i43;
                        cArr11[i42] = '0';
                        int i44 = i38 + 5;
                        this.f7700g = i44;
                        cArr11[i43] = '0';
                        this.f7700g = i38 + 6;
                        cArr11[i44] = (char) (cCharAt16 + 'W');
                        break;
                    case '\f':
                        char[] cArr12 = this.f7952o;
                        int i45 = this.f7700g;
                        int i46 = i45 + 1;
                        this.f7700g = i46;
                        cArr12[i45] = '\\';
                        this.f7700g = i45 + 2;
                        cArr12[i46] = 'f';
                        continue;
                    case '\r':
                        char[] cArr13 = this.f7952o;
                        int i47 = this.f7700g;
                        int i48 = i47 + 1;
                        this.f7700g = i48;
                        cArr13[i47] = '\\';
                        this.f7700g = i47 + 2;
                        cArr13[i48] = 'r';
                        continue;
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                        char[] cArr14 = this.f7952o;
                        int i49 = this.f7700g;
                        int i51 = i49 + 1;
                        this.f7700g = i51;
                        cArr14[i49] = '\\';
                        int i52 = i49 + 2;
                        this.f7700g = i52;
                        cArr14[i51] = 'u';
                        int i53 = i49 + 3;
                        this.f7700g = i53;
                        cArr14[i52] = '0';
                        int i54 = i49 + 4;
                        this.f7700g = i54;
                        cArr14[i53] = '0';
                        int i55 = i49 + 5;
                        this.f7700g = i55;
                        cArr14[i54] = '1';
                        this.f7700g = i49 + 6;
                        cArr14[i55] = (char) (cCharAt16 + C34207e.f129636e);
                        break;
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                        char[] cArr15 = this.f7952o;
                        int i56 = this.f7700g;
                        int i57 = i56 + 1;
                        this.f7700g = i57;
                        cArr15[i56] = '\\';
                        int i58 = i56 + 2;
                        this.f7700g = i58;
                        cArr15[i57] = 'u';
                        int i59 = i56 + 3;
                        this.f7700g = i59;
                        cArr15[i58] = '0';
                        int i61 = i56 + 4;
                        this.f7700g = i61;
                        cArr15[i59] = '0';
                        int i62 = i56 + 5;
                        this.f7700g = i62;
                        cArr15[i61] = '1';
                        this.f7700g = i56 + 6;
                        cArr15[i62] = (char) (cCharAt16 + 'G');
                        break;
                    default:
                        if (!z12 || cCharAt16 <= 127) {
                            char[] cArr16 = this.f7952o;
                            int i63 = this.f7700g;
                            this.f7700g = i63 + 1;
                            cArr16[i63] = cCharAt16;
                            break;
                        } else {
                            char[] cArr17 = this.f7952o;
                            int i64 = this.f7700g;
                            int i65 = i64 + 1;
                            this.f7700g = i65;
                            cArr17[i64] = '\\';
                            int i66 = i64 + 2;
                            this.f7700g = i66;
                            cArr17[i65] = 'u';
                            int i67 = i64 + 3;
                            this.f7700g = i67;
                            char[] cArr18 = JSONWriter.f7693n;
                            cArr17[i66] = cArr18[(cCharAt16 >>> '\f') & 15];
                            int i68 = i64 + 4;
                            this.f7700g = i68;
                            cArr17[i67] = cArr18[(cCharAt16 >>> '\b') & 15];
                            int i69 = i64 + 5;
                            this.f7700g = i69;
                            cArr17[i68] = cArr18[(cCharAt16 >>> 4) & 15];
                            this.f7700g = i64 + 6;
                            cArr17[i69] = cArr18[cCharAt16 & 15];
                            break;
                        }
                }
            } else {
                char[] cArr19 = this.f7952o;
                int i71 = this.f7700g;
                int i72 = i71 + 1;
                this.f7700g = i72;
                cArr19[i71] = '\\';
                this.f7700g = i71 + 2;
                cArr19[i72] = cCharAt16;
            }
        }
        char[] cArr20 = this.f7952o;
        int i73 = this.f7700g;
        this.f7700g = i73 + 1;
        cArr20[i73] = this.f7705l;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: q */
    public void mo10306q(Writer writer) throws IOException {
        try {
            writer.write(this.f7952o, 0, this.f7700g);
        } catch (IOException e11) {
            throw new JSONException("flushTo error", e11);
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: r2 */
    public void mo10312r2(char[] cArr, int i11, int i12, boolean z11) {
        boolean z12 = (this.f7694a.f7718k & JSONWriter.Feature.EscapeNoneAscii.mask) != 0;
        int i13 = this.f7700g;
        if (z11) {
            i13 += 2;
        }
        int i14 = i13 + (z12 ? i12 * 6 : i12 * 2);
        char[] cArr2 = this.f7952o;
        if (i14 - cArr2.length > 0) {
            int length = cArr2.length;
            int i15 = length + (length >> 1);
            if (i15 - i14 >= 0) {
                i14 = i15;
            }
            if (i14 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7952o = Arrays.copyOf(cArr2, i14);
        }
        if (z11) {
            char[] cArr3 = this.f7952o;
            int i16 = this.f7700g;
            this.f7700g = i16 + 1;
            cArr3[i16] = this.f7705l;
        }
        while (i11 < i12) {
            char c11 = cArr[i11];
            if (c11 == '\"' || c11 == '\'') {
                if (c11 == this.f7705l) {
                    char[] cArr4 = this.f7952o;
                    int i17 = this.f7700g;
                    this.f7700g = i17 + 1;
                    cArr4[i17] = '\\';
                }
                char[] cArr5 = this.f7952o;
                int i18 = this.f7700g;
                this.f7700g = i18 + 1;
                cArr5[i18] = c11;
            } else if (c11 != '\\') {
                switch (c11) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        char[] cArr6 = this.f7952o;
                        int i19 = this.f7700g;
                        int i21 = i19 + 1;
                        this.f7700g = i21;
                        cArr6[i19] = '\\';
                        int i22 = i19 + 2;
                        this.f7700g = i22;
                        cArr6[i21] = 'u';
                        int i23 = i19 + 3;
                        this.f7700g = i23;
                        cArr6[i22] = '0';
                        int i24 = i19 + 4;
                        this.f7700g = i24;
                        cArr6[i23] = '0';
                        int i25 = i19 + 5;
                        this.f7700g = i25;
                        cArr6[i24] = '0';
                        this.f7700g = i19 + 6;
                        cArr6[i25] = (char) (c11 + '0');
                        break;
                    case '\b':
                        char[] cArr7 = this.f7952o;
                        int i26 = this.f7700g;
                        int i27 = i26 + 1;
                        this.f7700g = i27;
                        cArr7[i26] = '\\';
                        this.f7700g = i26 + 2;
                        cArr7[i27] = 'b';
                        break;
                    case '\t':
                        char[] cArr8 = this.f7952o;
                        int i28 = this.f7700g;
                        int i29 = i28 + 1;
                        this.f7700g = i29;
                        cArr8[i28] = '\\';
                        this.f7700g = i28 + 2;
                        cArr8[i29] = 't';
                        break;
                    case '\n':
                        char[] cArr9 = this.f7952o;
                        int i31 = this.f7700g;
                        int i32 = i31 + 1;
                        this.f7700g = i32;
                        cArr9[i31] = '\\';
                        this.f7700g = i31 + 2;
                        cArr9[i32] = 'n';
                        break;
                    case 11:
                    case 14:
                    case 15:
                        char[] cArr10 = this.f7952o;
                        int i33 = this.f7700g;
                        int i34 = i33 + 1;
                        this.f7700g = i34;
                        cArr10[i33] = '\\';
                        int i35 = i33 + 2;
                        this.f7700g = i35;
                        cArr10[i34] = 'u';
                        int i36 = i33 + 3;
                        this.f7700g = i36;
                        cArr10[i35] = '0';
                        int i37 = i33 + 4;
                        this.f7700g = i37;
                        cArr10[i36] = '0';
                        int i38 = i33 + 5;
                        this.f7700g = i38;
                        cArr10[i37] = '0';
                        this.f7700g = i33 + 6;
                        cArr10[i38] = (char) (c11 + 'W');
                        break;
                    case '\f':
                        char[] cArr11 = this.f7952o;
                        int i39 = this.f7700g;
                        int i41 = i39 + 1;
                        this.f7700g = i41;
                        cArr11[i39] = '\\';
                        this.f7700g = i39 + 2;
                        cArr11[i41] = 'f';
                        break;
                    case '\r':
                        char[] cArr12 = this.f7952o;
                        int i42 = this.f7700g;
                        int i43 = i42 + 1;
                        this.f7700g = i43;
                        cArr12[i42] = '\\';
                        this.f7700g = i42 + 2;
                        cArr12[i43] = 'r';
                        break;
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                        char[] cArr13 = this.f7952o;
                        int i44 = this.f7700g;
                        int i45 = i44 + 1;
                        this.f7700g = i45;
                        cArr13[i44] = '\\';
                        int i46 = i44 + 2;
                        this.f7700g = i46;
                        cArr13[i45] = 'u';
                        int i47 = i44 + 3;
                        this.f7700g = i47;
                        cArr13[i46] = '0';
                        int i48 = i44 + 4;
                        this.f7700g = i48;
                        cArr13[i47] = '0';
                        int i49 = i44 + 5;
                        this.f7700g = i49;
                        cArr13[i48] = '1';
                        this.f7700g = i44 + 6;
                        cArr13[i49] = (char) (c11 + C34207e.f129636e);
                        break;
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                        char[] cArr14 = this.f7952o;
                        int i51 = this.f7700g;
                        int i52 = i51 + 1;
                        this.f7700g = i52;
                        cArr14[i51] = '\\';
                        int i53 = i51 + 2;
                        this.f7700g = i53;
                        cArr14[i52] = 'u';
                        int i54 = i51 + 3;
                        this.f7700g = i54;
                        cArr14[i53] = '0';
                        int i55 = i51 + 4;
                        this.f7700g = i55;
                        cArr14[i54] = '0';
                        int i56 = i51 + 5;
                        this.f7700g = i56;
                        cArr14[i55] = '1';
                        this.f7700g = i51 + 6;
                        cArr14[i56] = (char) (c11 + 'G');
                        break;
                    default:
                        if (z12 && c11 > 127) {
                            char[] cArr15 = this.f7952o;
                            int i57 = this.f7700g;
                            int i58 = i57 + 1;
                            this.f7700g = i58;
                            cArr15[i57] = '\\';
                            int i59 = i57 + 2;
                            this.f7700g = i59;
                            cArr15[i58] = 'u';
                            int i61 = i57 + 3;
                            this.f7700g = i61;
                            char[] cArr16 = JSONWriter.f7693n;
                            cArr15[i59] = cArr16[(c11 >>> '\f') & 15];
                            int i62 = i57 + 4;
                            this.f7700g = i62;
                            cArr15[i61] = cArr16[(c11 >>> '\b') & 15];
                            int i63 = i57 + 5;
                            this.f7700g = i63;
                            cArr15[i62] = cArr16[(c11 >>> 4) & 15];
                            this.f7700g = i57 + 6;
                            cArr15[i63] = cArr16[c11 & 15];
                            break;
                        } else {
                            char[] cArr17 = this.f7952o;
                            int i64 = this.f7700g;
                            this.f7700g = i64 + 1;
                            cArr17[i64] = c11;
                            break;
                        }
                        break;
                }
            } else {
                char[] cArr18 = this.f7952o;
                int i65 = this.f7700g;
                int i66 = i65 + 1;
                this.f7700g = i66;
                cArr18[i65] = '\\';
                this.f7700g = i65 + 2;
                cArr18[i66] = c11;
            }
            i11++;
        }
        if (z11) {
            char[] cArr19 = this.f7952o;
            int i67 = this.f7700g;
            this.f7700g = i67 + 1;
            cArr19[i67] = this.f7705l;
        }
    }

    public String toString() {
        return new String(this.f7952o, 0, this.f7700g);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: u1 */
    public void mo10320u1(char c11) {
        char[] cArr = this.f7952o;
        int length = cArr.length + 8;
        if (length - cArr.length > 0) {
            int length2 = cArr.length;
            int i11 = length2 + (length2 >> 1);
            if (i11 - length >= 0) {
                length = i11;
            }
            if (length - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7952o = Arrays.copyOf(cArr, length);
        }
        char[] cArr2 = this.f7952o;
        int i12 = this.f7700g;
        int i13 = i12 + 1;
        this.f7700g = i13;
        char c12 = this.f7705l;
        cArr2[i12] = c12;
        if (c11 == '\"' || c11 == '\'') {
            if (c11 == c12) {
                this.f7700g = i12 + 2;
                cArr2[i13] = '\\';
            }
            int i14 = this.f7700g;
            this.f7700g = i14 + 1;
            cArr2[i14] = c11;
        } else if (c11 != '\\') {
            switch (c11) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    int i15 = i12 + 2;
                    this.f7700g = i15;
                    cArr2[i13] = '\\';
                    int i16 = i12 + 3;
                    this.f7700g = i16;
                    cArr2[i15] = 'u';
                    int i17 = i12 + 4;
                    this.f7700g = i17;
                    cArr2[i16] = '0';
                    int i18 = i12 + 5;
                    this.f7700g = i18;
                    cArr2[i17] = '0';
                    int i19 = i12 + 6;
                    this.f7700g = i19;
                    cArr2[i18] = '0';
                    this.f7700g = i12 + 7;
                    cArr2[i19] = (char) (c11 + '0');
                    break;
                case '\b':
                    int i21 = i12 + 2;
                    this.f7700g = i21;
                    cArr2[i13] = '\\';
                    this.f7700g = i12 + 3;
                    cArr2[i21] = 'b';
                    break;
                case '\t':
                    int i22 = i12 + 2;
                    this.f7700g = i22;
                    cArr2[i13] = '\\';
                    this.f7700g = i12 + 3;
                    cArr2[i22] = 't';
                    break;
                case '\n':
                    int i23 = i12 + 2;
                    this.f7700g = i23;
                    cArr2[i13] = '\\';
                    this.f7700g = i12 + 3;
                    cArr2[i23] = 'n';
                    break;
                case 11:
                case 14:
                case 15:
                    int i24 = i12 + 2;
                    this.f7700g = i24;
                    cArr2[i13] = '\\';
                    int i25 = i12 + 3;
                    this.f7700g = i25;
                    cArr2[i24] = 'u';
                    int i26 = i12 + 4;
                    this.f7700g = i26;
                    cArr2[i25] = '0';
                    int i27 = i12 + 5;
                    this.f7700g = i27;
                    cArr2[i26] = '0';
                    int i28 = i12 + 6;
                    this.f7700g = i28;
                    cArr2[i27] = '0';
                    this.f7700g = i12 + 7;
                    cArr2[i28] = (char) (c11 + 'W');
                    break;
                case '\f':
                    int i29 = i12 + 2;
                    this.f7700g = i29;
                    cArr2[i13] = '\\';
                    this.f7700g = i12 + 3;
                    cArr2[i29] = 'f';
                    break;
                case '\r':
                    int i31 = i12 + 2;
                    this.f7700g = i31;
                    cArr2[i13] = '\\';
                    this.f7700g = i12 + 3;
                    cArr2[i31] = 'r';
                    break;
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                    int i32 = i12 + 2;
                    this.f7700g = i32;
                    cArr2[i13] = '\\';
                    int i33 = i12 + 3;
                    this.f7700g = i33;
                    cArr2[i32] = 'u';
                    int i34 = i12 + 4;
                    this.f7700g = i34;
                    cArr2[i33] = '0';
                    int i35 = i12 + 5;
                    this.f7700g = i35;
                    cArr2[i34] = '0';
                    int i36 = i12 + 6;
                    this.f7700g = i36;
                    cArr2[i35] = '1';
                    this.f7700g = i12 + 7;
                    cArr2[i36] = (char) (c11 + C34207e.f129636e);
                    break;
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                    int i37 = i12 + 2;
                    this.f7700g = i37;
                    cArr2[i13] = '\\';
                    int i38 = i12 + 3;
                    this.f7700g = i38;
                    cArr2[i37] = 'u';
                    int i39 = i12 + 4;
                    this.f7700g = i39;
                    cArr2[i38] = '0';
                    int i41 = i12 + 5;
                    this.f7700g = i41;
                    cArr2[i39] = '0';
                    int i42 = i12 + 6;
                    this.f7700g = i42;
                    cArr2[i41] = '1';
                    this.f7700g = i12 + 7;
                    cArr2[i42] = (char) (c11 + 'G');
                    break;
                default:
                    this.f7700g = i12 + 2;
                    cArr2[i13] = c11;
                    break;
            }
        } else {
            int i43 = i12 + 2;
            this.f7700g = i43;
            cArr2[i13] = '\\';
            this.f7700g = i12 + 3;
            cArr2[i43] = c11;
        }
        int i44 = this.f7700g;
        this.f7700g = i44 + 1;
        cArr2[i44] = c12;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: u2 */
    public void mo10321u2(int i11, int i12, int i13) {
        m10654z2(this.f7700g + 10);
        char[] cArr = this.f7952o;
        int i14 = this.f7700g;
        char c11 = this.f7705l;
        cArr[i14] = c11;
        cArr[i14 + 1] = (char) ((i11 / 10) + 48);
        cArr[i14 + 2] = (char) ((i11 % 10) + 48);
        cArr[i14 + 3] = ':';
        cArr[i14 + 4] = (char) ((i12 / 10) + 48);
        cArr[i14 + 5] = (char) ((i12 % 10) + 48);
        cArr[i14 + 6] = ':';
        cArr[i14 + 7] = (char) ((i13 / 10) + 48);
        cArr[i14 + 8] = (char) ((i13 % 10) + 48);
        cArr[i14 + 9] = c11;
        this.f7700g = i14 + 10;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: v1 */
    public void mo10324v1() {
        int i11 = this.f7700g;
        char[] cArr = this.f7952o;
        if (i11 == cArr.length) {
            int i12 = i11 + 1;
            int length = cArr.length;
            int i13 = length + (length >> 1);
            if (i13 - i12 >= 0) {
                i12 = i13;
            }
            if (i12 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7952o = Arrays.copyOf(cArr, i12);
        }
        char[] cArr2 = this.f7952o;
        int i14 = this.f7700g;
        this.f7700g = i14 + 1;
        cArr2[i14] = ':';
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: w1 */
    public void mo10327w1() {
        int i11 = this.f7700g;
        char[] cArr = this.f7952o;
        if (i11 == cArr.length) {
            int i12 = i11 + 1;
            int length = cArr.length;
            int i13 = length + (length >> 1);
            if (i13 - i12 >= 0) {
                i12 = i13;
            }
            if (i12 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7952o = Arrays.copyOf(cArr, i12);
        }
        char[] cArr2 = this.f7952o;
        int i14 = this.f7700g;
        this.f7700g = i14 + 1;
        cArr2[i14] = ',';
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: x1 */
    public void mo10330x1(int i11, int i12, int i13, int i14, int i15, int i16) {
        m10654z2(this.f7700g + 16);
        char[] cArr = this.f7952o;
        int i17 = this.f7700g;
        int i18 = i17 + 1;
        this.f7700g = i18;
        char c11 = this.f7705l;
        cArr[i17] = c11;
        int i19 = i17 + 2;
        this.f7700g = i19;
        cArr[i18] = (char) ((i11 / 1000) + 48);
        int i21 = i17 + 3;
        this.f7700g = i21;
        cArr[i19] = (char) (((i11 / 100) % 10) + 48);
        int i22 = i17 + 4;
        this.f7700g = i22;
        cArr[i21] = (char) (((i11 / 10) % 10) + 48);
        int i23 = i17 + 5;
        this.f7700g = i23;
        cArr[i22] = (char) ((i11 % 10) + 48);
        int i24 = i17 + 6;
        this.f7700g = i24;
        cArr[i23] = (char) ((i12 / 10) + 48);
        int i25 = i17 + 7;
        this.f7700g = i25;
        cArr[i24] = (char) ((i12 % 10) + 48);
        int i26 = i17 + 8;
        this.f7700g = i26;
        cArr[i25] = (char) ((i13 / 10) + 48);
        int i27 = i17 + 9;
        this.f7700g = i27;
        cArr[i26] = (char) ((i13 % 10) + 48);
        int i28 = i17 + 10;
        this.f7700g = i28;
        cArr[i27] = (char) ((i14 / 10) + 48);
        int i29 = i17 + 11;
        this.f7700g = i29;
        cArr[i28] = (char) ((i14 % 10) + 48);
        int i31 = i17 + 12;
        this.f7700g = i31;
        cArr[i29] = (char) ((i15 / 10) + 48);
        int i32 = i17 + 13;
        this.f7700g = i32;
        cArr[i31] = (char) ((i15 % 10) + 48);
        int i33 = i17 + 14;
        this.f7700g = i33;
        cArr[i32] = (char) ((i16 / 10) + 48);
        int i34 = i17 + 15;
        this.f7700g = i34;
        cArr[i33] = (char) ((i16 % 10) + 48);
        this.f7700g = i17 + 16;
        cArr[i34] = c11;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: x2 */
    public void mo10331x2(UUID uuid) {
        if (uuid == null) {
            mo10277g2();
            return;
        }
        long mostSignificantBits = uuid.getMostSignificantBits();
        long leastSignificantBits = uuid.getLeastSignificantBits();
        m10654z2(this.f7700g + 38);
        char[] cArr = this.f7952o;
        int i11 = this.f7700g;
        this.f7700g = i11 + 1;
        cArr[i11] = C36700v0.f136558b;
        m10653A2(leastSignificantBits, cArr, i11 + 25, 12);
        m10653A2(leastSignificantBits >>> 48, this.f7952o, this.f7700g + 19, 4);
        m10653A2(mostSignificantBits, this.f7952o, this.f7700g + 14, 4);
        m10653A2(mostSignificantBits >>> 16, this.f7952o, this.f7700g + 9, 4);
        m10653A2(mostSignificantBits >>> 32, this.f7952o, this.f7700g, 8);
        char[] cArr2 = this.f7952o;
        int i12 = this.f7700g;
        cArr2[i12 + 23] = '-';
        cArr2[i12 + 18] = '-';
        cArr2[i12 + 13] = '-';
        cArr2[i12 + 8] = '-';
        this.f7700g = i12 + 37;
        cArr2[i12 + 36] = C36700v0.f136558b;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: y1 */
    public void mo10333y1(int i11, int i12, int i13, int i14, int i15, int i16) {
        m10654z2(this.f7700g + 21);
        char[] cArr = this.f7952o;
        int i17 = this.f7700g;
        int i18 = i17 + 1;
        this.f7700g = i18;
        char c11 = this.f7705l;
        cArr[i17] = c11;
        int i19 = i17 + 2;
        this.f7700g = i19;
        cArr[i18] = (char) ((i11 / 1000) + 48);
        int i21 = i17 + 3;
        this.f7700g = i21;
        cArr[i19] = (char) (((i11 / 100) % 10) + 48);
        int i22 = i17 + 4;
        this.f7700g = i22;
        cArr[i21] = (char) (((i11 / 10) % 10) + 48);
        int i23 = i17 + 5;
        this.f7700g = i23;
        cArr[i22] = (char) ((i11 % 10) + 48);
        int i24 = i17 + 6;
        this.f7700g = i24;
        cArr[i23] = '-';
        int i25 = i17 + 7;
        this.f7700g = i25;
        cArr[i24] = (char) ((i12 / 10) + 48);
        int i26 = i17 + 8;
        this.f7700g = i26;
        cArr[i25] = (char) ((i12 % 10) + 48);
        int i27 = i17 + 9;
        this.f7700g = i27;
        cArr[i26] = '-';
        int i28 = i17 + 10;
        this.f7700g = i28;
        cArr[i27] = (char) ((i13 / 10) + 48);
        int i29 = i17 + 11;
        this.f7700g = i29;
        cArr[i28] = (char) ((i13 % 10) + 48);
        int i31 = i17 + 12;
        this.f7700g = i31;
        cArr[i29] = C34207e.f129636e;
        int i32 = i17 + 13;
        this.f7700g = i32;
        cArr[i31] = (char) ((i14 / 10) + 48);
        int i33 = i17 + 14;
        this.f7700g = i33;
        cArr[i32] = (char) ((i14 % 10) + 48);
        int i34 = i17 + 15;
        this.f7700g = i34;
        cArr[i33] = ':';
        int i35 = i17 + 16;
        this.f7700g = i35;
        cArr[i34] = (char) ((i15 / 10) + 48);
        int i36 = i17 + 17;
        this.f7700g = i36;
        cArr[i35] = (char) ((i15 % 10) + 48);
        int i37 = i17 + 18;
        this.f7700g = i37;
        cArr[i36] = ':';
        int i38 = i17 + 19;
        this.f7700g = i38;
        cArr[i37] = (char) ((i16 / 10) + 48);
        int i39 = i17 + 20;
        this.f7700g = i39;
        cArr[i38] = (char) ((i16 % 10) + 48);
        this.f7700g = i17 + 21;
        cArr[i39] = c11;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: y2 */
    public void mo10334y2(ZonedDateTime zonedDateTime) {
        int length;
        if (zonedDateTime == null) {
            mo10277g2();
            return;
        }
        int year = zonedDateTime.getYear();
        int monthValue = zonedDateTime.getMonthValue();
        int dayOfMonth = zonedDateTime.getDayOfMonth();
        int hour = zonedDateTime.getHour();
        int minute = zonedDateTime.getMinute();
        int second = zonedDateTime.getSecond();
        int nano = zonedDateTime.getNano();
        String id2 = zonedDateTime.getZone().getId();
        if (C41784a.f151568a.equals(id2)) {
            id2 = "Z";
            length = 1;
        } else {
            length = id2.length() + 2;
        }
        int iM11266l = C4281z.m11266l(year);
        int i11 = length + 17 + iM11266l;
        if (nano % 1000000000 == 0) {
            nano = 0;
        } else if (nano % 100000000 == 0) {
            i11 += 2;
            nano /= 100000000;
        } else if (nano % ExceptionCode.CRASH_EXCEPTION == 0) {
            i11 += 3;
            nano /= ExceptionCode.CRASH_EXCEPTION;
        } else if (nano % 1000000 == 0) {
            i11 += 4;
            nano /= 1000000;
        } else if (nano % 100000 == 0) {
            i11 += 5;
            nano /= 100000;
        } else if (nano % 10000 == 0) {
            i11 += 6;
            nano /= 10000;
        } else if (nano % 1000 == 0) {
            i11 += 7;
            nano /= 1000;
        } else if (nano % 100 == 0) {
            i11 += 8;
            nano /= 100;
        } else if (nano % 10 == 0) {
            i11 += 9;
            nano /= 10;
        } else {
            i11 += 10;
        }
        m10654z2(this.f7700g + i11);
        char[] cArr = this.f7952o;
        int i12 = this.f7700g;
        cArr[i12] = this.f7705l;
        Arrays.fill(cArr, i12 + 1, (i12 + i11) - 1, '0');
        C4281z.m11261g(year, this.f7700g + iM11266l + 1, this.f7952o);
        char[] cArr2 = this.f7952o;
        int i13 = this.f7700g;
        cArr2[i13 + iM11266l + 1] = '-';
        C4281z.m11261g(monthValue, i13 + iM11266l + 4, cArr2);
        char[] cArr3 = this.f7952o;
        int i14 = this.f7700g;
        cArr3[i14 + iM11266l + 4] = '-';
        C4281z.m11261g(dayOfMonth, i14 + iM11266l + 7, cArr3);
        char[] cArr4 = this.f7952o;
        int i15 = this.f7700g;
        cArr4[i15 + iM11266l + 7] = 'T';
        C4281z.m11261g(hour, i15 + iM11266l + 10, cArr4);
        char[] cArr5 = this.f7952o;
        int i16 = this.f7700g;
        cArr5[i16 + iM11266l + 10] = ':';
        C4281z.m11261g(minute, i16 + iM11266l + 13, cArr5);
        char[] cArr6 = this.f7952o;
        int i17 = this.f7700g;
        cArr6[i17 + iM11266l + 13] = ':';
        C4281z.m11261g(second, i17 + iM11266l + 16, cArr6);
        if (nano != 0) {
            char[] cArr7 = this.f7952o;
            cArr7[iM11266l + this.f7700g + 16] = '.';
            C4281z.m11261g(nano, ((r2 + i11) - 1) - length, cArr7);
        }
        if (length == 1) {
            this.f7952o[(this.f7700g + i11) - 2] = 'Z';
        } else {
            this.f7952o[((this.f7700g + i11) - length) - 1] = '[';
            id2.getChars(0, id2.length(), this.f7952o, (this.f7700g + i11) - length);
            this.f7952o[(this.f7700g + i11) - 2] = ']';
        }
        char[] cArr8 = this.f7952o;
        int i18 = this.f7700g;
        cArr8[(i18 + i11) - 1] = this.f7705l;
        this.f7700g = i18 + i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0011  */
    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: z1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo10336z1(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, boolean z11) {
        int i19;
        if (i17 == 0) {
            i19 = 0;
        } else if (i17 >= 10) {
            i19 = i17 % 100 == 0 ? 2 : i17 % 10 == 0 ? 3 : 4;
        }
        int i21 = z11 ? i18 == 0 ? 1 : 6 : 0;
        int i22 = i18 / 3600;
        int i23 = i19 + 21 + i21;
        m10654z2(this.f7700g + i23);
        char[] cArr = this.f7952o;
        int i24 = this.f7700g;
        cArr[i24] = this.f7705l;
        cArr[i24 + 1] = (char) ((i11 / 1000) + 48);
        cArr[i24 + 2] = (char) (((i11 / 100) % 10) + 48);
        cArr[i24 + 3] = (char) (((i11 / 10) % 10) + 48);
        cArr[i24 + 4] = (char) ((i11 % 10) + 48);
        cArr[i24 + 5] = '-';
        cArr[i24 + 6] = (char) ((i12 / 10) + 48);
        cArr[i24 + 7] = (char) ((i12 % 10) + 48);
        cArr[i24 + 8] = '-';
        cArr[i24 + 9] = (char) ((i13 / 10) + 48);
        cArr[i24 + 10] = (char) ((i13 % 10) + 48);
        cArr[i24 + 11] = z11 ? 'T' : C34207e.f129636e;
        cArr[i24 + 12] = (char) ((i14 / 10) + 48);
        cArr[i24 + 13] = (char) ((i14 % 10) + 48);
        cArr[i24 + 14] = ':';
        cArr[i24 + 15] = (char) ((i15 / 10) + 48);
        cArr[i24 + 16] = (char) ((i15 % 10) + 48);
        cArr[i24 + 17] = ':';
        cArr[i24 + 18] = (char) ((i16 / 10) + 48);
        cArr[i24 + 19] = (char) ((i16 % 10) + 48);
        if (i19 > 0) {
            cArr[i24 + 20] = '.';
            Arrays.fill(cArr, i24 + 21, i24 + 20 + i19, '0');
            if (i17 < 10) {
                C4281z.m11261g(i17, this.f7700g + 20 + i19, this.f7952o);
            } else if (i17 % 100 == 0) {
                C4281z.m11261g(i17 / 100, this.f7700g + 20 + i19, this.f7952o);
            } else if (i17 % 10 == 0) {
                C4281z.m11261g(i17 / 10, this.f7700g + 20 + i19, this.f7952o);
            } else {
                C4281z.m11261g(i17, this.f7700g + 20 + i19, this.f7952o);
            }
        }
        if (z11) {
            if (i18 == 0) {
                this.f7952o[this.f7700g + 20 + i19] = 'Z';
            } else {
                int iAbs = Math.abs(i22);
                if (i22 >= 0) {
                    this.f7952o[this.f7700g + 20 + i19] = '+';
                } else {
                    this.f7952o[this.f7700g + 20 + i19] = '-';
                }
                char[] cArr2 = this.f7952o;
                int i25 = this.f7700g;
                cArr2[i25 + 20 + i19 + 1] = '0';
                C4281z.m11261g(iAbs, i25 + 20 + i19 + 3, cArr2);
                char[] cArr3 = this.f7952o;
                int i26 = this.f7700g;
                cArr3[i26 + 20 + i19 + 3] = ':';
                cArr3[i26 + 20 + i19 + 4] = '0';
                int i27 = (i18 - (i22 * 3600)) / 60;
                if (i27 < 0) {
                    i27 = -i27;
                }
                C4281z.m11261g(i27, i26 + 20 + i19 + i21, cArr3);
            }
        }
        char[] cArr4 = this.f7952o;
        int i28 = this.f7700g;
        cArr4[(i28 + i23) - 1] = this.f7705l;
        this.f7700g = i28 + i23;
    }

    /* renamed from: z2 */
    public void m10654z2(int i11) {
        char[] cArr = this.f7952o;
        if (i11 - cArr.length > 0) {
            int length = cArr.length;
            int i12 = length + (length >> 1);
            if (i12 - i11 >= 0) {
                i11 = i12;
            }
            if (i11 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7952o = Arrays.copyOf(cArr, i11);
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: E1 */
    public void mo10229E1(double d11) {
        boolean z11;
        if (!Double.isNaN(d11) && !Double.isInfinite(d11)) {
            if ((this.f7694a.f7718k & JSONWriter.Feature.WriteNonStringValueAsString.mask) != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            int i11 = this.f7700g;
            int i12 = i11 + 24;
            if (z11) {
                i12 = i11 + 26;
            }
            m10654z2(i12);
            if (z11) {
                char[] cArr = this.f7952o;
                int i13 = this.f7700g;
                this.f7700g = i13 + 1;
                cArr[i13] = C36700v0.f136558b;
            }
            int iM11160b = this.f7700g + C4255k0.m11160b(d11, this.f7952o, this.f7700g);
            this.f7700g = iM11160b;
            if (z11) {
                char[] cArr2 = this.f7952o;
                this.f7700g = iM11160b + 1;
                cArr2[iM11160b] = C36700v0.f136558b;
                return;
            }
            return;
        }
        mo10277g2();
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: I1 */
    public void mo10237I1(float f11) {
        boolean z11;
        if (!Float.isNaN(f11) && !Float.isInfinite(f11)) {
            if ((this.f7694a.f7718k & JSONWriter.Feature.WriteNonStringValueAsString.mask) != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            int i11 = this.f7700g;
            int i12 = i11 + 15;
            if (z11) {
                i12 = i11 + 17;
            }
            m10654z2(i12);
            if (z11) {
                char[] cArr = this.f7952o;
                int i13 = this.f7700g;
                this.f7700g = i13 + 1;
                cArr[i13] = C36700v0.f136558b;
            }
            int iM11164b = this.f7700g + C4257l0.m11164b(f11, this.f7952o, this.f7700g);
            this.f7700g = iM11164b;
            if (z11) {
                char[] cArr2 = this.f7952o;
                this.f7700g = iM11164b + 1;
                cArr2[iM11164b] = C36700v0.f136558b;
                return;
            }
            return;
        }
        mo10277g2();
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: T1 */
    public void mo10249T1(LocalDate localDate) {
        int year = localDate.getYear();
        int monthValue = localDate.getMonthValue();
        int dayOfMonth = localDate.getDayOfMonth();
        int iM11266l = C4281z.m11266l(year);
        int i11 = iM11266l + 8;
        m10654z2(this.f7700g + i11);
        char[] cArr = this.f7952o;
        int i12 = this.f7700g;
        cArr[i12] = this.f7705l;
        Arrays.fill(cArr, i12 + 1, (i12 + i11) - 1, '0');
        C4281z.m11261g(year, this.f7700g + iM11266l + 1, this.f7952o);
        char[] cArr2 = this.f7952o;
        int i13 = this.f7700g;
        cArr2[i13 + iM11266l + 1] = '-';
        C4281z.m11261g(monthValue, i13 + iM11266l + 4, cArr2);
        char[] cArr3 = this.f7952o;
        int i14 = this.f7700g;
        cArr3[i14 + iM11266l + 4] = '-';
        C4281z.m11261g(dayOfMonth, i14 + iM11266l + 7, cArr3);
        char[] cArr4 = this.f7952o;
        int i15 = this.f7700g;
        cArr4[(i15 + i11) - 1] = this.f7705l;
        this.f7700g = i15 + i11;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: U1 */
    public void mo10250U1(LocalDateTime localDateTime) {
        int i11;
        int year = localDateTime.getYear();
        int monthValue = localDateTime.getMonthValue();
        int dayOfMonth = localDateTime.getDayOfMonth();
        int hour = localDateTime.getHour();
        int minute = localDateTime.getMinute();
        int second = localDateTime.getSecond();
        int nano = localDateTime.getNano();
        int iM11266l = C4281z.m11266l(year);
        int i12 = iM11266l + 17;
        if (nano % 1000000000 == 0) {
            nano = 0;
        } else {
            if (nano % 100000000 == 0) {
                i11 = iM11266l + 19;
                nano /= 100000000;
            } else if (nano % ExceptionCode.CRASH_EXCEPTION == 0) {
                i11 = iM11266l + 20;
                nano /= ExceptionCode.CRASH_EXCEPTION;
            } else if (nano % 1000000 == 0) {
                i11 = iM11266l + 21;
                nano /= 1000000;
            } else if (nano % 100000 == 0) {
                i11 = iM11266l + 22;
                nano /= 100000;
            } else if (nano % 10000 == 0) {
                i12 = iM11266l + 23;
                nano /= 10000;
            } else if (nano % 1000 == 0) {
                i12 = iM11266l + 24;
                nano /= 1000;
            } else if (nano % 100 == 0) {
                i12 = iM11266l + 25;
                nano /= 100;
            } else if (nano % 10 == 0) {
                i12 = iM11266l + 26;
                nano /= 10;
            } else {
                i12 = iM11266l + 27;
            }
            i12 = i11;
        }
        m10654z2(this.f7700g + i12);
        char[] cArr = this.f7952o;
        int i13 = this.f7700g;
        cArr[i13] = this.f7705l;
        Arrays.fill(cArr, i13 + 1, (i13 + i12) - 1, '0');
        C4281z.m11261g(year, this.f7700g + iM11266l + 1, this.f7952o);
        char[] cArr2 = this.f7952o;
        int i14 = this.f7700g;
        cArr2[i14 + iM11266l + 1] = '-';
        C4281z.m11261g(monthValue, i14 + iM11266l + 4, cArr2);
        char[] cArr3 = this.f7952o;
        int i15 = this.f7700g;
        cArr3[i15 + iM11266l + 4] = '-';
        C4281z.m11261g(dayOfMonth, i15 + iM11266l + 7, cArr3);
        char[] cArr4 = this.f7952o;
        int i16 = this.f7700g;
        cArr4[i16 + iM11266l + 7] = C34207e.f129636e;
        C4281z.m11261g(hour, i16 + iM11266l + 10, cArr4);
        char[] cArr5 = this.f7952o;
        int i17 = this.f7700g;
        cArr5[i17 + iM11266l + 10] = ':';
        C4281z.m11261g(minute, i17 + iM11266l + 13, cArr5);
        char[] cArr6 = this.f7952o;
        int i18 = this.f7700g;
        cArr6[i18 + iM11266l + 13] = ':';
        C4281z.m11261g(second, i18 + iM11266l + 16, cArr6);
        if (nano != 0) {
            char[] cArr7 = this.f7952o;
            cArr7[iM11266l + this.f7700g + 16] = '.';
            C4281z.m11261g(nano, (r1 + i12) - 1, cArr7);
        }
        char[] cArr8 = this.f7952o;
        int i19 = this.f7700g;
        cArr8[(i19 + i12) - 1] = this.f7705l;
        this.f7700g = i19 + i12;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: V1 */
    public void mo10251V1(LocalTime localTime) {
        int i11;
        int i12;
        int hour = localTime.getHour();
        int minute = localTime.getMinute();
        int second = localTime.getSecond();
        int nano = localTime.getNano();
        if (nano % 1000000000 == 0) {
            i12 = 10;
            i11 = 0;
        } else if (nano % 100000000 == 0) {
            i11 = nano / 100000000;
            i12 = 12;
        } else if (nano % ExceptionCode.CRASH_EXCEPTION == 0) {
            i11 = nano / ExceptionCode.CRASH_EXCEPTION;
            i12 = 13;
        } else if (nano % 1000000 == 0) {
            i11 = nano / 1000000;
            i12 = 14;
        } else if (nano % 100000 == 0) {
            i11 = nano / 100000;
            i12 = 15;
        } else if (nano % 10000 == 0) {
            i11 = nano / 10000;
            i12 = 16;
        } else if (nano % 1000 == 0) {
            i11 = nano / 1000;
            i12 = 17;
        } else if (nano % 100 == 0) {
            i11 = nano / 100;
            i12 = 18;
        } else if (nano % 10 == 0) {
            i11 = nano / 10;
            i12 = 19;
        } else {
            i11 = nano;
            i12 = 20;
        }
        m10654z2(this.f7700g + i12);
        char[] cArr = this.f7952o;
        int i13 = this.f7700g;
        cArr[i13] = this.f7705l;
        Arrays.fill(cArr, i13 + 1, (i13 + i12) - 1, '0');
        C4281z.m11261g(hour, this.f7700g + 3, this.f7952o);
        char[] cArr2 = this.f7952o;
        int i14 = this.f7700g;
        cArr2[i14 + 3] = ':';
        C4281z.m11261g(minute, i14 + 6, cArr2);
        char[] cArr3 = this.f7952o;
        int i15 = this.f7700g;
        cArr3[i15 + 6] = ':';
        C4281z.m11261g(second, i15 + 9, cArr3);
        if (i11 != 0) {
            char[] cArr4 = this.f7952o;
            cArr4[this.f7700g + 9] = '.';
            C4281z.m11261g(i11, (r1 + i12) - 1, cArr4);
        }
        char[] cArr5 = this.f7952o;
        int i16 = this.f7700g;
        cArr5[(i16 + i12) - 1] = this.f7705l;
        this.f7700g = i16 + i12;
    }
}
