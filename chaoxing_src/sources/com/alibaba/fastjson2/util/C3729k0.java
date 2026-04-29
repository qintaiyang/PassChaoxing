package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.C3319b;
import com.alibaba.fastjson2.InterfaceC3351j;
import java.lang.reflect.Array;
import java.math.BigInteger;
import p179d1.InterfaceC5687r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.util.k0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3729k0 {

    /* renamed from: a */
    public static final int[][] f7201a;

    /* renamed from: b */
    public static final int[][] f7202b;

    static {
        Class cls = Integer.TYPE;
        f7201a = (int[][]) Array.newInstance((Class<?>) cls, 326, 4);
        f7202b = (int[][]) Array.newInstance((Class<?>) cls, 291, 4);
        BigInteger bigInteger = BigInteger.ONE;
        BigInteger bigIntegerSubtract = bigInteger.shiftLeft(31).subtract(bigInteger);
        BigInteger bigIntegerSubtract2 = bigInteger.shiftLeft(31).subtract(bigInteger);
        int i9 = 0;
        while (i9 < 326) {
            BigInteger bigIntegerPow = BigInteger.valueOf(5L).pow(i9);
            int iBitLength = bigIntegerPow.bitLength();
            int i10 = i9 == 0 ? 1 : (int) (((i9 * 23219280) + 9999999) / 10000000);
            if (i10 != iBitLength) {
                throw new IllegalStateException(iBitLength + " != " + i10);
            }
            if (i9 < f7201a.length) {
                for (int i11 = 0; i11 < 4; i11++) {
                    f7201a[i9][i11] = bigIntegerPow.shiftRight((iBitLength - 121) + ((3 - i11) * 31)).and(bigIntegerSubtract).intValue();
                }
            }
            if (i9 < f7202b.length) {
                int i12 = iBitLength + InterfaceC5687r.f17552i0;
                BigInteger bigInteger2 = BigInteger.ONE;
                BigInteger bigIntegerAdd = bigInteger2.shiftLeft(i12).divide(bigIntegerPow).add(bigInteger2);
                for (int i13 = 0; i13 < 4; i13++) {
                    if (i13 == 0) {
                        f7202b[i9][i13] = bigIntegerAdd.shiftRight((3 - i13) * 31).intValue();
                    } else {
                        f7202b[i9][i13] = bigIntegerAdd.shiftRight((3 - i13) * 31).and(bigIntegerSubtract2).intValue();
                    }
                }
            }
            i9++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x02d8  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m7877a(double d10, byte[] bArr, int i9) {
        int i10;
        long j9;
        boolean z9;
        boolean z10;
        long j10;
        byte b2;
        long j11;
        boolean z11;
        int iMax;
        long j12;
        long j13;
        boolean z12;
        long j14;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z13;
        boolean z14;
        int i15;
        int i16;
        int i17;
        int i18;
        if (!Double.isNaN(d10)) {
            if (d10 == Double.POSITIVE_INFINITY) {
                bArr[i9] = 73;
                bArr[i9 + 1] = 110;
                bArr[i9 + 2] = 102;
                bArr[i9 + 3] = InterfaceC3351j.a.f6129s0;
                bArr[i9 + 4] = 110;
                bArr[i9 + 5] = InterfaceC3351j.a.f6129s0;
                bArr[i9 + 6] = 116;
                i14 = i9 + 8;
                bArr[i9 + 7] = InterfaceC3351j.a.f6139x0;
            } else if (d10 == Double.NEGATIVE_INFINITY) {
                bArr[i9] = 45;
                bArr[i9 + 1] = 73;
                bArr[i9 + 2] = 110;
                bArr[i9 + 3] = 102;
                bArr[i9 + 4] = InterfaceC3351j.a.f6129s0;
                bArr[i9 + 5] = 110;
                bArr[i9 + 6] = InterfaceC3351j.a.f6129s0;
                bArr[i9 + 7] = 116;
                i18 = i9 + 9;
                bArr[i9 + 8] = InterfaceC3351j.a.f6139x0;
            } else {
                long jDoubleToLongBits = Double.doubleToLongBits(d10);
                if (jDoubleToLongBits == 0) {
                    bArr[i9] = InterfaceC3351j.a.f6099d0;
                    bArr[i9 + 1] = 46;
                    i18 = i9 + 3;
                    bArr[i9 + 2] = InterfaceC3351j.a.f6099d0;
                } else if (jDoubleToLongBits == Long.MIN_VALUE) {
                    bArr[i9] = 45;
                    bArr[i9 + 1] = InterfaceC3351j.a.f6099d0;
                    bArr[i9 + 2] = 46;
                    i14 = i9 + 4;
                    bArr[i9 + 3] = InterfaceC3351j.a.f6099d0;
                } else {
                    int i19 = (int) ((jDoubleToLongBits >>> 52) & 2047);
                    long j15 = jDoubleToLongBits & C3319b.f6027e;
                    if (i19 == 0) {
                        i10 = -1074;
                    } else {
                        i10 = i19 - 1075;
                        j15 |= 4503599627370496L;
                    }
                    boolean z15 = jDoubleToLongBits < 0;
                    boolean z16 = (j15 & 1) == 0;
                    long j16 = 4 * j15;
                    long j17 = j16 + 2;
                    int i20 = (j15 != 4503599627370496L || i19 <= 1) ? 1 : 0;
                    long j18 = (j16 - 1) - i20;
                    int i21 = i10 - 2;
                    int i22 = 3;
                    if (i21 >= 0) {
                        j10 = 10000000;
                        iMax = Math.max(0, ((int) ((i21 * 3010299) / 10000000)) - 1);
                        int i23 = (((-i21) + iMax) + ((iMax == 0 ? 1 : (int) (((iMax * 23219280) + 9999999) / 10000000)) + InterfaceC5687r.f17552i0)) - 114;
                        if (i23 < 0) {
                            throw new IllegalArgumentException("" + i23);
                        }
                        int[] iArr = f7202b[iMax];
                        long j19 = j16 >>> 31;
                        long j20 = j16 & 2147483647L;
                        int i24 = iArr[0];
                        j9 = 0;
                        z9 = z15;
                        b2 = InterfaceC3351j.a.f6099d0;
                        int i25 = iArr[1];
                        z10 = z16;
                        int i26 = iArr[2];
                        int i27 = iArr[3];
                        long j21 = ((((((((((((j20 * i27) >>> 31) + (i26 * j20)) + (j19 * i27)) >>> 31) + (i25 * j20)) + (i26 * j19)) >>> 31) + (i24 * j20)) + (i25 * j19)) >>> 21) + ((i24 * j19) << 10)) >>> i23;
                        long j22 = j17 >>> 31;
                        long j23 = j17 & 2147483647L;
                        long j24 = ((((((((((((j23 * i27) >>> 31) + (i26 * j23)) + (j22 * i27)) >>> 31) + (i25 * j23)) + (i26 * j22)) >>> 31) + (i24 * j23)) + (i25 * j22)) >>> 21) + ((i24 * j22) << 10)) >>> i23;
                        long j25 = j18 >>> 31;
                        long j26 = j18 & 2147483647L;
                        j12 = ((((((((((((j26 * i27) >>> 31) + (i26 * j26)) + (j25 * i27)) >>> 31) + (i25 * j26)) + (i26 * j25)) >>> 31) + (i24 * j26)) + (i25 * j25)) >>> 21) + ((i24 * j25) << 10)) >>> i23;
                        if (iMax <= 21) {
                            long j27 = j16 % 5;
                            if (j27 == 0) {
                                if (j27 != 0) {
                                    i17 = 0;
                                } else if (j16 % 25 != 0) {
                                    i17 = 1;
                                } else if (j16 % 125 != 0) {
                                    i17 = 2;
                                } else if (j16 % 625 != 0) {
                                    i17 = 3;
                                } else {
                                    long j28 = j16 / 625;
                                    i17 = 4;
                                    while (j28 > 0 && j28 % 5 == 0) {
                                        j28 /= 5;
                                        i17++;
                                    }
                                }
                                z14 = i17 >= iMax;
                                j13 = j24;
                                z13 = false;
                                z12 = z13;
                                z11 = z14;
                                j11 = j21;
                            } else if (z10) {
                                if (j18 % 5 != 0) {
                                    i16 = 0;
                                } else if (j18 % 25 != 0) {
                                    i16 = 1;
                                } else if (j18 % 125 != 0) {
                                    i16 = 2;
                                } else if (j18 % 625 != 0) {
                                    i16 = 3;
                                } else {
                                    long j29 = j18 / 625;
                                    i16 = 4;
                                    while (j29 > 0 && j29 % 5 == 0) {
                                        j29 /= 5;
                                        i16++;
                                    }
                                }
                                z13 = i16 >= iMax;
                                j13 = j24;
                                z14 = false;
                                z12 = z13;
                                z11 = z14;
                                j11 = j21;
                            } else {
                                if (j17 % 5 != 0) {
                                    i15 = 0;
                                } else if (j17 % 25 != 0) {
                                    i15 = 1;
                                } else if (j17 % 125 != 0) {
                                    i15 = 2;
                                } else if (j17 % 625 != 0) {
                                    i15 = 3;
                                } else {
                                    long j30 = j17 / 625;
                                    i15 = 4;
                                    while (j30 > 0 && j30 % 5 == 0) {
                                        j30 /= 5;
                                        i15++;
                                    }
                                }
                                j13 = i15 >= iMax ? j24 - 1 : j24;
                                z13 = false;
                                z14 = false;
                                z12 = z13;
                                z11 = z14;
                                j11 = j21;
                            }
                        }
                    } else {
                        j9 = 0;
                        z9 = z15;
                        z10 = z16;
                        j10 = 10000000;
                        b2 = InterfaceC3351j.a.f6099d0;
                        int iMax2 = Math.max(0, ((int) ((r1 * 6989700) / 10000000)) - 1);
                        int i28 = (-i21) - iMax2;
                        int i29 = (iMax2 - ((i28 == 0 ? 1 : (int) (((i28 * 23219280) + 9999999) / 10000000)) - 121)) - 114;
                        if (i29 < 0) {
                            throw new IllegalArgumentException("" + i29);
                        }
                        int[] iArr2 = f7201a[i28];
                        long j31 = j16 >>> 31;
                        long j32 = j16 & 2147483647L;
                        int i30 = iArr2[0];
                        long j33 = i30 * j31;
                        int i31 = iArr2[1];
                        long j34 = i31 * j31;
                        int i32 = iArr2[2];
                        long j35 = i32 * j31;
                        int i33 = iArr2[3];
                        long j36 = ((((((((((((j32 * i33) >>> 31) + (i32 * j32)) + (i33 * j31)) >>> 31) + (i31 * j32)) + j35) >>> 31) + (i30 * j32)) + j34) >>> 21) + (j33 << 10)) >>> i29;
                        long j37 = j17 >>> 31;
                        long j38 = j17 & 2147483647L;
                        j11 = j36;
                        long j39 = ((((((((((((j38 * i33) >>> 31) + (i32 * j38)) + (j37 * i33)) >>> 31) + (i31 * j38)) + (i32 * j37)) >>> 31) + (i30 * j38)) + (i31 * j37)) >>> 21) + ((i30 * j37) << 10)) >>> i29;
                        long j40 = j18 >>> 31;
                        long j41 = j18 & 2147483647L;
                        long j42 = ((((((((((((j41 * i33) >>> 31) + (i32 * j41)) + (j40 * i33)) >>> 31) + (i31 * j41)) + (i32 * j40)) >>> 31) + (i30 * j41)) + (i31 * j40)) >>> 21) + ((i30 * j40) << 10)) >>> i29;
                        int i34 = iMax2 + i21;
                        z11 = true;
                        if (iMax2 <= 1) {
                            if (z10) {
                                boolean z17 = i20 == 1;
                                iMax = i34;
                                j12 = j42;
                                j13 = j39;
                                z12 = z17;
                            } else {
                                iMax = i34;
                                j12 = j42;
                                j13 = j39 - 1;
                            }
                        } else if (iMax2 < 63) {
                            z11 = (((1 << (iMax2 - 1)) - 1) & j16) == 0;
                            iMax = i34;
                            j12 = j42;
                            j13 = j39;
                        } else {
                            iMax = i34;
                            j12 = j42;
                            j13 = j39;
                            z11 = false;
                        }
                        z12 = false;
                    }
                    if (j13 >= 1000000000000000000L) {
                        i22 = 19;
                    } else if (j13 >= 100000000000000000L) {
                        i22 = 18;
                    } else if (j13 >= 10000000000000000L) {
                        i22 = 17;
                    } else if (j13 >= 1000000000000000L) {
                        i22 = 16;
                    } else if (j13 >= 100000000000000L) {
                        i22 = 15;
                    } else if (j13 >= 10000000000000L) {
                        i22 = 14;
                    } else if (j13 >= 1000000000000L) {
                        i22 = 13;
                    } else if (j13 >= 100000000000L) {
                        i22 = 12;
                    } else if (j13 >= 10000000000L) {
                        i22 = 11;
                    } else if (j13 >= 1000000000) {
                        i22 = 10;
                    } else if (j13 >= 100000000) {
                        i22 = 9;
                    } else if (j13 >= j10) {
                        i22 = 8;
                    } else if (j13 >= 1000000) {
                        i22 = 7;
                    } else if (j13 >= 100000) {
                        i22 = 6;
                    } else if (j13 >= 10000) {
                        i22 = 5;
                    } else if (j13 >= 1000) {
                        i22 = 4;
                    } else if (j13 < 100) {
                        i22 = j13 >= 10 ? 2 : 1;
                    }
                    int i35 = iMax + i22;
                    int i36 = i35 - 1;
                    boolean z18 = i36 < -3 || i36 >= 7;
                    if (z12 || z11) {
                        int i37 = 0;
                        int i38 = 0;
                        while (true) {
                            long j43 = j13 / 10;
                            long j44 = j12 / 10;
                            if (j43 <= j44 || (j13 < 100 && z18)) {
                                break;
                            }
                            z12 &= j12 % 10 == j9;
                            z11 &= i37 == 0;
                            i37 = (int) (j11 % 10);
                            j11 /= 10;
                            i38++;
                            j13 = j43;
                            j12 = j44;
                        }
                        if (z12 && z10) {
                            while (j12 % 10 == j9 && (j13 >= 100 || !z18)) {
                                z11 &= i37 == 0;
                                i37 = (int) (j11 % 10);
                                j13 /= 10;
                                j11 /= 10;
                                j12 /= 10;
                                i38++;
                            }
                        }
                        if (z11 && i37 == 5 && j11 % 2 == j9) {
                            i37 = 4;
                        }
                        j14 = j11 + (((j11 != j12 || (z12 && z10)) && i37 < 5) ? 0 : 1);
                        i11 = i38;
                    } else {
                        i11 = 0;
                        int i39 = 0;
                        while (true) {
                            long j45 = j13 / 10;
                            long j46 = j12 / 10;
                            if (j45 <= j46 || (j13 < 100 && z18)) {
                                break;
                            }
                            i39 = (int) (j11 % 10);
                            j11 /= 10;
                            i11++;
                            j13 = j45;
                            j12 = j46;
                        }
                        j14 = j11 + ((j11 == j12 || i39 >= 5) ? 1 : 0);
                    }
                    int i40 = i22 - i11;
                    if (z9) {
                        i12 = i9 + 1;
                        bArr[i9] = 45;
                    } else {
                        i12 = i9;
                    }
                    if (!z18) {
                        if (i36 < 0) {
                            int i41 = i12 + 1;
                            bArr[i12] = b2;
                            int i42 = i12 + 2;
                            bArr[i41] = 46;
                            int i43 = -1;
                            while (i43 > i36) {
                                bArr[i42] = b2;
                                i43--;
                                i42++;
                            }
                            i13 = i42;
                            for (int i44 = 0; i44 < i40; i44++) {
                                bArr[((i42 + i40) - i44) - 1] = (byte) ((j14 % 10) + 48);
                                j14 /= 10;
                                i13++;
                            }
                        } else if (i35 >= i40) {
                            for (int i45 = 0; i45 < i40; i45++) {
                                bArr[((i12 + i40) - i45) - 1] = (byte) ((j14 % 10) + 48);
                                j14 /= 10;
                            }
                            int i46 = i12 + i40;
                            while (i40 < i35) {
                                bArr[i46] = b2;
                                i40++;
                                i46++;
                            }
                            bArr[i46] = 46;
                            bArr[i46 + 1] = b2;
                            i13 = i46 + 2;
                        } else {
                            int i47 = i12 + 1;
                            for (int i48 = 0; i48 < i40; i48++) {
                                if ((i40 - i48) - 1 == i36) {
                                    bArr[((i47 + i40) - i48) - 1] = 46;
                                    i47--;
                                }
                                bArr[((i47 + i40) - i48) - 1] = (byte) ((j14 % 10) + 48);
                                j14 /= 10;
                            }
                            i13 = i12 + i40 + 1;
                        }
                        return i13 - i9;
                    }
                    for (int i49 = 0; i49 < i40 - 1; i49++) {
                        int i50 = (int) (j14 % 10);
                        j14 /= 10;
                        bArr[(i12 + i40) - i49] = (byte) (i50 + 48);
                    }
                    bArr[i12] = (byte) ((j14 % 10) + 48);
                    bArr[i12 + 1] = 46;
                    int i51 = i12 + i40 + 1;
                    if (i40 == 1) {
                        bArr[i51] = b2;
                        i51++;
                    }
                    int i52 = i51 + 1;
                    bArr[i51] = 69;
                    if (i36 < 0) {
                        bArr[i52] = 45;
                        i36 = -i36;
                        i52 = i51 + 2;
                    }
                    if (i36 >= 100) {
                        int i53 = i52 + 1;
                        bArr[i52] = (byte) ((i36 / 100) + 48);
                        i36 %= 100;
                        i52 += 2;
                        bArr[i53] = (byte) ((i36 / 10) + 48);
                    } else if (i36 >= 10) {
                        bArr[i52] = (byte) ((i36 / 10) + 48);
                        i52++;
                    }
                    i14 = i52 + 1;
                    bArr[i52] = (byte) ((i36 % 10) + 48);
                }
            }
            return i14 - i9;
        }
        bArr[i9] = InterfaceC3351j.a.f6127r0;
        bArr[i9 + 1] = 97;
        i18 = i9 + 3;
        bArr[i9 + 2] = InterfaceC3351j.a.f6127r0;
        return i18 - i9;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x02d8  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m7878b(double d10, char[] cArr, int i9) {
        int i10;
        long j9;
        boolean z9;
        boolean z10;
        long j10;
        char c10;
        long j11;
        boolean z11;
        int iMax;
        long j12;
        long j13;
        boolean z12;
        long j14;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z13;
        boolean z14;
        int i15;
        int i16;
        int i17;
        int i18;
        if (!Double.isNaN(d10)) {
            if (d10 == Double.POSITIVE_INFINITY) {
                cArr[i9] = 'I';
                cArr[i9 + 1] = 'n';
                cArr[i9 + 2] = 'f';
                cArr[i9 + 3] = 'i';
                cArr[i9 + 4] = 'n';
                cArr[i9 + 5] = 'i';
                cArr[i9 + 6] = 't';
                i14 = i9 + 8;
                cArr[i9 + 7] = 'y';
            } else if (d10 == Double.NEGATIVE_INFINITY) {
                cArr[i9] = '-';
                cArr[i9 + 1] = 'I';
                cArr[i9 + 2] = 'n';
                cArr[i9 + 3] = 'f';
                cArr[i9 + 4] = 'i';
                cArr[i9 + 5] = 'n';
                cArr[i9 + 6] = 'i';
                cArr[i9 + 7] = 't';
                i18 = i9 + 9;
                cArr[i9 + 8] = 'y';
            } else {
                long jDoubleToLongBits = Double.doubleToLongBits(d10);
                if (jDoubleToLongBits == 0) {
                    cArr[i9] = '0';
                    cArr[i9 + 1] = '.';
                    i18 = i9 + 3;
                    cArr[i9 + 2] = '0';
                } else if (jDoubleToLongBits == Long.MIN_VALUE) {
                    cArr[i9] = '-';
                    cArr[i9 + 1] = '0';
                    cArr[i9 + 2] = '.';
                    i14 = i9 + 4;
                    cArr[i9 + 3] = '0';
                } else {
                    int i19 = (int) ((jDoubleToLongBits >>> 52) & 2047);
                    long j15 = jDoubleToLongBits & C3319b.f6027e;
                    if (i19 == 0) {
                        i10 = -1074;
                    } else {
                        i10 = i19 - 1075;
                        j15 |= 4503599627370496L;
                    }
                    boolean z15 = jDoubleToLongBits < 0;
                    boolean z16 = (j15 & 1) == 0;
                    long j16 = 4 * j15;
                    long j17 = j16 + 2;
                    int i20 = (j15 != 4503599627370496L || i19 <= 1) ? 1 : 0;
                    long j18 = (j16 - 1) - i20;
                    int i21 = i10 - 2;
                    int i22 = 3;
                    if (i21 >= 0) {
                        j10 = 10000000;
                        iMax = Math.max(0, ((int) ((i21 * 3010299) / 10000000)) - 1);
                        int i23 = (((-i21) + iMax) + ((iMax == 0 ? 1 : (int) (((iMax * 23219280) + 9999999) / 10000000)) + InterfaceC5687r.f17552i0)) - 114;
                        if (i23 < 0) {
                            throw new IllegalArgumentException("" + i23);
                        }
                        int[] iArr = f7202b[iMax];
                        long j19 = j16 >>> 31;
                        long j20 = j16 & 2147483647L;
                        int i24 = iArr[0];
                        j9 = 0;
                        z9 = z15;
                        c10 = '0';
                        int i25 = iArr[1];
                        z10 = z16;
                        int i26 = iArr[2];
                        int i27 = iArr[3];
                        long j21 = ((((((((((((j20 * i27) >>> 31) + (i26 * j20)) + (j19 * i27)) >>> 31) + (i25 * j20)) + (i26 * j19)) >>> 31) + (i24 * j20)) + (i25 * j19)) >>> 21) + ((i24 * j19) << 10)) >>> i23;
                        long j22 = j17 >>> 31;
                        long j23 = j17 & 2147483647L;
                        long j24 = ((((((((((((j23 * i27) >>> 31) + (i26 * j23)) + (j22 * i27)) >>> 31) + (i25 * j23)) + (i26 * j22)) >>> 31) + (i24 * j23)) + (i25 * j22)) >>> 21) + ((i24 * j22) << 10)) >>> i23;
                        long j25 = j18 >>> 31;
                        long j26 = j18 & 2147483647L;
                        j12 = ((((((((((((j26 * i27) >>> 31) + (i26 * j26)) + (j25 * i27)) >>> 31) + (i25 * j26)) + (i26 * j25)) >>> 31) + (i24 * j26)) + (i25 * j25)) >>> 21) + ((i24 * j25) << 10)) >>> i23;
                        if (iMax <= 21) {
                            long j27 = j16 % 5;
                            if (j27 == 0) {
                                if (j27 != 0) {
                                    i17 = 0;
                                } else if (j16 % 25 != 0) {
                                    i17 = 1;
                                } else if (j16 % 125 != 0) {
                                    i17 = 2;
                                } else if (j16 % 625 != 0) {
                                    i17 = 3;
                                } else {
                                    long j28 = j16 / 625;
                                    i17 = 4;
                                    while (j28 > 0 && j28 % 5 == 0) {
                                        j28 /= 5;
                                        i17++;
                                    }
                                }
                                z14 = i17 >= iMax;
                                j13 = j24;
                                z13 = false;
                                z12 = z13;
                                z11 = z14;
                                j11 = j21;
                            } else if (z10) {
                                if (j18 % 5 != 0) {
                                    i16 = 0;
                                } else if (j18 % 25 != 0) {
                                    i16 = 1;
                                } else if (j18 % 125 != 0) {
                                    i16 = 2;
                                } else if (j18 % 625 != 0) {
                                    i16 = 3;
                                } else {
                                    long j29 = j18 / 625;
                                    i16 = 4;
                                    while (j29 > 0 && j29 % 5 == 0) {
                                        j29 /= 5;
                                        i16++;
                                    }
                                }
                                z13 = i16 >= iMax;
                                j13 = j24;
                                z14 = false;
                                z12 = z13;
                                z11 = z14;
                                j11 = j21;
                            } else {
                                if (j17 % 5 != 0) {
                                    i15 = 0;
                                } else if (j17 % 25 != 0) {
                                    i15 = 1;
                                } else if (j17 % 125 != 0) {
                                    i15 = 2;
                                } else if (j17 % 625 != 0) {
                                    i15 = 3;
                                } else {
                                    long j30 = j17 / 625;
                                    i15 = 4;
                                    while (j30 > 0 && j30 % 5 == 0) {
                                        j30 /= 5;
                                        i15++;
                                    }
                                }
                                j13 = i15 >= iMax ? j24 - 1 : j24;
                                z13 = false;
                                z14 = false;
                                z12 = z13;
                                z11 = z14;
                                j11 = j21;
                            }
                        }
                    } else {
                        j9 = 0;
                        z9 = z15;
                        z10 = z16;
                        j10 = 10000000;
                        c10 = '0';
                        int iMax2 = Math.max(0, ((int) ((r1 * 6989700) / 10000000)) - 1);
                        int i28 = (-i21) - iMax2;
                        int i29 = (iMax2 - ((i28 == 0 ? 1 : (int) (((i28 * 23219280) + 9999999) / 10000000)) - 121)) - 114;
                        if (i29 < 0) {
                            throw new IllegalArgumentException("" + i29);
                        }
                        int[] iArr2 = f7201a[i28];
                        long j31 = j16 >>> 31;
                        long j32 = j16 & 2147483647L;
                        int i30 = iArr2[0];
                        long j33 = i30 * j31;
                        int i31 = iArr2[1];
                        long j34 = i31 * j31;
                        int i32 = iArr2[2];
                        long j35 = i32 * j31;
                        int i33 = iArr2[3];
                        long j36 = ((((((((((((j32 * i33) >>> 31) + (i32 * j32)) + (i33 * j31)) >>> 31) + (i31 * j32)) + j35) >>> 31) + (i30 * j32)) + j34) >>> 21) + (j33 << 10)) >>> i29;
                        long j37 = j17 >>> 31;
                        long j38 = j17 & 2147483647L;
                        j11 = j36;
                        long j39 = ((((((((((((j38 * i33) >>> 31) + (i32 * j38)) + (j37 * i33)) >>> 31) + (i31 * j38)) + (i32 * j37)) >>> 31) + (i30 * j38)) + (i31 * j37)) >>> 21) + ((i30 * j37) << 10)) >>> i29;
                        long j40 = j18 >>> 31;
                        long j41 = j18 & 2147483647L;
                        long j42 = ((((((((((((j41 * i33) >>> 31) + (i32 * j41)) + (j40 * i33)) >>> 31) + (i31 * j41)) + (i32 * j40)) >>> 31) + (i30 * j41)) + (i31 * j40)) >>> 21) + ((i30 * j40) << 10)) >>> i29;
                        int i34 = iMax2 + i21;
                        z11 = true;
                        if (iMax2 <= 1) {
                            if (z10) {
                                boolean z17 = i20 == 1;
                                iMax = i34;
                                j12 = j42;
                                j13 = j39;
                                z12 = z17;
                            } else {
                                iMax = i34;
                                j12 = j42;
                                j13 = j39 - 1;
                            }
                        } else if (iMax2 < 63) {
                            z11 = (((1 << (iMax2 - 1)) - 1) & j16) == 0;
                            iMax = i34;
                            j12 = j42;
                            j13 = j39;
                        } else {
                            iMax = i34;
                            j12 = j42;
                            j13 = j39;
                            z11 = false;
                        }
                        z12 = false;
                    }
                    if (j13 >= 1000000000000000000L) {
                        i22 = 19;
                    } else if (j13 >= 100000000000000000L) {
                        i22 = 18;
                    } else if (j13 >= 10000000000000000L) {
                        i22 = 17;
                    } else if (j13 >= 1000000000000000L) {
                        i22 = 16;
                    } else if (j13 >= 100000000000000L) {
                        i22 = 15;
                    } else if (j13 >= 10000000000000L) {
                        i22 = 14;
                    } else if (j13 >= 1000000000000L) {
                        i22 = 13;
                    } else if (j13 >= 100000000000L) {
                        i22 = 12;
                    } else if (j13 >= 10000000000L) {
                        i22 = 11;
                    } else if (j13 >= 1000000000) {
                        i22 = 10;
                    } else if (j13 >= 100000000) {
                        i22 = 9;
                    } else if (j13 >= j10) {
                        i22 = 8;
                    } else if (j13 >= 1000000) {
                        i22 = 7;
                    } else if (j13 >= 100000) {
                        i22 = 6;
                    } else if (j13 >= 10000) {
                        i22 = 5;
                    } else if (j13 >= 1000) {
                        i22 = 4;
                    } else if (j13 < 100) {
                        i22 = j13 >= 10 ? 2 : 1;
                    }
                    int i35 = iMax + i22;
                    int i36 = i35 - 1;
                    boolean z18 = i36 < -3 || i36 >= 7;
                    if (z12 || z11) {
                        int i37 = 0;
                        int i38 = 0;
                        while (true) {
                            long j43 = j13 / 10;
                            long j44 = j12 / 10;
                            if (j43 <= j44 || (j13 < 100 && z18)) {
                                break;
                            }
                            z12 &= j12 % 10 == j9;
                            z11 &= i37 == 0;
                            i37 = (int) (j11 % 10);
                            j11 /= 10;
                            i38++;
                            j13 = j43;
                            j12 = j44;
                        }
                        if (z12 && z10) {
                            while (j12 % 10 == j9 && (j13 >= 100 || !z18)) {
                                z11 &= i37 == 0;
                                i37 = (int) (j11 % 10);
                                j13 /= 10;
                                j11 /= 10;
                                j12 /= 10;
                                i38++;
                            }
                        }
                        if (z11 && i37 == 5 && j11 % 2 == j9) {
                            i37 = 4;
                        }
                        j14 = j11 + (((j11 != j12 || (z12 && z10)) && i37 < 5) ? 0 : 1);
                        i11 = i38;
                    } else {
                        i11 = 0;
                        int i39 = 0;
                        while (true) {
                            long j45 = j13 / 10;
                            long j46 = j12 / 10;
                            if (j45 <= j46 || (j13 < 100 && z18)) {
                                break;
                            }
                            i39 = (int) (j11 % 10);
                            j11 /= 10;
                            i11++;
                            j13 = j45;
                            j12 = j46;
                        }
                        j14 = j11 + ((j11 == j12 || i39 >= 5) ? 1 : 0);
                    }
                    int i40 = i22 - i11;
                    if (z9) {
                        i12 = i9 + 1;
                        cArr[i9] = '-';
                    } else {
                        i12 = i9;
                    }
                    if (!z18) {
                        if (i36 < 0) {
                            int i41 = i12 + 1;
                            cArr[i12] = c10;
                            int i42 = i12 + 2;
                            cArr[i41] = '.';
                            int i43 = -1;
                            while (i43 > i36) {
                                cArr[i42] = c10;
                                i43--;
                                i42++;
                            }
                            i13 = i42;
                            for (int i44 = 0; i44 < i40; i44++) {
                                cArr[((i42 + i40) - i44) - 1] = (char) ((j14 % 10) + 48);
                                j14 /= 10;
                                i13++;
                            }
                        } else if (i35 >= i40) {
                            for (int i45 = 0; i45 < i40; i45++) {
                                cArr[((i12 + i40) - i45) - 1] = (char) ((j14 % 10) + 48);
                                j14 /= 10;
                            }
                            int i46 = i12 + i40;
                            while (i40 < i35) {
                                cArr[i46] = c10;
                                i40++;
                                i46++;
                            }
                            cArr[i46] = '.';
                            cArr[i46 + 1] = c10;
                            i13 = i46 + 2;
                        } else {
                            int i47 = i12 + 1;
                            for (int i48 = 0; i48 < i40; i48++) {
                                if ((i40 - i48) - 1 == i36) {
                                    cArr[((i47 + i40) - i48) - 1] = '.';
                                    i47--;
                                }
                                cArr[((i47 + i40) - i48) - 1] = (char) ((j14 % 10) + 48);
                                j14 /= 10;
                            }
                            i13 = i12 + i40 + 1;
                        }
                        return i13 - i9;
                    }
                    for (int i49 = 0; i49 < i40 - 1; i49++) {
                        int i50 = (int) (j14 % 10);
                        j14 /= 10;
                        cArr[(i12 + i40) - i49] = (char) (i50 + 48);
                    }
                    cArr[i12] = (char) ((j14 % 10) + 48);
                    cArr[i12 + 1] = '.';
                    int i51 = i12 + i40 + 1;
                    if (i40 == 1) {
                        cArr[i51] = c10;
                        i51++;
                    }
                    int i52 = i51 + 1;
                    cArr[i51] = 'E';
                    if (i36 < 0) {
                        cArr[i52] = '-';
                        i36 = -i36;
                        i52 = i51 + 2;
                    }
                    if (i36 >= 100) {
                        int i53 = i52 + 1;
                        cArr[i52] = (char) ((i36 / 100) + 48);
                        i36 %= 100;
                        i52 += 2;
                        cArr[i53] = (char) ((i36 / 10) + 48);
                    } else if (i36 >= 10) {
                        cArr[i52] = (char) ((i36 / 10) + 48);
                        i52++;
                    }
                    i14 = i52 + 1;
                    cArr[i52] = (char) ((i36 % 10) + 48);
                }
            }
            return i14 - i9;
        }
        cArr[i9] = 'N';
        cArr[i9 + 1] = 'a';
        i18 = i9 + 3;
        cArr[i9 + 2] = 'N';
        return i18 - i9;
    }

    /* renamed from: c */
    public static String m7879c(double d10) {
        char[] cArr = new char[24];
        return new String(cArr, 0, m7878b(d10, cArr, 0));
    }
}
