package com.alibaba.fastjson2;

import anet.channel.util.ErrorConstant;
import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.reader.InterfaceC4144u3;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.util.C4237b0;
import com.alibaba.fastjson2.util.C4271s0;
import com.alibaba.fastjson2.util.C4272t;
import com.alibaba.fastjson2.util.C4273t0;
import com.alibaba.fastjson2.util.C4279x;
import com.alibaba.fastjson2.util.C4281z;
import com.baidu.entity.p132pb.PoiResult;
import com.huawei.hms.framework.common.ExceptionCode;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import io.noties.markwon.ext.latex.C34207e;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Supplier;
import okhttp3.internal.p819ws.WebSocketProtocol;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.i1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3875i1 extends JSONReader {

    /* renamed from: Y */
    public static Charset f7777Y;

    /* renamed from: N */
    public final byte[] f7778N;

    /* renamed from: O */
    public final int f7779O;

    /* renamed from: P */
    public final int f7780P;

    /* renamed from: Q */
    public byte f7781Q;

    /* renamed from: R */
    public int f7782R;

    /* renamed from: S */
    public byte f7783S;

    /* renamed from: T */
    public int f7784T;

    /* renamed from: U */
    public byte[] f7785U;

    /* renamed from: V */
    public final int f7786V;

    /* renamed from: W */
    public final InterfaceC4233u2 f7787W;

    /* renamed from: X */
    public long[] f7788X;

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: S0 */
    public boolean mo10062S0() {
        return true;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: s1 */
    public boolean mo10150s1() {
        return false;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: w2 */
    public Integer mo10164w2() {
        this.f7650h = false;
        int iMo10167x2 = mo10167x2();
        if (this.f7650h) {
            return null;
        }
        return Integer.valueOf(iMo10167x2);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: A2 */
    public LocalDate mo10027A2() {
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        byte b11 = bArr[i11];
        if (b11 == -87) {
            int i12 = i11 + 2;
            this.f7645c = i12;
            int i13 = bArr[i11 + 1] << 8;
            int i14 = i11 + 3;
            this.f7645c = i14;
            int i15 = i13 + (bArr[i12] & 255);
            int i16 = i11 + 4;
            this.f7645c = i16;
            byte b12 = bArr[i14];
            this.f7645c = i11 + 5;
            return LocalDate.of(i15, b12, bArr[i16]);
        }
        if (b11 < 73 || b11 > 120) {
            if (b11 == 122 || b11 == 121) {
                this.f7783S = b11;
                this.f7645c = i11 + 1;
                int iM10586z3 = m10586z3();
                this.f7782R = iM10586z3;
                switch (iM10586z3) {
                    case 8:
                        return mo10034D2();
                    case 9:
                        return mo10036E2();
                    case 10:
                        return mo10029B2();
                    case 11:
                        return mo10031C2();
                }
            }
            throw new UnsupportedOperationException();
        }
        int iMo10035E0 = mo10035E0();
        switch (iMo10035E0) {
            case 8:
                return mo10034D2();
            case 9:
                return mo10036E2();
            case 10:
                return mo10029B2();
            case 11:
                return mo10031C2();
            default:
                throw new JSONException("TODO : " + iMo10035E0 + ", " + mo10101e3());
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: B2 */
    public LocalDate mo10029B2() {
        byte b11;
        byte b12;
        byte b13;
        byte b14;
        byte b15;
        byte b16;
        byte b17;
        byte b18;
        byte b19;
        byte b21;
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        if (bArr[i11] == 83) {
            b11 = bArr[i11 + 1];
            b12 = bArr[i11 + 2];
            b13 = bArr[i11 + 3];
            b14 = bArr[i11 + 4];
            b15 = bArr[i11 + 5];
            b16 = bArr[i11 + 6];
            b17 = bArr[i11 + 7];
            b18 = bArr[i11 + 8];
            b19 = bArr[i11 + 9];
            b21 = bArr[i11 + 10];
        } else {
            byte b22 = this.f7783S;
            if ((b22 != 122 && b22 != 121) || this.f7782R != 10) {
                throw new JSONException("date only support string input");
            }
            b11 = bArr[i11];
            b12 = bArr[i11 + 1];
            b13 = bArr[i11 + 2];
            b14 = bArr[i11 + 3];
            b15 = bArr[i11 + 4];
            b16 = bArr[i11 + 5];
            b17 = bArr[i11 + 6];
            b18 = bArr[i11 + 7];
            b19 = bArr[i11 + 8];
            b21 = bArr[i11 + 9];
        }
        if ((b15 != 45 || b18 != 45) && (b15 != 47 || b18 != 47)) {
            if ((b13 == 46 && b16 == 46) || (b13 == 45 && b16 == 45)) {
                b13 = b19;
                b19 = b11;
                b11 = b17;
            }
            return null;
        }
        b18 = b12;
        b15 = b17;
        b12 = b21;
        b21 = b14;
        b14 = b16;
        if (b11 >= 48 && b11 <= 57 && b18 >= 48 && b18 <= 57 && b13 >= 48 && b13 <= 57 && b21 >= 48 && b21 <= 57) {
            int i12 = ((b11 - 48) * 1000) + ((b18 - 48) * 100) + ((b13 - 48) * 10) + (b21 - 48);
            if (b14 >= 48 && b14 <= 57 && b15 >= 48 && b15 <= 57) {
                int i13 = ((b14 - 48) * 10) + (b15 - 48);
                if (b19 >= 48 && b19 <= 57 && b12 >= 48 && b12 <= 57) {
                    int i14 = ((b19 - 48) * 10) + (b12 - 48);
                    if (i12 == 0 && i13 == 0 && i14 == 0) {
                        return null;
                    }
                    LocalDate localDateOf = LocalDate.of(i12, i13, i14);
                    this.f7645c += 11;
                    return localDateOf;
                }
            }
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: C2 */
    public LocalDate mo10031C2() {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: D0 */
    public String mo10033D0() {
        Charset charset;
        byte b11 = this.f7783S;
        if (b11 == -81) {
            return null;
        }
        int i11 = this.f7782R;
        if (i11 < 0) {
            return this.f7787W.getName(-i11);
        }
        if (b11 == 121) {
            charset = StandardCharsets.US_ASCII;
        } else if (b11 >= 73 && b11 <= 120) {
            charset = StandardCharsets.US_ASCII;
        } else if (b11 == 122) {
            charset = StandardCharsets.UTF_8;
        } else if (b11 == 123) {
            charset = StandardCharsets.UTF_16;
        } else if (b11 == 124) {
            charset = StandardCharsets.UTF_16LE;
        } else {
            if (b11 != 125) {
                if (b11 != Byte.MAX_VALUE) {
                    throw new JSONException("TODO : " + C3873i.m10555M(this.f7783S));
                }
                if (i11 < 0) {
                    return this.f7787W.getName(-i11);
                }
                throw new JSONException("TODO : " + C3873i.m10555M(this.f7783S));
            }
            charset = StandardCharsets.UTF_16BE;
        }
        return new String(this.f7778N, this.f7784T, i11, charset);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: D2 */
    public LocalDate mo10034D2() {
        char c11;
        char c12;
        char c13;
        char c14;
        char c15;
        char c16;
        char c17;
        char c18;
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        byte b11 = bArr[i11];
        this.f7781Q = b11;
        if (b11 != 81) {
            throw new JSONException("date only support string input");
        }
        byte b12 = bArr[i11 + 1];
        byte b13 = bArr[i11 + 2];
        byte b14 = bArr[i11 + 3];
        byte b15 = bArr[i11 + 4];
        byte b16 = bArr[i11 + 5];
        byte b17 = bArr[i11 + 6];
        byte b18 = bArr[i11 + 7];
        byte b19 = bArr[i11 + 8];
        if (b16 == 45 && b18 == 45) {
            c11 = (char) b12;
            c12 = (char) b13;
            c13 = (char) b14;
            c14 = (char) b15;
            c18 = (char) b19;
            c16 = (char) b17;
            c15 = '0';
            c17 = '0';
        } else {
            c11 = (char) b12;
            c12 = (char) b13;
            c13 = (char) b14;
            c14 = (char) b15;
            c15 = (char) b16;
            c16 = (char) b17;
            c17 = (char) b18;
            c18 = (char) b19;
        }
        if (c11 >= '0' && c11 <= '9' && c12 >= '0' && c12 <= '9' && c13 >= '0' && c13 <= '9' && c14 >= '0' && c14 <= '9') {
            int i12 = ((c11 - '0') * 1000) + ((c12 - '0') * 100) + ((c13 - '0') * 10) + (c14 - '0');
            if (c15 >= '0' && c15 <= '9' && c16 >= '0' && c16 <= '9') {
                int i13 = ((c15 - '0') * 10) + (c16 - '0');
                if (c17 >= '0' && c17 <= '9' && c18 >= '0' && c18 <= '9') {
                    LocalDate localDateOf = LocalDate.of(i12, i13, ((c17 - '0') * 10) + (c18 - '0'));
                    this.f7645c += 9;
                    return localDateOf;
                }
            }
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: E0 */
    public int mo10035E0() {
        byte b11 = this.f7778N[this.f7645c];
        this.f7781Q = b11;
        if (b11 < 73 || b11 >= 120) {
            throw new UnsupportedOperationException();
        }
        return b11 - 73;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: E2 */
    public LocalDate mo10036E2() {
        char c11;
        char c12;
        char c13;
        char c14;
        char c15;
        char c16;
        char c17;
        char c18;
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        byte b11 = bArr[i11];
        this.f7781Q = b11;
        if (b11 != 82) {
            throw new JSONException("date only support string input");
        }
        byte b12 = bArr[i11 + 1];
        byte b13 = bArr[i11 + 2];
        byte b14 = bArr[i11 + 3];
        byte b15 = bArr[i11 + 4];
        byte b16 = bArr[i11 + 5];
        byte b17 = bArr[i11 + 6];
        byte b18 = bArr[i11 + 7];
        byte b19 = bArr[i11 + 8];
        byte b21 = bArr[i11 + 9];
        if (b16 != 45 || b18 != 45) {
            if (b16 == 45 && b19 == 45) {
                c11 = (char) b12;
                c12 = (char) b13;
                c13 = (char) b14;
                c14 = (char) b15;
                c15 = (char) b17;
                c16 = (char) b18;
                c17 = (char) b21;
                c18 = '0';
            }
            return null;
        }
        c11 = (char) b12;
        c12 = (char) b13;
        c13 = (char) b14;
        c14 = (char) b15;
        c17 = (char) b21;
        c18 = (char) b19;
        c16 = (char) b17;
        c15 = '0';
        if (c11 >= '0' && c11 <= '9' && c12 >= '0' && c12 <= '9' && c13 >= '0' && c13 <= '9' && c14 >= '0' && c14 <= '9') {
            int i12 = ((c11 - '0') * 1000) + ((c12 - '0') * 100) + ((c13 - '0') * 10) + (c14 - '0');
            if (c15 >= '0' && c15 <= '9' && c16 >= '0' && c16 <= '9') {
                int i13 = ((c15 - '0') * 10) + (c16 - '0');
                if (c18 >= '0' && c18 <= '9' && c17 >= '0' && c17 <= '9') {
                    LocalDate localDateOf = LocalDate.of(i12, i13, ((c18 - '0') * 10) + (c17 - '0'));
                    this.f7645c += 10;
                    return localDateOf;
                }
            }
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: F0 */
    public byte mo10037F0() {
        return this.f7778N[this.f7645c];
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: F2 */
    public LocalDateTime mo10038F2() {
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        byte b11 = bArr[i11];
        if (b11 == -88) {
            int i12 = i11 + 2;
            this.f7645c = i12;
            int i13 = bArr[i11 + 1] << 8;
            int i14 = i11 + 3;
            this.f7645c = i14;
            int i15 = i13 + (bArr[i12] & 255);
            int i16 = i11 + 4;
            this.f7645c = i16;
            byte b12 = bArr[i14];
            int i17 = i11 + 5;
            this.f7645c = i17;
            byte b13 = bArr[i16];
            int i18 = i11 + 6;
            this.f7645c = i18;
            byte b14 = bArr[i17];
            int i19 = i11 + 7;
            this.f7645c = i19;
            byte b15 = bArr[i18];
            this.f7645c = i11 + 8;
            return LocalDateTime.of(i15, b12, b13, b14, b15, bArr[i19], mo10167x2());
        }
        if (b11 < 73 || b11 > 120) {
            throw new UnsupportedOperationException();
        }
        int iMo10035E0 = mo10035E0();
        switch (iMo10035E0) {
            case 8:
                LocalDate localDateMo10034D2 = mo10034D2();
                if (localDateMo10034D2 == null) {
                    return null;
                }
                return LocalDateTime.of(localDateMo10034D2, LocalTime.MIN);
            case 9:
                LocalDate localDateMo10036E2 = mo10036E2();
                if (localDateMo10036E2 == null) {
                    return null;
                }
                return LocalDateTime.of(localDateMo10036E2, LocalTime.MIN);
            case 10:
                LocalDate localDateMo10029B2 = mo10029B2();
                if (localDateMo10029B2 == null) {
                    return null;
                }
                return LocalDateTime.of(localDateMo10029B2, LocalTime.MIN);
            case 11:
                LocalDate localDateMo10031C2 = mo10031C2();
                if (localDateMo10031C2 == null) {
                    return null;
                }
                return LocalDateTime.of(localDateMo10031C2, LocalTime.MIN);
            case 16:
                return mo10040G2();
            case 17:
                return mo10042H2();
            case 18:
                return mo10044I2();
            case 19:
                return mo10046J2();
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
                LocalDateTime localDateTimeMo10048K2 = mo10048K2(iMo10035E0);
                if (localDateTimeMo10048K2 != null) {
                    return localDateTimeMo10048K2;
                }
                ZonedDateTime zonedDateTimeMo10121k3 = mo10121k3(iMo10035E0);
                if (zonedDateTimeMo10121k3 != null) {
                    return zonedDateTimeMo10121k3.toLocalDateTime();
                }
                break;
        }
        throw new JSONException("TODO : " + iMo10035E0 + ", " + mo10101e3());
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: G2 */
    public LocalDateTime mo10040G2() {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: H2 */
    public LocalDateTime mo10042H2() {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: I2 */
    public LocalDateTime mo10044I2() {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: J2 */
    public LocalDateTime mo10046J2() {
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        byte b11 = bArr[i11];
        this.f7781Q = b11;
        if (b11 != 92) {
            throw new JSONException("date only support string input");
        }
        char c11 = (char) bArr[i11 + 1];
        char c12 = (char) bArr[i11 + 2];
        char c13 = (char) bArr[i11 + 3];
        char c14 = (char) bArr[i11 + 4];
        char c15 = (char) bArr[i11 + 5];
        char c16 = (char) bArr[i11 + 6];
        char c17 = (char) bArr[i11 + 7];
        char c18 = (char) bArr[i11 + 8];
        char c19 = (char) bArr[i11 + 9];
        char c21 = (char) bArr[i11 + 10];
        char c22 = (char) bArr[i11 + 11];
        char c23 = (char) bArr[i11 + 12];
        char c24 = (char) bArr[i11 + 13];
        char c25 = (char) bArr[i11 + 14];
        char c26 = (char) bArr[i11 + 15];
        char c27 = (char) bArr[i11 + 16];
        char c28 = (char) bArr[i11 + 17];
        char c29 = (char) bArr[i11 + 18];
        char c31 = (char) bArr[i11 + 19];
        if (!((c15 == '-' && c18 == '-' && ((c22 == ' ' || c22 == 'T') && c25 == ':' && c28 == ':')) || (c15 == '/' && c18 == '/' && ((c22 == ' ' || c22 == 'T') && c25 == ':' && c28 == ':'))) || c11 < '0' || c11 > '9' || c12 < '0' || c12 > '9' || c13 < '0' || c13 > '9' || c14 < '0' || c14 > '9') {
            return null;
        }
        int i12 = ((c11 - '0') * 1000) + ((c12 - '0') * 100) + ((c13 - '0') * 10) + (c14 - '0');
        if (c16 < '0' || c16 > '9' || c17 < '0' || c17 > '9') {
            return null;
        }
        int i13 = ((c16 - '0') * 10) + (c17 - '0');
        if (c19 < '0' || c19 > '9' || c21 < '0' || c21 > '9') {
            return null;
        }
        int i14 = ((c19 - '0') * 10) + (c21 - '0');
        if (c23 < '0' || c23 > '9' || c24 < '0' || c24 > '9') {
            return null;
        }
        int i15 = ((c23 - '0') * 10) + (c24 - '0');
        if (c26 < '0' || c26 > '9' || c27 < '0' || c27 > '9') {
            return null;
        }
        int i16 = ((c26 - '0') * 10) + (c27 - '0');
        if (c29 < '0' || c29 > '9' || c31 < '0' || c31 > '9') {
            return null;
        }
        LocalDateTime localDateTimeOf = LocalDateTime.of(i12, i13, i14, i15, i16, ((c29 - '0') * 10) + (c31 - '0'), 0);
        this.f7645c += 20;
        return localDateTimeOf;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: K2 */
    public LocalDateTime mo10048K2(int i11) {
        byte b11;
        byte b12;
        byte b13;
        byte b14;
        byte b15;
        byte b16;
        byte b17;
        byte b18;
        byte b19;
        byte[] bArr = this.f7778N;
        int i12 = this.f7645c;
        byte b21 = bArr[i12];
        this.f7781Q = b21;
        if (b21 < 73 || b21 > 120) {
            throw new JSONException("date only support string input");
        }
        if (i11 < 21 || i11 > 29) {
            throw new JSONException("illeal localdatetime string : " + mo10101e3());
        }
        byte b22 = bArr[i12 + 1];
        byte b23 = bArr[i12 + 2];
        byte b24 = bArr[i12 + 3];
        byte b25 = bArr[i12 + 4];
        byte b26 = bArr[i12 + 5];
        byte b27 = bArr[i12 + 6];
        byte b28 = bArr[i12 + 7];
        byte b29 = bArr[i12 + 8];
        byte b31 = bArr[i12 + 9];
        byte b32 = bArr[i12 + 10];
        byte b33 = bArr[i12 + 11];
        byte b34 = bArr[i12 + 12];
        byte b35 = bArr[i12 + 13];
        byte b36 = bArr[i12 + 14];
        byte b37 = bArr[i12 + 15];
        byte b38 = bArr[i12 + 16];
        byte b39 = bArr[i12 + 17];
        byte b41 = bArr[i12 + 18];
        byte b42 = bArr[i12 + 19];
        byte b43 = bArr[i12 + 20];
        switch (i11) {
            case 21:
                b11 = bArr[i12 + 21];
                b12 = 48;
                b13 = 48;
                b14 = 48;
                b15 = 48;
                b16 = 48;
                b17 = 48;
                b18 = 48;
                b19 = 48;
                break;
            case 22:
                b11 = bArr[i12 + 21];
                b12 = bArr[i12 + 22];
                b13 = 48;
                b14 = 48;
                b15 = 48;
                b16 = 48;
                b17 = 48;
                b18 = 48;
                b19 = 48;
                break;
            case 23:
                b11 = bArr[i12 + 21];
                b12 = bArr[i12 + 22];
                b13 = bArr[i12 + 23];
                b14 = 48;
                b15 = 48;
                b16 = 48;
                b17 = 48;
                b18 = 48;
                b19 = 48;
                break;
            case 24:
                byte b44 = bArr[i12 + 21];
                byte b45 = bArr[i12 + 22];
                byte b46 = bArr[i12 + 23];
                b11 = b44;
                b12 = b45;
                b14 = bArr[i12 + 24];
                b13 = b46;
                b15 = 48;
                b16 = 48;
                b17 = 48;
                b18 = 48;
                b19 = 48;
                break;
            case 25:
                byte b47 = bArr[i12 + 21];
                byte b48 = bArr[i12 + 22];
                byte b49 = bArr[i12 + 23];
                byte b51 = bArr[i12 + 24];
                b11 = b47;
                b12 = b48;
                b15 = bArr[i12 + 25];
                b13 = b49;
                b14 = b51;
                b16 = 48;
                b17 = 48;
                b18 = 48;
                b19 = 48;
                break;
            case 26:
                byte b52 = bArr[i12 + 21];
                byte b53 = bArr[i12 + 22];
                byte b54 = bArr[i12 + 23];
                byte b55 = bArr[i12 + 24];
                byte b56 = bArr[i12 + 25];
                b11 = b52;
                b12 = b53;
                b16 = bArr[i12 + 26];
                b13 = b54;
                b14 = b55;
                b15 = b56;
                b17 = 48;
                b18 = 48;
                b19 = 48;
                break;
            case 27:
                byte b57 = bArr[i12 + 21];
                byte b58 = bArr[i12 + 22];
                byte b59 = bArr[i12 + 23];
                byte b61 = bArr[i12 + 24];
                byte b62 = bArr[i12 + 25];
                byte b63 = bArr[i12 + 26];
                b11 = b57;
                b12 = b58;
                b17 = bArr[i12 + 27];
                b13 = b59;
                b14 = b61;
                b15 = b62;
                b16 = b63;
                b18 = 48;
                b19 = 48;
                break;
            case 28:
                byte b64 = bArr[i12 + 21];
                byte b65 = bArr[i12 + 22];
                byte b66 = bArr[i12 + 23];
                byte b67 = bArr[i12 + 24];
                byte b68 = bArr[i12 + 25];
                byte b69 = bArr[i12 + 26];
                byte b71 = bArr[i12 + 27];
                b11 = b64;
                b12 = b65;
                b18 = bArr[i12 + 28];
                b13 = b66;
                b14 = b67;
                b15 = b68;
                b16 = b69;
                b17 = b71;
                b19 = 48;
                break;
            default:
                byte b72 = bArr[i12 + 21];
                byte b73 = bArr[i12 + 22];
                byte b74 = bArr[i12 + 23];
                byte b75 = bArr[i12 + 24];
                byte b76 = bArr[i12 + 25];
                byte b77 = bArr[i12 + 26];
                byte b78 = bArr[i12 + 27];
                byte b79 = bArr[i12 + 28];
                b11 = b72;
                b12 = b73;
                b19 = bArr[i12 + 29];
                b13 = b74;
                b14 = b75;
                b15 = b76;
                b16 = b77;
                b17 = b78;
                b18 = b79;
                break;
        }
        if (b26 != 45 || b29 != 45 || ((b33 != 32 && b33 != 84) || b36 != 58 || b39 != 58 || b43 != 46)) {
            return null;
        }
        LocalDateTime localDateTimeM11212b = C4272t.m11212b((char) b22, (char) b23, (char) b24, (char) b25, (char) b27, (char) b28, (char) b31, (char) b32, (char) b34, (char) b35, (char) b37, (char) b38, (char) b41, (char) b42, (char) b11, (char) b12, (char) b13, (char) b14, (char) b15, (char) b16, (char) b17, (char) b18, (char) b19);
        if (localDateTimeM11212b == null) {
            return null;
        }
        this.f7645c += i11 + 1;
        return localDateTimeM11212b;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: L0 */
    public final boolean mo10049L0() {
        byte b11;
        int i11 = this.f7645c;
        byte[] bArr = this.f7778N;
        return i11 < bArr.length && (b11 = bArr[i11]) >= -108 && b11 <= -92;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: L2 */
    public LocalTime mo10050L2() {
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        byte b11 = bArr[i11];
        if (b11 == -89) {
            int i12 = i11 + 2;
            this.f7645c = i12;
            byte b12 = bArr[i11 + 1];
            int i13 = i11 + 3;
            this.f7645c = i13;
            byte b13 = bArr[i12];
            this.f7645c = i11 + 4;
            return LocalTime.of(b12, b13, bArr[i13], mo10167x2());
        }
        if (b11 >= 73 && b11 <= 120) {
            int iMo10035E0 = mo10035E0();
            if (iMo10035E0 == 8) {
                return mo10061R2();
            }
            if (iMo10035E0 == 18) {
                return mo10057P2();
            }
            switch (iMo10035E0) {
                case 10:
                    return mo10052M2();
                case 11:
                    return mo10054N2();
                case 12:
                    return mo10056O2();
                default:
                    throw new JSONException("not support len : " + iMo10035E0);
            }
        }
        if (b11 != 122 && b11 != 121) {
            throw new UnsupportedOperationException();
        }
        this.f7783S = b11;
        this.f7645c = i11 + 1;
        int iM10586z3 = m10586z3();
        this.f7782R = iM10586z3;
        if (iM10586z3 == 8) {
            return mo10061R2();
        }
        if (iM10586z3 == 18) {
            return mo10057P2();
        }
        switch (iM10586z3) {
            case 10:
                return mo10052M2();
            case 11:
                return mo10054N2();
            case 12:
                return mo10056O2();
            default:
                throw new JSONException("not support len : " + this.f7782R);
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: M0 */
    public boolean mo10051M0() {
        return this.f7778N[this.f7645c] == -111;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: M2 */
    public LocalTime mo10052M2() {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: N2 */
    public LocalTime mo10054N2() {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: O2 */
    public LocalTime mo10056O2() {
        byte b11;
        byte b12;
        byte b13;
        byte b14;
        byte b15;
        byte b16;
        byte b17;
        byte b18;
        byte b19;
        byte b21;
        byte b22;
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        byte b23 = bArr[i11];
        if (b23 == 85) {
            b23 = bArr[i11 + 1];
            b11 = bArr[i11 + 2];
            b12 = bArr[i11 + 3];
            b13 = bArr[i11 + 4];
            b14 = bArr[i11 + 5];
            b15 = bArr[i11 + 6];
            b16 = bArr[i11 + 7];
            b17 = bArr[i11 + 8];
            b18 = bArr[i11 + 9];
            b19 = bArr[i11 + 10];
            b21 = bArr[i11 + 11];
            b22 = bArr[i11 + 12];
        } else {
            byte b24 = this.f7783S;
            if ((b24 != 122 && b24 != 121) || this.f7782R != 12) {
                throw new JSONException("date only support string input");
            }
            b11 = bArr[i11 + 1];
            b12 = bArr[i11 + 2];
            b13 = bArr[i11 + 3];
            b14 = bArr[i11 + 4];
            b15 = bArr[i11 + 5];
            b16 = bArr[i11 + 6];
            b17 = bArr[i11 + 7];
            b18 = bArr[i11 + 8];
            b19 = bArr[i11 + 9];
            b21 = bArr[i11 + 10];
            b22 = bArr[i11 + 11];
        }
        if (b12 == 58 && b15 == 58 && b18 == 46 && b23 >= 48 && b23 <= 57 && b11 >= 48 && b11 <= 57) {
            int i12 = ((b23 - 48) * 10) + (b11 - 48);
            if (b13 >= 48 && b13 <= 57 && b14 >= 48 && b14 <= 57) {
                int i13 = ((b13 - 48) * 10) + (b14 - 48);
                if (b16 >= 48 && b16 <= 57 && b17 >= 48 && b17 <= 57) {
                    int i14 = ((b16 - 48) * 10) + (b17 - 48);
                    if (b19 >= 48 && b19 <= 57 && b21 >= 48 && b21 <= 57 && b22 >= 48 && b22 <= 57) {
                        this.f7645c = i11 + 13;
                        return LocalTime.of(i12, i13, i14, (((b19 - 48) * 100) + ((b21 - 48) * 10) + (b22 - 48)) * 1000000);
                    }
                }
            }
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: P2 */
    public LocalTime mo10057P2() {
        byte b11;
        byte b12;
        byte b13;
        byte b14;
        byte b15;
        byte b16;
        byte b17;
        byte b18;
        byte b19;
        byte b21;
        byte b22;
        byte b23;
        byte b24;
        byte b25;
        byte b26;
        byte b27;
        byte b28;
        byte b29;
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        byte b31 = bArr[i11];
        if (b31 == 91) {
            b31 = bArr[i11 + 1];
            b11 = bArr[i11 + 2];
            b12 = bArr[i11 + 3];
            b13 = bArr[i11 + 4];
            b14 = bArr[i11 + 5];
            b15 = bArr[i11 + 6];
            b16 = bArr[i11 + 7];
            b17 = bArr[i11 + 8];
            b18 = bArr[i11 + 9];
            b19 = bArr[i11 + 10];
            b21 = bArr[i11 + 11];
            b22 = bArr[i11 + 12];
            b23 = bArr[i11 + 13];
            b24 = bArr[i11 + 14];
            b25 = bArr[i11 + 15];
            b26 = bArr[i11 + 16];
            b27 = bArr[i11 + 17];
            b28 = bArr[i11 + 18];
        } else {
            byte b32 = this.f7783S;
            if ((b32 != 122 && b32 != 121) || this.f7782R != 18) {
                throw new JSONException("date only support string input");
            }
            b11 = bArr[i11 + 1];
            b12 = bArr[i11 + 2];
            b13 = bArr[i11 + 3];
            b14 = bArr[i11 + 4];
            b15 = bArr[i11 + 5];
            b16 = bArr[i11 + 6];
            b17 = bArr[i11 + 7];
            b18 = bArr[i11 + 8];
            b19 = bArr[i11 + 9];
            b21 = bArr[i11 + 10];
            b22 = bArr[i11 + 11];
            b23 = bArr[i11 + 12];
            b24 = bArr[i11 + 13];
            b25 = bArr[i11 + 14];
            b26 = bArr[i11 + 15];
            b27 = bArr[i11 + 16];
            b28 = bArr[i11 + 17];
        }
        byte b33 = b24;
        byte b34 = b25;
        byte b35 = b27;
        byte b36 = b28;
        if (b12 != 58 || b15 != 58 || b18 != 46) {
            return null;
        }
        if (b31 < 48 || b31 > 57 || b11 < 48 || b11 > 57) {
            return null;
        }
        int i12 = ((b31 - 48) * 10) + (b11 - 48);
        if (b13 < 48 || b13 > 57 || b14 < 48 || b14 > 57) {
            return null;
        }
        int i13 = ((b13 - 48) * 10) + (b14 - 48);
        if (b16 < 48 || b16 > 57 || b17 < 48 || b17 > 57) {
            return null;
        }
        int i14 = ((b16 - 48) * 10) + (b17 - 48);
        if (b19 < 48 || b19 > 57 || b21 < 48 || b21 > 57 || b22 < 48 || b22 > 57 || b23 < 48 || b23 > 57 || b33 < 48 || b33 > 57 || b34 < 48 || b34 > 57 || (b29 = b26) < 48 || b29 > 57 || b35 < 48 || b35 > 57 || b36 < 48 || b36 > 57) {
            return null;
        }
        int i15 = ((b19 - 48) * 100000000) + ((b21 - 48) * ExceptionCode.CRASH_EXCEPTION) + ((b22 - 48) * 1000000) + ((b23 - 48) * 100000) + ((b33 - 48) * 10000) + ((b34 - 48) * 1000) + ((b29 - 48) * 100) + ((b35 - 48) * 10) + (b36 - 48);
        this.f7645c = i11 + 19;
        return LocalTime.of(i12, i13, i14, i15);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: Q2 */
    public LocalTime mo10059Q2() {
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        byte b11 = bArr[i11];
        this.f7781Q = b11;
        if (b11 != 78) {
            throw new JSONException("date only support string input");
        }
        byte b12 = bArr[i11 + 1];
        byte b13 = bArr[i11 + 2];
        byte b14 = bArr[i11 + 3];
        byte b15 = bArr[i11 + 4];
        byte b16 = bArr[i11 + 5];
        if (b14 == 58 && b12 >= 48 && b12 <= 57 && b13 >= 48 && b13 <= 57) {
            int i12 = ((b12 - 48) * 10) + (b13 - 48);
            if (b15 >= 48 && b15 <= 57 && b16 >= 48 && b16 <= 57) {
                this.f7645c = i11 + 6;
                return LocalTime.of(i12, ((b15 - 48) * 10) + (b16 - 48));
            }
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: R0 */
    public boolean mo10060R0() {
        byte b11 = this.f7778N[this.f7645c];
        return (b11 >= -70 && b11 <= 72) || b11 == -84 || b11 == -83 || b11 == -85;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: R2 */
    public LocalTime mo10061R2() {
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        byte b11 = bArr[i11];
        this.f7781Q = b11;
        if (b11 != 81) {
            throw new JSONException("date only support string input");
        }
        byte b12 = bArr[i11 + 1];
        byte b13 = bArr[i11 + 2];
        byte b14 = bArr[i11 + 3];
        byte b15 = bArr[i11 + 4];
        byte b16 = bArr[i11 + 5];
        byte b17 = bArr[i11 + 6];
        byte b18 = bArr[i11 + 7];
        byte b19 = bArr[i11 + 8];
        if (b14 == 58 && b17 == 58 && b12 >= 48 && b12 <= 57 && b13 >= 48 && b13 <= 57) {
            int i12 = ((b12 - 48) * 10) + (b13 - 48);
            if (b15 >= 48 && b15 <= 57 && b16 >= 48 && b16 <= 57) {
                int i13 = ((b15 - 48) * 10) + (b16 - 48);
                if (b18 >= 48 && b18 <= 57 && b19 >= 48 && b19 <= 57) {
                    this.f7645c = i11 + 9;
                    return LocalTime.of(i12, i13, ((b18 - 48) * 10) + (b19 - 48));
                }
            }
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: S2 */
    public long mo10063S2() {
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        byte b11 = bArr[i11];
        this.f7781Q = b11;
        if (b11 != 92) {
            throw new JSONException("date only support string input");
        }
        char c11 = (char) bArr[i11 + 1];
        char c12 = (char) bArr[i11 + 2];
        char c13 = (char) bArr[i11 + 3];
        char c14 = (char) bArr[i11 + 4];
        char c15 = (char) bArr[i11 + 5];
        char c16 = (char) bArr[i11 + 6];
        char c17 = (char) bArr[i11 + 7];
        char c18 = (char) bArr[i11 + 8];
        char c19 = (char) bArr[i11 + 9];
        char c21 = (char) bArr[i11 + 10];
        char c22 = (char) bArr[i11 + 11];
        char c23 = (char) bArr[i11 + 12];
        char c24 = (char) bArr[i11 + 13];
        char c25 = (char) bArr[i11 + 14];
        char c26 = (char) bArr[i11 + 15];
        char c27 = (char) bArr[i11 + 16];
        char c28 = (char) bArr[i11 + 17];
        char c29 = (char) bArr[i11 + 18];
        char c31 = (char) bArr[i11 + 19];
        if ((c15 != '-' || c18 != '-' || ((c22 != ' ' && c22 != 'T') || c25 != ':' || c28 != ':')) && (c15 != '/' || c18 != '/' || ((c22 != ' ' && c22 != 'T') || c25 != ':' || c28 != ':'))) {
            this.f7650h = true;
            return 0L;
        }
        if (c11 < '0' || c11 > '9' || c12 < '0' || c12 > '9' || c13 < '0' || c13 > '9' || c14 < '0' || c14 > '9') {
            this.f7650h = true;
            return 0L;
        }
        int i12 = ((c11 - '0') * 1000) + ((c12 - '0') * 100) + ((c13 - '0') * 10) + (c14 - '0');
        if (c16 < '0' || c16 > '9' || c17 < '0' || c17 > '9') {
            this.f7650h = true;
            return 0L;
        }
        int i13 = ((c16 - '0') * 10) + (c17 - '0');
        if (c19 < '0' || c19 > '9' || c21 < '0' || c21 > '9') {
            this.f7650h = true;
            return 0L;
        }
        int i14 = ((c19 - '0') * 10) + (c21 - '0');
        if (c23 < '0' || c23 > '9' || c24 < '0' || c24 > '9') {
            this.f7650h = true;
            return 0L;
        }
        int i15 = ((c23 - '0') * 10) + (c24 - '0');
        if (c26 < '0' || c26 > '9' || c27 < '0' || c27 > '9') {
            this.f7650h = true;
            return 0L;
        }
        int i16 = ((c26 - '0') * 10) + (c27 - '0');
        if (c29 < '0' || c29 > '9' || c31 < '0' || c31 > '9') {
            this.f7650h = true;
            return 0L;
        }
        int i17 = ((c29 - '0') * 10) + (c31 - '0');
        this.f7645c = i11 + 20;
        return C4272t.m11213c(this.f7643a.m10193s(), i12, i13, i14, i15, i16, i17, 0);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: T1 */
    public <T> T mo10065T1(Class<T> cls) {
        JSONReader.C3837b c3837b = this.f7643a;
        return (T) c3837b.f7683t.m10676q(cls, (c3837b.f7676m & JSONReader.Feature.FieldBased.mask) != 0).mo9751K(this, null, null, 0L);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: U1 */
    public <T> T mo10068U1(Type type) {
        JSONReader.C3837b c3837b = this.f7643a;
        return (T) c3837b.f7683t.m10676q(type, (c3837b.f7676m & JSONReader.Feature.FieldBased.mask) != 0).mo9751K(this, null, null, 0L);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: U2 */
    public void mo10069U2() {
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        this.f7645c = i11 + 1;
        byte b11 = bArr[i11];
        this.f7781Q = b11;
        if (b11 == -81) {
            return;
        }
        throw new JSONException("null not match, " + ((int) this.f7781Q));
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: V0 */
    public boolean mo10070V0() {
        return this.f7778N[this.f7645c] == -81;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: V2 */
    public Date mo10072V2() {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: W0 */
    public boolean mo10073W0() {
        byte b11 = this.f7778N[this.f7645c];
        return b11 >= -76 && b11 <= 72;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: W2 */
    public Number mo10075W2() {
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        int i12 = i11 + 1;
        this.f7645c = i12;
        byte b11 = bArr[i11];
        if (b11 >= -16 && b11 <= 47) {
            return Integer.valueOf(b11);
        }
        if (b11 >= 48 && b11 <= 63) {
            this.f7645c = i11 + 2;
            return Integer.valueOf(((b11 - 56) << 8) + (bArr[i12] & 255));
        }
        if (b11 >= 64 && b11 <= 71) {
            int i13 = (b11 + InterfaceC3877j.a.f7799G) << 16;
            int i14 = i11 + 2;
            this.f7645c = i14;
            int i15 = i13 + ((bArr[i12] & 255) << 8);
            this.f7645c = i11 + 3;
            return Integer.valueOf(i15 + (bArr[i14] & 255));
        }
        if (b11 >= -40 && b11 <= -17) {
            return Long.valueOf((b11 - InterfaceC3877j.a.f7813U) - 8);
        }
        if (b11 >= -56 && b11 <= -41) {
            this.f7645c = i11 + 2;
            return Integer.valueOf(((b11 + 48) << 8) + (bArr[i12] & 255));
        }
        if (b11 >= -64 && b11 <= -57) {
            int i16 = i11 + 2;
            this.f7645c = i16;
            int i17 = ((b11 + 60) << 16) + ((bArr[i12] & 255) << 8);
            this.f7645c = i11 + 3;
            return Integer.valueOf(i17 + (bArr[i16] & 255));
        }
        if (b11 == -110) {
            throw new JSONException("not support input type : " + mo10101e3());
        }
        if (b11 == 72) {
            int i18 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
            this.f7645c = i11 + 5;
            return Integer.valueOf(i18);
        }
        if (b11 == 121) {
            int iMo10167x2 = mo10167x2();
            String str = new String(this.f7778N, this.f7645c, iMo10167x2, StandardCharsets.US_ASCII);
            this.f7645c += iMo10167x2;
            return new BigDecimal(str);
        }
        if (b11 == 122) {
            int iMo10167x22 = mo10167x2();
            String str2 = new String(this.f7778N, this.f7645c, iMo10167x22, StandardCharsets.UTF_8);
            this.f7645c += iMo10167x22;
            return new BigDecimal(str2);
        }
        switch (b11) {
            case -81:
                return null;
            case -80:
            case -78:
                return Double.valueOf(0.0d);
            case -79:
            case -77:
                return Double.valueOf(1.0d);
            case -76:
                return Double.valueOf(mo10172z2());
            case -75:
                long j11 = (bArr[i11 + 8] & 255) + ((bArr[i11 + 7] & 255) << 8) + ((bArr[i11 + 6] & 255) << 16) + ((bArr[i11 + 5] & 255) << 24) + ((bArr[i11 + 4] & 255) << 32) + ((bArr[i11 + 3] & 255) << 40) + ((bArr[i11 + 2] & 255) << 48) + (bArr[i12] << 56);
                this.f7645c = i11 + 9;
                return Double.valueOf(Double.longBitsToDouble(j11));
            case -74:
                return Float.valueOf(mo10167x2());
            case -73:
                int i19 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
                this.f7645c = i11 + 5;
                return Float.valueOf(Float.intBitsToFloat(i19));
            case -72:
                return BigDecimal.valueOf(mo10172z2());
            case -71:
                int iMo10167x23 = mo10167x2();
                BigInteger bigIntegerMo10107g2 = mo10107g2();
                return iMo10167x23 == 0 ? new BigDecimal(bigIntegerMo10107g2) : new BigDecimal(bigIntegerMo10107g2, iMo10167x23);
            case -70:
                return BigInteger.valueOf(mo10172z2());
            case -69:
                int iMo10167x24 = mo10167x2();
                byte[] bArr2 = new byte[iMo10167x24];
                System.arraycopy(this.f7778N, this.f7645c, bArr2, 0, iMo10167x24);
                this.f7645c += iMo10167x24;
                return new BigInteger(bArr2);
            case -68:
                int i21 = (bArr[i11 + 2] & 255) + (bArr[i12] << 8);
                this.f7645c = i11 + 3;
                return Short.valueOf((short) i21);
            case -67:
                this.f7645c = i11 + 2;
                return Byte.valueOf(bArr[i12]);
            case -66:
                long j12 = (bArr[i11 + 8] & 255) + ((bArr[i11 + 7] & 255) << 8) + ((bArr[i11 + 6] & 255) << 16) + ((bArr[i11 + 5] & 255) << 24) + ((bArr[i11 + 4] & 255) << 32) + ((bArr[i11 + 3] & 255) << 40) + ((bArr[i11 + 2] & 255) << 48) + (bArr[i12] << 56);
                this.f7645c = i11 + 9;
                return Long.valueOf(j12);
            case -65:
                int i22 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
                this.f7645c = i11 + 5;
                return Long.valueOf(i22);
            default:
                if (b11 < 73 || b11 > 120) {
                    throw new JSONException("not support type :" + C3873i.m10555M(b11));
                }
                int i23 = b11 - 73;
                String str3 = new String(bArr, i12, i23, StandardCharsets.ISO_8859_1);
                this.f7645c += i23;
                return new BigDecimal(str3);
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: X0 */
    public final boolean mo10076X0() {
        int i11 = this.f7645c;
        return i11 < this.f7780P && this.f7778N[i11] == -90;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: Y0 */
    public boolean mo10079Y0() {
        int i11 = this.f7645c;
        byte[] bArr = this.f7778N;
        return i11 < bArr.length && bArr[i11] == -109;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: Y2 */
    public void mo10081Y2() {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: Z0 */
    public boolean mo10082Z0() {
        int i11 = this.f7645c;
        byte[] bArr = this.f7778N;
        if (i11 >= bArr.length) {
            return false;
        }
        byte b11 = bArr[i11];
        this.f7781Q = b11;
        return b11 >= 73;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: Z1 */
    public Object mo10083Z1() {
        Object objMo10083Z1;
        Object objMo10084Z2;
        int i11 = this.f7645c;
        byte[] bArr = this.f7778N;
        if (i11 >= bArr.length) {
            throw new JSONException("readAny overflow : " + this.f7645c + "/" + this.f7778N.length);
        }
        int i12 = i11 + 1;
        this.f7645c = i12;
        byte b11 = bArr[i11];
        this.f7781Q = b11;
        int i13 = 0;
        if (b11 != -90) {
            if (b11 == 72) {
                int i14 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
                this.f7645c = i11 + 5;
                return new Integer(i14);
            }
            switch (b11) {
                case -112:
                    return Character.valueOf((char) mo10167x2());
                case -111:
                    int iM10586z3 = m10586z3();
                    byte[] bArr2 = this.f7778N;
                    int i15 = this.f7645c;
                    byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, i15, i15 + iM10586z3);
                    this.f7645c += iM10586z3;
                    return bArrCopyOfRange;
                case -110:
                    long jMo10108g3 = mo10108g3();
                    JSONReader.C3837b c3837b = this.f7643a;
                    JSONReader.InterfaceC3836a interfaceC3836a = c3837b.f7681r;
                    if (interfaceC3836a != null) {
                        Class<?> clsMo122e = interfaceC3836a.mo122e(jMo10108g3, null, c3837b.f7676m);
                        if (clsMo122e == null) {
                            String strMo10033D0 = mo10033D0();
                            JSONReader.C3837b c3837b2 = this.f7643a;
                            clsMo122e = c3837b2.f7681r.mo121c(strMo10033D0, null, c3837b2.f7676m);
                        }
                        if (clsMo122e != null) {
                            return this.f7643a.m10186l(clsMo122e).mo9751K(this, null, null, 0L);
                        }
                    }
                    JSONReader.C3837b c3837b3 = this.f7643a;
                    if ((c3837b3.f7676m & JSONReader.Feature.SupportAutoType.mask) == 0) {
                        if (mo10076X0()) {
                            return mo10084Z2();
                        }
                        throw new JSONException("auoType not support , offset " + this.f7645c + "/" + this.f7778N.length);
                    }
                    InterfaceC4144u3 interfaceC4144u3M10187m = c3837b3.m10187m(jMo10108g3);
                    if (interfaceC4144u3M10187m == null) {
                        String strMo10033D02 = mo10033D0();
                        InterfaceC4144u3 interfaceC4144u3M10188n = this.f7643a.m10188n(strMo10033D02, null);
                        if (interfaceC4144u3M10188n == null) {
                            throw new JSONException("auoType not support : " + strMo10033D02 + ", offset " + this.f7645c + "/" + this.f7778N.length);
                        }
                        interfaceC4144u3M10187m = interfaceC4144u3M10188n;
                    }
                    return interfaceC4144u3M10187m.mo9751K(this, null, null, 0L);
                default:
                    switch (b11) {
                        case -85:
                            long j11 = (bArr[i11 + 8] & 255) + ((bArr[i11 + 7] & 255) << 8) + ((bArr[i11 + 6] & 255) << 16) + ((bArr[i11 + 5] & 255) << 24) + ((bArr[i11 + 4] & 255) << 32) + ((bArr[i11 + 3] & 255) << 40) + ((bArr[i11 + 2] & 255) << 48) + (bArr[i12] << 56);
                            this.f7645c = i11 + 9;
                            return new Date(j11);
                        case -84:
                            long j12 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
                            this.f7645c = i11 + 5;
                            return new Date(j12 * 1000);
                        case -83:
                            long j13 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
                            this.f7645c = i11 + 5;
                            return new Date(j13 * 60000);
                        default:
                            switch (b11) {
                                case -81:
                                    return null;
                                case -80:
                                    return Boolean.FALSE;
                                case -79:
                                    return Boolean.TRUE;
                                case -78:
                                    return Double.valueOf(0.0d);
                                case -77:
                                    return Double.valueOf(1.0d);
                                case -76:
                                    return Double.valueOf(mo10172z2());
                                case -75:
                                    long j14 = (bArr[i11 + 8] & 255) + ((bArr[i11 + 7] & 255) << 8) + ((bArr[i11 + 6] & 255) << 16) + ((bArr[i11 + 5] & 255) << 24) + ((bArr[i11 + 4] & 255) << 32) + ((bArr[i11 + 3] & 255) << 40) + ((bArr[i11 + 2] & 255) << 48) + (bArr[i12] << 56);
                                    this.f7645c = i11 + 9;
                                    return Double.valueOf(Double.longBitsToDouble(j14));
                                case -74:
                                    return Float.valueOf(mo10167x2());
                                case -73:
                                    int i16 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
                                    this.f7645c = i11 + 5;
                                    return Float.valueOf(Float.intBitsToFloat(i16));
                                case -72:
                                    return BigDecimal.valueOf(mo10172z2());
                                case -71:
                                    int iMo10167x2 = mo10167x2();
                                    BigInteger bigIntegerMo10107g2 = mo10107g2();
                                    return iMo10167x2 == 0 ? new BigDecimal(bigIntegerMo10107g2) : new BigDecimal(bigIntegerMo10107g2, iMo10167x2);
                                case -70:
                                    return BigInteger.valueOf(mo10172z2());
                                case -69:
                                    int iMo10167x22 = mo10167x2();
                                    byte[] bArr3 = new byte[iMo10167x22];
                                    System.arraycopy(this.f7778N, this.f7645c, bArr3, 0, iMo10167x22);
                                    this.f7645c += iMo10167x22;
                                    return new BigInteger(bArr3);
                                case -68:
                                    int i17 = i11 + 2;
                                    this.f7645c = i17;
                                    int i18 = bArr[i12] << 8;
                                    this.f7645c = i11 + 3;
                                    return Short.valueOf((short) (i18 + (bArr[i17] & 255)));
                                case -67:
                                    this.f7645c = i11 + 2;
                                    return Byte.valueOf(bArr[i12]);
                                case -66:
                                    long j15 = (bArr[i11 + 8] & 255) + ((bArr[i11 + 7] & 255) << 8) + ((bArr[i11 + 6] & 255) << 16) + ((bArr[i11 + 5] & 255) << 24) + ((bArr[i11 + 4] & 255) << 32) + ((bArr[i11 + 3] & 255) << 40) + ((bArr[i11 + 2] & 255) << 48) + (bArr[i12] << 56);
                                    this.f7645c = i11 + 9;
                                    return Long.valueOf(j15);
                                case -65:
                                    int i19 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
                                    this.f7645c = i11 + 5;
                                    return new Long(i19);
                                default:
                                    switch (b11) {
                                        case 122:
                                            int iM10586z32 = m10586z3();
                                            String str = new String(this.f7778N, this.f7645c, iM10586z32, StandardCharsets.UTF_8);
                                            this.f7645c += iM10586z32;
                                            return str;
                                        case 123:
                                            int iM10586z33 = m10586z3();
                                            String str2 = new String(this.f7778N, this.f7645c, iM10586z33, StandardCharsets.UTF_16);
                                            this.f7645c += iM10586z33;
                                            return str2;
                                        case InterfaceC32369r.f125218l0 /* 124 */:
                                            int iM10586z34 = m10586z3();
                                            String str3 = new String(this.f7778N, this.f7645c, iM10586z34, StandardCharsets.UTF_16LE);
                                            this.f7645c += iM10586z34;
                                            return str3;
                                        case 125:
                                            int iM10586z35 = m10586z3();
                                            String str4 = new String(this.f7778N, this.f7645c, iM10586z35, StandardCharsets.UTF_16BE);
                                            this.f7645c += iM10586z35;
                                            return str4;
                                        case 126:
                                            if (f7777Y == null) {
                                                f7777Y = Charset.forName("GB18030");
                                            }
                                            int iM10586z36 = m10586z3();
                                            String str5 = new String(this.f7778N, this.f7645c, iM10586z36, f7777Y);
                                            this.f7645c += iM10586z36;
                                            return str5;
                                        default:
                                            if (b11 >= -16 && b11 <= 47) {
                                                return Integer.valueOf(b11);
                                            }
                                            if (b11 >= 48 && b11 <= 63) {
                                                this.f7645c = i11 + 2;
                                                return Integer.valueOf(((b11 - 56) << 8) + (bArr[i12] & 255));
                                            }
                                            if (b11 >= 64 && b11 <= 71) {
                                                int i21 = (b11 + InterfaceC3877j.a.f7799G) << 16;
                                                int i22 = i11 + 2;
                                                this.f7645c = i22;
                                                int i23 = i21 + ((bArr[i12] & 255) << 8);
                                                this.f7645c = i11 + 3;
                                                return Integer.valueOf(i23 + (bArr[i22] & 255));
                                            }
                                            if (b11 >= -40 && b11 <= -17) {
                                                return Long.valueOf((b11 + 40) - 8);
                                            }
                                            if (b11 >= -56 && b11 <= -41) {
                                                this.f7645c = i11 + 2;
                                                return Long.valueOf(((b11 + 48) << 8) + (bArr[i12] & 255));
                                            }
                                            if (b11 >= -64 && b11 <= -57) {
                                                int i24 = (b11 + 60) << 16;
                                                this.f7645c = i11 + 2;
                                                int i25 = i24 + ((bArr[i12] & 255) << 8);
                                                this.f7645c = i11 + 3;
                                                return Long.valueOf(i25 + (bArr[r5] & 255));
                                            }
                                            if (b11 < -108 || b11 > -92) {
                                                if (b11 < 73 || b11 > 121) {
                                                    throw new JSONException("not support type : " + m10585y3(this.f7781Q));
                                                }
                                                int iM10586z37 = b11 == 121 ? m10586z3() : b11 - 73;
                                                this.f7782R = iM10586z37;
                                                if (iM10586z37 < 0) {
                                                    return this.f7787W.getName(-iM10586z37);
                                                }
                                                String str6 = new String(this.f7778N, this.f7645c, iM10586z37, StandardCharsets.US_ASCII);
                                                this.f7645c += this.f7782R;
                                                return (this.f7643a.f7676m & JSONReader.Feature.TrimString.mask) != 0 ? str6.trim() : str6;
                                            }
                                            int iM10586z38 = b11 == -92 ? m10586z3() : b11 + 108;
                                            if (iM10586z38 == 0) {
                                                JSONReader.C3837b c3837b4 = this.f7643a;
                                                if ((c3837b4.f7676m & JSONReader.Feature.UseNativeObject.mask) != 0) {
                                                    return new ArrayList();
                                                }
                                                Supplier<List> supplier = c3837b4.f7680q;
                                                return supplier != null ? supplier.get() : new JSONArray();
                                            }
                                            List arrayList = (this.f7643a.f7676m & JSONReader.Feature.UseNativeObject.mask) != 0 ? new ArrayList(iM10586z38) : new JSONArray(iM10586z38);
                                            while (i13 < iM10586z38) {
                                                if (mo10079Y0()) {
                                                    String strMo10098d3 = mo10098d3();
                                                    if ("..".equals(strMo10098d3)) {
                                                        arrayList.add(arrayList);
                                                    } else {
                                                        arrayList.add(null);
                                                        m10089b(arrayList, i13, JSONPath.m9923B(strMo10098d3));
                                                    }
                                                } else {
                                                    arrayList.add(mo10083Z1());
                                                }
                                                i13++;
                                            }
                                            return arrayList;
                                    }
                            }
                    }
            }
        }
        boolean z11 = (this.f7643a.f7676m & JSONReader.Feature.SupportAutoType.mask) != 0;
        Map map = null;
        while (true) {
            byte[] bArr4 = this.f7778N;
            int i26 = this.f7645c;
            byte b12 = bArr4[i26];
            if (b12 == -91) {
                this.f7645c = i26 + 1;
                return map == null ? (this.f7643a.f7676m & JSONReader.Feature.UseNativeObject.mask) != 0 ? new HashMap() : new JSONObject() : map;
            }
            if (!z11 || i13 != 0 || b12 < 73 || b12 > 126) {
                objMo10083Z1 = (b12 < 73 || b12 > Byte.MAX_VALUE) ? mo10083Z1() : mo10132n2();
            } else {
                if (mo10136o2() == InterfaceC4144u3.f8626a && z11) {
                    InterfaceC4144u3 interfaceC4144u3M10187m2 = this.f7643a.m10187m(mo10115i3());
                    if (interfaceC4144u3M10187m2 == null) {
                        String strMo10033D03 = mo10033D0();
                        InterfaceC4144u3 interfaceC4144u3M10188n2 = this.f7643a.m10188n(strMo10033D03, null);
                        if (interfaceC4144u3M10188n2 == null) {
                            throw new JSONException("auotype not support : " + strMo10033D03 + ", offset " + this.f7645c + "/" + this.f7778N.length);
                        }
                        interfaceC4144u3M10187m2 = interfaceC4144u3M10188n2;
                    }
                    this.f7662t = true;
                    return interfaceC4144u3M10187m2.mo9751K(this, null, null, 0L);
                }
                objMo10083Z1 = mo10156u0();
            }
            if (map == null) {
                map = (this.f7643a.f7676m & JSONReader.Feature.UseNativeObject.mask) != 0 ? new HashMap() : new JSONObject();
            }
            if (mo10079Y0()) {
                String strMo10098d32 = mo10098d3();
                if ("..".equals(strMo10098d32)) {
                    map.put(objMo10083Z1, map);
                } else {
                    m10105g(map, objMo10083Z1, JSONPath.m9923B(strMo10098d32));
                    map.put(objMo10083Z1, null);
                }
            } else {
                byte[] bArr5 = this.f7778N;
                int i27 = this.f7645c;
                byte b13 = bArr5[i27];
                if (b13 >= 73 && b13 <= 126) {
                    objMo10084Z2 = mo10101e3();
                } else if (b13 >= -16 && b13 <= 47) {
                    this.f7645c = i27 + 1;
                    objMo10084Z2 = Integer.valueOf(b13);
                } else if (b13 == -79) {
                    this.f7645c = i27 + 1;
                    objMo10084Z2 = Boolean.TRUE;
                } else if (b13 == -80) {
                    this.f7645c = i27 + 1;
                    objMo10084Z2 = Boolean.FALSE;
                } else {
                    objMo10084Z2 = b13 == -90 ? mo10084Z2() : mo10083Z1();
                }
                map.put(objMo10083Z1, objMo10084Z2);
            }
            i13++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v0, types: [com.alibaba.fastjson2.JSONReader, com.alibaba.fastjson2.i1] */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r3v23, types: [java.lang.Object, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v27, types: [com.alibaba.fastjson2.JSONArray] */
    /* JADX WARN: Type inference failed for: r3v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v29, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v32, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r3v33, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v35, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r3v37, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r3v40, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object] */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: Z2 */
    public Map<String, Object> mo10084Z2() {
        long j11;
        ?? Mo10083Z1;
        int iM10586z3;
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        int i12 = i11 + 1;
        this.f7645c = i12;
        byte b11 = bArr[i11];
        this.f7781Q = b11;
        if (b11 == -81) {
            return null;
        }
        if (b11 < -90) {
            if (b11 == -110) {
                return (Map) mo10122l0(Map.class, 0L, 0L).mo9758e(this, null, null, 0L);
            }
            throw new JSONException("object not support input " + m10585y3(this.f7781Q));
        }
        byte b12 = -91;
        long j12 = 0;
        AbstractMap map = (this.f7643a.f7676m & JSONReader.Feature.UseNativeObject.mask) != 0 ? (C4237b0.f8807a != 8 || bArr[i12] == -91) ? new HashMap() : new HashMap(10) : (C4237b0.f8807a != 8 || bArr[i12] == -91) ? new JSONObject() : new JSONObject(10);
        while (true) {
            byte[] bArr2 = this.f7778N;
            int i13 = this.f7645c;
            byte b13 = bArr2[i13];
            this.f7781Q = b13;
            if (b13 == b12) {
                this.f7645c = i13 + 1;
                return map;
            }
            String strMo10132n2 = mo10132n2();
            int i14 = this.f7645c;
            byte[] bArr3 = this.f7778N;
            if (i14 >= bArr3.length || bArr3[i14] != 65427) {
                int i15 = bArr3[i14];
                if (i15 >= 73 && i15 <= 126) {
                    Mo10083Z1 = mo10101e3();
                } else if (i15 < -16 || i15 > 47) {
                    j11 = j12;
                    if (i15 == -79) {
                        this.f7645c = i14 + 1;
                        Mo10083Z1 = Boolean.TRUE;
                    } else if (i15 == -80) {
                        this.f7645c = i14 + 1;
                        Mo10083Z1 = Boolean.FALSE;
                    } else if (i15 == -90) {
                        Mo10083Z1 = mo10084Z2();
                    } else if (i15 == -66) {
                        this.f7645c = i14 + 1;
                        this.f7645c = i14 + 9;
                        Mo10083Z1 = Long.valueOf((bArr3[i14 + 8] & 255) + ((bArr3[i14 + 7] & 255) << 8) + ((bArr3[i14 + 6] & 255) << 16) + ((bArr3[i14 + 5] & 255) << 24) + ((bArr3[i14 + 4] & 255) << 32) + ((bArr3[i14 + 3] & 255) << 40) + ((255 & bArr3[i14 + 2]) << 48) + (bArr3[r7] << 56));
                    } else if (i15 >= -108 && i15 <= -92) {
                        int i16 = i14 + 1;
                        this.f7645c = i16;
                        if (i15 == -92) {
                            iM10586z3 = bArr3[i16];
                            if (iM10586z3 < -16 || iM10586z3 > 47) {
                                iM10586z3 = m10586z3();
                            } else {
                                this.f7645c = i14 + 2;
                            }
                        } else {
                            iM10586z3 = i15 + 108;
                        }
                        if (iM10586z3 == 0) {
                            JSONReader.C3837b c3837b = this.f7643a;
                            if ((c3837b.f7676m & JSONReader.Feature.UseNativeObject.mask) != j11) {
                                Mo10083Z1 = new ArrayList();
                            } else {
                                Supplier<List> supplier = c3837b.f7680q;
                                Mo10083Z1 = supplier != null ? supplier.get() : new JSONArray();
                            }
                        } else {
                            Mo10083Z1 = (this.f7643a.f7676m & JSONReader.Feature.UseNativeObject.mask) != j11 ? new ArrayList(iM10586z3) : new JSONArray(iM10586z3);
                            for (int i17 = 0; i17 < iM10586z3; i17++) {
                                if (mo10079Y0()) {
                                    String strMo10098d3 = mo10098d3();
                                    if ("..".equals(strMo10098d3)) {
                                        Mo10083Z1.add(Mo10083Z1);
                                    } else {
                                        Mo10083Z1.add(null);
                                        m10089b(Mo10083Z1, i17, JSONPath.m9923B(strMo10098d3));
                                    }
                                } else {
                                    byte b14 = this.f7778N[this.f7645c];
                                    Mo10083Z1.add((b14 < 73 || b14 > 126) ? b14 == -90 ? mo10084Z2() : mo10083Z1() : mo10101e3());
                                }
                            }
                        }
                    } else if (i15 >= 48 && i15 <= 63) {
                        this.f7645c = i14 + 2;
                        Mo10083Z1 = Integer.valueOf(((i15 - 56) << 8) + (bArr3[i14 + 1] & 255));
                    } else if (i15 >= 64 && i15 <= 71) {
                        int i18 = i14 + 2;
                        this.f7645c = i18;
                        int i19 = ((i15 - 68) << 16) + ((bArr3[i14 + 1] & 255) << 8);
                        this.f7645c = i14 + 3;
                        Mo10083Z1 = new Integer(i19 + (bArr3[i18] & 255));
                    } else if (i15 == 72) {
                        int i21 = i14 + 1;
                        this.f7645c = i21;
                        int i22 = (bArr3[i14 + 4] & 255) + ((bArr3[i14 + 3] & 255) << 8) + ((bArr3[i14 + 2] & 255) << 16) + (bArr3[i21] << 24);
                        this.f7645c = i14 + 5;
                        Mo10083Z1 = new Integer(i22);
                    } else {
                        Mo10083Z1 = mo10083Z1();
                    }
                    map.put(strMo10132n2, Mo10083Z1);
                } else {
                    this.f7645c = i14 + 1;
                    Mo10083Z1 = Integer.valueOf(i15);
                }
                j11 = j12;
                map.put(strMo10132n2, Mo10083Z1);
            } else {
                String strMo10098d32 = mo10098d3();
                if ("..".equals(strMo10098d32)) {
                    map.put(strMo10132n2, map);
                } else {
                    m10105g(map, strMo10132n2, JSONPath.m9923B(strMo10098d32));
                }
                j11 = j12;
            }
            j12 = j11;
            b12 = -91;
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: a2 */
    public List mo10087a2() {
        Object objMo10083Z1;
        Object jSONArray;
        int iMo10141p3 = mo10141p3();
        JSONArray jSONArray2 = new JSONArray(iMo10141p3);
        for (int i11 = 0; i11 < iMo10141p3; i11++) {
            byte[] bArr = this.f7778N;
            int i12 = this.f7645c;
            int i13 = bArr[i12];
            if (i13 >= 73 && i13 <= 126) {
                objMo10083Z1 = mo10101e3();
            } else if (i13 >= -16 && i13 <= 47) {
                this.f7645c = i12 + 1;
                objMo10083Z1 = Integer.valueOf(i13);
            } else if (i13 == -79) {
                this.f7645c = i12 + 1;
                objMo10083Z1 = Boolean.TRUE;
            } else if (i13 == -80) {
                this.f7645c = i12 + 1;
                objMo10083Z1 = Boolean.FALSE;
            } else if (i13 == -90) {
                objMo10083Z1 = mo10084Z2();
            } else if (i13 == -66) {
                this.f7645c = i12 + 1;
                this.f7645c = i12 + 9;
                objMo10083Z1 = Long.valueOf((bArr[i12 + 8] & 255) + ((bArr[i12 + 7] & 255) << 8) + ((bArr[i12 + 6] & 255) << 16) + ((bArr[i12 + 5] & 255) << 24) + ((bArr[i12 + 4] & 255) << 32) + ((bArr[i12 + 3] & 255) << 40) + ((bArr[i12 + 2] & 255) << 48) + (bArr[r7] << 56));
            } else if (i13 >= -108 && i13 <= -92) {
                this.f7645c = i12 + 1;
                int iM10586z3 = i13 == -92 ? m10586z3() : i13 + 108;
                if (iM10586z3 == 0) {
                    JSONReader.C3837b c3837b = this.f7643a;
                    if ((c3837b.f7676m & JSONReader.Feature.UseNativeObject.mask) != 0) {
                        jSONArray = new ArrayList();
                    } else {
                        Supplier<List> supplier = c3837b.f7680q;
                        jSONArray = supplier != null ? supplier.get() : new JSONArray();
                    }
                    objMo10083Z1 = jSONArray;
                } else {
                    List arrayList = (this.f7643a.f7676m & JSONReader.Feature.UseNativeObject.mask) != 0 ? new ArrayList(iM10586z3) : new JSONArray(iM10586z3);
                    for (int i14 = 0; i14 < iM10586z3; i14++) {
                        if (mo10079Y0()) {
                            String strMo10098d3 = mo10098d3();
                            if ("..".equals(strMo10098d3)) {
                                arrayList.add(arrayList);
                            } else {
                                arrayList.add(null);
                                m10089b(arrayList, i14, JSONPath.m9923B(strMo10098d3));
                            }
                        } else {
                            byte b11 = this.f7778N[this.f7645c];
                            arrayList.add((b11 < 73 || b11 > 126) ? b11 == -90 ? mo10084Z2() : mo10083Z1() : mo10101e3());
                        }
                    }
                    objMo10083Z1 = arrayList;
                }
            } else if (i13 >= 48 && i13 <= 63) {
                this.f7645c = i12 + 2;
                objMo10083Z1 = Integer.valueOf(((i13 - 56) << 8) + (bArr[i12 + 1] & 255));
            } else if (i13 >= 64 && i13 <= 71) {
                int i15 = i12 + 2;
                this.f7645c = i15;
                int i16 = ((i13 - 68) << 16) + ((bArr[i12 + 1] & 255) << 8);
                this.f7645c = i12 + 3;
                objMo10083Z1 = new Integer(i16 + (bArr[i15] & 255));
            } else if (i13 == 72) {
                int i17 = i12 + 1;
                this.f7645c = i17;
                int i18 = (bArr[i12 + 4] & 255) + ((bArr[i12 + 3] & 255) << 8) + ((bArr[i12 + 2] & 255) << 16) + (bArr[i17] << 24);
                this.f7645c = i12 + 5;
                objMo10083Z1 = new Integer(i18);
            } else if (i13 == -109) {
                String strMo10098d32 = mo10098d3();
                if ("..".equals(strMo10098d32)) {
                    objMo10083Z1 = jSONArray2;
                } else {
                    m10089b(jSONArray2, i11, JSONPath.m9923B(strMo10098d32));
                }
            } else {
                objMo10083Z1 = mo10083Z1();
            }
            jSONArray2.add(objMo10083Z1);
        }
        return jSONArray2;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: c3 */
    public String mo10095c3() {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        byte[] bArr = this.f7785U;
        if (bArr != null) {
            C3885l.m10618v(this.f7786V, bArr);
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: d3 */
    public String mo10098d3() {
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        if (bArr[i11] != -109) {
            return null;
        }
        this.f7645c = i11 + 1;
        if (mo10082Z0()) {
            return mo10101e3();
        }
        throw new JSONException("reference not support input " + m10585y3(this.f7781Q));
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: e3 */
    public String mo10101e3() {
        Charset charset;
        String str;
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        int i12 = i11 + 1;
        this.f7645c = i12;
        byte b11 = bArr[i11];
        this.f7783S = b11;
        if (b11 == -81) {
            return null;
        }
        this.f7784T = i12;
        if (b11 >= 73 && b11 <= 121) {
            if (b11 == 121) {
                byte b12 = bArr[i12];
                if (b12 >= -16 && b12 <= 47) {
                    this.f7645c = i11 + 2;
                    this.f7782R = b12;
                } else if (b12 < 48 || b12 > 63) {
                    this.f7782R = m10586z3();
                } else {
                    this.f7645c = i11 + 3;
                    this.f7782R = ((b12 - 56) << 8) + (bArr[i11 + 2] & 255);
                }
                this.f7784T = this.f7645c;
            } else {
                this.f7782R = b11 - 73;
            }
            charset = StandardCharsets.US_ASCII;
        } else if (b11 == 122) {
            byte b13 = bArr[i12];
            if (b13 >= -16 && b13 <= 47) {
                this.f7645c = i11 + 2;
                this.f7782R = b13;
            } else if (b13 < 48 || b13 > 63) {
                this.f7782R = m10586z3();
            } else {
                this.f7645c = i11 + 3;
                this.f7782R = ((b13 - 56) << 8) + (bArr[i11 + 2] & 255);
            }
            this.f7784T = this.f7645c;
            charset = StandardCharsets.UTF_8;
        } else if (b11 == 123) {
            this.f7782R = m10586z3();
            this.f7784T = this.f7645c;
            charset = StandardCharsets.UTF_16;
        } else if (b11 == 124) {
            byte b14 = bArr[i12];
            if (b14 >= -16 && b14 <= 47) {
                this.f7645c = i11 + 2;
                this.f7782R = b14;
            } else if (b14 < 48 || b14 > 63) {
                this.f7782R = m10586z3();
            } else {
                this.f7645c = i11 + 3;
                this.f7782R = ((b14 - 56) << 8) + (bArr[i11 + 2] & 255);
            }
            this.f7784T = this.f7645c;
            if (this.f7782R == 0) {
                return "";
            }
            charset = StandardCharsets.UTF_16LE;
        } else if (b11 == 125) {
            this.f7782R = m10586z3();
            this.f7784T = this.f7645c;
            charset = StandardCharsets.UTF_16BE;
        } else {
            if (b11 != 126) {
                if (b11 >= -16 && b11 <= 47) {
                    return Byte.toString(b11);
                }
                if (b11 >= 48 && b11 <= 63) {
                    this.f7645c = i11 + 2;
                    return Integer.toString(((b11 - 56) << 8) + (bArr[i12] & 255));
                }
                if (b11 >= 64 && b11 <= 71) {
                    int i13 = (b11 + InterfaceC3877j.a.f7799G) << 16;
                    int i14 = i11 + 2;
                    this.f7645c = i14;
                    int i15 = i13 + ((bArr[i12] & 255) << 8);
                    this.f7645c = i11 + 3;
                    return Integer.toString(i15 + (bArr[i14] & 255));
                }
                if (b11 >= -40 && b11 <= -17) {
                    return Integer.toString(b11 + ISO7816.INS_VERIFY_20);
                }
                if (b11 >= -56 && b11 <= -41) {
                    this.f7645c = i11 + 2;
                    return Integer.toString(((b11 + 48) << 8) + (bArr[i12] & 255));
                }
                if (b11 >= -64 && b11 <= -57) {
                    int i16 = i11 + 2;
                    this.f7645c = i16;
                    int i17 = ((b11 + 60) << 16) + ((bArr[i12] & 255) << 8);
                    this.f7645c = i11 + 3;
                    return Integer.toString(i17 + (bArr[i16] & 255));
                }
                if (b11 == -110) {
                    Object objMo10083Z1 = mo10083Z1();
                    if (objMo10083Z1 == null) {
                        return null;
                    }
                    return objMo10083Z1.toString();
                }
                if (b11 == -81) {
                    return null;
                }
                if (b11 != 72) {
                    if (b11 != -66) {
                        if (b11 != -65) {
                            switch (b11) {
                                case -85:
                                    break;
                                case -84:
                                    long j11 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
                                    this.f7645c = i11 + 5;
                                    return Long.toString(j11 * 1000);
                                case -83:
                                    long j12 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
                                    this.f7645c = i11 + 5;
                                    return Long.toString(j12 * 60000);
                                default:
                                    switch (b11) {
                                        case -78:
                                            return "0.0";
                                        case -77:
                                            return "1.0";
                                        case -76:
                                            return Double.toString(mo10172z2());
                                        case -75:
                                            long j13 = (bArr[i11 + 8] & 255) + ((bArr[i11 + 7] & 255) << 8) + ((bArr[i11 + 6] & 255) << 16) + ((bArr[i11 + 5] & 255) << 24) + ((bArr[i11 + 4] & 255) << 32) + ((bArr[i11 + 3] & 255) << 40) + ((bArr[i11 + 2] & 255) << 48) + (bArr[i12] << 56);
                                            this.f7645c = i11 + 9;
                                            return Double.toString(Double.longBitsToDouble(j13));
                                        case -74:
                                            return Float.toString(mo10167x2());
                                        case -73:
                                            int i18 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
                                            this.f7645c = i11 + 5;
                                            return Float.toString(Float.intBitsToFloat(i18));
                                        case -72:
                                        case -70:
                                            return Long.toString(mo10172z2());
                                        case -71:
                                            int iMo10167x2 = mo10167x2();
                                            BigInteger bigIntegerMo10107g2 = mo10107g2();
                                            return (iMo10167x2 == 0 ? new BigDecimal(bigIntegerMo10107g2) : new BigDecimal(bigIntegerMo10107g2, iMo10167x2)).toString();
                                        case -69:
                                            int iMo10167x22 = mo10167x2();
                                            byte[] bArr2 = new byte[iMo10167x22];
                                            System.arraycopy(this.f7778N, this.f7645c, bArr2, 0, iMo10167x22);
                                            this.f7645c += iMo10167x22;
                                            return new BigInteger(bArr2).toString();
                                        default:
                                            throw new JSONException("readString not support type " + C3873i.m10555M(this.f7783S) + ", offset " + this.f7645c + "/" + this.f7778N.length);
                                    }
                            }
                        }
                    }
                    long j14 = (bArr[i11 + 8] & 255) + ((bArr[i11 + 7] & 255) << 8) + ((bArr[i11 + 6] & 255) << 16) + ((bArr[i11 + 5] & 255) << 24) + ((bArr[i11 + 4] & 255) << 32) + ((bArr[i11 + 3] & 255) << 40) + ((bArr[i11 + 2] & 255) << 48) + (bArr[i12] << 56);
                    this.f7645c = i11 + 9;
                    return Long.toString(j14);
                }
                long j15 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
                this.f7645c = i11 + 5;
                return Long.toString(j15);
            }
            this.f7782R = m10586z3();
            this.f7784T = this.f7645c;
            if (f7777Y == null) {
                f7777Y = Charset.forName("GB18030");
            }
            charset = f7777Y;
        }
        int i19 = this.f7782R;
        if (i19 < 0) {
            return this.f7787W.getName(-i19);
        }
        char[] cArrM10599c = (C4237b0.f8807a == 8 && this.f7783S == 122 && i19 < 8192) ? C3885l.m10599c(System.identityHashCode(Thread.currentThread()) & 3) : null;
        if (cArrM10599c != null) {
            str = new String(cArrM10599c, 0, C4281z.m11257c(this.f7778N, this.f7645c, this.f7782R, cArrM10599c));
            C3885l.m10619w(this.f7786V, cArrM10599c);
        } else {
            str = new String(this.f7778N, this.f7645c, this.f7782R, charset);
        }
        this.f7645c += this.f7782R;
        return (this.f7643a.f7676m & JSONReader.Feature.TrimString.mask) != 0 ? str.trim() : str;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: f2 */
    public BigDecimal mo10103f2() {
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        int i12 = i11 + 1;
        this.f7645c = i12;
        byte b11 = bArr[i11];
        if (b11 != 72) {
            if (b11 == 124) {
                int iMo10167x2 = mo10167x2();
                String str = new String(this.f7778N, this.f7645c, iMo10167x2, StandardCharsets.UTF_16LE);
                this.f7645c += iMo10167x2;
                return new BigDecimal(str);
            }
            if (b11 == 121) {
                int iMo10167x22 = mo10167x2();
                String str2 = new String(this.f7778N, this.f7645c, iMo10167x22, StandardCharsets.US_ASCII);
                this.f7645c += iMo10167x22;
                return new BigDecimal(str2);
            }
            if (b11 == 122) {
                int iMo10167x23 = mo10167x2();
                String str3 = new String(this.f7778N, this.f7645c, iMo10167x23, StandardCharsets.UTF_8);
                this.f7645c += iMo10167x23;
                return new BigDecimal(str3);
            }
            switch (b11) {
                case -81:
                    return null;
                case -80:
                case -78:
                    return BigDecimal.ZERO;
                case -79:
                case -77:
                    return BigDecimal.ONE;
                case -76:
                    return BigDecimal.valueOf(mo10172z2());
                case -75:
                    long j11 = (bArr[i11 + 8] & 255) + ((bArr[i11 + 7] & 255) << 8) + ((bArr[i11 + 6] & 255) << 16) + ((bArr[i11 + 5] & 255) << 24) + ((bArr[i11 + 4] & 255) << 32) + ((bArr[i11 + 3] & 255) << 40) + ((bArr[i11 + 2] & 255) << 48) + (bArr[i12] << 56);
                    this.f7645c = i11 + 9;
                    return BigDecimal.valueOf((long) Double.longBitsToDouble(j11));
                case -74:
                    return BigDecimal.valueOf(mo10167x2());
                case -73:
                    int i13 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
                    this.f7645c = i11 + 5;
                    return BigDecimal.valueOf((long) Float.intBitsToFloat(i13));
                case -72:
                    return BigDecimal.valueOf(mo10172z2());
                case -71:
                    int iMo10167x24 = mo10167x2();
                    byte[] bArr2 = this.f7778N;
                    int i14 = this.f7645c;
                    if (bArr2[i14] == -70) {
                        this.f7645c = i14 + 1;
                        return BigDecimal.valueOf(mo10172z2(), iMo10167x24);
                    }
                    BigInteger bigIntegerMo10107g2 = mo10107g2();
                    return iMo10167x24 == 0 ? new BigDecimal(bigIntegerMo10107g2) : new BigDecimal(bigIntegerMo10107g2, iMo10167x24);
                default:
                    switch (b11) {
                        case -69:
                            return new BigDecimal(mo10107g2());
                        case -68:
                            int i15 = (bArr[i11 + 2] & 255) + (bArr[i12] << 8);
                            this.f7645c = i11 + 3;
                            return BigDecimal.valueOf(i15);
                        case -67:
                            this.f7645c = i11 + 2;
                            return BigDecimal.valueOf(bArr[i12]);
                        case -66:
                            long j12 = (bArr[i11 + 8] & 255) + ((bArr[i11 + 7] & 255) << 8) + ((bArr[i11 + 6] & 255) << 16) + ((bArr[i11 + 5] & 255) << 24) + ((bArr[i11 + 4] & 255) << 32) + ((bArr[i11 + 3] & 255) << 40) + ((bArr[i11 + 2] & 255) << 48) + (bArr[i12] << 56);
                            this.f7645c = i11 + 9;
                            return BigDecimal.valueOf(j12);
                        case -65:
                            break;
                        default:
                            if (b11 >= -16 && b11 <= 47) {
                                return BigDecimal.valueOf(b11);
                            }
                            if (b11 >= 48 && b11 <= 63) {
                                this.f7645c = i11 + 2;
                                return BigDecimal.valueOf(((b11 - 56) << 8) + (bArr[i12] & 255));
                            }
                            if (b11 >= 64 && b11 <= 71) {
                                int i16 = (b11 + InterfaceC3877j.a.f7799G) << 16;
                                this.f7645c = i11 + 2;
                                int i17 = i16 + ((bArr[i12] & 255) << 8);
                                this.f7645c = i11 + 3;
                                return BigDecimal.valueOf(i17 + (bArr[r5] & 255));
                            }
                            if (b11 >= -40 && b11 <= -17) {
                                return BigDecimal.valueOf(b11 + ISO7816.INS_VERIFY_20);
                            }
                            if (b11 >= -56 && b11 <= -41) {
                                this.f7645c = i11 + 2;
                                return BigDecimal.valueOf(((b11 + 48) << 8) + (bArr[i12] & 255));
                            }
                            if (b11 >= -64 && b11 <= -57) {
                                this.f7645c = i11 + 2;
                                int i18 = ((b11 + 60) << 16) + ((bArr[i12] & 255) << 8);
                                this.f7645c = i11 + 3;
                                return BigDecimal.valueOf(i18 + (bArr[r5] & 255));
                            }
                            if (b11 < 73 || b11 > 120) {
                                throw new JSONException("not support type :" + C3873i.m10555M(b11));
                            }
                            int i19 = b11 - 73;
                            String str4 = new String(bArr, i12, i19, StandardCharsets.ISO_8859_1);
                            this.f7645c += i19;
                            return new BigDecimal(str4);
                    }
            }
        }
        int i21 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
        this.f7645c = i11 + 5;
        return BigDecimal.valueOf(i21);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: g1 */
    public final void mo10106g1() {
        this.f7645c++;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: g2 */
    public BigInteger mo10107g2() {
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        int i12 = i11 + 1;
        this.f7645c = i12;
        byte b11 = bArr[i11];
        if (b11 != -111) {
            if (b11 != 72) {
                if (b11 == 124) {
                    int iMo10167x2 = mo10167x2();
                    String str = new String(this.f7778N, this.f7645c, iMo10167x2, StandardCharsets.UTF_16LE);
                    this.f7645c += iMo10167x2;
                    return str.indexOf(46) == -1 ? new BigInteger(str) : new BigDecimal(str).toBigInteger();
                }
                if (b11 == 121) {
                    int iMo10167x22 = mo10167x2();
                    String str2 = new String(this.f7778N, this.f7645c, iMo10167x22, StandardCharsets.US_ASCII);
                    this.f7645c += iMo10167x22;
                    return str2.indexOf(46) == -1 ? new BigInteger(str2) : new BigDecimal(str2).toBigInteger();
                }
                if (b11 == 122) {
                    int iMo10167x23 = mo10167x2();
                    String str3 = new String(this.f7778N, this.f7645c, iMo10167x23, StandardCharsets.UTF_8);
                    this.f7645c += iMo10167x23;
                    return str3.indexOf(46) == -1 ? new BigInteger(str3) : new BigDecimal(str3).toBigInteger();
                }
                switch (b11) {
                    case -81:
                        return null;
                    case -80:
                    case -78:
                        return BigInteger.ZERO;
                    case -79:
                    case -77:
                        return BigInteger.ONE;
                    case -76:
                        return BigInteger.valueOf(mo10172z2());
                    case -75:
                        long j11 = (bArr[i11 + 8] & 255) + ((bArr[i11 + 7] & 255) << 8) + ((bArr[i11 + 6] & 255) << 16) + ((bArr[i11 + 5] & 255) << 24) + ((bArr[i11 + 4] & 255) << 32) + ((bArr[i11 + 3] & 255) << 40) + ((bArr[i11 + 2] & 255) << 48) + (bArr[i12] << 56);
                        this.f7645c = i11 + 9;
                        return BigInteger.valueOf((long) Double.longBitsToDouble(j11));
                    case -74:
                        return BigInteger.valueOf(mo10167x2());
                    case -73:
                        int i13 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
                        this.f7645c = i11 + 5;
                        return BigInteger.valueOf((long) Float.intBitsToFloat(i13));
                    default:
                        switch (b11) {
                            case -71:
                                int iMo10167x24 = mo10167x2();
                                BigInteger bigIntegerMo10107g2 = mo10107g2();
                                return (iMo10167x24 == 0 ? new BigDecimal(bigIntegerMo10107g2) : new BigDecimal(bigIntegerMo10107g2, iMo10167x24)).toBigInteger();
                            case -70:
                                return BigInteger.valueOf(mo10172z2());
                            case -69:
                                break;
                            case -68:
                                int i14 = (bArr[i11 + 2] & 255) + (bArr[i12] << 8);
                                this.f7645c = i11 + 3;
                                return BigInteger.valueOf(i14);
                            case -67:
                                this.f7645c = i11 + 2;
                                return BigInteger.valueOf(bArr[i12]);
                            case -66:
                                long j12 = (bArr[i11 + 8] & 255) + ((bArr[i11 + 7] & 255) << 8) + ((bArr[i11 + 6] & 255) << 16) + ((bArr[i11 + 5] & 255) << 24) + ((bArr[i11 + 4] & 255) << 32) + ((bArr[i11 + 3] & 255) << 40) + ((bArr[i11 + 2] & 255) << 48) + (bArr[i12] << 56);
                                this.f7645c = i11 + 9;
                                return BigInteger.valueOf(j12);
                            case -65:
                                break;
                            default:
                                if (b11 >= -16 && b11 <= 47) {
                                    return BigInteger.valueOf(b11);
                                }
                                if (b11 >= 48 && b11 <= 63) {
                                    this.f7645c = i11 + 2;
                                    return BigInteger.valueOf(((b11 - 56) << 8) + (bArr[i12] & 255));
                                }
                                if (b11 >= 64 && b11 <= 71) {
                                    int i15 = (b11 + InterfaceC3877j.a.f7799G) << 16;
                                    this.f7645c = i11 + 2;
                                    int i16 = i15 + ((bArr[i12] & 255) << 8);
                                    this.f7645c = i11 + 3;
                                    return BigInteger.valueOf(i16 + (bArr[r5] & 255));
                                }
                                if (b11 >= -40 && b11 <= -17) {
                                    return BigInteger.valueOf(b11 + ISO7816.INS_VERIFY_20);
                                }
                                if (b11 >= -56 && b11 <= -41) {
                                    this.f7645c = i11 + 2;
                                    return BigInteger.valueOf(((b11 + 48) << 8) + (bArr[i12] & 255));
                                }
                                if (b11 >= -64 && b11 <= -57) {
                                    this.f7645c = i11 + 2;
                                    int i17 = ((b11 + 60) << 16) + ((bArr[i12] & 255) << 8);
                                    this.f7645c = i11 + 3;
                                    return BigInteger.valueOf(i17 + (bArr[r5] & 255));
                                }
                                if (b11 < 73 || b11 > 120) {
                                    throw new JSONException("not support type :" + C3873i.m10555M(b11));
                                }
                                int i18 = b11 - 73;
                                String str4 = new String(bArr, i12, i18, StandardCharsets.ISO_8859_1);
                                this.f7645c += i18;
                                return new BigInteger(str4);
                        }
                }
            }
            int i19 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
            this.f7645c = i11 + 5;
            return BigInteger.valueOf(i19);
        }
        int iMo10167x25 = mo10167x2();
        byte[] bArr2 = new byte[iMo10167x25];
        System.arraycopy(this.f7778N, this.f7645c, bArr2, 0, iMo10167x25);
        this.f7645c += iMo10167x25;
        return new BigInteger(bArr2);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x027c  */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: g3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo10108g3() {
        long jMo10628e;
        long j11;
        long j12;
        int iMo10167x2;
        int iMo10167x22;
        long jM11246a;
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        byte b11 = bArr[i11];
        this.f7783S = b11;
        if (b11 >= -16 && b11 <= 72) {
            if (b11 >= -16 && b11 <= 47) {
                this.f7645c = i11 + 1;
                iMo10167x22 = b11;
            } else {
                if (b11 >= 48 && b11 <= 63) {
                    int i12 = i11 + 1;
                    this.f7645c = i11 + 2;
                    return ((b11 - 56) << 8) + (bArr[i12] & 255);
                }
                iMo10167x22 = mo10167x2();
            }
            if (iMo10167x22 < 0) {
                this.f7782R = this.f7783S;
                jM11246a = this.f7787W.mo10628e(-iMo10167x22);
            } else {
                long[] jArr = this.f7788X;
                int i13 = iMo10167x22 * 2;
                long j13 = jArr[i13];
                if (j13 == 0) {
                    long j14 = jArr[i13 + 1];
                    int i14 = (int) j14;
                    this.f7783S = (byte) i14;
                    this.f7782R = i14 >> 8;
                    this.f7784T = (int) (j14 >> 32);
                    jM11246a = C4279x.m11246a(mo10033D0());
                } else {
                    jM11246a = j13;
                }
            }
            if (jM11246a != -1) {
                return jM11246a;
            }
            throw new JSONException("type ref not found : " + iMo10167x22);
        }
        int i15 = i11 + 1;
        this.f7645c = i15;
        this.f7784T = i15;
        if (b11 >= 73 && b11 <= 120) {
            this.f7782R = b11 - 73;
        } else {
            if (b11 != 121 && b11 != 122 && b11 != 123 && b11 != 124 && b11 != 125) {
                throw new JSONException("string value not support input " + C3873i.m10555M(this.f7781Q) + " offset " + this.f7645c + "/" + this.f7778N.length);
            }
            this.f7782R = m10586z3();
            this.f7784T = this.f7645c;
        }
        int i16 = this.f7782R;
        if (i16 < 0) {
            jMo10628e = this.f7787W.mo10628e(-i16);
        } else {
            byte b12 = this.f7783S;
            long j15 = -3750763034362895579L;
            if (b12 == 122) {
                int i17 = this.f7645c + i16;
                while (true) {
                    int i18 = this.f7645c;
                    if (i18 < i17) {
                        byte[] bArr2 = this.f7778N;
                        byte b13 = bArr2[i18];
                        if (b13 >= 0) {
                            this.f7645c = i18 + 1;
                        } else {
                            switch ((b13 & 255) >> 4) {
                                case 12:
                                case 13:
                                    byte b14 = bArr2[i18 + 1];
                                    if ((b14 & 192) != 128) {
                                        throw new JSONException("malformed input around byte " + this.f7645c);
                                    }
                                    b13 = (char) ((b14 & 63) | ((b13 & 31) << 6));
                                    this.f7645c = i18 + 2;
                                    break;
                                case 14:
                                    byte b15 = bArr2[i18 + 1];
                                    byte b16 = bArr2[i18 + 2];
                                    if ((b15 & 192) != 128 || (b16 & 192) != 128) {
                                        break;
                                    } else {
                                        b13 = (char) ((b16 & 63) | ((b13 & 15) << 12) | ((b15 & 63) << 6));
                                        this.f7645c = i18 + 3;
                                        break;
                                    }
                                default:
                                    throw new JSONException("malformed input around byte " + this.f7645c);
                            }
                        }
                        j15 = (j15 ^ b13) * 1099511628211L;
                    } else {
                        jMo10628e = j15;
                    }
                }
                throw new JSONException("malformed input around byte " + this.f7645c);
            }
            int i19 = 0;
            if (b12 == 123 || b12 == 125) {
                jMo10628e = -3750763034362895579L;
                while (i19 < this.f7782R) {
                    byte[] bArr3 = this.f7778N;
                    int i21 = this.f7645c;
                    jMo10628e = (jMo10628e ^ ((char) ((bArr3[(i21 + i19) + 1] & 255) | ((bArr3[i21 + i19] & 255) << 8)))) * 1099511628211L;
                    i19 += 2;
                }
            } else if (b12 == 124) {
                jMo10628e = -3750763034362895579L;
                while (i19 < this.f7782R) {
                    byte b17 = this.f7778N[this.f7645c + i19];
                    jMo10628e = (jMo10628e ^ ((char) (((r3[(r4 + i19) + 1] & 255) << 8) | (b17 & 255)))) * 1099511628211L;
                    i19 += 2;
                }
            } else if (!C3885l.f7888f || i16 > 8) {
                jMo10628e = 0;
                if (jMo10628e == 0) {
                    jMo10628e = -3750763034362895579L;
                    while (i19 < this.f7782R) {
                        byte[] bArr4 = this.f7778N;
                        this.f7645c = this.f7645c + 1;
                        jMo10628e = (jMo10628e ^ bArr4[r4]) * 1099511628211L;
                        i19++;
                    }
                }
            } else {
                int i22 = this.f7645c;
                long j16 = 0;
                for (int i23 = 0; i23 < this.f7782R; i23++) {
                    byte[] bArr5 = this.f7778N;
                    int i24 = this.f7645c;
                    byte b18 = bArr5[i24];
                    if (b18 < 0 || (b18 == 0 && bArr5[i22] == 0)) {
                        this.f7645c = i22;
                        jMo10628e = 0;
                        if (jMo10628e == 0) {
                        }
                    } else {
                        switch (i23) {
                            case 0:
                                j16 = b18;
                                continue;
                                this.f7645c = i24 + 1;
                            case 1:
                                j11 = b18 << 8;
                                j12 = 255;
                                break;
                            case 2:
                                j11 = b18 << 16;
                                j12 = WebSocketProtocol.PAYLOAD_SHORT_MAX;
                                break;
                            case 3:
                                j11 = b18 << 24;
                                j12 = 16777215;
                                break;
                            case 4:
                                j11 = b18 << 32;
                                j12 = 4294967295L;
                                break;
                            case 5:
                                j11 = b18 << 40;
                                j12 = 1099511627775L;
                                break;
                            case 6:
                                j11 = b18 << 48;
                                j12 = 281474976710655L;
                                break;
                            case 7:
                                j11 = b18 << 56;
                                j12 = 72057594037927935L;
                                break;
                            default:
                                continue;
                                this.f7645c = i24 + 1;
                        }
                        j16 = j11 + (j16 & j12);
                        this.f7645c = i24 + 1;
                    }
                }
                jMo10628e = j16;
                if (jMo10628e == 0) {
                }
            }
        }
        byte[] bArr6 = this.f7778N;
        int i25 = this.f7645c;
        byte b19 = bArr6[i25];
        this.f7781Q = b19;
        if (b19 < -16 || b19 > 47) {
            iMo10167x2 = mo10167x2();
        } else {
            this.f7645c = i25 + 1;
            iMo10167x2 = b19;
        }
        int i26 = iMo10167x2 * 2;
        int i27 = i26 + 2;
        long[] jArr2 = this.f7788X;
        if (jArr2.length < i27) {
            this.f7788X = Arrays.copyOf(jArr2, jArr2.length + 16);
        }
        this.f7788X[i26 + 1] = (this.f7784T << 32) + (this.f7782R << 8) + this.f7783S;
        return jMo10628e;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: h1 */
    public final boolean mo10110h1() {
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        if (bArr[i11] != 73) {
            return false;
        }
        this.f7645c = i11 + 1;
        return true;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: h2 */
    public byte[] mo10111h2() {
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        this.f7645c = i11 + 1;
        byte b11 = bArr[i11];
        if (b11 != -111) {
            throw new JSONException("not support input : " + C3873i.m10555M(b11));
        }
        int iM10586z3 = m10586z3();
        byte[] bArr2 = new byte[iM10586z3];
        System.arraycopy(this.f7778N, this.f7645c, bArr2, 0, iM10586z3);
        this.f7645c += iM10586z3;
        return bArr2;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: h3 */
    public UUID mo10112h3() {
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        int i12 = i11 + 1;
        this.f7645c = i12;
        byte b11 = bArr[i11];
        if (b11 == -111) {
            int iM10586z3 = m10586z3();
            if (iM10586z3 != 16) {
                throw new JSONException("uuid not support " + iM10586z3);
            }
            byte[] bArr2 = this.f7778N;
            int i13 = this.f7645c;
            long j11 = (bArr2[i13 + 7] & 255) + ((bArr2[i13 + 6] & 255) << 8) + ((bArr2[i13 + 5] & 255) << 16) + ((bArr2[i13 + 4] & 255) << 24) + ((bArr2[i13 + 3] & 255) << 32) + ((bArr2[i13 + 2] & 255) << 40) + ((bArr2[i13 + 1] & 255) << 48) + (bArr2[i13] << 56);
            this.f7645c = i13 + 8;
            long j12 = (bArr2[i13 + 15] & 255) + ((bArr2[i13 + 14] & 255) << 8) + ((bArr2[i13 + 13] & 255) << 16) + ((bArr2[i13 + 12] & 255) << 24) + ((bArr2[i13 + 11] & 255) << 32) + ((bArr2[i13 + 10] & 255) << 40) + ((bArr2[i13 + 9] & 255) << 48) + (bArr2[r9] << 56);
            this.f7645c = i13 + 16;
            return new UUID(j11, j12);
        }
        if (b11 == -81) {
            return null;
        }
        if (b11 == 105) {
            long jM11238b = C4273t0.m11238b(bArr, i12);
            long jM11238b2 = C4273t0.m11238b(this.f7778N, this.f7645c + 4);
            long jM11238b3 = C4273t0.m11238b(this.f7778N, this.f7645c + 8);
            long jM11238b4 = C4273t0.m11238b(this.f7778N, this.f7645c + 12);
            long jM11238b5 = C4273t0.m11238b(this.f7778N, this.f7645c + 16);
            long jM11238b6 = C4273t0.m11238b(this.f7778N, this.f7645c + 20);
            long jM11238b7 = C4273t0.m11238b(this.f7778N, this.f7645c + 24);
            long jM11238b8 = C4273t0.m11238b(this.f7778N, this.f7645c + 28);
            if ((jM11238b | jM11238b2 | jM11238b3 | jM11238b4 | jM11238b5 | jM11238b6 | jM11238b7 | jM11238b8) >= 0) {
                this.f7645c += 32;
                return new UUID((jM11238b << 48) | (jM11238b2 << 32) | (jM11238b3 << 16) | jM11238b4, jM11238b8 | (jM11238b5 << 48) | (jM11238b6 << 32) | (jM11238b7 << 16));
            }
            throw new JSONException("Invalid UUID string:  " + new String(this.f7778N, this.f7645c, 32, StandardCharsets.US_ASCII));
        }
        if (b11 == 109) {
            byte b12 = bArr[i11 + 9];
            byte b13 = bArr[i11 + 14];
            byte b14 = bArr[i11 + 19];
            byte b15 = bArr[i11 + 24];
            if (b12 == 45 && b13 == 45 && b14 == 45 && b15 == 45) {
                long jM11238b9 = C4273t0.m11238b(bArr, i12);
                long jM11238b10 = C4273t0.m11238b(this.f7778N, this.f7645c + 4);
                long jM11238b11 = C4273t0.m11238b(this.f7778N, this.f7645c + 9);
                long jM11238b12 = C4273t0.m11238b(this.f7778N, this.f7645c + 14);
                long jM11238b13 = C4273t0.m11238b(this.f7778N, this.f7645c + 19);
                long jM11238b14 = C4273t0.m11238b(this.f7778N, this.f7645c + 24);
                long jM11238b15 = C4273t0.m11238b(this.f7778N, this.f7645c + 28);
                long jM11238b16 = C4273t0.m11238b(this.f7778N, this.f7645c + 32);
                if ((jM11238b9 | jM11238b10 | jM11238b11 | jM11238b12 | jM11238b13 | jM11238b14 | jM11238b15 | jM11238b16) >= 0) {
                    this.f7645c += 36;
                    return new UUID((jM11238b9 << 48) | (jM11238b10 << 32) | (jM11238b11 << 16) | jM11238b12, jM11238b16 | (jM11238b13 << 48) | (jM11238b14 << 32) | (jM11238b15 << 16));
                }
            }
            throw new JSONException("Invalid UUID string:  " + new String(this.f7778N, this.f7645c, 36, StandardCharsets.US_ASCII));
        }
        if (b11 != 121 && b11 != 122) {
            throw new JSONException("type not support : " + C3873i.m10555M(b11));
        }
        int iM10586z32 = m10586z3();
        if (iM10586z32 == 32) {
            long jM11238b17 = C4273t0.m11238b(this.f7778N, this.f7645c);
            long jM11238b18 = C4273t0.m11238b(this.f7778N, this.f7645c + 4);
            long jM11238b19 = C4273t0.m11238b(this.f7778N, this.f7645c + 8);
            long jM11238b20 = C4273t0.m11238b(this.f7778N, this.f7645c + 12);
            long jM11238b21 = C4273t0.m11238b(this.f7778N, this.f7645c + 16);
            long jM11238b22 = C4273t0.m11238b(this.f7778N, this.f7645c + 20);
            long jM11238b23 = C4273t0.m11238b(this.f7778N, this.f7645c + 24);
            long jM11238b24 = C4273t0.m11238b(this.f7778N, this.f7645c + 28);
            if ((jM11238b17 | jM11238b18 | jM11238b19 | jM11238b20 | jM11238b21 | jM11238b22 | jM11238b23 | jM11238b24) >= 0) {
                this.f7645c += 32;
                return new UUID((jM11238b18 << 32) | (jM11238b17 << 48) | (jM11238b19 << 16) | jM11238b20, jM11238b24 | (jM11238b21 << 48) | (jM11238b22 << 32) | (jM11238b23 << 16));
            }
        } else if (iM10586z32 == 36) {
            byte[] bArr3 = this.f7778N;
            int i14 = this.f7645c;
            byte b16 = bArr3[i14 + 8];
            byte b17 = bArr3[i14 + 13];
            byte b18 = bArr3[i14 + 18];
            byte b19 = bArr3[i14 + 23];
            if (b16 == 45 && b17 == 45 && b18 == 45 && b19 == 45) {
                long jM11238b25 = C4273t0.m11238b(bArr3, i14);
                long jM11238b26 = C4273t0.m11238b(this.f7778N, this.f7645c + 4);
                long jM11238b27 = C4273t0.m11238b(this.f7778N, this.f7645c + 9);
                long jM11238b28 = C4273t0.m11238b(this.f7778N, this.f7645c + 14);
                long jM11238b29 = C4273t0.m11238b(this.f7778N, this.f7645c + 19);
                long jM11238b30 = C4273t0.m11238b(this.f7778N, this.f7645c + 24);
                long jM11238b31 = C4273t0.m11238b(this.f7778N, this.f7645c + 28);
                long jM11238b32 = C4273t0.m11238b(this.f7778N, this.f7645c + 32);
                if ((jM11238b25 | jM11238b26 | jM11238b27 | jM11238b28 | jM11238b29 | jM11238b30 | jM11238b31 | jM11238b32) >= 0) {
                    this.f7645c += 36;
                    return new UUID((jM11238b25 << 48) | (jM11238b26 << 32) | (jM11238b27 << 16) | jM11238b28, (jM11238b29 << 48) | (jM11238b30 << 32) | (jM11238b31 << 16) | jM11238b32);
                }
            }
        }
        String str = new String(this.f7778N, this.f7645c, iM10586z32, StandardCharsets.UTF_8);
        this.f7645c += iM10586z32;
        throw new JSONException("Invalid UUID string:  " + str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00fc, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("malformed input around byte " + r36.f7645c);
     */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02c5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0354 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03d6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01da A[RETURN] */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: i3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo10115i3() {
        long j11;
        long j12;
        long j13;
        long j14;
        long j15;
        long j16;
        long j17;
        long j18;
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        byte b11 = bArr[i11];
        this.f7783S = b11;
        int i12 = i11 + 1;
        this.f7645c = i12;
        this.f7784T = i12;
        if (b11 >= 73 && b11 <= 120) {
            this.f7782R = b11 + InterfaceC3877j.a.f7791B;
        } else {
            if (b11 != 121 && b11 != 122 && b11 != 123 && b11 != 124 && b11 != 125) {
                throw new JSONException("string value not support input " + C3873i.m10555M(this.f7781Q) + " offset " + this.f7645c + "/" + this.f7778N.length);
            }
            this.f7782R = m10586z3();
            this.f7784T = this.f7645c;
        }
        int i13 = this.f7782R;
        if (i13 < 0) {
            return this.f7787W.mo10628e(-i13);
        }
        byte b12 = this.f7783S;
        if (b12 != 122) {
            if (b12 == 123) {
                byte[] bArr2 = this.f7778N;
                int i14 = this.f7645c;
                byte b13 = bArr2[i14];
                if (b13 != -2 || bArr2[i14 + 1] != -1) {
                    if (b13 == -1 && bArr2[i14 + 1] == -2) {
                        long j19 = -3750763034362895579L;
                        for (int i15 = 2; i15 < this.f7782R; i15 += 2) {
                            byte b14 = this.f7778N[this.f7645c + i15];
                            j19 = (j19 ^ ((char) (((r2[(r3 + i15) + 1] & 255) << 8) | (b14 & 255)))) * 1099511628211L;
                        }
                        return j19;
                    }
                    long j21 = -3750763034362895579L;
                    for (int i16 = 0; i16 < this.f7782R; i16 += 2) {
                        byte b15 = this.f7778N[this.f7645c + i16];
                        j21 = (j21 ^ ((char) (((r2[(r3 + i16) + 1] & 255) << 8) | (b15 & 255)))) * 1099511628211L;
                    }
                    return j21;
                }
                if (C3885l.f7888f && i13 <= 16) {
                    long j22 = 0;
                    for (int i17 = 2; i17 < this.f7782R; i17 += 2) {
                        byte[] bArr3 = this.f7778N;
                        int i18 = this.f7645c;
                        char c11 = (char) ((bArr3[i18 + i17 + 1] & 255) | ((bArr3[i18 + i17] & 255) << 8));
                        if (c11 > 127 || (i17 == 0 && c11 == 0)) {
                            j22 = 0;
                            if (j22 != 0) {
                                return j22;
                            }
                        } else {
                            byte b16 = (byte) c11;
                            switch ((i17 - 2) >> 1) {
                                case 0:
                                    j22 = b16;
                                    continue;
                                case 1:
                                    j17 = b16 << 8;
                                    j18 = j22 & 255;
                                    break;
                                case 2:
                                    j17 = b16 << 16;
                                    j18 = j22 & WebSocketProtocol.PAYLOAD_SHORT_MAX;
                                    break;
                                case 3:
                                    j17 = b16 << 24;
                                    j18 = j22 & 16777215;
                                    break;
                                case 4:
                                    j17 = b16 << 32;
                                    j18 = j22 & 4294967295L;
                                    break;
                                case 5:
                                    j17 = b16 << 40;
                                    j18 = j22 & 1099511627775L;
                                    break;
                                case 6:
                                    j17 = b16 << 48;
                                    j18 = j22 & 281474976710655L;
                                    break;
                                case 7:
                                    j17 = b16 << 56;
                                    j18 = j22 & 72057594037927935L;
                                    break;
                                default:
                            }
                            j22 = j18 + j17;
                        }
                    }
                    if (j22 != 0) {
                    }
                }
                long j23 = -3750763034362895579L;
                for (int i19 = 2; i19 < this.f7782R; i19 += 2) {
                    byte[] bArr4 = this.f7778N;
                    int i21 = this.f7645c;
                    j23 = (j23 ^ ((char) ((bArr4[(i21 + i19) + 1] & 255) | ((bArr4[i21 + i19] & 255) << 8)))) * 1099511628211L;
                }
                return j23;
            }
            if (b12 == 125) {
                if (C3885l.f7888f && i13 <= 16) {
                    long j24 = 0;
                    for (int i22 = 0; i22 < this.f7782R; i22 += 2) {
                        byte[] bArr5 = this.f7778N;
                        int i23 = this.f7645c;
                        char c12 = (char) ((bArr5[i23 + i22 + 1] & 255) | ((bArr5[i23 + i22] & 255) << 8));
                        if (c12 > 127 || (i22 == 0 && c12 == 0)) {
                            j24 = 0;
                            if (j24 != 0) {
                                return j24;
                            }
                        } else {
                            byte b17 = (byte) c12;
                            switch (i22 >> 1) {
                                case 0:
                                    j24 = b17;
                                    continue;
                                case 1:
                                    j15 = b17 << 8;
                                    j16 = j24 & 255;
                                    break;
                                case 2:
                                    j15 = b17 << 16;
                                    j16 = j24 & WebSocketProtocol.PAYLOAD_SHORT_MAX;
                                    break;
                                case 3:
                                    j15 = b17 << 24;
                                    j16 = j24 & 16777215;
                                    break;
                                case 4:
                                    j15 = b17 << 32;
                                    j16 = j24 & 4294967295L;
                                    break;
                                case 5:
                                    j15 = b17 << 40;
                                    j16 = j24 & 1099511627775L;
                                    break;
                                case 6:
                                    j15 = b17 << 48;
                                    j16 = j24 & 281474976710655L;
                                    break;
                                case 7:
                                    j15 = b17 << 56;
                                    j16 = j24 & 72057594037927935L;
                                    break;
                                default:
                            }
                            j24 = j16 + j15;
                        }
                    }
                    if (j24 != 0) {
                    }
                }
                long j25 = -3750763034362895579L;
                for (int i24 = 0; i24 < this.f7782R; i24 += 2) {
                    byte[] bArr6 = this.f7778N;
                    int i25 = this.f7645c;
                    j25 = (j25 ^ ((char) ((bArr6[(i25 + i24) + 1] & 255) | ((bArr6[i25 + i24] & 255) << 8)))) * 1099511628211L;
                }
                return j25;
            }
            if (b12 != 124) {
                if (C3885l.f7888f && i13 <= 8) {
                    int i26 = this.f7645c;
                    long j26 = 0;
                    for (int i27 = 0; i27 < this.f7782R; i27++) {
                        byte[] bArr7 = this.f7778N;
                        int i28 = this.f7645c;
                        byte b18 = bArr7[i28];
                        if (b18 < 0 || (b18 == 0 && bArr7[i26] == 0)) {
                            this.f7645c = i26;
                            j26 = 0;
                            if (j26 != 0) {
                                return j26;
                            }
                        } else {
                            switch (i27) {
                                case 0:
                                    j26 = b18;
                                    continue;
                                    this.f7645c = i28 + 1;
                                case 1:
                                    j11 = b18 << 8;
                                    j12 = j26 & 255;
                                    break;
                                case 2:
                                    j11 = b18 << 16;
                                    j12 = j26 & WebSocketProtocol.PAYLOAD_SHORT_MAX;
                                    break;
                                case 3:
                                    j11 = b18 << 24;
                                    j12 = j26 & 16777215;
                                    break;
                                case 4:
                                    j11 = b18 << 32;
                                    j12 = j26 & 4294967295L;
                                    break;
                                case 5:
                                    j11 = b18 << 40;
                                    j12 = j26 & 1099511627775L;
                                    break;
                                case 6:
                                    j11 = b18 << 48;
                                    j12 = j26 & 281474976710655L;
                                    break;
                                case 7:
                                    j11 = b18 << 56;
                                    j12 = j26 & 72057594037927935L;
                                    break;
                                default:
                                    this.f7645c = i28 + 1;
                            }
                            j26 = j12 + j11;
                            this.f7645c = i28 + 1;
                        }
                    }
                    if (j26 != 0) {
                    }
                }
                long j27 = -3750763034362895579L;
                for (int i29 = 0; i29 < this.f7782R; i29++) {
                    byte[] bArr8 = this.f7778N;
                    this.f7645c = this.f7645c + 1;
                    j27 = (bArr8[r3] ^ j27) * 1099511628211L;
                }
                return j27;
            }
            if (C3885l.f7888f && i13 <= 16) {
                long j28 = 0;
                for (int i31 = 0; i31 < this.f7782R; i31 += 2) {
                    byte[] bArr9 = this.f7778N;
                    int i32 = this.f7645c;
                    char c13 = (char) (((bArr9[(i32 + i31) + 1] & 255) << 8) | (bArr9[i32 + i31] & 255));
                    if (c13 > 127 || (i31 == 0 && c13 == 0)) {
                        j28 = 0;
                        if (j28 != 0) {
                            return j28;
                        }
                    } else {
                        byte b19 = (byte) c13;
                        switch (i31 >> 1) {
                            case 0:
                                j28 = b19;
                                continue;
                            case 1:
                                j13 = b19 << 8;
                                j14 = j28 & 255;
                                break;
                            case 2:
                                j13 = b19 << 16;
                                j14 = j28 & WebSocketProtocol.PAYLOAD_SHORT_MAX;
                                break;
                            case 3:
                                j13 = b19 << 24;
                                j14 = j28 & 16777215;
                                break;
                            case 4:
                                j13 = b19 << 32;
                                j14 = j28 & 4294967295L;
                                break;
                            case 5:
                                j13 = b19 << 40;
                                j14 = j28 & 1099511627775L;
                                break;
                            case 6:
                                j13 = b19 << 48;
                                j14 = j28 & 281474976710655L;
                                break;
                            case 7:
                                j13 = b19 << 56;
                                j14 = j28 & 72057594037927935L;
                                break;
                            default:
                        }
                        j28 = j14 + j13;
                    }
                }
                if (j28 != 0) {
                }
            }
            long j29 = -3750763034362895579L;
            for (int i33 = 0; i33 < this.f7782R; i33 += 2) {
                byte b21 = this.f7778N[this.f7645c + i33];
                j29 = (j29 ^ ((char) (((r2[(r3 + i33) + 1] & 255) << 8) | (b21 & 255)))) * 1099511628211L;
            }
            return j29;
        }
        int i34 = this.f7645c + i13;
        long j31 = -3750763034362895579L;
        while (true) {
            int i35 = this.f7645c;
            if (i35 >= i34) {
                return j31;
            }
            byte[] bArr10 = this.f7778N;
            byte b22 = bArr10[i35];
            if (b22 >= 0) {
                this.f7645c = i35 + 1;
            } else {
                switch ((b22 & 255) >> 4) {
                    case 12:
                    case 13:
                        byte b23 = bArr10[i35 + 1];
                        if ((b23 & 192) != 128) {
                            throw new JSONException("malformed input around byte " + this.f7645c);
                        }
                        b22 = (char) ((b23 & 63) | ((b22 & 31) << 6));
                        this.f7645c = i35 + 2;
                        break;
                    case 14:
                        byte b24 = bArr10[i35 + 1];
                        byte b25 = bArr10[i35 + 2];
                        if ((b24 & 192) != 128 || (b25 & 192) != 128) {
                            break;
                        } else {
                            b22 = (char) ((b25 & 63) | ((b22 & 15) << 12) | ((b24 & 63) << 6));
                            this.f7645c = i35 + 3;
                            break;
                        }
                        break;
                    default:
                        throw new JSONException("malformed input around byte " + this.f7645c);
                }
            }
            j31 = (j31 ^ b22) * 1099511628211L;
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: j1 */
    public boolean mo10116j1(byte b11) {
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        if (bArr[i11] != b11) {
            return false;
        }
        this.f7645c = i11 + 1;
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:104:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x016d  */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: j2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo10117j2() {
        int iM10586z3;
        byte b11;
        this.f7650h = false;
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        int i12 = i11 + 1;
        this.f7645c = i12;
        byte b12 = bArr[i11];
        if (b12 == 0) {
            return false;
        }
        if (b12 != 1) {
            char c11 = 2;
            if (b12 != 74) {
                if (b12 != 121) {
                    if (b12 == 124) {
                        int iM10586z32 = m10586z3();
                        this.f7782R = iM10586z32;
                        String str = new String(this.f7778N, this.f7645c, iM10586z32, StandardCharsets.UTF_16LE);
                        this.f7645c += this.f7782R;
                        switch (str.hashCode()) {
                            case 48:
                                if (!str.equals("0")) {
                                    c11 = 65535;
                                    break;
                                } else {
                                    c11 = 0;
                                    break;
                                }
                            case 49:
                                if (str.equals("1")) {
                                    c11 = 1;
                                    break;
                                }
                                break;
                            case PoiResult.Contents.ADVERTISE_INFO_FIELD_NUMBER /* 78 */:
                                if (!str.equals("N")) {
                                }
                                break;
                            case 89:
                                if (str.equals("Y")) {
                                    c11 = 3;
                                    break;
                                }
                                break;
                        }
                        switch (c11) {
                            case 0:
                            case 2:
                                return false;
                            case 1:
                            case 3:
                                return true;
                            default:
                                throw new JSONException("not support input " + str);
                        }
                    }
                    if (b12 == 77) {
                        b11 = bArr[i12];
                        if (b11 != 116 && bArr[i11 + 2] == 114 && bArr[i11 + 3] == 117 && bArr[i11 + 4] == 101) {
                            this.f7645c = i11 + 5;
                            return true;
                        }
                        if (b11 == 84 && bArr[i11 + 2] == 82 && bArr[i11 + 3] == 85 && bArr[i11 + 4] == 69) {
                            this.f7645c = i11 + 5;
                            return true;
                        }
                    } else if (b12 != 78) {
                        switch (b12) {
                            case -81:
                                this.f7650h = true;
                                return false;
                            case -80:
                                return false;
                            case -79:
                                break;
                            default:
                                throw new JSONException("not support type : " + C3873i.m10555M(b12));
                        }
                    }
                }
                iM10586z3 = m10586z3();
                this.f7782R = iM10586z3;
                if (iM10586z3 != 1) {
                    byte[] bArr2 = this.f7778N;
                    int i13 = this.f7645c;
                    byte b13 = bArr2[i13];
                    if (b13 == 89) {
                        this.f7645c = i13 + 1;
                        return true;
                    }
                    if (b13 == 78) {
                        this.f7645c = i13 + 1;
                        return true;
                    }
                } else {
                    if (iM10586z3 == 4) {
                        byte[] bArr3 = this.f7778N;
                        int i14 = this.f7645c;
                        if (bArr3[i14] == 116 && bArr3[i14 + 1] == 114 && bArr3[i14 + 2] == 117 && bArr3[i14 + 3] == 101) {
                            this.f7645c = i14 + 4;
                            return true;
                        }
                    }
                    if (iM10586z3 == 5) {
                        byte[] bArr4 = this.f7778N;
                        int i15 = this.f7645c;
                        byte b14 = bArr4[i15];
                        if (b14 == 102 && bArr4[i15 + 1] == 97 && bArr4[i15 + 2] == 108 && bArr4[i15 + 3] == 115 && bArr4[i15 + 4] == 101) {
                            this.f7645c = i15 + 5;
                            return false;
                        }
                        if (b14 == 70 && bArr4[i15 + 1] == 65 && bArr4[i15 + 2] == 76 && bArr4[i15 + 3] == 83 && bArr4[i15 + 4] == 69) {
                            this.f7645c = i15 + 5;
                            return false;
                        }
                    }
                }
                String str2 = new String(this.f7778N, this.f7645c, iM10586z3, StandardCharsets.US_ASCII);
                this.f7645c += this.f7782R;
                throw new JSONException("not support input " + str2);
            }
            byte b15 = bArr[i12];
            if (b15 == 49 || b15 == 89) {
                this.f7645c = i11 + 2;
            } else {
                if (b15 == 48 || b15 == 78) {
                    this.f7645c = i11 + 2;
                    return false;
                }
                b11 = bArr[i12];
                if (b11 != 116) {
                }
                if (b11 == 84) {
                    this.f7645c = i11 + 5;
                    return true;
                }
            }
            byte b16 = bArr[i12];
            if (b16 == 102 && bArr[i11 + 2] == 97 && bArr[i11 + 3] == 108 && bArr[i11 + 4] == 115 && bArr[i11 + 5] == 101) {
                this.f7645c = i11 + 6;
                return false;
            }
            if (b16 == 70 && bArr[i11 + 2] == 65 && bArr[i11 + 3] == 76 && bArr[i11 + 4] == 83 && bArr[i11 + 5] == 69) {
                this.f7645c = i11 + 6;
                return false;
            }
            iM10586z3 = m10586z3();
            this.f7782R = iM10586z3;
            if (iM10586z3 != 1) {
            }
            String str22 = new String(this.f7778N, this.f7645c, iM10586z3, StandardCharsets.US_ASCII);
            this.f7645c += this.f7782R;
            throw new JSONException("not support input " + str22);
        }
        return true;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: j3 */
    public ZonedDateTime mo10118j3() {
        ZoneId zoneIdOf;
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        int i12 = i11 + 1;
        this.f7645c = i12;
        byte b11 = bArr[i11];
        if (b11 != -66) {
            switch (b11) {
                case -86:
                    int i13 = i11 + 2;
                    this.f7645c = i13;
                    int i14 = bArr[i12] << 8;
                    int i15 = i11 + 3;
                    this.f7645c = i15;
                    int i16 = i14 + (bArr[i13] & 255);
                    int i17 = i11 + 4;
                    this.f7645c = i17;
                    byte b12 = bArr[i15];
                    int i18 = i11 + 5;
                    this.f7645c = i18;
                    byte b13 = bArr[i17];
                    int i19 = i11 + 6;
                    this.f7645c = i19;
                    byte b14 = bArr[i18];
                    int i21 = i11 + 7;
                    this.f7645c = i21;
                    byte b15 = bArr[i19];
                    this.f7645c = i11 + 8;
                    LocalDateTime localDateTimeOf = LocalDateTime.of(i16, b12, b13, b14, b15, bArr[i21], mo10167x2());
                    if (mo10115i3() == JSONReader.f7639w) {
                        zoneIdOf = C4281z.f8983h;
                    } else {
                        String strMo10033D0 = mo10033D0();
                        ZoneId zoneIdM10193s = this.f7643a.m10193s();
                        zoneIdOf = zoneIdM10193s.getId().equals(strMo10033D0) ? zoneIdM10193s : ZoneId.of(strMo10033D0);
                    }
                    return ZonedDateTime.of(localDateTimeOf, zoneIdOf);
                case -85:
                    break;
                case -84:
                    return ZonedDateTime.ofInstant(Instant.ofEpochSecond(mo10167x2()), ZoneOffset.UTC);
                case -83:
                    return ZonedDateTime.ofInstant(Instant.ofEpochSecond(mo10167x2() * 60), ZoneOffset.UTC);
                case -82:
                    return ZonedDateTime.ofInstant(Instant.ofEpochSecond(mo10172z2(), mo10167x2()), ZoneOffset.UTC);
                default:
                    throw new UnsupportedOperationException();
            }
        }
        return ZonedDateTime.ofInstant(Instant.ofEpochMilli(mo10172z2()), ZoneOffset.UTC);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: k1 */
    public boolean mo10119k1(char c11) {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: k2 */
    public char mo10120k2() {
        int iMo10167x2;
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        byte b11 = bArr[i11];
        if (b11 == -112) {
            this.f7645c = i11 + 1;
            iMo10167x2 = mo10167x2();
        } else {
            if (b11 < 73 || b11 >= 120) {
                String strMo10101e3 = mo10101e3();
                if (strMo10101e3 != null && !strMo10101e3.isEmpty()) {
                    return strMo10101e3.charAt(0);
                }
                this.f7650h = true;
                return (char) 0;
            }
            this.f7645c = i11 + 2;
            iMo10167x2 = bArr[i11 + 1];
        }
        return (char) iMo10167x2;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: k3 */
    public ZonedDateTime mo10121k3(int i11) {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: l0 */
    public InterfaceC4144u3 mo10122l0(Class cls, long j11, long j12) throws ClassNotFoundException {
        Class clsMo9759f;
        ClassLoader classLoader;
        ClassLoader contextClassLoader;
        InterfaceC4144u3 interfaceC4144u3M10186l;
        InterfaceC4144u3 interfaceC4144u3M10186l2;
        Class clsMo9759f2;
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        byte b11 = bArr[i11];
        this.f7781Q = b11;
        if (b11 != -110) {
            return null;
        }
        this.f7645c = i11 + 1;
        long jMo10108g3 = mo10108g3();
        if (j11 == jMo10108g3 && (clsMo9759f2 = (interfaceC4144u3M10186l2 = this.f7643a.m10186l(cls)).mo9759f()) != null && clsMo9759f2 == cls) {
            this.f7643a.m10191q().m10684y(jMo10108g3, interfaceC4144u3M10186l2);
            return interfaceC4144u3M10186l2;
        }
        JSONReader.InterfaceC3836a interfaceC3836a = this.f7643a.f7681r;
        if (interfaceC3836a != null) {
            Class<?> clsMo122e = interfaceC3836a.mo122e(jMo10108g3, cls, j12);
            if (clsMo122e == null) {
                clsMo122e = this.f7643a.f7681r.mo121c(mo10033D0(), cls, j12);
            }
            if (clsMo122e != null && (interfaceC4144u3M10186l = this.f7643a.m10186l(clsMo122e)) != null) {
                return interfaceC4144u3M10186l;
            }
        }
        JSONReader.C3837b c3837b = this.f7643a;
        if (((c3837b.f7676m | j12) & JSONReader.Feature.SupportAutoType.mask) == 0) {
            throw new JSONException("autoType not support input " + mo10033D0());
        }
        ObjectReaderProvider objectReaderProvider = c3837b.f7683t;
        InterfaceC4144u3 interfaceC4144u3M10673n = objectReaderProvider.m10673n(jMo10108g3);
        if (interfaceC4144u3M10673n != null && (clsMo9759f = interfaceC4144u3M10673n.mo9759f()) != null && (classLoader = clsMo9759f.getClassLoader()) != null && classLoader != (contextClassLoader = Thread.currentThread().getContextClassLoader())) {
            String strMo10033D0 = mo10033D0();
            Class<?> clsM11194j = C4271s0.m11194j(strMo10033D0);
            if (clsM11194j == null) {
                if (contextClassLoader == null) {
                    try {
                        contextClassLoader = InterfaceC3857e.class.getClassLoader();
                    } catch (ClassNotFoundException unused) {
                    }
                }
                clsM11194j = contextClassLoader.loadClass(strMo10033D0);
            }
            if (clsM11194j != null && !clsMo9759f.equals(clsM11194j)) {
                interfaceC4144u3M10673n = m10028B0(clsM11194j);
            }
        }
        if (interfaceC4144u3M10673n == null) {
            interfaceC4144u3M10673n = objectReaderProvider.m10674o(mo10033D0(), cls, this.f7643a.f7676m | j12);
        }
        if (interfaceC4144u3M10673n != null) {
            this.f7781Q = this.f7778N[this.f7645c];
            return interfaceC4144u3M10673n;
        }
        throw new JSONException("auotype not support : " + mo10033D0());
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: l1 */
    public boolean mo10123l1(char c11, char c12, char c13) {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: m1 */
    public boolean mo10127m1(char c11, char c12, char c13, char c14) {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: m2 */
    public double mo10128m2() {
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        int i12 = i11 + 1;
        this.f7645c = i12;
        byte b11 = bArr[i11];
        if (b11 == -71) {
            int iMo10167x2 = mo10167x2();
            BigInteger bigIntegerMo10107g2 = mo10107g2();
            return (iMo10167x2 == 0 ? new BigDecimal(bigIntegerMo10107g2) : new BigDecimal(bigIntegerMo10107g2, iMo10167x2)).intValue();
        }
        if (b11 != 72) {
            if (b11 == 124) {
                int iMo10167x22 = mo10167x2();
                String str = new String(this.f7778N, this.f7645c, iMo10167x22, StandardCharsets.UTF_16LE);
                this.f7645c += iMo10167x22;
                return str.indexOf(46) == -1 ? new BigInteger(str).intValue() : new BigDecimal(str).intValue();
            }
            if (b11 == 121) {
                int iMo10167x23 = mo10167x2();
                String str2 = new String(this.f7778N, this.f7645c, iMo10167x23, StandardCharsets.US_ASCII);
                this.f7645c += iMo10167x23;
                return str2.indexOf(46) == -1 ? new BigInteger(str2).intValue() : new BigDecimal(str2).intValue();
            }
            if (b11 == 122) {
                int iMo10167x24 = mo10167x2();
                String str3 = new String(this.f7778N, this.f7645c, iMo10167x24, StandardCharsets.UTF_8);
                this.f7645c += iMo10167x24;
                return str3.indexOf(46) == -1 ? new BigInteger(str3).intValue() : new BigDecimal(str3).intValue();
            }
            switch (b11) {
                case -81:
                    this.f7650h = true;
                    return 0.0d;
                case -80:
                case -78:
                    return 0.0d;
                case -79:
                case -77:
                    return 1.0d;
                case -76:
                    return mo10172z2();
                case -75:
                    long j11 = (bArr[i11 + 8] & 255) + ((bArr[i11 + 7] & 255) << 8) + ((bArr[i11 + 6] & 255) << 16) + ((bArr[i11 + 5] & 255) << 24) + ((bArr[i11 + 4] & 255) << 32) + ((bArr[i11 + 3] & 255) << 40) + ((bArr[i11 + 2] & 255) << 48) + (bArr[i12] << 56);
                    this.f7645c = i11 + 9;
                    return Double.longBitsToDouble(j11);
                case -74:
                    return mo10167x2();
                case -73:
                    int i13 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
                    this.f7645c = i11 + 5;
                    return Float.intBitsToFloat(i13);
                default:
                    switch (b11) {
                        case -68:
                            int i14 = (bArr[i11 + 2] & 255) + (bArr[i12] << 8);
                            this.f7645c = i11 + 3;
                            return i14;
                        case -67:
                            this.f7645c = i11 + 2;
                            return bArr[i12];
                        case -66:
                            long j12 = (bArr[i11 + 8] & 255) + ((bArr[i11 + 7] & 255) << 8) + ((bArr[i11 + 6] & 255) << 16) + ((bArr[i11 + 5] & 255) << 24) + ((bArr[i11 + 4] & 255) << 32) + ((bArr[i11 + 3] & 255) << 40) + ((bArr[i11 + 2] & 255) << 48) + (bArr[i12] << 56);
                            this.f7645c = i11 + 9;
                            return j12;
                        case -65:
                            break;
                        default:
                            if (b11 >= -16 && b11 <= 47) {
                                return b11;
                            }
                            if (b11 >= 48 && b11 <= 63) {
                                this.f7645c = i11 + 2;
                                return ((b11 - 56) << 8) + (bArr[i12] & 255);
                            }
                            if (b11 >= 64 && b11 <= 71) {
                                int i15 = (b11 + InterfaceC3877j.a.f7799G) << 16;
                                this.f7645c = i11 + 2;
                                int i16 = i15 + ((bArr[i12] & 255) << 8);
                                this.f7645c = i11 + 3;
                                return i16 + (bArr[r5] & 255);
                            }
                            if (b11 >= -40 && b11 <= -17) {
                                return (b11 - InterfaceC3877j.a.f7813U) - 8;
                            }
                            if (b11 >= -56 && b11 <= -41) {
                                this.f7645c = i11 + 2;
                                return ((b11 + 48) << 8) + (bArr[i12] & 255);
                            }
                            if (b11 >= -64 && b11 <= -57) {
                                this.f7645c = i11 + 2;
                                int i17 = ((b11 + 60) << 16) + ((bArr[i12] & 255) << 8);
                                this.f7645c = i11 + 3;
                                return i17 + (bArr[r5] & 255);
                            }
                            if (b11 < 73 || b11 > 120) {
                                throw new JSONException("TODO : " + C3873i.m10555M(b11));
                            }
                            int i18 = b11 - 73;
                            String str4 = new String(bArr, i12, i18, StandardCharsets.ISO_8859_1);
                            this.f7645c += i18;
                            return str4.indexOf(46) == -1 ? new BigInteger(str4).intValue() : new BigDecimal(str4).intValue();
                    }
            }
        }
        int i19 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
        this.f7645c = i11 + 5;
        return i19;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: m3 */
    public void mo10129m3() {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: n1 */
    public boolean mo10131n1(char c11, char c12, char c13, char c14, char c15) {
        throw new JSONException("UnsupportedOperation");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0555  */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: n2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String mo10132n2() {
        char c11;
        char c12;
        Charset charset;
        long j11;
        long j12;
        byte b11;
        long j13;
        long j14;
        long j15;
        long j16;
        byte b12;
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        byte b13 = bArr[i11];
        this.f7783S = b13;
        if (b13 == -81) {
            this.f7645c = i11 + 1;
            return null;
        }
        int i12 = i11 + 1;
        this.f7645c = i12;
        boolean z11 = b13 == Byte.MAX_VALUE;
        if (z11) {
            byte b14 = bArr[i12];
            this.f7783S = b14;
            if (b14 >= -16 && b14 <= 72) {
                int iMo10167x2 = mo10167x2();
                if (iMo10167x2 < 0) {
                    return this.f7787W.getName(-iMo10167x2);
                }
                long j17 = this.f7788X[(iMo10167x2 * 2) + 1];
                int i13 = (int) j17;
                this.f7783S = (byte) i13;
                this.f7782R = i13 >> 8;
                this.f7784T = (int) (j17 >> 32);
                return mo10033D0();
            }
            this.f7645c = i11 + 2;
        }
        int i14 = this.f7645c;
        this.f7784T = i14;
        byte b15 = this.f7783S;
        if (b15 < 73 || b15 > 121) {
            c11 = '\b';
            c12 = C34207e.f129636e;
            if (b15 == 122) {
                this.f7782R = m10586z3();
                this.f7784T = this.f7645c;
                charset = StandardCharsets.UTF_8;
            } else if (b15 == 123) {
                this.f7782R = m10586z3();
                this.f7784T = this.f7645c;
                charset = StandardCharsets.UTF_16;
            } else if (b15 == 124) {
                this.f7782R = m10586z3();
                this.f7784T = this.f7645c;
                charset = StandardCharsets.UTF_16LE;
            } else if (b15 == 125) {
                this.f7782R = m10586z3();
                this.f7784T = this.f7645c;
                charset = StandardCharsets.UTF_16BE;
            } else {
                charset = null;
            }
        } else {
            if (b15 == 121) {
                this.f7782R = m10586z3();
                this.f7784T = this.f7645c;
            } else {
                int i15 = b15 + InterfaceC3877j.a.f7791B;
                this.f7782R = i15;
                switch (i15) {
                    case 1:
                        c11 = '\b';
                        c12 = C34207e.f129636e;
                        j11 = bArr[i14];
                        j13 = j11;
                        j14 = -1;
                        break;
                    case 2:
                        c11 = '\b';
                        c12 = C34207e.f129636e;
                        j12 = bArr[i14 + 1] << 8;
                        b11 = bArr[i14];
                        j11 = j12 + (b11 & 255);
                        j13 = j11;
                        j14 = -1;
                        break;
                    case 3:
                        c11 = '\b';
                        c12 = C34207e.f129636e;
                        j12 = (bArr[i14 + 2] << 16) + ((bArr[i14 + 1] & 255) << 8);
                        b11 = bArr[i14];
                        j11 = j12 + (b11 & 255);
                        j13 = j11;
                        j14 = -1;
                        break;
                    case 4:
                        c11 = '\b';
                        c12 = C34207e.f129636e;
                        j12 = (bArr[i14 + 3] << 24) + ((bArr[i14 + 2] & 255) << 16) + ((bArr[i14 + 1] & 255) << 8);
                        b11 = bArr[i14];
                        j11 = j12 + (b11 & 255);
                        j13 = j11;
                        j14 = -1;
                        break;
                    case 5:
                        c11 = '\b';
                        c12 = C34207e.f129636e;
                        j12 = (bArr[i14 + 4] << 32) + ((bArr[i14 + 3] & 255) << 24) + ((bArr[i14 + 2] & 255) << 16) + ((bArr[i14 + 1] & 255) << 8);
                        b11 = bArr[i14];
                        j11 = j12 + (b11 & 255);
                        j13 = j11;
                        j14 = -1;
                        break;
                    case 6:
                        c11 = '\b';
                        c12 = C34207e.f129636e;
                        j12 = (bArr[i14 + 5] << 40) + ((bArr[i14 + 4] & 255) << 32) + ((bArr[i14 + 3] & 255) << 24) + ((bArr[i14 + 2] & 255) << 16) + ((bArr[i14 + 1] & 255) << 8);
                        b11 = bArr[i14];
                        j11 = j12 + (b11 & 255);
                        j13 = j11;
                        j14 = -1;
                        break;
                    case 7:
                        c11 = '\b';
                        c12 = C34207e.f129636e;
                        j12 = (bArr[i14 + 6] << 48) + ((bArr[i14 + 5] & 255) << 40) + ((bArr[i14 + 4] & 255) << 32) + ((bArr[i14 + 4] & 255) << 24) + ((bArr[i14 + 3] & 255) << 16) + ((bArr[i14 + 2] & 255) << 8);
                        b11 = bArr[i14];
                        j11 = j12 + (b11 & 255);
                        j13 = j11;
                        j14 = -1;
                        break;
                    case 8:
                        c11 = '\b';
                        c12 = C34207e.f129636e;
                        j12 = (bArr[i14 + 7] << 56) + ((bArr[i14 + 6] & 255) << 48) + ((bArr[i14 + 5] & 255) << 40) + ((bArr[i14 + 4] & 255) << 32) + ((bArr[i14 + 3] & 255) << 24) + ((bArr[i14 + 2] & 255) << 16) + ((bArr[i14 + 1] & 255) << 8);
                        b11 = bArr[i14];
                        j11 = j12 + (b11 & 255);
                        j13 = j11;
                        j14 = -1;
                        break;
                    case 9:
                        c11 = '\b';
                        c12 = C34207e.f129636e;
                        j15 = bArr[i14];
                        j16 = (bArr[i14 + 8] << 56) + (bArr[i14 + 7] << 48) + ((bArr[i14 + 6] & 255) << 40) + ((bArr[i14 + 5] & 255) << 32) + ((bArr[i14 + 4] & 255) << 24) + ((bArr[i14 + 3] & 255) << 16) + ((bArr[i14 + 2] & 255) << 8);
                        b12 = bArr[i14 + 1];
                        j14 = j16 + (b12 & 255);
                        j13 = j15;
                        break;
                    case 10:
                        c11 = '\b';
                        c12 = C34207e.f129636e;
                        j15 = (bArr[i14 + 1] << 8) + (bArr[i14] & 255);
                        j16 = (bArr[i14 + 9] << 56) + ((bArr[i14 + 8] & 255) << 48) + ((bArr[i14 + 7] & 255) << 40) + ((bArr[i14 + 6] & 255) << 32) + ((bArr[i14 + 5] & 255) << 24) + ((bArr[i14 + 4] & 255) << 16) + ((bArr[i14 + 3] & 255) << 8);
                        b12 = bArr[i14 + 2];
                        j14 = j16 + (b12 & 255);
                        j13 = j15;
                        break;
                    case 11:
                        c11 = '\b';
                        c12 = C34207e.f129636e;
                        j15 = (bArr[i14 + 2] << 16) + ((bArr[i14 + 1] & 255) << 8) + (bArr[i14] & 255);
                        j16 = (bArr[i14 + 10] << 56) + ((bArr[i14 + 9] & 255) << 48) + ((bArr[i14 + 8] & 255) << 40) + ((bArr[i14 + 7] & 255) << 32) + ((bArr[i14 + 6] & 255) << 24) + ((bArr[i14 + 5] & 255) << 16) + ((bArr[i14 + 4] & 255) << 8);
                        b12 = bArr[i14 + 3];
                        j14 = j16 + (b12 & 255);
                        j13 = j15;
                        break;
                    case 12:
                        c11 = '\b';
                        c12 = C34207e.f129636e;
                        j15 = (bArr[i14 + 3] << 24) + ((bArr[i14 + 2] & 255) << 16) + ((bArr[i14 + 1] & 255) << 8) + (bArr[i14] & 255);
                        j16 = (bArr[i14 + 11] << 56) + ((bArr[i14 + 10] & 255) << 48) + ((bArr[i14 + 9] & 255) << 40) + ((bArr[i14 + 8] & 255) << 32) + ((bArr[i14 + 7] & 255) << 24) + ((bArr[i14 + 6] & 255) << 16) + ((bArr[i14 + 5] & 255) << 8);
                        b12 = bArr[i14 + 4];
                        j14 = j16 + (b12 & 255);
                        j13 = j15;
                        break;
                    case 13:
                        c11 = '\b';
                        c12 = C34207e.f129636e;
                        j15 = (bArr[i14 + 4] << 32) + ((bArr[i14 + 3] & 255) << 24) + ((bArr[i14 + 2] & 255) << 16) + ((bArr[i14 + 1] & 255) << 8) + (bArr[i14] & 255);
                        j16 = (bArr[i14 + 12] << 56) + ((bArr[i14 + 11] & 255) << 48) + ((bArr[i14 + 10] & 255) << 40) + ((bArr[i14 + 9] & 255) << 32) + ((bArr[i14 + 8] & 255) << 24) + ((bArr[i14 + 7] & 255) << 16) + ((bArr[i14 + 6] & 255) << 8);
                        b12 = bArr[i14 + 5];
                        j14 = j16 + (b12 & 255);
                        j13 = j15;
                        break;
                    case 14:
                        c11 = '\b';
                        c12 = C34207e.f129636e;
                        j15 = (bArr[i14 + 5] << 40) + ((bArr[i14 + 4] & 255) << 32) + ((bArr[i14 + 3] & 255) << 24) + ((bArr[i14 + 2] & 255) << 16) + ((bArr[i14 + 1] & 255) << 8) + (bArr[i14] & 255);
                        j16 = (bArr[i14 + 13] << 56) + ((bArr[i14 + 12] & 255) << 48) + ((bArr[i14 + 11] & 255) << 40) + ((bArr[i14 + 10] & 255) << 32) + ((bArr[i14 + 9] & 255) << 24) + ((bArr[i14 + 8] & 255) << 16) + ((bArr[i14 + 7] & 255) << 8);
                        b12 = bArr[i14 + 6];
                        j14 = j16 + (b12 & 255);
                        j13 = j15;
                        break;
                    case 15:
                        c11 = '\b';
                        c12 = C34207e.f129636e;
                        j15 = (bArr[i14 + 6] << 48) + ((bArr[i14 + 5] & 255) << 40) + ((bArr[i14 + 4] & 255) << 32) + ((bArr[i14 + 3] & 255) << 24) + ((bArr[i14 + 2] & 255) << 16) + ((bArr[i14 + 1] & 255) << 8) + (bArr[i14] & 255);
                        j16 = (bArr[i14 + 14] << 56) + ((bArr[i14 + 13] & 255) << 48) + ((bArr[i14 + 12] & 255) << 40) + ((bArr[i14 + 11] & 255) << 32) + ((bArr[i14 + 10] & 255) << 24) + ((bArr[i14 + 9] & 255) << 16) + ((bArr[i14 + 8] & 255) << 8);
                        b12 = bArr[i14 + 7];
                        j14 = j16 + (b12 & 255);
                        j13 = j15;
                        break;
                    case 16:
                        int i16 = bArr[i14 + 6] << 48;
                        c11 = '\b';
                        c12 = C34207e.f129636e;
                        j15 = (bArr[i14 + 7] << 56) + i16 + ((bArr[i14 + 5] & 255) << 40) + ((bArr[i14 + 4] & 255) << 32) + ((bArr[i14 + 3] & 255) << 24) + ((bArr[i14 + 2] & 255) << 16) + ((bArr[i14 + 1] & 255) << 8) + (bArr[i14] & 255);
                        j16 = (bArr[i14 + 15] << 56) + ((bArr[i14 + 14] & 255) << 48) + ((bArr[i14 + 13] & 255) << 40) + ((bArr[i14 + 12] & 255) << 32) + ((bArr[i14 + 11] & 255) << 24) + ((bArr[i14 + 10] & 255) << 16) + ((bArr[i14 + 9] & 255) << 8);
                        b12 = bArr[i14 + 8];
                        j14 = j16 + (b12 & 255);
                        j13 = j15;
                        break;
                }
                if (j13 != -1) {
                    if (j14 != -1) {
                        C3885l.b[] bVarArr = C3885l.f7895m;
                        int length = ((int) j14) & (bVarArr.length - 1);
                        C3885l.b bVar = bVarArr[length];
                        if (bVar == null) {
                            String str = new String(this.f7778N, this.f7645c, this.f7782R, StandardCharsets.US_ASCII);
                            bVarArr[length] = new C3885l.b(str, j13, j14);
                            this.f7645c += this.f7782R;
                            return str;
                        }
                        long j18 = j14;
                        if (bVar.f7910b == j13 && bVar.f7911c == j18) {
                            this.f7645c += this.f7782R;
                            return bVar.f7909a;
                        }
                    } else {
                        long j19 = j13;
                        C3885l.c[] cVarArr = C3885l.f7894l;
                        int length2 = ((int) j19) & (cVarArr.length - 1);
                        C3885l.c cVar = cVarArr[length2];
                        if (cVar == null) {
                            String str2 = new String(this.f7778N, this.f7645c, this.f7782R, StandardCharsets.US_ASCII);
                            cVarArr[length2] = new C3885l.c(str2, j19);
                            this.f7645c += this.f7782R;
                            return str2;
                        }
                        if (cVar.f7913b == j19) {
                            this.f7645c += this.f7782R;
                            return cVar.f7912a;
                        }
                    }
                }
                charset = StandardCharsets.US_ASCII;
            }
            j14 = -1;
            j13 = -1;
            c11 = '\b';
            c12 = C34207e.f129636e;
            if (j13 != -1) {
            }
            charset = StandardCharsets.US_ASCII;
        }
        int i17 = this.f7782R;
        String name = i17 < 0 ? this.f7787W.getName(-i17) : null;
        if (name == null) {
            name = new String(this.f7778N, this.f7645c, this.f7782R, charset);
            this.f7645c += this.f7782R;
        }
        if (z11) {
            int iMo10167x22 = mo10167x2() * 2;
            int i18 = iMo10167x22 + 2;
            long[] jArr = this.f7788X;
            if (jArr.length < i18) {
                this.f7788X = Arrays.copyOf(jArr, jArr.length + 16);
            }
            this.f7788X[iMo10167x22 + 1] = (this.f7784T << c12) + (this.f7782R << c11) + this.f7783S;
        }
        return name;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: n3 */
    public boolean mo10133n3() {
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        int i12 = i11 + 1;
        this.f7645c = i12;
        byte b11 = bArr[i11];
        this.f7783S = b11;
        if (b11 >= 73 && b11 <= 120) {
            this.f7645c = i12 + (b11 - 73);
            return true;
        }
        if (b11 == 121 || b11 == 122 || b11 == 123 || b11 == 124 || b11 == 125) {
            int iM10586z3 = m10586z3();
            this.f7782R = iM10586z3;
            this.f7645c += iM10586z3;
            return true;
        }
        if (b11 >= 73 && b11 <= 125) {
            return true;
        }
        if (b11 != Byte.MAX_VALUE) {
            throw new JSONException("name not support input : " + C3873i.m10555M(this.f7783S));
        }
        byte b12 = bArr[i12];
        if (b12 >= -16 && b12 <= 72) {
            mo10167x2();
            return true;
        }
        mo10101e3();
        mo10167x2();
        return true;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: o1 */
    public boolean mo10135o1(char c11, char c12, char c13, char c14, char c15, char c16) {
        throw new JSONException("UnsupportedOperation");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0250  */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: o2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo10136o2() {
        char c11;
        char c12;
        long j11;
        long j12;
        long jMo10628e;
        int i11;
        byte b11;
        long j13;
        byte b12;
        int iMo10167x2;
        int iMo10167x22;
        byte[] bArr = this.f7778N;
        int i12 = this.f7645c;
        int i13 = i12 + 1;
        this.f7645c = i13;
        byte b13 = bArr[i12];
        this.f7783S = b13;
        boolean z11 = b13 == Byte.MAX_VALUE;
        if (z11) {
            byte b14 = bArr[i13];
            this.f7783S = b14;
            if (b14 >= -16 && b14 <= 72) {
                if (b14 < -16 || b14 > 47) {
                    iMo10167x22 = mo10167x2();
                } else {
                    this.f7645c = i12 + 2;
                    iMo10167x22 = b14;
                }
                if (iMo10167x22 < 0) {
                    return this.f7787W.mo10628e(-iMo10167x22);
                }
                int i14 = iMo10167x22 * 2;
                long[] jArr = this.f7788X;
                long j14 = jArr[i14 + 1];
                int i15 = (int) j14;
                this.f7783S = (byte) i15;
                this.f7782R = i15 >> 8;
                this.f7784T = (int) (j14 >> 32);
                return jArr[i14];
            }
            this.f7645c = i12 + 2;
        }
        this.f7784T = this.f7645c;
        byte b15 = this.f7783S;
        if (b15 >= 73 && b15 <= 120) {
            this.f7782R = b15 - 73;
        } else {
            if (b15 != 121 && b15 != 122) {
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
        int i16 = this.f7782R;
        if (i16 < 0) {
            jMo10628e = this.f7787W.mo10628e(-i16);
            c11 = '\b';
            c12 = C34207e.f129636e;
        } else if (!C3885l.f7888f || i16 > 8) {
            c11 = '\b';
            c12 = C34207e.f129636e;
            j11 = 0;
            j12 = 0;
            if (j12 == j11) {
                this.f7645c += i16;
                jMo10628e = j12;
            } else {
                jMo10628e = -3750763034362895579L;
                for (int i17 = 0; i17 < this.f7782R; i17++) {
                    byte[] bArr2 = this.f7778N;
                    this.f7645c = this.f7645c + 1;
                    jMo10628e = (jMo10628e ^ bArr2[r9]) * 1099511628211L;
                }
            }
        } else {
            switch (i16) {
                case 1:
                    c11 = '\b';
                    c12 = C34207e.f129636e;
                    j11 = 0;
                    j12 = this.f7778N[this.f7645c];
                    break;
                case 2:
                    c11 = '\b';
                    c12 = C34207e.f129636e;
                    j11 = 0;
                    byte[] bArr3 = this.f7778N;
                    int i18 = this.f7645c;
                    i11 = bArr3[i18 + 1] << 8;
                    b11 = bArr3[i18];
                    j12 = i11 + (b11 & 255);
                    break;
                case 3:
                    c11 = '\b';
                    c12 = C34207e.f129636e;
                    j11 = 0;
                    byte[] bArr4 = this.f7778N;
                    int i19 = this.f7645c;
                    i11 = (bArr4[i19 + 2] << 16) + ((bArr4[i19 + 1] & 255) << 8);
                    b11 = bArr4[i19];
                    j12 = i11 + (b11 & 255);
                    break;
                case 4:
                    c11 = '\b';
                    c12 = C34207e.f129636e;
                    j11 = 0;
                    byte[] bArr5 = this.f7778N;
                    int i21 = this.f7645c;
                    i11 = (bArr5[i21 + 3] << 24) + ((bArr5[i21 + 2] & 255) << 16) + ((bArr5[i21 + 1] & 255) << 8);
                    b11 = bArr5[i21];
                    j12 = i11 + (b11 & 255);
                    break;
                case 5:
                    c11 = '\b';
                    c12 = C34207e.f129636e;
                    j11 = 0;
                    j13 = (r2[r3 + 4] << 32) + ((r2[r3 + 3] & 255) << 24) + ((r2[r3 + 2] & 255) << 16) + ((r2[r3 + 1] & 255) << 8);
                    b12 = this.f7778N[this.f7645c];
                    j12 = j13 + (b12 & 255);
                    break;
                case 6:
                    c11 = '\b';
                    c12 = C34207e.f129636e;
                    j11 = 0;
                    j13 = (r2[r3 + 5] << 40) + ((r2[r3 + 4] & 255) << 32) + ((r2[r3 + 3] & 255) << 24) + ((r2[r3 + 2] & 255) << 16) + ((r2[r3 + 1] & 255) << 8);
                    b12 = this.f7778N[this.f7645c];
                    j12 = j13 + (b12 & 255);
                    break;
                case 7:
                    c11 = '\b';
                    c12 = C34207e.f129636e;
                    j11 = 0;
                    j13 = (r2[r3 + 6] << 48) + ((r2[r3 + 5] & 255) << 40) + ((r2[r3 + 4] & 255) << 32) + ((r2[r3 + 3] & 255) << 24) + ((r2[r3 + 2] & 255) << 16) + ((r2[r3 + 1] & 255) << 8);
                    b12 = this.f7778N[this.f7645c];
                    j12 = j13 + (b12 & 255);
                    break;
                case 8:
                    byte[] bArr6 = this.f7778N;
                    int i22 = this.f7645c;
                    byte b16 = bArr6[i22 + 7];
                    c11 = '\b';
                    c12 = C34207e.f129636e;
                    j11 = 0;
                    j13 = (b16 << 56) + ((bArr6[i22 + 6] & 255) << 48) + ((bArr6[i22 + 5] & 255) << 40) + ((bArr6[i22 + 4] & 255) << 32) + ((bArr6[i22 + 3] & 255) << 24) + ((bArr6[i22 + 2] & 255) << 16) + ((bArr6[i22 + 1] & 255) << 8);
                    b12 = bArr6[i22];
                    j12 = j13 + (b12 & 255);
                    break;
            }
            if (j12 == j11) {
            }
        }
        if (z11) {
            byte[] bArr7 = this.f7778N;
            int i23 = this.f7645c;
            byte b17 = bArr7[i23];
            this.f7781Q = b17;
            if (b17 < -16 || b17 > 47) {
                iMo10167x2 = mo10167x2();
            } else {
                this.f7645c = i23 + 1;
                iMo10167x2 = b17;
            }
            long j15 = (this.f7784T << c12) + (this.f7782R << c11) + this.f7783S;
            int i24 = iMo10167x2 * 2;
            int i25 = i24 + 2;
            long[] jArr2 = this.f7788X;
            if (jArr2.length < i25) {
                this.f7788X = Arrays.copyOf(jArr2, i24 + 18);
            }
            long[] jArr3 = this.f7788X;
            jArr3[i24] = jMo10628e;
            jArr3[i24 + 1] = j15;
        }
        return jMo10628e;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.calcSwitchOut(SwitchRegionMaker.java:200)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:61)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.processFallThroughCases(SwitchRegionMaker.java:105)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:64)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.processFallThroughCases(SwitchRegionMaker.java:105)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:64)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.processFallThroughCases(SwitchRegionMaker.java:105)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:64)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.processFallThroughCases(SwitchRegionMaker.java:105)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:64)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: o3 */
    public void mo10137o3() {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.C3875i1.mo10137o3():void");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: p1 */
    public boolean mo10139p1() {
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        if (bArr[i11] != -81) {
            return false;
        }
        this.f7645c = i11 + 1;
        return true;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: p3 */
    public int mo10141p3() {
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        this.f7645c = i11 + 1;
        byte b11 = bArr[i11];
        this.f7781Q = b11;
        if (b11 == -81) {
            return -1;
        }
        if (b11 >= -108 && b11 <= -93) {
            this.f7646d = (char) (-b11);
            return b11 - ErrorConstant.ERROR_GET_PROCESS_NULL;
        }
        if (b11 == -111) {
            return mo10167x2();
        }
        if (b11 == -92) {
            return mo10167x2();
        }
        throw new JSONException("array not support input " + m10585y3(this.f7781Q));
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: q1 */
    public final boolean mo10143q1() {
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        if (bArr[i11] != -91) {
            return false;
        }
        this.f7645c = i11 + 1;
        return true;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: r1 */
    public boolean mo10146r1() {
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        if (bArr[i11] != -90) {
            return false;
        }
        this.f7645c = i11 + 1;
        return true;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: s2 */
    public float mo10151s2() {
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        int i12 = i11 + 1;
        this.f7645c = i12;
        byte b11 = bArr[i11];
        if (b11 == -71) {
            int iMo10167x2 = mo10167x2();
            BigInteger bigIntegerMo10107g2 = mo10107g2();
            return (iMo10167x2 == 0 ? new BigDecimal(bigIntegerMo10107g2) : new BigDecimal(bigIntegerMo10107g2, iMo10167x2)).intValue();
        }
        if (b11 != 72) {
            if (b11 == 124) {
                int iMo10167x22 = mo10167x2();
                String str = new String(this.f7778N, this.f7645c, iMo10167x22, StandardCharsets.UTF_16LE);
                this.f7645c += iMo10167x22;
                return str.indexOf(46) == -1 ? new BigInteger(str).intValue() : new BigDecimal(str).intValue();
            }
            if (b11 == 121) {
                int iMo10167x23 = mo10167x2();
                String str2 = new String(this.f7778N, this.f7645c, iMo10167x23, StandardCharsets.US_ASCII);
                this.f7645c += iMo10167x23;
                return str2.indexOf(46) == -1 ? new BigInteger(str2).intValue() : new BigDecimal(str2).intValue();
            }
            if (b11 == 122) {
                int iMo10167x24 = mo10167x2();
                String str3 = new String(this.f7778N, this.f7645c, iMo10167x24, StandardCharsets.UTF_8);
                this.f7645c += iMo10167x24;
                return str3.indexOf(46) == -1 ? new BigInteger(str3).intValue() : new BigDecimal(str3).intValue();
            }
            switch (b11) {
                case -81:
                    this.f7650h = true;
                    return 0.0f;
                case -80:
                case -78:
                    return 0.0f;
                case -79:
                case -77:
                    return 1.0f;
                case -76:
                    return mo10172z2();
                case -75:
                    long j11 = (bArr[i11 + 8] & 255) + ((bArr[i11 + 7] & 255) << 8) + ((bArr[i11 + 6] & 255) << 16) + ((bArr[i11 + 5] & 255) << 24) + ((bArr[i11 + 4] & 255) << 32) + ((bArr[i11 + 3] & 255) << 40) + ((bArr[i11 + 2] & 255) << 48) + (bArr[i12] << 56);
                    this.f7645c = i11 + 9;
                    return (float) Double.longBitsToDouble(j11);
                case -74:
                    return mo10167x2();
                case -73:
                    int i13 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
                    this.f7645c = i11 + 5;
                    return Float.intBitsToFloat(i13);
                default:
                    switch (b11) {
                        case -68:
                            int i14 = (bArr[i11 + 2] & 255) + (bArr[i12] << 8);
                            this.f7645c = i11 + 3;
                            return i14;
                        case -67:
                            this.f7645c = i11 + 2;
                            return bArr[i12];
                        case -66:
                            long j12 = (bArr[i11 + 8] & 255) + ((bArr[i11 + 7] & 255) << 8) + ((bArr[i11 + 6] & 255) << 16) + ((bArr[i11 + 5] & 255) << 24) + ((bArr[i11 + 4] & 255) << 32) + ((bArr[i11 + 3] & 255) << 40) + ((bArr[i11 + 2] & 255) << 48) + (bArr[i12] << 56);
                            this.f7645c = i11 + 9;
                            return j12;
                        case -65:
                            break;
                        default:
                            if (b11 >= -16 && b11 <= 47) {
                                return b11;
                            }
                            if (b11 >= 48 && b11 <= 63) {
                                this.f7645c = i11 + 2;
                                return ((b11 - 56) << 8) + (bArr[i12] & 255);
                            }
                            if (b11 >= 64 && b11 <= 71) {
                                int i15 = (b11 + InterfaceC3877j.a.f7799G) << 16;
                                this.f7645c = i11 + 2;
                                int i16 = i15 + ((bArr[i12] & 255) << 8);
                                this.f7645c = i11 + 3;
                                return i16 + (bArr[r5] & 255);
                            }
                            if (b11 >= -40 && b11 <= -17) {
                                return b11 + ISO7816.INS_VERIFY_20;
                            }
                            if (b11 >= -56 && b11 <= -41) {
                                this.f7645c = i11 + 2;
                                return ((b11 + 48) << 8) + (bArr[i12] & 255);
                            }
                            if (b11 >= -64 && b11 <= -57) {
                                this.f7645c = i11 + 2;
                                int i17 = ((b11 + 60) << 16) + ((bArr[i12] & 255) << 8);
                                this.f7645c = i11 + 3;
                                return i17 + (bArr[r5] & 255);
                            }
                            if (b11 < 73 || b11 > 120) {
                                throw new JSONException("TODO : " + C3873i.m10555M(b11));
                            }
                            int i18 = b11 - 73;
                            String str4 = new String(bArr, i12, i18, StandardCharsets.ISO_8859_1);
                            this.f7645c += i18;
                            return str4.indexOf(46) == -1 ? new BigInteger(str4).intValue() : new BigDecimal(str4).intValue();
                    }
            }
        }
        int i19 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
        this.f7645c = i11 + 5;
        return i19;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: t2 */
    public byte[] mo10154t2() {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: u2 */
    public boolean mo10157u2() {
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        if (bArr[i11] != -81) {
            return false;
        }
        this.f7645c = i11 + 1;
        return true;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: v2 */
    public Instant mo10161v2() {
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        this.f7645c = i11 + 1;
        byte b11 = bArr[i11];
        if (b11 != -66) {
            switch (b11) {
                case -85:
                    break;
                case -84:
                    return Instant.ofEpochSecond(mo10167x2(), 0L);
                case -83:
                    return Instant.ofEpochSecond(mo10167x2() * 60, 0L);
                case -82:
                    return Instant.ofEpochSecond(mo10172z2(), mo10167x2());
                default:
                    throw new UnsupportedOperationException();
            }
        }
        return Instant.ofEpochMilli(mo10172z2());
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: x2 */
    public int mo10167x2() {
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        int i12 = i11 + 1;
        this.f7645c = i12;
        byte b11 = bArr[i11];
        if (b11 >= -16 && b11 <= 47) {
            return b11;
        }
        if (b11 >= 48 && b11 <= 63) {
            this.f7645c = i11 + 2;
            return ((b11 - 56) << 8) + (bArr[i12] & 255);
        }
        if (b11 >= 64 && b11 <= 71) {
            int i13 = (b11 + InterfaceC3877j.a.f7799G) << 16;
            int i14 = i11 + 2;
            this.f7645c = i14;
            int i15 = i13 + ((bArr[i12] & 255) << 8);
            this.f7645c = i11 + 3;
            return i15 + (bArr[i14] & 255);
        }
        if (b11 >= -40 && b11 <= -17) {
            return b11 + ISO7816.INS_VERIFY_20;
        }
        if (b11 >= -56 && b11 <= -41) {
            this.f7645c = i11 + 2;
            return ((b11 + 48) << 8) + (bArr[i12] & 255);
        }
        if (b11 >= -64 && b11 <= -57) {
            int i16 = i11 + 2;
            this.f7645c = i16;
            int i17 = ((b11 + 60) << 16) + ((bArr[i12] & 255) << 8);
            this.f7645c = i11 + 3;
            return i17 + (bArr[i16] & 255);
        }
        if (b11 != -84 && b11 != -83) {
            if (b11 == -71) {
                int iMo10167x2 = mo10167x2();
                BigInteger bigIntegerMo10107g2 = mo10107g2();
                return (iMo10167x2 == 0 ? new BigDecimal(bigIntegerMo10107g2) : new BigDecimal(bigIntegerMo10107g2, iMo10167x2)).intValue();
            }
            if (b11 != 72) {
                if (b11 == 124) {
                    int iMo10167x22 = mo10167x2();
                    String str = new String(this.f7778N, this.f7645c, iMo10167x22, StandardCharsets.UTF_16LE);
                    this.f7645c += iMo10167x22;
                    return str.indexOf(46) == -1 ? new BigInteger(str).intValue() : new BigDecimal(str).intValue();
                }
                if (b11 == 121) {
                    int iMo10167x23 = mo10167x2();
                    String str2 = new String(this.f7778N, this.f7645c, iMo10167x23, StandardCharsets.US_ASCII);
                    this.f7645c += iMo10167x23;
                    return str2.indexOf(46) == -1 ? new BigInteger(str2).intValue() : new BigDecimal(str2).intValue();
                }
                if (b11 == 122) {
                    int iMo10167x24 = mo10167x2();
                    String str3 = new String(this.f7778N, this.f7645c, iMo10167x24, StandardCharsets.UTF_8);
                    this.f7645c += iMo10167x24;
                    return str3.indexOf(46) == -1 ? new BigInteger(str3).intValue() : new BigDecimal(str3).intValue();
                }
                switch (b11) {
                    case -81:
                        this.f7650h = true;
                        return 0;
                    case -80:
                    case -78:
                        return 0;
                    case -79:
                    case -77:
                        return 1;
                    case -76:
                        return (int) mo10172z2();
                    case -75:
                        this.f7645c = i11;
                        return (int) mo10128m2();
                    case -74:
                        return mo10167x2();
                    case -73:
                        int i18 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
                        this.f7645c = i11 + 5;
                        return (int) Float.intBitsToFloat(i18);
                    default:
                        switch (b11) {
                            case -68:
                                int i19 = (bArr[i11 + 2] & 255) + (bArr[i12] << 8);
                                this.f7645c = i11 + 3;
                                return i19;
                            case -67:
                                this.f7645c = i11 + 2;
                                return bArr[i12];
                            case -66:
                                long j11 = (bArr[i11 + 8] & 255) + ((bArr[i11 + 7] & 255) << 8) + ((bArr[i11 + 6] & 255) << 16) + ((bArr[i11 + 5] & 255) << 24) + ((bArr[i11 + 4] & 255) << 32) + ((bArr[i11 + 3] & 255) << 40) + ((bArr[i11 + 2] & 255) << 48) + (bArr[i12] << 56);
                                this.f7645c = i11 + 9;
                                return (int) j11;
                            case -65:
                                break;
                            default:
                                if (b11 >= 73 && b11 <= 120) {
                                    int i21 = b11 - 73;
                                    String str4 = new String(bArr, i12, i21, StandardCharsets.ISO_8859_1);
                                    this.f7645c += i21;
                                    return str4.indexOf(46) == -1 ? new BigInteger(str4).intValue() : new BigDecimal(str4).intValue();
                                }
                                throw new JSONException("readInt32Value not support " + C3873i.m10555M(b11) + ", offset " + this.f7645c + "/" + this.f7778N.length);
                        }
                }
            }
        }
        int i22 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
        this.f7645c = i11 + 5;
        return i22;
    }

    /* renamed from: y3 */
    public String m10585y3(byte b11) {
        String strMo10101e3;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C3873i.m10555M(b11));
        if (mo10082Z0()) {
            int i11 = this.f7645c;
            this.f7645c = i11 - 1;
            try {
                strMo10101e3 = mo10101e3();
            } catch (Throwable unused) {
                strMo10101e3 = null;
            }
            if (strMo10101e3 != null) {
                sb2.append(C34207e.f129636e);
                sb2.append(strMo10101e3);
            }
            this.f7645c = i11;
        }
        sb2.append(", offset ");
        sb2.append(this.f7645c);
        sb2.append('/');
        sb2.append(this.f7778N.length);
        return sb2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x008b A[RETURN] */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: z0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo10171z0() {
        long j11;
        long j12;
        int i11 = this.f7784T;
        int i12 = 0;
        if (C3885l.f7888f) {
            long j13 = 0;
            int i13 = 0;
            while (i13 < this.f7782R) {
                byte[] bArr = this.f7778N;
                byte b11 = bArr[i11];
                if (b11 < 0 || i13 >= 8 || (i13 == 0 && bArr[this.f7784T] == 0)) {
                    i11 = this.f7784T;
                    j13 = 0;
                    if (j13 != 0) {
                        return j13;
                    }
                } else {
                    if ((b11 != 95 && b11 != 45) || bArr[i11 + 1] == b11) {
                        if (b11 >= 65 && b11 <= 90) {
                            b11 = (byte) (b11 + ISO7816.INS_VERIFY_20);
                        }
                        switch (i13) {
                            case 0:
                                j13 = b11;
                                break;
                            case 1:
                                j11 = b11 << 8;
                                j12 = 255;
                                j13 = (j13 & j12) + j11;
                                break;
                            case 2:
                                j11 = b11 << 16;
                                j12 = WebSocketProtocol.PAYLOAD_SHORT_MAX;
                                j13 = (j13 & j12) + j11;
                                break;
                            case 3:
                                j11 = b11 << 24;
                                j12 = 16777215;
                                j13 = (j13 & j12) + j11;
                                break;
                            case 4:
                                j11 = b11 << 32;
                                j12 = 4294967295L;
                                j13 = (j13 & j12) + j11;
                                break;
                            case 5:
                                j11 = b11 << 40;
                                j12 = 1099511627775L;
                                j13 = (j13 & j12) + j11;
                                break;
                            case 6:
                                j11 = b11 << 48;
                                j12 = 281474976710655L;
                                j13 = (j13 & j12) + j11;
                                break;
                            case 7:
                                j11 = b11 << 56;
                                j12 = 72057594037927935L;
                                j13 = (j13 & j12) + j11;
                                break;
                        }
                        i13++;
                    }
                    i11++;
                }
            }
            if (j13 != 0) {
            }
        }
        long j14 = -3750763034362895579L;
        while (i12 < this.f7782R) {
            int i14 = i11 + 1;
            byte b12 = this.f7778N[i11];
            if (b12 >= 65 && b12 <= 90) {
                b12 = (byte) (b12 + ISO7816.INS_VERIFY_20);
            }
            if (b12 != 95 && b12 != 45) {
                j14 = (b12 ^ j14) * 1099511628211L;
            }
            i12++;
            i11 = i14;
        }
        return j14;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01bf  */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: z2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo10172z2() {
        long j11;
        long j12;
        this.f7650h = false;
        byte[] bArr = this.f7778N;
        int i11 = this.f7645c;
        int i12 = i11 + 1;
        this.f7645c = i12;
        byte b11 = bArr[i11];
        if (b11 >= -16 && b11 <= 47) {
            return b11;
        }
        if (b11 >= -40 && b11 <= -17) {
            return (b11 - InterfaceC3877j.a.f7813U) - 8;
        }
        if (b11 >= 48 && b11 <= 63) {
            this.f7645c = i11 + 2;
            return ((b11 - 56) << 8) + (bArr[i12] & 255);
        }
        if (b11 >= -56 && b11 <= -41) {
            this.f7645c = i11 + 2;
            return ((b11 + 48) << 8) + (bArr[i12] & 255);
        }
        if (b11 >= -64 && b11 <= -57) {
            this.f7645c = i11 + 2;
            int i13 = ((b11 + 60) << 16) + ((bArr[i12] & 255) << 8);
            this.f7645c = i11 + 3;
            return i13 + (bArr[r5] & 255);
        }
        if (b11 >= 64 && b11 <= 71) {
            int i14 = (b11 + InterfaceC3877j.a.f7799G) << 16;
            this.f7645c = i11 + 2;
            int i15 = i14 + ((bArr[i12] & 255) << 8);
            this.f7645c = i11 + 3;
            return i15 + (bArr[r5] & 255);
        }
        if (b11 == -71) {
            int iMo10167x2 = mo10167x2();
            BigInteger bigIntegerMo10107g2 = mo10107g2();
            return (iMo10167x2 == 0 ? new BigDecimal(bigIntegerMo10107g2) : new BigDecimal(bigIntegerMo10107g2, iMo10167x2)).longValue();
        }
        if (b11 != 72) {
            if (b11 == 124) {
                int iMo10167x22 = mo10167x2();
                String str = new String(this.f7778N, this.f7645c, iMo10167x22, StandardCharsets.UTF_16LE);
                this.f7645c += iMo10167x22;
                return str.indexOf(46) == -1 ? new BigInteger(str).intValue() : new BigDecimal(str).intValue();
            }
            if (b11 == 121) {
                int iMo10167x23 = mo10167x2();
                String str2 = new String(this.f7778N, this.f7645c, iMo10167x23, StandardCharsets.US_ASCII);
                this.f7645c += iMo10167x23;
                return str2.indexOf(46) == -1 ? new BigInteger(str2).intValue() : new BigDecimal(str2).intValue();
            }
            if (b11 == 122) {
                int iMo10167x24 = mo10167x2();
                String str3 = new String(this.f7778N, this.f7645c, iMo10167x24, StandardCharsets.UTF_8);
                this.f7645c += iMo10167x24;
                return str3.indexOf(46) == -1 ? new BigInteger(str3).intValue() : new BigDecimal(str3).intValue();
            }
            switch (b11) {
                case -85:
                    long j13 = (bArr[i11 + 8] & 255) + ((bArr[i11 + 7] & 255) << 8) + ((bArr[i11 + 6] & 255) << 16) + ((bArr[i11 + 5] & 255) << 24) + ((bArr[i11 + 4] & 255) << 32) + ((bArr[i11 + 3] & 255) << 40) + ((bArr[i11 + 2] & 255) << 48) + (bArr[i12] << 56);
                    this.f7645c = i11 + 9;
                    return j13;
                case -84:
                    j11 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
                    this.f7645c = i11 + 5;
                    j12 = 1000;
                    return j11 * j12;
                case -83:
                    j11 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
                    this.f7645c = i11 + 5;
                    j12 = 60000;
                    return j11 * j12;
                default:
                    switch (b11) {
                        case -81:
                            this.f7650h = true;
                            return 0L;
                        case -80:
                        case -78:
                            return 0L;
                        case -79:
                        case -77:
                            return 1L;
                        case -76:
                            return mo10172z2();
                        case -75:
                            this.f7645c = i11;
                            return (long) mo10128m2();
                        case -74:
                            return mo10167x2();
                        case -73:
                            int i16 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
                            this.f7645c = i11 + 5;
                            return (long) Float.intBitsToFloat(i16);
                        default:
                            switch (b11) {
                                case -68:
                                    int i17 = (bArr[i11 + 2] & 255) + (bArr[i12] << 8);
                                    this.f7645c = i11 + 3;
                                    return i17;
                                case -67:
                                    this.f7645c = i11 + 2;
                                    return bArr[i12];
                                case -66:
                                    break;
                                case -65:
                                    break;
                                default:
                                    if (b11 >= 73 && b11 <= 120) {
                                        int i18 = b11 - 73;
                                        String str4 = new String(bArr, i12, i18, StandardCharsets.ISO_8859_1);
                                        this.f7645c += i18;
                                        return str4.indexOf(46) == -1 ? new BigInteger(str4).longValue() : new BigDecimal(str4).longValue();
                                    }
                                    throw new JSONException("readInt64Value not support " + C3873i.m10555M(b11) + ", offset " + this.f7645c + "/" + this.f7778N.length);
                            }
                    }
            }
        }
        int i19 = (bArr[i11 + 4] & 255) + ((bArr[i11 + 3] & 255) << 8) + ((bArr[i11 + 2] & 255) << 16) + (bArr[i12] << 24);
        this.f7645c = i11 + 5;
        return i19;
    }

    /* renamed from: z3 */
    public int m10586z3() {
        int i11;
        byte b11;
        byte[] bArr = this.f7778N;
        int i12 = this.f7645c;
        int i13 = i12 + 1;
        this.f7645c = i13;
        byte b12 = bArr[i12];
        if (b12 >= -16 && b12 <= 47) {
            return b12;
        }
        if (b12 >= 48 && b12 <= 63) {
            i11 = (b12 + InterfaceC3877j.a.f7810R) << 8;
            this.f7645c = i12 + 2;
            b11 = bArr[i13];
        } else {
            if (b12 < 64 || b12 > 71) {
                if (b12 != 72) {
                    throw new JSONException("not support length type : " + C3873i.m10555M(b12));
                }
                int i14 = i12 + 2;
                this.f7645c = i14;
                int i15 = bArr[i13] << 24;
                int i16 = i12 + 3;
                this.f7645c = i16;
                int i17 = i15 + ((bArr[i14] & 255) << 16);
                int i18 = i12 + 4;
                this.f7645c = i18;
                int i19 = i17 + ((bArr[i16] & 255) << 8);
                this.f7645c = i12 + 5;
                int i21 = i19 + (bArr[i18] & 255);
                if (i21 <= 268435456) {
                    return i21;
                }
                throw new JSONException("input length overflow");
            }
            int i22 = (b12 + InterfaceC3877j.a.f7799G) << 16;
            int i23 = i12 + 2;
            this.f7645c = i23;
            i11 = i22 + ((bArr[i13] & 255) << 8);
            this.f7645c = i12 + 3;
            b11 = bArr[i23];
        }
        return i11 + (b11 & 255);
    }

    public C3875i1(JSONReader.C3837b c3837b, byte[] bArr, int i11, int i12) {
        super(c3837b);
        this.f7786V = System.identityHashCode(Thread.currentThread()) & 3;
        this.f7788X = new long[32];
        this.f7778N = bArr;
        this.f7645c = i11;
        this.f7779O = i12;
        this.f7780P = i11 + i12;
        this.f7787W = c3837b.f7684u;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: b2 */
    public List mo10091b2(Type type) {
        if (mo10139p1()) {
            return null;
        }
        int iMo10141p3 = mo10141p3();
        JSONArray jSONArray = new JSONArray(iMo10141p3);
        for (int i11 = 0; i11 < iMo10141p3; i11++) {
            jSONArray.add(mo10068U1(type));
        }
        return jSONArray;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: p2 */
    public long mo10140p2() {
        return mo10136o2();
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: u0 */
    public String mo10156u0() {
        return mo10033D0();
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: y2 */
    public Long mo10170y2() {
        long jMo10172z2 = mo10172z2();
        if (this.f7650h) {
            return null;
        }
        return Long.valueOf(jMo10172z2);
    }
}
