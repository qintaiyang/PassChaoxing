package com.alibaba.fastjson2;

import anet.channel.util.ErrorConstant;
import com.alibaba.fastjson2.C3359l;
import com.alibaba.fastjson2.InterfaceC3351j;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.reader.InterfaceC3618u3;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.util.C3711b0;
import com.alibaba.fastjson2.util.C3745s0;
import com.alibaba.fastjson2.util.C3746t;
import com.alibaba.fastjson2.util.C3747t0;
import com.alibaba.fastjson2.util.C3753x;
import com.alibaba.fastjson2.util.C3755z;
import com.baidu.entity.p099pb.PoiResult;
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
import p179d1.InterfaceC5687r;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.i1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3349i1 extends JSONReader {

    /* renamed from: Y */
    public static Charset f6050Y;

    /* renamed from: N */
    public final byte[] f6051N;

    /* renamed from: O */
    public final int f6052O;

    /* renamed from: P */
    public final int f6053P;

    /* renamed from: Q */
    public byte f6054Q;

    /* renamed from: R */
    public int f6055R;

    /* renamed from: S */
    public byte f6056S;

    /* renamed from: T */
    public int f6057T;

    /* renamed from: U */
    public byte[] f6058U;

    /* renamed from: V */
    public final int f6059V;

    /* renamed from: W */
    public final InterfaceC3707u2 f6060W;

    /* renamed from: X */
    public long[] f6061X;

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: S0 */
    public boolean mo6780S0() {
        return true;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: s1 */
    public boolean mo6868s1() {
        return false;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: w2 */
    public Integer mo6882w2() {
        this.f5923h = false;
        int iMo6885x2 = mo6885x2();
        if (this.f5923h) {
            return null;
        }
        return Integer.valueOf(iMo6885x2);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: A2 */
    public LocalDate mo6745A2() {
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        byte b2 = bArr[i9];
        if (b2 == -87) {
            int i10 = i9 + 2;
            this.f5918c = i10;
            int i11 = bArr[i9 + 1] << 8;
            int i12 = i9 + 3;
            this.f5918c = i12;
            int i13 = i11 + (bArr[i10] & 255);
            int i14 = i9 + 4;
            this.f5918c = i14;
            byte b10 = bArr[i12];
            this.f5918c = i9 + 5;
            return LocalDate.of(i13, b10, bArr[i14]);
        }
        if (b2 < 73 || b2 > 120) {
            if (b2 == 122 || b2 == 121) {
                this.f6056S = b2;
                this.f5918c = i9 + 1;
                int iM7304z3 = m7304z3();
                this.f6055R = iM7304z3;
                switch (iM7304z3) {
                    case 8:
                        return mo6752D2();
                    case 9:
                        return mo6754E2();
                    case 10:
                        return mo6747B2();
                    case 11:
                        return mo6749C2();
                }
            }
            throw new UnsupportedOperationException();
        }
        int iMo6753E0 = mo6753E0();
        switch (iMo6753E0) {
            case 8:
                return mo6752D2();
            case 9:
                return mo6754E2();
            case 10:
                return mo6747B2();
            case 11:
                return mo6749C2();
            default:
                throw new JSONException("TODO : " + iMo6753E0 + ", " + mo6819e3());
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: B2 */
    public LocalDate mo6747B2() {
        byte b2;
        byte b10;
        byte b11;
        byte b12;
        byte b13;
        byte b14;
        byte b15;
        byte b16;
        byte b17;
        byte b18;
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        if (bArr[i9] == 83) {
            b2 = bArr[i9 + 1];
            b10 = bArr[i9 + 2];
            b11 = bArr[i9 + 3];
            b12 = bArr[i9 + 4];
            b13 = bArr[i9 + 5];
            b14 = bArr[i9 + 6];
            b15 = bArr[i9 + 7];
            b16 = bArr[i9 + 8];
            b17 = bArr[i9 + 9];
            b18 = bArr[i9 + 10];
        } else {
            byte b19 = this.f6056S;
            if ((b19 != 122 && b19 != 121) || this.f6055R != 10) {
                throw new JSONException("date only support string input");
            }
            b2 = bArr[i9];
            b10 = bArr[i9 + 1];
            b11 = bArr[i9 + 2];
            b12 = bArr[i9 + 3];
            b13 = bArr[i9 + 4];
            b14 = bArr[i9 + 5];
            b15 = bArr[i9 + 6];
            b16 = bArr[i9 + 7];
            b17 = bArr[i9 + 8];
            b18 = bArr[i9 + 9];
        }
        if ((b13 != 45 || b16 != 45) && (b13 != 47 || b16 != 47)) {
            if ((b11 == 46 && b14 == 46) || (b11 == 45 && b14 == 45)) {
                b11 = b17;
                b17 = b2;
                b2 = b15;
            }
            return null;
        }
        b16 = b10;
        b13 = b15;
        b10 = b18;
        b18 = b12;
        b12 = b14;
        if (b2 >= 48 && b2 <= 57 && b16 >= 48 && b16 <= 57 && b11 >= 48 && b11 <= 57 && b18 >= 48 && b18 <= 57) {
            int i10 = ((b2 - InterfaceC3351j.a.f6099d0) * 1000) + ((b16 - InterfaceC3351j.a.f6099d0) * 100) + ((b11 - InterfaceC3351j.a.f6099d0) * 10) + (b18 - InterfaceC3351j.a.f6099d0);
            if (b12 >= 48 && b12 <= 57 && b13 >= 48 && b13 <= 57) {
                int i11 = ((b12 - InterfaceC3351j.a.f6099d0) * 10) + (b13 - InterfaceC3351j.a.f6099d0);
                if (b17 >= 48 && b17 <= 57 && b10 >= 48 && b10 <= 57) {
                    int i12 = ((b17 - InterfaceC3351j.a.f6099d0) * 10) + (b10 - InterfaceC3351j.a.f6099d0);
                    if (i10 == 0 && i11 == 0 && i12 == 0) {
                        return null;
                    }
                    LocalDate localDateOf = LocalDate.of(i10, i11, i12);
                    this.f5918c += 11;
                    return localDateOf;
                }
            }
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: C2 */
    public LocalDate mo6749C2() {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: D0 */
    public String mo6751D0() {
        Charset charset;
        byte b2 = this.f6056S;
        if (b2 == -81) {
            return null;
        }
        int i9 = this.f6055R;
        if (i9 < 0) {
            return this.f6060W.getName(-i9);
        }
        if (b2 == 121) {
            charset = StandardCharsets.US_ASCII;
        } else if (b2 >= 73 && b2 <= 120) {
            charset = StandardCharsets.US_ASCII;
        } else if (b2 == 122) {
            charset = StandardCharsets.UTF_8;
        } else if (b2 == 123) {
            charset = StandardCharsets.UTF_16;
        } else if (b2 == 124) {
            charset = StandardCharsets.UTF_16LE;
        } else {
            if (b2 != 125) {
                if (b2 != Byte.MAX_VALUE) {
                    throw new JSONException("TODO : " + C3347i.m7273M(this.f6056S));
                }
                if (i9 < 0) {
                    return this.f6060W.getName(-i9);
                }
                throw new JSONException("TODO : " + C3347i.m7273M(this.f6056S));
            }
            charset = StandardCharsets.UTF_16BE;
        }
        return new String(this.f6051N, this.f6057T, i9, charset);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: D2 */
    public LocalDate mo6752D2() {
        char c10;
        char c11;
        char c12;
        char c13;
        char c14;
        char c15;
        char c16;
        char c17;
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        byte b2 = bArr[i9];
        this.f6054Q = b2;
        if (b2 != 81) {
            throw new JSONException("date only support string input");
        }
        byte b10 = bArr[i9 + 1];
        byte b11 = bArr[i9 + 2];
        byte b12 = bArr[i9 + 3];
        byte b13 = bArr[i9 + 4];
        byte b14 = bArr[i9 + 5];
        byte b15 = bArr[i9 + 6];
        byte b16 = bArr[i9 + 7];
        byte b17 = bArr[i9 + 8];
        if (b14 == 45 && b16 == 45) {
            c10 = (char) b10;
            c11 = (char) b11;
            c12 = (char) b12;
            c13 = (char) b13;
            c17 = (char) b17;
            c15 = (char) b15;
            c14 = '0';
            c16 = '0';
        } else {
            c10 = (char) b10;
            c11 = (char) b11;
            c12 = (char) b12;
            c13 = (char) b13;
            c14 = (char) b14;
            c15 = (char) b15;
            c16 = (char) b16;
            c17 = (char) b17;
        }
        if (c10 >= '0' && c10 <= '9' && c11 >= '0' && c11 <= '9' && c12 >= '0' && c12 <= '9' && c13 >= '0' && c13 <= '9') {
            int i10 = ((c10 - '0') * 1000) + ((c11 - '0') * 100) + ((c12 - '0') * 10) + (c13 - '0');
            if (c14 >= '0' && c14 <= '9' && c15 >= '0' && c15 <= '9') {
                int i11 = ((c14 - '0') * 10) + (c15 - '0');
                if (c16 >= '0' && c16 <= '9' && c17 >= '0' && c17 <= '9') {
                    LocalDate localDateOf = LocalDate.of(i10, i11, ((c16 - '0') * 10) + (c17 - '0'));
                    this.f5918c += 9;
                    return localDateOf;
                }
            }
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: E0 */
    public int mo6753E0() {
        byte b2 = this.f6051N[this.f5918c];
        this.f6054Q = b2;
        if (b2 < 73 || b2 >= 120) {
            throw new UnsupportedOperationException();
        }
        return b2 - 73;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: E2 */
    public LocalDate mo6754E2() {
        char c10;
        char c11;
        char c12;
        char c13;
        char c14;
        char c15;
        char c16;
        char c17;
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        byte b2 = bArr[i9];
        this.f6054Q = b2;
        if (b2 != 82) {
            throw new JSONException("date only support string input");
        }
        byte b10 = bArr[i9 + 1];
        byte b11 = bArr[i9 + 2];
        byte b12 = bArr[i9 + 3];
        byte b13 = bArr[i9 + 4];
        byte b14 = bArr[i9 + 5];
        byte b15 = bArr[i9 + 6];
        byte b16 = bArr[i9 + 7];
        byte b17 = bArr[i9 + 8];
        byte b18 = bArr[i9 + 9];
        if (b14 != 45 || b16 != 45) {
            if (b14 == 45 && b17 == 45) {
                c10 = (char) b10;
                c11 = (char) b11;
                c12 = (char) b12;
                c13 = (char) b13;
                c14 = (char) b15;
                c15 = (char) b16;
                c16 = (char) b18;
                c17 = '0';
            }
            return null;
        }
        c10 = (char) b10;
        c11 = (char) b11;
        c12 = (char) b12;
        c13 = (char) b13;
        c16 = (char) b18;
        c17 = (char) b17;
        c15 = (char) b15;
        c14 = '0';
        if (c10 >= '0' && c10 <= '9' && c11 >= '0' && c11 <= '9' && c12 >= '0' && c12 <= '9' && c13 >= '0' && c13 <= '9') {
            int i10 = ((c10 - '0') * 1000) + ((c11 - '0') * 100) + ((c12 - '0') * 10) + (c13 - '0');
            if (c14 >= '0' && c14 <= '9' && c15 >= '0' && c15 <= '9') {
                int i11 = ((c14 - '0') * 10) + (c15 - '0');
                if (c17 >= '0' && c17 <= '9' && c16 >= '0' && c16 <= '9') {
                    LocalDate localDateOf = LocalDate.of(i10, i11, ((c17 - '0') * 10) + (c16 - '0'));
                    this.f5918c += 10;
                    return localDateOf;
                }
            }
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: F0 */
    public byte mo6755F0() {
        return this.f6051N[this.f5918c];
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: F2 */
    public LocalDateTime mo6756F2() {
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        byte b2 = bArr[i9];
        if (b2 == -88) {
            int i10 = i9 + 2;
            this.f5918c = i10;
            int i11 = bArr[i9 + 1] << 8;
            int i12 = i9 + 3;
            this.f5918c = i12;
            int i13 = i11 + (bArr[i10] & 255);
            int i14 = i9 + 4;
            this.f5918c = i14;
            byte b10 = bArr[i12];
            int i15 = i9 + 5;
            this.f5918c = i15;
            byte b11 = bArr[i14];
            int i16 = i9 + 6;
            this.f5918c = i16;
            byte b12 = bArr[i15];
            int i17 = i9 + 7;
            this.f5918c = i17;
            byte b13 = bArr[i16];
            this.f5918c = i9 + 8;
            return LocalDateTime.of(i13, b10, b11, b12, b13, bArr[i17], mo6885x2());
        }
        if (b2 < 73 || b2 > 120) {
            throw new UnsupportedOperationException();
        }
        int iMo6753E0 = mo6753E0();
        switch (iMo6753E0) {
            case 8:
                LocalDate localDateMo6752D2 = mo6752D2();
                if (localDateMo6752D2 == null) {
                    return null;
                }
                return LocalDateTime.of(localDateMo6752D2, LocalTime.MIN);
            case 9:
                LocalDate localDateMo6754E2 = mo6754E2();
                if (localDateMo6754E2 == null) {
                    return null;
                }
                return LocalDateTime.of(localDateMo6754E2, LocalTime.MIN);
            case 10:
                LocalDate localDateMo6747B2 = mo6747B2();
                if (localDateMo6747B2 == null) {
                    return null;
                }
                return LocalDateTime.of(localDateMo6747B2, LocalTime.MIN);
            case 11:
                LocalDate localDateMo6749C2 = mo6749C2();
                if (localDateMo6749C2 == null) {
                    return null;
                }
                return LocalDateTime.of(localDateMo6749C2, LocalTime.MIN);
            case 16:
                return mo6758G2();
            case 17:
                return mo6760H2();
            case 18:
                return mo6762I2();
            case 19:
                return mo6764J2();
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
                LocalDateTime localDateTimeMo6766K2 = mo6766K2(iMo6753E0);
                if (localDateTimeMo6766K2 != null) {
                    return localDateTimeMo6766K2;
                }
                ZonedDateTime zonedDateTimeMo6839k3 = mo6839k3(iMo6753E0);
                if (zonedDateTimeMo6839k3 != null) {
                    return zonedDateTimeMo6839k3.toLocalDateTime();
                }
                break;
        }
        throw new JSONException("TODO : " + iMo6753E0 + ", " + mo6819e3());
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: G2 */
    public LocalDateTime mo6758G2() {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: H2 */
    public LocalDateTime mo6760H2() {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: I2 */
    public LocalDateTime mo6762I2() {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: J2 */
    public LocalDateTime mo6764J2() {
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        byte b2 = bArr[i9];
        this.f6054Q = b2;
        if (b2 != 92) {
            throw new JSONException("date only support string input");
        }
        char c10 = (char) bArr[i9 + 1];
        char c11 = (char) bArr[i9 + 2];
        char c12 = (char) bArr[i9 + 3];
        char c13 = (char) bArr[i9 + 4];
        char c14 = (char) bArr[i9 + 5];
        char c15 = (char) bArr[i9 + 6];
        char c16 = (char) bArr[i9 + 7];
        char c17 = (char) bArr[i9 + 8];
        char c18 = (char) bArr[i9 + 9];
        char c19 = (char) bArr[i9 + 10];
        char c20 = (char) bArr[i9 + 11];
        char c21 = (char) bArr[i9 + 12];
        char c22 = (char) bArr[i9 + 13];
        char c23 = (char) bArr[i9 + 14];
        char c24 = (char) bArr[i9 + 15];
        char c25 = (char) bArr[i9 + 16];
        char c26 = (char) bArr[i9 + 17];
        char c27 = (char) bArr[i9 + 18];
        char c28 = (char) bArr[i9 + 19];
        if (!((c14 == '-' && c17 == '-' && ((c20 == ' ' || c20 == 'T') && c23 == ':' && c26 == ':')) || (c14 == '/' && c17 == '/' && ((c20 == ' ' || c20 == 'T') && c23 == ':' && c26 == ':'))) || c10 < '0' || c10 > '9' || c11 < '0' || c11 > '9' || c12 < '0' || c12 > '9' || c13 < '0' || c13 > '9') {
            return null;
        }
        int i10 = ((c10 - '0') * 1000) + ((c11 - '0') * 100) + ((c12 - '0') * 10) + (c13 - '0');
        if (c15 < '0' || c15 > '9' || c16 < '0' || c16 > '9') {
            return null;
        }
        int i11 = ((c15 - '0') * 10) + (c16 - '0');
        if (c18 < '0' || c18 > '9' || c19 < '0' || c19 > '9') {
            return null;
        }
        int i12 = ((c18 - '0') * 10) + (c19 - '0');
        if (c21 < '0' || c21 > '9' || c22 < '0' || c22 > '9') {
            return null;
        }
        int i13 = ((c21 - '0') * 10) + (c22 - '0');
        if (c24 < '0' || c24 > '9' || c25 < '0' || c25 > '9') {
            return null;
        }
        int i14 = ((c24 - '0') * 10) + (c25 - '0');
        if (c27 < '0' || c27 > '9' || c28 < '0' || c28 > '9') {
            return null;
        }
        LocalDateTime localDateTimeOf = LocalDateTime.of(i10, i11, i12, i13, i14, ((c27 - '0') * 10) + (c28 - '0'), 0);
        this.f5918c += 20;
        return localDateTimeOf;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: K2 */
    public LocalDateTime mo6766K2(int i9) {
        byte b2;
        byte b10;
        byte b11;
        byte b12;
        byte b13;
        byte b14;
        byte b15;
        byte b16;
        byte b17;
        byte[] bArr = this.f6051N;
        int i10 = this.f5918c;
        byte b18 = bArr[i10];
        this.f6054Q = b18;
        if (b18 < 73 || b18 > 120) {
            throw new JSONException("date only support string input");
        }
        if (i9 < 21 || i9 > 29) {
            throw new JSONException("illeal localdatetime string : " + mo6819e3());
        }
        byte b19 = bArr[i10 + 1];
        byte b20 = bArr[i10 + 2];
        byte b21 = bArr[i10 + 3];
        byte b22 = bArr[i10 + 4];
        byte b23 = bArr[i10 + 5];
        byte b24 = bArr[i10 + 6];
        byte b25 = bArr[i10 + 7];
        byte b26 = bArr[i10 + 8];
        byte b27 = bArr[i10 + 9];
        byte b28 = bArr[i10 + 10];
        byte b29 = bArr[i10 + 11];
        byte b30 = bArr[i10 + 12];
        byte b31 = bArr[i10 + 13];
        byte b32 = bArr[i10 + 14];
        byte b33 = bArr[i10 + 15];
        byte b34 = bArr[i10 + 16];
        byte b35 = bArr[i10 + 17];
        byte b36 = bArr[i10 + 18];
        byte b37 = bArr[i10 + 19];
        byte b38 = bArr[i10 + 20];
        switch (i9) {
            case 21:
                b2 = bArr[i10 + 21];
                b10 = InterfaceC3351j.a.f6099d0;
                b11 = InterfaceC3351j.a.f6099d0;
                b12 = InterfaceC3351j.a.f6099d0;
                b13 = InterfaceC3351j.a.f6099d0;
                b14 = InterfaceC3351j.a.f6099d0;
                b15 = InterfaceC3351j.a.f6099d0;
                b16 = InterfaceC3351j.a.f6099d0;
                b17 = InterfaceC3351j.a.f6099d0;
                break;
            case 22:
                b2 = bArr[i10 + 21];
                b10 = bArr[i10 + 22];
                b11 = InterfaceC3351j.a.f6099d0;
                b12 = InterfaceC3351j.a.f6099d0;
                b13 = InterfaceC3351j.a.f6099d0;
                b14 = InterfaceC3351j.a.f6099d0;
                b15 = InterfaceC3351j.a.f6099d0;
                b16 = InterfaceC3351j.a.f6099d0;
                b17 = InterfaceC3351j.a.f6099d0;
                break;
            case 23:
                b2 = bArr[i10 + 21];
                b10 = bArr[i10 + 22];
                b11 = bArr[i10 + 23];
                b12 = InterfaceC3351j.a.f6099d0;
                b13 = InterfaceC3351j.a.f6099d0;
                b14 = InterfaceC3351j.a.f6099d0;
                b15 = InterfaceC3351j.a.f6099d0;
                b16 = InterfaceC3351j.a.f6099d0;
                b17 = InterfaceC3351j.a.f6099d0;
                break;
            case 24:
                byte b39 = bArr[i10 + 21];
                byte b40 = bArr[i10 + 22];
                byte b41 = bArr[i10 + 23];
                b2 = b39;
                b10 = b40;
                b12 = bArr[i10 + 24];
                b11 = b41;
                b13 = InterfaceC3351j.a.f6099d0;
                b14 = InterfaceC3351j.a.f6099d0;
                b15 = InterfaceC3351j.a.f6099d0;
                b16 = InterfaceC3351j.a.f6099d0;
                b17 = InterfaceC3351j.a.f6099d0;
                break;
            case 25:
                byte b42 = bArr[i10 + 21];
                byte b43 = bArr[i10 + 22];
                byte b44 = bArr[i10 + 23];
                byte b45 = bArr[i10 + 24];
                b2 = b42;
                b10 = b43;
                b13 = bArr[i10 + 25];
                b11 = b44;
                b12 = b45;
                b14 = InterfaceC3351j.a.f6099d0;
                b15 = InterfaceC3351j.a.f6099d0;
                b16 = InterfaceC3351j.a.f6099d0;
                b17 = InterfaceC3351j.a.f6099d0;
                break;
            case 26:
                byte b46 = bArr[i10 + 21];
                byte b47 = bArr[i10 + 22];
                byte b48 = bArr[i10 + 23];
                byte b49 = bArr[i10 + 24];
                byte b50 = bArr[i10 + 25];
                b2 = b46;
                b10 = b47;
                b14 = bArr[i10 + 26];
                b11 = b48;
                b12 = b49;
                b13 = b50;
                b15 = InterfaceC3351j.a.f6099d0;
                b16 = InterfaceC3351j.a.f6099d0;
                b17 = InterfaceC3351j.a.f6099d0;
                break;
            case 27:
                byte b51 = bArr[i10 + 21];
                byte b52 = bArr[i10 + 22];
                byte b53 = bArr[i10 + 23];
                byte b54 = bArr[i10 + 24];
                byte b55 = bArr[i10 + 25];
                byte b56 = bArr[i10 + 26];
                b2 = b51;
                b10 = b52;
                b15 = bArr[i10 + 27];
                b11 = b53;
                b12 = b54;
                b13 = b55;
                b14 = b56;
                b16 = InterfaceC3351j.a.f6099d0;
                b17 = InterfaceC3351j.a.f6099d0;
                break;
            case 28:
                byte b57 = bArr[i10 + 21];
                byte b58 = bArr[i10 + 22];
                byte b59 = bArr[i10 + 23];
                byte b60 = bArr[i10 + 24];
                byte b61 = bArr[i10 + 25];
                byte b62 = bArr[i10 + 26];
                byte b63 = bArr[i10 + 27];
                b2 = b57;
                b10 = b58;
                b16 = bArr[i10 + 28];
                b11 = b59;
                b12 = b60;
                b13 = b61;
                b14 = b62;
                b15 = b63;
                b17 = InterfaceC3351j.a.f6099d0;
                break;
            default:
                byte b64 = bArr[i10 + 21];
                byte b65 = bArr[i10 + 22];
                byte b66 = bArr[i10 + 23];
                byte b67 = bArr[i10 + 24];
                byte b68 = bArr[i10 + 25];
                byte b69 = bArr[i10 + 26];
                byte b70 = bArr[i10 + 27];
                byte b71 = bArr[i10 + 28];
                b2 = b64;
                b10 = b65;
                b17 = bArr[i10 + 29];
                b11 = b66;
                b12 = b67;
                b13 = b68;
                b14 = b69;
                b15 = b70;
                b16 = b71;
                break;
        }
        if (b23 != 45 || b26 != 45 || ((b29 != 32 && b29 != 84) || b32 != 58 || b35 != 58 || b38 != 46)) {
            return null;
        }
        LocalDateTime localDateTimeM7930b = C3746t.m7930b((char) b19, (char) b20, (char) b21, (char) b22, (char) b24, (char) b25, (char) b27, (char) b28, (char) b30, (char) b31, (char) b33, (char) b34, (char) b36, (char) b37, (char) b2, (char) b10, (char) b11, (char) b12, (char) b13, (char) b14, (char) b15, (char) b16, (char) b17);
        if (localDateTimeM7930b == null) {
            return null;
        }
        this.f5918c += i9 + 1;
        return localDateTimeM7930b;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: L0 */
    public final boolean mo6767L0() {
        byte b2;
        int i9 = this.f5918c;
        byte[] bArr = this.f6051N;
        return i9 < bArr.length && (b2 = bArr[i9]) >= -108 && b2 <= -92;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: L2 */
    public LocalTime mo6768L2() {
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        byte b2 = bArr[i9];
        if (b2 == -89) {
            int i10 = i9 + 2;
            this.f5918c = i10;
            byte b10 = bArr[i9 + 1];
            int i11 = i9 + 3;
            this.f5918c = i11;
            byte b11 = bArr[i10];
            this.f5918c = i9 + 4;
            return LocalTime.of(b10, b11, bArr[i11], mo6885x2());
        }
        if (b2 >= 73 && b2 <= 120) {
            int iMo6753E0 = mo6753E0();
            if (iMo6753E0 == 8) {
                return mo6779R2();
            }
            if (iMo6753E0 == 18) {
                return mo6775P2();
            }
            switch (iMo6753E0) {
                case 10:
                    return mo6770M2();
                case 11:
                    return mo6772N2();
                case 12:
                    return mo6774O2();
                default:
                    throw new JSONException("not support len : " + iMo6753E0);
            }
        }
        if (b2 != 122 && b2 != 121) {
            throw new UnsupportedOperationException();
        }
        this.f6056S = b2;
        this.f5918c = i9 + 1;
        int iM7304z3 = m7304z3();
        this.f6055R = iM7304z3;
        if (iM7304z3 == 8) {
            return mo6779R2();
        }
        if (iM7304z3 == 18) {
            return mo6775P2();
        }
        switch (iM7304z3) {
            case 10:
                return mo6770M2();
            case 11:
                return mo6772N2();
            case 12:
                return mo6774O2();
            default:
                throw new JSONException("not support len : " + this.f6055R);
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: M0 */
    public boolean mo6769M0() {
        return this.f6051N[this.f5918c] == -111;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: M2 */
    public LocalTime mo6770M2() {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: N2 */
    public LocalTime mo6772N2() {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: O2 */
    public LocalTime mo6774O2() {
        byte b2;
        byte b10;
        byte b11;
        byte b12;
        byte b13;
        byte b14;
        byte b15;
        byte b16;
        byte b17;
        byte b18;
        byte b19;
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        byte b20 = bArr[i9];
        if (b20 == 85) {
            b20 = bArr[i9 + 1];
            b2 = bArr[i9 + 2];
            b10 = bArr[i9 + 3];
            b11 = bArr[i9 + 4];
            b12 = bArr[i9 + 5];
            b13 = bArr[i9 + 6];
            b14 = bArr[i9 + 7];
            b15 = bArr[i9 + 8];
            b16 = bArr[i9 + 9];
            b17 = bArr[i9 + 10];
            b18 = bArr[i9 + 11];
            b19 = bArr[i9 + 12];
        } else {
            byte b21 = this.f6056S;
            if ((b21 != 122 && b21 != 121) || this.f6055R != 12) {
                throw new JSONException("date only support string input");
            }
            b2 = bArr[i9 + 1];
            b10 = bArr[i9 + 2];
            b11 = bArr[i9 + 3];
            b12 = bArr[i9 + 4];
            b13 = bArr[i9 + 5];
            b14 = bArr[i9 + 6];
            b15 = bArr[i9 + 7];
            b16 = bArr[i9 + 8];
            b17 = bArr[i9 + 9];
            b18 = bArr[i9 + 10];
            b19 = bArr[i9 + 11];
        }
        if (b10 == 58 && b13 == 58 && b16 == 46 && b20 >= 48 && b20 <= 57 && b2 >= 48 && b2 <= 57) {
            int i10 = ((b20 - InterfaceC3351j.a.f6099d0) * 10) + (b2 - InterfaceC3351j.a.f6099d0);
            if (b11 >= 48 && b11 <= 57 && b12 >= 48 && b12 <= 57) {
                int i11 = ((b11 - InterfaceC3351j.a.f6099d0) * 10) + (b12 - InterfaceC3351j.a.f6099d0);
                if (b14 >= 48 && b14 <= 57 && b15 >= 48 && b15 <= 57) {
                    int i12 = ((b14 - InterfaceC3351j.a.f6099d0) * 10) + (b15 - InterfaceC3351j.a.f6099d0);
                    if (b17 >= 48 && b17 <= 57 && b18 >= 48 && b18 <= 57 && b19 >= 48 && b19 <= 57) {
                        int i13 = (((b17 - InterfaceC3351j.a.f6099d0) * 100) + ((b18 - InterfaceC3351j.a.f6099d0) * 10) + (b19 - InterfaceC3351j.a.f6099d0)) * 1000000;
                        this.f5918c = i9 + 13;
                        return LocalTime.of(i10, i11, i12, i13);
                    }
                }
            }
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: P2 */
    public LocalTime mo6775P2() {
        byte b2;
        byte b10;
        byte b11;
        byte b12;
        byte b13;
        byte b14;
        byte b15;
        byte b16;
        byte b17;
        byte b18;
        byte b19;
        byte b20;
        byte b21;
        byte b22;
        byte b23;
        byte b24;
        byte b25;
        byte b26;
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        byte b27 = bArr[i9];
        if (b27 == 91) {
            b27 = bArr[i9 + 1];
            b2 = bArr[i9 + 2];
            b10 = bArr[i9 + 3];
            b11 = bArr[i9 + 4];
            b12 = bArr[i9 + 5];
            b13 = bArr[i9 + 6];
            b14 = bArr[i9 + 7];
            b15 = bArr[i9 + 8];
            b16 = bArr[i9 + 9];
            b17 = bArr[i9 + 10];
            b18 = bArr[i9 + 11];
            b19 = bArr[i9 + 12];
            b20 = bArr[i9 + 13];
            b21 = bArr[i9 + 14];
            b22 = bArr[i9 + 15];
            b23 = bArr[i9 + 16];
            b24 = bArr[i9 + 17];
            b25 = bArr[i9 + 18];
        } else {
            byte b28 = this.f6056S;
            if ((b28 != 122 && b28 != 121) || this.f6055R != 18) {
                throw new JSONException("date only support string input");
            }
            b2 = bArr[i9 + 1];
            b10 = bArr[i9 + 2];
            b11 = bArr[i9 + 3];
            b12 = bArr[i9 + 4];
            b13 = bArr[i9 + 5];
            b14 = bArr[i9 + 6];
            b15 = bArr[i9 + 7];
            b16 = bArr[i9 + 8];
            b17 = bArr[i9 + 9];
            b18 = bArr[i9 + 10];
            b19 = bArr[i9 + 11];
            b20 = bArr[i9 + 12];
            b21 = bArr[i9 + 13];
            b22 = bArr[i9 + 14];
            b23 = bArr[i9 + 15];
            b24 = bArr[i9 + 16];
            b25 = bArr[i9 + 17];
        }
        byte b29 = b21;
        byte b30 = b22;
        byte b31 = b24;
        byte b32 = b25;
        if (b10 != 58 || b13 != 58 || b16 != 46) {
            return null;
        }
        if (b27 < 48 || b27 > 57 || b2 < 48 || b2 > 57) {
            return null;
        }
        int i10 = ((b27 - InterfaceC3351j.a.f6099d0) * 10) + (b2 - InterfaceC3351j.a.f6099d0);
        if (b11 < 48 || b11 > 57 || b12 < 48 || b12 > 57) {
            return null;
        }
        int i11 = ((b11 - InterfaceC3351j.a.f6099d0) * 10) + (b12 - InterfaceC3351j.a.f6099d0);
        if (b14 < 48 || b14 > 57 || b15 < 48 || b15 > 57) {
            return null;
        }
        int i12 = ((b14 - InterfaceC3351j.a.f6099d0) * 10) + (b15 - InterfaceC3351j.a.f6099d0);
        if (b17 < 48 || b17 > 57 || b18 < 48 || b18 > 57 || b19 < 48 || b19 > 57 || b20 < 48 || b20 > 57 || b29 < 48 || b29 > 57 || b30 < 48 || b30 > 57 || (b26 = b23) < 48 || b26 > 57 || b31 < 48 || b31 > 57 || b32 < 48 || b32 > 57) {
            return null;
        }
        int i13 = ((b17 - InterfaceC3351j.a.f6099d0) * 100000000) + ((b18 - InterfaceC3351j.a.f6099d0) * 10000000) + ((b19 - InterfaceC3351j.a.f6099d0) * 1000000) + ((b20 - InterfaceC3351j.a.f6099d0) * 100000) + ((b29 - InterfaceC3351j.a.f6099d0) * 10000) + ((b30 - InterfaceC3351j.a.f6099d0) * 1000) + ((b26 + InterfaceC3351j.a.f6084S) * 100) + ((b31 + InterfaceC3351j.a.f6084S) * 10) + b32 + InterfaceC3351j.a.f6084S;
        this.f5918c = i9 + 19;
        return LocalTime.of(i10, i11, i12, i13);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: Q2 */
    public LocalTime mo6777Q2() {
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        byte b2 = bArr[i9];
        this.f6054Q = b2;
        if (b2 != 78) {
            throw new JSONException("date only support string input");
        }
        byte b10 = bArr[i9 + 1];
        byte b11 = bArr[i9 + 2];
        byte b12 = bArr[i9 + 3];
        byte b13 = bArr[i9 + 4];
        byte b14 = bArr[i9 + 5];
        if (b12 == 58 && b10 >= 48 && b10 <= 57 && b11 >= 48 && b11 <= 57) {
            int i10 = ((b10 - InterfaceC3351j.a.f6099d0) * 10) + (b11 - InterfaceC3351j.a.f6099d0);
            if (b13 >= 48 && b13 <= 57 && b14 >= 48 && b14 <= 57) {
                int i11 = ((b13 - InterfaceC3351j.a.f6099d0) * 10) + (b14 - InterfaceC3351j.a.f6099d0);
                this.f5918c = i9 + 6;
                return LocalTime.of(i10, i11);
            }
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: R0 */
    public boolean mo6778R0() {
        byte b2 = this.f6051N[this.f5918c];
        return (b2 >= -70 && b2 <= 72) || b2 == -84 || b2 == -83 || b2 == -85;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: R2 */
    public LocalTime mo6779R2() {
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        byte b2 = bArr[i9];
        this.f6054Q = b2;
        if (b2 != 81) {
            throw new JSONException("date only support string input");
        }
        byte b10 = bArr[i9 + 1];
        byte b11 = bArr[i9 + 2];
        byte b12 = bArr[i9 + 3];
        byte b13 = bArr[i9 + 4];
        byte b14 = bArr[i9 + 5];
        byte b15 = bArr[i9 + 6];
        byte b16 = bArr[i9 + 7];
        byte b17 = bArr[i9 + 8];
        if (b12 == 58 && b15 == 58 && b10 >= 48 && b10 <= 57 && b11 >= 48 && b11 <= 57) {
            int i10 = ((b10 - InterfaceC3351j.a.f6099d0) * 10) + (b11 - InterfaceC3351j.a.f6099d0);
            if (b13 >= 48 && b13 <= 57 && b14 >= 48 && b14 <= 57) {
                int i11 = ((b13 - InterfaceC3351j.a.f6099d0) * 10) + (b14 - InterfaceC3351j.a.f6099d0);
                if (b16 >= 48 && b16 <= 57 && b17 >= 48 && b17 <= 57) {
                    int i12 = ((b16 - InterfaceC3351j.a.f6099d0) * 10) + (b17 - InterfaceC3351j.a.f6099d0);
                    this.f5918c = i9 + 9;
                    return LocalTime.of(i10, i11, i12);
                }
            }
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: S2 */
    public long mo6781S2() {
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        byte b2 = bArr[i9];
        this.f6054Q = b2;
        if (b2 != 92) {
            throw new JSONException("date only support string input");
        }
        char c10 = (char) bArr[i9 + 1];
        char c11 = (char) bArr[i9 + 2];
        char c12 = (char) bArr[i9 + 3];
        char c13 = (char) bArr[i9 + 4];
        char c14 = (char) bArr[i9 + 5];
        char c15 = (char) bArr[i9 + 6];
        char c16 = (char) bArr[i9 + 7];
        char c17 = (char) bArr[i9 + 8];
        char c18 = (char) bArr[i9 + 9];
        char c19 = (char) bArr[i9 + 10];
        char c20 = (char) bArr[i9 + 11];
        char c21 = (char) bArr[i9 + 12];
        char c22 = (char) bArr[i9 + 13];
        char c23 = (char) bArr[i9 + 14];
        char c24 = (char) bArr[i9 + 15];
        char c25 = (char) bArr[i9 + 16];
        char c26 = (char) bArr[i9 + 17];
        char c27 = (char) bArr[i9 + 18];
        char c28 = (char) bArr[i9 + 19];
        if ((c14 != '-' || c17 != '-' || ((c20 != ' ' && c20 != 'T') || c23 != ':' || c26 != ':')) && (c14 != '/' || c17 != '/' || ((c20 != ' ' && c20 != 'T') || c23 != ':' || c26 != ':'))) {
            this.f5923h = true;
            return 0L;
        }
        if (c10 < '0' || c10 > '9' || c11 < '0' || c11 > '9' || c12 < '0' || c12 > '9' || c13 < '0' || c13 > '9') {
            this.f5923h = true;
            return 0L;
        }
        int i10 = ((c10 - '0') * 1000) + ((c11 - '0') * 100) + ((c12 - '0') * 10) + (c13 - '0');
        if (c15 < '0' || c15 > '9' || c16 < '0' || c16 > '9') {
            this.f5923h = true;
            return 0L;
        }
        int i11 = ((c15 - '0') * 10) + (c16 - '0');
        if (c18 < '0' || c18 > '9' || c19 < '0' || c19 > '9') {
            this.f5923h = true;
            return 0L;
        }
        int i12 = ((c18 - '0') * 10) + (c19 - '0');
        if (c21 < '0' || c21 > '9' || c22 < '0' || c22 > '9') {
            this.f5923h = true;
            return 0L;
        }
        int i13 = ((c21 - '0') * 10) + (c22 - '0');
        if (c24 < '0' || c24 > '9' || c25 < '0' || c25 > '9') {
            this.f5923h = true;
            return 0L;
        }
        int i14 = ((c24 - '0') * 10) + (c25 - '0');
        if (c27 < '0' || c27 > '9' || c28 < '0' || c28 > '9') {
            this.f5923h = true;
            return 0L;
        }
        int i15 = ((c27 - '0') * 10) + (c28 - '0');
        this.f5918c = i9 + 20;
        return C3746t.m7931c(this.f5916a.m6911s(), i10, i11, i12, i13, i14, i15, 0);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: T1 */
    public <T> T mo6783T1(Class<T> cls) {
        JSONReader.C3311b c3311b = this.f5916a;
        return (T) c3311b.f5956t.m7394q(cls, (c3311b.f5949m & JSONReader.Feature.FieldBased.mask) != 0).mo6463K(this, null, null, 0L);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: U1 */
    public <T> T mo6786U1(Type type) {
        JSONReader.C3311b c3311b = this.f5916a;
        return (T) c3311b.f5956t.m7394q(type, (c3311b.f5949m & JSONReader.Feature.FieldBased.mask) != 0).mo6463K(this, null, null, 0L);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: U2 */
    public void mo6787U2() {
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        this.f5918c = i9 + 1;
        byte b2 = bArr[i9];
        this.f6054Q = b2;
        if (b2 == -81) {
            return;
        }
        throw new JSONException("null not match, " + ((int) this.f6054Q));
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: V0 */
    public boolean mo6788V0() {
        return this.f6051N[this.f5918c] == -81;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: V2 */
    public Date mo6790V2() {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: W0 */
    public boolean mo6791W0() {
        byte b2 = this.f6051N[this.f5918c];
        return b2 >= -76 && b2 <= 72;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: W2 */
    public Number mo6793W2() {
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        int i10 = i9 + 1;
        this.f5918c = i10;
        byte b2 = bArr[i9];
        if (b2 >= -16 && b2 <= 47) {
            return Integer.valueOf(b2);
        }
        if (b2 >= 48 && b2 <= 63) {
            int i11 = (b2 - InterfaceC3351j.a.f6101e0) << 8;
            this.f5918c = i9 + 2;
            return Integer.valueOf(i11 + (bArr[i10] & 255));
        }
        if (b2 >= 64 && b2 <= 71) {
            int i12 = (b2 + InterfaceC3351j.a.f6072G) << 16;
            int i13 = i9 + 2;
            this.f5918c = i13;
            int i14 = i12 + ((bArr[i10] & 255) << 8);
            this.f5918c = i9 + 3;
            return Integer.valueOf(i14 + (bArr[i13] & 255));
        }
        if (b2 >= -40 && b2 <= -17) {
            return Long.valueOf((b2 - InterfaceC3351j.a.f6086U) - 8);
        }
        if (b2 >= -56 && b2 <= -41) {
            int i15 = (b2 + InterfaceC3351j.a.f6099d0) << 8;
            this.f5918c = i9 + 2;
            return Integer.valueOf(i15 + (bArr[i10] & 255));
        }
        if (b2 >= -64 && b2 <= -57) {
            int i16 = i9 + 2;
            this.f5918c = i16;
            int i17 = ((b2 + 60) << 16) + ((bArr[i10] & 255) << 8);
            this.f5918c = i9 + 3;
            return Integer.valueOf(i17 + (bArr[i16] & 255));
        }
        if (b2 == -110) {
            throw new JSONException("not support input type : " + mo6819e3());
        }
        if (b2 == 72) {
            int i18 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
            this.f5918c = i9 + 5;
            return Integer.valueOf(i18);
        }
        if (b2 == 121) {
            int iMo6885x2 = mo6885x2();
            String str = new String(this.f6051N, this.f5918c, iMo6885x2, StandardCharsets.US_ASCII);
            this.f5918c += iMo6885x2;
            return new BigDecimal(str);
        }
        if (b2 == 122) {
            int iMo6885x22 = mo6885x2();
            String str2 = new String(this.f6051N, this.f5918c, iMo6885x22, StandardCharsets.UTF_8);
            this.f5918c += iMo6885x22;
            return new BigDecimal(str2);
        }
        switch (b2) {
            case -81:
                return null;
            case -80:
            case -78:
                return Double.valueOf(0.0d);
            case -79:
            case -77:
                return Double.valueOf(1.0d);
            case -76:
                return Double.valueOf(mo6890z2());
            case -75:
                long j9 = (bArr[i9 + 8] & 255) + ((bArr[i9 + 7] & 255) << 8) + ((bArr[i9 + 6] & 255) << 16) + ((bArr[i9 + 5] & 255) << 24) + ((bArr[i9 + 4] & 255) << 32) + ((bArr[i9 + 3] & 255) << 40) + ((bArr[i9 + 2] & 255) << 48) + (bArr[i10] << 56);
                this.f5918c = i9 + 9;
                return Double.valueOf(Double.longBitsToDouble(j9));
            case -74:
                return Float.valueOf(mo6885x2());
            case -73:
                int i19 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
                this.f5918c = i9 + 5;
                return Float.valueOf(Float.intBitsToFloat(i19));
            case -72:
                return BigDecimal.valueOf(mo6890z2());
            case -71:
                int iMo6885x23 = mo6885x2();
                BigInteger bigIntegerMo6825g2 = mo6825g2();
                return iMo6885x23 == 0 ? new BigDecimal(bigIntegerMo6825g2) : new BigDecimal(bigIntegerMo6825g2, iMo6885x23);
            case -70:
                return BigInteger.valueOf(mo6890z2());
            case -69:
                int iMo6885x24 = mo6885x2();
                byte[] bArr2 = new byte[iMo6885x24];
                System.arraycopy(this.f6051N, this.f5918c, bArr2, 0, iMo6885x24);
                this.f5918c += iMo6885x24;
                return new BigInteger(bArr2);
            case -68:
                int i20 = (bArr[i9 + 2] & 255) + (bArr[i10] << 8);
                this.f5918c = i9 + 3;
                return Short.valueOf((short) i20);
            case -67:
                this.f5918c = i9 + 2;
                return Byte.valueOf(bArr[i10]);
            case -66:
                long j10 = (bArr[i9 + 8] & 255) + ((bArr[i9 + 7] & 255) << 8) + ((bArr[i9 + 6] & 255) << 16) + ((bArr[i9 + 5] & 255) << 24) + ((bArr[i9 + 4] & 255) << 32) + ((bArr[i9 + 3] & 255) << 40) + ((bArr[i9 + 2] & 255) << 48) + (bArr[i10] << 56);
                this.f5918c = i9 + 9;
                return Long.valueOf(j10);
            case -65:
                int i21 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
                this.f5918c = i9 + 5;
                return Long.valueOf(i21);
            default:
                if (b2 < 73 || b2 > 120) {
                    throw new JSONException("not support type :" + C3347i.m7273M(b2));
                }
                int i22 = b2 - 73;
                String str3 = new String(bArr, i10, i22, StandardCharsets.ISO_8859_1);
                this.f5918c += i22;
                return new BigDecimal(str3);
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: X0 */
    public final boolean mo6794X0() {
        int i9 = this.f5918c;
        return i9 < this.f6053P && this.f6051N[i9] == -90;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: Y0 */
    public boolean mo6797Y0() {
        int i9 = this.f5918c;
        byte[] bArr = this.f6051N;
        return i9 < bArr.length && bArr[i9] == -109;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: Y2 */
    public void mo6799Y2() {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: Z0 */
    public boolean mo6800Z0() {
        int i9 = this.f5918c;
        byte[] bArr = this.f6051N;
        if (i9 >= bArr.length) {
            return false;
        }
        byte b2 = bArr[i9];
        this.f6054Q = b2;
        return b2 >= 73;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: Z1 */
    public Object mo6801Z1() {
        Object objMo6801Z1;
        Object objMo6802Z2;
        int i9 = this.f5918c;
        byte[] bArr = this.f6051N;
        if (i9 >= bArr.length) {
            throw new JSONException("readAny overflow : " + this.f5918c + "/" + this.f6051N.length);
        }
        int i10 = i9 + 1;
        this.f5918c = i10;
        byte b2 = bArr[i9];
        this.f6054Q = b2;
        int i11 = 0;
        if (b2 != -90) {
            if (b2 == 72) {
                int i12 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
                this.f5918c = i9 + 5;
                return new Integer(i12);
            }
            switch (b2) {
                case -112:
                    return Character.valueOf((char) mo6885x2());
                case -111:
                    int iM7304z3 = m7304z3();
                    byte[] bArr2 = this.f6051N;
                    int i13 = this.f5918c;
                    byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, i13, i13 + iM7304z3);
                    this.f5918c += iM7304z3;
                    return bArrCopyOfRange;
                case IMediaPlayer.MEDIA_ERROR_TIMED_OUT /* -110 */:
                    long jMo6826g3 = mo6826g3();
                    JSONReader.C3311b c3311b = this.f5916a;
                    JSONReader.a aVar = c3311b.f5954r;
                    if (aVar != null) {
                        Class clsE = aVar.e(jMo6826g3, (Class) null, c3311b.f5949m);
                        if (clsE == null) {
                            String strMo6751D0 = mo6751D0();
                            JSONReader.C3311b c3311b2 = this.f5916a;
                            clsE = c3311b2.f5954r.c(strMo6751D0, (Class) null, c3311b2.f5949m);
                        }
                        if (clsE != null) {
                            return this.f5916a.m6904l(clsE).mo6463K(this, null, null, 0L);
                        }
                    }
                    JSONReader.C3311b c3311b3 = this.f5916a;
                    if ((c3311b3.f5949m & JSONReader.Feature.SupportAutoType.mask) == 0) {
                        if (mo6794X0()) {
                            return mo6802Z2();
                        }
                        throw new JSONException("auoType not support , offset " + this.f5918c + "/" + this.f6051N.length);
                    }
                    InterfaceC3618u3 interfaceC3618u3M6905m = c3311b3.m6905m(jMo6826g3);
                    if (interfaceC3618u3M6905m == null) {
                        String strMo6751D02 = mo6751D0();
                        InterfaceC3618u3 interfaceC3618u3M6906n = this.f5916a.m6906n(strMo6751D02, null);
                        if (interfaceC3618u3M6906n == null) {
                            throw new JSONException("auoType not support : " + strMo6751D02 + ", offset " + this.f5918c + "/" + this.f6051N.length);
                        }
                        interfaceC3618u3M6905m = interfaceC3618u3M6906n;
                    }
                    return interfaceC3618u3M6905m.mo6463K(this, null, null, 0L);
                default:
                    switch (b2) {
                        case -85:
                            long j9 = (bArr[i9 + 8] & 255) + ((bArr[i9 + 7] & 255) << 8) + ((bArr[i9 + 6] & 255) << 16) + ((bArr[i9 + 5] & 255) << 24) + ((bArr[i9 + 4] & 255) << 32) + ((bArr[i9 + 3] & 255) << 40) + ((bArr[i9 + 2] & 255) << 48) + (bArr[i10] << 56);
                            this.f5918c = i9 + 9;
                            return new Date(j9);
                        case -84:
                            long j10 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
                            this.f5918c = i9 + 5;
                            return new Date(j10 * 1000);
                        case -83:
                            long j11 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
                            this.f5918c = i9 + 5;
                            return new Date(j11 * 60000);
                        default:
                            switch (b2) {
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
                                    return Double.valueOf(mo6890z2());
                                case -75:
                                    long j12 = (bArr[i9 + 8] & 255) + ((bArr[i9 + 7] & 255) << 8) + ((bArr[i9 + 6] & 255) << 16) + ((bArr[i9 + 5] & 255) << 24) + ((bArr[i9 + 4] & 255) << 32) + ((bArr[i9 + 3] & 255) << 40) + ((bArr[i9 + 2] & 255) << 48) + (bArr[i10] << 56);
                                    this.f5918c = i9 + 9;
                                    return Double.valueOf(Double.longBitsToDouble(j12));
                                case -74:
                                    return Float.valueOf(mo6885x2());
                                case -73:
                                    int i14 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
                                    this.f5918c = i9 + 5;
                                    return Float.valueOf(Float.intBitsToFloat(i14));
                                case -72:
                                    return BigDecimal.valueOf(mo6890z2());
                                case -71:
                                    int iMo6885x2 = mo6885x2();
                                    BigInteger bigIntegerMo6825g2 = mo6825g2();
                                    return iMo6885x2 == 0 ? new BigDecimal(bigIntegerMo6825g2) : new BigDecimal(bigIntegerMo6825g2, iMo6885x2);
                                case -70:
                                    return BigInteger.valueOf(mo6890z2());
                                case -69:
                                    int iMo6885x22 = mo6885x2();
                                    byte[] bArr3 = new byte[iMo6885x22];
                                    System.arraycopy(this.f6051N, this.f5918c, bArr3, 0, iMo6885x22);
                                    this.f5918c += iMo6885x22;
                                    return new BigInteger(bArr3);
                                case -68:
                                    int i15 = i9 + 2;
                                    this.f5918c = i15;
                                    int i16 = bArr[i10] << 8;
                                    this.f5918c = i9 + 3;
                                    return Short.valueOf((short) (i16 + (bArr[i15] & 255)));
                                case -67:
                                    this.f5918c = i9 + 2;
                                    return Byte.valueOf(bArr[i10]);
                                case -66:
                                    long j13 = (bArr[i9 + 8] & 255) + ((bArr[i9 + 7] & 255) << 8) + ((bArr[i9 + 6] & 255) << 16) + ((bArr[i9 + 5] & 255) << 24) + ((bArr[i9 + 4] & 255) << 32) + ((bArr[i9 + 3] & 255) << 40) + ((bArr[i9 + 2] & 255) << 48) + (bArr[i10] << 56);
                                    this.f5918c = i9 + 9;
                                    return Long.valueOf(j13);
                                case -65:
                                    int i17 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
                                    this.f5918c = i9 + 5;
                                    return new Long(i17);
                                default:
                                    switch (b2) {
                                        case 122:
                                            int iM7304z32 = m7304z3();
                                            String str = new String(this.f6051N, this.f5918c, iM7304z32, StandardCharsets.UTF_8);
                                            this.f5918c += iM7304z32;
                                            return str;
                                        case InterfaceC5687r.f17558k0 /* 123 */:
                                            int iM7304z33 = m7304z3();
                                            String str2 = new String(this.f6051N, this.f5918c, iM7304z33, StandardCharsets.UTF_16);
                                            this.f5918c += iM7304z33;
                                            return str2;
                                        case InterfaceC5687r.f17561l0 /* 124 */:
                                            int iM7304z34 = m7304z3();
                                            String str3 = new String(this.f6051N, this.f5918c, iM7304z34, StandardCharsets.UTF_16LE);
                                            this.f5918c += iM7304z34;
                                            return str3;
                                        case 125:
                                            int iM7304z35 = m7304z3();
                                            String str4 = new String(this.f6051N, this.f5918c, iM7304z35, StandardCharsets.UTF_16BE);
                                            this.f5918c += iM7304z35;
                                            return str4;
                                        case InterfaceC5687r.f17567n0 /* 126 */:
                                            if (f6050Y == null) {
                                                f6050Y = Charset.forName("GB18030");
                                            }
                                            int iM7304z36 = m7304z3();
                                            String str5 = new String(this.f6051N, this.f5918c, iM7304z36, f6050Y);
                                            this.f5918c += iM7304z36;
                                            return str5;
                                        default:
                                            if (b2 >= -16 && b2 <= 47) {
                                                return Integer.valueOf(b2);
                                            }
                                            if (b2 >= 48 && b2 <= 63) {
                                                int i18 = (b2 - InterfaceC3351j.a.f6101e0) << 8;
                                                this.f5918c = i9 + 2;
                                                return Integer.valueOf(i18 + (bArr[i10] & 255));
                                            }
                                            if (b2 >= 64 && b2 <= 71) {
                                                int i19 = (b2 + InterfaceC3351j.a.f6072G) << 16;
                                                int i20 = i9 + 2;
                                                this.f5918c = i20;
                                                int i21 = i19 + ((bArr[i10] & 255) << 8);
                                                this.f5918c = i9 + 3;
                                                return Integer.valueOf(i21 + (bArr[i20] & 255));
                                            }
                                            if (b2 >= -40 && b2 <= -17) {
                                                return Long.valueOf((b2 + 40) - 8);
                                            }
                                            if (b2 >= -56 && b2 <= -41) {
                                                long j14 = (b2 + InterfaceC3351j.a.f6099d0) << 8;
                                                this.f5918c = i9 + 2;
                                                return Long.valueOf(j14 + (bArr[i10] & 255));
                                            }
                                            if (b2 >= -64 && b2 <= -57) {
                                                int i22 = (b2 + 60) << 16;
                                                this.f5918c = i9 + 2;
                                                int i23 = i22 + ((bArr[i10] & 255) << 8);
                                                this.f5918c = i9 + 3;
                                                return Long.valueOf(i23 + (bArr[r5] & 255));
                                            }
                                            if (b2 < -108 || b2 > -92) {
                                                if (b2 < 73 || b2 > 121) {
                                                    throw new JSONException("not support type : " + m7303y3(this.f6054Q));
                                                }
                                                int iM7304z37 = b2 == 121 ? m7304z3() : b2 - 73;
                                                this.f6055R = iM7304z37;
                                                if (iM7304z37 < 0) {
                                                    return this.f6060W.getName(-iM7304z37);
                                                }
                                                String str6 = new String(this.f6051N, this.f5918c, iM7304z37, StandardCharsets.US_ASCII);
                                                this.f5918c += this.f6055R;
                                                return (this.f5916a.f5949m & JSONReader.Feature.TrimString.mask) != 0 ? str6.trim() : str6;
                                            }
                                            int iM7304z38 = b2 == -92 ? m7304z3() : b2 + 108;
                                            if (iM7304z38 == 0) {
                                                JSONReader.C3311b c3311b4 = this.f5916a;
                                                if ((c3311b4.f5949m & JSONReader.Feature.UseNativeObject.mask) != 0) {
                                                    return new ArrayList();
                                                }
                                                Supplier<List> supplier = c3311b4.f5953q;
                                                return supplier != null ? supplier.get() : new JSONArray();
                                            }
                                            List arrayList = (this.f5916a.f5949m & JSONReader.Feature.UseNativeObject.mask) != 0 ? new ArrayList(iM7304z38) : new JSONArray(iM7304z38);
                                            while (i11 < iM7304z38) {
                                                if (mo6797Y0()) {
                                                    String strMo6816d3 = mo6816d3();
                                                    if ("..".equals(strMo6816d3)) {
                                                        arrayList.add(arrayList);
                                                    } else {
                                                        arrayList.add(null);
                                                        m6807b(arrayList, i11, JSONPath.m6641B(strMo6816d3));
                                                    }
                                                } else {
                                                    arrayList.add(mo6801Z1());
                                                }
                                                i11++;
                                            }
                                            return arrayList;
                                    }
                            }
                    }
            }
        }
        boolean z9 = (this.f5916a.f5949m & JSONReader.Feature.SupportAutoType.mask) != 0;
        Map map = null;
        while (true) {
            byte[] bArr4 = this.f6051N;
            int i24 = this.f5918c;
            byte b10 = bArr4[i24];
            if (b10 == -91) {
                this.f5918c = i24 + 1;
                return map == null ? (this.f5916a.f5949m & JSONReader.Feature.UseNativeObject.mask) != 0 ? new HashMap() : new JSONObject() : map;
            }
            if (!z9 || i11 != 0 || b10 < 73 || b10 > 126) {
                objMo6801Z1 = (b10 < 73 || b10 > Byte.MAX_VALUE) ? mo6801Z1() : mo6850n2();
            } else {
                if (mo6854o2() == InterfaceC3618u3.f6899a && z9) {
                    InterfaceC3618u3 interfaceC3618u3M6905m2 = this.f5916a.m6905m(mo6833i3());
                    if (interfaceC3618u3M6905m2 == null) {
                        String strMo6751D03 = mo6751D0();
                        InterfaceC3618u3 interfaceC3618u3M6906n2 = this.f5916a.m6906n(strMo6751D03, null);
                        if (interfaceC3618u3M6906n2 == null) {
                            throw new JSONException("auotype not support : " + strMo6751D03 + ", offset " + this.f5918c + "/" + this.f6051N.length);
                        }
                        interfaceC3618u3M6905m2 = interfaceC3618u3M6906n2;
                    }
                    this.f5935t = true;
                    return interfaceC3618u3M6905m2.mo6463K(this, null, null, 0L);
                }
                objMo6801Z1 = mo6874u0();
            }
            if (map == null) {
                map = (this.f5916a.f5949m & JSONReader.Feature.UseNativeObject.mask) != 0 ? new HashMap() : new JSONObject();
            }
            if (mo6797Y0()) {
                String strMo6816d32 = mo6816d3();
                if ("..".equals(strMo6816d32)) {
                    map.put(objMo6801Z1, map);
                } else {
                    m6823g(map, objMo6801Z1, JSONPath.m6641B(strMo6816d32));
                    map.put(objMo6801Z1, null);
                }
            } else {
                byte[] bArr5 = this.f6051N;
                int i25 = this.f5918c;
                byte b11 = bArr5[i25];
                if (b11 >= 73 && b11 <= 126) {
                    objMo6802Z2 = mo6819e3();
                } else if (b11 >= -16 && b11 <= 47) {
                    this.f5918c = i25 + 1;
                    objMo6802Z2 = Integer.valueOf(b11);
                } else if (b11 == -79) {
                    this.f5918c = i25 + 1;
                    objMo6802Z2 = Boolean.TRUE;
                } else if (b11 == -80) {
                    this.f5918c = i25 + 1;
                    objMo6802Z2 = Boolean.FALSE;
                } else {
                    objMo6802Z2 = b11 == -90 ? mo6802Z2() : mo6801Z1();
                }
                map.put(objMo6801Z1, objMo6802Z2);
            }
            i11++;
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
    public Map<String, Object> mo6802Z2() {
        long j9;
        ?? Mo6801Z1;
        int iM7304z3;
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        int i10 = i9 + 1;
        this.f5918c = i10;
        byte b2 = bArr[i9];
        this.f6054Q = b2;
        if (b2 == -81) {
            return null;
        }
        if (b2 < -90) {
            if (b2 == -110) {
                return (Map) mo6840l0(Map.class, 0L, 0L).mo6470e(this, null, null, 0L);
            }
            throw new JSONException("object not support input " + m7303y3(this.f6054Q));
        }
        long j10 = this.f5916a.f5949m & JSONReader.Feature.UseNativeObject.mask;
        byte b10 = InterfaceC3351j.a.f6110j;
        long j11 = 0;
        AbstractMap map = j10 != 0 ? (C3711b0.f7080a != 8 || bArr[i10] == -91) ? new HashMap() : new HashMap(10) : (C3711b0.f7080a != 8 || bArr[i10] == -91) ? new JSONObject() : new JSONObject(10);
        while (true) {
            byte[] bArr2 = this.f6051N;
            int i11 = this.f5918c;
            byte b11 = bArr2[i11];
            this.f6054Q = b11;
            if (b11 == b10) {
                this.f5918c = i11 + 1;
                return map;
            }
            String strMo6850n2 = mo6850n2();
            int i12 = this.f5918c;
            byte[] bArr3 = this.f6051N;
            if (i12 >= bArr3.length || bArr3[i12] != 65427) {
                int i13 = bArr3[i12];
                if (i13 >= 73 && i13 <= 126) {
                    Mo6801Z1 = mo6819e3();
                } else if (i13 < -16 || i13 > 47) {
                    j9 = j11;
                    if (i13 == -79) {
                        this.f5918c = i12 + 1;
                        Mo6801Z1 = Boolean.TRUE;
                    } else if (i13 == -80) {
                        this.f5918c = i12 + 1;
                        Mo6801Z1 = Boolean.FALSE;
                    } else if (i13 == -90) {
                        Mo6801Z1 = mo6802Z2();
                    } else if (i13 == -66) {
                        this.f5918c = i12 + 1;
                        this.f5918c = i12 + 9;
                        Mo6801Z1 = Long.valueOf((bArr3[i12 + 8] & 255) + ((bArr3[i12 + 7] & 255) << 8) + ((bArr3[i12 + 6] & 255) << 16) + ((bArr3[i12 + 5] & 255) << 24) + ((bArr3[i12 + 4] & 255) << 32) + ((bArr3[i12 + 3] & 255) << 40) + ((255 & bArr3[i12 + 2]) << 48) + (bArr3[r7] << 56));
                    } else if (i13 >= -108 && i13 <= -92) {
                        int i14 = i12 + 1;
                        this.f5918c = i14;
                        if (i13 == -92) {
                            iM7304z3 = bArr3[i14];
                            if (iM7304z3 < -16 || iM7304z3 > 47) {
                                iM7304z3 = m7304z3();
                            } else {
                                this.f5918c = i12 + 2;
                            }
                        } else {
                            iM7304z3 = i13 + 108;
                        }
                        if (iM7304z3 == 0) {
                            JSONReader.C3311b c3311b = this.f5916a;
                            if ((c3311b.f5949m & JSONReader.Feature.UseNativeObject.mask) != j9) {
                                Mo6801Z1 = new ArrayList();
                            } else {
                                Supplier<List> supplier = c3311b.f5953q;
                                Mo6801Z1 = supplier != null ? supplier.get() : new JSONArray();
                            }
                        } else {
                            Mo6801Z1 = (this.f5916a.f5949m & JSONReader.Feature.UseNativeObject.mask) != j9 ? new ArrayList(iM7304z3) : new JSONArray(iM7304z3);
                            for (int i15 = 0; i15 < iM7304z3; i15++) {
                                if (mo6797Y0()) {
                                    String strMo6816d3 = mo6816d3();
                                    if ("..".equals(strMo6816d3)) {
                                        Mo6801Z1.add(Mo6801Z1);
                                    } else {
                                        Mo6801Z1.add(null);
                                        m6807b(Mo6801Z1, i15, JSONPath.m6641B(strMo6816d3));
                                    }
                                } else {
                                    byte b12 = this.f6051N[this.f5918c];
                                    Mo6801Z1.add((b12 < 73 || b12 > 126) ? b12 == -90 ? mo6802Z2() : mo6801Z1() : mo6819e3());
                                }
                            }
                        }
                    } else if (i13 >= 48 && i13 <= 63) {
                        this.f5918c = i12 + 2;
                        Mo6801Z1 = Integer.valueOf(((i13 - 56) << 8) + (bArr3[i12 + 1] & 255));
                    } else if (i13 >= 64 && i13 <= 71) {
                        int i16 = i12 + 2;
                        this.f5918c = i16;
                        int i17 = ((i13 - 68) << 16) + ((bArr3[i12 + 1] & 255) << 8);
                        this.f5918c = i12 + 3;
                        Mo6801Z1 = new Integer(i17 + (bArr3[i16] & 255));
                    } else if (i13 == 72) {
                        int i18 = i12 + 1;
                        this.f5918c = i18;
                        int i19 = (bArr3[i12 + 4] & 255) + ((bArr3[i12 + 3] & 255) << 8) + ((bArr3[i12 + 2] & 255) << 16) + (bArr3[i18] << 24);
                        this.f5918c = i12 + 5;
                        Mo6801Z1 = new Integer(i19);
                    } else {
                        Mo6801Z1 = mo6801Z1();
                    }
                    map.put(strMo6850n2, Mo6801Z1);
                } else {
                    this.f5918c = i12 + 1;
                    Mo6801Z1 = Integer.valueOf(i13);
                }
                j9 = j11;
                map.put(strMo6850n2, Mo6801Z1);
            } else {
                String strMo6816d32 = mo6816d3();
                if ("..".equals(strMo6816d32)) {
                    map.put(strMo6850n2, map);
                } else {
                    m6823g(map, strMo6850n2, JSONPath.m6641B(strMo6816d32));
                }
                j9 = j11;
            }
            j11 = j9;
            b10 = InterfaceC3351j.a.f6110j;
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: a2 */
    public List mo6805a2() {
        Object objMo6801Z1;
        Object jSONArray;
        int iMo6859p3 = mo6859p3();
        JSONArray jSONArray2 = new JSONArray(iMo6859p3);
        for (int i9 = 0; i9 < iMo6859p3; i9++) {
            byte[] bArr = this.f6051N;
            int i10 = this.f5918c;
            int i11 = bArr[i10];
            if (i11 >= 73 && i11 <= 126) {
                objMo6801Z1 = mo6819e3();
            } else if (i11 >= -16 && i11 <= 47) {
                this.f5918c = i10 + 1;
                objMo6801Z1 = Integer.valueOf(i11);
            } else if (i11 == -79) {
                this.f5918c = i10 + 1;
                objMo6801Z1 = Boolean.TRUE;
            } else if (i11 == -80) {
                this.f5918c = i10 + 1;
                objMo6801Z1 = Boolean.FALSE;
            } else if (i11 == -90) {
                objMo6801Z1 = mo6802Z2();
            } else if (i11 == -66) {
                this.f5918c = i10 + 1;
                this.f5918c = i10 + 9;
                objMo6801Z1 = Long.valueOf((bArr[i10 + 8] & 255) + ((bArr[i10 + 7] & 255) << 8) + ((bArr[i10 + 6] & 255) << 16) + ((bArr[i10 + 5] & 255) << 24) + ((bArr[i10 + 4] & 255) << 32) + ((bArr[i10 + 3] & 255) << 40) + ((bArr[i10 + 2] & 255) << 48) + (bArr[r7] << 56));
            } else if (i11 >= -108 && i11 <= -92) {
                this.f5918c = i10 + 1;
                int iM7304z3 = i11 == -92 ? m7304z3() : i11 + 108;
                if (iM7304z3 == 0) {
                    JSONReader.C3311b c3311b = this.f5916a;
                    if ((c3311b.f5949m & JSONReader.Feature.UseNativeObject.mask) != 0) {
                        jSONArray = new ArrayList();
                    } else {
                        Supplier<List> supplier = c3311b.f5953q;
                        jSONArray = supplier != null ? supplier.get() : new JSONArray();
                    }
                    objMo6801Z1 = jSONArray;
                } else {
                    List arrayList = (this.f5916a.f5949m & JSONReader.Feature.UseNativeObject.mask) != 0 ? new ArrayList(iM7304z3) : new JSONArray(iM7304z3);
                    for (int i12 = 0; i12 < iM7304z3; i12++) {
                        if (mo6797Y0()) {
                            String strMo6816d3 = mo6816d3();
                            if ("..".equals(strMo6816d3)) {
                                arrayList.add(arrayList);
                            } else {
                                arrayList.add(null);
                                m6807b(arrayList, i12, JSONPath.m6641B(strMo6816d3));
                            }
                        } else {
                            byte b2 = this.f6051N[this.f5918c];
                            arrayList.add((b2 < 73 || b2 > 126) ? b2 == -90 ? mo6802Z2() : mo6801Z1() : mo6819e3());
                        }
                    }
                    objMo6801Z1 = arrayList;
                }
            } else if (i11 >= 48 && i11 <= 63) {
                this.f5918c = i10 + 2;
                objMo6801Z1 = Integer.valueOf(((i11 - 56) << 8) + (bArr[i10 + 1] & 255));
            } else if (i11 >= 64 && i11 <= 71) {
                int i13 = i10 + 2;
                this.f5918c = i13;
                int i14 = ((i11 - 68) << 16) + ((bArr[i10 + 1] & 255) << 8);
                this.f5918c = i10 + 3;
                objMo6801Z1 = new Integer(i14 + (bArr[i13] & 255));
            } else if (i11 == 72) {
                int i15 = i10 + 1;
                this.f5918c = i15;
                int i16 = (bArr[i10 + 4] & 255) + ((bArr[i10 + 3] & 255) << 8) + ((bArr[i10 + 2] & 255) << 16) + (bArr[i15] << 24);
                this.f5918c = i10 + 5;
                objMo6801Z1 = new Integer(i16);
            } else if (i11 == -109) {
                String strMo6816d32 = mo6816d3();
                if ("..".equals(strMo6816d32)) {
                    objMo6801Z1 = jSONArray2;
                } else {
                    m6807b(jSONArray2, i9, JSONPath.m6641B(strMo6816d32));
                }
            } else {
                objMo6801Z1 = mo6801Z1();
            }
            jSONArray2.add(objMo6801Z1);
        }
        return jSONArray2;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: c3 */
    public String mo6813c3() {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        byte[] bArr = this.f6058U;
        if (bArr != null) {
            C3359l.m7336v(this.f6059V, bArr);
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: d3 */
    public String mo6816d3() {
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        if (bArr[i9] != -109) {
            return null;
        }
        this.f5918c = i9 + 1;
        if (mo6800Z0()) {
            return mo6819e3();
        }
        throw new JSONException("reference not support input " + m7303y3(this.f6054Q));
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: e3 */
    public String mo6819e3() {
        Charset charset;
        String str;
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        int i10 = i9 + 1;
        this.f5918c = i10;
        byte b2 = bArr[i9];
        this.f6056S = b2;
        if (b2 == -81) {
            return null;
        }
        this.f6057T = i10;
        if (b2 >= 73 && b2 <= 121) {
            if (b2 == 121) {
                byte b10 = bArr[i10];
                if (b10 >= -16 && b10 <= 47) {
                    this.f5918c = i9 + 2;
                    this.f6055R = b10;
                } else if (b10 < 48 || b10 > 63) {
                    this.f6055R = m7304z3();
                } else {
                    int i11 = (b10 - InterfaceC3351j.a.f6101e0) << 8;
                    this.f5918c = i9 + 3;
                    this.f6055R = i11 + (bArr[i9 + 2] & 255);
                }
                this.f6057T = this.f5918c;
            } else {
                this.f6055R = b2 - 73;
            }
            charset = StandardCharsets.US_ASCII;
        } else if (b2 == 122) {
            byte b11 = bArr[i10];
            if (b11 >= -16 && b11 <= 47) {
                this.f5918c = i9 + 2;
                this.f6055R = b11;
            } else if (b11 < 48 || b11 > 63) {
                this.f6055R = m7304z3();
            } else {
                int i12 = (b11 - InterfaceC3351j.a.f6101e0) << 8;
                this.f5918c = i9 + 3;
                this.f6055R = i12 + (bArr[i9 + 2] & 255);
            }
            this.f6057T = this.f5918c;
            charset = StandardCharsets.UTF_8;
        } else if (b2 == 123) {
            this.f6055R = m7304z3();
            this.f6057T = this.f5918c;
            charset = StandardCharsets.UTF_16;
        } else if (b2 == 124) {
            byte b12 = bArr[i10];
            if (b12 >= -16 && b12 <= 47) {
                this.f5918c = i9 + 2;
                this.f6055R = b12;
            } else if (b12 < 48 || b12 > 63) {
                this.f6055R = m7304z3();
            } else {
                int i13 = (b12 - InterfaceC3351j.a.f6101e0) << 8;
                this.f5918c = i9 + 3;
                this.f6055R = i13 + (bArr[i9 + 2] & 255);
            }
            this.f6057T = this.f5918c;
            if (this.f6055R == 0) {
                return "";
            }
            charset = StandardCharsets.UTF_16LE;
        } else if (b2 == 125) {
            this.f6055R = m7304z3();
            this.f6057T = this.f5918c;
            charset = StandardCharsets.UTF_16BE;
        } else {
            if (b2 != 126) {
                if (b2 >= -16 && b2 <= 47) {
                    return Byte.toString(b2);
                }
                if (b2 >= 48 && b2 <= 63) {
                    int i14 = (b2 - InterfaceC3351j.a.f6101e0) << 8;
                    this.f5918c = i9 + 2;
                    return Integer.toString(i14 + (bArr[i10] & 255));
                }
                if (b2 >= 64 && b2 <= 71) {
                    int i15 = (b2 + InterfaceC3351j.a.f6072G) << 16;
                    int i16 = i9 + 2;
                    this.f5918c = i16;
                    int i17 = i15 + ((bArr[i10] & 255) << 8);
                    this.f5918c = i9 + 3;
                    return Integer.toString(i17 + (bArr[i16] & 255));
                }
                if (b2 >= -40 && b2 <= -17) {
                    return Integer.toString(b2 + 32);
                }
                if (b2 >= -56 && b2 <= -41) {
                    int i18 = (b2 + InterfaceC3351j.a.f6099d0) << 8;
                    this.f5918c = i9 + 2;
                    return Integer.toString(i18 + (bArr[i10] & 255));
                }
                if (b2 >= -64 && b2 <= -57) {
                    int i19 = i9 + 2;
                    this.f5918c = i19;
                    int i20 = ((b2 + 60) << 16) + ((bArr[i10] & 255) << 8);
                    this.f5918c = i9 + 3;
                    return Integer.toString(i20 + (bArr[i19] & 255));
                }
                if (b2 == -110) {
                    Object objMo6801Z1 = mo6801Z1();
                    if (objMo6801Z1 == null) {
                        return null;
                    }
                    return objMo6801Z1.toString();
                }
                if (b2 == -81) {
                    return null;
                }
                if (b2 != 72) {
                    if (b2 != -66) {
                        if (b2 != -65) {
                            switch (b2) {
                                case -85:
                                    break;
                                case -84:
                                    long j9 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
                                    this.f5918c = i9 + 5;
                                    return Long.toString(j9 * 1000);
                                case -83:
                                    long j10 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
                                    this.f5918c = i9 + 5;
                                    return Long.toString(j10 * 60000);
                                default:
                                    switch (b2) {
                                        case -78:
                                            return "0.0";
                                        case -77:
                                            return "1.0";
                                        case -76:
                                            return Double.toString(mo6890z2());
                                        case -75:
                                            long j11 = (bArr[i9 + 8] & 255) + ((bArr[i9 + 7] & 255) << 8) + ((bArr[i9 + 6] & 255) << 16) + ((bArr[i9 + 5] & 255) << 24) + ((bArr[i9 + 4] & 255) << 32) + ((bArr[i9 + 3] & 255) << 40) + ((bArr[i9 + 2] & 255) << 48) + (bArr[i10] << 56);
                                            this.f5918c = i9 + 9;
                                            return Double.toString(Double.longBitsToDouble(j11));
                                        case -74:
                                            return Float.toString(mo6885x2());
                                        case -73:
                                            int i21 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
                                            this.f5918c = i9 + 5;
                                            return Float.toString(Float.intBitsToFloat(i21));
                                        case -72:
                                        case -70:
                                            return Long.toString(mo6890z2());
                                        case -71:
                                            int iMo6885x2 = mo6885x2();
                                            BigInteger bigIntegerMo6825g2 = mo6825g2();
                                            return (iMo6885x2 == 0 ? new BigDecimal(bigIntegerMo6825g2) : new BigDecimal(bigIntegerMo6825g2, iMo6885x2)).toString();
                                        case -69:
                                            int iMo6885x22 = mo6885x2();
                                            byte[] bArr2 = new byte[iMo6885x22];
                                            System.arraycopy(this.f6051N, this.f5918c, bArr2, 0, iMo6885x22);
                                            this.f5918c += iMo6885x22;
                                            return new BigInteger(bArr2).toString();
                                        default:
                                            throw new JSONException("readString not support type " + C3347i.m7273M(this.f6056S) + ", offset " + this.f5918c + "/" + this.f6051N.length);
                                    }
                            }
                        }
                    }
                    long j12 = (bArr[i9 + 8] & 255) + ((bArr[i9 + 7] & 255) << 8) + ((bArr[i9 + 6] & 255) << 16) + ((bArr[i9 + 5] & 255) << 24) + ((bArr[i9 + 4] & 255) << 32) + ((bArr[i9 + 3] & 255) << 40) + ((bArr[i9 + 2] & 255) << 48) + (bArr[i10] << 56);
                    this.f5918c = i9 + 9;
                    return Long.toString(j12);
                }
                long j13 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
                this.f5918c = i9 + 5;
                return Long.toString(j13);
            }
            this.f6055R = m7304z3();
            this.f6057T = this.f5918c;
            if (f6050Y == null) {
                f6050Y = Charset.forName("GB18030");
            }
            charset = f6050Y;
        }
        int i22 = this.f6055R;
        if (i22 < 0) {
            return this.f6060W.getName(-i22);
        }
        char[] cArrM7317c = (C3711b0.f7080a == 8 && this.f6056S == 122 && i22 < 8192) ? C3359l.m7317c(System.identityHashCode(Thread.currentThread()) & 3) : null;
        if (cArrM7317c != null) {
            str = new String(cArrM7317c, 0, C3755z.m7975c(this.f6051N, this.f5918c, this.f6055R, cArrM7317c));
            C3359l.m7337w(this.f6059V, cArrM7317c);
        } else {
            str = new String(this.f6051N, this.f5918c, this.f6055R, charset);
        }
        this.f5918c += this.f6055R;
        return (this.f5916a.f5949m & JSONReader.Feature.TrimString.mask) != 0 ? str.trim() : str;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: f2 */
    public BigDecimal mo6821f2() {
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        int i10 = i9 + 1;
        this.f5918c = i10;
        byte b2 = bArr[i9];
        if (b2 != 72) {
            if (b2 == 124) {
                int iMo6885x2 = mo6885x2();
                String str = new String(this.f6051N, this.f5918c, iMo6885x2, StandardCharsets.UTF_16LE);
                this.f5918c += iMo6885x2;
                return new BigDecimal(str);
            }
            if (b2 == 121) {
                int iMo6885x22 = mo6885x2();
                String str2 = new String(this.f6051N, this.f5918c, iMo6885x22, StandardCharsets.US_ASCII);
                this.f5918c += iMo6885x22;
                return new BigDecimal(str2);
            }
            if (b2 == 122) {
                int iMo6885x23 = mo6885x2();
                String str3 = new String(this.f6051N, this.f5918c, iMo6885x23, StandardCharsets.UTF_8);
                this.f5918c += iMo6885x23;
                return new BigDecimal(str3);
            }
            switch (b2) {
                case -81:
                    return null;
                case -80:
                case -78:
                    return BigDecimal.ZERO;
                case -79:
                case -77:
                    return BigDecimal.ONE;
                case -76:
                    return BigDecimal.valueOf(mo6890z2());
                case -75:
                    long j9 = (bArr[i9 + 8] & 255) + ((bArr[i9 + 7] & 255) << 8) + ((bArr[i9 + 6] & 255) << 16) + ((bArr[i9 + 5] & 255) << 24) + ((bArr[i9 + 4] & 255) << 32) + ((bArr[i9 + 3] & 255) << 40) + ((bArr[i9 + 2] & 255) << 48) + (bArr[i10] << 56);
                    this.f5918c = i9 + 9;
                    return BigDecimal.valueOf((long) Double.longBitsToDouble(j9));
                case -74:
                    return BigDecimal.valueOf(mo6885x2());
                case -73:
                    int i11 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
                    this.f5918c = i9 + 5;
                    return BigDecimal.valueOf((long) Float.intBitsToFloat(i11));
                case -72:
                    return BigDecimal.valueOf(mo6890z2());
                case -71:
                    int iMo6885x24 = mo6885x2();
                    byte[] bArr2 = this.f6051N;
                    int i12 = this.f5918c;
                    if (bArr2[i12] == -70) {
                        this.f5918c = i12 + 1;
                        return BigDecimal.valueOf(mo6890z2(), iMo6885x24);
                    }
                    BigInteger bigIntegerMo6825g2 = mo6825g2();
                    return iMo6885x24 == 0 ? new BigDecimal(bigIntegerMo6825g2) : new BigDecimal(bigIntegerMo6825g2, iMo6885x24);
                default:
                    switch (b2) {
                        case -69:
                            return new BigDecimal(mo6825g2());
                        case -68:
                            int i13 = (bArr[i9 + 2] & 255) + (bArr[i10] << 8);
                            this.f5918c = i9 + 3;
                            return BigDecimal.valueOf(i13);
                        case -67:
                            this.f5918c = i9 + 2;
                            return BigDecimal.valueOf(bArr[i10]);
                        case -66:
                            long j10 = (bArr[i9 + 8] & 255) + ((bArr[i9 + 7] & 255) << 8) + ((bArr[i9 + 6] & 255) << 16) + ((bArr[i9 + 5] & 255) << 24) + ((bArr[i9 + 4] & 255) << 32) + ((bArr[i9 + 3] & 255) << 40) + ((bArr[i9 + 2] & 255) << 48) + (bArr[i10] << 56);
                            this.f5918c = i9 + 9;
                            return BigDecimal.valueOf(j10);
                        case -65:
                            break;
                        default:
                            if (b2 >= -16 && b2 <= 47) {
                                return BigDecimal.valueOf(b2);
                            }
                            if (b2 >= 48 && b2 <= 63) {
                                int i14 = (b2 - InterfaceC3351j.a.f6101e0) << 8;
                                this.f5918c = i9 + 2;
                                return BigDecimal.valueOf(i14 + (bArr[i10] & 255));
                            }
                            if (b2 >= 64 && b2 <= 71) {
                                int i15 = (b2 + InterfaceC3351j.a.f6072G) << 16;
                                this.f5918c = i9 + 2;
                                int i16 = i15 + ((bArr[i10] & 255) << 8);
                                this.f5918c = i9 + 3;
                                return BigDecimal.valueOf(i16 + (bArr[r5] & 255));
                            }
                            if (b2 >= -40 && b2 <= -17) {
                                return BigDecimal.valueOf(b2 + 32);
                            }
                            if (b2 >= -56 && b2 <= -41) {
                                int i17 = (b2 + InterfaceC3351j.a.f6099d0) << 8;
                                this.f5918c = i9 + 2;
                                return BigDecimal.valueOf(i17 + (bArr[i10] & 255));
                            }
                            if (b2 >= -64 && b2 <= -57) {
                                this.f5918c = i9 + 2;
                                int i18 = ((b2 + 60) << 16) + ((bArr[i10] & 255) << 8);
                                this.f5918c = i9 + 3;
                                return BigDecimal.valueOf(i18 + (bArr[r5] & 255));
                            }
                            if (b2 < 73 || b2 > 120) {
                                throw new JSONException("not support type :" + C3347i.m7273M(b2));
                            }
                            int i19 = b2 - 73;
                            String str4 = new String(bArr, i10, i19, StandardCharsets.ISO_8859_1);
                            this.f5918c += i19;
                            return new BigDecimal(str4);
                    }
            }
        }
        int i20 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
        this.f5918c = i9 + 5;
        return BigDecimal.valueOf(i20);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: g1 */
    public final void mo6824g1() {
        this.f5918c++;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: g2 */
    public BigInteger mo6825g2() {
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        int i10 = i9 + 1;
        this.f5918c = i10;
        byte b2 = bArr[i9];
        if (b2 != -111) {
            if (b2 != 72) {
                if (b2 == 124) {
                    int iMo6885x2 = mo6885x2();
                    String str = new String(this.f6051N, this.f5918c, iMo6885x2, StandardCharsets.UTF_16LE);
                    this.f5918c += iMo6885x2;
                    return str.indexOf(46) == -1 ? new BigInteger(str) : new BigDecimal(str).toBigInteger();
                }
                if (b2 == 121) {
                    int iMo6885x22 = mo6885x2();
                    String str2 = new String(this.f6051N, this.f5918c, iMo6885x22, StandardCharsets.US_ASCII);
                    this.f5918c += iMo6885x22;
                    return str2.indexOf(46) == -1 ? new BigInteger(str2) : new BigDecimal(str2).toBigInteger();
                }
                if (b2 == 122) {
                    int iMo6885x23 = mo6885x2();
                    String str3 = new String(this.f6051N, this.f5918c, iMo6885x23, StandardCharsets.UTF_8);
                    this.f5918c += iMo6885x23;
                    return str3.indexOf(46) == -1 ? new BigInteger(str3) : new BigDecimal(str3).toBigInteger();
                }
                switch (b2) {
                    case -81:
                        return null;
                    case -80:
                    case -78:
                        return BigInteger.ZERO;
                    case -79:
                    case -77:
                        return BigInteger.ONE;
                    case -76:
                        return BigInteger.valueOf(mo6890z2());
                    case -75:
                        long j9 = (bArr[i9 + 8] & 255) + ((bArr[i9 + 7] & 255) << 8) + ((bArr[i9 + 6] & 255) << 16) + ((bArr[i9 + 5] & 255) << 24) + ((bArr[i9 + 4] & 255) << 32) + ((bArr[i9 + 3] & 255) << 40) + ((bArr[i9 + 2] & 255) << 48) + (bArr[i10] << 56);
                        this.f5918c = i9 + 9;
                        return BigInteger.valueOf((long) Double.longBitsToDouble(j9));
                    case -74:
                        return BigInteger.valueOf(mo6885x2());
                    case -73:
                        int i11 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
                        this.f5918c = i9 + 5;
                        return BigInteger.valueOf((long) Float.intBitsToFloat(i11));
                    default:
                        switch (b2) {
                            case -71:
                                int iMo6885x24 = mo6885x2();
                                BigInteger bigIntegerMo6825g2 = mo6825g2();
                                return (iMo6885x24 == 0 ? new BigDecimal(bigIntegerMo6825g2) : new BigDecimal(bigIntegerMo6825g2, iMo6885x24)).toBigInteger();
                            case -70:
                                return BigInteger.valueOf(mo6890z2());
                            case -69:
                                break;
                            case -68:
                                int i12 = (bArr[i9 + 2] & 255) + (bArr[i10] << 8);
                                this.f5918c = i9 + 3;
                                return BigInteger.valueOf(i12);
                            case -67:
                                this.f5918c = i9 + 2;
                                return BigInteger.valueOf(bArr[i10]);
                            case -66:
                                long j10 = (bArr[i9 + 8] & 255) + ((bArr[i9 + 7] & 255) << 8) + ((bArr[i9 + 6] & 255) << 16) + ((bArr[i9 + 5] & 255) << 24) + ((bArr[i9 + 4] & 255) << 32) + ((bArr[i9 + 3] & 255) << 40) + ((bArr[i9 + 2] & 255) << 48) + (bArr[i10] << 56);
                                this.f5918c = i9 + 9;
                                return BigInteger.valueOf(j10);
                            case -65:
                                break;
                            default:
                                if (b2 >= -16 && b2 <= 47) {
                                    return BigInteger.valueOf(b2);
                                }
                                if (b2 >= 48 && b2 <= 63) {
                                    int i13 = (b2 - InterfaceC3351j.a.f6101e0) << 8;
                                    this.f5918c = i9 + 2;
                                    return BigInteger.valueOf(i13 + (bArr[i10] & 255));
                                }
                                if (b2 >= 64 && b2 <= 71) {
                                    int i14 = (b2 + InterfaceC3351j.a.f6072G) << 16;
                                    this.f5918c = i9 + 2;
                                    int i15 = i14 + ((bArr[i10] & 255) << 8);
                                    this.f5918c = i9 + 3;
                                    return BigInteger.valueOf(i15 + (bArr[r5] & 255));
                                }
                                if (b2 >= -40 && b2 <= -17) {
                                    return BigInteger.valueOf(b2 + 32);
                                }
                                if (b2 >= -56 && b2 <= -41) {
                                    int i16 = (b2 + InterfaceC3351j.a.f6099d0) << 8;
                                    this.f5918c = i9 + 2;
                                    return BigInteger.valueOf(i16 + (bArr[i10] & 255));
                                }
                                if (b2 >= -64 && b2 <= -57) {
                                    this.f5918c = i9 + 2;
                                    int i17 = ((b2 + 60) << 16) + ((bArr[i10] & 255) << 8);
                                    this.f5918c = i9 + 3;
                                    return BigInteger.valueOf(i17 + (bArr[r5] & 255));
                                }
                                if (b2 < 73 || b2 > 120) {
                                    throw new JSONException("not support type :" + C3347i.m7273M(b2));
                                }
                                int i18 = b2 - 73;
                                String str4 = new String(bArr, i10, i18, StandardCharsets.ISO_8859_1);
                                this.f5918c += i18;
                                return new BigInteger(str4);
                        }
                }
            }
            int i19 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
            this.f5918c = i9 + 5;
            return BigInteger.valueOf(i19);
        }
        int iMo6885x25 = mo6885x2();
        byte[] bArr2 = new byte[iMo6885x25];
        System.arraycopy(this.f6051N, this.f5918c, bArr2, 0, iMo6885x25);
        this.f5918c += iMo6885x25;
        return new BigInteger(bArr2);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x027c  */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: g3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo6826g3() {
        long jMo7346e;
        long j9;
        long j10;
        int iMo6885x2;
        int iMo6885x22;
        long jM7964a;
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        byte b2 = bArr[i9];
        this.f6056S = b2;
        if (b2 >= -16 && b2 <= 72) {
            if (b2 >= -16 && b2 <= 47) {
                this.f5918c = i9 + 1;
                iMo6885x22 = b2;
            } else {
                if (b2 >= 48 && b2 <= 63) {
                    int i10 = i9 + 1;
                    int i11 = (b2 - InterfaceC3351j.a.f6101e0) << 8;
                    this.f5918c = i9 + 2;
                    return i11 + (bArr[i10] & 255);
                }
                iMo6885x22 = mo6885x2();
            }
            if (iMo6885x22 < 0) {
                this.f6055R = this.f6056S;
                jM7964a = this.f6060W.mo7346e(-iMo6885x22);
            } else {
                long[] jArr = this.f6061X;
                int i12 = iMo6885x22 * 2;
                long j11 = jArr[i12];
                if (j11 == 0) {
                    long j12 = jArr[i12 + 1];
                    int i13 = (int) j12;
                    this.f6056S = (byte) i13;
                    this.f6055R = i13 >> 8;
                    this.f6057T = (int) (j12 >> 32);
                    jM7964a = C3753x.m7964a(mo6751D0());
                } else {
                    jM7964a = j11;
                }
            }
            if (jM7964a != -1) {
                return jM7964a;
            }
            throw new JSONException("type ref not found : " + iMo6885x22);
        }
        int i14 = i9 + 1;
        this.f5918c = i14;
        this.f6057T = i14;
        if (b2 >= 73 && b2 <= 120) {
            this.f6055R = b2 - 73;
        } else {
            if (b2 != 121 && b2 != 122 && b2 != 123 && b2 != 124 && b2 != 125) {
                throw new JSONException("string value not support input " + C3347i.m7273M(this.f6054Q) + " offset " + this.f5918c + "/" + this.f6051N.length);
            }
            this.f6055R = m7304z3();
            this.f6057T = this.f5918c;
        }
        int i15 = this.f6055R;
        if (i15 < 0) {
            jMo7346e = this.f6060W.mo7346e(-i15);
        } else {
            byte b10 = this.f6056S;
            long j13 = -3750763034362895579L;
            if (b10 == 122) {
                int i16 = this.f5918c + i15;
                while (true) {
                    int i17 = this.f5918c;
                    if (i17 < i16) {
                        byte[] bArr2 = this.f6051N;
                        byte b11 = bArr2[i17];
                        if (b11 >= 0) {
                            this.f5918c = i17 + 1;
                        } else {
                            switch ((b11 & 255) >> 4) {
                                case 12:
                                case 13:
                                    byte b12 = bArr2[i17 + 1];
                                    if ((b12 & InterfaceC3351j.a.f6080O) != 128) {
                                        throw new JSONException("malformed input around byte " + this.f5918c);
                                    }
                                    b11 = (char) ((b12 & InterfaceC3351j.a.f6103f0) | ((b11 & 31) << 6));
                                    this.f5918c = i17 + 2;
                                    break;
                                case 14:
                                    byte b13 = bArr2[i17 + 1];
                                    byte b14 = bArr2[i17 + 2];
                                    if ((b13 & InterfaceC3351j.a.f6080O) != 128 || (b14 & InterfaceC3351j.a.f6080O) != 128) {
                                        break;
                                    } else {
                                        b11 = (char) ((b14 & InterfaceC3351j.a.f6103f0) | ((b11 & 15) << 12) | ((b13 & InterfaceC3351j.a.f6103f0) << 6));
                                        this.f5918c = i17 + 3;
                                        break;
                                    }
                                default:
                                    throw new JSONException("malformed input around byte " + this.f5918c);
                            }
                        }
                        j13 = (j13 ^ b11) * 1099511628211L;
                    } else {
                        jMo7346e = j13;
                    }
                }
                throw new JSONException("malformed input around byte " + this.f5918c);
            }
            int i18 = 0;
            if (b10 == 123 || b10 == 125) {
                jMo7346e = -3750763034362895579L;
                while (i18 < this.f6055R) {
                    byte[] bArr3 = this.f6051N;
                    int i19 = this.f5918c;
                    jMo7346e = (jMo7346e ^ ((char) ((bArr3[(i19 + i18) + 1] & 255) | ((bArr3[i19 + i18] & 255) << 8)))) * 1099511628211L;
                    i18 += 2;
                }
            } else if (b10 == 124) {
                jMo7346e = -3750763034362895579L;
                while (i18 < this.f6055R) {
                    byte b15 = this.f6051N[this.f5918c + i18];
                    jMo7346e = (jMo7346e ^ ((char) (((r3[(r4 + i18) + 1] & 255) << 8) | (b15 & 255)))) * 1099511628211L;
                    i18 += 2;
                }
            } else if (!C3359l.f6161f || i15 > 8) {
                jMo7346e = 0;
                if (jMo7346e == 0) {
                    jMo7346e = -3750763034362895579L;
                    while (i18 < this.f6055R) {
                        byte[] bArr4 = this.f6051N;
                        this.f5918c = this.f5918c + 1;
                        jMo7346e = (jMo7346e ^ bArr4[r4]) * 1099511628211L;
                        i18++;
                    }
                }
            } else {
                int i20 = this.f5918c;
                long j14 = 0;
                for (int i21 = 0; i21 < this.f6055R; i21++) {
                    byte[] bArr5 = this.f6051N;
                    int i22 = this.f5918c;
                    byte b16 = bArr5[i22];
                    if (b16 < 0 || (b16 == 0 && bArr5[i20] == 0)) {
                        this.f5918c = i20;
                        jMo7346e = 0;
                        if (jMo7346e == 0) {
                        }
                    } else {
                        switch (i21) {
                            case 0:
                                j14 = b16;
                                continue;
                                this.f5918c = i22 + 1;
                            case 1:
                                j9 = b16 << 8;
                                j10 = 255;
                                break;
                            case 2:
                                j9 = b16 << InterfaceC3351j.a.f6093a0;
                                j10 = 65535;
                                break;
                            case 3:
                                j9 = b16 << 24;
                                j10 = 16777215;
                                break;
                            case 4:
                                j9 = b16 << 32;
                                j10 = 4294967295L;
                                break;
                            case 5:
                                j9 = b16 << 40;
                                j10 = 1099511627775L;
                                break;
                            case 6:
                                j9 = b16 << 48;
                                j10 = 281474976710655L;
                                break;
                            case 7:
                                j9 = b16 << 56;
                                j10 = 72057594037927935L;
                                break;
                            default:
                                continue;
                                this.f5918c = i22 + 1;
                        }
                        j14 = j9 + (j14 & j10);
                        this.f5918c = i22 + 1;
                    }
                }
                jMo7346e = j14;
                if (jMo7346e == 0) {
                }
            }
        }
        byte[] bArr6 = this.f6051N;
        int i23 = this.f5918c;
        byte b17 = bArr6[i23];
        this.f6054Q = b17;
        if (b17 < -16 || b17 > 47) {
            iMo6885x2 = mo6885x2();
        } else {
            this.f5918c = i23 + 1;
            iMo6885x2 = b17;
        }
        int i24 = iMo6885x2 * 2;
        int i25 = i24 + 2;
        long[] jArr2 = this.f6061X;
        if (jArr2.length < i25) {
            this.f6061X = Arrays.copyOf(jArr2, jArr2.length + 16);
        }
        this.f6061X[i24 + 1] = (this.f6057T << 32) + (this.f6055R << 8) + this.f6056S;
        return jMo7346e;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: h1 */
    public final boolean mo6828h1() {
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        if (bArr[i9] != 73) {
            return false;
        }
        this.f5918c = i9 + 1;
        return true;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: h2 */
    public byte[] mo6829h2() {
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        this.f5918c = i9 + 1;
        byte b2 = bArr[i9];
        if (b2 != -111) {
            throw new JSONException("not support input : " + C3347i.m7273M(b2));
        }
        int iM7304z3 = m7304z3();
        byte[] bArr2 = new byte[iM7304z3];
        System.arraycopy(this.f6051N, this.f5918c, bArr2, 0, iM7304z3);
        this.f5918c += iM7304z3;
        return bArr2;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: h3 */
    public UUID mo6830h3() {
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        int i10 = i9 + 1;
        this.f5918c = i10;
        byte b2 = bArr[i9];
        if (b2 == -111) {
            int iM7304z3 = m7304z3();
            if (iM7304z3 != 16) {
                throw new JSONException("uuid not support " + iM7304z3);
            }
            byte[] bArr2 = this.f6051N;
            int i11 = this.f5918c;
            long j9 = (bArr2[i11 + 7] & 255) + ((bArr2[i11 + 6] & 255) << 8) + ((bArr2[i11 + 5] & 255) << 16) + ((bArr2[i11 + 4] & 255) << 24) + ((bArr2[i11 + 3] & 255) << 32) + ((bArr2[i11 + 2] & 255) << 40) + ((bArr2[i11 + 1] & 255) << 48) + (bArr2[i11] << 56);
            this.f5918c = i11 + 8;
            long j10 = (bArr2[i11 + 15] & 255) + ((bArr2[i11 + 14] & 255) << 8) + ((bArr2[i11 + 13] & 255) << 16) + ((bArr2[i11 + 12] & 255) << 24) + ((bArr2[i11 + 11] & 255) << 32) + ((bArr2[i11 + 10] & 255) << 40) + ((bArr2[i11 + 9] & 255) << 48) + (bArr2[r9] << 56);
            this.f5918c = i11 + 16;
            return new UUID(j9, j10);
        }
        if (b2 == -81) {
            return null;
        }
        if (b2 == 105) {
            long jM7956b = C3747t0.m7956b(bArr, i10);
            long jM7956b2 = C3747t0.m7956b(this.f6051N, this.f5918c + 4);
            long jM7956b3 = C3747t0.m7956b(this.f6051N, this.f5918c + 8);
            long jM7956b4 = C3747t0.m7956b(this.f6051N, this.f5918c + 12);
            long jM7956b5 = C3747t0.m7956b(this.f6051N, this.f5918c + 16);
            long jM7956b6 = C3747t0.m7956b(this.f6051N, this.f5918c + 20);
            long jM7956b7 = C3747t0.m7956b(this.f6051N, this.f5918c + 24);
            long jM7956b8 = C3747t0.m7956b(this.f6051N, this.f5918c + 28);
            if ((jM7956b | jM7956b2 | jM7956b3 | jM7956b4 | jM7956b5 | jM7956b6 | jM7956b7 | jM7956b8) >= 0) {
                this.f5918c += 32;
                return new UUID((jM7956b << 48) | (jM7956b2 << 32) | (jM7956b3 << 16) | jM7956b4, jM7956b8 | (jM7956b5 << 48) | (jM7956b6 << 32) | (jM7956b7 << 16));
            }
            throw new JSONException("Invalid UUID string:  " + new String(this.f6051N, this.f5918c, 32, StandardCharsets.US_ASCII));
        }
        if (b2 == 109) {
            byte b10 = bArr[i9 + 9];
            byte b11 = bArr[i9 + 14];
            byte b12 = bArr[i9 + 19];
            byte b13 = bArr[i9 + 24];
            if (b10 == 45 && b11 == 45 && b12 == 45 && b13 == 45) {
                long jM7956b9 = C3747t0.m7956b(bArr, i10);
                long jM7956b10 = C3747t0.m7956b(this.f6051N, this.f5918c + 4);
                long jM7956b11 = C3747t0.m7956b(this.f6051N, this.f5918c + 9);
                long jM7956b12 = C3747t0.m7956b(this.f6051N, this.f5918c + 14);
                long jM7956b13 = C3747t0.m7956b(this.f6051N, this.f5918c + 19);
                long jM7956b14 = C3747t0.m7956b(this.f6051N, this.f5918c + 24);
                long jM7956b15 = C3747t0.m7956b(this.f6051N, this.f5918c + 28);
                long jM7956b16 = C3747t0.m7956b(this.f6051N, this.f5918c + 32);
                if ((jM7956b9 | jM7956b10 | jM7956b11 | jM7956b12 | jM7956b13 | jM7956b14 | jM7956b15 | jM7956b16) >= 0) {
                    this.f5918c += 36;
                    return new UUID((jM7956b9 << 48) | (jM7956b10 << 32) | (jM7956b11 << 16) | jM7956b12, jM7956b16 | (jM7956b13 << 48) | (jM7956b14 << 32) | (jM7956b15 << 16));
                }
            }
            throw new JSONException("Invalid UUID string:  " + new String(this.f6051N, this.f5918c, 36, StandardCharsets.US_ASCII));
        }
        if (b2 != 121 && b2 != 122) {
            throw new JSONException("type not support : " + C3347i.m7273M(b2));
        }
        int iM7304z32 = m7304z3();
        if (iM7304z32 == 32) {
            long jM7956b17 = C3747t0.m7956b(this.f6051N, this.f5918c);
            long jM7956b18 = C3747t0.m7956b(this.f6051N, this.f5918c + 4);
            long jM7956b19 = C3747t0.m7956b(this.f6051N, this.f5918c + 8);
            long jM7956b20 = C3747t0.m7956b(this.f6051N, this.f5918c + 12);
            long jM7956b21 = C3747t0.m7956b(this.f6051N, this.f5918c + 16);
            long jM7956b22 = C3747t0.m7956b(this.f6051N, this.f5918c + 20);
            long jM7956b23 = C3747t0.m7956b(this.f6051N, this.f5918c + 24);
            long jM7956b24 = C3747t0.m7956b(this.f6051N, this.f5918c + 28);
            if ((jM7956b17 | jM7956b18 | jM7956b19 | jM7956b20 | jM7956b21 | jM7956b22 | jM7956b23 | jM7956b24) >= 0) {
                this.f5918c += 32;
                return new UUID((jM7956b18 << 32) | (jM7956b17 << 48) | (jM7956b19 << 16) | jM7956b20, jM7956b24 | (jM7956b21 << 48) | (jM7956b22 << 32) | (jM7956b23 << 16));
            }
        } else if (iM7304z32 == 36) {
            byte[] bArr3 = this.f6051N;
            int i12 = this.f5918c;
            byte b14 = bArr3[i12 + 8];
            byte b15 = bArr3[i12 + 13];
            byte b16 = bArr3[i12 + 18];
            byte b17 = bArr3[i12 + 23];
            if (b14 == 45 && b15 == 45 && b16 == 45 && b17 == 45) {
                long jM7956b25 = C3747t0.m7956b(bArr3, i12);
                long jM7956b26 = C3747t0.m7956b(this.f6051N, this.f5918c + 4);
                long jM7956b27 = C3747t0.m7956b(this.f6051N, this.f5918c + 9);
                long jM7956b28 = C3747t0.m7956b(this.f6051N, this.f5918c + 14);
                long jM7956b29 = C3747t0.m7956b(this.f6051N, this.f5918c + 19);
                long jM7956b30 = C3747t0.m7956b(this.f6051N, this.f5918c + 24);
                long jM7956b31 = C3747t0.m7956b(this.f6051N, this.f5918c + 28);
                long jM7956b32 = C3747t0.m7956b(this.f6051N, this.f5918c + 32);
                if ((jM7956b25 | jM7956b26 | jM7956b27 | jM7956b28 | jM7956b29 | jM7956b30 | jM7956b31 | jM7956b32) >= 0) {
                    this.f5918c += 36;
                    return new UUID((jM7956b25 << 48) | (jM7956b26 << 32) | (jM7956b27 << 16) | jM7956b28, (jM7956b29 << 48) | (jM7956b30 << 32) | (jM7956b31 << 16) | jM7956b32);
                }
            }
        }
        String str = new String(this.f6051N, this.f5918c, iM7304z32, StandardCharsets.UTF_8);
        this.f5918c += iM7304z32;
        throw new JSONException("Invalid UUID string:  " + str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00fc, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("malformed input around byte " + r36.f5918c);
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
    public long mo6833i3() {
        long j9;
        long j10;
        long j11;
        long j12;
        long j13;
        long j14;
        long j15;
        long j16;
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        byte b2 = bArr[i9];
        this.f6056S = b2;
        int i10 = i9 + 1;
        this.f5918c = i10;
        this.f6057T = i10;
        if (b2 >= 73 && b2 <= 120) {
            this.f6055R = b2 + InterfaceC3351j.a.f6064B;
        } else {
            if (b2 != 121 && b2 != 122 && b2 != 123 && b2 != 124 && b2 != 125) {
                throw new JSONException("string value not support input " + C3347i.m7273M(this.f6054Q) + " offset " + this.f5918c + "/" + this.f6051N.length);
            }
            this.f6055R = m7304z3();
            this.f6057T = this.f5918c;
        }
        int i11 = this.f6055R;
        if (i11 < 0) {
            return this.f6060W.mo7346e(-i11);
        }
        byte b10 = this.f6056S;
        if (b10 != 122) {
            if (b10 == 123) {
                byte[] bArr2 = this.f6051N;
                int i12 = this.f5918c;
                byte b11 = bArr2[i12];
                if (b11 != -2 || bArr2[i12 + 1] != -1) {
                    if (b11 == -1 && bArr2[i12 + 1] == -2) {
                        long j17 = -3750763034362895579L;
                        for (int i13 = 2; i13 < this.f6055R; i13 += 2) {
                            byte b12 = this.f6051N[this.f5918c + i13];
                            j17 = (j17 ^ ((char) (((r2[(r3 + i13) + 1] & 255) << 8) | (b12 & 255)))) * 1099511628211L;
                        }
                        return j17;
                    }
                    long j18 = -3750763034362895579L;
                    for (int i14 = 0; i14 < this.f6055R; i14 += 2) {
                        byte b13 = this.f6051N[this.f5918c + i14];
                        j18 = (j18 ^ ((char) (((r2[(r3 + i14) + 1] & 255) << 8) | (b13 & 255)))) * 1099511628211L;
                    }
                    return j18;
                }
                if (C3359l.f6161f && i11 <= 16) {
                    long j19 = 0;
                    for (int i15 = 2; i15 < this.f6055R; i15 += 2) {
                        byte[] bArr3 = this.f6051N;
                        int i16 = this.f5918c;
                        char c10 = (char) ((bArr3[i16 + i15 + 1] & 255) | ((bArr3[i16 + i15] & 255) << 8));
                        if (c10 > 127 || (i15 == 0 && c10 == 0)) {
                            j19 = 0;
                            if (j19 != 0) {
                                return j19;
                            }
                        } else {
                            byte b14 = (byte) c10;
                            switch ((i15 - 2) >> 1) {
                                case 0:
                                    j19 = b14;
                                    continue;
                                case 1:
                                    j15 = b14 << 8;
                                    j16 = j19 & 255;
                                    break;
                                case 2:
                                    j15 = b14 << InterfaceC3351j.a.f6093a0;
                                    j16 = j19 & 65535;
                                    break;
                                case 3:
                                    j15 = b14 << 24;
                                    j16 = j19 & 16777215;
                                    break;
                                case 4:
                                    j15 = b14 << 32;
                                    j16 = j19 & 4294967295L;
                                    break;
                                case 5:
                                    j15 = b14 << 40;
                                    j16 = j19 & 1099511627775L;
                                    break;
                                case 6:
                                    j15 = b14 << 48;
                                    j16 = j19 & 281474976710655L;
                                    break;
                                case 7:
                                    j15 = b14 << 56;
                                    j16 = j19 & 72057594037927935L;
                                    break;
                                default:
                            }
                            j19 = j16 + j15;
                        }
                    }
                    if (j19 != 0) {
                    }
                }
                long j20 = -3750763034362895579L;
                for (int i17 = 2; i17 < this.f6055R; i17 += 2) {
                    byte[] bArr4 = this.f6051N;
                    int i18 = this.f5918c;
                    j20 = (j20 ^ ((char) ((bArr4[(i18 + i17) + 1] & 255) | ((bArr4[i18 + i17] & 255) << 8)))) * 1099511628211L;
                }
                return j20;
            }
            if (b10 == 125) {
                if (C3359l.f6161f && i11 <= 16) {
                    long j21 = 0;
                    for (int i19 = 0; i19 < this.f6055R; i19 += 2) {
                        byte[] bArr5 = this.f6051N;
                        int i20 = this.f5918c;
                        char c11 = (char) ((bArr5[i20 + i19 + 1] & 255) | ((bArr5[i20 + i19] & 255) << 8));
                        if (c11 > 127 || (i19 == 0 && c11 == 0)) {
                            j21 = 0;
                            if (j21 != 0) {
                                return j21;
                            }
                        } else {
                            byte b15 = (byte) c11;
                            switch (i19 >> 1) {
                                case 0:
                                    j21 = b15;
                                    continue;
                                case 1:
                                    j13 = b15 << 8;
                                    j14 = j21 & 255;
                                    break;
                                case 2:
                                    j13 = b15 << InterfaceC3351j.a.f6093a0;
                                    j14 = j21 & 65535;
                                    break;
                                case 3:
                                    j13 = b15 << 24;
                                    j14 = j21 & 16777215;
                                    break;
                                case 4:
                                    j13 = b15 << 32;
                                    j14 = j21 & 4294967295L;
                                    break;
                                case 5:
                                    j13 = b15 << 40;
                                    j14 = j21 & 1099511627775L;
                                    break;
                                case 6:
                                    j13 = b15 << 48;
                                    j14 = j21 & 281474976710655L;
                                    break;
                                case 7:
                                    j13 = b15 << 56;
                                    j14 = j21 & 72057594037927935L;
                                    break;
                                default:
                            }
                            j21 = j14 + j13;
                        }
                    }
                    if (j21 != 0) {
                    }
                }
                long j22 = -3750763034362895579L;
                for (int i21 = 0; i21 < this.f6055R; i21 += 2) {
                    byte[] bArr6 = this.f6051N;
                    int i22 = this.f5918c;
                    j22 = (j22 ^ ((char) ((bArr6[(i22 + i21) + 1] & 255) | ((bArr6[i22 + i21] & 255) << 8)))) * 1099511628211L;
                }
                return j22;
            }
            if (b10 != 124) {
                if (C3359l.f6161f && i11 <= 8) {
                    int i23 = this.f5918c;
                    long j23 = 0;
                    for (int i24 = 0; i24 < this.f6055R; i24++) {
                        byte[] bArr7 = this.f6051N;
                        int i25 = this.f5918c;
                        byte b16 = bArr7[i25];
                        if (b16 < 0 || (b16 == 0 && bArr7[i23] == 0)) {
                            this.f5918c = i23;
                            j23 = 0;
                            if (j23 != 0) {
                                return j23;
                            }
                        } else {
                            switch (i24) {
                                case 0:
                                    j23 = b16;
                                    continue;
                                    this.f5918c = i25 + 1;
                                case 1:
                                    j9 = b16 << 8;
                                    j10 = j23 & 255;
                                    break;
                                case 2:
                                    j9 = b16 << InterfaceC3351j.a.f6093a0;
                                    j10 = j23 & 65535;
                                    break;
                                case 3:
                                    j9 = b16 << 24;
                                    j10 = j23 & 16777215;
                                    break;
                                case 4:
                                    j9 = b16 << 32;
                                    j10 = j23 & 4294967295L;
                                    break;
                                case 5:
                                    j9 = b16 << 40;
                                    j10 = j23 & 1099511627775L;
                                    break;
                                case 6:
                                    j9 = b16 << 48;
                                    j10 = j23 & 281474976710655L;
                                    break;
                                case 7:
                                    j9 = b16 << 56;
                                    j10 = j23 & 72057594037927935L;
                                    break;
                                default:
                                    this.f5918c = i25 + 1;
                            }
                            j23 = j10 + j9;
                            this.f5918c = i25 + 1;
                        }
                    }
                    if (j23 != 0) {
                    }
                }
                long j24 = -3750763034362895579L;
                for (int i26 = 0; i26 < this.f6055R; i26++) {
                    byte[] bArr8 = this.f6051N;
                    this.f5918c = this.f5918c + 1;
                    j24 = (bArr8[r3] ^ j24) * 1099511628211L;
                }
                return j24;
            }
            if (C3359l.f6161f && i11 <= 16) {
                long j25 = 0;
                for (int i27 = 0; i27 < this.f6055R; i27 += 2) {
                    byte[] bArr9 = this.f6051N;
                    int i28 = this.f5918c;
                    char c12 = (char) (((bArr9[(i28 + i27) + 1] & 255) << 8) | (bArr9[i28 + i27] & 255));
                    if (c12 > 127 || (i27 == 0 && c12 == 0)) {
                        j25 = 0;
                        if (j25 != 0) {
                            return j25;
                        }
                    } else {
                        byte b17 = (byte) c12;
                        switch (i27 >> 1) {
                            case 0:
                                j25 = b17;
                                continue;
                            case 1:
                                j11 = b17 << 8;
                                j12 = j25 & 255;
                                break;
                            case 2:
                                j11 = b17 << InterfaceC3351j.a.f6093a0;
                                j12 = j25 & 65535;
                                break;
                            case 3:
                                j11 = b17 << 24;
                                j12 = j25 & 16777215;
                                break;
                            case 4:
                                j11 = b17 << 32;
                                j12 = j25 & 4294967295L;
                                break;
                            case 5:
                                j11 = b17 << 40;
                                j12 = j25 & 1099511627775L;
                                break;
                            case 6:
                                j11 = b17 << 48;
                                j12 = j25 & 281474976710655L;
                                break;
                            case 7:
                                j11 = b17 << 56;
                                j12 = j25 & 72057594037927935L;
                                break;
                            default:
                        }
                        j25 = j12 + j11;
                    }
                }
                if (j25 != 0) {
                }
            }
            long j26 = -3750763034362895579L;
            for (int i29 = 0; i29 < this.f6055R; i29 += 2) {
                byte b18 = this.f6051N[this.f5918c + i29];
                j26 = (j26 ^ ((char) (((r2[(r3 + i29) + 1] & 255) << 8) | (b18 & 255)))) * 1099511628211L;
            }
            return j26;
        }
        int i30 = this.f5918c + i11;
        long j27 = -3750763034362895579L;
        while (true) {
            int i31 = this.f5918c;
            if (i31 >= i30) {
                return j27;
            }
            byte[] bArr10 = this.f6051N;
            byte b19 = bArr10[i31];
            if (b19 >= 0) {
                this.f5918c = i31 + 1;
            } else {
                switch ((b19 & 255) >> 4) {
                    case 12:
                    case 13:
                        byte b20 = bArr10[i31 + 1];
                        if ((b20 & InterfaceC3351j.a.f6080O) != 128) {
                            throw new JSONException("malformed input around byte " + this.f5918c);
                        }
                        b19 = (char) ((b20 & InterfaceC3351j.a.f6103f0) | ((b19 & 31) << 6));
                        this.f5918c = i31 + 2;
                        break;
                    case 14:
                        byte b21 = bArr10[i31 + 1];
                        byte b22 = bArr10[i31 + 2];
                        if ((b21 & InterfaceC3351j.a.f6080O) != 128 || (b22 & InterfaceC3351j.a.f6080O) != 128) {
                            break;
                        } else {
                            b19 = (char) ((b22 & InterfaceC3351j.a.f6103f0) | ((b19 & 15) << 12) | ((b21 & InterfaceC3351j.a.f6103f0) << 6));
                            this.f5918c = i31 + 3;
                            break;
                        }
                        break;
                    default:
                        throw new JSONException("malformed input around byte " + this.f5918c);
                }
            }
            j27 = (j27 ^ b19) * 1099511628211L;
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: j1 */
    public boolean mo6834j1(byte b2) {
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        if (bArr[i9] != b2) {
            return false;
        }
        this.f5918c = i9 + 1;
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
    public boolean mo6835j2() {
        int iM7304z3;
        byte b2;
        this.f5923h = false;
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        int i10 = i9 + 1;
        this.f5918c = i10;
        byte b10 = bArr[i9];
        if (b10 == 0) {
            return false;
        }
        if (b10 != 1) {
            char c10 = 2;
            if (b10 != 74) {
                if (b10 != 121) {
                    if (b10 == 124) {
                        int iM7304z32 = m7304z3();
                        this.f6055R = iM7304z32;
                        String str = new String(this.f6051N, this.f5918c, iM7304z32, StandardCharsets.UTF_16LE);
                        this.f5918c += this.f6055R;
                        switch (str.hashCode()) {
                            case 48:
                                if (!str.equals("0")) {
                                    c10 = 65535;
                                    break;
                                } else {
                                    c10 = 0;
                                    break;
                                }
                            case 49:
                                if (str.equals("1")) {
                                    c10 = 1;
                                    break;
                                }
                                break;
                            case PoiResult.Contents.ADVERTISE_INFO_FIELD_NUMBER /* 78 */:
                                if (!str.equals("N")) {
                                }
                                break;
                            case InterfaceC5687r.f17507Q /* 89 */:
                                if (str.equals("Y")) {
                                    c10 = 3;
                                    break;
                                }
                                break;
                        }
                        switch (c10) {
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
                    if (b10 == 77) {
                        b2 = bArr[i10];
                        if (b2 != 116 && bArr[i9 + 2] == 114 && bArr[i9 + 3] == 117 && bArr[i9 + 4] == 101) {
                            this.f5918c = i9 + 5;
                            return true;
                        }
                        if (b2 == 84 && bArr[i9 + 2] == 82 && bArr[i9 + 3] == 85 && bArr[i9 + 4] == 69) {
                            this.f5918c = i9 + 5;
                            return true;
                        }
                    } else if (b10 != 78) {
                        switch (b10) {
                            case -81:
                                this.f5923h = true;
                                return false;
                            case -80:
                                return false;
                            case -79:
                                break;
                            default:
                                throw new JSONException("not support type : " + C3347i.m7273M(b10));
                        }
                    }
                }
                iM7304z3 = m7304z3();
                this.f6055R = iM7304z3;
                if (iM7304z3 != 1) {
                    byte[] bArr2 = this.f6051N;
                    int i11 = this.f5918c;
                    byte b11 = bArr2[i11];
                    if (b11 == 89) {
                        this.f5918c = i11 + 1;
                        return true;
                    }
                    if (b11 == 78) {
                        this.f5918c = i11 + 1;
                        return true;
                    }
                } else {
                    if (iM7304z3 == 4) {
                        byte[] bArr3 = this.f6051N;
                        int i12 = this.f5918c;
                        if (bArr3[i12] == 116 && bArr3[i12 + 1] == 114 && bArr3[i12 + 2] == 117 && bArr3[i12 + 3] == 101) {
                            this.f5918c = i12 + 4;
                            return true;
                        }
                    }
                    if (iM7304z3 == 5) {
                        byte[] bArr4 = this.f6051N;
                        int i13 = this.f5918c;
                        byte b12 = bArr4[i13];
                        if (b12 == 102 && bArr4[i13 + 1] == 97 && bArr4[i13 + 2] == 108 && bArr4[i13 + 3] == 115 && bArr4[i13 + 4] == 101) {
                            this.f5918c = i13 + 5;
                            return false;
                        }
                        if (b12 == 70 && bArr4[i13 + 1] == 65 && bArr4[i13 + 2] == 76 && bArr4[i13 + 3] == 83 && bArr4[i13 + 4] == 69) {
                            this.f5918c = i13 + 5;
                            return false;
                        }
                    }
                }
                String str2 = new String(this.f6051N, this.f5918c, iM7304z3, StandardCharsets.US_ASCII);
                this.f5918c += this.f6055R;
                throw new JSONException("not support input " + str2);
            }
            byte b13 = bArr[i10];
            if (b13 == 49 || b13 == 89) {
                this.f5918c = i9 + 2;
            } else {
                if (b13 == 48 || b13 == 78) {
                    this.f5918c = i9 + 2;
                    return false;
                }
                b2 = bArr[i10];
                if (b2 != 116) {
                }
                if (b2 == 84) {
                    this.f5918c = i9 + 5;
                    return true;
                }
            }
            byte b14 = bArr[i10];
            if (b14 == 102 && bArr[i9 + 2] == 97 && bArr[i9 + 3] == 108 && bArr[i9 + 4] == 115 && bArr[i9 + 5] == 101) {
                this.f5918c = i9 + 6;
                return false;
            }
            if (b14 == 70 && bArr[i9 + 2] == 65 && bArr[i9 + 3] == 76 && bArr[i9 + 4] == 83 && bArr[i9 + 5] == 69) {
                this.f5918c = i9 + 6;
                return false;
            }
            iM7304z3 = m7304z3();
            this.f6055R = iM7304z3;
            if (iM7304z3 != 1) {
            }
            String str22 = new String(this.f6051N, this.f5918c, iM7304z3, StandardCharsets.US_ASCII);
            this.f5918c += this.f6055R;
            throw new JSONException("not support input " + str22);
        }
        return true;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: j3 */
    public ZonedDateTime mo6836j3() {
        ZoneId zoneIdOf;
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        int i10 = i9 + 1;
        this.f5918c = i10;
        byte b2 = bArr[i9];
        if (b2 != -66) {
            switch (b2) {
                case -86:
                    int i11 = i9 + 2;
                    this.f5918c = i11;
                    int i12 = bArr[i10] << 8;
                    int i13 = i9 + 3;
                    this.f5918c = i13;
                    int i14 = i12 + (bArr[i11] & 255);
                    int i15 = i9 + 4;
                    this.f5918c = i15;
                    byte b10 = bArr[i13];
                    int i16 = i9 + 5;
                    this.f5918c = i16;
                    byte b11 = bArr[i15];
                    int i17 = i9 + 6;
                    this.f5918c = i17;
                    byte b12 = bArr[i16];
                    int i18 = i9 + 7;
                    this.f5918c = i18;
                    byte b13 = bArr[i17];
                    this.f5918c = i9 + 8;
                    LocalDateTime localDateTimeOf = LocalDateTime.of(i14, b10, b11, b12, b13, bArr[i18], mo6885x2());
                    if (mo6833i3() == JSONReader.f5912w) {
                        zoneIdOf = C3755z.f7256h;
                    } else {
                        String strMo6751D0 = mo6751D0();
                        ZoneId zoneIdM6911s = this.f5916a.m6911s();
                        zoneIdOf = zoneIdM6911s.getId().equals(strMo6751D0) ? zoneIdM6911s : ZoneId.of(strMo6751D0);
                    }
                    return ZonedDateTime.of(localDateTimeOf, zoneIdOf);
                case -85:
                    break;
                case -84:
                    return ZonedDateTime.ofInstant(Instant.ofEpochSecond(mo6885x2()), ZoneOffset.UTC);
                case -83:
                    return ZonedDateTime.ofInstant(Instant.ofEpochSecond(mo6885x2() * 60), ZoneOffset.UTC);
                case -82:
                    return ZonedDateTime.ofInstant(Instant.ofEpochSecond(mo6890z2(), mo6885x2()), ZoneOffset.UTC);
                default:
                    throw new UnsupportedOperationException();
            }
        }
        return ZonedDateTime.ofInstant(Instant.ofEpochMilli(mo6890z2()), ZoneOffset.UTC);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: k1 */
    public boolean mo6837k1(char c10) {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: k2 */
    public char mo6838k2() {
        int iMo6885x2;
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        byte b2 = bArr[i9];
        if (b2 == -112) {
            this.f5918c = i9 + 1;
            iMo6885x2 = mo6885x2();
        } else {
            if (b2 < 73 || b2 >= 120) {
                String strMo6819e3 = mo6819e3();
                if (strMo6819e3 != null && !strMo6819e3.isEmpty()) {
                    return strMo6819e3.charAt(0);
                }
                this.f5923h = true;
                return (char) 0;
            }
            this.f5918c = i9 + 2;
            iMo6885x2 = bArr[i9 + 1];
        }
        return (char) iMo6885x2;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: k3 */
    public ZonedDateTime mo6839k3(int i9) {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: l0 */
    public InterfaceC3618u3 mo6840l0(Class cls, long j9, long j10) throws ClassNotFoundException {
        Class clsMo6471f;
        ClassLoader classLoader;
        ClassLoader contextClassLoader;
        InterfaceC3618u3 interfaceC3618u3M6904l;
        InterfaceC3618u3 interfaceC3618u3M6904l2;
        Class clsMo6471f2;
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        byte b2 = bArr[i9];
        this.f6054Q = b2;
        if (b2 != -110) {
            return null;
        }
        this.f5918c = i9 + 1;
        long jMo6826g3 = mo6826g3();
        if (j9 == jMo6826g3 && (clsMo6471f2 = (interfaceC3618u3M6904l2 = this.f5916a.m6904l(cls)).mo6471f()) != null && clsMo6471f2 == cls) {
            this.f5916a.m6909q().m7402y(jMo6826g3, interfaceC3618u3M6904l2);
            return interfaceC3618u3M6904l2;
        }
        JSONReader.a aVar = this.f5916a.f5954r;
        if (aVar != null) {
            Class clsE = aVar.e(jMo6826g3, cls, j10);
            if (clsE == null) {
                clsE = this.f5916a.f5954r.c(mo6751D0(), cls, j10);
            }
            if (clsE != null && (interfaceC3618u3M6904l = this.f5916a.m6904l(clsE)) != null) {
                return interfaceC3618u3M6904l;
            }
        }
        JSONReader.C3311b c3311b = this.f5916a;
        if (((c3311b.f5949m | j10) & JSONReader.Feature.SupportAutoType.mask) == 0) {
            throw new JSONException("autoType not support input " + mo6751D0());
        }
        ObjectReaderProvider objectReaderProvider = c3311b.f5956t;
        InterfaceC3618u3 interfaceC3618u3M7391n = objectReaderProvider.m7391n(jMo6826g3);
        if (interfaceC3618u3M7391n != null && (clsMo6471f = interfaceC3618u3M7391n.mo6471f()) != null && (classLoader = clsMo6471f.getClassLoader()) != null && classLoader != (contextClassLoader = Thread.currentThread().getContextClassLoader())) {
            String strMo6751D0 = mo6751D0();
            Class<?> clsM7912j = C3745s0.m7912j(strMo6751D0);
            if (clsM7912j == null) {
                if (contextClassLoader == null) {
                    try {
                        contextClassLoader = InterfaceC3331e.class.getClassLoader();
                    } catch (ClassNotFoundException unused) {
                    }
                }
                clsM7912j = contextClassLoader.loadClass(strMo6751D0);
            }
            if (clsM7912j != null && !clsMo6471f.equals(clsM7912j)) {
                interfaceC3618u3M7391n = m6746B0(clsM7912j);
            }
        }
        if (interfaceC3618u3M7391n == null) {
            interfaceC3618u3M7391n = objectReaderProvider.m7392o(mo6751D0(), cls, this.f5916a.f5949m | j10);
        }
        if (interfaceC3618u3M7391n != null) {
            this.f6054Q = this.f6051N[this.f5918c];
            return interfaceC3618u3M7391n;
        }
        throw new JSONException("auotype not support : " + mo6751D0());
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: l1 */
    public boolean mo6841l1(char c10, char c11, char c12) {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: m1 */
    public boolean mo6845m1(char c10, char c11, char c12, char c13) {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: m2 */
    public double mo6846m2() {
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        int i10 = i9 + 1;
        this.f5918c = i10;
        byte b2 = bArr[i9];
        if (b2 == -71) {
            int iMo6885x2 = mo6885x2();
            BigInteger bigIntegerMo6825g2 = mo6825g2();
            return (iMo6885x2 == 0 ? new BigDecimal(bigIntegerMo6825g2) : new BigDecimal(bigIntegerMo6825g2, iMo6885x2)).intValue();
        }
        if (b2 != 72) {
            if (b2 == 124) {
                int iMo6885x22 = mo6885x2();
                String str = new String(this.f6051N, this.f5918c, iMo6885x22, StandardCharsets.UTF_16LE);
                this.f5918c += iMo6885x22;
                return str.indexOf(46) == -1 ? new BigInteger(str).intValue() : new BigDecimal(str).intValue();
            }
            if (b2 == 121) {
                int iMo6885x23 = mo6885x2();
                String str2 = new String(this.f6051N, this.f5918c, iMo6885x23, StandardCharsets.US_ASCII);
                this.f5918c += iMo6885x23;
                return str2.indexOf(46) == -1 ? new BigInteger(str2).intValue() : new BigDecimal(str2).intValue();
            }
            if (b2 == 122) {
                int iMo6885x24 = mo6885x2();
                String str3 = new String(this.f6051N, this.f5918c, iMo6885x24, StandardCharsets.UTF_8);
                this.f5918c += iMo6885x24;
                return str3.indexOf(46) == -1 ? new BigInteger(str3).intValue() : new BigDecimal(str3).intValue();
            }
            switch (b2) {
                case -81:
                    this.f5923h = true;
                    return 0.0d;
                case -80:
                case -78:
                    return 0.0d;
                case -79:
                case -77:
                    return 1.0d;
                case -76:
                    return mo6890z2();
                case -75:
                    long j9 = (bArr[i9 + 8] & 255) + ((bArr[i9 + 7] & 255) << 8) + ((bArr[i9 + 6] & 255) << 16) + ((bArr[i9 + 5] & 255) << 24) + ((bArr[i9 + 4] & 255) << 32) + ((bArr[i9 + 3] & 255) << 40) + ((bArr[i9 + 2] & 255) << 48) + (bArr[i10] << 56);
                    this.f5918c = i9 + 9;
                    return Double.longBitsToDouble(j9);
                case -74:
                    return mo6885x2();
                case -73:
                    int i11 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
                    this.f5918c = i9 + 5;
                    return Float.intBitsToFloat(i11);
                default:
                    switch (b2) {
                        case -68:
                            int i12 = (bArr[i9 + 2] & 255) + (bArr[i10] << 8);
                            this.f5918c = i9 + 3;
                            return i12;
                        case -67:
                            this.f5918c = i9 + 2;
                            return bArr[i10];
                        case -66:
                            long j10 = (bArr[i9 + 8] & 255) + ((bArr[i9 + 7] & 255) << 8) + ((bArr[i9 + 6] & 255) << 16) + ((bArr[i9 + 5] & 255) << 24) + ((bArr[i9 + 4] & 255) << 32) + ((bArr[i9 + 3] & 255) << 40) + ((bArr[i9 + 2] & 255) << 48) + (bArr[i10] << 56);
                            this.f5918c = i9 + 9;
                            return j10;
                        case -65:
                            break;
                        default:
                            if (b2 >= -16 && b2 <= 47) {
                                return b2;
                            }
                            if (b2 >= 48 && b2 <= 63) {
                                int i13 = (b2 - InterfaceC3351j.a.f6101e0) << 8;
                                this.f5918c = i9 + 2;
                                return i13 + (bArr[i10] & 255);
                            }
                            if (b2 >= 64 && b2 <= 71) {
                                int i14 = (b2 + InterfaceC3351j.a.f6072G) << 16;
                                this.f5918c = i9 + 2;
                                int i15 = i14 + ((bArr[i10] & 255) << 8);
                                this.f5918c = i9 + 3;
                                return i15 + (bArr[r5] & 255);
                            }
                            if (b2 >= -40 && b2 <= -17) {
                                return (b2 - InterfaceC3351j.a.f6086U) - 8;
                            }
                            if (b2 >= -56 && b2 <= -41) {
                                int i16 = (b2 + InterfaceC3351j.a.f6099d0) << 8;
                                this.f5918c = i9 + 2;
                                return i16 + (bArr[i10] & 255);
                            }
                            if (b2 >= -64 && b2 <= -57) {
                                this.f5918c = i9 + 2;
                                int i17 = ((b2 + 60) << 16) + ((bArr[i10] & 255) << 8);
                                this.f5918c = i9 + 3;
                                return i17 + (bArr[r5] & 255);
                            }
                            if (b2 < 73 || b2 > 120) {
                                throw new JSONException("TODO : " + C3347i.m7273M(b2));
                            }
                            int i18 = b2 - 73;
                            String str4 = new String(bArr, i10, i18, StandardCharsets.ISO_8859_1);
                            this.f5918c += i18;
                            return str4.indexOf(46) == -1 ? new BigInteger(str4).intValue() : new BigDecimal(str4).intValue();
                    }
            }
        }
        int i19 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
        this.f5918c = i9 + 5;
        return i19;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: m3 */
    public void mo6847m3() {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: n1 */
    public boolean mo6849n1(char c10, char c11, char c12, char c13, char c14) {
        throw new JSONException("UnsupportedOperation");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0555  */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: n2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String mo6850n2() {
        char c10;
        char c11;
        Charset charset;
        long j9;
        long j10;
        byte b2;
        long j11;
        long j12;
        long j13;
        long j14;
        byte b10;
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        byte b11 = bArr[i9];
        this.f6056S = b11;
        if (b11 == -81) {
            this.f5918c = i9 + 1;
            return null;
        }
        int i10 = i9 + 1;
        this.f5918c = i10;
        boolean z9 = b11 == Byte.MAX_VALUE;
        if (z9) {
            byte b12 = bArr[i10];
            this.f6056S = b12;
            if (b12 >= -16 && b12 <= 72) {
                int iMo6885x2 = mo6885x2();
                if (iMo6885x2 < 0) {
                    return this.f6060W.getName(-iMo6885x2);
                }
                long j15 = this.f6061X[(iMo6885x2 * 2) + 1];
                int i11 = (int) j15;
                this.f6056S = (byte) i11;
                this.f6055R = i11 >> 8;
                this.f6057T = (int) (j15 >> 32);
                return mo6751D0();
            }
            this.f5918c = i9 + 2;
        }
        int i12 = this.f5918c;
        this.f6057T = i12;
        byte b13 = this.f6056S;
        if (b13 < 73 || b13 > 121) {
            c10 = '\b';
            c11 = ' ';
            if (b13 == 122) {
                this.f6055R = m7304z3();
                this.f6057T = this.f5918c;
                charset = StandardCharsets.UTF_8;
            } else if (b13 == 123) {
                this.f6055R = m7304z3();
                this.f6057T = this.f5918c;
                charset = StandardCharsets.UTF_16;
            } else if (b13 == 124) {
                this.f6055R = m7304z3();
                this.f6057T = this.f5918c;
                charset = StandardCharsets.UTF_16LE;
            } else if (b13 == 125) {
                this.f6055R = m7304z3();
                this.f6057T = this.f5918c;
                charset = StandardCharsets.UTF_16BE;
            } else {
                charset = null;
            }
        } else {
            if (b13 == 121) {
                this.f6055R = m7304z3();
                this.f6057T = this.f5918c;
            } else {
                int i13 = b13 + InterfaceC3351j.a.f6064B;
                this.f6055R = i13;
                switch (i13) {
                    case 1:
                        c10 = '\b';
                        c11 = ' ';
                        j9 = bArr[i12];
                        j11 = j9;
                        j12 = -1;
                        break;
                    case 2:
                        c10 = '\b';
                        c11 = ' ';
                        j10 = bArr[i12 + 1] << 8;
                        b2 = bArr[i12];
                        j9 = j10 + (b2 & 255);
                        j11 = j9;
                        j12 = -1;
                        break;
                    case 3:
                        c10 = '\b';
                        c11 = ' ';
                        j10 = (bArr[i12 + 2] << InterfaceC3351j.a.f6093a0) + ((bArr[i12 + 1] & 255) << 8);
                        b2 = bArr[i12];
                        j9 = j10 + (b2 & 255);
                        j11 = j9;
                        j12 = -1;
                        break;
                    case 4:
                        c10 = '\b';
                        c11 = ' ';
                        j10 = (bArr[i12 + 3] << 24) + ((bArr[i12 + 2] & 255) << 16) + ((bArr[i12 + 1] & 255) << 8);
                        b2 = bArr[i12];
                        j9 = j10 + (b2 & 255);
                        j11 = j9;
                        j12 = -1;
                        break;
                    case 5:
                        c10 = '\b';
                        c11 = ' ';
                        j10 = (bArr[i12 + 4] << 32) + ((bArr[i12 + 3] & 255) << 24) + ((bArr[i12 + 2] & 255) << 16) + ((bArr[i12 + 1] & 255) << 8);
                        b2 = bArr[i12];
                        j9 = j10 + (b2 & 255);
                        j11 = j9;
                        j12 = -1;
                        break;
                    case 6:
                        c10 = '\b';
                        c11 = ' ';
                        j10 = (bArr[i12 + 5] << 40) + ((bArr[i12 + 4] & 255) << 32) + ((bArr[i12 + 3] & 255) << 24) + ((bArr[i12 + 2] & 255) << 16) + ((bArr[i12 + 1] & 255) << 8);
                        b2 = bArr[i12];
                        j9 = j10 + (b2 & 255);
                        j11 = j9;
                        j12 = -1;
                        break;
                    case 7:
                        c10 = '\b';
                        c11 = ' ';
                        j10 = (bArr[i12 + 6] << 48) + ((bArr[i12 + 5] & 255) << 40) + ((bArr[i12 + 4] & 255) << 32) + ((bArr[i12 + 4] & 255) << 24) + ((bArr[i12 + 3] & 255) << 16) + ((bArr[i12 + 2] & 255) << 8);
                        b2 = bArr[i12];
                        j9 = j10 + (b2 & 255);
                        j11 = j9;
                        j12 = -1;
                        break;
                    case 8:
                        c10 = '\b';
                        c11 = ' ';
                        j10 = (bArr[i12 + 7] << 56) + ((bArr[i12 + 6] & 255) << 48) + ((bArr[i12 + 5] & 255) << 40) + ((bArr[i12 + 4] & 255) << 32) + ((bArr[i12 + 3] & 255) << 24) + ((bArr[i12 + 2] & 255) << 16) + ((bArr[i12 + 1] & 255) << 8);
                        b2 = bArr[i12];
                        j9 = j10 + (b2 & 255);
                        j11 = j9;
                        j12 = -1;
                        break;
                    case 9:
                        c10 = '\b';
                        c11 = ' ';
                        j13 = bArr[i12];
                        j14 = (bArr[i12 + 8] << 56) + (bArr[i12 + 7] << InterfaceC3351j.a.f6099d0) + ((bArr[i12 + 6] & 255) << 40) + ((bArr[i12 + 5] & 255) << 32) + ((bArr[i12 + 4] & 255) << 24) + ((bArr[i12 + 3] & 255) << 16) + ((bArr[i12 + 2] & 255) << 8);
                        b10 = bArr[i12 + 1];
                        j12 = j14 + (b10 & 255);
                        j11 = j13;
                        break;
                    case 10:
                        c10 = '\b';
                        c11 = ' ';
                        j13 = (bArr[i12 + 1] << 8) + (bArr[i12] & 255);
                        j14 = (bArr[i12 + 9] << 56) + ((bArr[i12 + 8] & 255) << 48) + ((bArr[i12 + 7] & 255) << 40) + ((bArr[i12 + 6] & 255) << 32) + ((bArr[i12 + 5] & 255) << 24) + ((bArr[i12 + 4] & 255) << 16) + ((bArr[i12 + 3] & 255) << 8);
                        b10 = bArr[i12 + 2];
                        j12 = j14 + (b10 & 255);
                        j11 = j13;
                        break;
                    case 11:
                        c10 = '\b';
                        c11 = ' ';
                        j13 = (bArr[i12 + 2] << InterfaceC3351j.a.f6093a0) + ((bArr[i12 + 1] & 255) << 8) + (bArr[i12] & 255);
                        j14 = (bArr[i12 + 10] << 56) + ((bArr[i12 + 9] & 255) << 48) + ((bArr[i12 + 8] & 255) << 40) + ((bArr[i12 + 7] & 255) << 32) + ((bArr[i12 + 6] & 255) << 24) + ((bArr[i12 + 5] & 255) << 16) + ((bArr[i12 + 4] & 255) << 8);
                        b10 = bArr[i12 + 3];
                        j12 = j14 + (b10 & 255);
                        j11 = j13;
                        break;
                    case 12:
                        c10 = '\b';
                        c11 = ' ';
                        j13 = (bArr[i12 + 3] << 24) + ((bArr[i12 + 2] & 255) << 16) + ((bArr[i12 + 1] & 255) << 8) + (bArr[i12] & 255);
                        j14 = (bArr[i12 + 11] << 56) + ((bArr[i12 + 10] & 255) << 48) + ((bArr[i12 + 9] & 255) << 40) + ((bArr[i12 + 8] & 255) << 32) + ((bArr[i12 + 7] & 255) << 24) + ((bArr[i12 + 6] & 255) << 16) + ((bArr[i12 + 5] & 255) << 8);
                        b10 = bArr[i12 + 4];
                        j12 = j14 + (b10 & 255);
                        j11 = j13;
                        break;
                    case 13:
                        c10 = '\b';
                        c11 = ' ';
                        j13 = (bArr[i12 + 4] << 32) + ((bArr[i12 + 3] & 255) << 24) + ((bArr[i12 + 2] & 255) << 16) + ((bArr[i12 + 1] & 255) << 8) + (bArr[i12] & 255);
                        j14 = (bArr[i12 + 12] << 56) + ((bArr[i12 + 11] & 255) << 48) + ((bArr[i12 + 10] & 255) << 40) + ((bArr[i12 + 9] & 255) << 32) + ((bArr[i12 + 8] & 255) << 24) + ((bArr[i12 + 7] & 255) << 16) + ((bArr[i12 + 6] & 255) << 8);
                        b10 = bArr[i12 + 5];
                        j12 = j14 + (b10 & 255);
                        j11 = j13;
                        break;
                    case 14:
                        c10 = '\b';
                        c11 = ' ';
                        j13 = (bArr[i12 + 5] << 40) + ((bArr[i12 + 4] & 255) << 32) + ((bArr[i12 + 3] & 255) << 24) + ((bArr[i12 + 2] & 255) << 16) + ((bArr[i12 + 1] & 255) << 8) + (bArr[i12] & 255);
                        j14 = (bArr[i12 + 13] << 56) + ((bArr[i12 + 12] & 255) << 48) + ((bArr[i12 + 11] & 255) << 40) + ((bArr[i12 + 10] & 255) << 32) + ((bArr[i12 + 9] & 255) << 24) + ((bArr[i12 + 8] & 255) << 16) + ((bArr[i12 + 7] & 255) << 8);
                        b10 = bArr[i12 + 6];
                        j12 = j14 + (b10 & 255);
                        j11 = j13;
                        break;
                    case 15:
                        c10 = '\b';
                        c11 = ' ';
                        j13 = (bArr[i12 + 6] << 48) + ((bArr[i12 + 5] & 255) << 40) + ((bArr[i12 + 4] & 255) << 32) + ((bArr[i12 + 3] & 255) << 24) + ((bArr[i12 + 2] & 255) << 16) + ((bArr[i12 + 1] & 255) << 8) + (bArr[i12] & 255);
                        j14 = (bArr[i12 + 14] << 56) + ((bArr[i12 + 13] & 255) << 48) + ((bArr[i12 + 12] & 255) << 40) + ((bArr[i12 + 11] & 255) << 32) + ((bArr[i12 + 10] & 255) << 24) + ((bArr[i12 + 9] & 255) << 16) + ((bArr[i12 + 8] & 255) << 8);
                        b10 = bArr[i12 + 7];
                        j12 = j14 + (b10 & 255);
                        j11 = j13;
                        break;
                    case 16:
                        c10 = '\b';
                        c11 = ' ';
                        j13 = (bArr[i12 + 7] << 56) + (bArr[i12 + 6] << InterfaceC3351j.a.f6099d0) + ((bArr[i12 + 5] & 255) << 40) + ((bArr[i12 + 4] & 255) << 32) + ((bArr[i12 + 3] & 255) << 24) + ((bArr[i12 + 2] & 255) << 16) + ((bArr[i12 + 1] & 255) << 8) + (bArr[i12] & 255);
                        j14 = (bArr[i12 + 15] << 56) + ((bArr[i12 + 14] & 255) << 48) + ((bArr[i12 + 13] & 255) << 40) + ((bArr[i12 + 12] & 255) << 32) + ((bArr[i12 + 11] & 255) << 24) + ((bArr[i12 + 10] & 255) << 16) + ((bArr[i12 + 9] & 255) << 8);
                        b10 = bArr[i12 + 8];
                        j12 = j14 + (b10 & 255);
                        j11 = j13;
                        break;
                }
                if (j11 != -1) {
                    if (j12 != -1) {
                        C3359l.b[] bVarArr = C3359l.f6168m;
                        int length = ((int) j12) & (bVarArr.length - 1);
                        C3359l.b bVar = bVarArr[length];
                        if (bVar == null) {
                            String str = new String(this.f6051N, this.f5918c, this.f6055R, StandardCharsets.US_ASCII);
                            bVarArr[length] = new C3359l.b(str, j11, j12);
                            this.f5918c += this.f6055R;
                            return str;
                        }
                        long j16 = j12;
                        if (bVar.f6183b == j11 && bVar.f6184c == j16) {
                            this.f5918c += this.f6055R;
                            return bVar.f6182a;
                        }
                    } else {
                        long j17 = j11;
                        C3359l.c[] cVarArr = C3359l.f6167l;
                        int length2 = ((int) j17) & (cVarArr.length - 1);
                        C3359l.c cVar = cVarArr[length2];
                        if (cVar == null) {
                            String str2 = new String(this.f6051N, this.f5918c, this.f6055R, StandardCharsets.US_ASCII);
                            cVarArr[length2] = new C3359l.c(str2, j17);
                            this.f5918c += this.f6055R;
                            return str2;
                        }
                        if (cVar.f6186b == j17) {
                            this.f5918c += this.f6055R;
                            return cVar.f6185a;
                        }
                    }
                }
                charset = StandardCharsets.US_ASCII;
            }
            j12 = -1;
            j11 = -1;
            c10 = '\b';
            c11 = ' ';
            if (j11 != -1) {
            }
            charset = StandardCharsets.US_ASCII;
        }
        int i14 = this.f6055R;
        String name = i14 < 0 ? this.f6060W.getName(-i14) : null;
        if (name == null) {
            name = new String(this.f6051N, this.f5918c, this.f6055R, charset);
            this.f5918c += this.f6055R;
        }
        if (z9) {
            int iMo6885x22 = mo6885x2() * 2;
            int i15 = iMo6885x22 + 2;
            long[] jArr = this.f6061X;
            if (jArr.length < i15) {
                this.f6061X = Arrays.copyOf(jArr, jArr.length + 16);
            }
            this.f6061X[iMo6885x22 + 1] = (this.f6057T << c11) + (this.f6055R << c10) + this.f6056S;
        }
        return name;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: n3 */
    public boolean mo6851n3() {
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        int i10 = i9 + 1;
        this.f5918c = i10;
        byte b2 = bArr[i9];
        this.f6056S = b2;
        if (b2 >= 73 && b2 <= 120) {
            this.f5918c = i10 + (b2 - 73);
            return true;
        }
        if (b2 == 121 || b2 == 122 || b2 == 123 || b2 == 124 || b2 == 125) {
            int iM7304z3 = m7304z3();
            this.f6055R = iM7304z3;
            this.f5918c += iM7304z3;
            return true;
        }
        if (b2 >= 73 && b2 <= 125) {
            return true;
        }
        if (b2 != Byte.MAX_VALUE) {
            throw new JSONException("name not support input : " + C3347i.m7273M(this.f6056S));
        }
        byte b10 = bArr[i10];
        if (b10 >= -16 && b10 <= 72) {
            mo6885x2();
            return true;
        }
        mo6819e3();
        mo6885x2();
        return true;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: o1 */
    public boolean mo6853o1(char c10, char c11, char c12, char c13, char c14, char c15) {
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
    public long mo6854o2() {
        char c10;
        char c11;
        long j9;
        long j10;
        long jMo7346e;
        int i9;
        byte b2;
        long j11;
        byte b10;
        int iMo6885x2;
        int iMo6885x22;
        byte[] bArr = this.f6051N;
        int i10 = this.f5918c;
        int i11 = i10 + 1;
        this.f5918c = i11;
        byte b11 = bArr[i10];
        this.f6056S = b11;
        boolean z9 = b11 == Byte.MAX_VALUE;
        if (z9) {
            byte b12 = bArr[i11];
            this.f6056S = b12;
            if (b12 >= -16 && b12 <= 72) {
                if (b12 < -16 || b12 > 47) {
                    iMo6885x22 = mo6885x2();
                } else {
                    this.f5918c = i10 + 2;
                    iMo6885x22 = b12;
                }
                if (iMo6885x22 < 0) {
                    return this.f6060W.mo7346e(-iMo6885x22);
                }
                int i12 = iMo6885x22 * 2;
                long[] jArr = this.f6061X;
                long j12 = jArr[i12 + 1];
                int i13 = (int) j12;
                this.f6056S = (byte) i13;
                this.f6055R = i13 >> 8;
                this.f6057T = (int) (j12 >> 32);
                return jArr[i12];
            }
            this.f5918c = i10 + 2;
        }
        this.f6057T = this.f5918c;
        byte b13 = this.f6056S;
        if (b13 >= 73 && b13 <= 120) {
            this.f6055R = b13 - 73;
        } else {
            if (b13 != 121 && b13 != 122) {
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
        int i14 = this.f6055R;
        if (i14 < 0) {
            jMo7346e = this.f6060W.mo7346e(-i14);
            c10 = '\b';
            c11 = ' ';
        } else if (!C3359l.f6161f || i14 > 8) {
            c10 = '\b';
            c11 = ' ';
            j9 = 0;
            j10 = 0;
            if (j10 == j9) {
                this.f5918c += i14;
                jMo7346e = j10;
            } else {
                jMo7346e = -3750763034362895579L;
                for (int i15 = 0; i15 < this.f6055R; i15++) {
                    byte[] bArr2 = this.f6051N;
                    this.f5918c = this.f5918c + 1;
                    jMo7346e = (jMo7346e ^ bArr2[r9]) * 1099511628211L;
                }
            }
        } else {
            switch (i14) {
                case 1:
                    c10 = '\b';
                    c11 = ' ';
                    j9 = 0;
                    j10 = this.f6051N[this.f5918c];
                    break;
                case 2:
                    c10 = '\b';
                    c11 = ' ';
                    j9 = 0;
                    byte[] bArr3 = this.f6051N;
                    int i16 = this.f5918c;
                    i9 = bArr3[i16 + 1] << 8;
                    b2 = bArr3[i16];
                    j10 = i9 + (b2 & 255);
                    break;
                case 3:
                    c10 = '\b';
                    c11 = ' ';
                    j9 = 0;
                    byte[] bArr4 = this.f6051N;
                    int i17 = this.f5918c;
                    i9 = (bArr4[i17 + 2] << InterfaceC3351j.a.f6093a0) + ((bArr4[i17 + 1] & 255) << 8);
                    b2 = bArr4[i17];
                    j10 = i9 + (b2 & 255);
                    break;
                case 4:
                    c10 = '\b';
                    c11 = ' ';
                    j9 = 0;
                    byte[] bArr5 = this.f6051N;
                    int i18 = this.f5918c;
                    i9 = (bArr5[i18 + 3] << 24) + ((bArr5[i18 + 2] & 255) << 16) + ((bArr5[i18 + 1] & 255) << 8);
                    b2 = bArr5[i18];
                    j10 = i9 + (b2 & 255);
                    break;
                case 5:
                    c10 = '\b';
                    c11 = ' ';
                    j9 = 0;
                    j11 = (r2[r3 + 4] << 32) + ((r2[r3 + 3] & 255) << 24) + ((r2[r3 + 2] & 255) << 16) + ((r2[r3 + 1] & 255) << 8);
                    b10 = this.f6051N[this.f5918c];
                    j10 = j11 + (b10 & 255);
                    break;
                case 6:
                    c10 = '\b';
                    c11 = ' ';
                    j9 = 0;
                    j11 = (r2[r3 + 5] << 40) + ((r2[r3 + 4] & 255) << 32) + ((r2[r3 + 3] & 255) << 24) + ((r2[r3 + 2] & 255) << 16) + ((r2[r3 + 1] & 255) << 8);
                    b10 = this.f6051N[this.f5918c];
                    j10 = j11 + (b10 & 255);
                    break;
                case 7:
                    c10 = '\b';
                    c11 = ' ';
                    j9 = 0;
                    j11 = (r2[r3 + 6] << 48) + ((r2[r3 + 5] & 255) << 40) + ((r2[r3 + 4] & 255) << 32) + ((r2[r3 + 3] & 255) << 24) + ((r2[r3 + 2] & 255) << 16) + ((r2[r3 + 1] & 255) << 8);
                    b10 = this.f6051N[this.f5918c];
                    j10 = j11 + (b10 & 255);
                    break;
                case 8:
                    c10 = '\b';
                    c11 = ' ';
                    j9 = 0;
                    j11 = (r2[r3 + 7] << 56) + ((r2[r3 + 6] & 255) << 48) + ((r2[r3 + 5] & 255) << 40) + ((r2[r3 + 4] & 255) << 32) + ((r2[r3 + 3] & 255) << 24) + ((r2[r3 + 2] & 255) << 16) + ((r2[r3 + 1] & 255) << 8);
                    b10 = this.f6051N[this.f5918c];
                    j10 = j11 + (b10 & 255);
                    break;
            }
            if (j10 == j9) {
            }
        }
        if (z9) {
            byte[] bArr6 = this.f6051N;
            int i19 = this.f5918c;
            byte b14 = bArr6[i19];
            this.f6054Q = b14;
            if (b14 < -16 || b14 > 47) {
                iMo6885x2 = mo6885x2();
            } else {
                this.f5918c = i19 + 1;
                iMo6885x2 = b14;
            }
            long j13 = (this.f6057T << c11) + (this.f6055R << c10) + this.f6056S;
            int i20 = iMo6885x2 * 2;
            int i21 = i20 + 2;
            long[] jArr2 = this.f6061X;
            if (jArr2.length < i21) {
                this.f6061X = Arrays.copyOf(jArr2, i20 + 18);
            }
            long[] jArr3 = this.f6061X;
            jArr3[i20] = jMo7346e;
            jArr3[i20 + 1] = j13;
        }
        return jMo7346e;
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
    public void mo6855o3() {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.C3349i1.mo6855o3():void");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: p1 */
    public boolean mo6857p1() {
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        if (bArr[i9] != -81) {
            return false;
        }
        this.f5918c = i9 + 1;
        return true;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: p3 */
    public int mo6859p3() {
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        this.f5918c = i9 + 1;
        byte b2 = bArr[i9];
        this.f6054Q = b2;
        if (b2 == -81) {
            return -1;
        }
        if (b2 >= -108 && b2 <= -93) {
            this.f5919d = (char) (-b2);
            return b2 - ErrorConstant.ERROR_GET_PROCESS_NULL;
        }
        if (b2 == -111) {
            return mo6885x2();
        }
        if (b2 == -92) {
            return mo6885x2();
        }
        throw new JSONException("array not support input " + m7303y3(this.f6054Q));
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: q1 */
    public final boolean mo6861q1() {
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        if (bArr[i9] != -91) {
            return false;
        }
        this.f5918c = i9 + 1;
        return true;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: r1 */
    public boolean mo6864r1() {
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        if (bArr[i9] != -90) {
            return false;
        }
        this.f5918c = i9 + 1;
        return true;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: s2 */
    public float mo6869s2() {
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        int i10 = i9 + 1;
        this.f5918c = i10;
        byte b2 = bArr[i9];
        if (b2 == -71) {
            int iMo6885x2 = mo6885x2();
            BigInteger bigIntegerMo6825g2 = mo6825g2();
            return (iMo6885x2 == 0 ? new BigDecimal(bigIntegerMo6825g2) : new BigDecimal(bigIntegerMo6825g2, iMo6885x2)).intValue();
        }
        if (b2 != 72) {
            if (b2 == 124) {
                int iMo6885x22 = mo6885x2();
                String str = new String(this.f6051N, this.f5918c, iMo6885x22, StandardCharsets.UTF_16LE);
                this.f5918c += iMo6885x22;
                return str.indexOf(46) == -1 ? new BigInteger(str).intValue() : new BigDecimal(str).intValue();
            }
            if (b2 == 121) {
                int iMo6885x23 = mo6885x2();
                String str2 = new String(this.f6051N, this.f5918c, iMo6885x23, StandardCharsets.US_ASCII);
                this.f5918c += iMo6885x23;
                return str2.indexOf(46) == -1 ? new BigInteger(str2).intValue() : new BigDecimal(str2).intValue();
            }
            if (b2 == 122) {
                int iMo6885x24 = mo6885x2();
                String str3 = new String(this.f6051N, this.f5918c, iMo6885x24, StandardCharsets.UTF_8);
                this.f5918c += iMo6885x24;
                return str3.indexOf(46) == -1 ? new BigInteger(str3).intValue() : new BigDecimal(str3).intValue();
            }
            switch (b2) {
                case -81:
                    this.f5923h = true;
                    return 0.0f;
                case -80:
                case -78:
                    return 0.0f;
                case -79:
                case -77:
                    return 1.0f;
                case -76:
                    return mo6890z2();
                case -75:
                    long j9 = (bArr[i9 + 8] & 255) + ((bArr[i9 + 7] & 255) << 8) + ((bArr[i9 + 6] & 255) << 16) + ((bArr[i9 + 5] & 255) << 24) + ((bArr[i9 + 4] & 255) << 32) + ((bArr[i9 + 3] & 255) << 40) + ((bArr[i9 + 2] & 255) << 48) + (bArr[i10] << 56);
                    this.f5918c = i9 + 9;
                    return (float) Double.longBitsToDouble(j9);
                case -74:
                    return mo6885x2();
                case -73:
                    int i11 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
                    this.f5918c = i9 + 5;
                    return Float.intBitsToFloat(i11);
                default:
                    switch (b2) {
                        case -68:
                            int i12 = (bArr[i9 + 2] & 255) + (bArr[i10] << 8);
                            this.f5918c = i9 + 3;
                            return i12;
                        case -67:
                            this.f5918c = i9 + 2;
                            return bArr[i10];
                        case -66:
                            long j10 = (bArr[i9 + 8] & 255) + ((bArr[i9 + 7] & 255) << 8) + ((bArr[i9 + 6] & 255) << 16) + ((bArr[i9 + 5] & 255) << 24) + ((bArr[i9 + 4] & 255) << 32) + ((bArr[i9 + 3] & 255) << 40) + ((bArr[i9 + 2] & 255) << 48) + (bArr[i10] << 56);
                            this.f5918c = i9 + 9;
                            return j10;
                        case -65:
                            break;
                        default:
                            if (b2 >= -16 && b2 <= 47) {
                                return b2;
                            }
                            if (b2 >= 48 && b2 <= 63) {
                                int i13 = (b2 - InterfaceC3351j.a.f6101e0) << 8;
                                this.f5918c = i9 + 2;
                                return i13 + (bArr[i10] & 255);
                            }
                            if (b2 >= 64 && b2 <= 71) {
                                int i14 = (b2 + InterfaceC3351j.a.f6072G) << 16;
                                this.f5918c = i9 + 2;
                                int i15 = i14 + ((bArr[i10] & 255) << 8);
                                this.f5918c = i9 + 3;
                                return i15 + (bArr[r5] & 255);
                            }
                            if (b2 >= -40 && b2 <= -17) {
                                return b2 + 32;
                            }
                            if (b2 >= -56 && b2 <= -41) {
                                int i16 = (b2 + InterfaceC3351j.a.f6099d0) << 8;
                                this.f5918c = i9 + 2;
                                return i16 + (bArr[i10] & 255);
                            }
                            if (b2 >= -64 && b2 <= -57) {
                                this.f5918c = i9 + 2;
                                int i17 = ((b2 + 60) << 16) + ((bArr[i10] & 255) << 8);
                                this.f5918c = i9 + 3;
                                return i17 + (bArr[r5] & 255);
                            }
                            if (b2 < 73 || b2 > 120) {
                                throw new JSONException("TODO : " + C3347i.m7273M(b2));
                            }
                            int i18 = b2 - 73;
                            String str4 = new String(bArr, i10, i18, StandardCharsets.ISO_8859_1);
                            this.f5918c += i18;
                            return str4.indexOf(46) == -1 ? new BigInteger(str4).intValue() : new BigDecimal(str4).intValue();
                    }
            }
        }
        int i19 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
        this.f5918c = i9 + 5;
        return i19;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: t2 */
    public byte[] mo6872t2() {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: u2 */
    public boolean mo6875u2() {
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        if (bArr[i9] != -81) {
            return false;
        }
        this.f5918c = i9 + 1;
        return true;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: v2 */
    public Instant mo6879v2() {
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        this.f5918c = i9 + 1;
        byte b2 = bArr[i9];
        if (b2 != -66) {
            switch (b2) {
                case -85:
                    break;
                case -84:
                    return Instant.ofEpochSecond(mo6885x2(), 0L);
                case -83:
                    return Instant.ofEpochSecond(mo6885x2() * 60, 0L);
                case -82:
                    return Instant.ofEpochSecond(mo6890z2(), mo6885x2());
                default:
                    throw new UnsupportedOperationException();
            }
        }
        return Instant.ofEpochMilli(mo6890z2());
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: x2 */
    public int mo6885x2() {
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        int i10 = i9 + 1;
        this.f5918c = i10;
        byte b2 = bArr[i9];
        if (b2 >= -16 && b2 <= 47) {
            return b2;
        }
        if (b2 >= 48 && b2 <= 63) {
            int i11 = (b2 - InterfaceC3351j.a.f6101e0) << 8;
            this.f5918c = i9 + 2;
            return i11 + (bArr[i10] & 255);
        }
        if (b2 >= 64 && b2 <= 71) {
            int i12 = (b2 + InterfaceC3351j.a.f6072G) << 16;
            int i13 = i9 + 2;
            this.f5918c = i13;
            int i14 = i12 + ((bArr[i10] & 255) << 8);
            this.f5918c = i9 + 3;
            return i14 + (bArr[i13] & 255);
        }
        if (b2 >= -40 && b2 <= -17) {
            return b2 + 32;
        }
        if (b2 >= -56 && b2 <= -41) {
            int i15 = (b2 + InterfaceC3351j.a.f6099d0) << 8;
            this.f5918c = i9 + 2;
            return i15 + (bArr[i10] & 255);
        }
        if (b2 >= -64 && b2 <= -57) {
            int i16 = i9 + 2;
            this.f5918c = i16;
            int i17 = ((b2 + 60) << 16) + ((bArr[i10] & 255) << 8);
            this.f5918c = i9 + 3;
            return i17 + (bArr[i16] & 255);
        }
        if (b2 != -84 && b2 != -83) {
            if (b2 == -71) {
                int iMo6885x2 = mo6885x2();
                BigInteger bigIntegerMo6825g2 = mo6825g2();
                return (iMo6885x2 == 0 ? new BigDecimal(bigIntegerMo6825g2) : new BigDecimal(bigIntegerMo6825g2, iMo6885x2)).intValue();
            }
            if (b2 != 72) {
                if (b2 == 124) {
                    int iMo6885x22 = mo6885x2();
                    String str = new String(this.f6051N, this.f5918c, iMo6885x22, StandardCharsets.UTF_16LE);
                    this.f5918c += iMo6885x22;
                    return str.indexOf(46) == -1 ? new BigInteger(str).intValue() : new BigDecimal(str).intValue();
                }
                if (b2 == 121) {
                    int iMo6885x23 = mo6885x2();
                    String str2 = new String(this.f6051N, this.f5918c, iMo6885x23, StandardCharsets.US_ASCII);
                    this.f5918c += iMo6885x23;
                    return str2.indexOf(46) == -1 ? new BigInteger(str2).intValue() : new BigDecimal(str2).intValue();
                }
                if (b2 == 122) {
                    int iMo6885x24 = mo6885x2();
                    String str3 = new String(this.f6051N, this.f5918c, iMo6885x24, StandardCharsets.UTF_8);
                    this.f5918c += iMo6885x24;
                    return str3.indexOf(46) == -1 ? new BigInteger(str3).intValue() : new BigDecimal(str3).intValue();
                }
                switch (b2) {
                    case -81:
                        this.f5923h = true;
                        return 0;
                    case -80:
                    case -78:
                        return 0;
                    case -79:
                    case -77:
                        return 1;
                    case -76:
                        return (int) mo6890z2();
                    case -75:
                        this.f5918c = i9;
                        return (int) mo6846m2();
                    case -74:
                        return mo6885x2();
                    case -73:
                        int i18 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
                        this.f5918c = i9 + 5;
                        return (int) Float.intBitsToFloat(i18);
                    default:
                        switch (b2) {
                            case -68:
                                int i19 = (bArr[i9 + 2] & 255) + (bArr[i10] << 8);
                                this.f5918c = i9 + 3;
                                return i19;
                            case -67:
                                this.f5918c = i9 + 2;
                                return bArr[i10];
                            case -66:
                                long j9 = (bArr[i9 + 8] & 255) + ((bArr[i9 + 7] & 255) << 8) + ((bArr[i9 + 6] & 255) << 16) + ((bArr[i9 + 5] & 255) << 24) + ((bArr[i9 + 4] & 255) << 32) + ((bArr[i9 + 3] & 255) << 40) + ((bArr[i9 + 2] & 255) << 48) + (bArr[i10] << 56);
                                this.f5918c = i9 + 9;
                                return (int) j9;
                            case -65:
                                break;
                            default:
                                if (b2 >= 73 && b2 <= 120) {
                                    int i20 = b2 - 73;
                                    String str4 = new String(bArr, i10, i20, StandardCharsets.ISO_8859_1);
                                    this.f5918c += i20;
                                    return str4.indexOf(46) == -1 ? new BigInteger(str4).intValue() : new BigDecimal(str4).intValue();
                                }
                                throw new JSONException("readInt32Value not support " + C3347i.m7273M(b2) + ", offset " + this.f5918c + "/" + this.f6051N.length);
                        }
                }
            }
        }
        int i21 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
        this.f5918c = i9 + 5;
        return i21;
    }

    /* renamed from: y3 */
    public String m7303y3(byte b2) {
        String strMo6819e3;
        StringBuilder sb = new StringBuilder();
        sb.append(C3347i.m7273M(b2));
        if (mo6800Z0()) {
            int i9 = this.f5918c;
            this.f5918c = i9 - 1;
            try {
                strMo6819e3 = mo6819e3();
            } catch (Throwable unused) {
                strMo6819e3 = null;
            }
            if (strMo6819e3 != null) {
                sb.append(' ');
                sb.append(strMo6819e3);
            }
            this.f5918c = i9;
        }
        sb.append(", offset ");
        sb.append(this.f5918c);
        sb.append('/');
        sb.append(this.f6051N.length);
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x008b A[RETURN] */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: z0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo6889z0() {
        long j9;
        long j10;
        int i9 = this.f6057T;
        int i10 = 0;
        if (C3359l.f6161f) {
            long j11 = 0;
            int i11 = 0;
            while (i11 < this.f6055R) {
                byte[] bArr = this.f6051N;
                byte b2 = bArr[i9];
                if (b2 < 0 || i11 >= 8 || (i11 == 0 && bArr[this.f6057T] == 0)) {
                    i9 = this.f6057T;
                    j11 = 0;
                    if (j11 != 0) {
                        return j11;
                    }
                } else {
                    if ((b2 != 95 && b2 != 45) || bArr[i9 + 1] == b2) {
                        if (b2 >= 65 && b2 <= 90) {
                            b2 = (byte) (b2 + 32);
                        }
                        switch (i11) {
                            case 0:
                                j11 = b2;
                                break;
                            case 1:
                                j9 = b2 << 8;
                                j10 = 255;
                                j11 = (j11 & j10) + j9;
                                break;
                            case 2:
                                j9 = b2 << InterfaceC3351j.a.f6093a0;
                                j10 = 65535;
                                j11 = (j11 & j10) + j9;
                                break;
                            case 3:
                                j9 = b2 << 24;
                                j10 = 16777215;
                                j11 = (j11 & j10) + j9;
                                break;
                            case 4:
                                j9 = b2 << 32;
                                j10 = 4294967295L;
                                j11 = (j11 & j10) + j9;
                                break;
                            case 5:
                                j9 = b2 << 40;
                                j10 = 1099511627775L;
                                j11 = (j11 & j10) + j9;
                                break;
                            case 6:
                                j9 = b2 << 48;
                                j10 = 281474976710655L;
                                j11 = (j11 & j10) + j9;
                                break;
                            case 7:
                                j9 = b2 << 56;
                                j10 = 72057594037927935L;
                                j11 = (j11 & j10) + j9;
                                break;
                        }
                        i11++;
                    }
                    i9++;
                }
            }
            if (j11 != 0) {
            }
        }
        long j12 = -3750763034362895579L;
        while (i10 < this.f6055R) {
            int i12 = i9 + 1;
            byte b10 = this.f6051N[i9];
            if (b10 >= 65 && b10 <= 90) {
                b10 = (byte) (b10 + 32);
            }
            if (b10 != 95 && b10 != 45) {
                j12 = (b10 ^ j12) * 1099511628211L;
            }
            i10++;
            i9 = i12;
        }
        return j12;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01bf  */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: z2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo6890z2() {
        long j9;
        long j10;
        this.f5923h = false;
        byte[] bArr = this.f6051N;
        int i9 = this.f5918c;
        int i10 = i9 + 1;
        this.f5918c = i10;
        byte b2 = bArr[i9];
        if (b2 >= -16 && b2 <= 47) {
            return b2;
        }
        if (b2 >= -40 && b2 <= -17) {
            return (b2 - InterfaceC3351j.a.f6086U) - 8;
        }
        if (b2 >= 48 && b2 <= 63) {
            int i11 = (b2 - InterfaceC3351j.a.f6101e0) << 8;
            this.f5918c = i9 + 2;
            return i11 + (bArr[i10] & 255);
        }
        if (b2 >= -56 && b2 <= -41) {
            int i12 = (b2 + InterfaceC3351j.a.f6099d0) << 8;
            this.f5918c = i9 + 2;
            return i12 + (bArr[i10] & 255);
        }
        if (b2 >= -64 && b2 <= -57) {
            this.f5918c = i9 + 2;
            int i13 = ((b2 + 60) << 16) + ((bArr[i10] & 255) << 8);
            this.f5918c = i9 + 3;
            return i13 + (bArr[r5] & 255);
        }
        if (b2 >= 64 && b2 <= 71) {
            int i14 = (b2 + InterfaceC3351j.a.f6072G) << 16;
            this.f5918c = i9 + 2;
            int i15 = i14 + ((bArr[i10] & 255) << 8);
            this.f5918c = i9 + 3;
            return i15 + (bArr[r5] & 255);
        }
        if (b2 == -71) {
            int iMo6885x2 = mo6885x2();
            BigInteger bigIntegerMo6825g2 = mo6825g2();
            return (iMo6885x2 == 0 ? new BigDecimal(bigIntegerMo6825g2) : new BigDecimal(bigIntegerMo6825g2, iMo6885x2)).longValue();
        }
        if (b2 != 72) {
            if (b2 == 124) {
                int iMo6885x22 = mo6885x2();
                String str = new String(this.f6051N, this.f5918c, iMo6885x22, StandardCharsets.UTF_16LE);
                this.f5918c += iMo6885x22;
                return str.indexOf(46) == -1 ? new BigInteger(str).intValue() : new BigDecimal(str).intValue();
            }
            if (b2 == 121) {
                int iMo6885x23 = mo6885x2();
                String str2 = new String(this.f6051N, this.f5918c, iMo6885x23, StandardCharsets.US_ASCII);
                this.f5918c += iMo6885x23;
                return str2.indexOf(46) == -1 ? new BigInteger(str2).intValue() : new BigDecimal(str2).intValue();
            }
            if (b2 == 122) {
                int iMo6885x24 = mo6885x2();
                String str3 = new String(this.f6051N, this.f5918c, iMo6885x24, StandardCharsets.UTF_8);
                this.f5918c += iMo6885x24;
                return str3.indexOf(46) == -1 ? new BigInteger(str3).intValue() : new BigDecimal(str3).intValue();
            }
            switch (b2) {
                case -85:
                    long j11 = (bArr[i9 + 8] & 255) + ((bArr[i9 + 7] & 255) << 8) + ((bArr[i9 + 6] & 255) << 16) + ((bArr[i9 + 5] & 255) << 24) + ((bArr[i9 + 4] & 255) << 32) + ((bArr[i9 + 3] & 255) << 40) + ((bArr[i9 + 2] & 255) << 48) + (bArr[i10] << 56);
                    this.f5918c = i9 + 9;
                    return j11;
                case -84:
                    j9 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
                    this.f5918c = i9 + 5;
                    j10 = 1000;
                    return j9 * j10;
                case -83:
                    j9 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
                    this.f5918c = i9 + 5;
                    j10 = 60000;
                    return j9 * j10;
                default:
                    switch (b2) {
                        case -81:
                            this.f5923h = true;
                            return 0L;
                        case -80:
                        case -78:
                            return 0L;
                        case -79:
                        case -77:
                            return 1L;
                        case -76:
                            return mo6890z2();
                        case -75:
                            this.f5918c = i9;
                            return (long) mo6846m2();
                        case -74:
                            return mo6885x2();
                        case -73:
                            int i16 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
                            this.f5918c = i9 + 5;
                            return (long) Float.intBitsToFloat(i16);
                        default:
                            switch (b2) {
                                case -68:
                                    int i17 = (bArr[i9 + 2] & 255) + (bArr[i10] << 8);
                                    this.f5918c = i9 + 3;
                                    return i17;
                                case -67:
                                    this.f5918c = i9 + 2;
                                    return bArr[i10];
                                case -66:
                                    break;
                                case -65:
                                    break;
                                default:
                                    if (b2 >= 73 && b2 <= 120) {
                                        int i18 = b2 - 73;
                                        String str4 = new String(bArr, i10, i18, StandardCharsets.ISO_8859_1);
                                        this.f5918c += i18;
                                        return str4.indexOf(46) == -1 ? new BigInteger(str4).longValue() : new BigDecimal(str4).longValue();
                                    }
                                    throw new JSONException("readInt64Value not support " + C3347i.m7273M(b2) + ", offset " + this.f5918c + "/" + this.f6051N.length);
                            }
                    }
            }
        }
        int i19 = (bArr[i9 + 4] & 255) + ((bArr[i9 + 3] & 255) << 8) + ((bArr[i9 + 2] & 255) << 16) + (bArr[i10] << 24);
        this.f5918c = i9 + 5;
        return i19;
    }

    /* renamed from: z3 */
    public int m7304z3() {
        int i9;
        byte b2;
        byte[] bArr = this.f6051N;
        int i10 = this.f5918c;
        int i11 = i10 + 1;
        this.f5918c = i11;
        byte b10 = bArr[i10];
        if (b10 >= -16 && b10 <= 47) {
            return b10;
        }
        if (b10 >= 48 && b10 <= 63) {
            i9 = (b10 + InterfaceC3351j.a.f6083R) << 8;
            this.f5918c = i10 + 2;
            b2 = bArr[i11];
        } else {
            if (b10 < 64 || b10 > 71) {
                if (b10 != 72) {
                    throw new JSONException("not support length type : " + C3347i.m7273M(b10));
                }
                int i12 = i10 + 2;
                this.f5918c = i12;
                int i13 = bArr[i11] << 24;
                int i14 = i10 + 3;
                this.f5918c = i14;
                int i15 = i13 + ((bArr[i12] & 255) << 16);
                int i16 = i10 + 4;
                this.f5918c = i16;
                int i17 = i15 + ((bArr[i14] & 255) << 8);
                this.f5918c = i10 + 5;
                int i18 = i17 + (bArr[i16] & 255);
                if (i18 <= 268435456) {
                    return i18;
                }
                throw new JSONException("input length overflow");
            }
            int i19 = (b10 + InterfaceC3351j.a.f6072G) << 16;
            int i20 = i10 + 2;
            this.f5918c = i20;
            i9 = i19 + ((bArr[i11] & 255) << 8);
            this.f5918c = i10 + 3;
            b2 = bArr[i20];
        }
        return i9 + (b2 & 255);
    }

    public C3349i1(JSONReader.C3311b c3311b, byte[] bArr, int i9, int i10) {
        super(c3311b);
        this.f6059V = System.identityHashCode(Thread.currentThread()) & 3;
        this.f6061X = new long[32];
        this.f6051N = bArr;
        this.f5918c = i9;
        this.f6052O = i10;
        this.f6053P = i9 + i10;
        this.f6060W = c3311b.f5957u;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: b2 */
    public List mo6809b2(Type type) {
        if (mo6857p1()) {
            return null;
        }
        int iMo6859p3 = mo6859p3();
        JSONArray jSONArray = new JSONArray(iMo6859p3);
        for (int i9 = 0; i9 < iMo6859p3; i9++) {
            jSONArray.add(mo6786U1(type));
        }
        return jSONArray;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: p2 */
    public long mo6858p2() {
        return mo6854o2();
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: u0 */
    public String mo6874u0() {
        return mo6751D0();
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: y2 */
    public Long mo6888y2() {
        long jMo6890z2 = mo6890z2();
        if (this.f5923h) {
            return null;
        }
        return Long.valueOf(jMo6890z2);
    }
}
