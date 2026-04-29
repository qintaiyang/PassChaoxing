package com.alibaba.fastjson2;

import com.alibaba.fastjson2.InterfaceC3351j;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C3729k0;
import com.alibaba.fastjson2.util.C3731l0;
import com.alibaba.fastjson2.util.C3755z;
import java.io.IOException;
import java.io.OutputStream;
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
import p179d1.InterfaceC5687r;
import p232i0.C6006j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.t2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3703t2 extends JSONWriter {

    /* renamed from: q */
    public static final byte[] f7062q = "{\"$ref\":".getBytes(StandardCharsets.US_ASCII);

    /* renamed from: o */
    public final int f7063o;

    /* renamed from: p */
    public byte[] f7064p;

    /* renamed from: A2 */
    public static void m7755A2(long j9, byte[] bArr, int i9, int i10) {
        int i11 = i10 + i9;
        do {
            i11--;
            bArr[i11] = (byte) JSONWriter.f5966n[((int) j9) & 15];
            j9 >>>= 4;
        } while (i11 > i9);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: n1 */
    public void mo7015n1(byte[] bArr) {
        m7756z2(this.f5973g + ((((bArr.length - 1) / 3) + 1) << 2) + 2);
        byte[] bArr2 = this.f7064p;
        int i9 = this.f5973g;
        this.f5973g = i9 + 1;
        bArr2[i9] = (byte) this.f5978l;
        int length = (bArr.length / 3) * 3;
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 2;
            int i12 = ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10] & 255) << 16);
            i10 += 3;
            int i13 = i12 | (bArr[i11] & 255);
            byte[] bArr3 = this.f7064p;
            int i14 = this.f5973g;
            int i15 = i14 + 1;
            this.f5973g = i15;
            char[] cArr = C3359l.f6173r;
            bArr3[i14] = (byte) cArr[(i13 >>> 18) & 63];
            int i16 = i14 + 2;
            this.f5973g = i16;
            bArr3[i15] = (byte) cArr[(i13 >>> 12) & 63];
            int i17 = i14 + 3;
            this.f5973g = i17;
            bArr3[i16] = (byte) cArr[(i13 >>> 6) & 63];
            this.f5973g = i14 + 4;
            bArr3[i17] = (byte) cArr[i13 & 63];
        }
        int length2 = bArr.length - length;
        if (length2 > 0) {
            int i18 = ((bArr[length] & 255) << 10) | (length2 == 2 ? (bArr[bArr.length - 1] & 255) << 2 : 0);
            byte[] bArr4 = this.f7064p;
            int i19 = this.f5973g;
            int i20 = i19 + 1;
            this.f5973g = i20;
            char[] cArr2 = C3359l.f6173r;
            bArr4[i19] = (byte) cArr2[i18 >> 12];
            int i21 = i19 + 2;
            this.f5973g = i21;
            bArr4[i20] = (byte) cArr2[(i18 >>> 6) & 63];
            int i22 = i19 + 3;
            this.f5973g = i22;
            bArr4[i21] = length2 == 2 ? (byte) cArr2[i18 & 63] : (byte) 61;
            this.f5973g = i19 + 4;
            bArr4[i22] = 61;
        }
        byte[] bArr5 = this.f7064p;
        int i23 = this.f5973g;
        this.f5973g = i23 + 1;
        bArr5[i23] = (byte) this.f5978l;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: w1 */
    public void mo7045w1() {
        this.f5971e = false;
        int i9 = this.f5973g;
        byte[] bArr = this.f7064p;
        if (i9 == bArr.length) {
            int i10 = i9 + 1;
            int length = bArr.length;
            int i11 = length + (length >> 1);
            if (i11 - i10 >= 0) {
                i10 = i11;
            }
            if (i10 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7064p = Arrays.copyOf(bArr, i10);
        }
        byte[] bArr2 = this.f7064p;
        int i12 = this.f5973g;
        this.f5973g = i12 + 1;
        bArr2[i12] = 44;
    }

    public C3703t2(JSONWriter.C3313a c3313a) {
        super(c3313a, StandardCharsets.UTF_8);
        int iIdentityHashCode = System.identityHashCode(Thread.currentThread()) & 3;
        this.f7063o = iIdentityHashCode;
        this.f7064p = C3359l.m7316b(iIdentityHashCode);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: A1 */
    public void mo6938A1(int i9, int i10, int i11) {
        m7756z2(this.f5973g + 12);
        byte[] bArr = this.f7064p;
        int i12 = this.f5973g;
        char c10 = this.f5978l;
        bArr[i12] = (byte) c10;
        bArr[i12 + 1] = (byte) ((i9 / 1000) + 48);
        bArr[i12 + 2] = (byte) (((i9 / 100) % 10) + 48);
        bArr[i12 + 3] = (byte) (((i9 / 10) % 10) + 48);
        bArr[i12 + 4] = (byte) ((i9 % 10) + 48);
        bArr[i12 + 5] = 45;
        bArr[i12 + 6] = (byte) ((i10 / 10) + 48);
        bArr[i12 + 7] = (byte) ((i10 % 10) + 48);
        bArr[i12 + 8] = 45;
        bArr[i12 + 9] = (byte) ((i11 / 10) + 48);
        bArr[i12 + 10] = (byte) ((i11 % 10) + 48);
        bArr[i12 + 11] = (byte) c10;
        this.f5973g = i12 + 12;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: B1 */
    public void mo6940B1(int i9, int i10, int i11) {
        m7756z2(this.f5973g + 10);
        byte[] bArr = this.f7064p;
        int i12 = this.f5973g;
        char c10 = this.f5978l;
        bArr[i12] = (byte) c10;
        bArr[i12 + 1] = (byte) ((i9 / 1000) + 48);
        bArr[i12 + 2] = (byte) (((i9 / 100) % 10) + 48);
        bArr[i12 + 3] = (byte) (((i9 / 10) % 10) + 48);
        bArr[i12 + 4] = (byte) ((i9 % 10) + 48);
        bArr[i12 + 5] = (byte) ((i10 / 10) + 48);
        bArr[i12 + 6] = (byte) ((i10 % 10) + 48);
        bArr[i12 + 7] = (byte) ((i11 / 10) + 48);
        bArr[i12 + 8] = (byte) ((i11 % 10) + 48);
        bArr[i12 + 9] = (byte) c10;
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
            m7756z2(this.f5973g + length);
            string.getBytes(0, length, this.f7064p, this.f5973g);
            this.f5973g += length;
            return;
        }
        int length2 = string.length();
        m7756z2(this.f5973g + length2 + 2);
        byte[] bArr = this.f7064p;
        int i9 = this.f5973g;
        int i10 = i9 + 1;
        this.f5973g = i10;
        bArr[i9] = 34;
        string.getBytes(0, length2, bArr, i10);
        int i11 = this.f5973g + length2;
        byte[] bArr2 = this.f7064p;
        this.f5973g = i11 + 1;
        bArr2[i11] = 34;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: D */
    public byte[] mo6943D(Charset charset) {
        return charset == StandardCharsets.UTF_8 ? Arrays.copyOf(this.f7064p, this.f5973g) : toString().getBytes(charset);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: K1 */
    public void mo6958K1(byte[] bArr) {
        if (bArr == null) {
            mo6995g2();
            return;
        }
        m7756z2(this.f5973g + (bArr.length * 2) + 3 + 2);
        int i9 = this.f5973g;
        int i10 = i9 + 1;
        this.f5973g = i10;
        bArr[i9] = InterfaceC3351j.a.f6137w0;
        this.f5973g = i9 + 2;
        bArr[i10] = 39;
        for (byte b2 : bArr) {
            int i11 = (b2 & 255) >> 4;
            int i12 = b2 & 15;
            int i13 = this.f5973g;
            int i14 = i13 + 1;
            this.f5973g = i14;
            int i15 = 55;
            bArr[i13] = (byte) (i11 + (i11 < 10 ? 48 : 55));
            this.f5973g = i13 + 2;
            if (i12 < 10) {
                i15 = 48;
            }
            bArr[i14] = (byte) (i12 + i15);
        }
        int i16 = this.f5973g;
        this.f5973g = i16 + 1;
        bArr[i16] = 39;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: O1 */
    public void mo6962O1(int i9) {
        byte b2;
        byte[] bArr;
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
        byte[] bArr2 = this.f7064p;
        if (i12 - bArr2.length > 0) {
            int length = bArr2.length;
            int i13 = length + (length >> 1);
            if (i13 - i12 >= 0) {
                i12 = i13;
            }
            if (i12 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7064p = Arrays.copyOf(bArr2, i12);
        }
        int i14 = this.f5973g + i11;
        if (i9 < 0) {
            i9 = -i9;
            b2 = 45;
        } else {
            b2 = 0;
        }
        while (i9 >= 65536) {
            int i15 = i9 / 100;
            int i16 = i9 - (((i15 << 6) + (i15 << 5)) + (i15 << 2));
            byte[] bArr3 = this.f7064p;
            bArr3[i14 - 1] = C3755z.f7251c[i16];
            i14 -= 2;
            bArr3[i14] = C3755z.f7250b[i16];
            i9 = i15;
        }
        while (true) {
            int i17 = (52429 * i9) >>> 19;
            bArr = this.f7064p;
            int i18 = i14 - 1;
            bArr[i18] = C3755z.f7249a[i9 - ((i17 << 3) + (i17 << 1))];
            if (i17 == 0) {
                break;
            }
            i9 = i17;
            i14 = i18;
        }
        if (b2 != 0) {
            bArr[i14 - 2] = b2;
        }
        this.f5973g += i11;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: Q1 */
    public void mo6964Q1(long j9) {
        byte[] bArr;
        long j10 = j9;
        long j11 = this.f5967a.f5991k;
        byte b2 = 0;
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
        byte[] bArr2 = this.f7064p;
        if (i10 - bArr2.length > 0) {
            int length = bArr2.length;
            int i11 = length + (length >> 1);
            if (i11 - i10 >= 0) {
                i10 = i11;
            }
            if (i10 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7064p = Arrays.copyOf(bArr2, i10);
        }
        if (z9) {
            byte[] bArr3 = this.f7064p;
            int i12 = this.f5973g;
            this.f5973g = i12 + 1;
            bArr3[i12] = 34;
        }
        int i13 = this.f5973g + i9;
        if (j10 < 0) {
            j10 = -j10;
            b2 = 45;
        }
        while (j10 > 2147483647L) {
            long j13 = j10 / 100;
            int i14 = (int) (j10 - (((j13 << 6) + (j13 << 5)) + (j13 << 2)));
            byte[] bArr4 = this.f7064p;
            bArr4[i13 - 1] = C3755z.f7251c[i14];
            i13 -= 2;
            bArr4[i13] = C3755z.f7250b[i14];
            j10 = j13;
        }
        int i15 = (int) j10;
        while (i15 >= 65536) {
            int i16 = i15 / 100;
            int i17 = i15 - (((i16 << 6) + (i16 << 5)) + (i16 << 2));
            byte[] bArr5 = this.f7064p;
            bArr5[i13 - 1] = C3755z.f7251c[i17];
            i13 -= 2;
            bArr5[i13] = C3755z.f7250b[i17];
            i15 = i16;
        }
        while (true) {
            int i18 = (52429 * i15) >>> 19;
            bArr = this.f7064p;
            int i19 = i13 - 1;
            bArr[i19] = C3755z.f7249a[i15 - ((i18 << 3) + (i18 << 1))];
            if (i18 == 0) {
                break;
            }
            i15 = i18;
            i13 = i19;
        }
        if (b2 != 0) {
            bArr[i13 - 2] = b2;
        }
        int i20 = this.f5973g + i9;
        this.f5973g = i20;
        if (z9) {
            this.f5973g = i20 + 1;
            bArr[i20] = 34;
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: b2 */
    public void mo6982b2(byte[] bArr) {
        int length = this.f5973g + bArr.length + (!this.f5971e ? 1 : 0);
        byte[] bArr2 = this.f7064p;
        if (length - bArr2.length > 0) {
            int length2 = bArr2.length;
            int i9 = length2 + (length2 >> 1);
            if (i9 - length >= 0) {
                length = i9;
            }
            if (length - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7064p = Arrays.copyOf(bArr2, length);
        }
        if (this.f5971e) {
            this.f5971e = false;
        } else {
            byte[] bArr3 = this.f7064p;
            int i10 = this.f5973g;
            this.f5973g = i10 + 1;
            bArr3[i10] = 44;
        }
        System.arraycopy(bArr, 0, this.f7064p, this.f5973g, bArr.length);
        this.f5973g += bArr.length;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: c2 */
    public void mo6985c2(byte[] bArr, int i9, int i10) {
        int i11 = this.f5973g + i10 + (!this.f5971e ? 1 : 0);
        byte[] bArr2 = this.f7064p;
        if (i11 - bArr2.length > 0) {
            int length = bArr2.length;
            int i12 = length + (length >> 1);
            if (i12 - i11 >= 0) {
                i11 = i12;
            }
            if (i11 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7064p = Arrays.copyOf(bArr2, i11);
        }
        if (this.f5971e) {
            this.f5971e = false;
        } else {
            byte[] bArr3 = this.f7064p;
            int i13 = this.f5973g;
            this.f5973g = i13 + 1;
            bArr3[i13] = 44;
        }
        System.arraycopy(bArr, i9, this.f7064p, this.f5973g, i10);
        this.f5973g += i10;
    }

    @Override // com.alibaba.fastjson2.JSONWriter, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C3359l.m7336v(this.f7063o, this.f7064p);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: d1 */
    public void mo6986d1() {
        this.f5972f++;
        int i9 = this.f5973g;
        byte[] bArr = this.f7064p;
        if (i9 == bArr.length) {
            int i10 = i9 + 1;
            int length = bArr.length;
            int i11 = length + (length >> 1);
            if (i11 - i10 >= 0) {
                i10 = i11;
            }
            if (i10 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7064p = Arrays.copyOf(bArr, i10);
        }
        byte[] bArr2 = this.f7064p;
        int i12 = this.f5973g;
        this.f5973g = i12 + 1;
        bArr2[i12] = 91;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: e2 */
    public void mo6989e2(char[] cArr) {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: f2 */
    public void mo6992f2(char[] cArr, int i9, int i10) {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: g1 */
    public void mo6994g1() {
        this.f5972f++;
        this.f5971e = true;
        int i9 = this.f5973g;
        byte[] bArr = this.f7064p;
        if (i9 == bArr.length) {
            int i10 = i9 + 1;
            int length = bArr.length;
            int i11 = length + (length >> 1);
            if (i11 - i10 >= 0) {
                i10 = i11;
            }
            if (i10 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7064p = Arrays.copyOf(bArr, i10);
        }
        byte[] bArr2 = this.f7064p;
        int i12 = this.f5973g;
        this.f5973g = i12 + 1;
        bArr2[i12] = InterfaceC3351j.a.f6143z0;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: h */
    public void mo6996h() {
        this.f5972f--;
        int i9 = this.f5973g;
        byte[] bArr = this.f7064p;
        if (i9 == bArr.length) {
            int i10 = i9 + 1;
            int length = bArr.length;
            int i11 = length + (length >> 1);
            if (i11 - i10 >= 0) {
                i10 = i11;
            }
            if (i10 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7064p = Arrays.copyOf(bArr, i10);
        }
        byte[] bArr2 = this.f7064p;
        int i12 = this.f5973g;
        this.f5973g = i12 + 1;
        bArr2[i12] = 93;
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
        byte[] bArr = this.f7064p;
        if (i9 == bArr.length) {
            int i10 = i9 + 1;
            int length = bArr.length;
            int i11 = length + (length >> 1);
            if (i11 - i10 >= 0) {
                i10 = i11;
            }
            if (i10 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7064p = Arrays.copyOf(bArr, i10);
        }
        byte[] bArr2 = this.f7064p;
        int i12 = this.f5973g;
        this.f5973g = i12 + 1;
        bArr2[i12] = InterfaceC3351j.a.f6143z0;
        boolean z9 = true;
        for (Map.Entry<String, Object> entry : jSONObject.entrySet()) {
            if (!z9) {
                int i13 = this.f5973g;
                byte[] bArr3 = this.f7064p;
                if (i13 == bArr3.length) {
                    int i14 = i13 + 1;
                    int length2 = bArr3.length;
                    int i15 = length2 + (length2 >> 1);
                    if (i15 - i14 >= 0) {
                        i14 = i15;
                    }
                    if (i14 - this.f5979m > 0) {
                        throw new OutOfMemoryError();
                    }
                    this.f7064p = Arrays.copyOf(bArr3, i14);
                }
                byte[] bArr4 = this.f7064p;
                int i16 = this.f5973g;
                this.f5973g = i16 + 1;
                bArr4[i16] = 44;
            }
            Object value = entry.getValue();
            if (value != null || (this.f5967a.f5991k & JSONWriter.Feature.WriteMapNullValue.mask) != 0) {
                mo7023p2(entry.getKey());
                int i17 = this.f5973g;
                byte[] bArr5 = this.f7064p;
                if (i17 == bArr5.length) {
                    int i18 = i17 + 1;
                    int length3 = bArr5.length;
                    int i19 = length3 + (length3 >> 1);
                    if (i19 - i18 >= 0) {
                        i18 = i19;
                    }
                    if (i18 - this.f5979m > 0) {
                        throw new OutOfMemoryError();
                    }
                    this.f7064p = Arrays.copyOf(bArr5, i18);
                }
                byte[] bArr6 = this.f7064p;
                int i20 = this.f5973g;
                this.f5973g = i20 + 1;
                bArr6[i20] = 58;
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
        byte[] bArr7 = this.f7064p;
        if (i21 == bArr7.length) {
            int i22 = i21 + 1;
            int length4 = bArr7.length;
            int i23 = length4 + (length4 >> 1);
            if (i23 - i22 >= 0) {
                i22 = i23;
            }
            if (i22 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7064p = Arrays.copyOf(bArr7, i22);
        }
        byte[] bArr8 = this.f7064p;
        int i24 = this.f5973g;
        this.f5973g = i24 + 1;
        bArr8[i24] = InterfaceC3351j.a.f6065B0;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: i */
    public void mo6999i() {
        this.f5972f--;
        int i9 = this.f5973g;
        byte[] bArr = this.f7064p;
        if (i9 == bArr.length) {
            int i10 = i9 + 1;
            int length = bArr.length;
            int i11 = length + (length >> 1);
            if (i11 - i10 >= 0) {
                i10 = i11;
            }
            if (i10 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7064p = Arrays.copyOf(bArr, i10);
        }
        byte[] bArr2 = this.f7064p;
        int i12 = this.f5973g;
        this.f5973g = i12 + 1;
        bArr2[i12] = InterfaceC3351j.a.f6065B0;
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
        byte[] bArr = this.f7064p;
        if (i9 == bArr.length) {
            int i10 = i9 + 1;
            int length = bArr.length;
            int i11 = length + (length >> 1);
            if (i11 - i10 >= 0) {
                i10 = i11;
            }
            if (i10 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7064p = Arrays.copyOf(bArr, i10);
        }
        byte[] bArr2 = this.f7064p;
        int i12 = this.f5973g;
        this.f5973g = i12 + 1;
        bArr2[i12] = 91;
        int size = list.size();
        boolean z9 = true;
        int i13 = 0;
        while (i13 < size) {
            if (!z9) {
                int i14 = this.f5973g;
                byte[] bArr3 = this.f7064p;
                if (i14 == bArr3.length) {
                    int i15 = i14 + 1;
                    int length2 = bArr3.length;
                    int i16 = length2 + (length2 >> 1);
                    if (i16 - i15 >= 0) {
                        i15 = i16;
                    }
                    if (i15 - this.f5979m > 0) {
                        throw new OutOfMemoryError();
                    }
                    this.f7064p = Arrays.copyOf(bArr3, i15);
                }
                byte[] bArr4 = this.f7064p;
                int i17 = this.f5973g;
                this.f5973g = i17 + 1;
                bArr4[i17] = 44;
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
        byte[] bArr5 = this.f7064p;
        if (i18 == bArr5.length) {
            int i19 = i18 + 1;
            int length3 = bArr5.length;
            int i20 = length3 + (length3 >> 1);
            if (i20 - i19 >= 0) {
                i19 = i20;
            }
            if (i19 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7064p = Arrays.copyOf(bArr5, i19);
        }
        byte[] bArr6 = this.f7064p;
        int i21 = this.f5973g;
        this.f5973g = i21 + 1;
        bArr6[i21] = 93;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: j */
    public int mo7003j(OutputStream outputStream) throws IOException {
        int i9 = this.f5973g;
        outputStream.write(this.f7064p, 0, i9);
        this.f5973g = 0;
        return i9;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: j2 */
    public void mo7005j2(char c10) {
        if (c10 < 0 || c10 > 128) {
            throw new JSONException("not support " + c10);
        }
        int i9 = this.f5973g;
        byte[] bArr = this.f7064p;
        if (i9 == bArr.length) {
            int i10 = i9 + 1;
            int length = bArr.length;
            int i11 = length + (length >> 1);
            if (i11 - i10 >= 0) {
                i10 = i11;
            }
            if (i10 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7064p = Arrays.copyOf(bArr, i10);
        }
        byte[] bArr2 = this.f7064p;
        int i12 = this.f5973g;
        this.f5973g = i12 + 1;
        bArr2[i12] = (byte) c10;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: k1 */
    public void mo7006k1(char c10) {
        int i9 = this.f5973g;
        byte[] bArr = this.f7064p;
        if (i9 == bArr.length) {
            int i10 = i9 + 1;
            int length = bArr.length;
            int i11 = length + (length >> 1);
            if (i11 - i10 >= 0) {
                i10 = i11;
            }
            if (i10 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7064p = Arrays.copyOf(bArr, i10);
        }
        byte[] bArr2 = this.f7064p;
        int i12 = this.f5973g;
        this.f5973g = i12 + 1;
        bArr2[i12] = (byte) c10;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: l2 */
    public void mo7010l2(byte[] bArr) {
        int length = this.f5973g + bArr.length;
        byte[] bArr2 = this.f7064p;
        if (length - bArr2.length > 0) {
            int length2 = bArr2.length;
            int i9 = length2 + (length2 >> 1);
            if (i9 - length >= 0) {
                length = i9;
            }
            if (length - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7064p = Arrays.copyOf(bArr2, length);
        }
        System.arraycopy(bArr, 0, this.f7064p, this.f5973g, bArr.length);
        this.f5973g += bArr.length;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: n2 */
    public void mo7016n2(String str) {
        this.f5977k = str;
        mo7010l2(f7062q);
        mo7023p2(str);
        int i9 = this.f5973g;
        byte[] bArr = this.f7064p;
        if (i9 == bArr.length) {
            int length = bArr.length;
            int i10 = length + (length >> 1);
            if (i10 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7064p = Arrays.copyOf(bArr, i10);
        }
        byte[] bArr2 = this.f7064p;
        int i11 = this.f5973g;
        this.f5973g = i11 + 1;
        bArr2[i11] = InterfaceC3351j.a.f6065B0;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: p */
    public int mo7020p(OutputStream outputStream, Charset charset) throws IOException {
        if (charset != null && charset != StandardCharsets.UTF_8) {
            throw new JSONException("UnsupportedOperation");
        }
        int i9 = this.f5973g;
        outputStream.write(this.f7064p, 0, i9);
        this.f5973g = 0;
        return i9;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: p1 */
    public void mo7022p1(BigInteger bigInteger, long j9) {
        if (bigInteger == null) {
            m6998h2();
            return;
        }
        String string = bigInteger.toString(10);
        if (((j9 | this.f5967a.f5991k) & JSONWriter.Feature.BrowserCompatible.mask) != 0 && (bigInteger.compareTo(C3359l.f6171p) < 0 || bigInteger.compareTo(C3359l.f6172q) > 0)) {
            mo7023p2(string);
            return;
        }
        int length = string.length();
        int i9 = this.f5973g + length;
        byte[] bArr = this.f7064p;
        if (i9 - bArr.length > 0) {
            int length2 = bArr.length;
            int i10 = length2 + (length2 >> 1);
            if (i10 - i9 >= 0) {
                i9 = i10;
            }
            if (i9 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7064p = Arrays.copyOf(bArr, i9);
        }
        string.getBytes(0, length, this.f7064p, this.f5973g);
        this.f5973g += length;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03c1  */
    /* JADX WARN: Type inference failed for: r3v13, types: [char, int] */
    /* JADX WARN: Type inference failed for: r3v21, types: [int] */
    /* JADX WARN: Type inference failed for: r3v29, types: [int] */
    /* JADX WARN: Type inference failed for: r3v30 */
    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: p2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo7023p2(String str) {
        char c10;
        char c11;
        if (str == null) {
            if (m7028r0(JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullStringAsEmpty.mask)) {
                mo7023p2("");
                return;
            } else {
                mo6995g2();
                return;
            }
        }
        char[] charArray = str.toCharArray();
        int i9 = 0;
        boolean z9 = (this.f5967a.f5991k & JSONWriter.Feature.EscapeNoneAscii.mask) != 0;
        int length = this.f5973g + (charArray.length * 3) + 2;
        if (z9) {
            length += charArray.length * 3;
        }
        byte[] bArr = this.f7064p;
        if (length - bArr.length > 0) {
            int length2 = bArr.length;
            int i10 = length2 + (length2 >> 1);
            if (i10 - length >= 0) {
                length = i10;
            }
            if (length - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7064p = Arrays.copyOf(bArr, length);
        }
        byte[] bArr2 = this.f7064p;
        int i11 = this.f5973g;
        this.f5973g = i11 + 1;
        bArr2[i11] = (byte) this.f5978l;
        while (true) {
            int i12 = i9 + 8;
            if (i12 > charArray.length) {
                break;
            }
            char c12 = charArray[i9];
            char c13 = charArray[i9 + 1];
            char c14 = charArray[i9 + 2];
            char c15 = charArray[i9 + 3];
            char c16 = charArray[i9 + 4];
            char c17 = charArray[i9 + 5];
            char c18 = charArray[i9 + 6];
            char c19 = charArray[i9 + 7];
            char c20 = this.f5978l;
            if (c12 == c20 || c13 == c20 || c14 == c20 || c15 == c20 || c16 == c20 || c17 == c20 || c18 == c20 || c19 == c20 || c12 == '\\' || c13 == '\\' || c14 == '\\' || c15 == '\\' || c16 == '\\' || c17 == '\\' || c18 == '\\' || c19 == '\\' || c12 < ' ' || c13 < ' ' || c14 < ' ' || c15 < ' ' || c16 < ' ' || c17 < ' ' || c18 < ' ' || c19 < ' ' || c12 > 127 || c13 > 127 || c14 > 127 || c15 > 127 || c16 > 127 || c17 > 127 || c18 > 127 || c19 > 127) {
                break;
            }
            byte[] bArr3 = this.f7064p;
            int i13 = this.f5973g;
            bArr3[i13] = (byte) c12;
            bArr3[i13 + 1] = (byte) c13;
            bArr3[i13 + 2] = (byte) c14;
            bArr3[i13 + 3] = (byte) c15;
            bArr3[i13 + 4] = (byte) c16;
            bArr3[i13 + 5] = (byte) c17;
            bArr3[i13 + 6] = (byte) c18;
            bArr3[i13 + 7] = (byte) c19;
            this.f5973g = i13 + 8;
            i9 = i12;
        }
        while (true) {
            int i14 = i9 + 4;
            if (i14 > charArray.length) {
                break;
            }
            char c21 = charArray[i9];
            char c22 = charArray[i9 + 1];
            char c23 = charArray[i9 + 2];
            char c24 = charArray[i9 + 3];
            char c25 = this.f5978l;
            if (c21 == c25 || c22 == c25 || c23 == c25 || c24 == c25 || c21 == '\\' || c22 == '\\' || c23 == '\\' || c24 == '\\' || c21 < ' ' || c22 < ' ' || c23 < ' ' || c24 < ' ' || c21 > 127 || c22 > 127 || c23 > 127 || c24 > 127) {
                break;
            }
            byte[] bArr4 = this.f7064p;
            int i15 = this.f5973g;
            bArr4[i15] = (byte) c21;
            bArr4[i15 + 1] = (byte) c22;
            bArr4[i15 + 2] = (byte) c23;
            bArr4[i15 + 3] = (byte) c24;
            this.f5973g = i15 + 4;
            i9 = i14;
        }
        int i16 = i9 + 2;
        if (i16 <= charArray.length) {
            char c26 = charArray[i9];
            char c27 = charArray[i9 + 1];
            char c28 = this.f5978l;
            if (c26 != c28 && c27 != c28 && c26 != '\\' && c27 != '\\' && c26 >= ' ' && c27 >= ' ' && c26 <= 127 && c27 <= 127) {
                byte[] bArr5 = this.f7064p;
                int i17 = this.f5973g;
                bArr5[i17] = (byte) c26;
                bArr5[i17 + 1] = (byte) c27;
                this.f5973g = i17 + 2;
                i9 = i16;
            }
        }
        if (i9 + 1 == charArray.length && (c10 = charArray[i9]) != (c11 = this.f5978l) && c10 != '\\' && c10 >= ' ' && c10 <= 127) {
            byte[] bArr6 = this.f7064p;
            int i18 = this.f5973g;
            int i19 = i18 + 1;
            this.f5973g = i19;
            bArr6[i18] = (byte) c10;
            this.f5973g = i18 + 2;
            bArr6[i19] = (byte) c11;
            return;
        }
        while (i9 < charArray.length) {
            char c29 = charArray[i9];
            if (c29 < 0 || c29 > 127) {
                if (z9) {
                    byte[] bArr7 = this.f7064p;
                    int i20 = this.f5973g;
                    int i21 = i20 + 1;
                    this.f5973g = i21;
                    bArr7[i20] = 92;
                    int i22 = i20 + 2;
                    this.f5973g = i22;
                    bArr7[i21] = 117;
                    int i23 = i20 + 3;
                    this.f5973g = i23;
                    char[] cArr = JSONWriter.f5966n;
                    bArr7[i22] = (byte) cArr[(c29 >>> 12) & 15];
                    int i24 = i20 + 4;
                    this.f5973g = i24;
                    bArr7[i23] = (byte) cArr[(c29 >>> 8) & 15];
                    int i25 = i20 + 5;
                    this.f5973g = i25;
                    bArr7[i24] = (byte) cArr[(c29 >>> 4) & 15];
                    this.f5973g = i20 + 6;
                    bArr7[i25] = (byte) cArr[c29 & 15];
                } else if (c29 < 55296 || c29 >= 57344) {
                    if (c29 > 2047) {
                        byte[] bArr8 = this.f7064p;
                        int i26 = this.f5973g;
                        int i27 = i26 + 1;
                        this.f5973g = i27;
                        bArr8[i26] = (byte) (((c29 >> 12) & 15) | 224);
                        int i28 = i26 + 2;
                        this.f5973g = i28;
                        bArr8[i27] = (byte) ((63 & (c29 >> 6)) | 128);
                        this.f5973g = i26 + 3;
                        bArr8[i28] = (byte) ((c29 & 63) | 128);
                    } else {
                        byte[] bArr9 = this.f7064p;
                        int i29 = this.f5973g;
                        int i30 = i29 + 1;
                        this.f5973g = i30;
                        bArr9[i29] = (byte) (((c29 >> 6) & 31) | InterfaceC5687r.f17574p1);
                        this.f5973g = i29 + 2;
                        bArr9[i30] = (byte) ((c29 & 63) | 128);
                    }
                } else if (c29 >= 55296 && c29 < 56320) {
                    if (charArray.length - i9 < 2) {
                        c29 = -1;
                    } else {
                        char c30 = charArray[i9 + 1];
                        if (c30 < 56320 || c30 >= 57344) {
                            byte[] bArr10 = this.f7064p;
                            int i31 = this.f5973g;
                            this.f5973g = i31 + 1;
                            bArr10[i31] = InterfaceC3351j.a.f6103f0;
                        } else {
                            c29 = ((c29 << 10) + c30) - 56613888;
                        }
                    }
                    if (c29 >= 0) {
                    }
                } else if (c29 >= 56320 && c29 < 57344) {
                    byte[] bArr11 = this.f7064p;
                    int i32 = this.f5973g;
                    this.f5973g = i32 + 1;
                    bArr11[i32] = InterfaceC3351j.a.f6103f0;
                } else if (c29 >= 0) {
                    byte[] bArr12 = this.f7064p;
                    int i33 = this.f5973g;
                    this.f5973g = i33 + 1;
                    bArr12[i33] = InterfaceC3351j.a.f6103f0;
                } else {
                    byte[] bArr13 = this.f7064p;
                    int i34 = this.f5973g;
                    int i35 = i34 + 1;
                    this.f5973g = i35;
                    bArr13[i34] = (byte) ((c29 >> 18) | 240);
                    int i36 = i34 + 2;
                    this.f5973g = i36;
                    bArr13[i35] = (byte) (((c29 >> 12) & 63) | 128);
                    int i37 = i34 + 3;
                    this.f5973g = i37;
                    bArr13[i36] = (byte) ((63 & (c29 >> 6)) | 128);
                    this.f5973g = i34 + 4;
                    bArr13[i37] = (byte) ((c29 & 63) | 128);
                    i9++;
                }
            } else if (c29 != 92) {
                switch (c29) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        byte[] bArr14 = this.f7064p;
                        int i38 = this.f5973g;
                        int i39 = i38 + 1;
                        this.f5973g = i39;
                        bArr14[i38] = 92;
                        int i40 = i38 + 2;
                        this.f5973g = i40;
                        bArr14[i39] = 117;
                        int i41 = i38 + 3;
                        this.f5973g = i41;
                        bArr14[i40] = InterfaceC3351j.a.f6099d0;
                        int i42 = i38 + 4;
                        this.f5973g = i42;
                        bArr14[i41] = InterfaceC3351j.a.f6099d0;
                        int i43 = i38 + 5;
                        this.f5973g = i43;
                        bArr14[i42] = InterfaceC3351j.a.f6099d0;
                        this.f5973g = i38 + 6;
                        bArr14[i43] = (byte) (c29 + 48);
                        break;
                    case 8:
                        byte[] bArr15 = this.f7064p;
                        int i44 = this.f5973g;
                        int i45 = i44 + 1;
                        this.f5973g = i45;
                        bArr15[i44] = 92;
                        this.f5973g = i44 + 2;
                        bArr15[i45] = 98;
                        break;
                    case 9:
                        byte[] bArr16 = this.f7064p;
                        int i46 = this.f5973g;
                        int i47 = i46 + 1;
                        this.f5973g = i47;
                        bArr16[i46] = 92;
                        this.f5973g = i46 + 2;
                        bArr16[i47] = 116;
                        break;
                    case 10:
                        byte[] bArr17 = this.f7064p;
                        int i48 = this.f5973g;
                        int i49 = i48 + 1;
                        this.f5973g = i49;
                        bArr17[i48] = 92;
                        this.f5973g = i48 + 2;
                        bArr17[i49] = 110;
                        break;
                    case 11:
                    case 14:
                    case 15:
                        byte[] bArr18 = this.f7064p;
                        int i50 = this.f5973g;
                        int i51 = i50 + 1;
                        this.f5973g = i51;
                        bArr18[i50] = 92;
                        int i52 = i50 + 2;
                        this.f5973g = i52;
                        bArr18[i51] = 117;
                        int i53 = i50 + 3;
                        this.f5973g = i53;
                        bArr18[i52] = InterfaceC3351j.a.f6099d0;
                        int i54 = i50 + 4;
                        this.f5973g = i54;
                        bArr18[i53] = InterfaceC3351j.a.f6099d0;
                        int i55 = i50 + 5;
                        this.f5973g = i55;
                        bArr18[i54] = InterfaceC3351j.a.f6099d0;
                        this.f5973g = i50 + 6;
                        bArr18[i55] = (byte) (c29 + 87);
                        break;
                    case 12:
                        byte[] bArr19 = this.f7064p;
                        int i56 = this.f5973g;
                        int i57 = i56 + 1;
                        this.f5973g = i57;
                        bArr19[i56] = 92;
                        this.f5973g = i56 + 2;
                        bArr19[i57] = 102;
                        break;
                    case 13:
                        byte[] bArr20 = this.f7064p;
                        int i58 = this.f5973g;
                        int i59 = i58 + 1;
                        this.f5973g = i59;
                        bArr20[i58] = 92;
                        this.f5973g = i58 + 2;
                        bArr20[i59] = 114;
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
                        byte[] bArr21 = this.f7064p;
                        int i60 = this.f5973g;
                        int i61 = i60 + 1;
                        this.f5973g = i61;
                        bArr21[i60] = 92;
                        int i62 = i60 + 2;
                        this.f5973g = i62;
                        bArr21[i61] = 117;
                        int i63 = i60 + 3;
                        this.f5973g = i63;
                        bArr21[i62] = InterfaceC3351j.a.f6099d0;
                        int i64 = i60 + 4;
                        this.f5973g = i64;
                        bArr21[i63] = InterfaceC3351j.a.f6099d0;
                        int i65 = i60 + 5;
                        this.f5973g = i65;
                        bArr21[i64] = 49;
                        this.f5973g = i60 + 6;
                        bArr21[i65] = (byte) (c29 + 32);
                        break;
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                        byte[] bArr22 = this.f7064p;
                        int i66 = this.f5973g;
                        int i67 = i66 + 1;
                        this.f5973g = i67;
                        bArr22[i66] = 92;
                        int i68 = i66 + 2;
                        this.f5973g = i68;
                        bArr22[i67] = 117;
                        int i69 = i66 + 3;
                        this.f5973g = i69;
                        bArr22[i68] = InterfaceC3351j.a.f6099d0;
                        int i70 = i66 + 4;
                        this.f5973g = i70;
                        bArr22[i69] = InterfaceC3351j.a.f6099d0;
                        int i71 = i66 + 5;
                        this.f5973g = i71;
                        bArr22[i70] = 49;
                        this.f5973g = i66 + 6;
                        bArr22[i71] = (byte) (c29 + 71);
                        break;
                    default:
                        char c31 = this.f5978l;
                        if (c29 != c31) {
                            byte[] bArr23 = this.f7064p;
                            int i72 = this.f5973g;
                            this.f5973g = i72 + 1;
                            bArr23[i72] = (byte) c29;
                            break;
                        } else {
                            byte[] bArr24 = this.f7064p;
                            int i73 = this.f5973g;
                            int i74 = i73 + 1;
                            this.f5973g = i74;
                            bArr24[i73] = 92;
                            this.f5973g = i73 + 2;
                            bArr24[i74] = (byte) c31;
                            break;
                        }
                }
            } else {
                byte[] bArr25 = this.f7064p;
                int i75 = this.f5973g;
                int i76 = i75 + 1;
                this.f5973g = i76;
                bArr25[i75] = 92;
                this.f5973g = i75 + 2;
                bArr25[i76] = 92;
            }
            i9++;
        }
        byte[] bArr26 = this.f7064p;
        int i77 = this.f5973g;
        this.f5973g = i77 + 1;
        bArr26[i77] = (byte) this.f5978l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:154:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03a9  */
    /* JADX WARN: Type inference failed for: r4v16, types: [int] */
    /* JADX WARN: Type inference failed for: r4v24, types: [int] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v8, types: [char, int] */
    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: r2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo7030r2(char[] cArr, int i9, int i10, boolean z9) {
        char c10;
        char c11;
        int i11 = 0;
        boolean z10 = (this.f5967a.f5991k & JSONWriter.Feature.EscapeNoneAscii.mask) != 0;
        int length = this.f5973g + (cArr.length * 3) + 2;
        if (z10) {
            length += i10 * 3;
        }
        byte[] bArr = this.f7064p;
        if (length - bArr.length > 0) {
            int length2 = bArr.length;
            int i12 = length2 + (length2 >> 1);
            if (i12 - length >= 0) {
                length = i12;
            }
            if (length - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7064p = Arrays.copyOf(bArr, length);
        }
        if (z9) {
            byte[] bArr2 = this.f7064p;
            int i13 = this.f5973g;
            this.f5973g = i13 + 1;
            bArr2[i13] = (byte) this.f5978l;
        }
        while (true) {
            int i14 = i11 + 8;
            if (i14 > i10) {
                break;
            }
            char c12 = cArr[i11];
            char c13 = cArr[i11 + 1];
            char c14 = cArr[i11 + 2];
            char c15 = cArr[i11 + 3];
            char c16 = cArr[i11 + 4];
            char c17 = cArr[i11 + 5];
            char c18 = cArr[i11 + 6];
            char c19 = cArr[i11 + 7];
            char c20 = this.f5978l;
            if (c12 == c20 || c13 == c20 || c14 == c20 || c15 == c20 || c16 == c20 || c17 == c20 || c18 == c20 || c19 == c20 || c12 == '\\' || c13 == '\\' || c14 == '\\' || c15 == '\\' || c16 == '\\' || c17 == '\\' || c18 == '\\' || c19 == '\\' || c12 < ' ' || c13 < ' ' || c14 < ' ' || c15 < ' ' || c16 < ' ' || c17 < ' ' || c18 < ' ' || c19 < ' ' || c12 > 127 || c13 > 127 || c14 > 127 || c15 > 127 || c16 > 127 || c17 > 127 || c18 > 127 || c19 > 127) {
                break;
            }
            byte[] bArr3 = this.f7064p;
            int i15 = this.f5973g;
            bArr3[i15] = (byte) c12;
            bArr3[i15 + 1] = (byte) c13;
            bArr3[i15 + 2] = (byte) c14;
            bArr3[i15 + 3] = (byte) c15;
            bArr3[i15 + 4] = (byte) c16;
            bArr3[i15 + 5] = (byte) c17;
            bArr3[i15 + 6] = (byte) c18;
            bArr3[i15 + 7] = (byte) c19;
            this.f5973g = i15 + 8;
            i11 = i14;
        }
        while (true) {
            int i16 = i11 + 4;
            if (i16 > i10) {
                break;
            }
            char c21 = cArr[i11];
            char c22 = cArr[i11 + 1];
            char c23 = cArr[i11 + 2];
            char c24 = cArr[i11 + 3];
            char c25 = this.f5978l;
            if (c21 == c25 || c22 == c25 || c23 == c25 || c24 == c25 || c21 == '\\' || c22 == '\\' || c23 == '\\' || c24 == '\\' || c21 < ' ' || c22 < ' ' || c23 < ' ' || c24 < ' ' || c21 > 127 || c22 > 127 || c23 > 127 || c24 > 127) {
                break;
            }
            byte[] bArr4 = this.f7064p;
            int i17 = this.f5973g;
            bArr4[i17] = (byte) c21;
            bArr4[i17 + 1] = (byte) c22;
            bArr4[i17 + 2] = (byte) c23;
            bArr4[i17 + 3] = (byte) c24;
            this.f5973g = i17 + 4;
            i11 = i16;
        }
        int i18 = i11 + 2;
        if (i18 <= i10) {
            char c26 = cArr[i11];
            char c27 = cArr[i11 + 1];
            char c28 = this.f5978l;
            if (c26 != c28 && c27 != c28 && c26 != '\\' && c27 != '\\' && c26 >= ' ' && c27 >= ' ' && c26 <= 127 && c27 <= 127) {
                byte[] bArr5 = this.f7064p;
                int i19 = this.f5973g;
                bArr5[i19] = (byte) c26;
                bArr5[i19 + 1] = (byte) c27;
                this.f5973g = i19 + 2;
                i11 = i18;
            }
        }
        if (i11 + 1 == i10 && (c10 = cArr[i11]) != (c11 = this.f5978l) && c10 != '\\' && c10 >= ' ' && c10 <= 127) {
            byte[] bArr6 = this.f7064p;
            int i20 = this.f5973g;
            int i21 = i20 + 1;
            this.f5973g = i21;
            bArr6[i20] = (byte) c10;
            if (z9) {
                this.f5973g = i20 + 2;
                bArr6[i21] = (byte) c11;
                return;
            }
            return;
        }
        while (i11 < i10) {
            char c29 = cArr[i11];
            if (c29 < 0 || c29 > 127) {
                if (z10) {
                    byte[] bArr7 = this.f7064p;
                    int i22 = this.f5973g;
                    int i23 = i22 + 1;
                    this.f5973g = i23;
                    bArr7[i22] = 92;
                    int i24 = i22 + 2;
                    this.f5973g = i24;
                    bArr7[i23] = 117;
                    int i25 = i22 + 3;
                    this.f5973g = i25;
                    char[] cArr2 = JSONWriter.f5966n;
                    bArr7[i24] = (byte) cArr2[(c29 >>> 12) & 15];
                    int i26 = i22 + 4;
                    this.f5973g = i26;
                    bArr7[i25] = (byte) cArr2[(c29 >>> 8) & 15];
                    int i27 = i22 + 5;
                    this.f5973g = i27;
                    bArr7[i26] = (byte) cArr2[(c29 >>> 4) & 15];
                    this.f5973g = i22 + 6;
                    bArr7[i27] = (byte) cArr2[c29 & 15];
                } else if (c29 < 55296 || c29 >= 57344) {
                    if (c29 > 2047) {
                        byte[] bArr8 = this.f7064p;
                        int i28 = this.f5973g;
                        int i29 = i28 + 1;
                        this.f5973g = i29;
                        bArr8[i28] = (byte) (((c29 >> 12) & 15) | 224);
                        int i30 = i28 + 2;
                        this.f5973g = i30;
                        bArr8[i29] = (byte) ((63 & (c29 >> 6)) | 128);
                        this.f5973g = i28 + 3;
                        bArr8[i30] = (byte) ((c29 & 63) | 128);
                    } else {
                        byte[] bArr9 = this.f7064p;
                        int i31 = this.f5973g;
                        int i32 = i31 + 1;
                        this.f5973g = i32;
                        bArr9[i31] = (byte) (((c29 >> 6) & 31) | InterfaceC5687r.f17574p1);
                        this.f5973g = i31 + 2;
                        bArr9[i32] = (byte) ((c29 & 63) | 128);
                    }
                } else if (c29 >= 55296 && c29 < 56320) {
                    if (cArr.length - i11 < 2) {
                        c29 = -1;
                    } else {
                        char c30 = cArr[i11 + 1];
                        if (c30 < 56320 || c30 >= 57344) {
                            byte[] bArr10 = this.f7064p;
                            int i33 = this.f5973g;
                            this.f5973g = i33 + 1;
                            bArr10[i33] = InterfaceC3351j.a.f6103f0;
                        } else {
                            c29 = ((c29 << 10) + c30) - 56613888;
                        }
                    }
                    if (c29 >= 0) {
                    }
                } else if (c29 >= 56320 && c29 < 57344) {
                    byte[] bArr11 = this.f7064p;
                    int i34 = this.f5973g;
                    this.f5973g = i34 + 1;
                    bArr11[i34] = InterfaceC3351j.a.f6103f0;
                } else if (c29 >= 0) {
                    byte[] bArr12 = this.f7064p;
                    int i35 = this.f5973g;
                    this.f5973g = i35 + 1;
                    bArr12[i35] = InterfaceC3351j.a.f6103f0;
                } else {
                    byte[] bArr13 = this.f7064p;
                    int i36 = this.f5973g;
                    int i37 = i36 + 1;
                    this.f5973g = i37;
                    bArr13[i36] = (byte) ((c29 >> 18) | 240);
                    int i38 = i36 + 2;
                    this.f5973g = i38;
                    bArr13[i37] = (byte) (((c29 >> 12) & 63) | 128);
                    int i39 = i36 + 3;
                    this.f5973g = i39;
                    bArr13[i38] = (byte) ((63 & (c29 >> 6)) | 128);
                    this.f5973g = i36 + 4;
                    bArr13[i39] = (byte) ((c29 & 63) | 128);
                    i11++;
                }
            } else if (c29 != 92) {
                switch (c29) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        byte[] bArr14 = this.f7064p;
                        int i40 = this.f5973g;
                        int i41 = i40 + 1;
                        this.f5973g = i41;
                        bArr14[i40] = 92;
                        int i42 = i40 + 2;
                        this.f5973g = i42;
                        bArr14[i41] = 117;
                        int i43 = i40 + 3;
                        this.f5973g = i43;
                        bArr14[i42] = InterfaceC3351j.a.f6099d0;
                        int i44 = i40 + 4;
                        this.f5973g = i44;
                        bArr14[i43] = InterfaceC3351j.a.f6099d0;
                        int i45 = i40 + 5;
                        this.f5973g = i45;
                        bArr14[i44] = InterfaceC3351j.a.f6099d0;
                        this.f5973g = i40 + 6;
                        bArr14[i45] = (byte) (c29 + 48);
                        break;
                    case 8:
                        byte[] bArr15 = this.f7064p;
                        int i46 = this.f5973g;
                        int i47 = i46 + 1;
                        this.f5973g = i47;
                        bArr15[i46] = 92;
                        this.f5973g = i46 + 2;
                        bArr15[i47] = 98;
                        break;
                    case 9:
                        byte[] bArr16 = this.f7064p;
                        int i48 = this.f5973g;
                        int i49 = i48 + 1;
                        this.f5973g = i49;
                        bArr16[i48] = 92;
                        this.f5973g = i48 + 2;
                        bArr16[i49] = 116;
                        break;
                    case 10:
                        byte[] bArr17 = this.f7064p;
                        int i50 = this.f5973g;
                        int i51 = i50 + 1;
                        this.f5973g = i51;
                        bArr17[i50] = 92;
                        this.f5973g = i50 + 2;
                        bArr17[i51] = 110;
                        break;
                    case 11:
                    case 14:
                    case 15:
                        byte[] bArr18 = this.f7064p;
                        int i52 = this.f5973g;
                        int i53 = i52 + 1;
                        this.f5973g = i53;
                        bArr18[i52] = 92;
                        int i54 = i52 + 2;
                        this.f5973g = i54;
                        bArr18[i53] = 117;
                        int i55 = i52 + 3;
                        this.f5973g = i55;
                        bArr18[i54] = InterfaceC3351j.a.f6099d0;
                        int i56 = i52 + 4;
                        this.f5973g = i56;
                        bArr18[i55] = InterfaceC3351j.a.f6099d0;
                        int i57 = i52 + 5;
                        this.f5973g = i57;
                        bArr18[i56] = InterfaceC3351j.a.f6099d0;
                        this.f5973g = i52 + 6;
                        bArr18[i57] = (byte) (c29 + 87);
                        break;
                    case 12:
                        byte[] bArr19 = this.f7064p;
                        int i58 = this.f5973g;
                        int i59 = i58 + 1;
                        this.f5973g = i59;
                        bArr19[i58] = 92;
                        this.f5973g = i58 + 2;
                        bArr19[i59] = 102;
                        break;
                    case 13:
                        byte[] bArr20 = this.f7064p;
                        int i60 = this.f5973g;
                        int i61 = i60 + 1;
                        this.f5973g = i61;
                        bArr20[i60] = 92;
                        this.f5973g = i60 + 2;
                        bArr20[i61] = 114;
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
                        byte[] bArr21 = this.f7064p;
                        int i62 = this.f5973g;
                        int i63 = i62 + 1;
                        this.f5973g = i63;
                        bArr21[i62] = 92;
                        int i64 = i62 + 2;
                        this.f5973g = i64;
                        bArr21[i63] = 117;
                        int i65 = i62 + 3;
                        this.f5973g = i65;
                        bArr21[i64] = InterfaceC3351j.a.f6099d0;
                        int i66 = i62 + 4;
                        this.f5973g = i66;
                        bArr21[i65] = InterfaceC3351j.a.f6099d0;
                        int i67 = i62 + 5;
                        this.f5973g = i67;
                        bArr21[i66] = 49;
                        this.f5973g = i62 + 6;
                        bArr21[i67] = (byte) (c29 + 32);
                        break;
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                        byte[] bArr22 = this.f7064p;
                        int i68 = this.f5973g;
                        int i69 = i68 + 1;
                        this.f5973g = i69;
                        bArr22[i68] = 92;
                        int i70 = i68 + 2;
                        this.f5973g = i70;
                        bArr22[i69] = 117;
                        int i71 = i68 + 3;
                        this.f5973g = i71;
                        bArr22[i70] = InterfaceC3351j.a.f6099d0;
                        int i72 = i68 + 4;
                        this.f5973g = i72;
                        bArr22[i71] = InterfaceC3351j.a.f6099d0;
                        int i73 = i68 + 5;
                        this.f5973g = i73;
                        bArr22[i72] = 49;
                        this.f5973g = i68 + 6;
                        bArr22[i73] = (byte) (c29 + 71);
                        break;
                    default:
                        char c31 = this.f5978l;
                        if (c29 != c31) {
                            byte[] bArr23 = this.f7064p;
                            int i74 = this.f5973g;
                            this.f5973g = i74 + 1;
                            bArr23[i74] = (byte) c29;
                            break;
                        } else {
                            byte[] bArr24 = this.f7064p;
                            int i75 = this.f5973g;
                            int i76 = i75 + 1;
                            this.f5973g = i76;
                            bArr24[i75] = 92;
                            this.f5973g = i75 + 2;
                            bArr24[i76] = (byte) c31;
                            break;
                        }
                }
            } else {
                byte[] bArr25 = this.f7064p;
                int i77 = this.f5973g;
                int i78 = i77 + 1;
                this.f5973g = i78;
                bArr25[i77] = 92;
                this.f5973g = i77 + 2;
                bArr25[i78] = 92;
            }
            i11++;
        }
        if (z9) {
            byte[] bArr26 = this.f7064p;
            int i79 = this.f5973g;
            this.f5973g = i79 + 1;
            bArr26[i79] = (byte) this.f5978l;
        }
    }

    public String toString() {
        return new String(this.f7064p, 0, this.f5973g, StandardCharsets.UTF_8);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: u1 */
    public void mo7038u1(char c10) {
        byte[] bArr = this.f7064p;
        int length = bArr.length + 8;
        if (length - bArr.length > 0) {
            int length2 = bArr.length;
            int i9 = length2 + (length2 >> 1);
            if (i9 - length >= 0) {
                length = i9;
            }
            if (length - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7064p = Arrays.copyOf(bArr, length);
        }
        byte[] bArr2 = this.f7064p;
        int i10 = this.f5973g;
        int i11 = i10 + 1;
        this.f5973g = i11;
        char c11 = this.f5978l;
        bArr2[i10] = (byte) c11;
        if (c10 < 0 || c10 > 127) {
            if (c10 >= 55296 && c10 < 57344) {
                throw new JSONException("illegal char " + c10);
            }
            if (c10 > 2047) {
                int i12 = i10 + 2;
                this.f5973g = i12;
                bArr2[i11] = (byte) (((c10 >> '\f') & 15) | 224);
                int i13 = i10 + 3;
                this.f5973g = i13;
                bArr2[i12] = (byte) (((c10 >> 6) & 63) | 128);
                this.f5973g = i10 + 4;
                bArr2[i13] = (byte) ((c10 & '?') | 128);
            } else {
                int i14 = i10 + 2;
                this.f5973g = i14;
                bArr2[i11] = (byte) (((c10 >> 6) & 31) | InterfaceC5687r.f17574p1);
                this.f5973g = i10 + 3;
                bArr2[i14] = (byte) ((c10 & '?') | 128);
            }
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
                    int i15 = i10 + 2;
                    this.f5973g = i15;
                    bArr2[i11] = 92;
                    int i16 = i10 + 3;
                    this.f5973g = i16;
                    bArr2[i15] = 117;
                    int i17 = i10 + 4;
                    this.f5973g = i17;
                    bArr2[i16] = InterfaceC3351j.a.f6099d0;
                    int i18 = i10 + 5;
                    this.f5973g = i18;
                    bArr2[i17] = InterfaceC3351j.a.f6099d0;
                    int i19 = i10 + 6;
                    this.f5973g = i19;
                    bArr2[i18] = InterfaceC3351j.a.f6099d0;
                    this.f5973g = i10 + 7;
                    bArr2[i19] = (byte) (c10 + '0');
                    break;
                case '\b':
                    int i20 = i10 + 2;
                    this.f5973g = i20;
                    bArr2[i11] = 92;
                    this.f5973g = i10 + 3;
                    bArr2[i20] = 98;
                    break;
                case '\t':
                    int i21 = i10 + 2;
                    this.f5973g = i21;
                    bArr2[i11] = 92;
                    this.f5973g = i10 + 3;
                    bArr2[i21] = 116;
                    break;
                case '\n':
                    int i22 = i10 + 2;
                    this.f5973g = i22;
                    bArr2[i11] = 92;
                    this.f5973g = i10 + 3;
                    bArr2[i22] = 110;
                    break;
                case 11:
                case 14:
                case 15:
                    int i23 = i10 + 2;
                    this.f5973g = i23;
                    bArr2[i11] = 92;
                    int i24 = i10 + 3;
                    this.f5973g = i24;
                    bArr2[i23] = 117;
                    int i25 = i10 + 4;
                    this.f5973g = i25;
                    bArr2[i24] = InterfaceC3351j.a.f6099d0;
                    int i26 = i10 + 5;
                    this.f5973g = i26;
                    bArr2[i25] = InterfaceC3351j.a.f6099d0;
                    int i27 = i10 + 6;
                    this.f5973g = i27;
                    bArr2[i26] = InterfaceC3351j.a.f6099d0;
                    this.f5973g = i10 + 7;
                    bArr2[i27] = (byte) (c10 + 'W');
                    break;
                case '\f':
                    int i28 = i10 + 2;
                    this.f5973g = i28;
                    bArr2[i11] = 92;
                    this.f5973g = i10 + 3;
                    bArr2[i28] = 102;
                    break;
                case '\r':
                    int i29 = i10 + 2;
                    this.f5973g = i29;
                    bArr2[i11] = 92;
                    this.f5973g = i10 + 3;
                    bArr2[i29] = 114;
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
                    int i30 = i10 + 2;
                    this.f5973g = i30;
                    bArr2[i11] = 92;
                    int i31 = i10 + 3;
                    this.f5973g = i31;
                    bArr2[i30] = 117;
                    int i32 = i10 + 4;
                    this.f5973g = i32;
                    bArr2[i31] = InterfaceC3351j.a.f6099d0;
                    int i33 = i10 + 5;
                    this.f5973g = i33;
                    bArr2[i32] = InterfaceC3351j.a.f6099d0;
                    int i34 = i10 + 6;
                    this.f5973g = i34;
                    bArr2[i33] = 49;
                    this.f5973g = i10 + 7;
                    bArr2[i34] = (byte) (c10 + ' ');
                    break;
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                    int i35 = i10 + 2;
                    this.f5973g = i35;
                    bArr2[i11] = 92;
                    int i36 = i10 + 3;
                    this.f5973g = i36;
                    bArr2[i35] = 117;
                    int i37 = i10 + 4;
                    this.f5973g = i37;
                    bArr2[i36] = InterfaceC3351j.a.f6099d0;
                    int i38 = i10 + 5;
                    this.f5973g = i38;
                    bArr2[i37] = InterfaceC3351j.a.f6099d0;
                    int i39 = i10 + 6;
                    this.f5973g = i39;
                    bArr2[i38] = 49;
                    this.f5973g = i10 + 7;
                    bArr2[i39] = (byte) (c10 + 'G');
                    break;
                default:
                    if (c10 != c11) {
                        this.f5973g = i10 + 2;
                        bArr2[i11] = (byte) c10;
                        break;
                    } else {
                        int i40 = i10 + 2;
                        this.f5973g = i40;
                        bArr2[i11] = 92;
                        this.f5973g = i10 + 3;
                        bArr2[i40] = (byte) c11;
                        break;
                    }
            }
        } else {
            int i41 = i10 + 2;
            this.f5973g = i41;
            bArr2[i11] = 92;
            this.f5973g = i10 + 3;
            bArr2[i41] = 92;
        }
        int i42 = this.f5973g;
        this.f5973g = i42 + 1;
        bArr2[i42] = (byte) c11;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: u2 */
    public void mo7039u2(int i9, int i10, int i11) {
        m7756z2(this.f5973g + 10);
        byte[] bArr = this.f7064p;
        int i12 = this.f5973g;
        char c10 = this.f5978l;
        bArr[i12] = (byte) c10;
        bArr[i12 + 1] = (byte) ((i9 / 10) + 48);
        bArr[i12 + 2] = (byte) ((i9 % 10) + 48);
        bArr[i12 + 3] = 58;
        bArr[i12 + 4] = (byte) ((i10 / 10) + 48);
        bArr[i12 + 5] = (byte) ((i10 % 10) + 48);
        bArr[i12 + 6] = 58;
        bArr[i12 + 7] = (byte) ((i11 / 10) + 48);
        bArr[i12 + 8] = (byte) ((i11 % 10) + 48);
        bArr[i12 + 9] = (byte) c10;
        this.f5973g = i12 + 10;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: v */
    public byte[] mo7040v() {
        return Arrays.copyOf(this.f7064p, this.f5973g);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: v1 */
    public void mo7042v1() {
        int i9 = this.f5973g;
        byte[] bArr = this.f7064p;
        if (i9 == bArr.length) {
            int i10 = i9 + 1;
            int length = bArr.length;
            int i11 = length + (length >> 1);
            if (i11 - i10 >= 0) {
                i10 = i11;
            }
            if (i10 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7064p = Arrays.copyOf(bArr, i10);
        }
        byte[] bArr2 = this.f7064p;
        int i12 = this.f5973g;
        this.f5973g = i12 + 1;
        bArr2[i12] = 58;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: x1 */
    public void mo7048x1(int i9, int i10, int i11, int i12, int i13, int i14) {
        m7756z2(this.f5973g + 16);
        byte[] bArr = this.f7064p;
        int i15 = this.f5973g;
        int i16 = i15 + 1;
        this.f5973g = i16;
        char c10 = this.f5978l;
        bArr[i15] = (byte) c10;
        int i17 = i15 + 2;
        this.f5973g = i17;
        bArr[i16] = (byte) ((i9 / 1000) + 48);
        int i18 = i15 + 3;
        this.f5973g = i18;
        bArr[i17] = (byte) (((i9 / 100) % 10) + 48);
        int i19 = i15 + 4;
        this.f5973g = i19;
        bArr[i18] = (byte) (((i9 / 10) % 10) + 48);
        int i20 = i15 + 5;
        this.f5973g = i20;
        bArr[i19] = (byte) ((i9 % 10) + 48);
        int i21 = i15 + 6;
        this.f5973g = i21;
        bArr[i20] = (byte) ((i10 / 10) + 48);
        int i22 = i15 + 7;
        this.f5973g = i22;
        bArr[i21] = (byte) ((i10 % 10) + 48);
        int i23 = i15 + 8;
        this.f5973g = i23;
        bArr[i22] = (byte) ((i11 / 10) + 48);
        int i24 = i15 + 9;
        this.f5973g = i24;
        bArr[i23] = (byte) ((i11 % 10) + 48);
        int i25 = i15 + 10;
        this.f5973g = i25;
        bArr[i24] = (byte) ((i12 / 10) + 48);
        int i26 = i15 + 11;
        this.f5973g = i26;
        bArr[i25] = (byte) ((i12 % 10) + 48);
        int i27 = i15 + 12;
        this.f5973g = i27;
        bArr[i26] = (byte) ((i13 / 10) + 48);
        int i28 = i15 + 13;
        this.f5973g = i28;
        bArr[i27] = (byte) ((i13 % 10) + 48);
        int i29 = i15 + 14;
        this.f5973g = i29;
        bArr[i28] = (byte) ((i14 / 10) + 48);
        int i30 = i15 + 15;
        this.f5973g = i30;
        bArr[i29] = (byte) ((i14 % 10) + 48);
        this.f5973g = i15 + 16;
        bArr[i30] = (byte) c10;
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
        m7756z2(this.f5973g + 38);
        byte[] bArr = this.f7064p;
        int i9 = this.f5973g;
        this.f5973g = i9 + 1;
        bArr[i9] = 34;
        m7755A2(leastSignificantBits, bArr, i9 + 25, 12);
        m7755A2(leastSignificantBits >>> 48, this.f7064p, this.f5973g + 19, 4);
        m7755A2(mostSignificantBits, this.f7064p, this.f5973g + 14, 4);
        m7755A2(mostSignificantBits >>> 16, this.f7064p, this.f5973g + 9, 4);
        m7755A2(mostSignificantBits >>> 32, this.f7064p, this.f5973g, 8);
        byte[] bArr2 = this.f7064p;
        int i10 = this.f5973g;
        bArr2[i10 + 23] = 45;
        bArr2[i10 + 18] = 45;
        bArr2[i10 + 13] = 45;
        bArr2[i10 + 8] = 45;
        this.f5973g = i10 + 37;
        bArr2[i10 + 36] = 34;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: y1 */
    public void mo7051y1(int i9, int i10, int i11, int i12, int i13, int i14) {
        m7756z2(this.f5973g + 21);
        byte[] bArr = this.f7064p;
        int i15 = this.f5973g;
        int i16 = i15 + 1;
        this.f5973g = i16;
        char c10 = this.f5978l;
        bArr[i15] = (byte) c10;
        int i17 = i15 + 2;
        this.f5973g = i17;
        bArr[i16] = (byte) ((i9 / 1000) + 48);
        int i18 = i15 + 3;
        this.f5973g = i18;
        bArr[i17] = (byte) (((i9 / 100) % 10) + 48);
        int i19 = i15 + 4;
        this.f5973g = i19;
        bArr[i18] = (byte) (((i9 / 10) % 10) + 48);
        int i20 = i15 + 5;
        this.f5973g = i20;
        bArr[i19] = (byte) ((i9 % 10) + 48);
        int i21 = i15 + 6;
        this.f5973g = i21;
        bArr[i20] = 45;
        int i22 = i15 + 7;
        this.f5973g = i22;
        bArr[i21] = (byte) ((i10 / 10) + 48);
        int i23 = i15 + 8;
        this.f5973g = i23;
        bArr[i22] = (byte) ((i10 % 10) + 48);
        int i24 = i15 + 9;
        this.f5973g = i24;
        bArr[i23] = 45;
        int i25 = i15 + 10;
        this.f5973g = i25;
        bArr[i24] = (byte) ((i11 / 10) + 48);
        int i26 = i15 + 11;
        this.f5973g = i26;
        bArr[i25] = (byte) ((i11 % 10) + 48);
        int i27 = i15 + 12;
        this.f5973g = i27;
        bArr[i26] = 32;
        int i28 = i15 + 13;
        this.f5973g = i28;
        bArr[i27] = (byte) ((i12 / 10) + 48);
        int i29 = i15 + 14;
        this.f5973g = i29;
        bArr[i28] = (byte) ((i12 % 10) + 48);
        int i30 = i15 + 15;
        this.f5973g = i30;
        bArr[i29] = 58;
        int i31 = i15 + 16;
        this.f5973g = i31;
        bArr[i30] = (byte) ((i13 / 10) + 48);
        int i32 = i15 + 17;
        this.f5973g = i32;
        bArr[i31] = (byte) ((i13 % 10) + 48);
        int i33 = i15 + 18;
        this.f5973g = i33;
        bArr[i32] = 58;
        int i34 = i15 + 19;
        this.f5973g = i34;
        bArr[i33] = (byte) ((i14 / 10) + 48);
        int i35 = i15 + 20;
        this.f5973g = i35;
        bArr[i34] = (byte) ((i14 % 10) + 48);
        this.f5973g = i15 + 21;
        bArr[i35] = (byte) c10;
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
        m7756z2(this.f5973g + i9);
        byte[] bArr = this.f7064p;
        int i10 = this.f5973g;
        bArr[i10] = (byte) this.f5978l;
        Arrays.fill(bArr, i10 + 1, (i10 + i9) - 1, InterfaceC3351j.a.f6099d0);
        C3755z.m7978f(year, this.f5973g + iM7984l + 1, this.f7064p);
        byte[] bArr2 = this.f7064p;
        int i11 = this.f5973g;
        bArr2[i11 + iM7984l + 1] = 45;
        C3755z.m7978f(monthValue, i11 + iM7984l + 4, bArr2);
        byte[] bArr3 = this.f7064p;
        int i12 = this.f5973g;
        bArr3[i12 + iM7984l + 4] = 45;
        C3755z.m7978f(dayOfMonth, i12 + iM7984l + 7, bArr3);
        byte[] bArr4 = this.f7064p;
        int i13 = this.f5973g;
        bArr4[i13 + iM7984l + 7] = 84;
        C3755z.m7978f(hour, i13 + iM7984l + 10, bArr4);
        byte[] bArr5 = this.f7064p;
        int i14 = this.f5973g;
        bArr5[i14 + iM7984l + 10] = 58;
        C3755z.m7978f(minute, i14 + iM7984l + 13, bArr5);
        byte[] bArr6 = this.f7064p;
        int i15 = this.f5973g;
        bArr6[i15 + iM7984l + 13] = 58;
        C3755z.m7978f(second, i15 + iM7984l + 16, bArr6);
        if (nano != 0) {
            byte[] bArr7 = this.f7064p;
            bArr7[iM7984l + this.f5973g + 16] = 46;
            C3755z.m7978f(nano, ((r2 + i9) - 1) - length, bArr7);
        }
        if (length == 1) {
            this.f7064p[(this.f5973g + i9) - 2] = 90;
        } else {
            this.f7064p[((this.f5973g + i9) - length) - 1] = 91;
            id.getBytes(0, id.length(), this.f7064p, (this.f5973g + i9) - length);
            this.f7064p[(this.f5973g + i9) - 2] = 93;
        }
        byte[] bArr8 = this.f7064p;
        int i16 = this.f5973g;
        bArr8[(i16 + i9) - 1] = (byte) this.f5978l;
        this.f5973g = i16 + i9;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0017  */
    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: z1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo7054z1(int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, boolean z9) {
        int i17;
        if (i15 != 0) {
            C3755z.m7984l(i15);
        }
        if (i15 == 0) {
            i17 = 0;
        } else if (i15 >= 10) {
            i17 = i15 % 100 == 0 ? 2 : i15 % 10 == 0 ? 3 : 4;
        }
        int i18 = z9 ? i16 == 0 ? 1 : 6 : 0;
        int i19 = i16 / 3600;
        int i20 = i17 + 21 + i18;
        m7756z2(this.f5973g + i20);
        byte[] bArr = this.f7064p;
        int i21 = this.f5973g;
        bArr[i21] = 34;
        bArr[i21 + 1] = (byte) ((i9 / 1000) + 48);
        bArr[i21 + 2] = (byte) (((i9 / 100) % 10) + 48);
        bArr[i21 + 3] = (byte) (((i9 / 10) % 10) + 48);
        bArr[i21 + 4] = (byte) ((i9 % 10) + 48);
        bArr[i21 + 5] = 45;
        bArr[i21 + 6] = (byte) ((i10 / 10) + 48);
        bArr[i21 + 7] = (byte) ((i10 % 10) + 48);
        bArr[i21 + 8] = 45;
        bArr[i21 + 9] = (byte) ((i11 / 10) + 48);
        bArr[i21 + 10] = (byte) ((i11 % 10) + 48);
        bArr[i21 + 11] = z9 ? (byte) 84 : (byte) 32;
        bArr[i21 + 12] = (byte) ((i12 / 10) + 48);
        bArr[i21 + 13] = (byte) ((i12 % 10) + 48);
        bArr[i21 + 14] = 58;
        bArr[i21 + 15] = (byte) ((i13 / 10) + 48);
        bArr[i21 + 16] = (byte) ((i13 % 10) + 48);
        bArr[i21 + 17] = 58;
        bArr[i21 + 18] = (byte) ((i14 / 10) + 48);
        bArr[i21 + 19] = (byte) ((i14 % 10) + 48);
        if (i17 > 0) {
            bArr[i21 + 20] = 46;
            Arrays.fill(bArr, i21 + 21, i21 + 20 + i17, InterfaceC3351j.a.f6099d0);
            if (i15 < 10) {
                C3755z.m7978f(i15, this.f5973g + 20 + i17, this.f7064p);
            } else if (i15 % 100 == 0) {
                C3755z.m7978f(i15 / 100, this.f5973g + 20 + i17, this.f7064p);
            } else if (i15 % 10 == 0) {
                C3755z.m7978f(i15 / 10, this.f5973g + 20 + i17, this.f7064p);
            } else {
                C3755z.m7978f(i15, this.f5973g + 20 + i17, this.f7064p);
            }
        }
        if (z9) {
            if (i16 == 0) {
                this.f7064p[this.f5973g + 20 + i17] = 90;
            } else {
                int iAbs = Math.abs(i19);
                if (i19 >= 0) {
                    this.f7064p[this.f5973g + 20 + i17] = 43;
                } else {
                    this.f7064p[this.f5973g + 20 + i17] = 45;
                }
                byte[] bArr2 = this.f7064p;
                int i22 = this.f5973g;
                bArr2[i22 + 20 + i17 + 1] = InterfaceC3351j.a.f6099d0;
                C3755z.m7978f(iAbs, i22 + 20 + i17 + 3, bArr2);
                byte[] bArr3 = this.f7064p;
                int i23 = this.f5973g;
                bArr3[i23 + 20 + i17 + 3] = 58;
                bArr3[i23 + 20 + i17 + 4] = InterfaceC3351j.a.f6099d0;
                int i24 = (i16 - (i19 * 3600)) / 60;
                if (i24 < 0) {
                    i24 = -i24;
                }
                C3755z.m7978f(i24, i23 + 20 + i17 + i18, bArr3);
            }
        }
        byte[] bArr4 = this.f7064p;
        int i25 = this.f5973g;
        bArr4[(i25 + i20) - 1] = 34;
        this.f5973g = i25 + i20;
    }

    /* renamed from: z2 */
    public void m7756z2(int i9) {
        byte[] bArr = this.f7064p;
        if (i9 - bArr.length > 0) {
            int length = bArr.length;
            int i10 = length + (length >> 1);
            if (i10 - i9 >= 0) {
                i9 = i10;
            }
            if (i9 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7064p = Arrays.copyOf(bArr, i9);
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
            m7756z2(i10);
            if (z9) {
                byte[] bArr = this.f7064p;
                int i11 = this.f5973g;
                this.f5973g = i11 + 1;
                bArr[i11] = 34;
            }
            int iM7877a = this.f5973g + C3729k0.m7877a(d10, this.f7064p, this.f5973g);
            this.f5973g = iM7877a;
            if (z9) {
                byte[] bArr2 = this.f7064p;
                this.f5973g = iM7877a + 1;
                bArr2[iM7877a] = 34;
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
            m7756z2(i10);
            if (z9) {
                byte[] bArr = this.f7064p;
                int i11 = this.f5973g;
                this.f5973g = i11 + 1;
                bArr[i11] = 34;
            }
            int iM7881a = this.f5973g + C3731l0.m7881a(f10, this.f7064p, this.f5973g);
            this.f5973g = iM7881a;
            if (z9) {
                byte[] bArr2 = this.f7064p;
                this.f5973g = iM7881a + 1;
                bArr2[iM7881a] = 34;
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
        m7756z2(this.f5973g + i9);
        byte[] bArr = this.f7064p;
        int i10 = this.f5973g;
        bArr[i10] = (byte) this.f5978l;
        Arrays.fill(bArr, i10 + 1, (i10 + i9) - 1, InterfaceC3351j.a.f6099d0);
        C3755z.m7978f(year, this.f5973g + iM7984l + 1, this.f7064p);
        byte[] bArr2 = this.f7064p;
        int i11 = this.f5973g;
        bArr2[i11 + iM7984l + 1] = 45;
        C3755z.m7978f(monthValue, i11 + iM7984l + 4, bArr2);
        byte[] bArr3 = this.f7064p;
        int i12 = this.f5973g;
        bArr3[i12 + iM7984l + 4] = 45;
        C3755z.m7978f(dayOfMonth, i12 + iM7984l + 7, bArr3);
        byte[] bArr4 = this.f7064p;
        int i13 = this.f5973g;
        bArr4[(i13 + i9) - 1] = (byte) this.f5978l;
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
        m7756z2(this.f5973g + i10);
        byte[] bArr = this.f7064p;
        int i11 = this.f5973g;
        bArr[i11] = (byte) this.f5978l;
        Arrays.fill(bArr, i11 + 1, (i11 + i10) - 1, InterfaceC3351j.a.f6099d0);
        C3755z.m7978f(year, this.f5973g + iM7984l + 1, this.f7064p);
        byte[] bArr2 = this.f7064p;
        int i12 = this.f5973g;
        bArr2[i12 + iM7984l + 1] = 45;
        C3755z.m7978f(monthValue, i12 + iM7984l + 4, bArr2);
        byte[] bArr3 = this.f7064p;
        int i13 = this.f5973g;
        bArr3[i13 + iM7984l + 4] = 45;
        C3755z.m7978f(dayOfMonth, i13 + iM7984l + 7, bArr3);
        byte[] bArr4 = this.f7064p;
        int i14 = this.f5973g;
        bArr4[i14 + iM7984l + 7] = 32;
        C3755z.m7978f(hour, i14 + iM7984l + 10, bArr4);
        byte[] bArr5 = this.f7064p;
        int i15 = this.f5973g;
        bArr5[i15 + iM7984l + 10] = 58;
        C3755z.m7978f(minute, i15 + iM7984l + 13, bArr5);
        byte[] bArr6 = this.f7064p;
        int i16 = this.f5973g;
        bArr6[i16 + iM7984l + 13] = 58;
        C3755z.m7978f(second, i16 + iM7984l + 16, bArr6);
        if (nano != 0) {
            byte[] bArr7 = this.f7064p;
            bArr7[iM7984l + this.f5973g + 16] = 46;
            C3755z.m7978f(nano, (r1 + i10) - 1, bArr7);
        }
        byte[] bArr8 = this.f7064p;
        int i17 = this.f5973g;
        bArr8[(i17 + i10) - 1] = (byte) this.f5978l;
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
        m7756z2(this.f5973g + i10);
        byte[] bArr = this.f7064p;
        int i11 = this.f5973g;
        bArr[i11] = (byte) this.f5978l;
        Arrays.fill(bArr, i11 + 1, (i11 + i10) - 1, InterfaceC3351j.a.f6099d0);
        C3755z.m7978f(hour, this.f5973g + 3, this.f7064p);
        byte[] bArr2 = this.f7064p;
        int i12 = this.f5973g;
        bArr2[i12 + 3] = 58;
        C3755z.m7978f(minute, i12 + 6, bArr2);
        byte[] bArr3 = this.f7064p;
        int i13 = this.f5973g;
        bArr3[i13 + 6] = 58;
        C3755z.m7978f(second, i13 + 9, bArr3);
        if (i9 != 0) {
            byte[] bArr4 = this.f7064p;
            bArr4[this.f5973g + 9] = 46;
            C3755z.m7978f(i9, (r1 + i10) - 1, bArr4);
        }
        byte[] bArr5 = this.f7064p;
        int i14 = this.f5973g;
        bArr5[(i14 + i10) - 1] = (byte) this.f5978l;
        this.f5973g = i14 + i10;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: k2 */
    public void mo7007k2(String str) {
        char[] charArray = str.toCharArray();
        int length = this.f5973g + (charArray.length * 3);
        byte[] bArr = this.f7064p;
        if (length - bArr.length > 0) {
            int length2 = bArr.length;
            int i9 = length2 + (length2 >> 1);
            if (i9 - length >= 0) {
                length = i9;
            }
            if (length - this.f5979m <= 0) {
                this.f7064p = Arrays.copyOf(bArr, length);
            } else {
                throw new OutOfMemoryError();
            }
        }
        for (char c10 : charArray) {
            if (c10 >= 1 && c10 <= 127) {
                byte[] bArr2 = this.f7064p;
                int i10 = this.f5973g;
                this.f5973g = i10 + 1;
                bArr2[i10] = (byte) c10;
            } else if (c10 > 2047) {
                byte[] bArr3 = this.f7064p;
                int i11 = this.f5973g;
                int i12 = i11 + 1;
                this.f5973g = i12;
                bArr3[i11] = (byte) (((c10 >> '\f') & 15) | 224);
                int i13 = i11 + 2;
                this.f5973g = i13;
                bArr3[i12] = (byte) (((c10 >> 6) & 63) | 128);
                this.f5973g = i11 + 3;
                bArr3[i13] = (byte) ((c10 & '?') | 128);
            } else {
                byte[] bArr4 = this.f7064p;
                int i14 = this.f5973g;
                int i15 = i14 + 1;
                this.f5973g = i15;
                bArr4[i14] = (byte) (((c10 >> 6) & 31) | InterfaceC5687r.f17574p1);
                this.f5973g = i14 + 2;
                bArr4[i15] = (byte) ((c10 & '?') | 128);
            }
        }
    }
}
