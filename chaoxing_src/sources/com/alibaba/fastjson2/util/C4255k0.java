package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.C3845b;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import java.lang.reflect.Array;
import java.math.BigInteger;
import okhttp3.internal.connection.RealConnection;
import org.easydarwin.util.C38398C;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.util.k0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4255k0 {

    /* renamed from: a */
    public static final int[][] f8928a;

    /* renamed from: b */
    public static final int[][] f8929b;

    static {
        Class cls = Integer.TYPE;
        f8928a = (int[][]) Array.newInstance((Class<?>) cls, 326, 4);
        f8929b = (int[][]) Array.newInstance((Class<?>) cls, 291, 4);
        BigInteger bigInteger = BigInteger.ONE;
        BigInteger bigIntegerSubtract = bigInteger.shiftLeft(31).subtract(bigInteger);
        BigInteger bigIntegerSubtract2 = bigInteger.shiftLeft(31).subtract(bigInteger);
        int i11 = 0;
        while (i11 < 326) {
            BigInteger bigIntegerPow = BigInteger.valueOf(5L).pow(i11);
            int iBitLength = bigIntegerPow.bitLength();
            int i12 = i11 == 0 ? 1 : (int) (((i11 * 23219280) + 9999999) / 10000000);
            if (i12 != iBitLength) {
                throw new IllegalStateException(iBitLength + " != " + i12);
            }
            if (i11 < f8928a.length) {
                for (int i13 = 0; i13 < 4; i13++) {
                    f8928a[i11][i13] = bigIntegerPow.shiftRight((iBitLength - 121) + ((3 - i13) * 31)).and(bigIntegerSubtract).intValue();
                }
            }
            if (i11 < f8929b.length) {
                BigInteger bigInteger2 = BigInteger.ONE;
                BigInteger bigIntegerAdd = bigInteger2.shiftLeft(iBitLength + 121).divide(bigIntegerPow).add(bigInteger2);
                for (int i14 = 0; i14 < 4; i14++) {
                    if (i14 == 0) {
                        f8929b[i11][i14] = bigIntegerAdd.shiftRight((3 - i14) * 31).intValue();
                    } else {
                        f8929b[i11][i14] = bigIntegerAdd.shiftRight((3 - i14) * 31).and(bigIntegerSubtract2).intValue();
                    }
                }
            }
            i11++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x02d8  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m11159a(double d11, byte[] bArr, int i11) {
        int i12;
        long j11;
        boolean z11;
        boolean z12;
        long j12;
        byte b11;
        long j13;
        boolean z13;
        int iMax;
        long j14;
        long j15;
        boolean z14;
        long j16;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z15;
        boolean z16;
        int i17;
        int i18;
        int i19;
        int i21;
        if (!Double.isNaN(d11)) {
            if (d11 == Double.POSITIVE_INFINITY) {
                bArr[i11] = 73;
                bArr[i11 + 1] = 110;
                bArr[i11 + 2] = 102;
                bArr[i11 + 3] = InterfaceC3877j.a.f7856s0;
                bArr[i11 + 4] = 110;
                bArr[i11 + 5] = InterfaceC3877j.a.f7856s0;
                bArr[i11 + 6] = 116;
                i16 = i11 + 8;
                bArr[i11 + 7] = InterfaceC3877j.a.f7866x0;
            } else if (d11 == Double.NEGATIVE_INFINITY) {
                bArr[i11] = 45;
                bArr[i11 + 1] = 73;
                bArr[i11 + 2] = 110;
                bArr[i11 + 3] = 102;
                bArr[i11 + 4] = InterfaceC3877j.a.f7856s0;
                bArr[i11 + 5] = 110;
                bArr[i11 + 6] = InterfaceC3877j.a.f7856s0;
                bArr[i11 + 7] = 116;
                i21 = i11 + 9;
                bArr[i11 + 8] = InterfaceC3877j.a.f7866x0;
            } else {
                long jDoubleToLongBits = Double.doubleToLongBits(d11);
                if (jDoubleToLongBits == 0) {
                    bArr[i11] = 48;
                    bArr[i11 + 1] = 46;
                    i21 = i11 + 3;
                    bArr[i11 + 2] = 48;
                } else if (jDoubleToLongBits == Long.MIN_VALUE) {
                    bArr[i11] = 45;
                    bArr[i11 + 1] = 48;
                    bArr[i11 + 2] = 46;
                    i16 = i11 + 4;
                    bArr[i11 + 3] = 48;
                } else {
                    int i22 = (int) ((jDoubleToLongBits >>> 52) & 2047);
                    long j17 = jDoubleToLongBits & C3845b.f7754e;
                    if (i22 == 0) {
                        i12 = -1074;
                    } else {
                        i12 = i22 - 1075;
                        j17 |= 4503599627370496L;
                    }
                    boolean z17 = jDoubleToLongBits < 0;
                    boolean z18 = (j17 & 1) == 0;
                    long j18 = 4 * j17;
                    long j19 = j18 + 2;
                    int i23 = (j17 != 4503599627370496L || i22 <= 1) ? 1 : 0;
                    long j21 = (j18 - 1) - i23;
                    int i24 = i12 - 2;
                    int i25 = 3;
                    if (i24 >= 0) {
                        j12 = 10000000;
                        iMax = Math.max(0, ((int) ((i24 * 3010299) / 10000000)) - 1);
                        int i26 = (((-i24) + iMax) + ((iMax == 0 ? 1 : (int) (((iMax * 23219280) + 9999999) / 10000000)) + 121)) - 114;
                        if (i26 < 0) {
                            throw new IllegalArgumentException("" + i26);
                        }
                        int[] iArr = f8929b[iMax];
                        long j22 = j18 >>> 31;
                        long j23 = j18 & 2147483647L;
                        int i27 = iArr[0];
                        j11 = 0;
                        z11 = z17;
                        b11 = 48;
                        int i28 = iArr[1];
                        z12 = z18;
                        int i29 = iArr[2];
                        int i31 = iArr[3];
                        long j24 = ((((((((((((j23 * i31) >>> 31) + (i29 * j23)) + (j22 * i31)) >>> 31) + (i28 * j23)) + (i29 * j22)) >>> 31) + (i27 * j23)) + (i28 * j22)) >>> 21) + ((i27 * j22) << 10)) >>> i26;
                        long j25 = j19 >>> 31;
                        long j26 = j19 & 2147483647L;
                        long j27 = ((((((((((((j26 * i31) >>> 31) + (i29 * j26)) + (j25 * i31)) >>> 31) + (i28 * j26)) + (i29 * j25)) >>> 31) + (i27 * j26)) + (i28 * j25)) >>> 21) + ((i27 * j25) << 10)) >>> i26;
                        long j28 = j21 >>> 31;
                        long j29 = j21 & 2147483647L;
                        j14 = ((((((((((((j29 * i31) >>> 31) + (i29 * j29)) + (j28 * i31)) >>> 31) + (i28 * j29)) + (i29 * j28)) >>> 31) + (i27 * j29)) + (i28 * j28)) >>> 21) + ((i27 * j28) << 10)) >>> i26;
                        if (iMax <= 21) {
                            long j31 = j18 % 5;
                            if (j31 == 0) {
                                if (j31 != 0) {
                                    i19 = 0;
                                } else if (j18 % 25 != 0) {
                                    i19 = 1;
                                } else if (j18 % 125 != 0) {
                                    i19 = 2;
                                } else if (j18 % 625 != 0) {
                                    i19 = 3;
                                } else {
                                    long j32 = j18 / 625;
                                    i19 = 4;
                                    while (j32 > 0 && j32 % 5 == 0) {
                                        j32 /= 5;
                                        i19++;
                                    }
                                }
                                z16 = i19 >= iMax;
                                j15 = j27;
                                z15 = false;
                                z14 = z15;
                                z13 = z16;
                                j13 = j24;
                            } else if (z12) {
                                if (j21 % 5 != 0) {
                                    i18 = 0;
                                } else if (j21 % 25 != 0) {
                                    i18 = 1;
                                } else if (j21 % 125 != 0) {
                                    i18 = 2;
                                } else if (j21 % 625 != 0) {
                                    i18 = 3;
                                } else {
                                    long j33 = j21 / 625;
                                    i18 = 4;
                                    while (j33 > 0 && j33 % 5 == 0) {
                                        j33 /= 5;
                                        i18++;
                                    }
                                }
                                z15 = i18 >= iMax;
                                j15 = j27;
                                z16 = false;
                                z14 = z15;
                                z13 = z16;
                                j13 = j24;
                            } else {
                                if (j19 % 5 != 0) {
                                    i17 = 0;
                                } else if (j19 % 25 != 0) {
                                    i17 = 1;
                                } else if (j19 % 125 != 0) {
                                    i17 = 2;
                                } else if (j19 % 625 != 0) {
                                    i17 = 3;
                                } else {
                                    long j34 = j19 / 625;
                                    i17 = 4;
                                    while (j34 > 0 && j34 % 5 == 0) {
                                        j34 /= 5;
                                        i17++;
                                    }
                                }
                                j15 = i17 >= iMax ? j27 - 1 : j27;
                                z15 = false;
                                z16 = false;
                                z14 = z15;
                                z13 = z16;
                                j13 = j24;
                            }
                        }
                    } else {
                        j11 = 0;
                        z11 = z17;
                        z12 = z18;
                        j12 = 10000000;
                        b11 = 48;
                        int iMax2 = Math.max(0, ((int) ((r1 * 6989700) / 10000000)) - 1);
                        int i32 = (-i24) - iMax2;
                        int i33 = (iMax2 - ((i32 == 0 ? 1 : (int) (((i32 * 23219280) + 9999999) / 10000000)) - 121)) - 114;
                        if (i33 < 0) {
                            throw new IllegalArgumentException("" + i33);
                        }
                        int[] iArr2 = f8928a[i32];
                        long j35 = j18 >>> 31;
                        long j36 = j18 & 2147483647L;
                        int i34 = iArr2[0];
                        long j37 = i34 * j35;
                        int i35 = iArr2[1];
                        long j38 = i35 * j35;
                        int i36 = iArr2[2];
                        long j39 = i36 * j35;
                        int i37 = iArr2[3];
                        long j41 = ((((((((((((j36 * i37) >>> 31) + (i36 * j36)) + (i37 * j35)) >>> 31) + (i35 * j36)) + j39) >>> 31) + (i34 * j36)) + j38) >>> 21) + (j37 << 10)) >>> i33;
                        long j42 = j19 >>> 31;
                        long j43 = j19 & 2147483647L;
                        j13 = j41;
                        long j44 = ((((((((((((j43 * i37) >>> 31) + (i36 * j43)) + (j42 * i37)) >>> 31) + (i35 * j43)) + (i36 * j42)) >>> 31) + (i34 * j43)) + (i35 * j42)) >>> 21) + ((i34 * j42) << 10)) >>> i33;
                        long j45 = j21 >>> 31;
                        long j46 = j21 & 2147483647L;
                        long j47 = ((((((((((((j46 * i37) >>> 31) + (i36 * j46)) + (j45 * i37)) >>> 31) + (i35 * j46)) + (i36 * j45)) >>> 31) + (i34 * j46)) + (i35 * j45)) >>> 21) + ((i34 * j45) << 10)) >>> i33;
                        int i38 = iMax2 + i24;
                        z13 = true;
                        if (iMax2 <= 1) {
                            if (z12) {
                                boolean z19 = i23 == 1;
                                iMax = i38;
                                j14 = j47;
                                j15 = j44;
                                z14 = z19;
                            } else {
                                iMax = i38;
                                j14 = j47;
                                j15 = j44 - 1;
                            }
                        } else if (iMax2 < 63) {
                            z13 = (((1 << (iMax2 - 1)) - 1) & j18) == 0;
                            iMax = i38;
                            j14 = j47;
                            j15 = j44;
                        } else {
                            iMax = i38;
                            j14 = j47;
                            j15 = j44;
                            z13 = false;
                        }
                        z14 = false;
                    }
                    if (j15 >= 1000000000000000000L) {
                        i25 = 19;
                    } else if (j15 >= 100000000000000000L) {
                        i25 = 18;
                    } else if (j15 >= 10000000000000000L) {
                        i25 = 17;
                    } else if (j15 >= 1000000000000000L) {
                        i25 = 16;
                    } else if (j15 >= 100000000000000L) {
                        i25 = 15;
                    } else if (j15 >= 10000000000000L) {
                        i25 = 14;
                    } else if (j15 >= 1000000000000L) {
                        i25 = 13;
                    } else if (j15 >= 100000000000L) {
                        i25 = 12;
                    } else if (j15 >= RealConnection.IDLE_CONNECTION_HEALTHY_NS) {
                        i25 = 11;
                    } else if (j15 >= C38398C.NANOS_PER_SECOND) {
                        i25 = 10;
                    } else if (j15 >= 100000000) {
                        i25 = 9;
                    } else if (j15 >= j12) {
                        i25 = 8;
                    } else if (j15 >= 1000000) {
                        i25 = 7;
                    } else if (j15 >= 100000) {
                        i25 = 6;
                    } else if (j15 >= 10000) {
                        i25 = 5;
                    } else if (j15 >= 1000) {
                        i25 = 4;
                    } else if (j15 < 100) {
                        i25 = j15 >= 10 ? 2 : 1;
                    }
                    int i39 = iMax + i25;
                    int i41 = i39 - 1;
                    boolean z21 = i41 < -3 || i41 >= 7;
                    if (z14 || z13) {
                        int i42 = 0;
                        int i43 = 0;
                        while (true) {
                            long j48 = j15 / 10;
                            long j49 = j14 / 10;
                            if (j48 <= j49 || (j15 < 100 && z21)) {
                                break;
                            }
                            z14 &= j14 % 10 == j11;
                            z13 &= i42 == 0;
                            i42 = (int) (j13 % 10);
                            j13 /= 10;
                            i43++;
                            j15 = j48;
                            j14 = j49;
                        }
                        if (z14 && z12) {
                            while (j14 % 10 == j11 && (j15 >= 100 || !z21)) {
                                z13 &= i42 == 0;
                                i42 = (int) (j13 % 10);
                                j15 /= 10;
                                j13 /= 10;
                                j14 /= 10;
                                i43++;
                            }
                        }
                        if (z13 && i42 == 5 && j13 % 2 == j11) {
                            i42 = 4;
                        }
                        j16 = j13 + (((j13 != j14 || (z14 && z12)) && i42 < 5) ? 0 : 1);
                        i13 = i43;
                    } else {
                        i13 = 0;
                        int i44 = 0;
                        while (true) {
                            long j51 = j15 / 10;
                            long j52 = j14 / 10;
                            if (j51 <= j52 || (j15 < 100 && z21)) {
                                break;
                            }
                            i44 = (int) (j13 % 10);
                            j13 /= 10;
                            i13++;
                            j15 = j51;
                            j14 = j52;
                        }
                        j16 = j13 + ((j13 == j14 || i44 >= 5) ? 1 : 0);
                    }
                    int i45 = i25 - i13;
                    if (z11) {
                        i14 = i11 + 1;
                        bArr[i11] = 45;
                    } else {
                        i14 = i11;
                    }
                    if (!z21) {
                        if (i41 < 0) {
                            int i46 = i14 + 1;
                            bArr[i14] = b11;
                            int i47 = i14 + 2;
                            bArr[i46] = 46;
                            int i48 = -1;
                            while (i48 > i41) {
                                bArr[i47] = b11;
                                i48--;
                                i47++;
                            }
                            i15 = i47;
                            for (int i49 = 0; i49 < i45; i49++) {
                                bArr[((i47 + i45) - i49) - 1] = (byte) ((j16 % 10) + 48);
                                j16 /= 10;
                                i15++;
                            }
                        } else if (i39 >= i45) {
                            for (int i51 = 0; i51 < i45; i51++) {
                                bArr[((i14 + i45) - i51) - 1] = (byte) ((j16 % 10) + 48);
                                j16 /= 10;
                            }
                            int i52 = i14 + i45;
                            while (i45 < i39) {
                                bArr[i52] = b11;
                                i45++;
                                i52++;
                            }
                            bArr[i52] = 46;
                            bArr[i52 + 1] = b11;
                            i15 = i52 + 2;
                        } else {
                            int i53 = i14 + 1;
                            for (int i54 = 0; i54 < i45; i54++) {
                                if ((i45 - i54) - 1 == i41) {
                                    bArr[((i53 + i45) - i54) - 1] = 46;
                                    i53--;
                                }
                                bArr[((i53 + i45) - i54) - 1] = (byte) ((j16 % 10) + 48);
                                j16 /= 10;
                            }
                            i15 = i14 + i45 + 1;
                        }
                        return i15 - i11;
                    }
                    for (int i55 = 0; i55 < i45 - 1; i55++) {
                        int i56 = (int) (j16 % 10);
                        j16 /= 10;
                        bArr[(i14 + i45) - i55] = (byte) (i56 + 48);
                    }
                    bArr[i14] = (byte) ((j16 % 10) + 48);
                    bArr[i14 + 1] = 46;
                    int i57 = i14 + i45 + 1;
                    if (i45 == 1) {
                        bArr[i57] = b11;
                        i57++;
                    }
                    int i58 = i57 + 1;
                    bArr[i57] = 69;
                    if (i41 < 0) {
                        bArr[i58] = 45;
                        i41 = -i41;
                        i58 = i57 + 2;
                    }
                    if (i41 >= 100) {
                        int i59 = i58 + 1;
                        bArr[i58] = (byte) ((i41 / 100) + 48);
                        i41 %= 100;
                        i58 += 2;
                        bArr[i59] = (byte) ((i41 / 10) + 48);
                    } else if (i41 >= 10) {
                        bArr[i58] = (byte) ((i41 / 10) + 48);
                        i58++;
                    }
                    i16 = i58 + 1;
                    bArr[i58] = (byte) ((i41 % 10) + 48);
                }
            }
            return i16 - i11;
        }
        bArr[i11] = 78;
        bArr[i11 + 1] = ASN1.TAG_ApplTemplate;
        i21 = i11 + 3;
        bArr[i11 + 2] = 78;
        return i21 - i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x02d8  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m11160b(double d11, char[] cArr, int i11) {
        int i12;
        long j11;
        boolean z11;
        boolean z12;
        long j12;
        char c11;
        long j13;
        boolean z13;
        int iMax;
        long j14;
        long j15;
        boolean z14;
        long j16;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z15;
        boolean z16;
        int i17;
        int i18;
        int i19;
        int i21;
        if (!Double.isNaN(d11)) {
            if (d11 == Double.POSITIVE_INFINITY) {
                cArr[i11] = 'I';
                cArr[i11 + 1] = 'n';
                cArr[i11 + 2] = 'f';
                cArr[i11 + 3] = 'i';
                cArr[i11 + 4] = 'n';
                cArr[i11 + 5] = 'i';
                cArr[i11 + 6] = 't';
                i16 = i11 + 8;
                cArr[i11 + 7] = 'y';
            } else if (d11 == Double.NEGATIVE_INFINITY) {
                cArr[i11] = '-';
                cArr[i11 + 1] = 'I';
                cArr[i11 + 2] = 'n';
                cArr[i11 + 3] = 'f';
                cArr[i11 + 4] = 'i';
                cArr[i11 + 5] = 'n';
                cArr[i11 + 6] = 'i';
                cArr[i11 + 7] = 't';
                i21 = i11 + 9;
                cArr[i11 + 8] = 'y';
            } else {
                long jDoubleToLongBits = Double.doubleToLongBits(d11);
                if (jDoubleToLongBits == 0) {
                    cArr[i11] = '0';
                    cArr[i11 + 1] = '.';
                    i21 = i11 + 3;
                    cArr[i11 + 2] = '0';
                } else if (jDoubleToLongBits == Long.MIN_VALUE) {
                    cArr[i11] = '-';
                    cArr[i11 + 1] = '0';
                    cArr[i11 + 2] = '.';
                    i16 = i11 + 4;
                    cArr[i11 + 3] = '0';
                } else {
                    int i22 = (int) ((jDoubleToLongBits >>> 52) & 2047);
                    long j17 = jDoubleToLongBits & C3845b.f7754e;
                    if (i22 == 0) {
                        i12 = -1074;
                    } else {
                        i12 = i22 - 1075;
                        j17 |= 4503599627370496L;
                    }
                    boolean z17 = jDoubleToLongBits < 0;
                    boolean z18 = (j17 & 1) == 0;
                    long j18 = 4 * j17;
                    long j19 = j18 + 2;
                    int i23 = (j17 != 4503599627370496L || i22 <= 1) ? 1 : 0;
                    long j21 = (j18 - 1) - i23;
                    int i24 = i12 - 2;
                    int i25 = 3;
                    if (i24 >= 0) {
                        j12 = 10000000;
                        iMax = Math.max(0, ((int) ((i24 * 3010299) / 10000000)) - 1);
                        int i26 = (((-i24) + iMax) + ((iMax == 0 ? 1 : (int) (((iMax * 23219280) + 9999999) / 10000000)) + 121)) - 114;
                        if (i26 < 0) {
                            throw new IllegalArgumentException("" + i26);
                        }
                        int[] iArr = f8929b[iMax];
                        long j22 = j18 >>> 31;
                        long j23 = j18 & 2147483647L;
                        int i27 = iArr[0];
                        j11 = 0;
                        z11 = z17;
                        c11 = '0';
                        int i28 = iArr[1];
                        z12 = z18;
                        int i29 = iArr[2];
                        int i31 = iArr[3];
                        long j24 = ((((((((((((j23 * i31) >>> 31) + (i29 * j23)) + (j22 * i31)) >>> 31) + (i28 * j23)) + (i29 * j22)) >>> 31) + (i27 * j23)) + (i28 * j22)) >>> 21) + ((i27 * j22) << 10)) >>> i26;
                        long j25 = j19 >>> 31;
                        long j26 = j19 & 2147483647L;
                        long j27 = ((((((((((((j26 * i31) >>> 31) + (i29 * j26)) + (j25 * i31)) >>> 31) + (i28 * j26)) + (i29 * j25)) >>> 31) + (i27 * j26)) + (i28 * j25)) >>> 21) + ((i27 * j25) << 10)) >>> i26;
                        long j28 = j21 >>> 31;
                        long j29 = j21 & 2147483647L;
                        j14 = ((((((((((((j29 * i31) >>> 31) + (i29 * j29)) + (j28 * i31)) >>> 31) + (i28 * j29)) + (i29 * j28)) >>> 31) + (i27 * j29)) + (i28 * j28)) >>> 21) + ((i27 * j28) << 10)) >>> i26;
                        if (iMax <= 21) {
                            long j31 = j18 % 5;
                            if (j31 == 0) {
                                if (j31 != 0) {
                                    i19 = 0;
                                } else if (j18 % 25 != 0) {
                                    i19 = 1;
                                } else if (j18 % 125 != 0) {
                                    i19 = 2;
                                } else if (j18 % 625 != 0) {
                                    i19 = 3;
                                } else {
                                    long j32 = j18 / 625;
                                    i19 = 4;
                                    while (j32 > 0 && j32 % 5 == 0) {
                                        j32 /= 5;
                                        i19++;
                                    }
                                }
                                z16 = i19 >= iMax;
                                j15 = j27;
                                z15 = false;
                                z14 = z15;
                                z13 = z16;
                                j13 = j24;
                            } else if (z12) {
                                if (j21 % 5 != 0) {
                                    i18 = 0;
                                } else if (j21 % 25 != 0) {
                                    i18 = 1;
                                } else if (j21 % 125 != 0) {
                                    i18 = 2;
                                } else if (j21 % 625 != 0) {
                                    i18 = 3;
                                } else {
                                    long j33 = j21 / 625;
                                    i18 = 4;
                                    while (j33 > 0 && j33 % 5 == 0) {
                                        j33 /= 5;
                                        i18++;
                                    }
                                }
                                z15 = i18 >= iMax;
                                j15 = j27;
                                z16 = false;
                                z14 = z15;
                                z13 = z16;
                                j13 = j24;
                            } else {
                                if (j19 % 5 != 0) {
                                    i17 = 0;
                                } else if (j19 % 25 != 0) {
                                    i17 = 1;
                                } else if (j19 % 125 != 0) {
                                    i17 = 2;
                                } else if (j19 % 625 != 0) {
                                    i17 = 3;
                                } else {
                                    long j34 = j19 / 625;
                                    i17 = 4;
                                    while (j34 > 0 && j34 % 5 == 0) {
                                        j34 /= 5;
                                        i17++;
                                    }
                                }
                                j15 = i17 >= iMax ? j27 - 1 : j27;
                                z15 = false;
                                z16 = false;
                                z14 = z15;
                                z13 = z16;
                                j13 = j24;
                            }
                        }
                    } else {
                        j11 = 0;
                        z11 = z17;
                        z12 = z18;
                        j12 = 10000000;
                        c11 = '0';
                        int iMax2 = Math.max(0, ((int) ((r1 * 6989700) / 10000000)) - 1);
                        int i32 = (-i24) - iMax2;
                        int i33 = (iMax2 - ((i32 == 0 ? 1 : (int) (((i32 * 23219280) + 9999999) / 10000000)) - 121)) - 114;
                        if (i33 < 0) {
                            throw new IllegalArgumentException("" + i33);
                        }
                        int[] iArr2 = f8928a[i32];
                        long j35 = j18 >>> 31;
                        long j36 = j18 & 2147483647L;
                        int i34 = iArr2[0];
                        long j37 = i34 * j35;
                        int i35 = iArr2[1];
                        long j38 = i35 * j35;
                        int i36 = iArr2[2];
                        long j39 = i36 * j35;
                        int i37 = iArr2[3];
                        long j41 = ((((((((((((j36 * i37) >>> 31) + (i36 * j36)) + (i37 * j35)) >>> 31) + (i35 * j36)) + j39) >>> 31) + (i34 * j36)) + j38) >>> 21) + (j37 << 10)) >>> i33;
                        long j42 = j19 >>> 31;
                        long j43 = j19 & 2147483647L;
                        j13 = j41;
                        long j44 = ((((((((((((j43 * i37) >>> 31) + (i36 * j43)) + (j42 * i37)) >>> 31) + (i35 * j43)) + (i36 * j42)) >>> 31) + (i34 * j43)) + (i35 * j42)) >>> 21) + ((i34 * j42) << 10)) >>> i33;
                        long j45 = j21 >>> 31;
                        long j46 = j21 & 2147483647L;
                        long j47 = ((((((((((((j46 * i37) >>> 31) + (i36 * j46)) + (j45 * i37)) >>> 31) + (i35 * j46)) + (i36 * j45)) >>> 31) + (i34 * j46)) + (i35 * j45)) >>> 21) + ((i34 * j45) << 10)) >>> i33;
                        int i38 = iMax2 + i24;
                        z13 = true;
                        if (iMax2 <= 1) {
                            if (z12) {
                                boolean z19 = i23 == 1;
                                iMax = i38;
                                j14 = j47;
                                j15 = j44;
                                z14 = z19;
                            } else {
                                iMax = i38;
                                j14 = j47;
                                j15 = j44 - 1;
                            }
                        } else if (iMax2 < 63) {
                            z13 = (((1 << (iMax2 - 1)) - 1) & j18) == 0;
                            iMax = i38;
                            j14 = j47;
                            j15 = j44;
                        } else {
                            iMax = i38;
                            j14 = j47;
                            j15 = j44;
                            z13 = false;
                        }
                        z14 = false;
                    }
                    if (j15 >= 1000000000000000000L) {
                        i25 = 19;
                    } else if (j15 >= 100000000000000000L) {
                        i25 = 18;
                    } else if (j15 >= 10000000000000000L) {
                        i25 = 17;
                    } else if (j15 >= 1000000000000000L) {
                        i25 = 16;
                    } else if (j15 >= 100000000000000L) {
                        i25 = 15;
                    } else if (j15 >= 10000000000000L) {
                        i25 = 14;
                    } else if (j15 >= 1000000000000L) {
                        i25 = 13;
                    } else if (j15 >= 100000000000L) {
                        i25 = 12;
                    } else if (j15 >= RealConnection.IDLE_CONNECTION_HEALTHY_NS) {
                        i25 = 11;
                    } else if (j15 >= C38398C.NANOS_PER_SECOND) {
                        i25 = 10;
                    } else if (j15 >= 100000000) {
                        i25 = 9;
                    } else if (j15 >= j12) {
                        i25 = 8;
                    } else if (j15 >= 1000000) {
                        i25 = 7;
                    } else if (j15 >= 100000) {
                        i25 = 6;
                    } else if (j15 >= 10000) {
                        i25 = 5;
                    } else if (j15 >= 1000) {
                        i25 = 4;
                    } else if (j15 < 100) {
                        i25 = j15 >= 10 ? 2 : 1;
                    }
                    int i39 = iMax + i25;
                    int i41 = i39 - 1;
                    boolean z21 = i41 < -3 || i41 >= 7;
                    if (z14 || z13) {
                        int i42 = 0;
                        int i43 = 0;
                        while (true) {
                            long j48 = j15 / 10;
                            long j49 = j14 / 10;
                            if (j48 <= j49 || (j15 < 100 && z21)) {
                                break;
                            }
                            z14 &= j14 % 10 == j11;
                            z13 &= i42 == 0;
                            i42 = (int) (j13 % 10);
                            j13 /= 10;
                            i43++;
                            j15 = j48;
                            j14 = j49;
                        }
                        if (z14 && z12) {
                            while (j14 % 10 == j11 && (j15 >= 100 || !z21)) {
                                z13 &= i42 == 0;
                                i42 = (int) (j13 % 10);
                                j15 /= 10;
                                j13 /= 10;
                                j14 /= 10;
                                i43++;
                            }
                        }
                        if (z13 && i42 == 5 && j13 % 2 == j11) {
                            i42 = 4;
                        }
                        j16 = j13 + (((j13 != j14 || (z14 && z12)) && i42 < 5) ? 0 : 1);
                        i13 = i43;
                    } else {
                        i13 = 0;
                        int i44 = 0;
                        while (true) {
                            long j51 = j15 / 10;
                            long j52 = j14 / 10;
                            if (j51 <= j52 || (j15 < 100 && z21)) {
                                break;
                            }
                            i44 = (int) (j13 % 10);
                            j13 /= 10;
                            i13++;
                            j15 = j51;
                            j14 = j52;
                        }
                        j16 = j13 + ((j13 == j14 || i44 >= 5) ? 1 : 0);
                    }
                    int i45 = i25 - i13;
                    if (z11) {
                        i14 = i11 + 1;
                        cArr[i11] = '-';
                    } else {
                        i14 = i11;
                    }
                    if (!z21) {
                        if (i41 < 0) {
                            int i46 = i14 + 1;
                            cArr[i14] = c11;
                            int i47 = i14 + 2;
                            cArr[i46] = '.';
                            int i48 = -1;
                            while (i48 > i41) {
                                cArr[i47] = c11;
                                i48--;
                                i47++;
                            }
                            i15 = i47;
                            for (int i49 = 0; i49 < i45; i49++) {
                                cArr[((i47 + i45) - i49) - 1] = (char) ((j16 % 10) + 48);
                                j16 /= 10;
                                i15++;
                            }
                        } else if (i39 >= i45) {
                            for (int i51 = 0; i51 < i45; i51++) {
                                cArr[((i14 + i45) - i51) - 1] = (char) ((j16 % 10) + 48);
                                j16 /= 10;
                            }
                            int i52 = i14 + i45;
                            while (i45 < i39) {
                                cArr[i52] = c11;
                                i45++;
                                i52++;
                            }
                            cArr[i52] = '.';
                            cArr[i52 + 1] = c11;
                            i15 = i52 + 2;
                        } else {
                            int i53 = i14 + 1;
                            for (int i54 = 0; i54 < i45; i54++) {
                                if ((i45 - i54) - 1 == i41) {
                                    cArr[((i53 + i45) - i54) - 1] = '.';
                                    i53--;
                                }
                                cArr[((i53 + i45) - i54) - 1] = (char) ((j16 % 10) + 48);
                                j16 /= 10;
                            }
                            i15 = i14 + i45 + 1;
                        }
                        return i15 - i11;
                    }
                    for (int i55 = 0; i55 < i45 - 1; i55++) {
                        int i56 = (int) (j16 % 10);
                        j16 /= 10;
                        cArr[(i14 + i45) - i55] = (char) (i56 + 48);
                    }
                    cArr[i14] = (char) ((j16 % 10) + 48);
                    cArr[i14 + 1] = '.';
                    int i57 = i14 + i45 + 1;
                    if (i45 == 1) {
                        cArr[i57] = c11;
                        i57++;
                    }
                    int i58 = i57 + 1;
                    cArr[i57] = 'E';
                    if (i41 < 0) {
                        cArr[i58] = '-';
                        i41 = -i41;
                        i58 = i57 + 2;
                    }
                    if (i41 >= 100) {
                        int i59 = i58 + 1;
                        cArr[i58] = (char) ((i41 / 100) + 48);
                        i41 %= 100;
                        i58 += 2;
                        cArr[i59] = (char) ((i41 / 10) + 48);
                    } else if (i41 >= 10) {
                        cArr[i58] = (char) ((i41 / 10) + 48);
                        i58++;
                    }
                    i16 = i58 + 1;
                    cArr[i58] = (char) ((i41 % 10) + 48);
                }
            }
            return i16 - i11;
        }
        cArr[i11] = 'N';
        cArr[i11 + 1] = 'a';
        i21 = i11 + 3;
        cArr[i11 + 2] = 'N';
        return i21 - i11;
    }

    /* renamed from: c */
    public static String m11161c(double d11) {
        char[] cArr = new char[24];
        return new String(cArr, 0, m11160b(d11, cArr, 0));
    }
}
