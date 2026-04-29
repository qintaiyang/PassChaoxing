package com.alibaba.fastjson2;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C3729k0;
import com.alibaba.fastjson2.util.C3731l0;
import com.alibaba.fastjson2.util.C3755z;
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
import p203f2.C5833a;
import p232i0.C6006j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.r2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3386r2 extends JSONWriter {

    /* renamed from: q */
    public static final char[] f6224q = "{\"$ref\":".toCharArray();

    /* renamed from: o */
    public char[] f6225o;

    /* renamed from: p */
    public final int f6226p;

    /* renamed from: A2 */
    public static void m7371A2(long j9, char[] cArr, int i9, int i10) {
        int i11 = i10 + i9;
        do {
            i11--;
            cArr[i11] = JSONWriter.f5966n[((int) j9) & 15];
            j9 >>>= 4;
        } while (i11 > i9);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: D */
    public byte[] mo6943D(Charset charset) {
        int i9;
        int i10 = 0;
        while (true) {
            i9 = this.f5973g;
            if (i10 < i9) {
                if (this.f6225o[i10] >= 128) {
                    break;
                }
                i10++;
            } else if (charset == StandardCharsets.UTF_8 || charset == StandardCharsets.ISO_8859_1 || charset == StandardCharsets.US_ASCII) {
                byte[] bArr = new byte[i9];
                for (int i11 = 0; i11 < this.f5973g; i11++) {
                    bArr[i11] = (byte) this.f6225o[i11];
                }
                return bArr;
            }
        }
        return new String(this.f6225o, 0, i9).getBytes(charset);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: v */
    public byte[] mo7040v() {
        int i9 = 0;
        while (true) {
            int i10 = this.f5973g;
            if (i9 >= i10) {
                byte[] bArr = new byte[i10];
                for (int i11 = 0; i11 < this.f5973g; i11++) {
                    bArr[i11] = (byte) this.f6225o[i11];
                }
                return bArr;
            }
            char[] cArr = this.f6225o;
            if (cArr[i9] >= 128) {
                byte[] bArr2 = new byte[i10 * 3];
                return Arrays.copyOf(bArr2, C3755z.m7977e(cArr, 0, i10, bArr2, 0));
            }
            i9++;
        }
    }

    public C3386r2(JSONWriter.C3313a c3313a) {
        super(c3313a, StandardCharsets.UTF_16);
        int iIdentityHashCode = System.identityHashCode(Thread.currentThread()) & 3;
        this.f6226p = iIdentityHashCode;
        char[] cArrM7317c = C3359l.m7317c(iIdentityHashCode);
        this.f6225o = cArrM7317c;
        if (cArrM7317c == null) {
            this.f6225o = new char[1024];
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: A1 */
    public void mo6938A1(int i9, int i10, int i11) {
        m7372z2(this.f5973g + 12);
        char[] cArr = this.f6225o;
        int i12 = this.f5973g;
        char c10 = this.f5978l;
        cArr[i12] = c10;
        cArr[i12 + 1] = (char) ((i9 / 1000) + 48);
        cArr[i12 + 2] = (char) (((i9 / 100) % 10) + 48);
        cArr[i12 + 3] = (char) (((i9 / 10) % 10) + 48);
        cArr[i12 + 4] = (char) ((i9 % 10) + 48);
        cArr[i12 + 5] = '-';
        cArr[i12 + 6] = (char) ((i10 / 10) + 48);
        cArr[i12 + 7] = (char) ((i10 % 10) + 48);
        cArr[i12 + 8] = '-';
        cArr[i12 + 9] = (char) ((i11 / 10) + 48);
        cArr[i12 + 10] = (char) ((i11 % 10) + 48);
        cArr[i12 + 11] = c10;
        this.f5973g = i12 + 12;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: B1 */
    public void mo6940B1(int i9, int i10, int i11) {
        m7372z2(this.f5973g + 10);
        char[] cArr = this.f6225o;
        int i12 = this.f5973g;
        char c10 = this.f5978l;
        cArr[i12] = c10;
        cArr[i12 + 1] = (char) ((i9 / 1000) + 48);
        cArr[i12 + 2] = (char) (((i9 / 100) % 10) + 48);
        cArr[i12 + 3] = (char) (((i9 / 10) % 10) + 48);
        cArr[i12 + 4] = (char) ((i9 % 10) + 48);
        cArr[i12 + 5] = (char) ((i10 / 10) + 48);
        cArr[i12 + 6] = (char) ((i10 % 10) + 48);
        cArr[i12 + 7] = (char) ((i11 / 10) + 48);
        cArr[i12 + 8] = (char) ((i11 % 10) + 48);
        cArr[i12 + 9] = c10;
        this.f5973g = i12 + 10;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: C1 */
    public void mo6942C1(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            mo6995g2();
            return;
        }
        String string = bigDecimal.toString();
        if ((this.f5967a.f5991k & JSONWriter.Feature.BrowserCompatible.mask) == 0 || (bigDecimal.compareTo(C3359l.f6169n) >= 0 && bigDecimal.compareTo(C3359l.f6170o) <= 0)) {
            int length = string.length();
            m7372z2(this.f5973g + length);
            string.getChars(0, length, this.f6225o, this.f5973g);
            this.f5973g += length;
            return;
        }
        int length2 = string.length();
        m7372z2(this.f5973g + length2 + 2);
        char[] cArr = this.f6225o;
        int i9 = this.f5973g;
        int i10 = i9 + 1;
        this.f5973g = i10;
        cArr[i9] = '\"';
        string.getChars(0, length2, cArr, i10);
        int i11 = this.f5973g + length2;
        char[] cArr2 = this.f6225o;
        this.f5973g = i11 + 1;
        cArr2[i11] = '\"';
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: F1 */
    public void mo6949F1(double[] dArr) {
        if (dArr == null) {
            mo6995g2();
            return;
        }
        int length = (dArr.length * 25) + 1;
        char[] cArr = this.f6225o;
        if (length - cArr.length > 0) {
            int length2 = cArr.length;
            int i9 = length2 + (length2 >> 1);
            if (i9 - length >= 0) {
                length = i9;
            }
            if (length - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6225o = Arrays.copyOf(cArr, length);
        }
        char[] cArr2 = this.f6225o;
        int i10 = this.f5973g;
        this.f5973g = i10 + 1;
        cArr2[i10] = '[';
        for (int i11 = 0; i11 < dArr.length; i11++) {
            if (i11 != 0) {
                char[] cArr3 = this.f6225o;
                int i12 = this.f5973g;
                this.f5973g = i12 + 1;
                cArr3[i12] = ',';
            }
            double d10 = dArr[i11];
            if (Double.isNaN(d10) || Double.isInfinite(d10)) {
                char[] cArr4 = this.f6225o;
                int i13 = this.f5973g;
                cArr4[i13] = 'n';
                cArr4[i13 + 1] = 'u';
                cArr4[i13 + 2] = 'l';
                cArr4[i13 + 3] = 'l';
                this.f5973g = i13 + 4;
            } else {
                this.f5973g += C3729k0.m7878b(d10, this.f6225o, this.f5973g);
            }
        }
        char[] cArr5 = this.f6225o;
        int i14 = this.f5973g;
        this.f5973g = i14 + 1;
        cArr5[i14] = ']';
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: G1 */
    public void mo6951G1(double d10, double d11) {
        boolean z9 = (this.f5967a.f5991k & JSONWriter.Feature.WriteNonStringValueAsString.mask) != 0;
        int i9 = this.f5973g;
        int i10 = i9 + 51;
        if (z9) {
            i10 = i9 + 53;
        }
        m7372z2(i10);
        char[] cArr = this.f6225o;
        int i11 = this.f5973g;
        int i12 = i11 + 1;
        this.f5973g = i12;
        cArr[i11] = '[';
        if (z9) {
            this.f5973g = i11 + 2;
            cArr[i12] = '\"';
        }
        int iM7878b = this.f5973g + C3729k0.m7878b(d10, cArr, this.f5973g);
        this.f5973g = iM7878b;
        if (z9) {
            char[] cArr2 = this.f6225o;
            this.f5973g = iM7878b + 1;
            cArr2[iM7878b] = '\"';
        }
        char[] cArr3 = this.f6225o;
        int i13 = this.f5973g;
        int i14 = i13 + 1;
        this.f5973g = i14;
        cArr3[i13] = ',';
        if (z9) {
            this.f5973g = i13 + 2;
            cArr3[i14] = '\"';
        }
        int iM7878b2 = this.f5973g + C3729k0.m7878b(d11, cArr3, this.f5973g);
        this.f5973g = iM7878b2;
        if (z9) {
            char[] cArr4 = this.f6225o;
            this.f5973g = iM7878b2 + 1;
            cArr4[iM7878b2] = '\"';
        }
        char[] cArr5 = this.f6225o;
        int i15 = this.f5973g;
        this.f5973g = i15 + 1;
        cArr5[i15] = ']';
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: J1 */
    public void mo6957J1(float[] fArr) {
        if (fArr == null) {
            mo7012m1();
            return;
        }
        int length = this.f5973g + (fArr.length * 16) + 1;
        char[] cArr = this.f6225o;
        if (length - cArr.length > 0) {
            int length2 = cArr.length;
            int i9 = length2 + (length2 >> 1);
            if (i9 - length >= 0) {
                length = i9;
            }
            if (length - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6225o = Arrays.copyOf(cArr, length);
        }
        char[] cArr2 = this.f6225o;
        int i10 = this.f5973g;
        this.f5973g = i10 + 1;
        cArr2[i10] = '[';
        for (int i11 = 0; i11 < fArr.length; i11++) {
            if (i11 != 0) {
                char[] cArr3 = this.f6225o;
                int i12 = this.f5973g;
                this.f5973g = i12 + 1;
                cArr3[i12] = ',';
            }
            float f10 = fArr[i11];
            if (Float.isNaN(f10) || Float.isInfinite(f10)) {
                char[] cArr4 = this.f6225o;
                int i13 = this.f5973g;
                cArr4[i13] = 'n';
                cArr4[i13 + 1] = 'u';
                cArr4[i13 + 2] = 'l';
                cArr4[i13 + 3] = 'l';
                this.f5973g = i13 + 4;
            } else {
                this.f5973g += C3731l0.m7882b(f10, this.f6225o, this.f5973g);
            }
        }
        char[] cArr5 = this.f6225o;
        int i14 = this.f5973g;
        this.f5973g = i14 + 1;
        cArr5[i14] = ']';
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: K1 */
    public void mo6958K1(byte[] bArr) {
        if (bArr == null) {
            mo6995g2();
            return;
        }
        m7372z2(this.f5973g + (bArr.length * 2) + 3 + 2);
        char[] cArr = this.f6225o;
        int i9 = this.f5973g;
        int i10 = i9 + 1;
        this.f5973g = i10;
        cArr[i9] = 'x';
        this.f5973g = i9 + 2;
        cArr[i10] = '\'';
        for (byte b2 : bArr) {
            int i11 = (b2 & 255) >> 4;
            int i12 = b2 & 15;
            char[] cArr2 = this.f6225o;
            int i13 = this.f5973g;
            int i14 = i13 + 1;
            this.f5973g = i14;
            int i15 = 55;
            cArr2[i13] = (char) (i11 + (i11 < 10 ? 48 : 55));
            this.f5973g = i13 + 2;
            if (i12 < 10) {
                i15 = 48;
            }
            cArr2[i14] = (char) (i12 + i15);
        }
        char[] cArr3 = this.f6225o;
        int i16 = this.f5973g;
        this.f5973g = i16 + 1;
        cArr3[i16] = '\'';
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: O1 */
    public void mo6962O1(int i9) {
        char c10;
        char[] cArr;
        if ((this.f5967a.f5991k & JSONWriter.Feature.WriteNonStringValueAsString.mask) != 0) {
            mo7023p2(Integer.toString(i9));
            return;
        }
        if (i9 == Integer.MIN_VALUE) {
            mo7007k2("-2147483648");
            return;
        }
        int i10 = i9 < 0 ? -i9 : i9;
        int i11 = 9;
        if (i10 <= 9) {
            i11 = 1;
        } else if (i10 <= 99) {
            i11 = 2;
        } else if (i10 <= 999) {
            i11 = 3;
        } else if (i10 <= 9999) {
            i11 = 4;
        } else if (i10 <= 99999) {
            i11 = 5;
        } else if (i10 <= 999999) {
            i11 = 6;
        } else if (i10 <= 9999999) {
            i11 = 7;
        } else if (i10 <= 99999999) {
            i11 = 8;
        } else if (i10 > 999999999) {
            i11 = 10;
        }
        if (i9 < 0) {
            i11++;
        }
        int i12 = this.f5973g + i11;
        char[] cArr2 = this.f6225o;
        if (i12 - cArr2.length > 0) {
            int length = cArr2.length;
            int i13 = length + (length >> 1);
            if (i13 - i12 >= 0) {
                i12 = i13;
            }
            if (i12 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6225o = Arrays.copyOf(cArr2, i12);
        }
        int i14 = this.f5973g + i11;
        if (i9 < 0) {
            i9 = -i9;
            c10 = '-';
        } else {
            c10 = 0;
        }
        while (i9 >= 65536) {
            int i15 = i9 / 100;
            int i16 = i9 - (((i15 << 6) + (i15 << 5)) + (i15 << 2));
            char[] cArr3 = this.f6225o;
            cArr3[i14 - 1] = (char) C3755z.f7251c[i16];
            i14 -= 2;
            cArr3[i14] = (char) C3755z.f7250b[i16];
            i9 = i15;
        }
        while (true) {
            int i17 = (52429 * i9) >>> 19;
            cArr = this.f6225o;
            int i18 = i14 - 1;
            cArr[i18] = (char) C3755z.f7249a[i9 - ((i17 << 3) + (i17 << 1))];
            if (i17 == 0) {
                break;
            }
            i9 = i17;
            i14 = i18;
        }
        if (c10 != 0) {
            cArr[i14 - 2] = c10;
        }
        this.f5973g += i11;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: Q1 */
    public void mo6964Q1(long j9) {
        char[] cArr;
        long j10 = j9;
        long j11 = this.f5967a.f5991k;
        char c10 = 0;
        boolean z9 = ((JSONWriter.Feature.WriteNonStringValueAsString.mask | JSONWriter.Feature.WriteLongAsString.mask) & j11) != 0 || ((j11 & JSONWriter.Feature.BrowserCompatible.mask) != 0 && (j10 > 9007199254740991L || j10 < -9007199254740991L));
        if (j10 == Long.MIN_VALUE) {
            mo7007k2("-9223372036854775808");
            return;
        }
        long j12 = j10 < 0 ? -j10 : j10;
        int i9 = j12 > 9 ? j12 <= 99 ? 2 : j12 <= 999 ? 3 : j12 <= 9999 ? 4 : j12 <= 99999 ? 5 : j12 <= 999999 ? 6 : j12 <= 9999999 ? 7 : j12 <= 99999999 ? 8 : j12 <= 999999999 ? 9 : j12 <= 9999999999L ? 10 : j12 <= 99999999999L ? 11 : j12 <= 999999999999L ? 12 : j12 <= 9999999999999L ? 13 : j12 <= 99999999999999L ? 14 : j12 <= 999999999999999L ? 15 : j12 <= 9999999999999999L ? 16 : j12 <= 99999999999999999L ? 17 : j12 <= 999999999999999999L ? 18 : 19 : 1;
        if (j10 < 0) {
            i9++;
        }
        int i10 = this.f5973g + i9;
        if (z9) {
            i10 += 2;
        }
        char[] cArr2 = this.f6225o;
        if (i10 - cArr2.length > 0) {
            int length = cArr2.length;
            int i11 = length + (length >> 1);
            if (i11 - i10 >= 0) {
                i10 = i11;
            }
            if (i10 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6225o = Arrays.copyOf(cArr2, i10);
        }
        if (z9) {
            char[] cArr3 = this.f6225o;
            int i12 = this.f5973g;
            this.f5973g = i12 + 1;
            cArr3[i12] = '\"';
        }
        int i13 = this.f5973g + i9;
        if (j10 < 0) {
            j10 = -j10;
            c10 = '-';
        }
        while (j10 > 2147483647L) {
            long j13 = j10 / 100;
            int i14 = (int) (j10 - (((j13 << 6) + (j13 << 5)) + (j13 << 2)));
            char[] cArr4 = this.f6225o;
            cArr4[i13 - 1] = (char) C3755z.f7251c[i14];
            i13 -= 2;
            cArr4[i13] = (char) C3755z.f7250b[i14];
            j10 = j13;
        }
        int i15 = (int) j10;
        while (i15 >= 65536) {
            int i16 = i15 / 100;
            int i17 = i15 - (((i16 << 6) + (i16 << 5)) + (i16 << 2));
            char[] cArr5 = this.f6225o;
            cArr5[i13 - 1] = (char) C3755z.f7251c[i17];
            i13 -= 2;
            cArr5[i13] = (char) C3755z.f7250b[i17];
            i15 = i16;
        }
        while (true) {
            int i18 = (52429 * i15) >>> 19;
            cArr = this.f6225o;
            int i19 = i13 - 1;
            cArr[i19] = (char) C3755z.f7249a[i15 - ((i18 << 3) + (i18 << 1))];
            if (i18 == 0) {
                break;
            }
            i15 = i18;
            i13 = i19;
        }
        if (c10 != 0) {
            cArr[i13 - 2] = c10;
        }
        int i20 = this.f5973g + i9;
        this.f5973g = i20;
        if (z9) {
            this.f5973g = i20 + 1;
            cArr[i20] = '\"';
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: b2 */
    public void mo6982b2(byte[] bArr) {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C3359l.m7337w(this.f6226p, this.f6225o);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: d1 */
    public void mo6986d1() {
        this.f5972f++;
        int i9 = this.f5973g;
        char[] cArr = this.f6225o;
        if (i9 == cArr.length) {
            int i10 = i9 + 1;
            int length = cArr.length;
            int i11 = length + (length >> 1);
            if (i11 - i10 >= 0) {
                i10 = i11;
            }
            if (i10 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6225o = Arrays.copyOf(cArr, i10);
        }
        char[] cArr2 = this.f6225o;
        int i12 = this.f5973g;
        this.f5973g = i12 + 1;
        cArr2[i12] = '[';
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: e2 */
    public void mo6989e2(char[] cArr) {
        int length = this.f5973g + cArr.length + (!this.f5971e ? 1 : 0);
        char[] cArr2 = this.f6225o;
        if (length - cArr2.length > 0) {
            int length2 = cArr2.length;
            int i9 = length2 + (length2 >> 1);
            if (i9 - length >= 0) {
                length = i9;
            }
            if (length - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6225o = Arrays.copyOf(cArr2, length);
        }
        if (this.f5971e) {
            this.f5971e = false;
        } else {
            char[] cArr3 = this.f6225o;
            int i10 = this.f5973g;
            this.f5973g = i10 + 1;
            cArr3[i10] = ',';
        }
        System.arraycopy(cArr, 0, this.f6225o, this.f5973g, cArr.length);
        this.f5973g += cArr.length;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: f2 */
    public void mo6992f2(char[] cArr, int i9, int i10) {
        int i11 = this.f5973g + i10 + (!this.f5971e ? 1 : 0);
        char[] cArr2 = this.f6225o;
        if (i11 - cArr2.length > 0) {
            int length = cArr2.length;
            int i12 = length + (length >> 1);
            if (i12 - i11 >= 0) {
                i11 = i12;
            }
            if (i11 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6225o = Arrays.copyOf(cArr2, i11);
        }
        if (this.f5971e) {
            this.f5971e = false;
        } else {
            char[] cArr3 = this.f6225o;
            int i13 = this.f5973g;
            this.f5973g = i13 + 1;
            cArr3[i13] = ',';
        }
        System.arraycopy(cArr, i9, this.f6225o, this.f5973g, i10);
        this.f5973g += i10;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: g1 */
    public void mo6994g1() {
        this.f5972f++;
        this.f5971e = true;
        int i9 = this.f5973g;
        char[] cArr = this.f6225o;
        if (i9 == cArr.length) {
            int i10 = i9 + 1;
            int length = cArr.length;
            int i11 = length + (length >> 1);
            if (i11 - i10 >= 0) {
                i10 = i11;
            }
            if (i10 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6225o = Arrays.copyOf(cArr, i10);
        }
        char[] cArr2 = this.f6225o;
        int i12 = this.f5973g;
        this.f5973g = i12 + 1;
        cArr2[i12] = '{';
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: h */
    public void mo6996h() {
        this.f5972f--;
        int i9 = this.f5973g;
        char[] cArr = this.f6225o;
        if (i9 == cArr.length) {
            int i10 = i9 + 1;
            int length = cArr.length;
            int i11 = length + (length >> 1);
            if (i11 - i10 >= 0) {
                i10 = i11;
            }
            if (i10 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6225o = Arrays.copyOf(cArr, i10);
        }
        char[] cArr2 = this.f6225o;
        int i12 = this.f5973g;
        this.f5973g = i12 + 1;
        cArr2[i12] = ']';
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: h1 */
    public final void mo6997h1(JSONObject jSONObject) {
        if (jSONObject == null) {
            mo6995g2();
            return;
        }
        long j9 = JSONWriter.Feature.ReferenceDetection.mask | JSONWriter.Feature.PrettyFormat.mask | JSONWriter.Feature.NotWriteEmptyArray.mask | JSONWriter.Feature.NotWriteDefaultValue.mask;
        JSONWriter.C3313a c3313a = this.f5967a;
        if ((j9 & c3313a.f5991k) != 0) {
            c3313a.m7079m(jSONObject.getClass()).mo6499c(this, jSONObject, null, null, 0L);
            return;
        }
        int i9 = this.f5973g;
        char[] cArr = this.f6225o;
        if (i9 == cArr.length) {
            int i10 = i9 + 1;
            int length = cArr.length;
            int i11 = length + (length >> 1);
            if (i11 - i10 >= 0) {
                i10 = i11;
            }
            if (i10 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6225o = Arrays.copyOf(cArr, i10);
        }
        char[] cArr2 = this.f6225o;
        int i12 = this.f5973g;
        this.f5973g = i12 + 1;
        cArr2[i12] = '{';
        boolean z9 = true;
        for (Map.Entry<String, Object> entry : jSONObject.entrySet()) {
            Object value = entry.getValue();
            if (value != null || (this.f5967a.f5991k & JSONWriter.Feature.WriteMapNullValue.mask) != 0) {
                if (!z9) {
                    int i13 = this.f5973g;
                    char[] cArr3 = this.f6225o;
                    if (i13 == cArr3.length) {
                        int i14 = i13 + 1;
                        int length2 = cArr3.length;
                        int i15 = length2 + (length2 >> 1);
                        if (i15 - i14 >= 0) {
                            i14 = i15;
                        }
                        if (i14 - this.f5979m > 0) {
                            throw new OutOfMemoryError();
                        }
                        this.f6225o = Arrays.copyOf(cArr3, i14);
                    }
                    char[] cArr4 = this.f6225o;
                    int i16 = this.f5973g;
                    this.f5973g = i16 + 1;
                    cArr4[i16] = ',';
                }
                mo7023p2(entry.getKey());
                int i17 = this.f5973g;
                char[] cArr5 = this.f6225o;
                if (i17 == cArr5.length) {
                    int i18 = i17 + 1;
                    int length3 = cArr5.length;
                    int i19 = length3 + (length3 >> 1);
                    if (i19 - i18 >= 0) {
                        i18 = i19;
                    }
                    if (i18 - this.f5979m > 0) {
                        throw new OutOfMemoryError();
                    }
                    this.f6225o = Arrays.copyOf(cArr5, i18);
                }
                char[] cArr6 = this.f6225o;
                int i20 = this.f5973g;
                this.f5973g = i20 + 1;
                cArr6[i20] = ':';
                if (value == null) {
                    mo6995g2();
                } else {
                    Class<?> cls = value.getClass();
                    if (cls == String.class) {
                        mo7023p2((String) value);
                    } else if (cls == Integer.class) {
                        mo6962O1(((Integer) value).intValue());
                    } else if (cls == Long.class) {
                        mo6964Q1(((Long) value).longValue());
                    } else if (cls == Boolean.class) {
                        mo7029r1(((Boolean) value).booleanValue());
                    } else if (cls == BigDecimal.class) {
                        mo6942C1((BigDecimal) value);
                    } else if (cls == JSONArray.class) {
                        mo7001i1((JSONArray) value);
                    } else if (cls == JSONObject.class) {
                        mo6997h1((JSONObject) value);
                    } else {
                        this.f5967a.m7080n(cls, cls).mo6499c(this, value, null, null, 0L);
                    }
                }
                z9 = false;
            }
        }
        int i21 = this.f5973g;
        char[] cArr7 = this.f6225o;
        if (i21 == cArr7.length) {
            int i22 = i21 + 1;
            int length4 = cArr7.length;
            int i23 = length4 + (length4 >> 1);
            if (i23 - i22 >= 0) {
                i22 = i23;
            }
            if (i22 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6225o = Arrays.copyOf(cArr7, i22);
        }
        char[] cArr8 = this.f6225o;
        int i24 = this.f5973g;
        this.f5973g = i24 + 1;
        cArr8[i24] = '}';
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: i */
    public void mo6999i() {
        this.f5972f--;
        int i9 = this.f5973g;
        char[] cArr = this.f6225o;
        if (i9 == cArr.length) {
            int i10 = i9 + 1;
            int length = cArr.length;
            int i11 = length + (length >> 1);
            if (i11 - i10 >= 0) {
                i10 = i11;
            }
            if (i10 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6225o = Arrays.copyOf(cArr, i10);
        }
        char[] cArr2 = this.f6225o;
        int i12 = this.f5973g;
        this.f5973g = i12 + 1;
        cArr2[i12] = '}';
        this.f5971e = false;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: i1 */
    public final void mo7001i1(List list) {
        if (list == null) {
            mo7012m1();
            return;
        }
        long j9 = JSONWriter.Feature.ReferenceDetection.mask | JSONWriter.Feature.PrettyFormat.mask | JSONWriter.Feature.NotWriteEmptyArray.mask | JSONWriter.Feature.NotWriteDefaultValue.mask;
        JSONWriter.C3313a c3313a = this.f5967a;
        if ((j9 & c3313a.f5991k) != 0) {
            c3313a.m7079m(list.getClass()).mo6499c(this, list, null, null, 0L);
            return;
        }
        int i9 = this.f5973g;
        char[] cArr = this.f6225o;
        if (i9 == cArr.length) {
            int i10 = i9 + 1;
            int length = cArr.length;
            int i11 = length + (length >> 1);
            if (i11 - i10 >= 0) {
                i10 = i11;
            }
            if (i10 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6225o = Arrays.copyOf(cArr, i10);
        }
        char[] cArr2 = this.f6225o;
        int i12 = this.f5973g;
        this.f5973g = i12 + 1;
        cArr2[i12] = '[';
        int size = list.size();
        boolean z9 = true;
        int i13 = 0;
        while (i13 < size) {
            if (!z9) {
                int i14 = this.f5973g;
                char[] cArr3 = this.f6225o;
                if (i14 == cArr3.length) {
                    int i15 = i14 + 1;
                    int length2 = cArr3.length;
                    int i16 = length2 + (length2 >> 1);
                    if (i16 - i15 >= 0) {
                        i15 = i16;
                    }
                    if (i15 - this.f5979m > 0) {
                        throw new OutOfMemoryError();
                    }
                    this.f6225o = Arrays.copyOf(cArr3, i15);
                }
                char[] cArr4 = this.f6225o;
                int i17 = this.f5973g;
                this.f5973g = i17 + 1;
                cArr4[i17] = ',';
            }
            Object obj = list.get(i13);
            if (obj == null) {
                mo6995g2();
            } else {
                Class<?> cls = obj.getClass();
                if (cls == String.class) {
                    mo7023p2((String) obj);
                } else if (cls == Integer.class) {
                    mo6962O1(((Integer) obj).intValue());
                } else if (cls == Long.class) {
                    mo6964Q1(((Long) obj).longValue());
                } else if (cls == Boolean.class) {
                    mo7029r1(((Boolean) obj).booleanValue());
                } else if (cls == BigDecimal.class) {
                    mo6942C1((BigDecimal) obj);
                } else if (cls == JSONArray.class) {
                    mo7001i1((JSONArray) obj);
                } else if (cls == JSONObject.class) {
                    mo6997h1((JSONObject) obj);
                } else {
                    this.f5967a.m7080n(cls, cls).mo6499c(this, obj, null, null, 0L);
                }
            }
            i13++;
            z9 = false;
        }
        int i18 = this.f5973g;
        char[] cArr5 = this.f6225o;
        if (i18 == cArr5.length) {
            int i19 = i18 + 1;
            int length3 = cArr5.length;
            int i20 = length3 + (length3 >> 1);
            if (i20 - i19 >= 0) {
                i19 = i20;
            }
            if (i19 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6225o = Arrays.copyOf(cArr5, i19);
        }
        char[] cArr6 = this.f6225o;
        int i21 = this.f5973g;
        this.f5973g = i21 + 1;
        cArr6[i21] = ']';
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: j */
    public int mo7003j(OutputStream outputStream) throws IOException {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: j2 */
    public void mo7005j2(char c10) {
        int i9 = this.f5973g;
        char[] cArr = this.f6225o;
        if (i9 == cArr.length) {
            int i10 = i9 + 1;
            int length = cArr.length;
            int i11 = length + (length >> 1);
            if (i11 - i10 >= 0) {
                i10 = i11;
            }
            if (i10 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6225o = Arrays.copyOf(cArr, i10);
        }
        char[] cArr2 = this.f6225o;
        int i12 = this.f5973g;
        this.f5973g = i12 + 1;
        cArr2[i12] = c10;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: k1 */
    public final void mo7006k1(char c10) {
        int i9 = this.f5973g;
        char[] cArr = this.f6225o;
        if (i9 == cArr.length) {
            int i10 = i9 + 1;
            int length = cArr.length;
            int i11 = length + (length >> 1);
            if (i11 - i10 >= 0) {
                i10 = i11;
            }
            if (i10 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6225o = Arrays.copyOf(cArr, i10);
        }
        char[] cArr2 = this.f6225o;
        int i12 = this.f5973g;
        this.f5973g = i12 + 1;
        cArr2[i12] = c10;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: k2 */
    public void mo7007k2(String str) {
        m7372z2(this.f5973g + str.length());
        str.getChars(0, str.length(), this.f6225o, this.f5973g);
        this.f5973g += str.length();
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: l2 */
    public void mo7010l2(byte[] bArr) {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: m2 */
    public void mo7013m2(char[] cArr) {
        int length = this.f5973g + cArr.length;
        char[] cArr2 = this.f6225o;
        if (length - cArr2.length > 0) {
            int length2 = cArr2.length;
            int i9 = length2 + (length2 >> 1);
            if (i9 - length >= 0) {
                length = i9;
            }
            if (length - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6225o = Arrays.copyOf(cArr2, length);
        }
        System.arraycopy(cArr, 0, this.f6225o, this.f5973g, cArr.length);
        this.f5973g += cArr.length;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: n1 */
    public void mo7015n1(byte[] bArr) {
        if (bArr == null) {
            mo7012m1();
            return;
        }
        m7372z2(this.f5973g + ((((bArr.length - 1) / 3) + 1) << 2) + 2);
        char[] cArr = this.f6225o;
        int i9 = this.f5973g;
        this.f5973g = i9 + 1;
        cArr[i9] = this.f5978l;
        int length = (bArr.length / 3) * 3;
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 2;
            int i12 = ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10] & 255) << 16);
            i10 += 3;
            int i13 = i12 | (bArr[i11] & 255);
            char[] cArr2 = this.f6225o;
            int i14 = this.f5973g;
            int i15 = i14 + 1;
            this.f5973g = i15;
            char[] cArr3 = C3359l.f6173r;
            cArr2[i14] = cArr3[(i13 >>> 18) & 63];
            int i16 = i14 + 2;
            this.f5973g = i16;
            cArr2[i15] = cArr3[(i13 >>> 12) & 63];
            int i17 = i14 + 3;
            this.f5973g = i17;
            cArr2[i16] = cArr3[(i13 >>> 6) & 63];
            this.f5973g = i14 + 4;
            cArr2[i17] = cArr3[i13 & 63];
        }
        int length2 = bArr.length - length;
        if (length2 > 0) {
            int i18 = ((bArr[length] & 255) << 10) | (length2 == 2 ? (bArr[bArr.length - 1] & 255) << 2 : 0);
            char[] cArr4 = this.f6225o;
            int i19 = this.f5973g;
            int i20 = i19 + 1;
            this.f5973g = i20;
            char[] cArr5 = C3359l.f6173r;
            cArr4[i19] = cArr5[i18 >> 12];
            int i21 = i19 + 2;
            this.f5973g = i21;
            cArr4[i20] = cArr5[(i18 >>> 6) & 63];
            int i22 = i19 + 3;
            this.f5973g = i22;
            cArr4[i21] = length2 == 2 ? cArr5[i18 & 63] : C5833a.f18328h;
            this.f5973g = i19 + 4;
            cArr4[i22] = C5833a.f18328h;
        }
        char[] cArr6 = this.f6225o;
        int i23 = this.f5973g;
        this.f5973g = i23 + 1;
        cArr6[i23] = this.f5978l;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: n2 */
    public void mo7016n2(String str) {
        this.f5977k = str;
        mo7013m2(f6224q);
        mo7023p2(str);
        int i9 = this.f5973g;
        char[] cArr = this.f6225o;
        if (i9 == cArr.length) {
            int length = cArr.length;
            int i10 = length + (length >> 1);
            if (i10 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6225o = Arrays.copyOf(cArr, i10);
        }
        char[] cArr2 = this.f6225o;
        int i11 = this.f5973g;
        this.f5973g = i11 + 1;
        cArr2[i11] = '}';
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: p */
    public int mo7020p(OutputStream outputStream, Charset charset) throws IOException {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: p1 */
    public void mo7022p1(BigInteger bigInteger, long j9) {
        if (bigInteger == null) {
            m6998h2();
            return;
        }
        String string = bigInteger.toString(10);
        if (((j9 | this.f5967a.f5991k) & JSONWriter.Feature.BrowserCompatible.mask) == 0 || (bigInteger.compareTo(C3359l.f6171p) >= 0 && bigInteger.compareTo(C3359l.f6172q) <= 0)) {
            int length = string.length();
            m7372z2(this.f5973g + length);
            string.getChars(0, length, this.f6225o, this.f5973g);
            this.f5973g += length;
            return;
        }
        int length2 = string.length();
        m7372z2(this.f5973g + length2 + 2);
        char[] cArr = this.f6225o;
        int i9 = this.f5973g;
        int i10 = i9 + 1;
        this.f5973g = i10;
        cArr[i9] = '\"';
        string.getChars(0, length2, cArr, i10);
        int i11 = this.f5973g + length2;
        char[] cArr2 = this.f6225o;
        this.f5973g = i11 + 1;
        cArr2[i11] = '\"';
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: p2 */
    public void mo7023p2(String str) {
        boolean z9;
        int i9;
        char c10;
        if (str == null) {
            if (m7028r0(JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullStringAsEmpty.mask)) {
                mo7023p2("");
                return;
            } else {
                mo6995g2();
                return;
            }
        }
        boolean z10 = (this.f5967a.f5991k & JSONWriter.Feature.EscapeNoneAscii.mask) != 0;
        int length = str.length();
        int i10 = 0;
        while (true) {
            int i11 = i10 + 8;
            if (i11 > length) {
                z9 = false;
                break;
            }
            char cCharAt = str.charAt(i10);
            char cCharAt2 = str.charAt(i10 + 1);
            char cCharAt3 = str.charAt(i10 + 2);
            char cCharAt4 = str.charAt(i10 + 3);
            char cCharAt5 = str.charAt(i10 + 4);
            char cCharAt6 = str.charAt(i10 + 5);
            char cCharAt7 = str.charAt(i10 + 6);
            char cCharAt8 = str.charAt(i10 + 7);
            if (cCharAt == '\\' || cCharAt2 == '\\' || cCharAt3 == '\\' || cCharAt4 == '\\' || cCharAt5 == '\\' || cCharAt6 == '\\' || cCharAt7 == '\\' || cCharAt8 == '\\' || cCharAt == (c10 = this.f5978l) || cCharAt2 == c10 || cCharAt3 == c10 || cCharAt4 == c10 || cCharAt5 == c10 || cCharAt6 == c10 || cCharAt7 == c10 || cCharAt8 == c10 || cCharAt < ' ' || cCharAt2 < ' ' || cCharAt3 < ' ' || cCharAt4 < ' ' || cCharAt5 < ' ' || cCharAt6 < ' ' || cCharAt7 < ' ' || cCharAt8 < ' ' || (z10 && (cCharAt > 127 || cCharAt2 > 127 || cCharAt3 > 127 || cCharAt4 > 127 || cCharAt5 > 127 || cCharAt6 > 127 || cCharAt7 > 127 || cCharAt8 > 127))) {
                break;
            } else {
                i10 = i11;
            }
        }
        z9 = true;
        if (!z9) {
            while (true) {
                int i12 = i10 + 4;
                if (i12 > length) {
                    break;
                }
                char cCharAt9 = str.charAt(i10);
                char cCharAt10 = str.charAt(i10 + 1);
                char cCharAt11 = str.charAt(i10 + 2);
                char cCharAt12 = str.charAt(i10 + 3);
                char c11 = this.f5978l;
                if (cCharAt9 == c11 || cCharAt10 == c11 || cCharAt11 == c11 || cCharAt12 == c11 || cCharAt9 == '\\' || cCharAt10 == '\\' || cCharAt11 == '\\' || cCharAt12 == '\\' || cCharAt9 < ' ' || cCharAt10 < ' ' || cCharAt11 < ' ' || cCharAt12 < ' ' || (z10 && (cCharAt9 > 127 || cCharAt10 > 127 || cCharAt11 > 127 || cCharAt12 > 127))) {
                    break;
                } else {
                    i10 = i12;
                }
            }
            z9 = true;
        }
        if (!z9 && (i9 = i10 + 2) <= length) {
            char cCharAt13 = str.charAt(i10);
            char cCharAt14 = str.charAt(i10 + 1);
            char c12 = this.f5978l;
            if (cCharAt13 == c12 || cCharAt14 == c12 || cCharAt13 == '\\' || cCharAt14 == '\\' || cCharAt13 < ' ' || cCharAt14 < ' ' || (z10 && (cCharAt13 > 127 || cCharAt14 > 127))) {
                z9 = true;
            } else {
                i10 = i9;
            }
        }
        if (!z9 && i10 + 1 == length) {
            char cCharAt15 = str.charAt(i10);
            z9 = cCharAt15 == '\"' || cCharAt15 == '\\' || cCharAt15 < ' ' || (z10 && cCharAt15 > 127);
        }
        if (!z9) {
            int i13 = this.f5973g + length + 2;
            char[] cArr = this.f6225o;
            if (i13 - cArr.length > 0) {
                int length2 = cArr.length;
                int i14 = length2 + (length2 >> 1);
                if (i14 - i13 >= 0) {
                    i13 = i14;
                }
                if (i13 - this.f5979m > 0) {
                    throw new OutOfMemoryError();
                }
                this.f6225o = Arrays.copyOf(cArr, i13);
            }
            char[] cArr2 = this.f6225o;
            int i15 = this.f5973g;
            int i16 = i15 + 1;
            this.f5973g = i16;
            cArr2[i15] = this.f5978l;
            str.getChars(0, length, cArr2, i16);
            int i17 = this.f5973g + length;
            char[] cArr3 = this.f6225o;
            this.f5973g = i17 + 1;
            cArr3[i17] = this.f5978l;
            return;
        }
        if (z10) {
            m7372z2(this.f5973g + (length * 6) + 2);
        } else {
            m7372z2(this.f5973g + (length * 2) + 2);
        }
        char[] cArr4 = this.f6225o;
        int i18 = this.f5973g;
        this.f5973g = i18 + 1;
        cArr4[i18] = this.f5978l;
        for (int i19 = 0; i19 < length; i19++) {
            char cCharAt16 = str.charAt(i19);
            if (cCharAt16 == '\"' || cCharAt16 == '\'') {
                if (cCharAt16 == this.f5978l) {
                    char[] cArr5 = this.f6225o;
                    int i20 = this.f5973g;
                    this.f5973g = i20 + 1;
                    cArr5[i20] = '\\';
                }
                char[] cArr6 = this.f6225o;
                int i21 = this.f5973g;
                this.f5973g = i21 + 1;
                cArr6[i21] = cCharAt16;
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
                        char[] cArr7 = this.f6225o;
                        int i22 = this.f5973g;
                        int i23 = i22 + 1;
                        this.f5973g = i23;
                        cArr7[i22] = '\\';
                        int i24 = i22 + 2;
                        this.f5973g = i24;
                        cArr7[i23] = 'u';
                        int i25 = i22 + 3;
                        this.f5973g = i25;
                        cArr7[i24] = '0';
                        int i26 = i22 + 4;
                        this.f5973g = i26;
                        cArr7[i25] = '0';
                        int i27 = i22 + 5;
                        this.f5973g = i27;
                        cArr7[i26] = '0';
                        this.f5973g = i22 + 6;
                        cArr7[i27] = (char) (cCharAt16 + '0');
                        break;
                    case '\b':
                        char[] cArr8 = this.f6225o;
                        int i28 = this.f5973g;
                        int i29 = i28 + 1;
                        this.f5973g = i29;
                        cArr8[i28] = '\\';
                        this.f5973g = i28 + 2;
                        cArr8[i29] = 'b';
                        continue;
                    case '\t':
                        char[] cArr9 = this.f6225o;
                        int i30 = this.f5973g;
                        int i31 = i30 + 1;
                        this.f5973g = i31;
                        cArr9[i30] = '\\';
                        this.f5973g = i30 + 2;
                        cArr9[i31] = 't';
                        continue;
                    case '\n':
                        char[] cArr10 = this.f6225o;
                        int i32 = this.f5973g;
                        int i33 = i32 + 1;
                        this.f5973g = i33;
                        cArr10[i32] = '\\';
                        this.f5973g = i32 + 2;
                        cArr10[i33] = 'n';
                        continue;
                    case 11:
                    case 14:
                    case 15:
                        char[] cArr11 = this.f6225o;
                        int i34 = this.f5973g;
                        int i35 = i34 + 1;
                        this.f5973g = i35;
                        cArr11[i34] = '\\';
                        int i36 = i34 + 2;
                        this.f5973g = i36;
                        cArr11[i35] = 'u';
                        int i37 = i34 + 3;
                        this.f5973g = i37;
                        cArr11[i36] = '0';
                        int i38 = i34 + 4;
                        this.f5973g = i38;
                        cArr11[i37] = '0';
                        int i39 = i34 + 5;
                        this.f5973g = i39;
                        cArr11[i38] = '0';
                        this.f5973g = i34 + 6;
                        cArr11[i39] = (char) (cCharAt16 + 'W');
                        break;
                    case '\f':
                        char[] cArr12 = this.f6225o;
                        int i40 = this.f5973g;
                        int i41 = i40 + 1;
                        this.f5973g = i41;
                        cArr12[i40] = '\\';
                        this.f5973g = i40 + 2;
                        cArr12[i41] = 'f';
                        continue;
                    case '\r':
                        char[] cArr13 = this.f6225o;
                        int i42 = this.f5973g;
                        int i43 = i42 + 1;
                        this.f5973g = i43;
                        cArr13[i42] = '\\';
                        this.f5973g = i42 + 2;
                        cArr13[i43] = 'r';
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
                        char[] cArr14 = this.f6225o;
                        int i44 = this.f5973g;
                        int i45 = i44 + 1;
                        this.f5973g = i45;
                        cArr14[i44] = '\\';
                        int i46 = i44 + 2;
                        this.f5973g = i46;
                        cArr14[i45] = 'u';
                        int i47 = i44 + 3;
                        this.f5973g = i47;
                        cArr14[i46] = '0';
                        int i48 = i44 + 4;
                        this.f5973g = i48;
                        cArr14[i47] = '0';
                        int i49 = i44 + 5;
                        this.f5973g = i49;
                        cArr14[i48] = '1';
                        this.f5973g = i44 + 6;
                        cArr14[i49] = (char) (cCharAt16 + ' ');
                        break;
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                        char[] cArr15 = this.f6225o;
                        int i50 = this.f5973g;
                        int i51 = i50 + 1;
                        this.f5973g = i51;
                        cArr15[i50] = '\\';
                        int i52 = i50 + 2;
                        this.f5973g = i52;
                        cArr15[i51] = 'u';
                        int i53 = i50 + 3;
                        this.f5973g = i53;
                        cArr15[i52] = '0';
                        int i54 = i50 + 4;
                        this.f5973g = i54;
                        cArr15[i53] = '0';
                        int i55 = i50 + 5;
                        this.f5973g = i55;
                        cArr15[i54] = '1';
                        this.f5973g = i50 + 6;
                        cArr15[i55] = (char) (cCharAt16 + 'G');
                        break;
                    default:
                        if (!z10 || cCharAt16 <= 127) {
                            char[] cArr16 = this.f6225o;
                            int i56 = this.f5973g;
                            this.f5973g = i56 + 1;
                            cArr16[i56] = cCharAt16;
                            break;
                        } else {
                            char[] cArr17 = this.f6225o;
                            int i57 = this.f5973g;
                            int i58 = i57 + 1;
                            this.f5973g = i58;
                            cArr17[i57] = '\\';
                            int i59 = i57 + 2;
                            this.f5973g = i59;
                            cArr17[i58] = 'u';
                            int i60 = i57 + 3;
                            this.f5973g = i60;
                            char[] cArr18 = JSONWriter.f5966n;
                            cArr17[i59] = cArr18[(cCharAt16 >>> '\f') & 15];
                            int i61 = i57 + 4;
                            this.f5973g = i61;
                            cArr17[i60] = cArr18[(cCharAt16 >>> '\b') & 15];
                            int i62 = i57 + 5;
                            this.f5973g = i62;
                            cArr17[i61] = cArr18[(cCharAt16 >>> 4) & 15];
                            this.f5973g = i57 + 6;
                            cArr17[i62] = cArr18[cCharAt16 & 15];
                            break;
                        }
                }
            } else {
                char[] cArr19 = this.f6225o;
                int i63 = this.f5973g;
                int i64 = i63 + 1;
                this.f5973g = i64;
                cArr19[i63] = '\\';
                this.f5973g = i63 + 2;
                cArr19[i64] = cCharAt16;
            }
        }
        char[] cArr20 = this.f6225o;
        int i65 = this.f5973g;
        this.f5973g = i65 + 1;
        cArr20[i65] = this.f5978l;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: q */
    public void mo7024q(Writer writer) throws IOException {
        try {
            writer.write(this.f6225o, 0, this.f5973g);
        } catch (IOException e10) {
            throw new JSONException("flushTo error", e10);
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: r2 */
    public void mo7030r2(char[] cArr, int i9, int i10, boolean z9) {
        boolean z10 = (this.f5967a.f5991k & JSONWriter.Feature.EscapeNoneAscii.mask) != 0;
        int i11 = this.f5973g;
        if (z9) {
            i11 += 2;
        }
        int i12 = i11 + (z10 ? i10 * 6 : i10 * 2);
        char[] cArr2 = this.f6225o;
        if (i12 - cArr2.length > 0) {
            int length = cArr2.length;
            int i13 = length + (length >> 1);
            if (i13 - i12 >= 0) {
                i12 = i13;
            }
            if (i12 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6225o = Arrays.copyOf(cArr2, i12);
        }
        if (z9) {
            char[] cArr3 = this.f6225o;
            int i14 = this.f5973g;
            this.f5973g = i14 + 1;
            cArr3[i14] = this.f5978l;
        }
        while (i9 < i10) {
            char c10 = cArr[i9];
            if (c10 == '\"' || c10 == '\'') {
                if (c10 == this.f5978l) {
                    char[] cArr4 = this.f6225o;
                    int i15 = this.f5973g;
                    this.f5973g = i15 + 1;
                    cArr4[i15] = '\\';
                }
                char[] cArr5 = this.f6225o;
                int i16 = this.f5973g;
                this.f5973g = i16 + 1;
                cArr5[i16] = c10;
            } else if (c10 != '\\') {
                switch (c10) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        char[] cArr6 = this.f6225o;
                        int i17 = this.f5973g;
                        int i18 = i17 + 1;
                        this.f5973g = i18;
                        cArr6[i17] = '\\';
                        int i19 = i17 + 2;
                        this.f5973g = i19;
                        cArr6[i18] = 'u';
                        int i20 = i17 + 3;
                        this.f5973g = i20;
                        cArr6[i19] = '0';
                        int i21 = i17 + 4;
                        this.f5973g = i21;
                        cArr6[i20] = '0';
                        int i22 = i17 + 5;
                        this.f5973g = i22;
                        cArr6[i21] = '0';
                        this.f5973g = i17 + 6;
                        cArr6[i22] = (char) (c10 + '0');
                        break;
                    case '\b':
                        char[] cArr7 = this.f6225o;
                        int i23 = this.f5973g;
                        int i24 = i23 + 1;
                        this.f5973g = i24;
                        cArr7[i23] = '\\';
                        this.f5973g = i23 + 2;
                        cArr7[i24] = 'b';
                        break;
                    case '\t':
                        char[] cArr8 = this.f6225o;
                        int i25 = this.f5973g;
                        int i26 = i25 + 1;
                        this.f5973g = i26;
                        cArr8[i25] = '\\';
                        this.f5973g = i25 + 2;
                        cArr8[i26] = 't';
                        break;
                    case '\n':
                        char[] cArr9 = this.f6225o;
                        int i27 = this.f5973g;
                        int i28 = i27 + 1;
                        this.f5973g = i28;
                        cArr9[i27] = '\\';
                        this.f5973g = i27 + 2;
                        cArr9[i28] = 'n';
                        break;
                    case 11:
                    case 14:
                    case 15:
                        char[] cArr10 = this.f6225o;
                        int i29 = this.f5973g;
                        int i30 = i29 + 1;
                        this.f5973g = i30;
                        cArr10[i29] = '\\';
                        int i31 = i29 + 2;
                        this.f5973g = i31;
                        cArr10[i30] = 'u';
                        int i32 = i29 + 3;
                        this.f5973g = i32;
                        cArr10[i31] = '0';
                        int i33 = i29 + 4;
                        this.f5973g = i33;
                        cArr10[i32] = '0';
                        int i34 = i29 + 5;
                        this.f5973g = i34;
                        cArr10[i33] = '0';
                        this.f5973g = i29 + 6;
                        cArr10[i34] = (char) (c10 + 'W');
                        break;
                    case '\f':
                        char[] cArr11 = this.f6225o;
                        int i35 = this.f5973g;
                        int i36 = i35 + 1;
                        this.f5973g = i36;
                        cArr11[i35] = '\\';
                        this.f5973g = i35 + 2;
                        cArr11[i36] = 'f';
                        break;
                    case '\r':
                        char[] cArr12 = this.f6225o;
                        int i37 = this.f5973g;
                        int i38 = i37 + 1;
                        this.f5973g = i38;
                        cArr12[i37] = '\\';
                        this.f5973g = i37 + 2;
                        cArr12[i38] = 'r';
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
                        char[] cArr13 = this.f6225o;
                        int i39 = this.f5973g;
                        int i40 = i39 + 1;
                        this.f5973g = i40;
                        cArr13[i39] = '\\';
                        int i41 = i39 + 2;
                        this.f5973g = i41;
                        cArr13[i40] = 'u';
                        int i42 = i39 + 3;
                        this.f5973g = i42;
                        cArr13[i41] = '0';
                        int i43 = i39 + 4;
                        this.f5973g = i43;
                        cArr13[i42] = '0';
                        int i44 = i39 + 5;
                        this.f5973g = i44;
                        cArr13[i43] = '1';
                        this.f5973g = i39 + 6;
                        cArr13[i44] = (char) (c10 + ' ');
                        break;
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                        char[] cArr14 = this.f6225o;
                        int i45 = this.f5973g;
                        int i46 = i45 + 1;
                        this.f5973g = i46;
                        cArr14[i45] = '\\';
                        int i47 = i45 + 2;
                        this.f5973g = i47;
                        cArr14[i46] = 'u';
                        int i48 = i45 + 3;
                        this.f5973g = i48;
                        cArr14[i47] = '0';
                        int i49 = i45 + 4;
                        this.f5973g = i49;
                        cArr14[i48] = '0';
                        int i50 = i45 + 5;
                        this.f5973g = i50;
                        cArr14[i49] = '1';
                        this.f5973g = i45 + 6;
                        cArr14[i50] = (char) (c10 + 'G');
                        break;
                    default:
                        if (z10 && c10 > 127) {
                            char[] cArr15 = this.f6225o;
                            int i51 = this.f5973g;
                            int i52 = i51 + 1;
                            this.f5973g = i52;
                            cArr15[i51] = '\\';
                            int i53 = i51 + 2;
                            this.f5973g = i53;
                            cArr15[i52] = 'u';
                            int i54 = i51 + 3;
                            this.f5973g = i54;
                            char[] cArr16 = JSONWriter.f5966n;
                            cArr15[i53] = cArr16[(c10 >>> '\f') & 15];
                            int i55 = i51 + 4;
                            this.f5973g = i55;
                            cArr15[i54] = cArr16[(c10 >>> '\b') & 15];
                            int i56 = i51 + 5;
                            this.f5973g = i56;
                            cArr15[i55] = cArr16[(c10 >>> 4) & 15];
                            this.f5973g = i51 + 6;
                            cArr15[i56] = cArr16[c10 & 15];
                            break;
                        } else {
                            char[] cArr17 = this.f6225o;
                            int i57 = this.f5973g;
                            this.f5973g = i57 + 1;
                            cArr17[i57] = c10;
                            break;
                        }
                        break;
                }
            } else {
                char[] cArr18 = this.f6225o;
                int i58 = this.f5973g;
                int i59 = i58 + 1;
                this.f5973g = i59;
                cArr18[i58] = '\\';
                this.f5973g = i58 + 2;
                cArr18[i59] = c10;
            }
            i9++;
        }
        if (z9) {
            char[] cArr19 = this.f6225o;
            int i60 = this.f5973g;
            this.f5973g = i60 + 1;
            cArr19[i60] = this.f5978l;
        }
    }

    public String toString() {
        return new String(this.f6225o, 0, this.f5973g);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: u1 */
    public void mo7038u1(char c10) {
        char[] cArr = this.f6225o;
        int length = cArr.length + 8;
        if (length - cArr.length > 0) {
            int length2 = cArr.length;
            int i9 = length2 + (length2 >> 1);
            if (i9 - length >= 0) {
                length = i9;
            }
            if (length - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6225o = Arrays.copyOf(cArr, length);
        }
        char[] cArr2 = this.f6225o;
        int i10 = this.f5973g;
        int i11 = i10 + 1;
        this.f5973g = i11;
        char c11 = this.f5978l;
        cArr2[i10] = c11;
        if (c10 == '\"' || c10 == '\'') {
            if (c10 == c11) {
                this.f5973g = i10 + 2;
                cArr2[i11] = '\\';
            }
            int i12 = this.f5973g;
            this.f5973g = i12 + 1;
            cArr2[i12] = c10;
        } else if (c10 != '\\') {
            switch (c10) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    int i13 = i10 + 2;
                    this.f5973g = i13;
                    cArr2[i11] = '\\';
                    int i14 = i10 + 3;
                    this.f5973g = i14;
                    cArr2[i13] = 'u';
                    int i15 = i10 + 4;
                    this.f5973g = i15;
                    cArr2[i14] = '0';
                    int i16 = i10 + 5;
                    this.f5973g = i16;
                    cArr2[i15] = '0';
                    int i17 = i10 + 6;
                    this.f5973g = i17;
                    cArr2[i16] = '0';
                    this.f5973g = i10 + 7;
                    cArr2[i17] = (char) (c10 + '0');
                    break;
                case '\b':
                    int i18 = i10 + 2;
                    this.f5973g = i18;
                    cArr2[i11] = '\\';
                    this.f5973g = i10 + 3;
                    cArr2[i18] = 'b';
                    break;
                case '\t':
                    int i19 = i10 + 2;
                    this.f5973g = i19;
                    cArr2[i11] = '\\';
                    this.f5973g = i10 + 3;
                    cArr2[i19] = 't';
                    break;
                case '\n':
                    int i20 = i10 + 2;
                    this.f5973g = i20;
                    cArr2[i11] = '\\';
                    this.f5973g = i10 + 3;
                    cArr2[i20] = 'n';
                    break;
                case 11:
                case 14:
                case 15:
                    int i21 = i10 + 2;
                    this.f5973g = i21;
                    cArr2[i11] = '\\';
                    int i22 = i10 + 3;
                    this.f5973g = i22;
                    cArr2[i21] = 'u';
                    int i23 = i10 + 4;
                    this.f5973g = i23;
                    cArr2[i22] = '0';
                    int i24 = i10 + 5;
                    this.f5973g = i24;
                    cArr2[i23] = '0';
                    int i25 = i10 + 6;
                    this.f5973g = i25;
                    cArr2[i24] = '0';
                    this.f5973g = i10 + 7;
                    cArr2[i25] = (char) (c10 + 'W');
                    break;
                case '\f':
                    int i26 = i10 + 2;
                    this.f5973g = i26;
                    cArr2[i11] = '\\';
                    this.f5973g = i10 + 3;
                    cArr2[i26] = 'f';
                    break;
                case '\r':
                    int i27 = i10 + 2;
                    this.f5973g = i27;
                    cArr2[i11] = '\\';
                    this.f5973g = i10 + 3;
                    cArr2[i27] = 'r';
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
                    int i28 = i10 + 2;
                    this.f5973g = i28;
                    cArr2[i11] = '\\';
                    int i29 = i10 + 3;
                    this.f5973g = i29;
                    cArr2[i28] = 'u';
                    int i30 = i10 + 4;
                    this.f5973g = i30;
                    cArr2[i29] = '0';
                    int i31 = i10 + 5;
                    this.f5973g = i31;
                    cArr2[i30] = '0';
                    int i32 = i10 + 6;
                    this.f5973g = i32;
                    cArr2[i31] = '1';
                    this.f5973g = i10 + 7;
                    cArr2[i32] = (char) (c10 + ' ');
                    break;
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                    int i33 = i10 + 2;
                    this.f5973g = i33;
                    cArr2[i11] = '\\';
                    int i34 = i10 + 3;
                    this.f5973g = i34;
                    cArr2[i33] = 'u';
                    int i35 = i10 + 4;
                    this.f5973g = i35;
                    cArr2[i34] = '0';
                    int i36 = i10 + 5;
                    this.f5973g = i36;
                    cArr2[i35] = '0';
                    int i37 = i10 + 6;
                    this.f5973g = i37;
                    cArr2[i36] = '1';
                    this.f5973g = i10 + 7;
                    cArr2[i37] = (char) (c10 + 'G');
                    break;
                default:
                    this.f5973g = i10 + 2;
                    cArr2[i11] = c10;
                    break;
            }
        } else {
            int i38 = i10 + 2;
            this.f5973g = i38;
            cArr2[i11] = '\\';
            this.f5973g = i10 + 3;
            cArr2[i38] = c10;
        }
        int i39 = this.f5973g;
        this.f5973g = i39 + 1;
        cArr2[i39] = c11;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: u2 */
    public void mo7039u2(int i9, int i10, int i11) {
        m7372z2(this.f5973g + 10);
        char[] cArr = this.f6225o;
        int i12 = this.f5973g;
        char c10 = this.f5978l;
        cArr[i12] = c10;
        cArr[i12 + 1] = (char) ((i9 / 10) + 48);
        cArr[i12 + 2] = (char) ((i9 % 10) + 48);
        cArr[i12 + 3] = ':';
        cArr[i12 + 4] = (char) ((i10 / 10) + 48);
        cArr[i12 + 5] = (char) ((i10 % 10) + 48);
        cArr[i12 + 6] = ':';
        cArr[i12 + 7] = (char) ((i11 / 10) + 48);
        cArr[i12 + 8] = (char) ((i11 % 10) + 48);
        cArr[i12 + 9] = c10;
        this.f5973g = i12 + 10;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: v1 */
    public void mo7042v1() {
        int i9 = this.f5973g;
        char[] cArr = this.f6225o;
        if (i9 == cArr.length) {
            int i10 = i9 + 1;
            int length = cArr.length;
            int i11 = length + (length >> 1);
            if (i11 - i10 >= 0) {
                i10 = i11;
            }
            if (i10 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6225o = Arrays.copyOf(cArr, i10);
        }
        char[] cArr2 = this.f6225o;
        int i12 = this.f5973g;
        this.f5973g = i12 + 1;
        cArr2[i12] = ':';
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: w1 */
    public void mo7045w1() {
        int i9 = this.f5973g;
        char[] cArr = this.f6225o;
        if (i9 == cArr.length) {
            int i10 = i9 + 1;
            int length = cArr.length;
            int i11 = length + (length >> 1);
            if (i11 - i10 >= 0) {
                i10 = i11;
            }
            if (i10 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6225o = Arrays.copyOf(cArr, i10);
        }
        char[] cArr2 = this.f6225o;
        int i12 = this.f5973g;
        this.f5973g = i12 + 1;
        cArr2[i12] = ',';
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: x1 */
    public void mo7048x1(int i9, int i10, int i11, int i12, int i13, int i14) {
        m7372z2(this.f5973g + 16);
        char[] cArr = this.f6225o;
        int i15 = this.f5973g;
        int i16 = i15 + 1;
        this.f5973g = i16;
        char c10 = this.f5978l;
        cArr[i15] = c10;
        int i17 = i15 + 2;
        this.f5973g = i17;
        cArr[i16] = (char) ((i9 / 1000) + 48);
        int i18 = i15 + 3;
        this.f5973g = i18;
        cArr[i17] = (char) (((i9 / 100) % 10) + 48);
        int i19 = i15 + 4;
        this.f5973g = i19;
        cArr[i18] = (char) (((i9 / 10) % 10) + 48);
        int i20 = i15 + 5;
        this.f5973g = i20;
        cArr[i19] = (char) ((i9 % 10) + 48);
        int i21 = i15 + 6;
        this.f5973g = i21;
        cArr[i20] = (char) ((i10 / 10) + 48);
        int i22 = i15 + 7;
        this.f5973g = i22;
        cArr[i21] = (char) ((i10 % 10) + 48);
        int i23 = i15 + 8;
        this.f5973g = i23;
        cArr[i22] = (char) ((i11 / 10) + 48);
        int i24 = i15 + 9;
        this.f5973g = i24;
        cArr[i23] = (char) ((i11 % 10) + 48);
        int i25 = i15 + 10;
        this.f5973g = i25;
        cArr[i24] = (char) ((i12 / 10) + 48);
        int i26 = i15 + 11;
        this.f5973g = i26;
        cArr[i25] = (char) ((i12 % 10) + 48);
        int i27 = i15 + 12;
        this.f5973g = i27;
        cArr[i26] = (char) ((i13 / 10) + 48);
        int i28 = i15 + 13;
        this.f5973g = i28;
        cArr[i27] = (char) ((i13 % 10) + 48);
        int i29 = i15 + 14;
        this.f5973g = i29;
        cArr[i28] = (char) ((i14 / 10) + 48);
        int i30 = i15 + 15;
        this.f5973g = i30;
        cArr[i29] = (char) ((i14 % 10) + 48);
        this.f5973g = i15 + 16;
        cArr[i30] = c10;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: x2 */
    public void mo7049x2(UUID uuid) {
        if (uuid == null) {
            mo6995g2();
            return;
        }
        long mostSignificantBits = uuid.getMostSignificantBits();
        long leastSignificantBits = uuid.getLeastSignificantBits();
        m7372z2(this.f5973g + 38);
        char[] cArr = this.f6225o;
        int i9 = this.f5973g;
        this.f5973g = i9 + 1;
        cArr[i9] = '\"';
        m7371A2(leastSignificantBits, cArr, i9 + 25, 12);
        m7371A2(leastSignificantBits >>> 48, this.f6225o, this.f5973g + 19, 4);
        m7371A2(mostSignificantBits, this.f6225o, this.f5973g + 14, 4);
        m7371A2(mostSignificantBits >>> 16, this.f6225o, this.f5973g + 9, 4);
        m7371A2(mostSignificantBits >>> 32, this.f6225o, this.f5973g, 8);
        char[] cArr2 = this.f6225o;
        int i10 = this.f5973g;
        cArr2[i10 + 23] = '-';
        cArr2[i10 + 18] = '-';
        cArr2[i10 + 13] = '-';
        cArr2[i10 + 8] = '-';
        this.f5973g = i10 + 37;
        cArr2[i10 + 36] = '\"';
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: y1 */
    public void mo7051y1(int i9, int i10, int i11, int i12, int i13, int i14) {
        m7372z2(this.f5973g + 21);
        char[] cArr = this.f6225o;
        int i15 = this.f5973g;
        int i16 = i15 + 1;
        this.f5973g = i16;
        char c10 = this.f5978l;
        cArr[i15] = c10;
        int i17 = i15 + 2;
        this.f5973g = i17;
        cArr[i16] = (char) ((i9 / 1000) + 48);
        int i18 = i15 + 3;
        this.f5973g = i18;
        cArr[i17] = (char) (((i9 / 100) % 10) + 48);
        int i19 = i15 + 4;
        this.f5973g = i19;
        cArr[i18] = (char) (((i9 / 10) % 10) + 48);
        int i20 = i15 + 5;
        this.f5973g = i20;
        cArr[i19] = (char) ((i9 % 10) + 48);
        int i21 = i15 + 6;
        this.f5973g = i21;
        cArr[i20] = '-';
        int i22 = i15 + 7;
        this.f5973g = i22;
        cArr[i21] = (char) ((i10 / 10) + 48);
        int i23 = i15 + 8;
        this.f5973g = i23;
        cArr[i22] = (char) ((i10 % 10) + 48);
        int i24 = i15 + 9;
        this.f5973g = i24;
        cArr[i23] = '-';
        int i25 = i15 + 10;
        this.f5973g = i25;
        cArr[i24] = (char) ((i11 / 10) + 48);
        int i26 = i15 + 11;
        this.f5973g = i26;
        cArr[i25] = (char) ((i11 % 10) + 48);
        int i27 = i15 + 12;
        this.f5973g = i27;
        cArr[i26] = ' ';
        int i28 = i15 + 13;
        this.f5973g = i28;
        cArr[i27] = (char) ((i12 / 10) + 48);
        int i29 = i15 + 14;
        this.f5973g = i29;
        cArr[i28] = (char) ((i12 % 10) + 48);
        int i30 = i15 + 15;
        this.f5973g = i30;
        cArr[i29] = ':';
        int i31 = i15 + 16;
        this.f5973g = i31;
        cArr[i30] = (char) ((i13 / 10) + 48);
        int i32 = i15 + 17;
        this.f5973g = i32;
        cArr[i31] = (char) ((i13 % 10) + 48);
        int i33 = i15 + 18;
        this.f5973g = i33;
        cArr[i32] = ':';
        int i34 = i15 + 19;
        this.f5973g = i34;
        cArr[i33] = (char) ((i14 / 10) + 48);
        int i35 = i15 + 20;
        this.f5973g = i35;
        cArr[i34] = (char) ((i14 % 10) + 48);
        this.f5973g = i15 + 21;
        cArr[i35] = c10;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: y2 */
    public void mo7052y2(ZonedDateTime zonedDateTime) {
        int length;
        if (zonedDateTime == null) {
            mo6995g2();
            return;
        }
        int year = zonedDateTime.getYear();
        int monthValue = zonedDateTime.getMonthValue();
        int dayOfMonth = zonedDateTime.getDayOfMonth();
        int hour = zonedDateTime.getHour();
        int minute = zonedDateTime.getMinute();
        int second = zonedDateTime.getSecond();
        int nano = zonedDateTime.getNano();
        String id = zonedDateTime.getZone().getId();
        if ("UTC".equals(id)) {
            id = "Z";
            length = 1;
        } else {
            length = id.length() + 2;
        }
        int iM7984l = C3755z.m7984l(year);
        int i9 = length + 17 + iM7984l;
        if (nano % C6006j.f18715a == 0) {
            nano = 0;
        } else if (nano % 100000000 == 0) {
            i9 += 2;
            nano /= 100000000;
        } else if (nano % 10000000 == 0) {
            i9 += 3;
            nano /= 10000000;
        } else if (nano % 1000000 == 0) {
            i9 += 4;
            nano /= 1000000;
        } else if (nano % 100000 == 0) {
            i9 += 5;
            nano /= 100000;
        } else if (nano % 10000 == 0) {
            i9 += 6;
            nano /= 10000;
        } else if (nano % 1000 == 0) {
            i9 += 7;
            nano /= 1000;
        } else if (nano % 100 == 0) {
            i9 += 8;
            nano /= 100;
        } else if (nano % 10 == 0) {
            i9 += 9;
            nano /= 10;
        } else {
            i9 += 10;
        }
        m7372z2(this.f5973g + i9);
        char[] cArr = this.f6225o;
        int i10 = this.f5973g;
        cArr[i10] = this.f5978l;
        Arrays.fill(cArr, i10 + 1, (i10 + i9) - 1, '0');
        C3755z.m7979g(year, this.f5973g + iM7984l + 1, this.f6225o);
        char[] cArr2 = this.f6225o;
        int i11 = this.f5973g;
        cArr2[i11 + iM7984l + 1] = '-';
        C3755z.m7979g(monthValue, i11 + iM7984l + 4, cArr2);
        char[] cArr3 = this.f6225o;
        int i12 = this.f5973g;
        cArr3[i12 + iM7984l + 4] = '-';
        C3755z.m7979g(dayOfMonth, i12 + iM7984l + 7, cArr3);
        char[] cArr4 = this.f6225o;
        int i13 = this.f5973g;
        cArr4[i13 + iM7984l + 7] = 'T';
        C3755z.m7979g(hour, i13 + iM7984l + 10, cArr4);
        char[] cArr5 = this.f6225o;
        int i14 = this.f5973g;
        cArr5[i14 + iM7984l + 10] = ':';
        C3755z.m7979g(minute, i14 + iM7984l + 13, cArr5);
        char[] cArr6 = this.f6225o;
        int i15 = this.f5973g;
        cArr6[i15 + iM7984l + 13] = ':';
        C3755z.m7979g(second, i15 + iM7984l + 16, cArr6);
        if (nano != 0) {
            char[] cArr7 = this.f6225o;
            cArr7[iM7984l + this.f5973g + 16] = '.';
            C3755z.m7979g(nano, ((r2 + i9) - 1) - length, cArr7);
        }
        if (length == 1) {
            this.f6225o[(this.f5973g + i9) - 2] = 'Z';
        } else {
            this.f6225o[((this.f5973g + i9) - length) - 1] = '[';
            id.getChars(0, id.length(), this.f6225o, (this.f5973g + i9) - length);
            this.f6225o[(this.f5973g + i9) - 2] = ']';
        }
        char[] cArr8 = this.f6225o;
        int i16 = this.f5973g;
        cArr8[(i16 + i9) - 1] = this.f5978l;
        this.f5973g = i16 + i9;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0011  */
    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: z1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo7054z1(int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, boolean z9) {
        int i17;
        if (i15 == 0) {
            i17 = 0;
        } else if (i15 >= 10) {
            i17 = i15 % 100 == 0 ? 2 : i15 % 10 == 0 ? 3 : 4;
        }
        int i18 = z9 ? i16 == 0 ? 1 : 6 : 0;
        int i19 = i16 / 3600;
        int i20 = i17 + 21 + i18;
        m7372z2(this.f5973g + i20);
        char[] cArr = this.f6225o;
        int i21 = this.f5973g;
        cArr[i21] = this.f5978l;
        cArr[i21 + 1] = (char) ((i9 / 1000) + 48);
        cArr[i21 + 2] = (char) (((i9 / 100) % 10) + 48);
        cArr[i21 + 3] = (char) (((i9 / 10) % 10) + 48);
        cArr[i21 + 4] = (char) ((i9 % 10) + 48);
        cArr[i21 + 5] = '-';
        cArr[i21 + 6] = (char) ((i10 / 10) + 48);
        cArr[i21 + 7] = (char) ((i10 % 10) + 48);
        cArr[i21 + 8] = '-';
        cArr[i21 + 9] = (char) ((i11 / 10) + 48);
        cArr[i21 + 10] = (char) ((i11 % 10) + 48);
        cArr[i21 + 11] = z9 ? 'T' : ' ';
        cArr[i21 + 12] = (char) ((i12 / 10) + 48);
        cArr[i21 + 13] = (char) ((i12 % 10) + 48);
        cArr[i21 + 14] = ':';
        cArr[i21 + 15] = (char) ((i13 / 10) + 48);
        cArr[i21 + 16] = (char) ((i13 % 10) + 48);
        cArr[i21 + 17] = ':';
        cArr[i21 + 18] = (char) ((i14 / 10) + 48);
        cArr[i21 + 19] = (char) ((i14 % 10) + 48);
        if (i17 > 0) {
            cArr[i21 + 20] = '.';
            Arrays.fill(cArr, i21 + 21, i21 + 20 + i17, '0');
            if (i15 < 10) {
                C3755z.m7979g(i15, this.f5973g + 20 + i17, this.f6225o);
            } else if (i15 % 100 == 0) {
                C3755z.m7979g(i15 / 100, this.f5973g + 20 + i17, this.f6225o);
            } else if (i15 % 10 == 0) {
                C3755z.m7979g(i15 / 10, this.f5973g + 20 + i17, this.f6225o);
            } else {
                C3755z.m7979g(i15, this.f5973g + 20 + i17, this.f6225o);
            }
        }
        if (z9) {
            if (i16 == 0) {
                this.f6225o[this.f5973g + 20 + i17] = 'Z';
            } else {
                int iAbs = Math.abs(i19);
                if (i19 >= 0) {
                    this.f6225o[this.f5973g + 20 + i17] = '+';
                } else {
                    this.f6225o[this.f5973g + 20 + i17] = '-';
                }
                char[] cArr2 = this.f6225o;
                int i22 = this.f5973g;
                cArr2[i22 + 20 + i17 + 1] = '0';
                C3755z.m7979g(iAbs, i22 + 20 + i17 + 3, cArr2);
                char[] cArr3 = this.f6225o;
                int i23 = this.f5973g;
                cArr3[i23 + 20 + i17 + 3] = ':';
                cArr3[i23 + 20 + i17 + 4] = '0';
                int i24 = (i16 - (i19 * 3600)) / 60;
                if (i24 < 0) {
                    i24 = -i24;
                }
                C3755z.m7979g(i24, i23 + 20 + i17 + i18, cArr3);
            }
        }
        char[] cArr4 = this.f6225o;
        int i25 = this.f5973g;
        cArr4[(i25 + i20) - 1] = this.f5978l;
        this.f5973g = i25 + i20;
    }

    /* renamed from: z2 */
    public void m7372z2(int i9) {
        char[] cArr = this.f6225o;
        if (i9 - cArr.length > 0) {
            int length = cArr.length;
            int i10 = length + (length >> 1);
            if (i10 - i9 >= 0) {
                i9 = i10;
            }
            if (i9 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6225o = Arrays.copyOf(cArr, i9);
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: E1 */
    public void mo6947E1(double d10) {
        boolean z9;
        if (!Double.isNaN(d10) && !Double.isInfinite(d10)) {
            if ((this.f5967a.f5991k & JSONWriter.Feature.WriteNonStringValueAsString.mask) != 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            int i9 = this.f5973g;
            int i10 = i9 + 24;
            if (z9) {
                i10 = i9 + 26;
            }
            m7372z2(i10);
            if (z9) {
                char[] cArr = this.f6225o;
                int i11 = this.f5973g;
                this.f5973g = i11 + 1;
                cArr[i11] = '\"';
            }
            int iM7878b = this.f5973g + C3729k0.m7878b(d10, this.f6225o, this.f5973g);
            this.f5973g = iM7878b;
            if (z9) {
                char[] cArr2 = this.f6225o;
                this.f5973g = iM7878b + 1;
                cArr2[iM7878b] = '\"';
                return;
            }
            return;
        }
        mo6995g2();
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: I1 */
    public void mo6955I1(float f10) {
        boolean z9;
        if (!Float.isNaN(f10) && !Float.isInfinite(f10)) {
            if ((this.f5967a.f5991k & JSONWriter.Feature.WriteNonStringValueAsString.mask) != 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            int i9 = this.f5973g;
            int i10 = i9 + 15;
            if (z9) {
                i10 = i9 + 17;
            }
            m7372z2(i10);
            if (z9) {
                char[] cArr = this.f6225o;
                int i11 = this.f5973g;
                this.f5973g = i11 + 1;
                cArr[i11] = '\"';
            }
            int iM7882b = this.f5973g + C3731l0.m7882b(f10, this.f6225o, this.f5973g);
            this.f5973g = iM7882b;
            if (z9) {
                char[] cArr2 = this.f6225o;
                this.f5973g = iM7882b + 1;
                cArr2[iM7882b] = '\"';
                return;
            }
            return;
        }
        mo6995g2();
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: T1 */
    public void mo6967T1(LocalDate localDate) {
        int year = localDate.getYear();
        int monthValue = localDate.getMonthValue();
        int dayOfMonth = localDate.getDayOfMonth();
        int iM7984l = C3755z.m7984l(year);
        int i9 = iM7984l + 8;
        m7372z2(this.f5973g + i9);
        char[] cArr = this.f6225o;
        int i10 = this.f5973g;
        cArr[i10] = this.f5978l;
        Arrays.fill(cArr, i10 + 1, (i10 + i9) - 1, '0');
        C3755z.m7979g(year, this.f5973g + iM7984l + 1, this.f6225o);
        char[] cArr2 = this.f6225o;
        int i11 = this.f5973g;
        cArr2[i11 + iM7984l + 1] = '-';
        C3755z.m7979g(monthValue, i11 + iM7984l + 4, cArr2);
        char[] cArr3 = this.f6225o;
        int i12 = this.f5973g;
        cArr3[i12 + iM7984l + 4] = '-';
        C3755z.m7979g(dayOfMonth, i12 + iM7984l + 7, cArr3);
        char[] cArr4 = this.f6225o;
        int i13 = this.f5973g;
        cArr4[(i13 + i9) - 1] = this.f5978l;
        this.f5973g = i13 + i9;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: U1 */
    public void mo6968U1(LocalDateTime localDateTime) {
        int i9;
        int year = localDateTime.getYear();
        int monthValue = localDateTime.getMonthValue();
        int dayOfMonth = localDateTime.getDayOfMonth();
        int hour = localDateTime.getHour();
        int minute = localDateTime.getMinute();
        int second = localDateTime.getSecond();
        int nano = localDateTime.getNano();
        int iM7984l = C3755z.m7984l(year);
        int i10 = iM7984l + 17;
        if (nano % C6006j.f18715a == 0) {
            nano = 0;
        } else {
            if (nano % 100000000 == 0) {
                i9 = iM7984l + 19;
                nano /= 100000000;
            } else if (nano % 10000000 == 0) {
                i9 = iM7984l + 20;
                nano /= 10000000;
            } else if (nano % 1000000 == 0) {
                i9 = iM7984l + 21;
                nano /= 1000000;
            } else if (nano % 100000 == 0) {
                i9 = iM7984l + 22;
                nano /= 100000;
            } else if (nano % 10000 == 0) {
                i10 = iM7984l + 23;
                nano /= 10000;
            } else if (nano % 1000 == 0) {
                i10 = iM7984l + 24;
                nano /= 1000;
            } else if (nano % 100 == 0) {
                i10 = iM7984l + 25;
                nano /= 100;
            } else if (nano % 10 == 0) {
                i10 = iM7984l + 26;
                nano /= 10;
            } else {
                i10 = iM7984l + 27;
            }
            i10 = i9;
        }
        m7372z2(this.f5973g + i10);
        char[] cArr = this.f6225o;
        int i11 = this.f5973g;
        cArr[i11] = this.f5978l;
        Arrays.fill(cArr, i11 + 1, (i11 + i10) - 1, '0');
        C3755z.m7979g(year, this.f5973g + iM7984l + 1, this.f6225o);
        char[] cArr2 = this.f6225o;
        int i12 = this.f5973g;
        cArr2[i12 + iM7984l + 1] = '-';
        C3755z.m7979g(monthValue, i12 + iM7984l + 4, cArr2);
        char[] cArr3 = this.f6225o;
        int i13 = this.f5973g;
        cArr3[i13 + iM7984l + 4] = '-';
        C3755z.m7979g(dayOfMonth, i13 + iM7984l + 7, cArr3);
        char[] cArr4 = this.f6225o;
        int i14 = this.f5973g;
        cArr4[i14 + iM7984l + 7] = ' ';
        C3755z.m7979g(hour, i14 + iM7984l + 10, cArr4);
        char[] cArr5 = this.f6225o;
        int i15 = this.f5973g;
        cArr5[i15 + iM7984l + 10] = ':';
        C3755z.m7979g(minute, i15 + iM7984l + 13, cArr5);
        char[] cArr6 = this.f6225o;
        int i16 = this.f5973g;
        cArr6[i16 + iM7984l + 13] = ':';
        C3755z.m7979g(second, i16 + iM7984l + 16, cArr6);
        if (nano != 0) {
            char[] cArr7 = this.f6225o;
            cArr7[iM7984l + this.f5973g + 16] = '.';
            C3755z.m7979g(nano, (r1 + i10) - 1, cArr7);
        }
        char[] cArr8 = this.f6225o;
        int i17 = this.f5973g;
        cArr8[(i17 + i10) - 1] = this.f5978l;
        this.f5973g = i17 + i10;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: V1 */
    public void mo6969V1(LocalTime localTime) {
        int i9;
        int i10;
        int hour = localTime.getHour();
        int minute = localTime.getMinute();
        int second = localTime.getSecond();
        int nano = localTime.getNano();
        if (nano % C6006j.f18715a == 0) {
            i10 = 10;
            i9 = 0;
        } else if (nano % 100000000 == 0) {
            i9 = nano / 100000000;
            i10 = 12;
        } else if (nano % 10000000 == 0) {
            i9 = nano / 10000000;
            i10 = 13;
        } else if (nano % 1000000 == 0) {
            i9 = nano / 1000000;
            i10 = 14;
        } else if (nano % 100000 == 0) {
            i9 = nano / 100000;
            i10 = 15;
        } else if (nano % 10000 == 0) {
            i9 = nano / 10000;
            i10 = 16;
        } else if (nano % 1000 == 0) {
            i9 = nano / 1000;
            i10 = 17;
        } else if (nano % 100 == 0) {
            i9 = nano / 100;
            i10 = 18;
        } else if (nano % 10 == 0) {
            i9 = nano / 10;
            i10 = 19;
        } else {
            i9 = nano;
            i10 = 20;
        }
        m7372z2(this.f5973g + i10);
        char[] cArr = this.f6225o;
        int i11 = this.f5973g;
        cArr[i11] = this.f5978l;
        Arrays.fill(cArr, i11 + 1, (i11 + i10) - 1, '0');
        C3755z.m7979g(hour, this.f5973g + 3, this.f6225o);
        char[] cArr2 = this.f6225o;
        int i12 = this.f5973g;
        cArr2[i12 + 3] = ':';
        C3755z.m7979g(minute, i12 + 6, cArr2);
        char[] cArr3 = this.f6225o;
        int i13 = this.f5973g;
        cArr3[i13 + 6] = ':';
        C3755z.m7979g(second, i13 + 9, cArr3);
        if (i9 != 0) {
            char[] cArr4 = this.f6225o;
            cArr4[this.f5973g + 9] = '.';
            C3755z.m7979g(i9, (r1 + i10) - 1, cArr4);
        }
        char[] cArr5 = this.f6225o;
        int i14 = this.f5973g;
        cArr5[(i14 + i10) - 1] = this.f5978l;
        this.f5973g = i14 + i10;
    }
}
