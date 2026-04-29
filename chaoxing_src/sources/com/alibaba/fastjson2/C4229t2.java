package com.alibaba.fastjson2;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4255k0;
import com.alibaba.fastjson2.util.C4257l0;
import com.alibaba.fastjson2.util.C4281z;
import com.huawei.hms.framework.common.ExceptionCode;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import io.noties.markwon.ext.latex.C34207e;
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
import kotlin.p721io.encoding.Base64;
import p1136yw.C41784a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.t2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4229t2 extends JSONWriter {

    /* renamed from: q */
    public static final byte[] f8789q = "{\"$ref\":".getBytes(StandardCharsets.US_ASCII);

    /* renamed from: o */
    public final int f8790o;

    /* renamed from: p */
    public byte[] f8791p;

    /* renamed from: A2 */
    public static void m11037A2(long j11, byte[] bArr, int i11, int i12) {
        int i13 = i12 + i11;
        do {
            i13--;
            bArr[i13] = (byte) JSONWriter.f7693n[((int) j11) & 15];
            j11 >>>= 4;
        } while (i13 > i11);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: n1 */
    public void mo10297n1(byte[] bArr) {
        m11038z2(this.f7700g + ((((bArr.length - 1) / 3) + 1) << 2) + 2);
        byte[] bArr2 = this.f8791p;
        int i11 = this.f7700g;
        this.f7700g = i11 + 1;
        bArr2[i11] = (byte) this.f7705l;
        int length = (bArr.length / 3) * 3;
        int i12 = 0;
        while (i12 < length) {
            int i13 = i12 + 2;
            int i14 = ((bArr[i12 + 1] & 255) << 8) | ((bArr[i12] & 255) << 16);
            i12 += 3;
            int i15 = i14 | (bArr[i13] & 255);
            byte[] bArr3 = this.f8791p;
            int i16 = this.f7700g;
            int i17 = i16 + 1;
            this.f7700g = i17;
            char[] cArr = C3885l.f7900r;
            bArr3[i16] = (byte) cArr[(i15 >>> 18) & 63];
            int i18 = i16 + 2;
            this.f7700g = i18;
            bArr3[i17] = (byte) cArr[(i15 >>> 12) & 63];
            int i19 = i16 + 3;
            this.f7700g = i19;
            bArr3[i18] = (byte) cArr[(i15 >>> 6) & 63];
            this.f7700g = i16 + 4;
            bArr3[i19] = (byte) cArr[i15 & 63];
        }
        int length2 = bArr.length - length;
        if (length2 > 0) {
            int i21 = ((bArr[length] & 255) << 10) | (length2 == 2 ? (bArr[bArr.length - 1] & 255) << 2 : 0);
            byte[] bArr4 = this.f8791p;
            int i22 = this.f7700g;
            int i23 = i22 + 1;
            this.f7700g = i23;
            char[] cArr2 = C3885l.f7900r;
            bArr4[i22] = (byte) cArr2[i21 >> 12];
            int i24 = i22 + 2;
            this.f7700g = i24;
            bArr4[i23] = (byte) cArr2[(i21 >>> 6) & 63];
            int i25 = i22 + 3;
            this.f7700g = i25;
            bArr4[i24] = length2 == 2 ? (byte) cArr2[i21 & 63] : Base64.f133528k;
            this.f7700g = i22 + 4;
            bArr4[i25] = Base64.f133528k;
        }
        byte[] bArr5 = this.f8791p;
        int i26 = this.f7700g;
        this.f7700g = i26 + 1;
        bArr5[i26] = (byte) this.f7705l;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: w1 */
    public void mo10327w1() {
        this.f7698e = false;
        int i11 = this.f7700g;
        byte[] bArr = this.f8791p;
        if (i11 == bArr.length) {
            int i12 = i11 + 1;
            int length = bArr.length;
            int i13 = length + (length >> 1);
            if (i13 - i12 >= 0) {
                i12 = i13;
            }
            if (i12 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f8791p = Arrays.copyOf(bArr, i12);
        }
        byte[] bArr2 = this.f8791p;
        int i14 = this.f7700g;
        this.f7700g = i14 + 1;
        bArr2[i14] = ISO7816.INS_RESET_RETRY_CTR;
    }

    public C4229t2(JSONWriter.C3839a c3839a) {
        super(c3839a, StandardCharsets.UTF_8);
        int iIdentityHashCode = System.identityHashCode(Thread.currentThread()) & 3;
        this.f8790o = iIdentityHashCode;
        this.f8791p = C3885l.m10598b(iIdentityHashCode);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: A1 */
    public void mo10220A1(int i11, int i12, int i13) {
        m11038z2(this.f7700g + 12);
        byte[] bArr = this.f8791p;
        int i14 = this.f7700g;
        char c11 = this.f7705l;
        bArr[i14] = (byte) c11;
        bArr[i14 + 1] = (byte) ((i11 / 1000) + 48);
        bArr[i14 + 2] = (byte) (((i11 / 100) % 10) + 48);
        bArr[i14 + 3] = (byte) (((i11 / 10) % 10) + 48);
        bArr[i14 + 4] = (byte) ((i11 % 10) + 48);
        bArr[i14 + 5] = 45;
        bArr[i14 + 6] = (byte) ((i12 / 10) + 48);
        bArr[i14 + 7] = (byte) ((i12 % 10) + 48);
        bArr[i14 + 8] = 45;
        bArr[i14 + 9] = (byte) ((i13 / 10) + 48);
        bArr[i14 + 10] = (byte) ((i13 % 10) + 48);
        bArr[i14 + 11] = (byte) c11;
        this.f7700g = i14 + 12;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: B1 */
    public void mo10222B1(int i11, int i12, int i13) {
        m11038z2(this.f7700g + 10);
        byte[] bArr = this.f8791p;
        int i14 = this.f7700g;
        char c11 = this.f7705l;
        bArr[i14] = (byte) c11;
        bArr[i14 + 1] = (byte) ((i11 / 1000) + 48);
        bArr[i14 + 2] = (byte) (((i11 / 100) % 10) + 48);
        bArr[i14 + 3] = (byte) (((i11 / 10) % 10) + 48);
        bArr[i14 + 4] = (byte) ((i11 % 10) + 48);
        bArr[i14 + 5] = (byte) ((i12 / 10) + 48);
        bArr[i14 + 6] = (byte) ((i12 % 10) + 48);
        bArr[i14 + 7] = (byte) ((i13 / 10) + 48);
        bArr[i14 + 8] = (byte) ((i13 % 10) + 48);
        bArr[i14 + 9] = (byte) c11;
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
            m11038z2(this.f7700g + length);
            string.getBytes(0, length, this.f8791p, this.f7700g);
            this.f7700g += length;
            return;
        }
        int length2 = string.length();
        m11038z2(this.f7700g + length2 + 2);
        byte[] bArr = this.f8791p;
        int i11 = this.f7700g;
        int i12 = i11 + 1;
        this.f7700g = i12;
        bArr[i11] = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
        string.getBytes(0, length2, bArr, i12);
        int i13 = this.f7700g + length2;
        byte[] bArr2 = this.f8791p;
        this.f7700g = i13 + 1;
        bArr2[i13] = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: D */
    public byte[] mo10225D(Charset charset) {
        return charset == StandardCharsets.UTF_8 ? Arrays.copyOf(this.f8791p, this.f7700g) : toString().getBytes(charset);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: K1 */
    public void mo10240K1(byte[] bArr) {
        if (bArr == null) {
            mo10277g2();
            return;
        }
        m11038z2(this.f7700g + (bArr.length * 2) + 3 + 2);
        int i11 = this.f7700g;
        int i12 = i11 + 1;
        this.f7700g = i12;
        bArr[i11] = InterfaceC3877j.a.f7864w0;
        this.f7700g = i11 + 2;
        bArr[i12] = 39;
        for (byte b11 : bArr) {
            int i13 = (b11 & 255) >> 4;
            int i14 = b11 & 15;
            int i15 = this.f7700g;
            int i16 = i15 + 1;
            this.f7700g = i16;
            int i17 = 55;
            bArr[i15] = (byte) (i13 + (i13 < 10 ? 48 : 55));
            this.f7700g = i15 + 2;
            if (i14 < 10) {
                i17 = 48;
            }
            bArr[i16] = (byte) (i14 + i17);
        }
        int i18 = this.f7700g;
        this.f7700g = i18 + 1;
        bArr[i18] = 39;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: O1 */
    public void mo10244O1(int i11) {
        byte b11;
        byte[] bArr;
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
        byte[] bArr2 = this.f8791p;
        if (i14 - bArr2.length > 0) {
            int length = bArr2.length;
            int i15 = length + (length >> 1);
            if (i15 - i14 >= 0) {
                i14 = i15;
            }
            if (i14 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f8791p = Arrays.copyOf(bArr2, i14);
        }
        int i16 = this.f7700g + i13;
        if (i11 < 0) {
            i11 = -i11;
            b11 = 45;
        } else {
            b11 = 0;
        }
        while (i11 >= 65536) {
            int i17 = i11 / 100;
            int i18 = i11 - (((i17 << 6) + (i17 << 5)) + (i17 << 2));
            byte[] bArr3 = this.f8791p;
            bArr3[i16 - 1] = C4281z.f8978c[i18];
            i16 -= 2;
            bArr3[i16] = C4281z.f8977b[i18];
            i11 = i17;
        }
        while (true) {
            int i19 = (52429 * i11) >>> 19;
            bArr = this.f8791p;
            int i21 = i16 - 1;
            bArr[i21] = C4281z.f8976a[i11 - ((i19 << 3) + (i19 << 1))];
            if (i19 == 0) {
                break;
            }
            i11 = i19;
            i16 = i21;
        }
        if (b11 != 0) {
            bArr[i16 - 2] = b11;
        }
        this.f7700g += i13;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: Q1 */
    public void mo10246Q1(long j11) {
        byte[] bArr;
        long j12 = j11;
        long j13 = this.f7694a.f7718k;
        byte b11 = 0;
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
        byte[] bArr2 = this.f8791p;
        if (i12 - bArr2.length > 0) {
            int length = bArr2.length;
            int i13 = length + (length >> 1);
            if (i13 - i12 >= 0) {
                i12 = i13;
            }
            if (i12 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f8791p = Arrays.copyOf(bArr2, i12);
        }
        if (z11) {
            byte[] bArr3 = this.f8791p;
            int i14 = this.f7700g;
            this.f7700g = i14 + 1;
            bArr3[i14] = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
        }
        int i15 = this.f7700g + i11;
        if (j12 < 0) {
            j12 = -j12;
            b11 = 45;
        }
        while (j12 > 2147483647L) {
            long j15 = j12 / 100;
            int i16 = (int) (j12 - (((j15 << 6) + (j15 << 5)) + (j15 << 2)));
            byte[] bArr4 = this.f8791p;
            bArr4[i15 - 1] = C4281z.f8978c[i16];
            i15 -= 2;
            bArr4[i15] = C4281z.f8977b[i16];
            j12 = j15;
        }
        int i17 = (int) j12;
        while (i17 >= 65536) {
            int i18 = i17 / 100;
            int i19 = i17 - (((i18 << 6) + (i18 << 5)) + (i18 << 2));
            byte[] bArr5 = this.f8791p;
            bArr5[i15 - 1] = C4281z.f8978c[i19];
            i15 -= 2;
            bArr5[i15] = C4281z.f8977b[i19];
            i17 = i18;
        }
        while (true) {
            int i21 = (52429 * i17) >>> 19;
            bArr = this.f8791p;
            int i22 = i15 - 1;
            bArr[i22] = C4281z.f8976a[i17 - ((i21 << 3) + (i21 << 1))];
            if (i21 == 0) {
                break;
            }
            i17 = i21;
            i15 = i22;
        }
        if (b11 != 0) {
            bArr[i15 - 2] = b11;
        }
        int i23 = this.f7700g + i11;
        this.f7700g = i23;
        if (z11) {
            this.f7700g = i23 + 1;
            bArr[i23] = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: b2 */
    public void mo10264b2(byte[] bArr) {
        int length = this.f7700g + bArr.length + (!this.f7698e ? 1 : 0);
        byte[] bArr2 = this.f8791p;
        if (length - bArr2.length > 0) {
            int length2 = bArr2.length;
            int i11 = length2 + (length2 >> 1);
            if (i11 - length >= 0) {
                length = i11;
            }
            if (length - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f8791p = Arrays.copyOf(bArr2, length);
        }
        if (this.f7698e) {
            this.f7698e = false;
        } else {
            byte[] bArr3 = this.f8791p;
            int i12 = this.f7700g;
            this.f7700g = i12 + 1;
            bArr3[i12] = ISO7816.INS_RESET_RETRY_CTR;
        }
        System.arraycopy(bArr, 0, this.f8791p, this.f7700g, bArr.length);
        this.f7700g += bArr.length;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: c2 */
    public void mo10267c2(byte[] bArr, int i11, int i12) {
        int i13 = this.f7700g + i12 + (!this.f7698e ? 1 : 0);
        byte[] bArr2 = this.f8791p;
        if (i13 - bArr2.length > 0) {
            int length = bArr2.length;
            int i14 = length + (length >> 1);
            if (i14 - i13 >= 0) {
                i13 = i14;
            }
            if (i13 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f8791p = Arrays.copyOf(bArr2, i13);
        }
        if (this.f7698e) {
            this.f7698e = false;
        } else {
            byte[] bArr3 = this.f8791p;
            int i15 = this.f7700g;
            this.f7700g = i15 + 1;
            bArr3[i15] = ISO7816.INS_RESET_RETRY_CTR;
        }
        System.arraycopy(bArr, i11, this.f8791p, this.f7700g, i12);
        this.f7700g += i12;
    }

    @Override // com.alibaba.fastjson2.JSONWriter, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C3885l.m10618v(this.f8790o, this.f8791p);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: d1 */
    public void mo10268d1() {
        this.f7699f++;
        int i11 = this.f7700g;
        byte[] bArr = this.f8791p;
        if (i11 == bArr.length) {
            int i12 = i11 + 1;
            int length = bArr.length;
            int i13 = length + (length >> 1);
            if (i13 - i12 >= 0) {
                i12 = i13;
            }
            if (i12 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f8791p = Arrays.copyOf(bArr, i12);
        }
        byte[] bArr2 = this.f8791p;
        int i14 = this.f7700g;
        this.f7700g = i14 + 1;
        bArr2[i14] = 91;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: e2 */
    public void mo10271e2(char[] cArr) {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: f2 */
    public void mo10274f2(char[] cArr, int i11, int i12) {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: g1 */
    public void mo10276g1() {
        this.f7699f++;
        this.f7698e = true;
        int i11 = this.f7700g;
        byte[] bArr = this.f8791p;
        if (i11 == bArr.length) {
            int i12 = i11 + 1;
            int length = bArr.length;
            int i13 = length + (length >> 1);
            if (i13 - i12 >= 0) {
                i12 = i13;
            }
            if (i12 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f8791p = Arrays.copyOf(bArr, i12);
        }
        byte[] bArr2 = this.f8791p;
        int i14 = this.f7700g;
        this.f7700g = i14 + 1;
        bArr2[i14] = InterfaceC3877j.a.f7870z0;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: h */
    public void mo10278h() {
        this.f7699f--;
        int i11 = this.f7700g;
        byte[] bArr = this.f8791p;
        if (i11 == bArr.length) {
            int i12 = i11 + 1;
            int length = bArr.length;
            int i13 = length + (length >> 1);
            if (i13 - i12 >= 0) {
                i12 = i13;
            }
            if (i12 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f8791p = Arrays.copyOf(bArr, i12);
        }
        byte[] bArr2 = this.f8791p;
        int i14 = this.f7700g;
        this.f7700g = i14 + 1;
        bArr2[i14] = 93;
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
        byte[] bArr = this.f8791p;
        if (i11 == bArr.length) {
            int i12 = i11 + 1;
            int length = bArr.length;
            int i13 = length + (length >> 1);
            if (i13 - i12 >= 0) {
                i12 = i13;
            }
            if (i12 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f8791p = Arrays.copyOf(bArr, i12);
        }
        byte[] bArr2 = this.f8791p;
        int i14 = this.f7700g;
        this.f7700g = i14 + 1;
        bArr2[i14] = InterfaceC3877j.a.f7870z0;
        boolean z11 = true;
        for (Map.Entry<String, Object> entry : jSONObject.entrySet()) {
            if (!z11) {
                int i15 = this.f7700g;
                byte[] bArr3 = this.f8791p;
                if (i15 == bArr3.length) {
                    int i16 = i15 + 1;
                    int length2 = bArr3.length;
                    int i17 = length2 + (length2 >> 1);
                    if (i17 - i16 >= 0) {
                        i16 = i17;
                    }
                    if (i16 - this.f7706m > 0) {
                        throw new OutOfMemoryError();
                    }
                    this.f8791p = Arrays.copyOf(bArr3, i16);
                }
                byte[] bArr4 = this.f8791p;
                int i18 = this.f7700g;
                this.f7700g = i18 + 1;
                bArr4[i18] = ISO7816.INS_RESET_RETRY_CTR;
            }
            Object value = entry.getValue();
            if (value != null || (this.f7694a.f7718k & JSONWriter.Feature.WriteMapNullValue.mask) != 0) {
                mo10305p2(entry.getKey());
                int i19 = this.f7700g;
                byte[] bArr5 = this.f8791p;
                if (i19 == bArr5.length) {
                    int i21 = i19 + 1;
                    int length3 = bArr5.length;
                    int i22 = length3 + (length3 >> 1);
                    if (i22 - i21 >= 0) {
                        i21 = i22;
                    }
                    if (i21 - this.f7706m > 0) {
                        throw new OutOfMemoryError();
                    }
                    this.f8791p = Arrays.copyOf(bArr5, i21);
                }
                byte[] bArr6 = this.f8791p;
                int i23 = this.f7700g;
                this.f7700g = i23 + 1;
                bArr6[i23] = 58;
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
        byte[] bArr7 = this.f8791p;
        if (i24 == bArr7.length) {
            int i25 = i24 + 1;
            int length4 = bArr7.length;
            int i26 = length4 + (length4 >> 1);
            if (i26 - i25 >= 0) {
                i25 = i26;
            }
            if (i25 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f8791p = Arrays.copyOf(bArr7, i25);
        }
        byte[] bArr8 = this.f8791p;
        int i27 = this.f7700g;
        this.f7700g = i27 + 1;
        bArr8[i27] = InterfaceC3877j.a.f7792B0;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: i */
    public void mo10281i() {
        this.f7699f--;
        int i11 = this.f7700g;
        byte[] bArr = this.f8791p;
        if (i11 == bArr.length) {
            int i12 = i11 + 1;
            int length = bArr.length;
            int i13 = length + (length >> 1);
            if (i13 - i12 >= 0) {
                i12 = i13;
            }
            if (i12 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f8791p = Arrays.copyOf(bArr, i12);
        }
        byte[] bArr2 = this.f8791p;
        int i14 = this.f7700g;
        this.f7700g = i14 + 1;
        bArr2[i14] = InterfaceC3877j.a.f7792B0;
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
        byte[] bArr = this.f8791p;
        if (i11 == bArr.length) {
            int i12 = i11 + 1;
            int length = bArr.length;
            int i13 = length + (length >> 1);
            if (i13 - i12 >= 0) {
                i12 = i13;
            }
            if (i12 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f8791p = Arrays.copyOf(bArr, i12);
        }
        byte[] bArr2 = this.f8791p;
        int i14 = this.f7700g;
        this.f7700g = i14 + 1;
        bArr2[i14] = 91;
        int size = list.size();
        boolean z11 = true;
        int i15 = 0;
        while (i15 < size) {
            if (!z11) {
                int i16 = this.f7700g;
                byte[] bArr3 = this.f8791p;
                if (i16 == bArr3.length) {
                    int i17 = i16 + 1;
                    int length2 = bArr3.length;
                    int i18 = length2 + (length2 >> 1);
                    if (i18 - i17 >= 0) {
                        i17 = i18;
                    }
                    if (i17 - this.f7706m > 0) {
                        throw new OutOfMemoryError();
                    }
                    this.f8791p = Arrays.copyOf(bArr3, i17);
                }
                byte[] bArr4 = this.f8791p;
                int i19 = this.f7700g;
                this.f7700g = i19 + 1;
                bArr4[i19] = ISO7816.INS_RESET_RETRY_CTR;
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
        byte[] bArr5 = this.f8791p;
        if (i21 == bArr5.length) {
            int i22 = i21 + 1;
            int length3 = bArr5.length;
            int i23 = length3 + (length3 >> 1);
            if (i23 - i22 >= 0) {
                i22 = i23;
            }
            if (i22 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f8791p = Arrays.copyOf(bArr5, i22);
        }
        byte[] bArr6 = this.f8791p;
        int i24 = this.f7700g;
        this.f7700g = i24 + 1;
        bArr6[i24] = 93;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: j */
    public int mo10285j(OutputStream outputStream) throws IOException {
        int i11 = this.f7700g;
        outputStream.write(this.f8791p, 0, i11);
        this.f7700g = 0;
        return i11;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: j2 */
    public void mo10287j2(char c11) {
        if (c11 < 0 || c11 > 128) {
            throw new JSONException("not support " + c11);
        }
        int i11 = this.f7700g;
        byte[] bArr = this.f8791p;
        if (i11 == bArr.length) {
            int i12 = i11 + 1;
            int length = bArr.length;
            int i13 = length + (length >> 1);
            if (i13 - i12 >= 0) {
                i12 = i13;
            }
            if (i12 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f8791p = Arrays.copyOf(bArr, i12);
        }
        byte[] bArr2 = this.f8791p;
        int i14 = this.f7700g;
        this.f7700g = i14 + 1;
        bArr2[i14] = (byte) c11;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: k1 */
    public void mo10288k1(char c11) {
        int i11 = this.f7700g;
        byte[] bArr = this.f8791p;
        if (i11 == bArr.length) {
            int i12 = i11 + 1;
            int length = bArr.length;
            int i13 = length + (length >> 1);
            if (i13 - i12 >= 0) {
                i12 = i13;
            }
            if (i12 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f8791p = Arrays.copyOf(bArr, i12);
        }
        byte[] bArr2 = this.f8791p;
        int i14 = this.f7700g;
        this.f7700g = i14 + 1;
        bArr2[i14] = (byte) c11;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: l2 */
    public void mo10292l2(byte[] bArr) {
        int length = this.f7700g + bArr.length;
        byte[] bArr2 = this.f8791p;
        if (length - bArr2.length > 0) {
            int length2 = bArr2.length;
            int i11 = length2 + (length2 >> 1);
            if (i11 - length >= 0) {
                length = i11;
            }
            if (length - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f8791p = Arrays.copyOf(bArr2, length);
        }
        System.arraycopy(bArr, 0, this.f8791p, this.f7700g, bArr.length);
        this.f7700g += bArr.length;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: n2 */
    public void mo10298n2(String str) {
        this.f7704k = str;
        mo10292l2(f8789q);
        mo10305p2(str);
        int i11 = this.f7700g;
        byte[] bArr = this.f8791p;
        if (i11 == bArr.length) {
            int length = bArr.length;
            int i12 = length + (length >> 1);
            if (i12 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f8791p = Arrays.copyOf(bArr, i12);
        }
        byte[] bArr2 = this.f8791p;
        int i13 = this.f7700g;
        this.f7700g = i13 + 1;
        bArr2[i13] = InterfaceC3877j.a.f7792B0;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: p */
    public int mo10302p(OutputStream outputStream, Charset charset) throws IOException {
        if (charset != null && charset != StandardCharsets.UTF_8) {
            throw new JSONException("UnsupportedOperation");
        }
        int i11 = this.f7700g;
        outputStream.write(this.f8791p, 0, i11);
        this.f7700g = 0;
        return i11;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: p1 */
    public void mo10304p1(BigInteger bigInteger, long j11) {
        if (bigInteger == null) {
            m10280h2();
            return;
        }
        String string = bigInteger.toString(10);
        if (((j11 | this.f7694a.f7718k) & JSONWriter.Feature.BrowserCompatible.mask) != 0 && (bigInteger.compareTo(C3885l.f7898p) < 0 || bigInteger.compareTo(C3885l.f7899q) > 0)) {
            mo10305p2(string);
            return;
        }
        int length = string.length();
        int i11 = this.f7700g + length;
        byte[] bArr = this.f8791p;
        if (i11 - bArr.length > 0) {
            int length2 = bArr.length;
            int i12 = length2 + (length2 >> 1);
            if (i12 - i11 >= 0) {
                i11 = i12;
            }
            if (i11 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f8791p = Arrays.copyOf(bArr, i11);
        }
        string.getBytes(0, length, this.f8791p, this.f7700g);
        this.f7700g += length;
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
    public void mo10305p2(String str) {
        char c11;
        char c12;
        if (str == null) {
            if (m10310r0(JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullStringAsEmpty.mask)) {
                mo10305p2("");
                return;
            } else {
                mo10277g2();
                return;
            }
        }
        char[] charArray = str.toCharArray();
        int i11 = 0;
        boolean z11 = (this.f7694a.f7718k & JSONWriter.Feature.EscapeNoneAscii.mask) != 0;
        int length = this.f7700g + (charArray.length * 3) + 2;
        if (z11) {
            length += charArray.length * 3;
        }
        byte[] bArr = this.f8791p;
        if (length - bArr.length > 0) {
            int length2 = bArr.length;
            int i12 = length2 + (length2 >> 1);
            if (i12 - length >= 0) {
                length = i12;
            }
            if (length - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f8791p = Arrays.copyOf(bArr, length);
        }
        byte[] bArr2 = this.f8791p;
        int i13 = this.f7700g;
        this.f7700g = i13 + 1;
        bArr2[i13] = (byte) this.f7705l;
        while (true) {
            int i14 = i11 + 8;
            if (i14 > charArray.length) {
                break;
            }
            char c13 = charArray[i11];
            char c14 = charArray[i11 + 1];
            char c15 = charArray[i11 + 2];
            char c16 = charArray[i11 + 3];
            char c17 = charArray[i11 + 4];
            char c18 = charArray[i11 + 5];
            char c19 = charArray[i11 + 6];
            char c21 = charArray[i11 + 7];
            char c22 = this.f7705l;
            if (c13 == c22 || c14 == c22 || c15 == c22 || c16 == c22 || c17 == c22 || c18 == c22 || c19 == c22 || c21 == c22 || c13 == '\\' || c14 == '\\' || c15 == '\\' || c16 == '\\' || c17 == '\\' || c18 == '\\' || c19 == '\\' || c21 == '\\' || c13 < ' ' || c14 < ' ' || c15 < ' ' || c16 < ' ' || c17 < ' ' || c18 < ' ' || c19 < ' ' || c21 < ' ' || c13 > 127 || c14 > 127 || c15 > 127 || c16 > 127 || c17 > 127 || c18 > 127 || c19 > 127 || c21 > 127) {
                break;
            }
            byte[] bArr3 = this.f8791p;
            int i15 = this.f7700g;
            bArr3[i15] = (byte) c13;
            bArr3[i15 + 1] = (byte) c14;
            bArr3[i15 + 2] = (byte) c15;
            bArr3[i15 + 3] = (byte) c16;
            bArr3[i15 + 4] = (byte) c17;
            bArr3[i15 + 5] = (byte) c18;
            bArr3[i15 + 6] = (byte) c19;
            bArr3[i15 + 7] = (byte) c21;
            this.f7700g = i15 + 8;
            i11 = i14;
        }
        while (true) {
            int i16 = i11 + 4;
            if (i16 > charArray.length) {
                break;
            }
            char c23 = charArray[i11];
            char c24 = charArray[i11 + 1];
            char c25 = charArray[i11 + 2];
            char c26 = charArray[i11 + 3];
            char c27 = this.f7705l;
            if (c23 == c27 || c24 == c27 || c25 == c27 || c26 == c27 || c23 == '\\' || c24 == '\\' || c25 == '\\' || c26 == '\\' || c23 < ' ' || c24 < ' ' || c25 < ' ' || c26 < ' ' || c23 > 127 || c24 > 127 || c25 > 127 || c26 > 127) {
                break;
            }
            byte[] bArr4 = this.f8791p;
            int i17 = this.f7700g;
            bArr4[i17] = (byte) c23;
            bArr4[i17 + 1] = (byte) c24;
            bArr4[i17 + 2] = (byte) c25;
            bArr4[i17 + 3] = (byte) c26;
            this.f7700g = i17 + 4;
            i11 = i16;
        }
        int i18 = i11 + 2;
        if (i18 <= charArray.length) {
            char c28 = charArray[i11];
            char c29 = charArray[i11 + 1];
            char c31 = this.f7705l;
            if (c28 != c31 && c29 != c31 && c28 != '\\' && c29 != '\\' && c28 >= ' ' && c29 >= ' ' && c28 <= 127 && c29 <= 127) {
                byte[] bArr5 = this.f8791p;
                int i19 = this.f7700g;
                bArr5[i19] = (byte) c28;
                bArr5[i19 + 1] = (byte) c29;
                this.f7700g = i19 + 2;
                i11 = i18;
            }
        }
        if (i11 + 1 == charArray.length && (c11 = charArray[i11]) != (c12 = this.f7705l) && c11 != '\\' && c11 >= ' ' && c11 <= 127) {
            byte[] bArr6 = this.f8791p;
            int i21 = this.f7700g;
            int i22 = i21 + 1;
            this.f7700g = i22;
            bArr6[i21] = (byte) c11;
            this.f7700g = i21 + 2;
            bArr6[i22] = (byte) c12;
            return;
        }
        while (i11 < charArray.length) {
            char c32 = charArray[i11];
            if (c32 < 0 || c32 > 127) {
                if (z11) {
                    byte[] bArr7 = this.f8791p;
                    int i23 = this.f7700g;
                    int i24 = i23 + 1;
                    this.f7700g = i24;
                    bArr7[i23] = 92;
                    int i25 = i23 + 2;
                    this.f7700g = i25;
                    bArr7[i24] = 117;
                    int i26 = i23 + 3;
                    this.f7700g = i26;
                    char[] cArr = JSONWriter.f7693n;
                    bArr7[i25] = (byte) cArr[(c32 >>> 12) & 15];
                    int i27 = i23 + 4;
                    this.f7700g = i27;
                    bArr7[i26] = (byte) cArr[(c32 >>> 8) & 15];
                    int i28 = i23 + 5;
                    this.f7700g = i28;
                    bArr7[i27] = (byte) cArr[(c32 >>> 4) & 15];
                    this.f7700g = i23 + 6;
                    bArr7[i28] = (byte) cArr[c32 & 15];
                } else if (c32 < 55296 || c32 >= 57344) {
                    if (c32 > 2047) {
                        byte[] bArr8 = this.f8791p;
                        int i29 = this.f7700g;
                        int i31 = i29 + 1;
                        this.f7700g = i31;
                        bArr8[i29] = (byte) (((c32 >> 12) & 15) | 224);
                        int i32 = i29 + 2;
                        this.f7700g = i32;
                        bArr8[i31] = (byte) ((63 & (c32 >> 6)) | 128);
                        this.f7700g = i29 + 3;
                        bArr8[i32] = (byte) ((c32 & 63) | 128);
                    } else {
                        byte[] bArr9 = this.f8791p;
                        int i33 = this.f7700g;
                        int i34 = i33 + 1;
                        this.f7700g = i34;
                        bArr9[i33] = (byte) (((c32 >> 6) & 31) | 192);
                        this.f7700g = i33 + 2;
                        bArr9[i34] = (byte) ((c32 & 63) | 128);
                    }
                } else if (c32 >= 55296 && c32 < 56320) {
                    if (charArray.length - i11 < 2) {
                        c32 = -1;
                    } else {
                        char c33 = charArray[i11 + 1];
                        if (c33 < 56320 || c33 >= 57344) {
                            byte[] bArr10 = this.f8791p;
                            int i35 = this.f7700g;
                            this.f7700g = i35 + 1;
                            bArr10[i35] = 63;
                        } else {
                            c32 = ((c32 << 10) + c33) - 56613888;
                        }
                    }
                    if (c32 >= 0) {
                    }
                } else if (c32 >= 56320 && c32 < 57344) {
                    byte[] bArr11 = this.f8791p;
                    int i36 = this.f7700g;
                    this.f7700g = i36 + 1;
                    bArr11[i36] = 63;
                } else if (c32 >= 0) {
                    byte[] bArr12 = this.f8791p;
                    int i37 = this.f7700g;
                    this.f7700g = i37 + 1;
                    bArr12[i37] = 63;
                } else {
                    byte[] bArr13 = this.f8791p;
                    int i38 = this.f7700g;
                    int i39 = i38 + 1;
                    this.f7700g = i39;
                    bArr13[i38] = (byte) ((c32 >> 18) | 240);
                    int i41 = i38 + 2;
                    this.f7700g = i41;
                    bArr13[i39] = (byte) (((c32 >> 12) & 63) | 128);
                    int i42 = i38 + 3;
                    this.f7700g = i42;
                    bArr13[i41] = (byte) ((63 & (c32 >> 6)) | 128);
                    this.f7700g = i38 + 4;
                    bArr13[i42] = (byte) ((c32 & 63) | 128);
                    i11++;
                }
            } else if (c32 != 92) {
                switch (c32) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        byte[] bArr14 = this.f8791p;
                        int i43 = this.f7700g;
                        int i44 = i43 + 1;
                        this.f7700g = i44;
                        bArr14[i43] = 92;
                        int i45 = i43 + 2;
                        this.f7700g = i45;
                        bArr14[i44] = 117;
                        int i46 = i43 + 3;
                        this.f7700g = i46;
                        bArr14[i45] = 48;
                        int i47 = i43 + 4;
                        this.f7700g = i47;
                        bArr14[i46] = 48;
                        int i48 = i43 + 5;
                        this.f7700g = i48;
                        bArr14[i47] = 48;
                        this.f7700g = i43 + 6;
                        bArr14[i48] = (byte) (c32 + 48);
                        break;
                    case 8:
                        byte[] bArr15 = this.f8791p;
                        int i49 = this.f7700g;
                        int i51 = i49 + 1;
                        this.f7700g = i51;
                        bArr15[i49] = 92;
                        this.f7700g = i49 + 2;
                        bArr15[i51] = 98;
                        break;
                    case 9:
                        byte[] bArr16 = this.f8791p;
                        int i52 = this.f7700g;
                        int i53 = i52 + 1;
                        this.f7700g = i53;
                        bArr16[i52] = 92;
                        this.f7700g = i52 + 2;
                        bArr16[i53] = 116;
                        break;
                    case 10:
                        byte[] bArr17 = this.f8791p;
                        int i54 = this.f7700g;
                        int i55 = i54 + 1;
                        this.f7700g = i55;
                        bArr17[i54] = 92;
                        this.f7700g = i54 + 2;
                        bArr17[i55] = 110;
                        break;
                    case 11:
                    case 14:
                    case 15:
                        byte[] bArr18 = this.f8791p;
                        int i56 = this.f7700g;
                        int i57 = i56 + 1;
                        this.f7700g = i57;
                        bArr18[i56] = 92;
                        int i58 = i56 + 2;
                        this.f7700g = i58;
                        bArr18[i57] = 117;
                        int i59 = i56 + 3;
                        this.f7700g = i59;
                        bArr18[i58] = 48;
                        int i61 = i56 + 4;
                        this.f7700g = i61;
                        bArr18[i59] = 48;
                        int i62 = i56 + 5;
                        this.f7700g = i62;
                        bArr18[i61] = 48;
                        this.f7700g = i56 + 6;
                        bArr18[i62] = (byte) (c32 + 87);
                        break;
                    case 12:
                        byte[] bArr19 = this.f8791p;
                        int i63 = this.f7700g;
                        int i64 = i63 + 1;
                        this.f7700g = i64;
                        bArr19[i63] = 92;
                        this.f7700g = i63 + 2;
                        bArr19[i64] = 102;
                        break;
                    case 13:
                        byte[] bArr20 = this.f8791p;
                        int i65 = this.f7700g;
                        int i66 = i65 + 1;
                        this.f7700g = i66;
                        bArr20[i65] = 92;
                        this.f7700g = i65 + 2;
                        bArr20[i66] = 114;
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
                        byte[] bArr21 = this.f8791p;
                        int i67 = this.f7700g;
                        int i68 = i67 + 1;
                        this.f7700g = i68;
                        bArr21[i67] = 92;
                        int i69 = i67 + 2;
                        this.f7700g = i69;
                        bArr21[i68] = 117;
                        int i71 = i67 + 3;
                        this.f7700g = i71;
                        bArr21[i69] = 48;
                        int i72 = i67 + 4;
                        this.f7700g = i72;
                        bArr21[i71] = 48;
                        int i73 = i67 + 5;
                        this.f7700g = i73;
                        bArr21[i72] = 49;
                        this.f7700g = i67 + 6;
                        bArr21[i73] = (byte) (c32 + 32);
                        break;
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                        byte[] bArr22 = this.f8791p;
                        int i74 = this.f7700g;
                        int i75 = i74 + 1;
                        this.f7700g = i75;
                        bArr22[i74] = 92;
                        int i76 = i74 + 2;
                        this.f7700g = i76;
                        bArr22[i75] = 117;
                        int i77 = i74 + 3;
                        this.f7700g = i77;
                        bArr22[i76] = 48;
                        int i78 = i74 + 4;
                        this.f7700g = i78;
                        bArr22[i77] = 48;
                        int i79 = i74 + 5;
                        this.f7700g = i79;
                        bArr22[i78] = 49;
                        this.f7700g = i74 + 6;
                        bArr22[i79] = (byte) (c32 + 71);
                        break;
                    default:
                        char c34 = this.f7705l;
                        if (c32 != c34) {
                            byte[] bArr23 = this.f8791p;
                            int i81 = this.f7700g;
                            this.f7700g = i81 + 1;
                            bArr23[i81] = (byte) c32;
                            break;
                        } else {
                            byte[] bArr24 = this.f8791p;
                            int i82 = this.f7700g;
                            int i83 = i82 + 1;
                            this.f7700g = i83;
                            bArr24[i82] = 92;
                            this.f7700g = i82 + 2;
                            bArr24[i83] = (byte) c34;
                            break;
                        }
                }
            } else {
                byte[] bArr25 = this.f8791p;
                int i84 = this.f7700g;
                int i85 = i84 + 1;
                this.f7700g = i85;
                bArr25[i84] = 92;
                this.f7700g = i84 + 2;
                bArr25[i85] = 92;
            }
            i11++;
        }
        byte[] bArr26 = this.f8791p;
        int i86 = this.f7700g;
        this.f7700g = i86 + 1;
        bArr26[i86] = (byte) this.f7705l;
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
    public void mo10312r2(char[] cArr, int i11, int i12, boolean z11) {
        char c11;
        char c12;
        int i13 = 0;
        boolean z12 = (this.f7694a.f7718k & JSONWriter.Feature.EscapeNoneAscii.mask) != 0;
        int length = this.f7700g + (cArr.length * 3) + 2;
        if (z12) {
            length += i12 * 3;
        }
        byte[] bArr = this.f8791p;
        if (length - bArr.length > 0) {
            int length2 = bArr.length;
            int i14 = length2 + (length2 >> 1);
            if (i14 - length >= 0) {
                length = i14;
            }
            if (length - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f8791p = Arrays.copyOf(bArr, length);
        }
        if (z11) {
            byte[] bArr2 = this.f8791p;
            int i15 = this.f7700g;
            this.f7700g = i15 + 1;
            bArr2[i15] = (byte) this.f7705l;
        }
        while (true) {
            int i16 = i13 + 8;
            if (i16 > i12) {
                break;
            }
            char c13 = cArr[i13];
            char c14 = cArr[i13 + 1];
            char c15 = cArr[i13 + 2];
            char c16 = cArr[i13 + 3];
            char c17 = cArr[i13 + 4];
            char c18 = cArr[i13 + 5];
            char c19 = cArr[i13 + 6];
            char c21 = cArr[i13 + 7];
            char c22 = this.f7705l;
            if (c13 == c22 || c14 == c22 || c15 == c22 || c16 == c22 || c17 == c22 || c18 == c22 || c19 == c22 || c21 == c22 || c13 == '\\' || c14 == '\\' || c15 == '\\' || c16 == '\\' || c17 == '\\' || c18 == '\\' || c19 == '\\' || c21 == '\\' || c13 < ' ' || c14 < ' ' || c15 < ' ' || c16 < ' ' || c17 < ' ' || c18 < ' ' || c19 < ' ' || c21 < ' ' || c13 > 127 || c14 > 127 || c15 > 127 || c16 > 127 || c17 > 127 || c18 > 127 || c19 > 127 || c21 > 127) {
                break;
            }
            byte[] bArr3 = this.f8791p;
            int i17 = this.f7700g;
            bArr3[i17] = (byte) c13;
            bArr3[i17 + 1] = (byte) c14;
            bArr3[i17 + 2] = (byte) c15;
            bArr3[i17 + 3] = (byte) c16;
            bArr3[i17 + 4] = (byte) c17;
            bArr3[i17 + 5] = (byte) c18;
            bArr3[i17 + 6] = (byte) c19;
            bArr3[i17 + 7] = (byte) c21;
            this.f7700g = i17 + 8;
            i13 = i16;
        }
        while (true) {
            int i18 = i13 + 4;
            if (i18 > i12) {
                break;
            }
            char c23 = cArr[i13];
            char c24 = cArr[i13 + 1];
            char c25 = cArr[i13 + 2];
            char c26 = cArr[i13 + 3];
            char c27 = this.f7705l;
            if (c23 == c27 || c24 == c27 || c25 == c27 || c26 == c27 || c23 == '\\' || c24 == '\\' || c25 == '\\' || c26 == '\\' || c23 < ' ' || c24 < ' ' || c25 < ' ' || c26 < ' ' || c23 > 127 || c24 > 127 || c25 > 127 || c26 > 127) {
                break;
            }
            byte[] bArr4 = this.f8791p;
            int i19 = this.f7700g;
            bArr4[i19] = (byte) c23;
            bArr4[i19 + 1] = (byte) c24;
            bArr4[i19 + 2] = (byte) c25;
            bArr4[i19 + 3] = (byte) c26;
            this.f7700g = i19 + 4;
            i13 = i18;
        }
        int i21 = i13 + 2;
        if (i21 <= i12) {
            char c28 = cArr[i13];
            char c29 = cArr[i13 + 1];
            char c31 = this.f7705l;
            if (c28 != c31 && c29 != c31 && c28 != '\\' && c29 != '\\' && c28 >= ' ' && c29 >= ' ' && c28 <= 127 && c29 <= 127) {
                byte[] bArr5 = this.f8791p;
                int i22 = this.f7700g;
                bArr5[i22] = (byte) c28;
                bArr5[i22 + 1] = (byte) c29;
                this.f7700g = i22 + 2;
                i13 = i21;
            }
        }
        if (i13 + 1 == i12 && (c11 = cArr[i13]) != (c12 = this.f7705l) && c11 != '\\' && c11 >= ' ' && c11 <= 127) {
            byte[] bArr6 = this.f8791p;
            int i23 = this.f7700g;
            int i24 = i23 + 1;
            this.f7700g = i24;
            bArr6[i23] = (byte) c11;
            if (z11) {
                this.f7700g = i23 + 2;
                bArr6[i24] = (byte) c12;
                return;
            }
            return;
        }
        while (i13 < i12) {
            char c32 = cArr[i13];
            if (c32 < 0 || c32 > 127) {
                if (z12) {
                    byte[] bArr7 = this.f8791p;
                    int i25 = this.f7700g;
                    int i26 = i25 + 1;
                    this.f7700g = i26;
                    bArr7[i25] = 92;
                    int i27 = i25 + 2;
                    this.f7700g = i27;
                    bArr7[i26] = 117;
                    int i28 = i25 + 3;
                    this.f7700g = i28;
                    char[] cArr2 = JSONWriter.f7693n;
                    bArr7[i27] = (byte) cArr2[(c32 >>> 12) & 15];
                    int i29 = i25 + 4;
                    this.f7700g = i29;
                    bArr7[i28] = (byte) cArr2[(c32 >>> 8) & 15];
                    int i31 = i25 + 5;
                    this.f7700g = i31;
                    bArr7[i29] = (byte) cArr2[(c32 >>> 4) & 15];
                    this.f7700g = i25 + 6;
                    bArr7[i31] = (byte) cArr2[c32 & 15];
                } else if (c32 < 55296 || c32 >= 57344) {
                    if (c32 > 2047) {
                        byte[] bArr8 = this.f8791p;
                        int i32 = this.f7700g;
                        int i33 = i32 + 1;
                        this.f7700g = i33;
                        bArr8[i32] = (byte) (((c32 >> 12) & 15) | 224);
                        int i34 = i32 + 2;
                        this.f7700g = i34;
                        bArr8[i33] = (byte) ((63 & (c32 >> 6)) | 128);
                        this.f7700g = i32 + 3;
                        bArr8[i34] = (byte) ((c32 & 63) | 128);
                    } else {
                        byte[] bArr9 = this.f8791p;
                        int i35 = this.f7700g;
                        int i36 = i35 + 1;
                        this.f7700g = i36;
                        bArr9[i35] = (byte) (((c32 >> 6) & 31) | 192);
                        this.f7700g = i35 + 2;
                        bArr9[i36] = (byte) ((c32 & 63) | 128);
                    }
                } else if (c32 >= 55296 && c32 < 56320) {
                    if (cArr.length - i13 < 2) {
                        c32 = -1;
                    } else {
                        char c33 = cArr[i13 + 1];
                        if (c33 < 56320 || c33 >= 57344) {
                            byte[] bArr10 = this.f8791p;
                            int i37 = this.f7700g;
                            this.f7700g = i37 + 1;
                            bArr10[i37] = 63;
                        } else {
                            c32 = ((c32 << 10) + c33) - 56613888;
                        }
                    }
                    if (c32 >= 0) {
                    }
                } else if (c32 >= 56320 && c32 < 57344) {
                    byte[] bArr11 = this.f8791p;
                    int i38 = this.f7700g;
                    this.f7700g = i38 + 1;
                    bArr11[i38] = 63;
                } else if (c32 >= 0) {
                    byte[] bArr12 = this.f8791p;
                    int i39 = this.f7700g;
                    this.f7700g = i39 + 1;
                    bArr12[i39] = 63;
                } else {
                    byte[] bArr13 = this.f8791p;
                    int i41 = this.f7700g;
                    int i42 = i41 + 1;
                    this.f7700g = i42;
                    bArr13[i41] = (byte) ((c32 >> 18) | 240);
                    int i43 = i41 + 2;
                    this.f7700g = i43;
                    bArr13[i42] = (byte) (((c32 >> 12) & 63) | 128);
                    int i44 = i41 + 3;
                    this.f7700g = i44;
                    bArr13[i43] = (byte) ((63 & (c32 >> 6)) | 128);
                    this.f7700g = i41 + 4;
                    bArr13[i44] = (byte) ((c32 & 63) | 128);
                    i13++;
                }
            } else if (c32 != 92) {
                switch (c32) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        byte[] bArr14 = this.f8791p;
                        int i45 = this.f7700g;
                        int i46 = i45 + 1;
                        this.f7700g = i46;
                        bArr14[i45] = 92;
                        int i47 = i45 + 2;
                        this.f7700g = i47;
                        bArr14[i46] = 117;
                        int i48 = i45 + 3;
                        this.f7700g = i48;
                        bArr14[i47] = 48;
                        int i49 = i45 + 4;
                        this.f7700g = i49;
                        bArr14[i48] = 48;
                        int i51 = i45 + 5;
                        this.f7700g = i51;
                        bArr14[i49] = 48;
                        this.f7700g = i45 + 6;
                        bArr14[i51] = (byte) (c32 + 48);
                        break;
                    case 8:
                        byte[] bArr15 = this.f8791p;
                        int i52 = this.f7700g;
                        int i53 = i52 + 1;
                        this.f7700g = i53;
                        bArr15[i52] = 92;
                        this.f7700g = i52 + 2;
                        bArr15[i53] = 98;
                        break;
                    case 9:
                        byte[] bArr16 = this.f8791p;
                        int i54 = this.f7700g;
                        int i55 = i54 + 1;
                        this.f7700g = i55;
                        bArr16[i54] = 92;
                        this.f7700g = i54 + 2;
                        bArr16[i55] = 116;
                        break;
                    case 10:
                        byte[] bArr17 = this.f8791p;
                        int i56 = this.f7700g;
                        int i57 = i56 + 1;
                        this.f7700g = i57;
                        bArr17[i56] = 92;
                        this.f7700g = i56 + 2;
                        bArr17[i57] = 110;
                        break;
                    case 11:
                    case 14:
                    case 15:
                        byte[] bArr18 = this.f8791p;
                        int i58 = this.f7700g;
                        int i59 = i58 + 1;
                        this.f7700g = i59;
                        bArr18[i58] = 92;
                        int i61 = i58 + 2;
                        this.f7700g = i61;
                        bArr18[i59] = 117;
                        int i62 = i58 + 3;
                        this.f7700g = i62;
                        bArr18[i61] = 48;
                        int i63 = i58 + 4;
                        this.f7700g = i63;
                        bArr18[i62] = 48;
                        int i64 = i58 + 5;
                        this.f7700g = i64;
                        bArr18[i63] = 48;
                        this.f7700g = i58 + 6;
                        bArr18[i64] = (byte) (c32 + 87);
                        break;
                    case 12:
                        byte[] bArr19 = this.f8791p;
                        int i65 = this.f7700g;
                        int i66 = i65 + 1;
                        this.f7700g = i66;
                        bArr19[i65] = 92;
                        this.f7700g = i65 + 2;
                        bArr19[i66] = 102;
                        break;
                    case 13:
                        byte[] bArr20 = this.f8791p;
                        int i67 = this.f7700g;
                        int i68 = i67 + 1;
                        this.f7700g = i68;
                        bArr20[i67] = 92;
                        this.f7700g = i67 + 2;
                        bArr20[i68] = 114;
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
                        byte[] bArr21 = this.f8791p;
                        int i69 = this.f7700g;
                        int i71 = i69 + 1;
                        this.f7700g = i71;
                        bArr21[i69] = 92;
                        int i72 = i69 + 2;
                        this.f7700g = i72;
                        bArr21[i71] = 117;
                        int i73 = i69 + 3;
                        this.f7700g = i73;
                        bArr21[i72] = 48;
                        int i74 = i69 + 4;
                        this.f7700g = i74;
                        bArr21[i73] = 48;
                        int i75 = i69 + 5;
                        this.f7700g = i75;
                        bArr21[i74] = 49;
                        this.f7700g = i69 + 6;
                        bArr21[i75] = (byte) (c32 + 32);
                        break;
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                        byte[] bArr22 = this.f8791p;
                        int i76 = this.f7700g;
                        int i77 = i76 + 1;
                        this.f7700g = i77;
                        bArr22[i76] = 92;
                        int i78 = i76 + 2;
                        this.f7700g = i78;
                        bArr22[i77] = 117;
                        int i79 = i76 + 3;
                        this.f7700g = i79;
                        bArr22[i78] = 48;
                        int i81 = i76 + 4;
                        this.f7700g = i81;
                        bArr22[i79] = 48;
                        int i82 = i76 + 5;
                        this.f7700g = i82;
                        bArr22[i81] = 49;
                        this.f7700g = i76 + 6;
                        bArr22[i82] = (byte) (c32 + 71);
                        break;
                    default:
                        char c34 = this.f7705l;
                        if (c32 != c34) {
                            byte[] bArr23 = this.f8791p;
                            int i83 = this.f7700g;
                            this.f7700g = i83 + 1;
                            bArr23[i83] = (byte) c32;
                            break;
                        } else {
                            byte[] bArr24 = this.f8791p;
                            int i84 = this.f7700g;
                            int i85 = i84 + 1;
                            this.f7700g = i85;
                            bArr24[i84] = 92;
                            this.f7700g = i84 + 2;
                            bArr24[i85] = (byte) c34;
                            break;
                        }
                }
            } else {
                byte[] bArr25 = this.f8791p;
                int i86 = this.f7700g;
                int i87 = i86 + 1;
                this.f7700g = i87;
                bArr25[i86] = 92;
                this.f7700g = i86 + 2;
                bArr25[i87] = 92;
            }
            i13++;
        }
        if (z11) {
            byte[] bArr26 = this.f8791p;
            int i88 = this.f7700g;
            this.f7700g = i88 + 1;
            bArr26[i88] = (byte) this.f7705l;
        }
    }

    public String toString() {
        return new String(this.f8791p, 0, this.f7700g, StandardCharsets.UTF_8);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: u1 */
    public void mo10320u1(char c11) {
        byte[] bArr = this.f8791p;
        int length = bArr.length + 8;
        if (length - bArr.length > 0) {
            int length2 = bArr.length;
            int i11 = length2 + (length2 >> 1);
            if (i11 - length >= 0) {
                length = i11;
            }
            if (length - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f8791p = Arrays.copyOf(bArr, length);
        }
        byte[] bArr2 = this.f8791p;
        int i12 = this.f7700g;
        int i13 = i12 + 1;
        this.f7700g = i13;
        char c12 = this.f7705l;
        bArr2[i12] = (byte) c12;
        if (c11 < 0 || c11 > 127) {
            if (c11 >= 55296 && c11 < 57344) {
                throw new JSONException("illegal char " + c11);
            }
            if (c11 > 2047) {
                int i14 = i12 + 2;
                this.f7700g = i14;
                bArr2[i13] = (byte) (((c11 >> '\f') & 15) | 224);
                int i15 = i12 + 3;
                this.f7700g = i15;
                bArr2[i14] = (byte) (((c11 >> 6) & 63) | 128);
                this.f7700g = i12 + 4;
                bArr2[i15] = (byte) ((c11 & '?') | 128);
            } else {
                int i16 = i12 + 2;
                this.f7700g = i16;
                bArr2[i13] = (byte) (((c11 >> 6) & 31) | 192);
                this.f7700g = i12 + 3;
                bArr2[i16] = (byte) ((c11 & '?') | 128);
            }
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
                    int i17 = i12 + 2;
                    this.f7700g = i17;
                    bArr2[i13] = 92;
                    int i18 = i12 + 3;
                    this.f7700g = i18;
                    bArr2[i17] = 117;
                    int i19 = i12 + 4;
                    this.f7700g = i19;
                    bArr2[i18] = 48;
                    int i21 = i12 + 5;
                    this.f7700g = i21;
                    bArr2[i19] = 48;
                    int i22 = i12 + 6;
                    this.f7700g = i22;
                    bArr2[i21] = 48;
                    this.f7700g = i12 + 7;
                    bArr2[i22] = (byte) (c11 + '0');
                    break;
                case '\b':
                    int i23 = i12 + 2;
                    this.f7700g = i23;
                    bArr2[i13] = 92;
                    this.f7700g = i12 + 3;
                    bArr2[i23] = 98;
                    break;
                case '\t':
                    int i24 = i12 + 2;
                    this.f7700g = i24;
                    bArr2[i13] = 92;
                    this.f7700g = i12 + 3;
                    bArr2[i24] = 116;
                    break;
                case '\n':
                    int i25 = i12 + 2;
                    this.f7700g = i25;
                    bArr2[i13] = 92;
                    this.f7700g = i12 + 3;
                    bArr2[i25] = 110;
                    break;
                case 11:
                case 14:
                case 15:
                    int i26 = i12 + 2;
                    this.f7700g = i26;
                    bArr2[i13] = 92;
                    int i27 = i12 + 3;
                    this.f7700g = i27;
                    bArr2[i26] = 117;
                    int i28 = i12 + 4;
                    this.f7700g = i28;
                    bArr2[i27] = 48;
                    int i29 = i12 + 5;
                    this.f7700g = i29;
                    bArr2[i28] = 48;
                    int i31 = i12 + 6;
                    this.f7700g = i31;
                    bArr2[i29] = 48;
                    this.f7700g = i12 + 7;
                    bArr2[i31] = (byte) (c11 + 'W');
                    break;
                case '\f':
                    int i32 = i12 + 2;
                    this.f7700g = i32;
                    bArr2[i13] = 92;
                    this.f7700g = i12 + 3;
                    bArr2[i32] = 102;
                    break;
                case '\r':
                    int i33 = i12 + 2;
                    this.f7700g = i33;
                    bArr2[i13] = 92;
                    this.f7700g = i12 + 3;
                    bArr2[i33] = 114;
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
                    int i34 = i12 + 2;
                    this.f7700g = i34;
                    bArr2[i13] = 92;
                    int i35 = i12 + 3;
                    this.f7700g = i35;
                    bArr2[i34] = 117;
                    int i36 = i12 + 4;
                    this.f7700g = i36;
                    bArr2[i35] = 48;
                    int i37 = i12 + 5;
                    this.f7700g = i37;
                    bArr2[i36] = 48;
                    int i38 = i12 + 6;
                    this.f7700g = i38;
                    bArr2[i37] = 49;
                    this.f7700g = i12 + 7;
                    bArr2[i38] = (byte) (c11 + C34207e.f129636e);
                    break;
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                    int i39 = i12 + 2;
                    this.f7700g = i39;
                    bArr2[i13] = 92;
                    int i41 = i12 + 3;
                    this.f7700g = i41;
                    bArr2[i39] = 117;
                    int i42 = i12 + 4;
                    this.f7700g = i42;
                    bArr2[i41] = 48;
                    int i43 = i12 + 5;
                    this.f7700g = i43;
                    bArr2[i42] = 48;
                    int i44 = i12 + 6;
                    this.f7700g = i44;
                    bArr2[i43] = 49;
                    this.f7700g = i12 + 7;
                    bArr2[i44] = (byte) (c11 + 'G');
                    break;
                default:
                    if (c11 != c12) {
                        this.f7700g = i12 + 2;
                        bArr2[i13] = (byte) c11;
                        break;
                    } else {
                        int i45 = i12 + 2;
                        this.f7700g = i45;
                        bArr2[i13] = 92;
                        this.f7700g = i12 + 3;
                        bArr2[i45] = (byte) c12;
                        break;
                    }
            }
        } else {
            int i46 = i12 + 2;
            this.f7700g = i46;
            bArr2[i13] = 92;
            this.f7700g = i12 + 3;
            bArr2[i46] = 92;
        }
        int i47 = this.f7700g;
        this.f7700g = i47 + 1;
        bArr2[i47] = (byte) c12;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: u2 */
    public void mo10321u2(int i11, int i12, int i13) {
        m11038z2(this.f7700g + 10);
        byte[] bArr = this.f8791p;
        int i14 = this.f7700g;
        char c11 = this.f7705l;
        bArr[i14] = (byte) c11;
        bArr[i14 + 1] = (byte) ((i11 / 10) + 48);
        bArr[i14 + 2] = (byte) ((i11 % 10) + 48);
        bArr[i14 + 3] = 58;
        bArr[i14 + 4] = (byte) ((i12 / 10) + 48);
        bArr[i14 + 5] = (byte) ((i12 % 10) + 48);
        bArr[i14 + 6] = 58;
        bArr[i14 + 7] = (byte) ((i13 / 10) + 48);
        bArr[i14 + 8] = (byte) ((i13 % 10) + 48);
        bArr[i14 + 9] = (byte) c11;
        this.f7700g = i14 + 10;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: v */
    public byte[] mo10322v() {
        return Arrays.copyOf(this.f8791p, this.f7700g);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: v1 */
    public void mo10324v1() {
        int i11 = this.f7700g;
        byte[] bArr = this.f8791p;
        if (i11 == bArr.length) {
            int i12 = i11 + 1;
            int length = bArr.length;
            int i13 = length + (length >> 1);
            if (i13 - i12 >= 0) {
                i12 = i13;
            }
            if (i12 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f8791p = Arrays.copyOf(bArr, i12);
        }
        byte[] bArr2 = this.f8791p;
        int i14 = this.f7700g;
        this.f7700g = i14 + 1;
        bArr2[i14] = 58;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: x1 */
    public void mo10330x1(int i11, int i12, int i13, int i14, int i15, int i16) {
        m11038z2(this.f7700g + 16);
        byte[] bArr = this.f8791p;
        int i17 = this.f7700g;
        int i18 = i17 + 1;
        this.f7700g = i18;
        char c11 = this.f7705l;
        bArr[i17] = (byte) c11;
        int i19 = i17 + 2;
        this.f7700g = i19;
        bArr[i18] = (byte) ((i11 / 1000) + 48);
        int i21 = i17 + 3;
        this.f7700g = i21;
        bArr[i19] = (byte) (((i11 / 100) % 10) + 48);
        int i22 = i17 + 4;
        this.f7700g = i22;
        bArr[i21] = (byte) (((i11 / 10) % 10) + 48);
        int i23 = i17 + 5;
        this.f7700g = i23;
        bArr[i22] = (byte) ((i11 % 10) + 48);
        int i24 = i17 + 6;
        this.f7700g = i24;
        bArr[i23] = (byte) ((i12 / 10) + 48);
        int i25 = i17 + 7;
        this.f7700g = i25;
        bArr[i24] = (byte) ((i12 % 10) + 48);
        int i26 = i17 + 8;
        this.f7700g = i26;
        bArr[i25] = (byte) ((i13 / 10) + 48);
        int i27 = i17 + 9;
        this.f7700g = i27;
        bArr[i26] = (byte) ((i13 % 10) + 48);
        int i28 = i17 + 10;
        this.f7700g = i28;
        bArr[i27] = (byte) ((i14 / 10) + 48);
        int i29 = i17 + 11;
        this.f7700g = i29;
        bArr[i28] = (byte) ((i14 % 10) + 48);
        int i31 = i17 + 12;
        this.f7700g = i31;
        bArr[i29] = (byte) ((i15 / 10) + 48);
        int i32 = i17 + 13;
        this.f7700g = i32;
        bArr[i31] = (byte) ((i15 % 10) + 48);
        int i33 = i17 + 14;
        this.f7700g = i33;
        bArr[i32] = (byte) ((i16 / 10) + 48);
        int i34 = i17 + 15;
        this.f7700g = i34;
        bArr[i33] = (byte) ((i16 % 10) + 48);
        this.f7700g = i17 + 16;
        bArr[i34] = (byte) c11;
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
        m11038z2(this.f7700g + 38);
        byte[] bArr = this.f8791p;
        int i11 = this.f7700g;
        this.f7700g = i11 + 1;
        bArr[i11] = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
        m11037A2(leastSignificantBits, bArr, i11 + 25, 12);
        m11037A2(leastSignificantBits >>> 48, this.f8791p, this.f7700g + 19, 4);
        m11037A2(mostSignificantBits, this.f8791p, this.f7700g + 14, 4);
        m11037A2(mostSignificantBits >>> 16, this.f8791p, this.f7700g + 9, 4);
        m11037A2(mostSignificantBits >>> 32, this.f8791p, this.f7700g, 8);
        byte[] bArr2 = this.f8791p;
        int i12 = this.f7700g;
        bArr2[i12 + 23] = 45;
        bArr2[i12 + 18] = 45;
        bArr2[i12 + 13] = 45;
        bArr2[i12 + 8] = 45;
        this.f7700g = i12 + 37;
        bArr2[i12 + 36] = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: y1 */
    public void mo10333y1(int i11, int i12, int i13, int i14, int i15, int i16) {
        m11038z2(this.f7700g + 21);
        byte[] bArr = this.f8791p;
        int i17 = this.f7700g;
        int i18 = i17 + 1;
        this.f7700g = i18;
        char c11 = this.f7705l;
        bArr[i17] = (byte) c11;
        int i19 = i17 + 2;
        this.f7700g = i19;
        bArr[i18] = (byte) ((i11 / 1000) + 48);
        int i21 = i17 + 3;
        this.f7700g = i21;
        bArr[i19] = (byte) (((i11 / 100) % 10) + 48);
        int i22 = i17 + 4;
        this.f7700g = i22;
        bArr[i21] = (byte) (((i11 / 10) % 10) + 48);
        int i23 = i17 + 5;
        this.f7700g = i23;
        bArr[i22] = (byte) ((i11 % 10) + 48);
        int i24 = i17 + 6;
        this.f7700g = i24;
        bArr[i23] = 45;
        int i25 = i17 + 7;
        this.f7700g = i25;
        bArr[i24] = (byte) ((i12 / 10) + 48);
        int i26 = i17 + 8;
        this.f7700g = i26;
        bArr[i25] = (byte) ((i12 % 10) + 48);
        int i27 = i17 + 9;
        this.f7700g = i27;
        bArr[i26] = 45;
        int i28 = i17 + 10;
        this.f7700g = i28;
        bArr[i27] = (byte) ((i13 / 10) + 48);
        int i29 = i17 + 11;
        this.f7700g = i29;
        bArr[i28] = (byte) ((i13 % 10) + 48);
        int i31 = i17 + 12;
        this.f7700g = i31;
        bArr[i29] = ISO7816.INS_VERIFY_20;
        int i32 = i17 + 13;
        this.f7700g = i32;
        bArr[i31] = (byte) ((i14 / 10) + 48);
        int i33 = i17 + 14;
        this.f7700g = i33;
        bArr[i32] = (byte) ((i14 % 10) + 48);
        int i34 = i17 + 15;
        this.f7700g = i34;
        bArr[i33] = 58;
        int i35 = i17 + 16;
        this.f7700g = i35;
        bArr[i34] = (byte) ((i15 / 10) + 48);
        int i36 = i17 + 17;
        this.f7700g = i36;
        bArr[i35] = (byte) ((i15 % 10) + 48);
        int i37 = i17 + 18;
        this.f7700g = i37;
        bArr[i36] = 58;
        int i38 = i17 + 19;
        this.f7700g = i38;
        bArr[i37] = (byte) ((i16 / 10) + 48);
        int i39 = i17 + 20;
        this.f7700g = i39;
        bArr[i38] = (byte) ((i16 % 10) + 48);
        this.f7700g = i17 + 21;
        bArr[i39] = (byte) c11;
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
        m11038z2(this.f7700g + i11);
        byte[] bArr = this.f8791p;
        int i12 = this.f7700g;
        bArr[i12] = (byte) this.f7705l;
        Arrays.fill(bArr, i12 + 1, (i12 + i11) - 1, (byte) 48);
        C4281z.m11260f(year, this.f7700g + iM11266l + 1, this.f8791p);
        byte[] bArr2 = this.f8791p;
        int i13 = this.f7700g;
        bArr2[i13 + iM11266l + 1] = 45;
        C4281z.m11260f(monthValue, i13 + iM11266l + 4, bArr2);
        byte[] bArr3 = this.f8791p;
        int i14 = this.f7700g;
        bArr3[i14 + iM11266l + 4] = 45;
        C4281z.m11260f(dayOfMonth, i14 + iM11266l + 7, bArr3);
        byte[] bArr4 = this.f8791p;
        int i15 = this.f7700g;
        bArr4[i15 + iM11266l + 7] = 84;
        C4281z.m11260f(hour, i15 + iM11266l + 10, bArr4);
        byte[] bArr5 = this.f8791p;
        int i16 = this.f7700g;
        bArr5[i16 + iM11266l + 10] = 58;
        C4281z.m11260f(minute, i16 + iM11266l + 13, bArr5);
        byte[] bArr6 = this.f8791p;
        int i17 = this.f7700g;
        bArr6[i17 + iM11266l + 13] = 58;
        C4281z.m11260f(second, i17 + iM11266l + 16, bArr6);
        if (nano != 0) {
            byte[] bArr7 = this.f8791p;
            bArr7[iM11266l + this.f7700g + 16] = 46;
            C4281z.m11260f(nano, ((r2 + i11) - 1) - length, bArr7);
        }
        if (length == 1) {
            this.f8791p[(this.f7700g + i11) - 2] = 90;
        } else {
            this.f8791p[((this.f7700g + i11) - length) - 1] = 91;
            id2.getBytes(0, id2.length(), this.f8791p, (this.f7700g + i11) - length);
            this.f8791p[(this.f7700g + i11) - 2] = 93;
        }
        byte[] bArr8 = this.f8791p;
        int i18 = this.f7700g;
        bArr8[(i18 + i11) - 1] = (byte) this.f7705l;
        this.f7700g = i18 + i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0017  */
    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: z1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo10336z1(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, boolean z11) {
        int i19;
        if (i17 != 0) {
            C4281z.m11266l(i17);
        }
        if (i17 == 0) {
            i19 = 0;
        } else if (i17 >= 10) {
            i19 = i17 % 100 == 0 ? 2 : i17 % 10 == 0 ? 3 : 4;
        }
        int i21 = z11 ? i18 == 0 ? 1 : 6 : 0;
        int i22 = i18 / 3600;
        int i23 = i19 + 21 + i21;
        m11038z2(this.f7700g + i23);
        byte[] bArr = this.f8791p;
        int i24 = this.f7700g;
        bArr[i24] = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
        bArr[i24 + 1] = (byte) ((i11 / 1000) + 48);
        bArr[i24 + 2] = (byte) (((i11 / 100) % 10) + 48);
        bArr[i24 + 3] = (byte) (((i11 / 10) % 10) + 48);
        bArr[i24 + 4] = (byte) ((i11 % 10) + 48);
        bArr[i24 + 5] = 45;
        bArr[i24 + 6] = (byte) ((i12 / 10) + 48);
        bArr[i24 + 7] = (byte) ((i12 % 10) + 48);
        bArr[i24 + 8] = 45;
        bArr[i24 + 9] = (byte) ((i13 / 10) + 48);
        bArr[i24 + 10] = (byte) ((i13 % 10) + 48);
        bArr[i24 + 11] = z11 ? (byte) 84 : ISO7816.INS_VERIFY_20;
        bArr[i24 + 12] = (byte) ((i14 / 10) + 48);
        bArr[i24 + 13] = (byte) ((i14 % 10) + 48);
        bArr[i24 + 14] = 58;
        bArr[i24 + 15] = (byte) ((i15 / 10) + 48);
        bArr[i24 + 16] = (byte) ((i15 % 10) + 48);
        bArr[i24 + 17] = 58;
        bArr[i24 + 18] = (byte) ((i16 / 10) + 48);
        bArr[i24 + 19] = (byte) ((i16 % 10) + 48);
        if (i19 > 0) {
            bArr[i24 + 20] = 46;
            Arrays.fill(bArr, i24 + 21, i24 + 20 + i19, (byte) 48);
            if (i17 < 10) {
                C4281z.m11260f(i17, this.f7700g + 20 + i19, this.f8791p);
            } else if (i17 % 100 == 0) {
                C4281z.m11260f(i17 / 100, this.f7700g + 20 + i19, this.f8791p);
            } else if (i17 % 10 == 0) {
                C4281z.m11260f(i17 / 10, this.f7700g + 20 + i19, this.f8791p);
            } else {
                C4281z.m11260f(i17, this.f7700g + 20 + i19, this.f8791p);
            }
        }
        if (z11) {
            if (i18 == 0) {
                this.f8791p[this.f7700g + 20 + i19] = 90;
            } else {
                int iAbs = Math.abs(i22);
                if (i22 >= 0) {
                    this.f8791p[this.f7700g + 20 + i19] = 43;
                } else {
                    this.f8791p[this.f7700g + 20 + i19] = 45;
                }
                byte[] bArr2 = this.f8791p;
                int i25 = this.f7700g;
                bArr2[i25 + 20 + i19 + 1] = 48;
                C4281z.m11260f(iAbs, i25 + 20 + i19 + 3, bArr2);
                byte[] bArr3 = this.f8791p;
                int i26 = this.f7700g;
                bArr3[i26 + 20 + i19 + 3] = 58;
                bArr3[i26 + 20 + i19 + 4] = 48;
                int i27 = (i18 - (i22 * 3600)) / 60;
                if (i27 < 0) {
                    i27 = -i27;
                }
                C4281z.m11260f(i27, i26 + 20 + i19 + i21, bArr3);
            }
        }
        byte[] bArr4 = this.f8791p;
        int i28 = this.f7700g;
        bArr4[(i28 + i23) - 1] = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
        this.f7700g = i28 + i23;
    }

    /* renamed from: z2 */
    public void m11038z2(int i11) {
        byte[] bArr = this.f8791p;
        if (i11 - bArr.length > 0) {
            int length = bArr.length;
            int i12 = length + (length >> 1);
            if (i12 - i11 >= 0) {
                i11 = i12;
            }
            if (i11 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f8791p = Arrays.copyOf(bArr, i11);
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
            m11038z2(i12);
            if (z11) {
                byte[] bArr = this.f8791p;
                int i13 = this.f7700g;
                this.f7700g = i13 + 1;
                bArr[i13] = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
            }
            int iM11159a = this.f7700g + C4255k0.m11159a(d11, this.f8791p, this.f7700g);
            this.f7700g = iM11159a;
            if (z11) {
                byte[] bArr2 = this.f8791p;
                this.f7700g = iM11159a + 1;
                bArr2[iM11159a] = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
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
            m11038z2(i12);
            if (z11) {
                byte[] bArr = this.f8791p;
                int i13 = this.f7700g;
                this.f7700g = i13 + 1;
                bArr[i13] = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
            }
            int iM11163a = this.f7700g + C4257l0.m11163a(f11, this.f8791p, this.f7700g);
            this.f7700g = iM11163a;
            if (z11) {
                byte[] bArr2 = this.f8791p;
                this.f7700g = iM11163a + 1;
                bArr2[iM11163a] = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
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
        m11038z2(this.f7700g + i11);
        byte[] bArr = this.f8791p;
        int i12 = this.f7700g;
        bArr[i12] = (byte) this.f7705l;
        Arrays.fill(bArr, i12 + 1, (i12 + i11) - 1, (byte) 48);
        C4281z.m11260f(year, this.f7700g + iM11266l + 1, this.f8791p);
        byte[] bArr2 = this.f8791p;
        int i13 = this.f7700g;
        bArr2[i13 + iM11266l + 1] = 45;
        C4281z.m11260f(monthValue, i13 + iM11266l + 4, bArr2);
        byte[] bArr3 = this.f8791p;
        int i14 = this.f7700g;
        bArr3[i14 + iM11266l + 4] = 45;
        C4281z.m11260f(dayOfMonth, i14 + iM11266l + 7, bArr3);
        byte[] bArr4 = this.f8791p;
        int i15 = this.f7700g;
        bArr4[(i15 + i11) - 1] = (byte) this.f7705l;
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
        m11038z2(this.f7700g + i12);
        byte[] bArr = this.f8791p;
        int i13 = this.f7700g;
        bArr[i13] = (byte) this.f7705l;
        Arrays.fill(bArr, i13 + 1, (i13 + i12) - 1, (byte) 48);
        C4281z.m11260f(year, this.f7700g + iM11266l + 1, this.f8791p);
        byte[] bArr2 = this.f8791p;
        int i14 = this.f7700g;
        bArr2[i14 + iM11266l + 1] = 45;
        C4281z.m11260f(monthValue, i14 + iM11266l + 4, bArr2);
        byte[] bArr3 = this.f8791p;
        int i15 = this.f7700g;
        bArr3[i15 + iM11266l + 4] = 45;
        C4281z.m11260f(dayOfMonth, i15 + iM11266l + 7, bArr3);
        byte[] bArr4 = this.f8791p;
        int i16 = this.f7700g;
        bArr4[i16 + iM11266l + 7] = ISO7816.INS_VERIFY_20;
        C4281z.m11260f(hour, i16 + iM11266l + 10, bArr4);
        byte[] bArr5 = this.f8791p;
        int i17 = this.f7700g;
        bArr5[i17 + iM11266l + 10] = 58;
        C4281z.m11260f(minute, i17 + iM11266l + 13, bArr5);
        byte[] bArr6 = this.f8791p;
        int i18 = this.f7700g;
        bArr6[i18 + iM11266l + 13] = 58;
        C4281z.m11260f(second, i18 + iM11266l + 16, bArr6);
        if (nano != 0) {
            byte[] bArr7 = this.f8791p;
            bArr7[iM11266l + this.f7700g + 16] = 46;
            C4281z.m11260f(nano, (r1 + i12) - 1, bArr7);
        }
        byte[] bArr8 = this.f8791p;
        int i19 = this.f7700g;
        bArr8[(i19 + i12) - 1] = (byte) this.f7705l;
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
        m11038z2(this.f7700g + i12);
        byte[] bArr = this.f8791p;
        int i13 = this.f7700g;
        bArr[i13] = (byte) this.f7705l;
        Arrays.fill(bArr, i13 + 1, (i13 + i12) - 1, (byte) 48);
        C4281z.m11260f(hour, this.f7700g + 3, this.f8791p);
        byte[] bArr2 = this.f8791p;
        int i14 = this.f7700g;
        bArr2[i14 + 3] = 58;
        C4281z.m11260f(minute, i14 + 6, bArr2);
        byte[] bArr3 = this.f8791p;
        int i15 = this.f7700g;
        bArr3[i15 + 6] = 58;
        C4281z.m11260f(second, i15 + 9, bArr3);
        if (i11 != 0) {
            byte[] bArr4 = this.f8791p;
            bArr4[this.f7700g + 9] = 46;
            C4281z.m11260f(i11, (r1 + i12) - 1, bArr4);
        }
        byte[] bArr5 = this.f8791p;
        int i16 = this.f7700g;
        bArr5[(i16 + i12) - 1] = (byte) this.f7705l;
        this.f7700g = i16 + i12;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: k2 */
    public void mo10289k2(String str) {
        char[] charArray = str.toCharArray();
        int length = this.f7700g + (charArray.length * 3);
        byte[] bArr = this.f8791p;
        if (length - bArr.length > 0) {
            int length2 = bArr.length;
            int i11 = length2 + (length2 >> 1);
            if (i11 - length >= 0) {
                length = i11;
            }
            if (length - this.f7706m <= 0) {
                this.f8791p = Arrays.copyOf(bArr, length);
            } else {
                throw new OutOfMemoryError();
            }
        }
        for (char c11 : charArray) {
            if (c11 >= 1 && c11 <= 127) {
                byte[] bArr2 = this.f8791p;
                int i12 = this.f7700g;
                this.f7700g = i12 + 1;
                bArr2[i12] = (byte) c11;
            } else if (c11 > 2047) {
                byte[] bArr3 = this.f8791p;
                int i13 = this.f7700g;
                int i14 = i13 + 1;
                this.f7700g = i14;
                bArr3[i13] = (byte) (((c11 >> '\f') & 15) | 224);
                int i15 = i13 + 2;
                this.f7700g = i15;
                bArr3[i14] = (byte) (((c11 >> 6) & 63) | 128);
                this.f7700g = i13 + 3;
                bArr3[i15] = (byte) ((c11 & '?') | 128);
            } else {
                byte[] bArr4 = this.f8791p;
                int i16 = this.f7700g;
                int i17 = i16 + 1;
                this.f7700g = i17;
                bArr4[i16] = (byte) (((c11 >> 6) & 31) | 192);
                this.f7700g = i16 + 2;
                bArr4[i17] = (byte) ((c11 & '?') | 128);
            }
        }
    }
}
