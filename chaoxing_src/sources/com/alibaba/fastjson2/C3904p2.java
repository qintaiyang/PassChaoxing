package com.alibaba.fastjson2;

import anet.channel.util.ErrorConstant;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4279x;
import com.alibaba.fastjson2.util.C4281z;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p1035w1.InterfaceC41010o2;
import p593g1.C33205a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.p2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3904p2 extends JSONWriter {

    /* renamed from: t */
    public static final BigInteger f7941t = BigInteger.valueOf(Long.MIN_VALUE);

    /* renamed from: u */
    public static final BigInteger f7942u = BigInteger.valueOf(Long.MAX_VALUE);

    /* renamed from: o */
    public final int f7943o;

    /* renamed from: p */
    public byte[] f7944p;

    /* renamed from: q */
    public InterfaceC4233u2 f7945q;

    /* renamed from: r */
    public C33205a f7946r;

    /* renamed from: s */
    public int f7947s;

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: A0 */
    public boolean mo10219A0() {
        return false;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: w0 */
    public boolean mo10326w0() {
        return true;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: z0 */
    public boolean mo10335z0() {
        return false;
    }

    public C3904p2(JSONWriter.C3839a c3839a, InterfaceC4233u2 interfaceC4233u2) {
        super(c3839a, StandardCharsets.UTF_8);
        int iIdentityHashCode = System.identityHashCode(Thread.currentThread()) & 3;
        this.f7943o = iIdentityHashCode;
        this.f7944p = C3885l.m10598b(iIdentityHashCode);
        this.f7945q = interfaceC4233u2;
    }

    /* renamed from: A2 */
    public static int m10647A2(int i11) {
        if (i11 >= -16 && i11 <= 47) {
            return 1;
        }
        if (i11 < -2048 || i11 > 2047) {
            return (i11 < -262144 || i11 > 262143) ? 5 : 3;
        }
        return 2;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: A1 */
    public void mo10220A1(int i11, int i12, int i13) {
        throw new JSONException("unsupported operation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: B1 */
    public void mo10222B1(int i11, int i12, int i13) {
        throw new JSONException("unsupported operation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: C1 */
    public void mo10224C1(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            mo10277g2();
            return;
        }
        BigInteger bigIntegerUnscaledValue = bigDecimal.unscaledValue();
        int iScale = bigDecimal.scale();
        if (iScale == 0 && bigIntegerUnscaledValue.compareTo(f7941t) >= 0 && bigIntegerUnscaledValue.compareTo(f7942u) <= 0) {
            m10648z2(this.f7700g + 1);
            byte[] bArr = this.f7944p;
            int i11 = this.f7700g;
            this.f7700g = i11 + 1;
            bArr[i11] = InterfaceC3877j.a.f7793C;
            mo10246Q1(bigIntegerUnscaledValue.longValue());
            return;
        }
        m10648z2(this.f7700g + 1);
        byte[] bArr2 = this.f7944p;
        int i12 = this.f7700g;
        this.f7700g = i12 + 1;
        bArr2[i12] = InterfaceC3877j.a.f7795D;
        mo10244O1(iScale);
        m10300o1(bigIntegerUnscaledValue);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: D */
    public byte[] mo10225D(Charset charset) {
        throw new JSONException("not support operator");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: E1 */
    public void mo10229E1(double d11) {
        if (d11 == 0.0d) {
            m10648z2(this.f7700g + 1);
            byte[] bArr = this.f7944p;
            int i11 = this.f7700g;
            this.f7700g = i11 + 1;
            bArr[i11] = -78;
            return;
        }
        if (d11 == 1.0d) {
            m10648z2(this.f7700g + 1);
            byte[] bArr2 = this.f7944p;
            int i12 = this.f7700g;
            this.f7700g = i12 + 1;
            bArr2[i12] = -77;
            return;
        }
        if (d11 >= -2.147483648E9d && d11 <= 2.147483647E9d) {
            long j11 = (long) d11;
            if (j11 == d11) {
                m10648z2(this.f7700g + 1);
                byte[] bArr3 = this.f7944p;
                int i13 = this.f7700g;
                this.f7700g = i13 + 1;
                bArr3[i13] = InterfaceC3877j.a.f7867y;
                mo10246Q1(j11);
                return;
            }
        }
        m10648z2(this.f7700g + 9);
        byte[] bArr4 = this.f7944p;
        int i14 = this.f7700g;
        this.f7700g = i14 + 1;
        bArr4[i14] = InterfaceC3877j.a.f7869z;
        long jDoubleToLongBits = Double.doubleToLongBits(d11);
        byte[] bArr5 = this.f7944p;
        int i15 = this.f7700g;
        int i16 = i15 + 1;
        this.f7700g = i16;
        bArr5[i15] = (byte) (jDoubleToLongBits >>> 56);
        int i17 = i15 + 2;
        this.f7700g = i17;
        bArr5[i16] = (byte) (jDoubleToLongBits >>> 48);
        int i18 = i15 + 3;
        this.f7700g = i18;
        bArr5[i17] = (byte) (jDoubleToLongBits >>> 40);
        int i19 = i15 + 4;
        this.f7700g = i19;
        bArr5[i18] = (byte) (jDoubleToLongBits >>> 32);
        int i21 = i15 + 5;
        this.f7700g = i21;
        bArr5[i19] = (byte) (jDoubleToLongBits >>> 24);
        int i22 = i15 + 6;
        this.f7700g = i22;
        bArr5[i21] = (byte) (jDoubleToLongBits >>> 16);
        int i23 = i15 + 7;
        this.f7700g = i23;
        bArr5[i22] = (byte) (jDoubleToLongBits >>> 8);
        this.f7700g = i15 + 8;
        bArr5[i23] = (byte) jDoubleToLongBits;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: F1 */
    public void mo10231F1(double[] dArr) {
        if (dArr == null) {
            mo10277g2();
            return;
        }
        mo10270e1(dArr.length);
        for (double d11 : dArr) {
            mo10229E1(d11);
        }
        mo10278h();
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: H1 */
    public void mo10235H1(Enum r82) {
        if (r82 == null) {
            mo10277g2();
            return;
        }
        long j11 = this.f7694a.f7718k;
        if ((JSONWriter.Feature.WriteEnumUsingToString.mask & j11) != 0) {
            mo10305p2(r82.toString());
            return;
        }
        if ((j11 & JSONWriter.Feature.WriteEnumsUsingName.mask) != 0) {
            mo10305p2(r82.name());
            return;
        }
        int iOrdinal = r82.ordinal();
        if (iOrdinal < -16 || iOrdinal > 47) {
            mo10244O1(iOrdinal);
            return;
        }
        int i11 = this.f7700g;
        byte[] bArr = this.f7944p;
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
            this.f7944p = Arrays.copyOf(bArr, i12);
        }
        byte[] bArr2 = this.f7944p;
        int i14 = this.f7700g;
        this.f7700g = i14 + 1;
        bArr2[i14] = (byte) iOrdinal;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: I1 */
    public void mo10237I1(float f11) {
        if (f11 >= -262144.0f && f11 <= 262143.0f) {
            int i11 = (int) f11;
            if (i11 == f11) {
                m10648z2(this.f7700g + 1);
                byte[] bArr = this.f7944p;
                int i12 = this.f7700g;
                this.f7700g = i12 + 1;
                bArr[i12] = InterfaceC3877j.a.f7789A;
                mo10244O1(i11);
                return;
            }
        }
        m10648z2(this.f7700g + 5);
        byte[] bArr2 = this.f7944p;
        int i13 = this.f7700g;
        this.f7700g = i13 + 1;
        bArr2[i13] = InterfaceC3877j.a.f7791B;
        int iFloatToIntBits = Float.floatToIntBits(f11);
        byte[] bArr3 = this.f7944p;
        int i14 = this.f7700g;
        int i15 = i14 + 1;
        this.f7700g = i15;
        bArr3[i14] = (byte) (iFloatToIntBits >>> 24);
        int i16 = i14 + 2;
        this.f7700g = i16;
        bArr3[i15] = (byte) (iFloatToIntBits >>> 16);
        int i17 = i14 + 3;
        this.f7700g = i17;
        bArr3[i16] = (byte) (iFloatToIntBits >>> 8);
        this.f7700g = i14 + 4;
        bArr3[i17] = (byte) iFloatToIntBits;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: J1 */
    public void mo10239J1(float[] fArr) {
        if (fArr == null) {
            mo10277g2();
            return;
        }
        mo10270e1(fArr.length);
        for (float f11 : fArr) {
            mo10237I1(f11);
        }
        mo10278h();
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: K1 */
    public void mo10240K1(byte[] bArr) {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: L1 */
    public void mo10241L1(Instant instant) {
        if (instant == null) {
            mo10277g2();
            return;
        }
        m10648z2(this.f7700g + 1);
        byte[] bArr = this.f7944p;
        int i11 = this.f7700g;
        this.f7700g = i11 + 1;
        bArr[i11] = InterfaceC3877j.a.f7855s;
        long epochSecond = instant.getEpochSecond();
        int nano = instant.getNano();
        mo10246Q1(epochSecond);
        mo10244O1(nano);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: M1 */
    public void mo10242M1(short s11) {
        int i11 = this.f7700g + 3;
        byte[] bArr = this.f7944p;
        if (i11 - bArr.length > 0) {
            int length = bArr.length;
            int i12 = length + (length >> 1);
            if (i12 - i11 >= 0) {
                i11 = i12;
            }
            if (i11 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7944p = Arrays.copyOf(bArr, i11);
        }
        byte[] bArr2 = this.f7944p;
        int i13 = this.f7700g;
        int i14 = i13 + 1;
        this.f7700g = i14;
        bArr2[i13] = InterfaceC3877j.a.f7799G;
        int i15 = i13 + 2;
        this.f7700g = i15;
        bArr2[i14] = (byte) (s11 >>> 8);
        this.f7700g = i13 + 3;
        bArr2[i15] = (byte) s11;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: N1 */
    public void mo10243N1(short[] sArr) {
        if (sArr == null) {
            mo10277g2();
            return;
        }
        mo10270e1(sArr.length);
        for (short s11 : sArr) {
            mo10244O1(s11);
        }
        mo10278h();
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: O1 */
    public void mo10244O1(int i11) {
        if (i11 >= -16 && i11 <= 47) {
            int i12 = this.f7700g;
            byte[] bArr = this.f7944p;
            if (i12 == bArr.length) {
                int i13 = i12 + 1;
                int length = bArr.length;
                int i14 = length + (length >> 1);
                if (i14 - i13 >= 0) {
                    i13 = i14;
                }
                if (i13 - this.f7706m > 0) {
                    throw new OutOfMemoryError();
                }
                this.f7944p = Arrays.copyOf(bArr, i13);
            }
            byte[] bArr2 = this.f7944p;
            int i15 = this.f7700g;
            this.f7700g = i15 + 1;
            bArr2[i15] = (byte) i11;
            return;
        }
        if (i11 >= -2048 && i11 <= 2047) {
            int i16 = this.f7700g + 2;
            byte[] bArr3 = this.f7944p;
            if (i16 - bArr3.length > 0) {
                int length2 = bArr3.length;
                int i17 = length2 + (length2 >> 1);
                if (i17 - i16 >= 0) {
                    i16 = i17;
                }
                if (i16 - this.f7706m > 0) {
                    throw new OutOfMemoryError();
                }
                this.f7944p = Arrays.copyOf(bArr3, i16);
            }
            byte[] bArr4 = this.f7944p;
            int i18 = this.f7700g;
            int i19 = i18 + 1;
            this.f7700g = i19;
            bArr4[i18] = (byte) ((i11 >> 8) + 56);
            this.f7700g = i18 + 2;
            bArr4[i19] = (byte) i11;
            return;
        }
        if (i11 >= -262144 && i11 <= 262143) {
            int i21 = this.f7700g + 3;
            byte[] bArr5 = this.f7944p;
            if (i21 - bArr5.length > 0) {
                int length3 = bArr5.length;
                int i22 = length3 + (length3 >> 1);
                if (i22 - i21 >= 0) {
                    i21 = i22;
                }
                if (i21 - this.f7706m > 0) {
                    throw new OutOfMemoryError();
                }
                this.f7944p = Arrays.copyOf(bArr5, i21);
            }
            byte[] bArr6 = this.f7944p;
            int i23 = this.f7700g;
            int i24 = i23 + 1;
            this.f7700g = i24;
            bArr6[i23] = (byte) ((i11 >> 16) + 68);
            int i25 = i23 + 2;
            this.f7700g = i25;
            bArr6[i24] = (byte) (i11 >> 8);
            this.f7700g = i23 + 3;
            bArr6[i25] = (byte) i11;
            return;
        }
        int i26 = this.f7700g + 5;
        byte[] bArr7 = this.f7944p;
        if (i26 - bArr7.length > 0) {
            int length4 = bArr7.length;
            int i27 = length4 + (length4 >> 1);
            if (i27 - i26 >= 0) {
                i26 = i27;
            }
            if (i26 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7944p = Arrays.copyOf(bArr7, i26);
        }
        byte[] bArr8 = this.f7944p;
        int i28 = this.f7700g;
        int i29 = i28 + 1;
        this.f7700g = i29;
        bArr8[i28] = InterfaceC3877j.a.f7838j0;
        int i31 = i28 + 2;
        this.f7700g = i31;
        bArr8[i29] = (byte) (i11 >>> 24);
        int i32 = i28 + 3;
        this.f7700g = i32;
        bArr8[i31] = (byte) (i11 >>> 16);
        int i33 = i28 + 4;
        this.f7700g = i33;
        bArr8[i32] = (byte) (i11 >>> 8);
        this.f7700g = i28 + 5;
        bArr8[i33] = (byte) i11;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: P1 */
    public void mo10245P1(int[] iArr) {
        if (iArr == null) {
            mo10294m1();
            return;
        }
        int length = iArr.length;
        this.f7699f++;
        int i11 = this.f7700g;
        byte[] bArr = this.f7944p;
        if (i11 == bArr.length) {
            int i12 = i11 + 1;
            int length2 = bArr.length;
            int i13 = length2 + (length2 >> 1);
            if (i13 - i12 >= 0) {
                i12 = i13;
            }
            if (i12 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7944p = Arrays.copyOf(bArr, i12);
        }
        if (length <= 15) {
            byte[] bArr2 = this.f7944p;
            int i14 = this.f7700g;
            this.f7700g = i14 + 1;
            bArr2[i14] = (byte) (length + ErrorConstant.ERROR_GET_PROCESS_NULL);
        } else {
            byte[] bArr3 = this.f7944p;
            int i15 = this.f7700g;
            this.f7700g = i15 + 1;
            bArr3[i15] = -92;
            mo10244O1(length);
        }
        for (int i16 : iArr) {
            if (i16 >= -16 && i16 <= 47) {
                int i17 = this.f7700g;
                byte[] bArr4 = this.f7944p;
                if (i17 == bArr4.length) {
                    int i18 = i17 + 1;
                    int length3 = bArr4.length;
                    int i19 = length3 + (length3 >> 1);
                    if (i19 - i18 >= 0) {
                        i18 = i19;
                    }
                    if (i18 - this.f7706m > 0) {
                        throw new OutOfMemoryError();
                    }
                    this.f7944p = Arrays.copyOf(bArr4, i18);
                }
                byte[] bArr5 = this.f7944p;
                int i21 = this.f7700g;
                this.f7700g = i21 + 1;
                bArr5[i21] = (byte) i16;
            } else if (i16 >= -2048 && i16 <= 2047) {
                int i22 = this.f7700g + 2;
                byte[] bArr6 = this.f7944p;
                if (i22 - bArr6.length > 0) {
                    int length4 = bArr6.length;
                    int i23 = length4 + (length4 >> 1);
                    if (i23 - i22 >= 0) {
                        i22 = i23;
                    }
                    if (i22 - this.f7706m > 0) {
                        throw new OutOfMemoryError();
                    }
                    this.f7944p = Arrays.copyOf(bArr6, i22);
                }
                byte[] bArr7 = this.f7944p;
                int i24 = this.f7700g;
                int i25 = i24 + 1;
                this.f7700g = i25;
                bArr7[i24] = (byte) ((i16 >> 8) + 56);
                this.f7700g = i24 + 2;
                bArr7[i25] = (byte) i16;
            } else if (i16 < -262144 || i16 > 262143) {
                int i26 = this.f7700g + 5;
                byte[] bArr8 = this.f7944p;
                if (i26 - bArr8.length > 0) {
                    int length5 = bArr8.length;
                    int i27 = length5 + (length5 >> 1);
                    if (i27 - i26 >= 0) {
                        i26 = i27;
                    }
                    if (i26 - this.f7706m > 0) {
                        throw new OutOfMemoryError();
                    }
                    this.f7944p = Arrays.copyOf(bArr8, i26);
                }
                byte[] bArr9 = this.f7944p;
                int i28 = this.f7700g;
                int i29 = i28 + 1;
                this.f7700g = i29;
                bArr9[i28] = InterfaceC3877j.a.f7838j0;
                int i31 = i28 + 2;
                this.f7700g = i31;
                bArr9[i29] = (byte) (i16 >>> 24);
                int i32 = i28 + 3;
                this.f7700g = i32;
                bArr9[i31] = (byte) (i16 >>> 16);
                int i33 = i28 + 4;
                this.f7700g = i33;
                bArr9[i32] = (byte) (i16 >>> 8);
                this.f7700g = i28 + 5;
                bArr9[i33] = (byte) i16;
            } else {
                int i34 = this.f7700g + 3;
                byte[] bArr10 = this.f7944p;
                if (i34 - bArr10.length > 0) {
                    int length6 = bArr10.length;
                    int i35 = length6 + (length6 >> 1);
                    if (i35 - i34 >= 0) {
                        i34 = i35;
                    }
                    if (i34 - this.f7706m > 0) {
                        throw new OutOfMemoryError();
                    }
                    this.f7944p = Arrays.copyOf(bArr10, i34);
                }
                byte[] bArr11 = this.f7944p;
                int i36 = this.f7700g;
                int i37 = i36 + 1;
                this.f7700g = i37;
                bArr11[i36] = (byte) ((i16 >> 16) + 68);
                int i38 = i36 + 2;
                this.f7700g = i38;
                bArr11[i37] = (byte) (i16 >> 8);
                this.f7700g = i36 + 3;
                bArr11[i38] = (byte) i16;
            }
        }
        this.f7699f--;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: Q1 */
    public void mo10246Q1(long j11) {
        if (j11 >= -8 && j11 <= 15) {
            int i11 = this.f7700g;
            byte[] bArr = this.f7944p;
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
                this.f7944p = Arrays.copyOf(bArr, i12);
            }
            byte[] bArr2 = this.f7944p;
            int i14 = this.f7700g;
            this.f7700g = i14 + 1;
            bArr2[i14] = (byte) (j11 - 32);
            return;
        }
        if (j11 >= -2048 && j11 <= 2047) {
            int i15 = this.f7700g + 2;
            byte[] bArr3 = this.f7944p;
            if (i15 - bArr3.length > 0) {
                int length2 = bArr3.length;
                int i16 = length2 + (length2 >> 1);
                if (i16 - i15 >= 0) {
                    i15 = i16;
                }
                if (i15 - this.f7706m > 0) {
                    throw new OutOfMemoryError();
                }
                this.f7944p = Arrays.copyOf(bArr3, i15);
            }
            byte[] bArr4 = this.f7944p;
            int i17 = this.f7700g;
            int i18 = i17 + 1;
            this.f7700g = i18;
            bArr4[i17] = (byte) ((j11 >> 8) - 48);
            this.f7700g = i17 + 2;
            bArr4[i18] = (byte) j11;
            return;
        }
        if (j11 >= -262144 && j11 <= 262143) {
            int i19 = this.f7700g + 3;
            byte[] bArr5 = this.f7944p;
            if (i19 - bArr5.length > 0) {
                int length3 = bArr5.length;
                int i21 = length3 + (length3 >> 1);
                if (i21 - i19 >= 0) {
                    i19 = i21;
                }
                if (i19 - this.f7706m > 0) {
                    throw new OutOfMemoryError();
                }
                this.f7944p = Arrays.copyOf(bArr5, i19);
            }
            byte[] bArr6 = this.f7944p;
            int i22 = this.f7700g;
            int i23 = i22 + 1;
            this.f7700g = i23;
            bArr6[i22] = (byte) ((j11 >> 16) - 60);
            int i24 = i22 + 2;
            this.f7700g = i24;
            bArr6[i23] = (byte) (j11 >> 8);
            this.f7700g = i22 + 3;
            bArr6[i24] = (byte) j11;
            return;
        }
        if (j11 >= -2147483648L && j11 <= 2147483647L) {
            int i25 = this.f7700g + 5;
            byte[] bArr7 = this.f7944p;
            if (i25 - bArr7.length > 0) {
                int length4 = bArr7.length;
                int i26 = length4 + (length4 >> 1);
                if (i26 - i25 >= 0) {
                    i25 = i26;
                }
                if (i25 - this.f7706m > 0) {
                    throw new OutOfMemoryError();
                }
                this.f7944p = Arrays.copyOf(bArr7, i25);
            }
            byte[] bArr8 = this.f7944p;
            int i27 = this.f7700g;
            int i28 = i27 + 1;
            this.f7700g = i28;
            bArr8[i27] = InterfaceC3877j.a.f7802J;
            int i29 = i27 + 2;
            this.f7700g = i29;
            bArr8[i28] = (byte) (j11 >>> 24);
            int i31 = i27 + 3;
            this.f7700g = i31;
            bArr8[i29] = (byte) (j11 >>> 16);
            int i32 = i27 + 4;
            this.f7700g = i32;
            bArr8[i31] = (byte) (j11 >>> 8);
            this.f7700g = i27 + 5;
            bArr8[i32] = (byte) j11;
            return;
        }
        int i33 = this.f7700g + 9;
        byte[] bArr9 = this.f7944p;
        if (i33 - bArr9.length > 0) {
            int length5 = bArr9.length;
            int i34 = length5 + (length5 >> 1);
            if (i34 - i33 >= 0) {
                i33 = i34;
            }
            if (i33 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7944p = Arrays.copyOf(bArr9, i33);
        }
        byte[] bArr10 = this.f7944p;
        int i35 = this.f7700g;
        int i36 = i35 + 1;
        this.f7700g = i36;
        bArr10[i35] = InterfaceC3877j.a.f7801I;
        int i37 = i35 + 2;
        this.f7700g = i37;
        bArr10[i36] = (byte) (j11 >>> 56);
        int i38 = i35 + 3;
        this.f7700g = i38;
        bArr10[i37] = (byte) (j11 >>> 48);
        int i39 = i35 + 4;
        this.f7700g = i39;
        bArr10[i38] = (byte) (j11 >>> 40);
        int i41 = i35 + 5;
        this.f7700g = i41;
        bArr10[i39] = (byte) (j11 >>> 32);
        int i42 = i35 + 6;
        this.f7700g = i42;
        bArr10[i41] = (byte) (j11 >>> 24);
        int i43 = i35 + 7;
        this.f7700g = i43;
        bArr10[i42] = (byte) (j11 >>> 16);
        int i44 = i35 + 8;
        this.f7700g = i44;
        bArr10[i43] = (byte) (j11 >>> 8);
        this.f7700g = i35 + 9;
        bArr10[i44] = (byte) j11;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: R1 */
    public void mo10247R1(long[] jArr) {
        if (jArr == null) {
            mo10294m1();
            return;
        }
        int length = jArr.length;
        this.f7699f++;
        int i11 = this.f7700g;
        byte[] bArr = this.f7944p;
        if (i11 == bArr.length) {
            int i12 = i11 + 1;
            int length2 = bArr.length;
            int i13 = length2 + (length2 >> 1);
            if (i13 - i12 >= 0) {
                i12 = i13;
            }
            if (i12 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7944p = Arrays.copyOf(bArr, i12);
        }
        if (length <= 15) {
            byte[] bArr2 = this.f7944p;
            int i14 = this.f7700g;
            this.f7700g = i14 + 1;
            bArr2[i14] = (byte) (length + ErrorConstant.ERROR_GET_PROCESS_NULL);
        } else {
            byte[] bArr3 = this.f7944p;
            int i15 = this.f7700g;
            this.f7700g = i15 + 1;
            bArr3[i15] = -92;
            mo10244O1(length);
        }
        for (long j11 : jArr) {
            if (j11 >= -16 && j11 <= 47) {
                int i16 = this.f7700g;
                byte[] bArr4 = this.f7944p;
                if (i16 == bArr4.length) {
                    int i17 = i16 + 1;
                    int length3 = bArr4.length;
                    int i18 = length3 + (length3 >> 1);
                    if (i18 - i17 >= 0) {
                        i17 = i18;
                    }
                    if (i17 - this.f7706m > 0) {
                        throw new OutOfMemoryError();
                    }
                    this.f7944p = Arrays.copyOf(bArr4, i17);
                }
                byte[] bArr5 = this.f7944p;
                int i19 = this.f7700g;
                this.f7700g = i19 + 1;
                bArr5[i19] = (byte) j11;
            } else if (j11 >= -2048 && j11 <= 2047) {
                int i21 = this.f7700g + 2;
                byte[] bArr6 = this.f7944p;
                if (i21 - bArr6.length > 0) {
                    int length4 = bArr6.length;
                    int i22 = length4 + (length4 >> 1);
                    if (i22 - i21 >= 0) {
                        i21 = i22;
                    }
                    if (i21 - this.f7706m > 0) {
                        throw new OutOfMemoryError();
                    }
                    this.f7944p = Arrays.copyOf(bArr6, i21);
                }
                byte[] bArr7 = this.f7944p;
                int i23 = this.f7700g;
                int i24 = i23 + 1;
                this.f7700g = i24;
                bArr7[i23] = (byte) ((j11 >> 8) - 48);
                this.f7700g = i23 + 2;
                bArr7[i24] = (byte) j11;
            } else if (j11 < -262144 || j11 > 262143) {
                int i25 = this.f7700g + 9;
                byte[] bArr8 = this.f7944p;
                if (i25 - bArr8.length > 0) {
                    int length5 = bArr8.length;
                    int i26 = length5 + (length5 >> 1);
                    if (i26 - i25 >= 0) {
                        i25 = i26;
                    }
                    if (i25 - this.f7706m > 0) {
                        throw new OutOfMemoryError();
                    }
                    this.f7944p = Arrays.copyOf(bArr8, i25);
                }
                byte[] bArr9 = this.f7944p;
                int i27 = this.f7700g;
                int i28 = i27 + 1;
                this.f7700g = i28;
                bArr9[i27] = InterfaceC3877j.a.f7801I;
                int i29 = i27 + 2;
                this.f7700g = i29;
                bArr9[i28] = (byte) (j11 >>> 56);
                int i31 = i27 + 3;
                this.f7700g = i31;
                bArr9[i29] = (byte) (j11 >>> 48);
                int i32 = i27 + 4;
                this.f7700g = i32;
                bArr9[i31] = (byte) (j11 >>> 40);
                int i33 = i27 + 5;
                this.f7700g = i33;
                bArr9[i32] = (byte) (j11 >>> 32);
                int i34 = i27 + 6;
                this.f7700g = i34;
                bArr9[i33] = (byte) (j11 >>> 24);
                int i35 = i27 + 7;
                this.f7700g = i35;
                bArr9[i34] = (byte) (j11 >>> 16);
                int i36 = i27 + 8;
                this.f7700g = i36;
                bArr9[i35] = (byte) (j11 >>> 8);
                this.f7700g = i27 + 9;
                bArr9[i36] = (byte) j11;
            } else {
                int i37 = this.f7700g + 3;
                byte[] bArr10 = this.f7944p;
                if (i37 - bArr10.length > 0) {
                    int length6 = bArr10.length;
                    int i38 = length6 + (length6 >> 1);
                    if (i38 - i37 >= 0) {
                        i37 = i38;
                    }
                    if (i37 - this.f7706m > 0) {
                        throw new OutOfMemoryError();
                    }
                    this.f7944p = Arrays.copyOf(bArr10, i37);
                }
                byte[] bArr11 = this.f7944p;
                int i39 = this.f7700g;
                int i41 = i39 + 1;
                this.f7700g = i41;
                bArr11[i39] = (byte) ((j11 >> 16) - 60);
                int i42 = i39 + 2;
                this.f7700g = i42;
                bArr11[i41] = (byte) (j11 >> 8);
                this.f7700g = i39 + 3;
                bArr11[i42] = (byte) j11;
            }
        }
        this.f7699f--;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: S1 */
    public void mo10248S1(byte b11) {
        int i11 = this.f7700g + 2;
        byte[] bArr = this.f7944p;
        if (i11 - bArr.length > 0) {
            int length = bArr.length;
            int i12 = length + (length >> 1);
            if (i12 - i11 >= 0) {
                i11 = i12;
            }
            if (i11 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7944p = Arrays.copyOf(bArr, i11);
        }
        byte[] bArr2 = this.f7944p;
        int i13 = this.f7700g;
        int i14 = i13 + 1;
        this.f7700g = i14;
        bArr2[i13] = InterfaceC3877j.a.f7800H;
        this.f7700g = i13 + 2;
        bArr2[i14] = b11;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: T1 */
    public void mo10249T1(LocalDate localDate) {
        if (localDate == null) {
            mo10277g2();
            return;
        }
        m10648z2(this.f7700g + 5);
        byte[] bArr = this.f7944p;
        int i11 = this.f7700g;
        this.f7700g = i11 + 1;
        bArr[i11] = InterfaceC3877j.a.f7845n;
        int year = localDate.getYear();
        byte[] bArr2 = this.f7944p;
        int i12 = this.f7700g;
        int i13 = i12 + 1;
        this.f7700g = i13;
        bArr2[i12] = (byte) (year >>> 8);
        int i14 = i12 + 2;
        this.f7700g = i14;
        bArr2[i13] = (byte) year;
        this.f7700g = i12 + 3;
        bArr2[i14] = (byte) localDate.getMonthValue();
        byte[] bArr3 = this.f7944p;
        int i15 = this.f7700g;
        this.f7700g = i15 + 1;
        bArr3[i15] = (byte) localDate.getDayOfMonth();
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: U1 */
    public void mo10250U1(LocalDateTime localDateTime) {
        if (localDateTime == null) {
            mo10277g2();
            return;
        }
        m10648z2(this.f7700g + 8);
        byte[] bArr = this.f7944p;
        int i11 = this.f7700g;
        this.f7700g = i11 + 1;
        bArr[i11] = InterfaceC3877j.a.f7843m;
        int year = localDateTime.getYear();
        byte[] bArr2 = this.f7944p;
        int i12 = this.f7700g;
        int i13 = i12 + 1;
        this.f7700g = i13;
        bArr2[i12] = (byte) (year >>> 8);
        int i14 = i12 + 2;
        this.f7700g = i14;
        bArr2[i13] = (byte) year;
        this.f7700g = i12 + 3;
        bArr2[i14] = (byte) localDateTime.getMonthValue();
        byte[] bArr3 = this.f7944p;
        int i15 = this.f7700g;
        this.f7700g = i15 + 1;
        bArr3[i15] = (byte) localDateTime.getDayOfMonth();
        byte[] bArr4 = this.f7944p;
        int i16 = this.f7700g;
        this.f7700g = i16 + 1;
        bArr4[i16] = (byte) localDateTime.getHour();
        byte[] bArr5 = this.f7944p;
        int i17 = this.f7700g;
        this.f7700g = i17 + 1;
        bArr5[i17] = (byte) localDateTime.getMinute();
        byte[] bArr6 = this.f7944p;
        int i18 = this.f7700g;
        this.f7700g = i18 + 1;
        bArr6[i18] = (byte) localDateTime.getSecond();
        mo10244O1(localDateTime.getNano());
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: V1 */
    public void mo10251V1(LocalTime localTime) {
        if (localTime == null) {
            mo10277g2();
            return;
        }
        m10648z2(this.f7700g + 4);
        byte[] bArr = this.f7944p;
        int i11 = this.f7700g;
        int i12 = i11 + 1;
        this.f7700g = i12;
        bArr[i11] = InterfaceC3877j.a.f7841l;
        this.f7700g = i11 + 2;
        bArr[i12] = (byte) localTime.getHour();
        byte[] bArr2 = this.f7944p;
        int i13 = this.f7700g;
        this.f7700g = i13 + 1;
        bArr2[i13] = (byte) localTime.getMinute();
        byte[] bArr3 = this.f7944p;
        int i14 = this.f7700g;
        this.f7700g = i14 + 1;
        bArr3[i14] = (byte) localTime.getSecond();
        mo10244O1(localTime.getNano());
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: W1 */
    public void mo10252W1(long j11) {
        if (j11 % 1000 == 0) {
            long j12 = j11 / 1000;
            if (j12 >= -2147483648L && j12 <= 2147483647L) {
                int i11 = (int) j12;
                int i12 = this.f7700g + 5;
                byte[] bArr = this.f7944p;
                if (i12 - bArr.length > 0) {
                    int length = bArr.length;
                    int i13 = length + (length >> 1);
                    if (i13 - i12 >= 0) {
                        i12 = i13;
                    }
                    if (i12 - this.f7706m > 0) {
                        throw new OutOfMemoryError();
                    }
                    this.f7944p = Arrays.copyOf(bArr, i12);
                }
                byte[] bArr2 = this.f7944p;
                int i14 = this.f7700g;
                int i15 = i14 + 1;
                this.f7700g = i15;
                bArr2[i14] = InterfaceC3877j.a.f7851q;
                int i16 = i14 + 2;
                this.f7700g = i16;
                bArr2[i15] = (byte) (i11 >>> 24);
                int i17 = i14 + 3;
                this.f7700g = i17;
                bArr2[i16] = (byte) (i11 >>> 16);
                int i18 = i14 + 4;
                this.f7700g = i18;
                bArr2[i17] = (byte) (i11 >>> 8);
                this.f7700g = i14 + 5;
                bArr2[i18] = (byte) i11;
                return;
            }
            if (j12 % 60000 == 0) {
                long j13 = j12 / 60;
                if (j13 >= -2147483648L && j13 <= 2147483647L) {
                    int i19 = (int) j13;
                    int i21 = this.f7700g + 5;
                    byte[] bArr3 = this.f7944p;
                    if (i21 - bArr3.length > 0) {
                        int length2 = bArr3.length;
                        int i22 = length2 + (length2 >> 1);
                        if (i22 - i21 >= 0) {
                            i21 = i22;
                        }
                        if (i21 - this.f7706m > 0) {
                            throw new OutOfMemoryError();
                        }
                        this.f7944p = Arrays.copyOf(bArr3, i21);
                    }
                    byte[] bArr4 = this.f7944p;
                    int i23 = this.f7700g;
                    int i24 = i23 + 1;
                    this.f7700g = i24;
                    bArr4[i23] = InterfaceC3877j.a.f7853r;
                    int i25 = i23 + 2;
                    this.f7700g = i25;
                    bArr4[i24] = (byte) (i19 >>> 24);
                    int i26 = i23 + 3;
                    this.f7700g = i26;
                    bArr4[i25] = (byte) (i19 >>> 16);
                    int i27 = i23 + 4;
                    this.f7700g = i27;
                    bArr4[i26] = (byte) (i19 >>> 8);
                    this.f7700g = i23 + 5;
                    bArr4[i27] = (byte) i19;
                    return;
                }
            }
        }
        int i28 = this.f7700g + 9;
        byte[] bArr5 = this.f7944p;
        if (i28 - bArr5.length > 0) {
            int length3 = bArr5.length;
            int i29 = length3 + (length3 >> 1);
            if (i29 - i28 >= 0) {
                i28 = i29;
            }
            if (i28 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7944p = Arrays.copyOf(bArr5, i28);
        }
        byte[] bArr6 = this.f7944p;
        int i31 = this.f7700g;
        int i32 = i31 + 1;
        this.f7700g = i32;
        bArr6[i31] = InterfaceC3877j.a.f7849p;
        int i33 = i31 + 2;
        this.f7700g = i33;
        bArr6[i32] = (byte) (j11 >>> 56);
        int i34 = i31 + 3;
        this.f7700g = i34;
        bArr6[i33] = (byte) (j11 >>> 48);
        int i35 = i31 + 4;
        this.f7700g = i35;
        bArr6[i34] = (byte) (j11 >>> 40);
        int i36 = i31 + 5;
        this.f7700g = i36;
        bArr6[i35] = (byte) (j11 >>> 32);
        int i37 = i31 + 6;
        this.f7700g = i37;
        bArr6[i36] = (byte) (j11 >>> 24);
        int i38 = i31 + 7;
        this.f7700g = i38;
        bArr6[i37] = (byte) (j11 >>> 16);
        int i39 = i31 + 8;
        this.f7700g = i39;
        bArr6[i38] = (byte) (j11 >>> 8);
        this.f7700g = i31 + 9;
        bArr6[i39] = (byte) j11;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: b2 */
    public void mo10264b2(byte[] bArr) {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C3885l.m10618v(this.f7943o, this.f7944p);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: d1 */
    public void mo10268d1() {
        throw new JSONException("unsupported operation");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00fa  */
    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: d2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo10269d2(byte[] bArr, long j11) {
        int iM134901e;
        boolean z11;
        int iMo10625b;
        InterfaceC4233u2 interfaceC4233u2 = this.f7945q;
        if (interfaceC4233u2 != null && (iMo10625b = interfaceC4233u2.mo10625b(j11)) != -1) {
            int i11 = this.f7700g + 2;
            byte[] bArr2 = this.f7944p;
            if (i11 - bArr2.length > 0) {
                int length = bArr2.length;
                int i12 = length + (length >> 1);
                if (i12 - i11 >= 0) {
                    i11 = i12;
                }
                if (i11 - this.f7706m > 0) {
                    throw new OutOfMemoryError();
                }
                this.f7944p = Arrays.copyOf(bArr2, i11);
            }
            byte[] bArr3 = this.f7944p;
            int i13 = this.f7700g;
            this.f7700g = i13 + 1;
            bArr3[i13] = Byte.MAX_VALUE;
            mo10244O1(-iMo10625b);
            return;
        }
        if ((this.f7694a.f7718k & JSONWriter.Feature.WriteNameAsSymbol.mask) == 0) {
            int length2 = this.f7700g + bArr.length;
            byte[] bArr4 = this.f7944p;
            if (length2 - bArr4.length > 0) {
                int length3 = bArr4.length;
                int i14 = length3 + (length3 >> 1);
                if (i14 - length2 >= 0) {
                    length2 = i14;
                }
                if (length2 - this.f7706m > 0) {
                    throw new OutOfMemoryError();
                }
                this.f7944p = Arrays.copyOf(bArr4, length2);
            }
            System.arraycopy(bArr, 0, this.f7944p, this.f7700g, bArr.length);
            this.f7700g += bArr.length;
            return;
        }
        C33205a c33205a = this.f7946r;
        if (c33205a != null) {
            iM134901e = c33205a.m134901e(j11, this.f7947s);
            int i15 = this.f7947s;
            z11 = true;
            if (iM134901e == i15) {
                this.f7947s = i15 + 1;
            }
            if (!z11) {
                int i16 = this.f7700g + 2;
                byte[] bArr5 = this.f7944p;
                if (i16 - bArr5.length > 0) {
                    int length4 = bArr5.length;
                    int i17 = length4 + (length4 >> 1);
                    if (i17 - i16 >= 0) {
                        i16 = i17;
                    }
                    if (i16 - this.f7706m > 0) {
                        throw new OutOfMemoryError();
                    }
                    this.f7944p = Arrays.copyOf(bArr5, i16);
                }
                byte[] bArr6 = this.f7944p;
                int i18 = this.f7700g;
                int i19 = i18 + 1;
                this.f7700g = i19;
                bArr6[i18] = Byte.MAX_VALUE;
                if (iM134901e < -16 || iM134901e > 47) {
                    mo10244O1(iM134901e);
                    return;
                } else {
                    this.f7700g = i18 + 2;
                    bArr6[i19] = (byte) iM134901e;
                    return;
                }
            }
            int length5 = this.f7700g + 2 + bArr.length;
            byte[] bArr7 = this.f7944p;
            if (length5 - bArr7.length > 0) {
                int length6 = bArr7.length;
                int i21 = length6 + (length6 >> 1);
                if (i21 - length5 >= 0) {
                    length5 = i21;
                }
                if (length5 - this.f7706m > 0) {
                    throw new OutOfMemoryError();
                }
                this.f7944p = Arrays.copyOf(bArr7, length5);
            }
            byte[] bArr8 = this.f7944p;
            int i22 = this.f7700g;
            int i23 = i22 + 1;
            this.f7700g = i23;
            bArr8[i22] = Byte.MAX_VALUE;
            System.arraycopy(bArr, 0, bArr8, i23, bArr.length);
            int length7 = this.f7700g + bArr.length;
            this.f7700g = length7;
            if (iM134901e < -16 || iM134901e > 47) {
                mo10244O1(iM134901e);
                return;
            }
            byte[] bArr9 = this.f7944p;
            this.f7700g = length7 + 1;
            bArr9[length7] = (byte) iM134901e;
            return;
        }
        C33205a c33205a2 = new C33205a();
        this.f7946r = c33205a2;
        int i24 = this.f7947s;
        this.f7947s = i24 + 1;
        c33205a2.m134900d(j11, i24);
        iM134901e = i24;
        z11 = false;
        if (!z11) {
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: e1 */
    public void mo10270e1(int i11) {
        this.f7699f++;
        int i12 = this.f7700g;
        byte[] bArr = this.f7944p;
        if (i12 == bArr.length) {
            int i13 = i12 + 1;
            int length = bArr.length;
            int i14 = length + (length >> 1);
            if (i14 - i13 >= 0) {
                i13 = i14;
            }
            if (i13 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7944p = Arrays.copyOf(bArr, i13);
        }
        if (i11 <= 15) {
            byte[] bArr2 = this.f7944p;
            int i15 = this.f7700g;
            this.f7700g = i15 + 1;
            bArr2[i15] = (byte) (i11 + ErrorConstant.ERROR_GET_PROCESS_NULL);
            return;
        }
        byte[] bArr3 = this.f7944p;
        int i16 = this.f7700g;
        this.f7700g = i16 + 1;
        bArr3[i16] = -92;
        mo10244O1(i11);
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
        int i11 = this.f7700g;
        byte[] bArr = this.f7944p;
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
            this.f7944p = Arrays.copyOf(bArr, i12);
        }
        byte[] bArr2 = this.f7944p;
        int i14 = this.f7700g;
        this.f7700g = i14 + 1;
        bArr2[i14] = InterfaceC3877j.a.f7839k;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: g2 */
    public void mo10277g2() {
        int i11 = this.f7700g;
        byte[] bArr = this.f7944p;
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
            this.f7944p = Arrays.copyOf(bArr, i12);
        }
        byte[] bArr2 = this.f7944p;
        int i14 = this.f7700g;
        this.f7700g = i14 + 1;
        bArr2[i14] = InterfaceC3877j.a.f7857t;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: h */
    public void mo10278h() {
        this.f7699f--;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: h1 */
    public void mo10279h1(JSONObject jSONObject) {
        if (jSONObject == null) {
            mo10277g2();
            return;
        }
        mo10276g1();
        for (Map.Entry<String, Object> entry : jSONObject.entrySet()) {
            mo10291l1(entry.getKey());
            mo10291l1(entry.getValue());
        }
        mo10281i();
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: i */
    public void mo10281i() {
        this.f7699f--;
        int i11 = this.f7700g;
        byte[] bArr = this.f7944p;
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
            this.f7944p = Arrays.copyOf(bArr, i12);
        }
        byte[] bArr2 = this.f7944p;
        int i14 = this.f7700g;
        this.f7700g = i14 + 1;
        bArr2[i14] = -91;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: i1 */
    public void mo10283i1(List list) {
        if (list == null) {
            mo10294m1();
            return;
        }
        int size = list.size();
        mo10270e1(size);
        for (int i11 = 0; i11 < size; i11++) {
            mo10291l1(list.get(i11));
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: i2 */
    public void mo10284i2(byte b11) {
        int i11 = this.f7700g;
        byte[] bArr = this.f7944p;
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
            this.f7944p = Arrays.copyOf(bArr, i12);
        }
        byte[] bArr2 = this.f7944p;
        int i14 = this.f7700g;
        this.f7700g = i14 + 1;
        bArr2[i14] = b11;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: j */
    public int mo10285j(OutputStream outputStream) throws IOException {
        int i11 = this.f7700g;
        outputStream.write(this.f7944p, 0, i11);
        this.f7700g = 0;
        return i11;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: j1 */
    public void mo10286j1(Map map) {
        if (map == null) {
            mo10277g2();
            return;
        }
        mo10276g1();
        for (Map.Entry entry : map.entrySet()) {
            mo10291l1(entry.getKey());
            mo10291l1(entry.getValue());
        }
        mo10281i();
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: j2 */
    public void mo10287j2(char c11) {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: k1 */
    public void mo10288k1(char c11) {
        throw new JSONException("unsupported operation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: k2 */
    public void mo10289k2(String str) {
        throw new JSONException("unsupported operation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: l1 */
    public void mo10291l1(Object obj) {
        if (obj == null) {
            mo10277g2();
            return;
        }
        boolean z11 = (this.f7694a.f7718k & JSONWriter.Feature.FieldBased.mask) != 0;
        Class<?> cls = obj.getClass();
        InterfaceC41010o2 interfaceC41010o2M166028i = this.f7694a.f7708a.m166028i(cls, cls, z11);
        if (m10307q0()) {
            interfaceC41010o2M166028i.mo9795z(this, obj, null, null, 0L);
        } else {
            interfaceC41010o2M166028i.mo9791m(this, obj, null, null, 0L);
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: l2 */
    public void mo10292l2(byte[] bArr) {
        int length = this.f7700g + bArr.length;
        byte[] bArr2 = this.f7944p;
        if (length - bArr2.length > 0) {
            int length2 = bArr2.length;
            int i11 = length2 + (length2 >> 1);
            if (i11 - length >= 0) {
                length = i11;
            }
            if (length - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7944p = Arrays.copyOf(bArr2, length);
        }
        System.arraycopy(bArr, 0, this.f7944p, this.f7700g, bArr.length);
        this.f7700g += bArr.length;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: m1 */
    public void mo10294m1() {
        int i11 = this.f7700g;
        byte[] bArr = this.f7944p;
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
            this.f7944p = Arrays.copyOf(bArr, i12);
        }
        if ((this.f7694a.f7718k & (JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullListAsEmpty.mask)) != 0) {
            byte[] bArr2 = this.f7944p;
            int i14 = this.f7700g;
            this.f7700g = i14 + 1;
            bArr2[i14] = -108;
            return;
        }
        byte[] bArr3 = this.f7944p;
        int i15 = this.f7700g;
        this.f7700g = i15 + 1;
        bArr3[i15] = InterfaceC3877j.a.f7857t;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: n0 */
    public InterfaceC4233u2 mo10296n0() {
        return this.f7945q;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: n1 */
    public void mo10297n1(byte[] bArr) {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: n2 */
    public void mo10298n2(String str) {
        int i11 = this.f7700g;
        byte[] bArr = this.f7944p;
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
            this.f7944p = Arrays.copyOf(bArr, i12);
        }
        byte[] bArr2 = this.f7944p;
        int i14 = this.f7700g;
        this.f7700g = i14 + 1;
        bArr2[i14] = InterfaceC3877j.a.f7825d;
        if (str == this.f7704k) {
            mo10305p2("#-1");
        } else {
            mo10305p2(str);
        }
        this.f7704k = str;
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
            mo10277g2();
            return;
        }
        if (bigInteger.compareTo(f7941t) < 0 || bigInteger.compareTo(f7942u) > 0) {
            byte[] byteArray = bigInteger.toByteArray();
            m10648z2(this.f7700g + 5 + byteArray.length);
            byte[] bArr = this.f7944p;
            int i11 = this.f7700g;
            this.f7700g = i11 + 1;
            bArr[i11] = InterfaceC3877j.a.f7798F;
            mo10244O1(byteArray.length);
            System.arraycopy(byteArray, 0, this.f7944p, this.f7700g, byteArray.length);
            this.f7700g += byteArray.length;
            return;
        }
        int i12 = this.f7700g;
        byte[] bArr2 = this.f7944p;
        if (i12 == bArr2.length) {
            int i13 = i12 + 1;
            int length = bArr2.length;
            int i14 = length + (length >> 1);
            if (i14 - i13 >= 0) {
                i13 = i14;
            }
            if (i13 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7944p = Arrays.copyOf(bArr2, i13);
        }
        byte[] bArr3 = this.f7944p;
        int i15 = this.f7700g;
        this.f7700g = i15 + 1;
        bArr3[i15] = InterfaceC3877j.a.f7797E;
        mo10246Q1(bigInteger.longValue());
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: p2 */
    public void mo10305p2(String str) {
        boolean z11;
        if (str == null) {
            mo10277g2();
            return;
        }
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        if (charArray.length < 47) {
            int i11 = this.f7700g;
            int i12 = i11 + 1 + length;
            byte[] bArr = this.f7944p;
            if (i12 - bArr.length > 0) {
                int length2 = bArr.length;
                int i13 = length2 + (length2 >> 1);
                if (i13 - i12 >= 0) {
                    i12 = i13;
                }
                if (i12 - this.f7706m > 0) {
                    throw new OutOfMemoryError();
                }
                this.f7944p = Arrays.copyOf(bArr, i12);
            }
            byte[] bArr2 = this.f7944p;
            int i14 = this.f7700g;
            this.f7700g = i14 + 1;
            bArr2[i14] = (byte) (length + 73);
            int i15 = 0;
            while (true) {
                if (i15 >= charArray.length) {
                    z11 = true;
                    break;
                }
                char c11 = charArray[i15];
                if (c11 > 127) {
                    z11 = false;
                    break;
                }
                byte[] bArr3 = this.f7944p;
                int i16 = this.f7700g;
                this.f7700g = i16 + 1;
                bArr3[i16] = (byte) c11;
                i15++;
            }
            if (z11) {
                return;
            } else {
                this.f7700g = i11;
            }
        } else {
            z11 = true;
        }
        int length3 = charArray.length & (-4);
        int i17 = 0;
        while (i17 < length3) {
            char c12 = charArray[i17];
            char c13 = charArray[i17 + 1];
            char c14 = charArray[i17 + 2];
            char c15 = charArray[i17 + 3];
            if (c12 > 127 || c13 > 127 || c14 > 127 || c15 > 127) {
                z11 = false;
                break;
            }
            i17 += 4;
        }
        if (z11) {
            while (true) {
                if (i17 >= charArray.length) {
                    break;
                }
                if (charArray[i17] > 127) {
                    z11 = false;
                    break;
                }
                i17++;
            }
        }
        int i18 = (z11 ? length : length * 3) + this.f7700g + 6;
        byte[] bArr4 = this.f7944p;
        if (i18 - bArr4.length > 0) {
            int length4 = bArr4.length;
            int i19 = length4 + (length4 >> 1);
            if (i19 - i18 >= 0) {
                i18 = i19;
            }
            if (i18 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7944p = Arrays.copyOf(bArr4, i18);
        }
        if (!z11) {
            int length5 = charArray.length * 3;
            int iM10647A2 = m10647A2(length5);
            m10648z2(this.f7700g + length5 + iM10647A2 + 1);
            int iM11259e = ((C4281z.m11259e(charArray, 0, charArray.length, this.f7944p, (this.f7700g + iM10647A2) + 1) - this.f7700g) - iM10647A2) - 1;
            int iM10647A22 = m10647A2(iM11259e);
            if (iM10647A2 != iM10647A22) {
                byte[] bArr5 = this.f7944p;
                int i21 = this.f7700g;
                System.arraycopy(bArr5, iM10647A2 + i21 + 1, bArr5, i21 + iM10647A22 + 1, iM11259e);
            }
            byte[] bArr6 = this.f7944p;
            int i22 = this.f7700g;
            int i23 = i22 + 1;
            this.f7700g = i23;
            bArr6[i22] = InterfaceC3877j.a.f7868y0;
            if (iM11259e >= -16 && iM11259e <= 47) {
                this.f7700g = i22 + 2;
                bArr6[i23] = (byte) iM11259e;
            } else if (iM11259e < -2048 || iM11259e > 2047) {
                mo10244O1(iM11259e);
            } else {
                int i24 = i22 + 2;
                this.f7700g = i24;
                bArr6[i23] = (byte) ((iM11259e >> 8) + 56);
                this.f7700g = i22 + 3;
                bArr6[i24] = (byte) iM11259e;
            }
            this.f7700g += iM11259e;
            return;
        }
        if (length <= 47) {
            byte[] bArr7 = this.f7944p;
            int i25 = this.f7700g;
            this.f7700g = i25 + 1;
            bArr7[i25] = (byte) (length + 73);
        } else if (length < -2048 || length > 2047) {
            byte[] bArr8 = this.f7944p;
            int i26 = this.f7700g;
            this.f7700g = i26 + 1;
            bArr8[i26] = InterfaceC3877j.a.f7866x0;
            mo10244O1(length);
        } else {
            byte[] bArr9 = this.f7944p;
            int i27 = this.f7700g;
            int i28 = i27 + 1;
            this.f7700g = i28;
            bArr9[i27] = InterfaceC3877j.a.f7866x0;
            int i29 = i27 + 2;
            this.f7700g = i29;
            bArr9[i28] = (byte) ((length >> 8) + 56);
            this.f7700g = i27 + 3;
            bArr9[i29] = (byte) length;
        }
        for (char c16 : charArray) {
            byte[] bArr10 = this.f7944p;
            int i31 = this.f7700g;
            this.f7700g = i31 + 1;
            bArr10[i31] = (byte) c16;
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: q1 */
    public void mo10308q1(byte[] bArr) {
        if (bArr == null) {
            mo10277g2();
            return;
        }
        m10648z2(this.f7700g + 6 + bArr.length);
        byte[] bArr2 = this.f7944p;
        int i11 = this.f7700g;
        this.f7700g = i11 + 1;
        bArr2[i11] = InterfaceC3877j.a.f7821b;
        mo10244O1(bArr.length);
        System.arraycopy(bArr, 0, this.f7944p, this.f7700g, bArr.length);
        this.f7700g += bArr.length;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: q2 */
    public void mo10309q2(char[] cArr) {
        if (cArr == null) {
            mo10277g2();
            return;
        }
        int length = cArr.length;
        for (char c11 : cArr) {
            if (c11 > 127) {
                mo10305p2(new String(cArr));
                return;
            }
        }
        if (length <= 47) {
            byte[] bArr = this.f7944p;
            int i11 = this.f7700g;
            this.f7700g = i11 + 1;
            bArr[i11] = (byte) (length + 73);
        } else {
            byte[] bArr2 = this.f7944p;
            int i12 = this.f7700g;
            this.f7700g = i12 + 1;
            bArr2[i12] = InterfaceC3877j.a.f7866x0;
            mo10244O1(length);
        }
        for (char c12 : cArr) {
            byte[] bArr3 = this.f7944p;
            int i13 = this.f7700g;
            this.f7700g = i13 + 1;
            bArr3[i13] = (byte) c12;
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: r1 */
    public void mo10311r1(boolean z11) {
        int i11 = this.f7700g;
        byte[] bArr = this.f7944p;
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
            this.f7944p = Arrays.copyOf(bArr, i12);
        }
        byte[] bArr2 = this.f7944p;
        int i14 = this.f7700g;
        this.f7700g = i14 + 1;
        bArr2[i14] = z11 ? (byte) -79 : (byte) -80;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: r2 */
    public void mo10312r2(char[] cArr, int i11, int i12, boolean z11) {
        if (cArr == null) {
            mo10277g2();
            return;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            if (cArr[i13 + i11] > 127) {
                mo10305p2(new String(cArr, i11, i12));
                return;
            }
        }
        if (i12 <= 47) {
            byte[] bArr = this.f7944p;
            int i14 = this.f7700g;
            this.f7700g = i14 + 1;
            bArr[i14] = (byte) (i12 + 73);
        } else {
            byte[] bArr2 = this.f7944p;
            int i15 = this.f7700g;
            this.f7700g = i15 + 1;
            bArr2[i15] = InterfaceC3877j.a.f7866x0;
            mo10244O1(i12);
        }
        for (int i16 = 0; i16 < i12; i16++) {
            byte[] bArr3 = this.f7944p;
            int i17 = this.f7700g;
            this.f7700g = i17 + 1;
            bArr3[i17] = (byte) cArr[i11 + i16];
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: s1 */
    public void mo10314s1(boolean[] zArr) {
        if (zArr == null) {
            mo10277g2();
            return;
        }
        mo10270e1(zArr.length);
        for (boolean z11 : zArr) {
            mo10311r1(z11);
        }
        mo10278h();
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: s2 */
    public void mo10315s2() {
        int i11 = this.f7700g;
        byte[] bArr = this.f7944p;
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
            this.f7944p = Arrays.copyOf(bArr, i12);
        }
        byte[] bArr2 = this.f7944p;
        int i14 = this.f7700g;
        this.f7700g = i14 + 1;
        bArr2[i14] = InterfaceC3877j.a.f7857t;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: t2 */
    public void mo10318t2(String str) {
        int iMo10624a;
        if (str == null) {
            mo10277g2();
            return;
        }
        InterfaceC4233u2 interfaceC4233u2 = this.f7945q;
        if (interfaceC4233u2 == null || (iMo10624a = interfaceC4233u2.mo10624a(str)) < 0) {
            mo10305p2(str);
        } else {
            mo10284i2(InterfaceC3877j.a.f7866x0);
            mo10244O1(-iMo10624a);
        }
    }

    public String toString() {
        if (this.f7944p.length == 0) {
            return "<empty>";
        }
        JSONReader jSONReaderM10005O1 = JSONReader.m10005O1(mo10322v());
        JSONWriter jSONWriterM10206K0 = JSONWriter.m10206K0();
        try {
            jSONWriterM10206K0.mo10291l1(jSONReaderM10005O1.mo10083Z1());
            return jSONWriterM10206K0.toString();
        } catch (Exception unused) {
            return C3873i.m10555M(this.f7944p[0]) + ", bytes length " + this.f7700g;
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: u1 */
    public void mo10320u1(char c11) {
        int i11 = this.f7700g;
        byte[] bArr = this.f7944p;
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
            this.f7944p = Arrays.copyOf(bArr, i12);
        }
        byte[] bArr2 = this.f7944p;
        int i14 = this.f7700g;
        this.f7700g = i14 + 1;
        bArr2[i14] = InterfaceC3877j.a.f7819a;
        mo10244O1(c11);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: u2 */
    public void mo10321u2(int i11, int i12, int i13) {
        throw new JSONException("unsupported operation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: v */
    public byte[] mo10322v() {
        return Arrays.copyOf(this.f7944p, this.f7700g);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: v1 */
    public void mo10324v1() {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: v2 */
    public void mo10325v2(String str) {
        int iM134898b;
        C33205a c33205a;
        int i11 = this.f7700g;
        byte[] bArr = this.f7944p;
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
            this.f7944p = Arrays.copyOf(bArr, i12);
        }
        byte[] bArr2 = this.f7944p;
        int i14 = this.f7700g;
        this.f7700g = i14 + 1;
        bArr2[i14] = InterfaceC3877j.a.f7823c;
        long jM11246a = C4279x.m11246a(str);
        InterfaceC4233u2 interfaceC4233u2 = this.f7945q;
        if (interfaceC4233u2 != null) {
            iM134898b = interfaceC4233u2.mo10625b(jM11246a);
            if (iM134898b == -1 && (c33205a = this.f7946r) != null) {
                iM134898b = c33205a.m134898b(jM11246a);
            }
        } else {
            C33205a c33205a2 = this.f7946r;
            iM134898b = c33205a2 != null ? c33205a2.m134898b(jM11246a) : -1;
        }
        if (iM134898b == -1) {
            if (this.f7946r == null) {
                this.f7946r = new C33205a();
            }
            C33205a c33205a3 = this.f7946r;
            int i15 = this.f7947s;
            this.f7947s = i15 + 1;
            c33205a3.m134900d(jM11246a, i15);
            mo10305p2(str);
            mo10244O1(i15);
            return;
        }
        int i16 = this.f7700g;
        byte[] bArr3 = this.f7944p;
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
            this.f7944p = Arrays.copyOf(bArr3, i17);
        }
        mo10244O1(iM134898b);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: w1 */
    public void mo10327w1() {
        throw new JSONException("unsupported operation");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009f  */
    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: w2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo10328w2(byte[] bArr, long j11) {
        int iM134901e;
        boolean z11;
        int iMo10625b;
        InterfaceC4233u2 interfaceC4233u2 = this.f7945q;
        if (interfaceC4233u2 != null && (iMo10625b = interfaceC4233u2.mo10625b(j11)) != -1) {
            int i11 = this.f7700g + 2;
            byte[] bArr2 = this.f7944p;
            if (i11 - bArr2.length > 0) {
                int length = bArr2.length;
                int i12 = length + (length >> 1);
                if (i12 - i11 >= 0) {
                    i11 = i12;
                }
                if (i11 - this.f7706m > 0) {
                    throw new OutOfMemoryError();
                }
                this.f7944p = Arrays.copyOf(bArr2, i11);
            }
            byte[] bArr3 = this.f7944p;
            int i13 = this.f7700g;
            this.f7700g = i13 + 1;
            bArr3[i13] = InterfaceC3877j.a.f7823c;
            mo10244O1(-iMo10625b);
            return false;
        }
        C33205a c33205a = this.f7946r;
        if (c33205a != null) {
            iM134901e = c33205a.m134901e(j11, this.f7947s);
            int i14 = this.f7947s;
            if (iM134901e != i14) {
                z11 = true;
                if (!z11) {
                    int i15 = this.f7700g;
                    byte[] bArr4 = this.f7944p;
                    if (i15 == bArr4.length) {
                        int i16 = i15 + 1;
                        int length2 = bArr4.length;
                        int i17 = length2 + (length2 >> 1);
                        if (i17 - i16 >= 0) {
                            i16 = i17;
                        }
                        if (i16 - this.f7706m > 0) {
                            throw new OutOfMemoryError();
                        }
                        this.f7944p = Arrays.copyOf(bArr4, i16);
                    }
                    byte[] bArr5 = this.f7944p;
                    int i18 = this.f7700g;
                    this.f7700g = i18 + 1;
                    bArr5[i18] = InterfaceC3877j.a.f7823c;
                    mo10244O1(iM134901e);
                    return false;
                }
                int length3 = this.f7700g + 2 + bArr.length;
                byte[] bArr6 = this.f7944p;
                if (length3 - bArr6.length > 0) {
                    int length4 = bArr6.length;
                    int i19 = length4 + (length4 >> 1);
                    if (i19 - length3 >= 0) {
                        length3 = i19;
                    }
                    if (length3 - this.f7706m > 0) {
                        throw new OutOfMemoryError();
                    }
                    this.f7944p = Arrays.copyOf(bArr6, length3);
                }
                byte[] bArr7 = this.f7944p;
                int i21 = this.f7700g;
                int i22 = i21 + 1;
                this.f7700g = i22;
                bArr7[i21] = InterfaceC3877j.a.f7823c;
                System.arraycopy(bArr, 0, bArr7, i22, bArr.length);
                int length5 = this.f7700g + bArr.length;
                this.f7700g = length5;
                if (iM134901e < -16 || iM134901e > 47) {
                    mo10244O1(iM134901e);
                } else {
                    byte[] bArr8 = this.f7944p;
                    this.f7700g = length5 + 1;
                    bArr8[length5] = (byte) iM134901e;
                }
                return false;
            }
            this.f7947s = i14 + 1;
        } else {
            int i23 = this.f7947s;
            this.f7947s = i23 + 1;
            this.f7946r = new C33205a(j11, i23);
            iM134901e = i23;
        }
        z11 = false;
        if (!z11) {
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: x1 */
    public void mo10330x1(int i11, int i12, int i13, int i14, int i15, int i16) {
        m10648z2(this.f7700g + 8);
        byte[] bArr = this.f7944p;
        int i17 = this.f7700g;
        int i18 = i17 + 1;
        this.f7700g = i18;
        bArr[i17] = InterfaceC3877j.a.f7843m;
        int i19 = i17 + 2;
        this.f7700g = i19;
        bArr[i18] = (byte) (i11 >>> 8);
        int i21 = i17 + 3;
        this.f7700g = i21;
        bArr[i19] = (byte) i11;
        int i22 = i17 + 4;
        this.f7700g = i22;
        bArr[i21] = (byte) i12;
        int i23 = i17 + 5;
        this.f7700g = i23;
        bArr[i22] = (byte) i13;
        int i24 = i17 + 6;
        this.f7700g = i24;
        bArr[i23] = (byte) i14;
        int i25 = i17 + 7;
        this.f7700g = i25;
        bArr[i24] = (byte) i15;
        this.f7700g = i17 + 8;
        bArr[i25] = (byte) i16;
        mo10244O1(0);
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
        m10648z2(this.f7700g + 18);
        byte[] bArr = this.f7944p;
        int i11 = this.f7700g;
        int i12 = i11 + 1;
        this.f7700g = i12;
        bArr[i11] = InterfaceC3877j.a.f7821b;
        int i13 = i11 + 2;
        this.f7700g = i13;
        bArr[i12] = 16;
        int i14 = i11 + 3;
        this.f7700g = i14;
        bArr[i13] = (byte) (mostSignificantBits >>> 56);
        int i15 = i11 + 4;
        this.f7700g = i15;
        bArr[i14] = (byte) (mostSignificantBits >>> 48);
        int i16 = i11 + 5;
        this.f7700g = i16;
        bArr[i15] = (byte) (mostSignificantBits >>> 40);
        int i17 = i11 + 6;
        this.f7700g = i17;
        bArr[i16] = (byte) (mostSignificantBits >>> 32);
        int i18 = i11 + 7;
        this.f7700g = i18;
        bArr[i17] = (byte) (mostSignificantBits >>> 24);
        int i19 = i11 + 8;
        this.f7700g = i19;
        bArr[i18] = (byte) (mostSignificantBits >>> 16);
        int i21 = i11 + 9;
        this.f7700g = i21;
        bArr[i19] = (byte) (mostSignificantBits >>> 8);
        int i22 = i11 + 10;
        this.f7700g = i22;
        bArr[i21] = (byte) mostSignificantBits;
        int i23 = i11 + 11;
        this.f7700g = i23;
        bArr[i22] = (byte) (leastSignificantBits >>> 56);
        int i24 = i11 + 12;
        this.f7700g = i24;
        bArr[i23] = (byte) (leastSignificantBits >>> 48);
        int i25 = i11 + 13;
        this.f7700g = i25;
        bArr[i24] = (byte) (leastSignificantBits >>> 40);
        int i26 = i11 + 14;
        this.f7700g = i26;
        bArr[i25] = (byte) (leastSignificantBits >>> 32);
        int i27 = i11 + 15;
        this.f7700g = i27;
        bArr[i26] = (byte) (leastSignificantBits >>> 24);
        int i28 = i11 + 16;
        this.f7700g = i28;
        bArr[i27] = (byte) (leastSignificantBits >>> 16);
        int i29 = i11 + 17;
        this.f7700g = i29;
        bArr[i28] = (byte) (leastSignificantBits >>> 8);
        this.f7700g = i11 + 18;
        bArr[i29] = (byte) leastSignificantBits;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: y1 */
    public void mo10333y1(int i11, int i12, int i13, int i14, int i15, int i16) {
        m10648z2(this.f7700g + 8);
        byte[] bArr = this.f7944p;
        int i17 = this.f7700g;
        int i18 = i17 + 1;
        this.f7700g = i18;
        bArr[i17] = InterfaceC3877j.a.f7843m;
        int i19 = i17 + 2;
        this.f7700g = i19;
        bArr[i18] = (byte) (i11 >>> 8);
        int i21 = i17 + 3;
        this.f7700g = i21;
        bArr[i19] = (byte) i11;
        int i22 = i17 + 4;
        this.f7700g = i22;
        bArr[i21] = (byte) i12;
        int i23 = i17 + 5;
        this.f7700g = i23;
        bArr[i22] = (byte) i13;
        int i24 = i17 + 6;
        this.f7700g = i24;
        bArr[i23] = (byte) i14;
        int i25 = i17 + 7;
        this.f7700g = i25;
        bArr[i24] = (byte) i15;
        this.f7700g = i17 + 8;
        bArr[i25] = (byte) i16;
        mo10244O1(0);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: y2 */
    public void mo10334y2(ZonedDateTime zonedDateTime) {
        if (zonedDateTime == null) {
            mo10277g2();
            return;
        }
        m10648z2(this.f7700g + 8);
        byte[] bArr = this.f7944p;
        int i11 = this.f7700g;
        this.f7700g = i11 + 1;
        bArr[i11] = -86;
        int year = zonedDateTime.getYear();
        byte[] bArr2 = this.f7944p;
        int i12 = this.f7700g;
        int i13 = i12 + 1;
        this.f7700g = i13;
        bArr2[i12] = (byte) (year >>> 8);
        int i14 = i12 + 2;
        this.f7700g = i14;
        bArr2[i13] = (byte) year;
        this.f7700g = i12 + 3;
        bArr2[i14] = (byte) zonedDateTime.getMonthValue();
        byte[] bArr3 = this.f7944p;
        int i15 = this.f7700g;
        this.f7700g = i15 + 1;
        bArr3[i15] = (byte) zonedDateTime.getDayOfMonth();
        byte[] bArr4 = this.f7944p;
        int i16 = this.f7700g;
        this.f7700g = i16 + 1;
        bArr4[i16] = (byte) zonedDateTime.getHour();
        byte[] bArr5 = this.f7944p;
        int i17 = this.f7700g;
        this.f7700g = i17 + 1;
        bArr5[i17] = (byte) zonedDateTime.getMinute();
        byte[] bArr6 = this.f7944p;
        int i18 = this.f7700g;
        this.f7700g = i18 + 1;
        bArr6[i18] = (byte) zonedDateTime.getSecond();
        mo10244O1(zonedDateTime.getNano());
        mo10305p2(zonedDateTime.getZone().getId());
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: z1 */
    public void mo10336z1(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, boolean z11) {
        throw new JSONException("unsupported operation");
    }

    /* renamed from: z2 */
    public void m10648z2(int i11) {
        byte[] bArr = this.f7944p;
        if (i11 - bArr.length > 0) {
            int length = bArr.length;
            int i12 = length + (length >> 1);
            if (i12 - i11 >= 0) {
                i11 = i12;
            }
            if (i11 - this.f7706m > 0) {
                throw new OutOfMemoryError();
            }
            this.f7944p = Arrays.copyOf(bArr, i11);
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: D1 */
    public void mo10227D1(BigDecimal bigDecimal, long j11) {
        mo10224C1(bigDecimal);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: Z1 */
    public void mo10258Z1(String str) {
        mo10305p2(str);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: f1 */
    public void mo10273f1(Object obj, int i11) {
        if (m10228E0(obj)) {
            mo10325v2(obj.getClass().getName());
        }
        this.f7699f++;
        int i12 = this.f7700g;
        byte[] bArr = this.f7944p;
        if (i12 == bArr.length) {
            int i13 = i12 + 1;
            int length = bArr.length;
            int i14 = length + (length >> 1);
            if (i14 - i13 >= 0) {
                i13 = i14;
            }
            if (i13 - this.f7706m <= 0) {
                this.f7944p = Arrays.copyOf(bArr, i13);
            } else {
                throw new OutOfMemoryError();
            }
        }
        if (i11 <= 15) {
            byte[] bArr2 = this.f7944p;
            int i15 = this.f7700g;
            this.f7700g = i15 + 1;
            bArr2[i15] = (byte) (i11 + ErrorConstant.ERROR_GET_PROCESS_NULL);
            return;
        }
        byte[] bArr3 = this.f7944p;
        int i16 = this.f7700g;
        this.f7700g = i16 + 1;
        bArr3[i16] = -92;
        mo10244O1(i11);
    }
}
