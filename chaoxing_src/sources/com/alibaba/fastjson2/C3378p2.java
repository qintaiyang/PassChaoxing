package com.alibaba.fastjson2;

import anet.channel.util.ErrorConstant;
import com.alibaba.fastjson2.InterfaceC3351j;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C3753x;
import com.alibaba.fastjson2.util.C3755z;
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
import p213g1.C5890a;
import p379w1.InterfaceC7577o2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.p2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3378p2 extends JSONWriter {

    /* renamed from: t */
    public static final BigInteger f6214t = BigInteger.valueOf(Long.MIN_VALUE);

    /* renamed from: u */
    public static final BigInteger f6215u = BigInteger.valueOf(Long.MAX_VALUE);

    /* renamed from: o */
    public final int f6216o;

    /* renamed from: p */
    public byte[] f6217p;

    /* renamed from: q */
    public InterfaceC3707u2 f6218q;

    /* renamed from: r */
    public C5890a f6219r;

    /* renamed from: s */
    public int f6220s;

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: A0 */
    public boolean mo6937A0() {
        return false;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: w0 */
    public boolean mo7044w0() {
        return true;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: z0 */
    public boolean mo7053z0() {
        return false;
    }

    public C3378p2(JSONWriter.C3313a c3313a, InterfaceC3707u2 interfaceC3707u2) {
        super(c3313a, StandardCharsets.UTF_8);
        int iIdentityHashCode = System.identityHashCode(Thread.currentThread()) & 3;
        this.f6216o = iIdentityHashCode;
        this.f6217p = C3359l.m7316b(iIdentityHashCode);
        this.f6218q = interfaceC3707u2;
    }

    /* renamed from: A2 */
    public static int m7365A2(int i9) {
        if (i9 >= -16 && i9 <= 47) {
            return 1;
        }
        if (i9 < -2048 || i9 > 2047) {
            return (i9 < -262144 || i9 > 262143) ? 5 : 3;
        }
        return 2;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: A1 */
    public void mo6938A1(int i9, int i10, int i11) {
        throw new JSONException("unsupported operation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: B1 */
    public void mo6940B1(int i9, int i10, int i11) {
        throw new JSONException("unsupported operation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: C1 */
    public void mo6942C1(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            mo6995g2();
            return;
        }
        BigInteger bigIntegerUnscaledValue = bigDecimal.unscaledValue();
        int iScale = bigDecimal.scale();
        if (iScale == 0 && bigIntegerUnscaledValue.compareTo(f6214t) >= 0 && bigIntegerUnscaledValue.compareTo(f6215u) <= 0) {
            m7366z2(this.f5973g + 1);
            byte[] bArr = this.f6217p;
            int i9 = this.f5973g;
            this.f5973g = i9 + 1;
            bArr[i9] = InterfaceC3351j.a.f6066C;
            mo6964Q1(bigIntegerUnscaledValue.longValue());
            return;
        }
        m7366z2(this.f5973g + 1);
        byte[] bArr2 = this.f6217p;
        int i10 = this.f5973g;
        this.f5973g = i10 + 1;
        bArr2[i10] = InterfaceC3351j.a.f6068D;
        mo6962O1(iScale);
        m7018o1(bigIntegerUnscaledValue);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: D */
    public byte[] mo6943D(Charset charset) {
        throw new JSONException("not support operator");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: E1 */
    public void mo6947E1(double d10) {
        if (d10 == 0.0d) {
            m7366z2(this.f5973g + 1);
            byte[] bArr = this.f6217p;
            int i9 = this.f5973g;
            this.f5973g = i9 + 1;
            bArr[i9] = InterfaceC3351j.a.f6136w;
            return;
        }
        if (d10 == 1.0d) {
            m7366z2(this.f5973g + 1);
            byte[] bArr2 = this.f6217p;
            int i10 = this.f5973g;
            this.f5973g = i10 + 1;
            bArr2[i10] = InterfaceC3351j.a.f6138x;
            return;
        }
        if (d10 >= -2.147483648E9d && d10 <= 2.147483647E9d) {
            long j9 = (long) d10;
            if (j9 == d10) {
                m7366z2(this.f5973g + 1);
                byte[] bArr3 = this.f6217p;
                int i11 = this.f5973g;
                this.f5973g = i11 + 1;
                bArr3[i11] = InterfaceC3351j.a.f6140y;
                mo6964Q1(j9);
                return;
            }
        }
        m7366z2(this.f5973g + 9);
        byte[] bArr4 = this.f6217p;
        int i12 = this.f5973g;
        this.f5973g = i12 + 1;
        bArr4[i12] = InterfaceC3351j.a.f6142z;
        long jDoubleToLongBits = Double.doubleToLongBits(d10);
        byte[] bArr5 = this.f6217p;
        int i13 = this.f5973g;
        int i14 = i13 + 1;
        this.f5973g = i14;
        bArr5[i13] = (byte) (jDoubleToLongBits >>> 56);
        int i15 = i13 + 2;
        this.f5973g = i15;
        bArr5[i14] = (byte) (jDoubleToLongBits >>> 48);
        int i16 = i13 + 3;
        this.f5973g = i16;
        bArr5[i15] = (byte) (jDoubleToLongBits >>> 40);
        int i17 = i13 + 4;
        this.f5973g = i17;
        bArr5[i16] = (byte) (jDoubleToLongBits >>> 32);
        int i18 = i13 + 5;
        this.f5973g = i18;
        bArr5[i17] = (byte) (jDoubleToLongBits >>> 24);
        int i19 = i13 + 6;
        this.f5973g = i19;
        bArr5[i18] = (byte) (jDoubleToLongBits >>> 16);
        int i20 = i13 + 7;
        this.f5973g = i20;
        bArr5[i19] = (byte) (jDoubleToLongBits >>> 8);
        this.f5973g = i13 + 8;
        bArr5[i20] = (byte) jDoubleToLongBits;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: F1 */
    public void mo6949F1(double[] dArr) {
        if (dArr == null) {
            mo6995g2();
            return;
        }
        mo6988e1(dArr.length);
        for (double d10 : dArr) {
            mo6947E1(d10);
        }
        mo6996h();
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: H1 */
    public void mo6953H1(Enum r82) {
        if (r82 == null) {
            mo6995g2();
            return;
        }
        long j9 = this.f5967a.f5991k;
        if ((JSONWriter.Feature.WriteEnumUsingToString.mask & j9) != 0) {
            mo7023p2(r82.toString());
            return;
        }
        if ((j9 & JSONWriter.Feature.WriteEnumsUsingName.mask) != 0) {
            mo7023p2(r82.name());
            return;
        }
        int iOrdinal = r82.ordinal();
        if (iOrdinal < -16 || iOrdinal > 47) {
            mo6962O1(iOrdinal);
            return;
        }
        int i9 = this.f5973g;
        byte[] bArr = this.f6217p;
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
            this.f6217p = Arrays.copyOf(bArr, i10);
        }
        byte[] bArr2 = this.f6217p;
        int i12 = this.f5973g;
        this.f5973g = i12 + 1;
        bArr2[i12] = (byte) iOrdinal;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: I1 */
    public void mo6955I1(float f10) {
        if (f10 >= -262144.0f && f10 <= 262143.0f) {
            int i9 = (int) f10;
            if (i9 == f10) {
                m7366z2(this.f5973g + 1);
                byte[] bArr = this.f6217p;
                int i10 = this.f5973g;
                this.f5973g = i10 + 1;
                bArr[i10] = InterfaceC3351j.a.f6062A;
                mo6962O1(i9);
                return;
            }
        }
        m7366z2(this.f5973g + 5);
        byte[] bArr2 = this.f6217p;
        int i11 = this.f5973g;
        this.f5973g = i11 + 1;
        bArr2[i11] = InterfaceC3351j.a.f6064B;
        int iFloatToIntBits = Float.floatToIntBits(f10);
        byte[] bArr3 = this.f6217p;
        int i12 = this.f5973g;
        int i13 = i12 + 1;
        this.f5973g = i13;
        bArr3[i12] = (byte) (iFloatToIntBits >>> 24);
        int i14 = i12 + 2;
        this.f5973g = i14;
        bArr3[i13] = (byte) (iFloatToIntBits >>> 16);
        int i15 = i12 + 3;
        this.f5973g = i15;
        bArr3[i14] = (byte) (iFloatToIntBits >>> 8);
        this.f5973g = i12 + 4;
        bArr3[i15] = (byte) iFloatToIntBits;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: J1 */
    public void mo6957J1(float[] fArr) {
        if (fArr == null) {
            mo6995g2();
            return;
        }
        mo6988e1(fArr.length);
        for (float f10 : fArr) {
            mo6955I1(f10);
        }
        mo6996h();
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: K1 */
    public void mo6958K1(byte[] bArr) {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: L1 */
    public void mo6959L1(Instant instant) {
        if (instant == null) {
            mo6995g2();
            return;
        }
        m7366z2(this.f5973g + 1);
        byte[] bArr = this.f6217p;
        int i9 = this.f5973g;
        this.f5973g = i9 + 1;
        bArr[i9] = InterfaceC3351j.a.f6128s;
        long epochSecond = instant.getEpochSecond();
        int nano = instant.getNano();
        mo6964Q1(epochSecond);
        mo6962O1(nano);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: M1 */
    public void mo6960M1(short s9) {
        int i9 = this.f5973g + 3;
        byte[] bArr = this.f6217p;
        if (i9 - bArr.length > 0) {
            int length = bArr.length;
            int i10 = length + (length >> 1);
            if (i10 - i9 >= 0) {
                i9 = i10;
            }
            if (i9 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6217p = Arrays.copyOf(bArr, i9);
        }
        byte[] bArr2 = this.f6217p;
        int i11 = this.f5973g;
        int i12 = i11 + 1;
        this.f5973g = i12;
        bArr2[i11] = InterfaceC3351j.a.f6072G;
        int i13 = i11 + 2;
        this.f5973g = i13;
        bArr2[i12] = (byte) (s9 >>> 8);
        this.f5973g = i11 + 3;
        bArr2[i13] = (byte) s9;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: N1 */
    public void mo6961N1(short[] sArr) {
        if (sArr == null) {
            mo6995g2();
            return;
        }
        mo6988e1(sArr.length);
        for (short s9 : sArr) {
            mo6962O1(s9);
        }
        mo6996h();
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: O1 */
    public void mo6962O1(int i9) {
        if (i9 >= -16 && i9 <= 47) {
            int i10 = this.f5973g;
            byte[] bArr = this.f6217p;
            if (i10 == bArr.length) {
                int i11 = i10 + 1;
                int length = bArr.length;
                int i12 = length + (length >> 1);
                if (i12 - i11 >= 0) {
                    i11 = i12;
                }
                if (i11 - this.f5979m > 0) {
                    throw new OutOfMemoryError();
                }
                this.f6217p = Arrays.copyOf(bArr, i11);
            }
            byte[] bArr2 = this.f6217p;
            int i13 = this.f5973g;
            this.f5973g = i13 + 1;
            bArr2[i13] = (byte) i9;
            return;
        }
        if (i9 >= -2048 && i9 <= 2047) {
            int i14 = this.f5973g + 2;
            byte[] bArr3 = this.f6217p;
            if (i14 - bArr3.length > 0) {
                int length2 = bArr3.length;
                int i15 = length2 + (length2 >> 1);
                if (i15 - i14 >= 0) {
                    i14 = i15;
                }
                if (i14 - this.f5979m > 0) {
                    throw new OutOfMemoryError();
                }
                this.f6217p = Arrays.copyOf(bArr3, i14);
            }
            byte[] bArr4 = this.f6217p;
            int i16 = this.f5973g;
            int i17 = i16 + 1;
            this.f5973g = i17;
            bArr4[i16] = (byte) ((i9 >> 8) + 56);
            this.f5973g = i16 + 2;
            bArr4[i17] = (byte) i9;
            return;
        }
        if (i9 >= -262144 && i9 <= 262143) {
            int i18 = this.f5973g + 3;
            byte[] bArr5 = this.f6217p;
            if (i18 - bArr5.length > 0) {
                int length3 = bArr5.length;
                int i19 = length3 + (length3 >> 1);
                if (i19 - i18 >= 0) {
                    i18 = i19;
                }
                if (i18 - this.f5979m > 0) {
                    throw new OutOfMemoryError();
                }
                this.f6217p = Arrays.copyOf(bArr5, i18);
            }
            byte[] bArr6 = this.f6217p;
            int i20 = this.f5973g;
            int i21 = i20 + 1;
            this.f5973g = i21;
            bArr6[i20] = (byte) ((i9 >> 16) + 68);
            int i22 = i20 + 2;
            this.f5973g = i22;
            bArr6[i21] = (byte) (i9 >> 8);
            this.f5973g = i20 + 3;
            bArr6[i22] = (byte) i9;
            return;
        }
        int i23 = this.f5973g + 5;
        byte[] bArr7 = this.f6217p;
        if (i23 - bArr7.length > 0) {
            int length4 = bArr7.length;
            int i24 = length4 + (length4 >> 1);
            if (i24 - i23 >= 0) {
                i23 = i24;
            }
            if (i23 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6217p = Arrays.copyOf(bArr7, i23);
        }
        byte[] bArr8 = this.f6217p;
        int i25 = this.f5973g;
        int i26 = i25 + 1;
        this.f5973g = i26;
        bArr8[i25] = InterfaceC3351j.a.f6111j0;
        int i27 = i25 + 2;
        this.f5973g = i27;
        bArr8[i26] = (byte) (i9 >>> 24);
        int i28 = i25 + 3;
        this.f5973g = i28;
        bArr8[i27] = (byte) (i9 >>> 16);
        int i29 = i25 + 4;
        this.f5973g = i29;
        bArr8[i28] = (byte) (i9 >>> 8);
        this.f5973g = i25 + 5;
        bArr8[i29] = (byte) i9;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: P1 */
    public void mo6963P1(int[] iArr) {
        if (iArr == null) {
            mo7012m1();
            return;
        }
        int length = iArr.length;
        this.f5972f++;
        int i9 = this.f5973g;
        byte[] bArr = this.f6217p;
        if (i9 == bArr.length) {
            int i10 = i9 + 1;
            int length2 = bArr.length;
            int i11 = length2 + (length2 >> 1);
            if (i11 - i10 >= 0) {
                i10 = i11;
            }
            if (i10 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6217p = Arrays.copyOf(bArr, i10);
        }
        if (length <= 15) {
            byte[] bArr2 = this.f6217p;
            int i12 = this.f5973g;
            this.f5973g = i12 + 1;
            bArr2[i12] = (byte) (length + ErrorConstant.ERROR_GET_PROCESS_NULL);
        } else {
            byte[] bArr3 = this.f6217p;
            int i13 = this.f5973g;
            this.f5973g = i13 + 1;
            bArr3[i13] = InterfaceC3351j.a.f6108i;
            mo6962O1(length);
        }
        for (int i14 : iArr) {
            if (i14 >= -16 && i14 <= 47) {
                int i15 = this.f5973g;
                byte[] bArr4 = this.f6217p;
                if (i15 == bArr4.length) {
                    int i16 = i15 + 1;
                    int length3 = bArr4.length;
                    int i17 = length3 + (length3 >> 1);
                    if (i17 - i16 >= 0) {
                        i16 = i17;
                    }
                    if (i16 - this.f5979m > 0) {
                        throw new OutOfMemoryError();
                    }
                    this.f6217p = Arrays.copyOf(bArr4, i16);
                }
                byte[] bArr5 = this.f6217p;
                int i18 = this.f5973g;
                this.f5973g = i18 + 1;
                bArr5[i18] = (byte) i14;
            } else if (i14 >= -2048 && i14 <= 2047) {
                int i19 = this.f5973g + 2;
                byte[] bArr6 = this.f6217p;
                if (i19 - bArr6.length > 0) {
                    int length4 = bArr6.length;
                    int i20 = length4 + (length4 >> 1);
                    if (i20 - i19 >= 0) {
                        i19 = i20;
                    }
                    if (i19 - this.f5979m > 0) {
                        throw new OutOfMemoryError();
                    }
                    this.f6217p = Arrays.copyOf(bArr6, i19);
                }
                byte[] bArr7 = this.f6217p;
                int i21 = this.f5973g;
                int i22 = i21 + 1;
                this.f5973g = i22;
                bArr7[i21] = (byte) ((i14 >> 8) + 56);
                this.f5973g = i21 + 2;
                bArr7[i22] = (byte) i14;
            } else if (i14 < -262144 || i14 > 262143) {
                int i23 = this.f5973g + 5;
                byte[] bArr8 = this.f6217p;
                if (i23 - bArr8.length > 0) {
                    int length5 = bArr8.length;
                    int i24 = length5 + (length5 >> 1);
                    if (i24 - i23 >= 0) {
                        i23 = i24;
                    }
                    if (i23 - this.f5979m > 0) {
                        throw new OutOfMemoryError();
                    }
                    this.f6217p = Arrays.copyOf(bArr8, i23);
                }
                byte[] bArr9 = this.f6217p;
                int i25 = this.f5973g;
                int i26 = i25 + 1;
                this.f5973g = i26;
                bArr9[i25] = InterfaceC3351j.a.f6111j0;
                int i27 = i25 + 2;
                this.f5973g = i27;
                bArr9[i26] = (byte) (i14 >>> 24);
                int i28 = i25 + 3;
                this.f5973g = i28;
                bArr9[i27] = (byte) (i14 >>> 16);
                int i29 = i25 + 4;
                this.f5973g = i29;
                bArr9[i28] = (byte) (i14 >>> 8);
                this.f5973g = i25 + 5;
                bArr9[i29] = (byte) i14;
            } else {
                int i30 = this.f5973g + 3;
                byte[] bArr10 = this.f6217p;
                if (i30 - bArr10.length > 0) {
                    int length6 = bArr10.length;
                    int i31 = length6 + (length6 >> 1);
                    if (i31 - i30 >= 0) {
                        i30 = i31;
                    }
                    if (i30 - this.f5979m > 0) {
                        throw new OutOfMemoryError();
                    }
                    this.f6217p = Arrays.copyOf(bArr10, i30);
                }
                byte[] bArr11 = this.f6217p;
                int i32 = this.f5973g;
                int i33 = i32 + 1;
                this.f5973g = i33;
                bArr11[i32] = (byte) ((i14 >> 16) + 68);
                int i34 = i32 + 2;
                this.f5973g = i34;
                bArr11[i33] = (byte) (i14 >> 8);
                this.f5973g = i32 + 3;
                bArr11[i34] = (byte) i14;
            }
        }
        this.f5972f--;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: Q1 */
    public void mo6964Q1(long j9) {
        if (j9 >= -8 && j9 <= 15) {
            int i9 = this.f5973g;
            byte[] bArr = this.f6217p;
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
                this.f6217p = Arrays.copyOf(bArr, i10);
            }
            byte[] bArr2 = this.f6217p;
            int i12 = this.f5973g;
            this.f5973g = i12 + 1;
            bArr2[i12] = (byte) (j9 - 32);
            return;
        }
        if (j9 >= -2048 && j9 <= 2047) {
            int i13 = this.f5973g + 2;
            byte[] bArr3 = this.f6217p;
            if (i13 - bArr3.length > 0) {
                int length2 = bArr3.length;
                int i14 = length2 + (length2 >> 1);
                if (i14 - i13 >= 0) {
                    i13 = i14;
                }
                if (i13 - this.f5979m > 0) {
                    throw new OutOfMemoryError();
                }
                this.f6217p = Arrays.copyOf(bArr3, i13);
            }
            byte[] bArr4 = this.f6217p;
            int i15 = this.f5973g;
            int i16 = i15 + 1;
            this.f5973g = i16;
            bArr4[i15] = (byte) ((j9 >> 8) - 48);
            this.f5973g = i15 + 2;
            bArr4[i16] = (byte) j9;
            return;
        }
        if (j9 >= -262144 && j9 <= 262143) {
            int i17 = this.f5973g + 3;
            byte[] bArr5 = this.f6217p;
            if (i17 - bArr5.length > 0) {
                int length3 = bArr5.length;
                int i18 = length3 + (length3 >> 1);
                if (i18 - i17 >= 0) {
                    i17 = i18;
                }
                if (i17 - this.f5979m > 0) {
                    throw new OutOfMemoryError();
                }
                this.f6217p = Arrays.copyOf(bArr5, i17);
            }
            byte[] bArr6 = this.f6217p;
            int i19 = this.f5973g;
            int i20 = i19 + 1;
            this.f5973g = i20;
            bArr6[i19] = (byte) ((j9 >> 16) - 60);
            int i21 = i19 + 2;
            this.f5973g = i21;
            bArr6[i20] = (byte) (j9 >> 8);
            this.f5973g = i19 + 3;
            bArr6[i21] = (byte) j9;
            return;
        }
        if (j9 >= -2147483648L && j9 <= 2147483647L) {
            int i22 = this.f5973g + 5;
            byte[] bArr7 = this.f6217p;
            if (i22 - bArr7.length > 0) {
                int length4 = bArr7.length;
                int i23 = length4 + (length4 >> 1);
                if (i23 - i22 >= 0) {
                    i22 = i23;
                }
                if (i22 - this.f5979m > 0) {
                    throw new OutOfMemoryError();
                }
                this.f6217p = Arrays.copyOf(bArr7, i22);
            }
            byte[] bArr8 = this.f6217p;
            int i24 = this.f5973g;
            int i25 = i24 + 1;
            this.f5973g = i25;
            bArr8[i24] = InterfaceC3351j.a.f6075J;
            int i26 = i24 + 2;
            this.f5973g = i26;
            bArr8[i25] = (byte) (j9 >>> 24);
            int i27 = i24 + 3;
            this.f5973g = i27;
            bArr8[i26] = (byte) (j9 >>> 16);
            int i28 = i24 + 4;
            this.f5973g = i28;
            bArr8[i27] = (byte) (j9 >>> 8);
            this.f5973g = i24 + 5;
            bArr8[i28] = (byte) j9;
            return;
        }
        int i29 = this.f5973g + 9;
        byte[] bArr9 = this.f6217p;
        if (i29 - bArr9.length > 0) {
            int length5 = bArr9.length;
            int i30 = length5 + (length5 >> 1);
            if (i30 - i29 >= 0) {
                i29 = i30;
            }
            if (i29 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6217p = Arrays.copyOf(bArr9, i29);
        }
        byte[] bArr10 = this.f6217p;
        int i31 = this.f5973g;
        int i32 = i31 + 1;
        this.f5973g = i32;
        bArr10[i31] = InterfaceC3351j.a.f6074I;
        int i33 = i31 + 2;
        this.f5973g = i33;
        bArr10[i32] = (byte) (j9 >>> 56);
        int i34 = i31 + 3;
        this.f5973g = i34;
        bArr10[i33] = (byte) (j9 >>> 48);
        int i35 = i31 + 4;
        this.f5973g = i35;
        bArr10[i34] = (byte) (j9 >>> 40);
        int i36 = i31 + 5;
        this.f5973g = i36;
        bArr10[i35] = (byte) (j9 >>> 32);
        int i37 = i31 + 6;
        this.f5973g = i37;
        bArr10[i36] = (byte) (j9 >>> 24);
        int i38 = i31 + 7;
        this.f5973g = i38;
        bArr10[i37] = (byte) (j9 >>> 16);
        int i39 = i31 + 8;
        this.f5973g = i39;
        bArr10[i38] = (byte) (j9 >>> 8);
        this.f5973g = i31 + 9;
        bArr10[i39] = (byte) j9;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: R1 */
    public void mo6965R1(long[] jArr) {
        if (jArr == null) {
            mo7012m1();
            return;
        }
        int length = jArr.length;
        this.f5972f++;
        int i9 = this.f5973g;
        byte[] bArr = this.f6217p;
        if (i9 == bArr.length) {
            int i10 = i9 + 1;
            int length2 = bArr.length;
            int i11 = length2 + (length2 >> 1);
            if (i11 - i10 >= 0) {
                i10 = i11;
            }
            if (i10 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6217p = Arrays.copyOf(bArr, i10);
        }
        if (length <= 15) {
            byte[] bArr2 = this.f6217p;
            int i12 = this.f5973g;
            this.f5973g = i12 + 1;
            bArr2[i12] = (byte) (length + ErrorConstant.ERROR_GET_PROCESS_NULL);
        } else {
            byte[] bArr3 = this.f6217p;
            int i13 = this.f5973g;
            this.f5973g = i13 + 1;
            bArr3[i13] = InterfaceC3351j.a.f6108i;
            mo6962O1(length);
        }
        for (long j9 : jArr) {
            if (j9 >= -16 && j9 <= 47) {
                int i14 = this.f5973g;
                byte[] bArr4 = this.f6217p;
                if (i14 == bArr4.length) {
                    int i15 = i14 + 1;
                    int length3 = bArr4.length;
                    int i16 = length3 + (length3 >> 1);
                    if (i16 - i15 >= 0) {
                        i15 = i16;
                    }
                    if (i15 - this.f5979m > 0) {
                        throw new OutOfMemoryError();
                    }
                    this.f6217p = Arrays.copyOf(bArr4, i15);
                }
                byte[] bArr5 = this.f6217p;
                int i17 = this.f5973g;
                this.f5973g = i17 + 1;
                bArr5[i17] = (byte) j9;
            } else if (j9 >= -2048 && j9 <= 2047) {
                int i18 = this.f5973g + 2;
                byte[] bArr6 = this.f6217p;
                if (i18 - bArr6.length > 0) {
                    int length4 = bArr6.length;
                    int i19 = length4 + (length4 >> 1);
                    if (i19 - i18 >= 0) {
                        i18 = i19;
                    }
                    if (i18 - this.f5979m > 0) {
                        throw new OutOfMemoryError();
                    }
                    this.f6217p = Arrays.copyOf(bArr6, i18);
                }
                byte[] bArr7 = this.f6217p;
                int i20 = this.f5973g;
                int i21 = i20 + 1;
                this.f5973g = i21;
                bArr7[i20] = (byte) ((j9 >> 8) - 48);
                this.f5973g = i20 + 2;
                bArr7[i21] = (byte) j9;
            } else if (j9 < -262144 || j9 > 262143) {
                int i22 = this.f5973g + 9;
                byte[] bArr8 = this.f6217p;
                if (i22 - bArr8.length > 0) {
                    int length5 = bArr8.length;
                    int i23 = length5 + (length5 >> 1);
                    if (i23 - i22 >= 0) {
                        i22 = i23;
                    }
                    if (i22 - this.f5979m > 0) {
                        throw new OutOfMemoryError();
                    }
                    this.f6217p = Arrays.copyOf(bArr8, i22);
                }
                byte[] bArr9 = this.f6217p;
                int i24 = this.f5973g;
                int i25 = i24 + 1;
                this.f5973g = i25;
                bArr9[i24] = InterfaceC3351j.a.f6074I;
                int i26 = i24 + 2;
                this.f5973g = i26;
                bArr9[i25] = (byte) (j9 >>> 56);
                int i27 = i24 + 3;
                this.f5973g = i27;
                bArr9[i26] = (byte) (j9 >>> 48);
                int i28 = i24 + 4;
                this.f5973g = i28;
                bArr9[i27] = (byte) (j9 >>> 40);
                int i29 = i24 + 5;
                this.f5973g = i29;
                bArr9[i28] = (byte) (j9 >>> 32);
                int i30 = i24 + 6;
                this.f5973g = i30;
                bArr9[i29] = (byte) (j9 >>> 24);
                int i31 = i24 + 7;
                this.f5973g = i31;
                bArr9[i30] = (byte) (j9 >>> 16);
                int i32 = i24 + 8;
                this.f5973g = i32;
                bArr9[i31] = (byte) (j9 >>> 8);
                this.f5973g = i24 + 9;
                bArr9[i32] = (byte) j9;
            } else {
                int i33 = this.f5973g + 3;
                byte[] bArr10 = this.f6217p;
                if (i33 - bArr10.length > 0) {
                    int length6 = bArr10.length;
                    int i34 = length6 + (length6 >> 1);
                    if (i34 - i33 >= 0) {
                        i33 = i34;
                    }
                    if (i33 - this.f5979m > 0) {
                        throw new OutOfMemoryError();
                    }
                    this.f6217p = Arrays.copyOf(bArr10, i33);
                }
                byte[] bArr11 = this.f6217p;
                int i35 = this.f5973g;
                int i36 = i35 + 1;
                this.f5973g = i36;
                bArr11[i35] = (byte) ((j9 >> 16) - 60);
                int i37 = i35 + 2;
                this.f5973g = i37;
                bArr11[i36] = (byte) (j9 >> 8);
                this.f5973g = i35 + 3;
                bArr11[i37] = (byte) j9;
            }
        }
        this.f5972f--;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: S1 */
    public void mo6966S1(byte b2) {
        int i9 = this.f5973g + 2;
        byte[] bArr = this.f6217p;
        if (i9 - bArr.length > 0) {
            int length = bArr.length;
            int i10 = length + (length >> 1);
            if (i10 - i9 >= 0) {
                i9 = i10;
            }
            if (i9 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6217p = Arrays.copyOf(bArr, i9);
        }
        byte[] bArr2 = this.f6217p;
        int i11 = this.f5973g;
        int i12 = i11 + 1;
        this.f5973g = i12;
        bArr2[i11] = InterfaceC3351j.a.f6073H;
        this.f5973g = i11 + 2;
        bArr2[i12] = b2;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: T1 */
    public void mo6967T1(LocalDate localDate) {
        if (localDate == null) {
            mo6995g2();
            return;
        }
        m7366z2(this.f5973g + 5);
        byte[] bArr = this.f6217p;
        int i9 = this.f5973g;
        this.f5973g = i9 + 1;
        bArr[i9] = InterfaceC3351j.a.f6118n;
        int year = localDate.getYear();
        byte[] bArr2 = this.f6217p;
        int i10 = this.f5973g;
        int i11 = i10 + 1;
        this.f5973g = i11;
        bArr2[i10] = (byte) (year >>> 8);
        int i12 = i10 + 2;
        this.f5973g = i12;
        bArr2[i11] = (byte) year;
        this.f5973g = i10 + 3;
        bArr2[i12] = (byte) localDate.getMonthValue();
        byte[] bArr3 = this.f6217p;
        int i13 = this.f5973g;
        this.f5973g = i13 + 1;
        bArr3[i13] = (byte) localDate.getDayOfMonth();
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: U1 */
    public void mo6968U1(LocalDateTime localDateTime) {
        if (localDateTime == null) {
            mo6995g2();
            return;
        }
        m7366z2(this.f5973g + 8);
        byte[] bArr = this.f6217p;
        int i9 = this.f5973g;
        this.f5973g = i9 + 1;
        bArr[i9] = InterfaceC3351j.a.f6116m;
        int year = localDateTime.getYear();
        byte[] bArr2 = this.f6217p;
        int i10 = this.f5973g;
        int i11 = i10 + 1;
        this.f5973g = i11;
        bArr2[i10] = (byte) (year >>> 8);
        int i12 = i10 + 2;
        this.f5973g = i12;
        bArr2[i11] = (byte) year;
        this.f5973g = i10 + 3;
        bArr2[i12] = (byte) localDateTime.getMonthValue();
        byte[] bArr3 = this.f6217p;
        int i13 = this.f5973g;
        this.f5973g = i13 + 1;
        bArr3[i13] = (byte) localDateTime.getDayOfMonth();
        byte[] bArr4 = this.f6217p;
        int i14 = this.f5973g;
        this.f5973g = i14 + 1;
        bArr4[i14] = (byte) localDateTime.getHour();
        byte[] bArr5 = this.f6217p;
        int i15 = this.f5973g;
        this.f5973g = i15 + 1;
        bArr5[i15] = (byte) localDateTime.getMinute();
        byte[] bArr6 = this.f6217p;
        int i16 = this.f5973g;
        this.f5973g = i16 + 1;
        bArr6[i16] = (byte) localDateTime.getSecond();
        mo6962O1(localDateTime.getNano());
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: V1 */
    public void mo6969V1(LocalTime localTime) {
        if (localTime == null) {
            mo6995g2();
            return;
        }
        m7366z2(this.f5973g + 4);
        byte[] bArr = this.f6217p;
        int i9 = this.f5973g;
        int i10 = i9 + 1;
        this.f5973g = i10;
        bArr[i9] = InterfaceC3351j.a.f6114l;
        this.f5973g = i9 + 2;
        bArr[i10] = (byte) localTime.getHour();
        byte[] bArr2 = this.f6217p;
        int i11 = this.f5973g;
        this.f5973g = i11 + 1;
        bArr2[i11] = (byte) localTime.getMinute();
        byte[] bArr3 = this.f6217p;
        int i12 = this.f5973g;
        this.f5973g = i12 + 1;
        bArr3[i12] = (byte) localTime.getSecond();
        mo6962O1(localTime.getNano());
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: W1 */
    public void mo6970W1(long j9) {
        if (j9 % 1000 == 0) {
            long j10 = j9 / 1000;
            if (j10 >= -2147483648L && j10 <= 2147483647L) {
                int i9 = (int) j10;
                int i10 = this.f5973g + 5;
                byte[] bArr = this.f6217p;
                if (i10 - bArr.length > 0) {
                    int length = bArr.length;
                    int i11 = length + (length >> 1);
                    if (i11 - i10 >= 0) {
                        i10 = i11;
                    }
                    if (i10 - this.f5979m > 0) {
                        throw new OutOfMemoryError();
                    }
                    this.f6217p = Arrays.copyOf(bArr, i10);
                }
                byte[] bArr2 = this.f6217p;
                int i12 = this.f5973g;
                int i13 = i12 + 1;
                this.f5973g = i13;
                bArr2[i12] = InterfaceC3351j.a.f6124q;
                int i14 = i12 + 2;
                this.f5973g = i14;
                bArr2[i13] = (byte) (i9 >>> 24);
                int i15 = i12 + 3;
                this.f5973g = i15;
                bArr2[i14] = (byte) (i9 >>> 16);
                int i16 = i12 + 4;
                this.f5973g = i16;
                bArr2[i15] = (byte) (i9 >>> 8);
                this.f5973g = i12 + 5;
                bArr2[i16] = (byte) i9;
                return;
            }
            if (j10 % 60000 == 0) {
                long j11 = j10 / 60;
                if (j11 >= -2147483648L && j11 <= 2147483647L) {
                    int i17 = (int) j11;
                    int i18 = this.f5973g + 5;
                    byte[] bArr3 = this.f6217p;
                    if (i18 - bArr3.length > 0) {
                        int length2 = bArr3.length;
                        int i19 = length2 + (length2 >> 1);
                        if (i19 - i18 >= 0) {
                            i18 = i19;
                        }
                        if (i18 - this.f5979m > 0) {
                            throw new OutOfMemoryError();
                        }
                        this.f6217p = Arrays.copyOf(bArr3, i18);
                    }
                    byte[] bArr4 = this.f6217p;
                    int i20 = this.f5973g;
                    int i21 = i20 + 1;
                    this.f5973g = i21;
                    bArr4[i20] = InterfaceC3351j.a.f6126r;
                    int i22 = i20 + 2;
                    this.f5973g = i22;
                    bArr4[i21] = (byte) (i17 >>> 24);
                    int i23 = i20 + 3;
                    this.f5973g = i23;
                    bArr4[i22] = (byte) (i17 >>> 16);
                    int i24 = i20 + 4;
                    this.f5973g = i24;
                    bArr4[i23] = (byte) (i17 >>> 8);
                    this.f5973g = i20 + 5;
                    bArr4[i24] = (byte) i17;
                    return;
                }
            }
        }
        int i25 = this.f5973g + 9;
        byte[] bArr5 = this.f6217p;
        if (i25 - bArr5.length > 0) {
            int length3 = bArr5.length;
            int i26 = length3 + (length3 >> 1);
            if (i26 - i25 >= 0) {
                i25 = i26;
            }
            if (i25 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6217p = Arrays.copyOf(bArr5, i25);
        }
        byte[] bArr6 = this.f6217p;
        int i27 = this.f5973g;
        int i28 = i27 + 1;
        this.f5973g = i28;
        bArr6[i27] = InterfaceC3351j.a.f6122p;
        int i29 = i27 + 2;
        this.f5973g = i29;
        bArr6[i28] = (byte) (j9 >>> 56);
        int i30 = i27 + 3;
        this.f5973g = i30;
        bArr6[i29] = (byte) (j9 >>> 48);
        int i31 = i27 + 4;
        this.f5973g = i31;
        bArr6[i30] = (byte) (j9 >>> 40);
        int i32 = i27 + 5;
        this.f5973g = i32;
        bArr6[i31] = (byte) (j9 >>> 32);
        int i33 = i27 + 6;
        this.f5973g = i33;
        bArr6[i32] = (byte) (j9 >>> 24);
        int i34 = i27 + 7;
        this.f5973g = i34;
        bArr6[i33] = (byte) (j9 >>> 16);
        int i35 = i27 + 8;
        this.f5973g = i35;
        bArr6[i34] = (byte) (j9 >>> 8);
        this.f5973g = i27 + 9;
        bArr6[i35] = (byte) j9;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: b2 */
    public void mo6982b2(byte[] bArr) {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C3359l.m7336v(this.f6216o, this.f6217p);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: d1 */
    public void mo6986d1() {
        throw new JSONException("unsupported operation");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00fa  */
    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: d2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo6987d2(byte[] bArr, long j9) {
        int iM19893e;
        boolean z9;
        int iMo7343b;
        InterfaceC3707u2 interfaceC3707u2 = this.f6218q;
        if (interfaceC3707u2 != null && (iMo7343b = interfaceC3707u2.mo7343b(j9)) != -1) {
            int i9 = this.f5973g + 2;
            byte[] bArr2 = this.f6217p;
            if (i9 - bArr2.length > 0) {
                int length = bArr2.length;
                int i10 = length + (length >> 1);
                if (i10 - i9 >= 0) {
                    i9 = i10;
                }
                if (i9 - this.f5979m > 0) {
                    throw new OutOfMemoryError();
                }
                this.f6217p = Arrays.copyOf(bArr2, i9);
            }
            byte[] bArr3 = this.f6217p;
            int i11 = this.f5973g;
            this.f5973g = i11 + 1;
            bArr3[i11] = InterfaceC3351j.a.f6069D0;
            mo6962O1(-iMo7343b);
            return;
        }
        if ((this.f5967a.f5991k & JSONWriter.Feature.WriteNameAsSymbol.mask) == 0) {
            int length2 = this.f5973g + bArr.length;
            byte[] bArr4 = this.f6217p;
            if (length2 - bArr4.length > 0) {
                int length3 = bArr4.length;
                int i12 = length3 + (length3 >> 1);
                if (i12 - length2 >= 0) {
                    length2 = i12;
                }
                if (length2 - this.f5979m > 0) {
                    throw new OutOfMemoryError();
                }
                this.f6217p = Arrays.copyOf(bArr4, length2);
            }
            System.arraycopy(bArr, 0, this.f6217p, this.f5973g, bArr.length);
            this.f5973g += bArr.length;
            return;
        }
        C5890a c5890a = this.f6219r;
        if (c5890a != null) {
            iM19893e = c5890a.m19893e(j9, this.f6220s);
            int i13 = this.f6220s;
            z9 = true;
            if (iM19893e == i13) {
                this.f6220s = i13 + 1;
            }
            if (!z9) {
                int i14 = this.f5973g + 2;
                byte[] bArr5 = this.f6217p;
                if (i14 - bArr5.length > 0) {
                    int length4 = bArr5.length;
                    int i15 = length4 + (length4 >> 1);
                    if (i15 - i14 >= 0) {
                        i14 = i15;
                    }
                    if (i14 - this.f5979m > 0) {
                        throw new OutOfMemoryError();
                    }
                    this.f6217p = Arrays.copyOf(bArr5, i14);
                }
                byte[] bArr6 = this.f6217p;
                int i16 = this.f5973g;
                int i17 = i16 + 1;
                this.f5973g = i17;
                bArr6[i16] = InterfaceC3351j.a.f6069D0;
                if (iM19893e < -16 || iM19893e > 47) {
                    mo6962O1(iM19893e);
                    return;
                } else {
                    this.f5973g = i16 + 2;
                    bArr6[i17] = (byte) iM19893e;
                    return;
                }
            }
            int length5 = this.f5973g + 2 + bArr.length;
            byte[] bArr7 = this.f6217p;
            if (length5 - bArr7.length > 0) {
                int length6 = bArr7.length;
                int i18 = length6 + (length6 >> 1);
                if (i18 - length5 >= 0) {
                    length5 = i18;
                }
                if (length5 - this.f5979m > 0) {
                    throw new OutOfMemoryError();
                }
                this.f6217p = Arrays.copyOf(bArr7, length5);
            }
            byte[] bArr8 = this.f6217p;
            int i19 = this.f5973g;
            int i20 = i19 + 1;
            this.f5973g = i20;
            bArr8[i19] = InterfaceC3351j.a.f6069D0;
            System.arraycopy(bArr, 0, bArr8, i20, bArr.length);
            int length7 = this.f5973g + bArr.length;
            this.f5973g = length7;
            if (iM19893e < -16 || iM19893e > 47) {
                mo6962O1(iM19893e);
                return;
            }
            byte[] bArr9 = this.f6217p;
            this.f5973g = length7 + 1;
            bArr9[length7] = (byte) iM19893e;
            return;
        }
        C5890a c5890a2 = new C5890a();
        this.f6219r = c5890a2;
        int i21 = this.f6220s;
        this.f6220s = i21 + 1;
        c5890a2.m19892d(j9, i21);
        iM19893e = i21;
        z9 = false;
        if (!z9) {
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: e1 */
    public void mo6988e1(int i9) {
        this.f5972f++;
        int i10 = this.f5973g;
        byte[] bArr = this.f6217p;
        if (i10 == bArr.length) {
            int i11 = i10 + 1;
            int length = bArr.length;
            int i12 = length + (length >> 1);
            if (i12 - i11 >= 0) {
                i11 = i12;
            }
            if (i11 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6217p = Arrays.copyOf(bArr, i11);
        }
        if (i9 <= 15) {
            byte[] bArr2 = this.f6217p;
            int i13 = this.f5973g;
            this.f5973g = i13 + 1;
            bArr2[i13] = (byte) (i9 + ErrorConstant.ERROR_GET_PROCESS_NULL);
            return;
        }
        byte[] bArr3 = this.f6217p;
        int i14 = this.f5973g;
        this.f5973g = i14 + 1;
        bArr3[i14] = InterfaceC3351j.a.f6108i;
        mo6962O1(i9);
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
        int i9 = this.f5973g;
        byte[] bArr = this.f6217p;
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
            this.f6217p = Arrays.copyOf(bArr, i10);
        }
        byte[] bArr2 = this.f6217p;
        int i12 = this.f5973g;
        this.f5973g = i12 + 1;
        bArr2[i12] = InterfaceC3351j.a.f6112k;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: g2 */
    public void mo6995g2() {
        int i9 = this.f5973g;
        byte[] bArr = this.f6217p;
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
            this.f6217p = Arrays.copyOf(bArr, i10);
        }
        byte[] bArr2 = this.f6217p;
        int i12 = this.f5973g;
        this.f5973g = i12 + 1;
        bArr2[i12] = InterfaceC3351j.a.f6130t;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: h */
    public void mo6996h() {
        this.f5972f--;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: h1 */
    public void mo6997h1(JSONObject jSONObject) {
        if (jSONObject == null) {
            mo6995g2();
            return;
        }
        mo6994g1();
        for (Map.Entry<String, Object> entry : jSONObject.entrySet()) {
            mo7009l1(entry.getKey());
            mo7009l1(entry.getValue());
        }
        mo6999i();
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: i */
    public void mo6999i() {
        this.f5972f--;
        int i9 = this.f5973g;
        byte[] bArr = this.f6217p;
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
            this.f6217p = Arrays.copyOf(bArr, i10);
        }
        byte[] bArr2 = this.f6217p;
        int i12 = this.f5973g;
        this.f5973g = i12 + 1;
        bArr2[i12] = InterfaceC3351j.a.f6110j;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: i1 */
    public void mo7001i1(List list) {
        if (list == null) {
            mo7012m1();
            return;
        }
        int size = list.size();
        mo6988e1(size);
        for (int i9 = 0; i9 < size; i9++) {
            mo7009l1(list.get(i9));
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: i2 */
    public void mo7002i2(byte b2) {
        int i9 = this.f5973g;
        byte[] bArr = this.f6217p;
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
            this.f6217p = Arrays.copyOf(bArr, i10);
        }
        byte[] bArr2 = this.f6217p;
        int i12 = this.f5973g;
        this.f5973g = i12 + 1;
        bArr2[i12] = b2;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: j */
    public int mo7003j(OutputStream outputStream) throws IOException {
        int i9 = this.f5973g;
        outputStream.write(this.f6217p, 0, i9);
        this.f5973g = 0;
        return i9;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: j1 */
    public void mo7004j1(Map map) {
        if (map == null) {
            mo6995g2();
            return;
        }
        mo6994g1();
        for (Map.Entry entry : map.entrySet()) {
            mo7009l1(entry.getKey());
            mo7009l1(entry.getValue());
        }
        mo6999i();
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: j2 */
    public void mo7005j2(char c10) {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: k1 */
    public void mo7006k1(char c10) {
        throw new JSONException("unsupported operation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: k2 */
    public void mo7007k2(String str) {
        throw new JSONException("unsupported operation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: l1 */
    public void mo7009l1(Object obj) {
        if (obj == null) {
            mo6995g2();
            return;
        }
        boolean z9 = (this.f5967a.f5991k & JSONWriter.Feature.FieldBased.mask) != 0;
        Class<?> cls = obj.getClass();
        InterfaceC7577o2 interfaceC7577o2M24972i = this.f5967a.f5981a.m24972i(cls, cls, z9);
        if (m7025q0()) {
            interfaceC7577o2M24972i.mo6507z(this, obj, null, null, 0L);
        } else {
            interfaceC7577o2M24972i.mo6503m(this, obj, null, null, 0L);
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: l2 */
    public void mo7010l2(byte[] bArr) {
        int length = this.f5973g + bArr.length;
        byte[] bArr2 = this.f6217p;
        if (length - bArr2.length > 0) {
            int length2 = bArr2.length;
            int i9 = length2 + (length2 >> 1);
            if (i9 - length >= 0) {
                length = i9;
            }
            if (length - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6217p = Arrays.copyOf(bArr2, length);
        }
        System.arraycopy(bArr, 0, this.f6217p, this.f5973g, bArr.length);
        this.f5973g += bArr.length;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: m1 */
    public void mo7012m1() {
        int i9 = this.f5973g;
        byte[] bArr = this.f6217p;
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
            this.f6217p = Arrays.copyOf(bArr, i10);
        }
        if ((this.f5967a.f5991k & (JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullListAsEmpty.mask)) != 0) {
            byte[] bArr2 = this.f6217p;
            int i12 = this.f5973g;
            this.f5973g = i12 + 1;
            bArr2[i12] = -108;
            return;
        }
        byte[] bArr3 = this.f6217p;
        int i13 = this.f5973g;
        this.f5973g = i13 + 1;
        bArr3[i13] = InterfaceC3351j.a.f6130t;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: n0 */
    public InterfaceC3707u2 mo7014n0() {
        return this.f6218q;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: n1 */
    public void mo7015n1(byte[] bArr) {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: n2 */
    public void mo7016n2(String str) {
        int i9 = this.f5973g;
        byte[] bArr = this.f6217p;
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
            this.f6217p = Arrays.copyOf(bArr, i10);
        }
        byte[] bArr2 = this.f6217p;
        int i12 = this.f5973g;
        this.f5973g = i12 + 1;
        bArr2[i12] = InterfaceC3351j.a.f6098d;
        if (str == this.f5977k) {
            mo7023p2("#-1");
        } else {
            mo7023p2(str);
        }
        this.f5977k = str;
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
            mo6995g2();
            return;
        }
        if (bigInteger.compareTo(f6214t) < 0 || bigInteger.compareTo(f6215u) > 0) {
            byte[] byteArray = bigInteger.toByteArray();
            m7366z2(this.f5973g + 5 + byteArray.length);
            byte[] bArr = this.f6217p;
            int i9 = this.f5973g;
            this.f5973g = i9 + 1;
            bArr[i9] = InterfaceC3351j.a.f6071F;
            mo6962O1(byteArray.length);
            System.arraycopy(byteArray, 0, this.f6217p, this.f5973g, byteArray.length);
            this.f5973g += byteArray.length;
            return;
        }
        int i10 = this.f5973g;
        byte[] bArr2 = this.f6217p;
        if (i10 == bArr2.length) {
            int i11 = i10 + 1;
            int length = bArr2.length;
            int i12 = length + (length >> 1);
            if (i12 - i11 >= 0) {
                i11 = i12;
            }
            if (i11 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6217p = Arrays.copyOf(bArr2, i11);
        }
        byte[] bArr3 = this.f6217p;
        int i13 = this.f5973g;
        this.f5973g = i13 + 1;
        bArr3[i13] = InterfaceC3351j.a.f6070E;
        mo6964Q1(bigInteger.longValue());
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: p2 */
    public void mo7023p2(String str) {
        boolean z9;
        if (str == null) {
            mo6995g2();
            return;
        }
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        if (charArray.length < 47) {
            int i9 = this.f5973g;
            int i10 = i9 + 1 + length;
            byte[] bArr = this.f6217p;
            if (i10 - bArr.length > 0) {
                int length2 = bArr.length;
                int i11 = length2 + (length2 >> 1);
                if (i11 - i10 >= 0) {
                    i10 = i11;
                }
                if (i10 - this.f5979m > 0) {
                    throw new OutOfMemoryError();
                }
                this.f6217p = Arrays.copyOf(bArr, i10);
            }
            byte[] bArr2 = this.f6217p;
            int i12 = this.f5973g;
            this.f5973g = i12 + 1;
            bArr2[i12] = (byte) (length + 73);
            int i13 = 0;
            while (true) {
                if (i13 >= charArray.length) {
                    z9 = true;
                    break;
                }
                char c10 = charArray[i13];
                if (c10 > 127) {
                    z9 = false;
                    break;
                }
                byte[] bArr3 = this.f6217p;
                int i14 = this.f5973g;
                this.f5973g = i14 + 1;
                bArr3[i14] = (byte) c10;
                i13++;
            }
            if (z9) {
                return;
            } else {
                this.f5973g = i9;
            }
        } else {
            z9 = true;
        }
        int length3 = charArray.length & (-4);
        int i15 = 0;
        while (i15 < length3) {
            char c11 = charArray[i15];
            char c12 = charArray[i15 + 1];
            char c13 = charArray[i15 + 2];
            char c14 = charArray[i15 + 3];
            if (c11 > 127 || c12 > 127 || c13 > 127 || c14 > 127) {
                z9 = false;
                break;
            }
            i15 += 4;
        }
        if (z9) {
            while (true) {
                if (i15 >= charArray.length) {
                    break;
                }
                if (charArray[i15] > 127) {
                    z9 = false;
                    break;
                }
                i15++;
            }
        }
        int i16 = (z9 ? length : length * 3) + this.f5973g + 6;
        byte[] bArr4 = this.f6217p;
        if (i16 - bArr4.length > 0) {
            int length4 = bArr4.length;
            int i17 = length4 + (length4 >> 1);
            if (i17 - i16 >= 0) {
                i16 = i17;
            }
            if (i16 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6217p = Arrays.copyOf(bArr4, i16);
        }
        if (!z9) {
            int length5 = charArray.length * 3;
            int iM7365A2 = m7365A2(length5);
            m7366z2(this.f5973g + length5 + iM7365A2 + 1);
            int iM7977e = ((C3755z.m7977e(charArray, 0, charArray.length, this.f6217p, (this.f5973g + iM7365A2) + 1) - this.f5973g) - iM7365A2) - 1;
            int iM7365A22 = m7365A2(iM7977e);
            if (iM7365A2 != iM7365A22) {
                byte[] bArr5 = this.f6217p;
                int i18 = this.f5973g;
                System.arraycopy(bArr5, iM7365A2 + i18 + 1, bArr5, i18 + iM7365A22 + 1, iM7977e);
            }
            byte[] bArr6 = this.f6217p;
            int i19 = this.f5973g;
            int i20 = i19 + 1;
            this.f5973g = i20;
            bArr6[i19] = InterfaceC3351j.a.f6141y0;
            if (iM7977e >= -16 && iM7977e <= 47) {
                this.f5973g = i19 + 2;
                bArr6[i20] = (byte) iM7977e;
            } else if (iM7977e < -2048 || iM7977e > 2047) {
                mo6962O1(iM7977e);
            } else {
                int i21 = i19 + 2;
                this.f5973g = i21;
                bArr6[i20] = (byte) ((iM7977e >> 8) + 56);
                this.f5973g = i19 + 3;
                bArr6[i21] = (byte) iM7977e;
            }
            this.f5973g += iM7977e;
            return;
        }
        if (length <= 47) {
            byte[] bArr7 = this.f6217p;
            int i22 = this.f5973g;
            this.f5973g = i22 + 1;
            bArr7[i22] = (byte) (length + 73);
        } else if (length < -2048 || length > 2047) {
            byte[] bArr8 = this.f6217p;
            int i23 = this.f5973g;
            this.f5973g = i23 + 1;
            bArr8[i23] = InterfaceC3351j.a.f6139x0;
            mo6962O1(length);
        } else {
            byte[] bArr9 = this.f6217p;
            int i24 = this.f5973g;
            int i25 = i24 + 1;
            this.f5973g = i25;
            bArr9[i24] = InterfaceC3351j.a.f6139x0;
            int i26 = i24 + 2;
            this.f5973g = i26;
            bArr9[i25] = (byte) ((length >> 8) + 56);
            this.f5973g = i24 + 3;
            bArr9[i26] = (byte) length;
        }
        for (char c15 : charArray) {
            byte[] bArr10 = this.f6217p;
            int i27 = this.f5973g;
            this.f5973g = i27 + 1;
            bArr10[i27] = (byte) c15;
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: q1 */
    public void mo7026q1(byte[] bArr) {
        if (bArr == null) {
            mo6995g2();
            return;
        }
        m7366z2(this.f5973g + 6 + bArr.length);
        byte[] bArr2 = this.f6217p;
        int i9 = this.f5973g;
        this.f5973g = i9 + 1;
        bArr2[i9] = InterfaceC3351j.a.f6094b;
        mo6962O1(bArr.length);
        System.arraycopy(bArr, 0, this.f6217p, this.f5973g, bArr.length);
        this.f5973g += bArr.length;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: q2 */
    public void mo7027q2(char[] cArr) {
        if (cArr == null) {
            mo6995g2();
            return;
        }
        int length = cArr.length;
        for (char c10 : cArr) {
            if (c10 > 127) {
                mo7023p2(new String(cArr));
                return;
            }
        }
        if (length <= 47) {
            byte[] bArr = this.f6217p;
            int i9 = this.f5973g;
            this.f5973g = i9 + 1;
            bArr[i9] = (byte) (length + 73);
        } else {
            byte[] bArr2 = this.f6217p;
            int i10 = this.f5973g;
            this.f5973g = i10 + 1;
            bArr2[i10] = InterfaceC3351j.a.f6139x0;
            mo6962O1(length);
        }
        for (char c11 : cArr) {
            byte[] bArr3 = this.f6217p;
            int i11 = this.f5973g;
            this.f5973g = i11 + 1;
            bArr3[i11] = (byte) c11;
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: r1 */
    public void mo7029r1(boolean z9) {
        int i9 = this.f5973g;
        byte[] bArr = this.f6217p;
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
            this.f6217p = Arrays.copyOf(bArr, i10);
        }
        byte[] bArr2 = this.f6217p;
        int i12 = this.f5973g;
        this.f5973g = i12 + 1;
        bArr2[i12] = z9 ? InterfaceC3351j.a.f6134v : InterfaceC3351j.a.f6132u;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: r2 */
    public void mo7030r2(char[] cArr, int i9, int i10, boolean z9) {
        if (cArr == null) {
            mo6995g2();
            return;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (cArr[i11 + i9] > 127) {
                mo7023p2(new String(cArr, i9, i10));
                return;
            }
        }
        if (i10 <= 47) {
            byte[] bArr = this.f6217p;
            int i12 = this.f5973g;
            this.f5973g = i12 + 1;
            bArr[i12] = (byte) (i10 + 73);
        } else {
            byte[] bArr2 = this.f6217p;
            int i13 = this.f5973g;
            this.f5973g = i13 + 1;
            bArr2[i13] = InterfaceC3351j.a.f6139x0;
            mo6962O1(i10);
        }
        for (int i14 = 0; i14 < i10; i14++) {
            byte[] bArr3 = this.f6217p;
            int i15 = this.f5973g;
            this.f5973g = i15 + 1;
            bArr3[i15] = (byte) cArr[i9 + i14];
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: s1 */
    public void mo7032s1(boolean[] zArr) {
        if (zArr == null) {
            mo6995g2();
            return;
        }
        mo6988e1(zArr.length);
        for (boolean z9 : zArr) {
            mo7029r1(z9);
        }
        mo6996h();
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: s2 */
    public void mo7033s2() {
        int i9 = this.f5973g;
        byte[] bArr = this.f6217p;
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
            this.f6217p = Arrays.copyOf(bArr, i10);
        }
        byte[] bArr2 = this.f6217p;
        int i12 = this.f5973g;
        this.f5973g = i12 + 1;
        bArr2[i12] = InterfaceC3351j.a.f6130t;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: t2 */
    public void mo7036t2(String str) {
        int iMo7342a;
        if (str == null) {
            mo6995g2();
            return;
        }
        InterfaceC3707u2 interfaceC3707u2 = this.f6218q;
        if (interfaceC3707u2 == null || (iMo7342a = interfaceC3707u2.mo7342a(str)) < 0) {
            mo7023p2(str);
        } else {
            mo7002i2(InterfaceC3351j.a.f6139x0);
            mo6962O1(-iMo7342a);
        }
    }

    public String toString() {
        if (this.f6217p.length == 0) {
            return "<empty>";
        }
        JSONReader jSONReaderM6723O1 = JSONReader.m6723O1(mo7040v());
        JSONWriter jSONWriterM6924K0 = JSONWriter.m6924K0();
        try {
            jSONWriterM6924K0.mo7009l1(jSONReaderM6723O1.mo6801Z1());
            return jSONWriterM6924K0.toString();
        } catch (Exception unused) {
            return C3347i.m7273M(this.f6217p[0]) + ", bytes length " + this.f5973g;
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: u1 */
    public void mo7038u1(char c10) {
        int i9 = this.f5973g;
        byte[] bArr = this.f6217p;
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
            this.f6217p = Arrays.copyOf(bArr, i10);
        }
        byte[] bArr2 = this.f6217p;
        int i12 = this.f5973g;
        this.f5973g = i12 + 1;
        bArr2[i12] = InterfaceC3351j.a.f6092a;
        mo6962O1(c10);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: u2 */
    public void mo7039u2(int i9, int i10, int i11) {
        throw new JSONException("unsupported operation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: v */
    public byte[] mo7040v() {
        return Arrays.copyOf(this.f6217p, this.f5973g);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: v1 */
    public void mo7042v1() {
        throw new JSONException("UnsupportedOperation");
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: v2 */
    public void mo7043v2(String str) {
        int iM19890b;
        C5890a c5890a;
        int i9 = this.f5973g;
        byte[] bArr = this.f6217p;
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
            this.f6217p = Arrays.copyOf(bArr, i10);
        }
        byte[] bArr2 = this.f6217p;
        int i12 = this.f5973g;
        this.f5973g = i12 + 1;
        bArr2[i12] = InterfaceC3351j.a.f6096c;
        long jM7964a = C3753x.m7964a(str);
        InterfaceC3707u2 interfaceC3707u2 = this.f6218q;
        if (interfaceC3707u2 != null) {
            iM19890b = interfaceC3707u2.mo7343b(jM7964a);
            if (iM19890b == -1 && (c5890a = this.f6219r) != null) {
                iM19890b = c5890a.m19890b(jM7964a);
            }
        } else {
            C5890a c5890a2 = this.f6219r;
            iM19890b = c5890a2 != null ? c5890a2.m19890b(jM7964a) : -1;
        }
        if (iM19890b == -1) {
            if (this.f6219r == null) {
                this.f6219r = new C5890a();
            }
            C5890a c5890a3 = this.f6219r;
            int i13 = this.f6220s;
            this.f6220s = i13 + 1;
            c5890a3.m19892d(jM7964a, i13);
            mo7023p2(str);
            mo6962O1(i13);
            return;
        }
        int i14 = this.f5973g;
        byte[] bArr3 = this.f6217p;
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
            this.f6217p = Arrays.copyOf(bArr3, i15);
        }
        mo6962O1(iM19890b);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: w1 */
    public void mo7045w1() {
        throw new JSONException("unsupported operation");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009f  */
    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: w2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo7046w2(byte[] bArr, long j9) {
        int iM19893e;
        boolean z9;
        int iMo7343b;
        InterfaceC3707u2 interfaceC3707u2 = this.f6218q;
        if (interfaceC3707u2 != null && (iMo7343b = interfaceC3707u2.mo7343b(j9)) != -1) {
            int i9 = this.f5973g + 2;
            byte[] bArr2 = this.f6217p;
            if (i9 - bArr2.length > 0) {
                int length = bArr2.length;
                int i10 = length + (length >> 1);
                if (i10 - i9 >= 0) {
                    i9 = i10;
                }
                if (i9 - this.f5979m > 0) {
                    throw new OutOfMemoryError();
                }
                this.f6217p = Arrays.copyOf(bArr2, i9);
            }
            byte[] bArr3 = this.f6217p;
            int i11 = this.f5973g;
            this.f5973g = i11 + 1;
            bArr3[i11] = InterfaceC3351j.a.f6096c;
            mo6962O1(-iMo7343b);
            return false;
        }
        C5890a c5890a = this.f6219r;
        if (c5890a != null) {
            iM19893e = c5890a.m19893e(j9, this.f6220s);
            int i12 = this.f6220s;
            if (iM19893e != i12) {
                z9 = true;
                if (!z9) {
                    int i13 = this.f5973g;
                    byte[] bArr4 = this.f6217p;
                    if (i13 == bArr4.length) {
                        int i14 = i13 + 1;
                        int length2 = bArr4.length;
                        int i15 = length2 + (length2 >> 1);
                        if (i15 - i14 >= 0) {
                            i14 = i15;
                        }
                        if (i14 - this.f5979m > 0) {
                            throw new OutOfMemoryError();
                        }
                        this.f6217p = Arrays.copyOf(bArr4, i14);
                    }
                    byte[] bArr5 = this.f6217p;
                    int i16 = this.f5973g;
                    this.f5973g = i16 + 1;
                    bArr5[i16] = InterfaceC3351j.a.f6096c;
                    mo6962O1(iM19893e);
                    return false;
                }
                int length3 = this.f5973g + 2 + bArr.length;
                byte[] bArr6 = this.f6217p;
                if (length3 - bArr6.length > 0) {
                    int length4 = bArr6.length;
                    int i17 = length4 + (length4 >> 1);
                    if (i17 - length3 >= 0) {
                        length3 = i17;
                    }
                    if (length3 - this.f5979m > 0) {
                        throw new OutOfMemoryError();
                    }
                    this.f6217p = Arrays.copyOf(bArr6, length3);
                }
                byte[] bArr7 = this.f6217p;
                int i18 = this.f5973g;
                int i19 = i18 + 1;
                this.f5973g = i19;
                bArr7[i18] = InterfaceC3351j.a.f6096c;
                System.arraycopy(bArr, 0, bArr7, i19, bArr.length);
                int length5 = this.f5973g + bArr.length;
                this.f5973g = length5;
                if (iM19893e < -16 || iM19893e > 47) {
                    mo6962O1(iM19893e);
                } else {
                    byte[] bArr8 = this.f6217p;
                    this.f5973g = length5 + 1;
                    bArr8[length5] = (byte) iM19893e;
                }
                return false;
            }
            this.f6220s = i12 + 1;
        } else {
            int i20 = this.f6220s;
            this.f6220s = i20 + 1;
            this.f6219r = new C5890a(j9, i20);
            iM19893e = i20;
        }
        z9 = false;
        if (!z9) {
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: x1 */
    public void mo7048x1(int i9, int i10, int i11, int i12, int i13, int i14) {
        m7366z2(this.f5973g + 8);
        byte[] bArr = this.f6217p;
        int i15 = this.f5973g;
        int i16 = i15 + 1;
        this.f5973g = i16;
        bArr[i15] = InterfaceC3351j.a.f6116m;
        int i17 = i15 + 2;
        this.f5973g = i17;
        bArr[i16] = (byte) (i9 >>> 8);
        int i18 = i15 + 3;
        this.f5973g = i18;
        bArr[i17] = (byte) i9;
        int i19 = i15 + 4;
        this.f5973g = i19;
        bArr[i18] = (byte) i10;
        int i20 = i15 + 5;
        this.f5973g = i20;
        bArr[i19] = (byte) i11;
        int i21 = i15 + 6;
        this.f5973g = i21;
        bArr[i20] = (byte) i12;
        int i22 = i15 + 7;
        this.f5973g = i22;
        bArr[i21] = (byte) i13;
        this.f5973g = i15 + 8;
        bArr[i22] = (byte) i14;
        mo6962O1(0);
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
        m7366z2(this.f5973g + 18);
        byte[] bArr = this.f6217p;
        int i9 = this.f5973g;
        int i10 = i9 + 1;
        this.f5973g = i10;
        bArr[i9] = InterfaceC3351j.a.f6094b;
        int i11 = i9 + 2;
        this.f5973g = i11;
        bArr[i10] = InterfaceC3351j.a.f6093a0;
        int i12 = i9 + 3;
        this.f5973g = i12;
        bArr[i11] = (byte) (mostSignificantBits >>> 56);
        int i13 = i9 + 4;
        this.f5973g = i13;
        bArr[i12] = (byte) (mostSignificantBits >>> 48);
        int i14 = i9 + 5;
        this.f5973g = i14;
        bArr[i13] = (byte) (mostSignificantBits >>> 40);
        int i15 = i9 + 6;
        this.f5973g = i15;
        bArr[i14] = (byte) (mostSignificantBits >>> 32);
        int i16 = i9 + 7;
        this.f5973g = i16;
        bArr[i15] = (byte) (mostSignificantBits >>> 24);
        int i17 = i9 + 8;
        this.f5973g = i17;
        bArr[i16] = (byte) (mostSignificantBits >>> 16);
        int i18 = i9 + 9;
        this.f5973g = i18;
        bArr[i17] = (byte) (mostSignificantBits >>> 8);
        int i19 = i9 + 10;
        this.f5973g = i19;
        bArr[i18] = (byte) mostSignificantBits;
        int i20 = i9 + 11;
        this.f5973g = i20;
        bArr[i19] = (byte) (leastSignificantBits >>> 56);
        int i21 = i9 + 12;
        this.f5973g = i21;
        bArr[i20] = (byte) (leastSignificantBits >>> 48);
        int i22 = i9 + 13;
        this.f5973g = i22;
        bArr[i21] = (byte) (leastSignificantBits >>> 40);
        int i23 = i9 + 14;
        this.f5973g = i23;
        bArr[i22] = (byte) (leastSignificantBits >>> 32);
        int i24 = i9 + 15;
        this.f5973g = i24;
        bArr[i23] = (byte) (leastSignificantBits >>> 24);
        int i25 = i9 + 16;
        this.f5973g = i25;
        bArr[i24] = (byte) (leastSignificantBits >>> 16);
        int i26 = i9 + 17;
        this.f5973g = i26;
        bArr[i25] = (byte) (leastSignificantBits >>> 8);
        this.f5973g = i9 + 18;
        bArr[i26] = (byte) leastSignificantBits;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: y1 */
    public void mo7051y1(int i9, int i10, int i11, int i12, int i13, int i14) {
        m7366z2(this.f5973g + 8);
        byte[] bArr = this.f6217p;
        int i15 = this.f5973g;
        int i16 = i15 + 1;
        this.f5973g = i16;
        bArr[i15] = InterfaceC3351j.a.f6116m;
        int i17 = i15 + 2;
        this.f5973g = i17;
        bArr[i16] = (byte) (i9 >>> 8);
        int i18 = i15 + 3;
        this.f5973g = i18;
        bArr[i17] = (byte) i9;
        int i19 = i15 + 4;
        this.f5973g = i19;
        bArr[i18] = (byte) i10;
        int i20 = i15 + 5;
        this.f5973g = i20;
        bArr[i19] = (byte) i11;
        int i21 = i15 + 6;
        this.f5973g = i21;
        bArr[i20] = (byte) i12;
        int i22 = i15 + 7;
        this.f5973g = i22;
        bArr[i21] = (byte) i13;
        this.f5973g = i15 + 8;
        bArr[i22] = (byte) i14;
        mo6962O1(0);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: y2 */
    public void mo7052y2(ZonedDateTime zonedDateTime) {
        if (zonedDateTime == null) {
            mo6995g2();
            return;
        }
        m7366z2(this.f5973g + 8);
        byte[] bArr = this.f6217p;
        int i9 = this.f5973g;
        this.f5973g = i9 + 1;
        bArr[i9] = InterfaceC3351j.a.f6120o;
        int year = zonedDateTime.getYear();
        byte[] bArr2 = this.f6217p;
        int i10 = this.f5973g;
        int i11 = i10 + 1;
        this.f5973g = i11;
        bArr2[i10] = (byte) (year >>> 8);
        int i12 = i10 + 2;
        this.f5973g = i12;
        bArr2[i11] = (byte) year;
        this.f5973g = i10 + 3;
        bArr2[i12] = (byte) zonedDateTime.getMonthValue();
        byte[] bArr3 = this.f6217p;
        int i13 = this.f5973g;
        this.f5973g = i13 + 1;
        bArr3[i13] = (byte) zonedDateTime.getDayOfMonth();
        byte[] bArr4 = this.f6217p;
        int i14 = this.f5973g;
        this.f5973g = i14 + 1;
        bArr4[i14] = (byte) zonedDateTime.getHour();
        byte[] bArr5 = this.f6217p;
        int i15 = this.f5973g;
        this.f5973g = i15 + 1;
        bArr5[i15] = (byte) zonedDateTime.getMinute();
        byte[] bArr6 = this.f6217p;
        int i16 = this.f5973g;
        this.f5973g = i16 + 1;
        bArr6[i16] = (byte) zonedDateTime.getSecond();
        mo6962O1(zonedDateTime.getNano());
        mo7023p2(zonedDateTime.getZone().getId());
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: z1 */
    public void mo7054z1(int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, boolean z9) {
        throw new JSONException("unsupported operation");
    }

    /* renamed from: z2 */
    public void m7366z2(int i9) {
        byte[] bArr = this.f6217p;
        if (i9 - bArr.length > 0) {
            int length = bArr.length;
            int i10 = length + (length >> 1);
            if (i10 - i9 >= 0) {
                i9 = i10;
            }
            if (i9 - this.f5979m > 0) {
                throw new OutOfMemoryError();
            }
            this.f6217p = Arrays.copyOf(bArr, i9);
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: D1 */
    public void mo6945D1(BigDecimal bigDecimal, long j9) {
        mo6942C1(bigDecimal);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: Z1 */
    public void mo6976Z1(String str) {
        mo7023p2(str);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: f1 */
    public void mo6991f1(Object obj, int i9) {
        if (m6946E0(obj)) {
            mo7043v2(obj.getClass().getName());
        }
        this.f5972f++;
        int i10 = this.f5973g;
        byte[] bArr = this.f6217p;
        if (i10 == bArr.length) {
            int i11 = i10 + 1;
            int length = bArr.length;
            int i12 = length + (length >> 1);
            if (i12 - i11 >= 0) {
                i11 = i12;
            }
            if (i11 - this.f5979m <= 0) {
                this.f6217p = Arrays.copyOf(bArr, i11);
            } else {
                throw new OutOfMemoryError();
            }
        }
        if (i9 <= 15) {
            byte[] bArr2 = this.f6217p;
            int i13 = this.f5973g;
            this.f5973g = i13 + 1;
            bArr2[i13] = (byte) (i9 + ErrorConstant.ERROR_GET_PROCESS_NULL);
            return;
        }
        byte[] bArr3 = this.f6217p;
        int i14 = this.f5973g;
        this.f5973g = i14 + 1;
        bArr3[i14] = InterfaceC3351j.a.f6108i;
        mo6962O1(i9);
    }
}
