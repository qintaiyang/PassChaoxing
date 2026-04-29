package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.tencent.p447mm.opensdk.constants.Build;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.util.l0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4257l0 {

    /* renamed from: a */
    public static final int[][] f8930a = {new int[]{536870912, 0}, new int[]{Build.SUPPORT_SEND_MUSIC_VIDEO_MESSAGE, 0}, new int[]{838860800, 0}, new int[]{1048576000, 0}, new int[]{655360000, 0}, new int[]{819200000, 0}, new int[]{1024000000, 0}, new int[]{640000000, 0}, new int[]{800000000, 0}, new int[]{1000000000, 0}, new int[]{625000000, 0}, new int[]{781250000, 0}, new int[]{976562500, 0}, new int[]{610351562, 1073741824}, new int[]{762939453, 268435456}, new int[]{953674316, 872415232}, new int[]{596046447, 1619001344}, new int[]{745058059, 1486880768}, new int[]{931322574, 1321730048}, new int[]{582076609, 289210368}, new int[]{727595761, 898383872}, new int[]{909494701, 1659850752}, new int[]{568434188, 1305842176}, new int[]{710542735, 1632302720}, new int[]{888178419, 1503507488}, new int[]{555111512, 671256724}, new int[]{693889390, 839070905}, new int[]{867361737, 2122580455}, new int[]{542101086, 521306416}, new int[]{677626357, 1725374844}, new int[]{847032947, 546105819}, new int[]{1058791184, 145761362}, new int[]{661744490, 91100851}, new int[]{827180612, 1187617888}, new int[]{1033975765, 1484522360}, new int[]{646234853, 1196261931}, new int[]{807793566, 2032198326}, new int[]{1009741958, 1466506084}, new int[]{631088724, 379695390}, new int[]{788860905, 474619238}, new int[]{986076131, 1130144959}, new int[]{616297582, 437905143}, new int[]{770371977, 1621123253}, new int[]{962964972, 415791331}, new int[]{601853107, 1333611405}, new int[]{752316384, 1130143345}, new int[]{940395480, 1412679181}};

    /* renamed from: b */
    public static final int[][] f8931b = {new int[]{268435456, 1}, new int[]{214748364, 1717986919}, new int[]{171798691, 1803886265}, new int[]{137438953, 1013612282}, new int[]{219902325, 1192282922}, new int[]{175921860, 953826338}, new int[]{140737488, 763061070}, new int[]{225179981, 791400982}, new int[]{180143985, 203624056}, new int[]{144115188, 162899245}, new int[]{230584300, 1978625710}, new int[]{184467440, 1582900568}, new int[]{147573952, 1266320455}, new int[]{236118324, 308125809}, new int[]{188894659, 675997377}, new int[]{151115727, 970294631}, new int[]{241785163, 1981968139}, new int[]{193428131, 297084323}, new int[]{154742504, 1955654377}, new int[]{247588007, 1840556814}, new int[]{198070406, 613451992}, new int[]{158456325, 61264864}, new int[]{253530120, 98023782}, new int[]{202824096, 78419026}, new int[]{162259276, 1780722139}, new int[]{259614842, 1990161963}, new int[]{207691874, 733136111}, new int[]{166153499, 1016005619}, new int[]{265845599, 337118801}, new int[]{212676479, 699191770}, new int[]{170141183, 988850146}};

    /* renamed from: c */
    public static String m11165c(float f11) {
        char[] cArr = new char[15];
        return new String(cArr, 0, m11164b(f11, cArr, 0));
    }

    /* renamed from: a */
    public static int m11163a(float f11, byte[] bArr, int i11) {
        int i12;
        boolean z11;
        boolean z12;
        int i13;
        boolean z13;
        byte b11;
        byte b12;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z14;
        boolean z15;
        int i19;
        boolean z16;
        boolean z17;
        int i21;
        boolean z18;
        int i22;
        int i23;
        boolean z19;
        int i24;
        int i25;
        int i26;
        boolean z21;
        long j11;
        int i27;
        int i28;
        int i29;
        int i31;
        boolean z22;
        int i32;
        int i33;
        int i34;
        if (Float.isNaN(f11)) {
            bArr[i11] = 78;
            bArr[i11 + 1] = ASN1.TAG_ApplTemplate;
            i34 = i11 + 3;
            bArr[i11 + 2] = 78;
        } else {
            if (f11 == Float.POSITIVE_INFINITY) {
                bArr[i11] = 73;
                bArr[i11 + 1] = 110;
                bArr[i11 + 2] = 102;
                bArr[i11 + 3] = InterfaceC3877j.a.f7856s0;
                bArr[i11 + 4] = 110;
                bArr[i11 + 5] = InterfaceC3877j.a.f7856s0;
                bArr[i11 + 6] = 116;
                i33 = i11 + 8;
                bArr[i11 + 7] = InterfaceC3877j.a.f7866x0;
            } else if (f11 == Float.NEGATIVE_INFINITY) {
                bArr[i11] = 45;
                bArr[i11 + 1] = 73;
                bArr[i11 + 2] = 110;
                bArr[i11 + 3] = 102;
                bArr[i11 + 4] = InterfaceC3877j.a.f7856s0;
                bArr[i11 + 5] = 110;
                bArr[i11 + 6] = InterfaceC3877j.a.f7856s0;
                bArr[i11 + 7] = 116;
                i34 = i11 + 9;
                bArr[i11 + 8] = InterfaceC3877j.a.f7866x0;
            } else {
                int iFloatToIntBits = Float.floatToIntBits(f11);
                if (iFloatToIntBits == 0) {
                    bArr[i11] = 48;
                    bArr[i11 + 1] = 46;
                    i34 = i11 + 3;
                    bArr[i11 + 2] = 48;
                } else if (iFloatToIntBits == Integer.MIN_VALUE) {
                    bArr[i11] = 45;
                    bArr[i11 + 1] = 48;
                    bArr[i11 + 2] = 46;
                    i33 = i11 + 4;
                    bArr[i11 + 3] = 48;
                } else {
                    int i35 = (iFloatToIntBits >> 23) & 255;
                    int i36 = 8388607 & iFloatToIntBits;
                    if (i35 == 0) {
                        i12 = -149;
                    } else {
                        i12 = i35 - 150;
                        i36 |= 8388608;
                    }
                    if (iFloatToIntBits < 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if ((i36 & 1) == 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    int i37 = i36 * 4;
                    int i38 = i37 + 2;
                    if (i36 == 8388608 && i35 > 1) {
                        i13 = 1;
                    } else {
                        i13 = 2;
                    }
                    int i39 = i37 - i13;
                    int i41 = i12 - 2;
                    if (i41 >= 0) {
                        b11 = 45;
                        i18 = (int) ((i41 * 3010299) / 10000000);
                        if (i18 == 0) {
                            i27 = 1;
                            j11 = 9999999;
                        } else {
                            j11 = 9999999;
                            i27 = (int) (((i18 * 23219280) + 9999999) / 10000000);
                        }
                        int[][] iArr = f8931b;
                        int[] iArr2 = iArr[i18];
                        b12 = 48;
                        long j12 = iArr2[0];
                        long j13 = iArr2[1];
                        long j14 = i37;
                        int i42 = ((i27 + 58) + ((-i41) + i18)) - 31;
                        int i43 = (int) (((j14 * j12) + ((j14 * j13) >> 31)) >> i42);
                        z13 = z11;
                        long j15 = i38;
                        int i44 = (int) (((j15 * j12) + ((j15 * j13) >> 31)) >> i42);
                        long j16 = i39;
                        int i45 = (int) (((j12 * j16) + ((j16 * j13) >> 31)) >> i42);
                        if (i18 != 0 && (i44 - 1) / 10 <= i45 / 10) {
                            int i46 = i18 - 1;
                            i28 = i45;
                            i29 = i44;
                            if (i46 == 0) {
                                i32 = 1;
                            } else {
                                i32 = (int) (((i46 * 23219280) + j11) / 10000000);
                            }
                            int[] iArr3 = iArr[i46];
                            i31 = (int) ((((iArr3[0] * j14) + ((j14 * iArr3[1]) >> 31)) >> (((r6 - 1) + (i32 + 58)) - 31)) % 10);
                        } else {
                            i28 = i45;
                            i29 = i44;
                            i31 = 0;
                        }
                        int i47 = 0;
                        while (i38 > 0 && i38 % 5 == 0) {
                            i38 /= 5;
                            i47++;
                        }
                        int i48 = 0;
                        while (i37 > 0 && i37 % 5 == 0) {
                            i37 /= 5;
                            i48++;
                        }
                        int i49 = 0;
                        while (i39 > 0 && i39 % 5 == 0) {
                            i39 /= 5;
                            i49++;
                        }
                        if (i47 >= i18) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        if (i48 >= i18) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (i49 >= i18) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        i15 = i43;
                        z15 = z22;
                        i21 = i31;
                        i22 = i29;
                        i16 = i28;
                    } else {
                        z13 = z11;
                        b11 = 45;
                        b12 = 48;
                        int i51 = -i41;
                        int i52 = (int) ((i51 * 6989700) / 10000000);
                        int i53 = i51 - i52;
                        if (i53 == 0) {
                            i14 = 1;
                        } else {
                            i14 = (int) (((i53 * 23219280) + 9999999) / 10000000);
                        }
                        int[][] iArr4 = f8930a;
                        int[] iArr5 = iArr4[i53];
                        long j17 = iArr5[0];
                        long j18 = iArr5[1];
                        int i54 = (i52 - (i14 - 61)) - 31;
                        long j19 = i37;
                        i15 = (int) (((j19 * j17) + ((j19 * j18) >> 31)) >> i54);
                        long j21 = i38;
                        int i55 = (int) (((j21 * j17) + ((j21 * j18) >> 31)) >> i54);
                        long j22 = i39;
                        int i56 = (int) (((j17 * j22) + ((j22 * j18) >> 31)) >> i54);
                        if (i52 != 0 && (i55 - 1) / 10 <= i56 / 10) {
                            int i57 = i53 + 1;
                            int i58 = i52 - 1;
                            if (i57 == 0) {
                                i23 = 1;
                            } else {
                                i23 = (int) (((i57 * 23219280) + 9999999) / 10000000);
                            }
                            int[] iArr6 = iArr4[i57];
                            i16 = i56;
                            i17 = (int) ((((iArr6[0] * j19) + ((iArr6[1] * j19) >> 31)) >> ((i58 - (i23 - 61)) - 31)) % 10);
                        } else {
                            i16 = i56;
                            i17 = 0;
                        }
                        i18 = i52 + i41;
                        if (1 >= i52) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (i52 < 23 && (((1 << (i52 - 1)) - 1) & i37) == 0) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        if (i39 % 2 == 1) {
                            i19 = 0;
                        } else {
                            i19 = 1;
                        }
                        if (i19 >= i52) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        z17 = z16;
                        i21 = i17;
                        z18 = z14;
                        i22 = i55;
                    }
                    int i59 = 1000000000;
                    int i61 = 10;
                    while (i61 > 0 && i22 < i59) {
                        i59 /= 10;
                        i61--;
                    }
                    int i62 = i18 + i61;
                    int i63 = i62 - 1;
                    if (i63 >= -3 && i63 < 7) {
                        z19 = false;
                    } else {
                        z19 = true;
                    }
                    if (z18 && !z12) {
                        i22--;
                    }
                    int i64 = 0;
                    while (true) {
                        int i65 = i22 / 10;
                        int i66 = i16 / 10;
                        if (i65 <= i66 || (i22 < 100 && z19)) {
                            break;
                        }
                        if (i16 % 10 == 0) {
                            z21 = true;
                        } else {
                            z21 = false;
                        }
                        z17 &= z21;
                        i21 = i15 % 10;
                        i15 /= 10;
                        i64++;
                        i22 = i65;
                        i16 = i66;
                    }
                    if (z17 && z12) {
                        while (i16 % 10 == 0 && (i22 >= 100 || !z19)) {
                            i22 /= 10;
                            i21 = i15 % 10;
                            i15 /= 10;
                            i16 /= 10;
                            i64++;
                        }
                    }
                    if (z15 && i21 == 5 && i15 % 2 == 0) {
                        i21 = 4;
                    }
                    if ((i15 == i16 && (!z17 || !z12)) || i21 >= 5) {
                        i24 = 1;
                    } else {
                        i24 = 0;
                    }
                    int i67 = i15 + i24;
                    int i68 = i61 - i64;
                    if (z13) {
                        i25 = i11 + 1;
                        bArr[i11] = b11;
                    } else {
                        i25 = i11;
                    }
                    if (z19) {
                        for (int i69 = 0; i69 < i68 - 1; i69++) {
                            int i71 = i67 % 10;
                            i67 /= 10;
                            bArr[(i25 + i68) - i69] = (byte) (i71 + 48);
                        }
                        bArr[i25] = (byte) ((i67 % 10) + 48);
                        bArr[i25 + 1] = 46;
                        int i72 = i25 + i68 + 1;
                        if (i68 == 1) {
                            bArr[i72] = b12;
                            i72++;
                        }
                        int i73 = i72 + 1;
                        bArr[i72] = 69;
                        if (i63 < 0) {
                            bArr[i73] = b11;
                            i63 = -i63;
                            i73 = i72 + 2;
                        }
                        if (i63 >= 10) {
                            bArr[i73] = (byte) ((i63 / 10) + 48);
                            i73++;
                        }
                        i26 = i73 + 1;
                        bArr[i73] = (byte) ((i63 % 10) + 48);
                    } else if (i63 < 0) {
                        int i74 = i25 + 1;
                        bArr[i25] = b12;
                        int i75 = i25 + 2;
                        bArr[i74] = 46;
                        int i76 = -1;
                        while (i76 > i63) {
                            bArr[i75] = b12;
                            i76--;
                            i75++;
                        }
                        int i77 = i75;
                        for (int i78 = 0; i78 < i68; i78++) {
                            bArr[((i75 + i68) - i78) - 1] = (byte) ((i67 % 10) + 48);
                            i67 /= 10;
                            i77++;
                        }
                        i26 = i77;
                    } else if (i62 >= i68) {
                        for (int i79 = 0; i79 < i68; i79++) {
                            bArr[((i25 + i68) - i79) - 1] = (byte) ((i67 % 10) + 48);
                            i67 /= 10;
                        }
                        int i81 = i25 + i68;
                        while (i68 < i62) {
                            bArr[i81] = b12;
                            i68++;
                            i81++;
                        }
                        int i82 = i81 + 1;
                        bArr[i81] = 46;
                        i26 = i81 + 2;
                        bArr[i82] = b12;
                    } else {
                        int i83 = i25 + 1;
                        for (int i84 = 0; i84 < i68; i84++) {
                            if ((i68 - i84) - 1 == i63) {
                                bArr[((i83 + i68) - i84) - 1] = 46;
                                i83--;
                            }
                            bArr[((i83 + i68) - i84) - 1] = (byte) ((i67 % 10) + 48);
                            i67 /= 10;
                        }
                        i26 = i25 + i68 + 1;
                    }
                    return i26 - i11;
                }
            }
            return i33 - i11;
        }
        return i34 - i11;
    }

    /* renamed from: b */
    public static int m11164b(float f11, char[] cArr, int i11) {
        int i12;
        boolean z11;
        boolean z12;
        int i13;
        boolean z13;
        char c11;
        char c12;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z14;
        boolean z15;
        int i19;
        boolean z16;
        boolean z17;
        int i21;
        boolean z18;
        int i22;
        int i23;
        boolean z19;
        int i24;
        int i25;
        int i26;
        boolean z21;
        long j11;
        int i27;
        int i28;
        int i29;
        int i31;
        boolean z22;
        int i32;
        int i33;
        int i34;
        if (Float.isNaN(f11)) {
            cArr[i11] = 'N';
            cArr[i11 + 1] = 'a';
            i34 = i11 + 3;
            cArr[i11 + 2] = 'N';
        } else {
            if (f11 == Float.POSITIVE_INFINITY) {
                cArr[i11] = 'I';
                cArr[i11 + 1] = 'n';
                cArr[i11 + 2] = 'f';
                cArr[i11 + 3] = 'i';
                cArr[i11 + 4] = 'n';
                cArr[i11 + 5] = 'i';
                cArr[i11 + 6] = 't';
                i33 = i11 + 8;
                cArr[i11 + 7] = 'y';
            } else if (f11 == Float.NEGATIVE_INFINITY) {
                cArr[i11] = '-';
                cArr[i11 + 1] = 'I';
                cArr[i11 + 2] = 'n';
                cArr[i11 + 3] = 'f';
                cArr[i11 + 4] = 'i';
                cArr[i11 + 5] = 'n';
                cArr[i11 + 6] = 'i';
                cArr[i11 + 7] = 't';
                i34 = i11 + 9;
                cArr[i11 + 8] = 'y';
            } else {
                int iFloatToIntBits = Float.floatToIntBits(f11);
                if (iFloatToIntBits == 0) {
                    cArr[i11] = '0';
                    cArr[i11 + 1] = '.';
                    i34 = i11 + 3;
                    cArr[i11 + 2] = '0';
                } else if (iFloatToIntBits == Integer.MIN_VALUE) {
                    cArr[i11] = '-';
                    cArr[i11 + 1] = '0';
                    cArr[i11 + 2] = '.';
                    i33 = i11 + 4;
                    cArr[i11 + 3] = '0';
                } else {
                    int i35 = (iFloatToIntBits >> 23) & 255;
                    int i36 = 8388607 & iFloatToIntBits;
                    if (i35 == 0) {
                        i12 = -149;
                    } else {
                        i12 = i35 - 150;
                        i36 |= 8388608;
                    }
                    if (iFloatToIntBits < 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if ((i36 & 1) == 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    int i37 = i36 * 4;
                    int i38 = i37 + 2;
                    if (i36 == 8388608 && i35 > 1) {
                        i13 = 1;
                    } else {
                        i13 = 2;
                    }
                    int i39 = i37 - i13;
                    int i41 = i12 - 2;
                    if (i41 >= 0) {
                        c11 = '-';
                        i18 = (int) ((i41 * 3010299) / 10000000);
                        if (i18 == 0) {
                            i27 = 1;
                            j11 = 9999999;
                        } else {
                            j11 = 9999999;
                            i27 = (int) (((i18 * 23219280) + 9999999) / 10000000);
                        }
                        int[][] iArr = f8931b;
                        int[] iArr2 = iArr[i18];
                        c12 = '0';
                        long j12 = iArr2[0];
                        long j13 = iArr2[1];
                        long j14 = i37;
                        int i42 = ((i27 + 58) + ((-i41) + i18)) - 31;
                        int i43 = (int) (((j14 * j12) + ((j14 * j13) >> 31)) >> i42);
                        z13 = z11;
                        long j15 = i38;
                        int i44 = (int) (((j15 * j12) + ((j15 * j13) >> 31)) >> i42);
                        long j16 = i39;
                        int i45 = (int) (((j12 * j16) + ((j16 * j13) >> 31)) >> i42);
                        if (i18 != 0 && (i44 - 1) / 10 <= i45 / 10) {
                            int i46 = i18 - 1;
                            i28 = i45;
                            i29 = i44;
                            if (i46 == 0) {
                                i32 = 1;
                            } else {
                                i32 = (int) (((i46 * 23219280) + j11) / 10000000);
                            }
                            int[] iArr3 = iArr[i46];
                            i31 = (int) ((((iArr3[0] * j14) + ((j14 * iArr3[1]) >> 31)) >> (((r6 - 1) + (i32 + 58)) - 31)) % 10);
                        } else {
                            i28 = i45;
                            i29 = i44;
                            i31 = 0;
                        }
                        int i47 = 0;
                        while (i38 > 0 && i38 % 5 == 0) {
                            i38 /= 5;
                            i47++;
                        }
                        int i48 = 0;
                        while (i37 > 0 && i37 % 5 == 0) {
                            i37 /= 5;
                            i48++;
                        }
                        int i49 = 0;
                        while (i39 > 0 && i39 % 5 == 0) {
                            i39 /= 5;
                            i49++;
                        }
                        if (i47 >= i18) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        if (i48 >= i18) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        if (i49 >= i18) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        i15 = i43;
                        z15 = z22;
                        i21 = i31;
                        i22 = i29;
                        i16 = i28;
                    } else {
                        z13 = z11;
                        c11 = '-';
                        c12 = '0';
                        int i51 = -i41;
                        int i52 = (int) ((i51 * 6989700) / 10000000);
                        int i53 = i51 - i52;
                        if (i53 == 0) {
                            i14 = 1;
                        } else {
                            i14 = (int) (((i53 * 23219280) + 9999999) / 10000000);
                        }
                        int[][] iArr4 = f8930a;
                        int[] iArr5 = iArr4[i53];
                        long j17 = iArr5[0];
                        long j18 = iArr5[1];
                        int i54 = (i52 - (i14 - 61)) - 31;
                        long j19 = i37;
                        i15 = (int) (((j19 * j17) + ((j19 * j18) >> 31)) >> i54);
                        long j21 = i38;
                        int i55 = (int) (((j21 * j17) + ((j21 * j18) >> 31)) >> i54);
                        long j22 = i39;
                        int i56 = (int) (((j17 * j22) + ((j22 * j18) >> 31)) >> i54);
                        if (i52 != 0 && (i55 - 1) / 10 <= i56 / 10) {
                            int i57 = i53 + 1;
                            int i58 = i52 - 1;
                            if (i57 == 0) {
                                i23 = 1;
                            } else {
                                i23 = (int) (((i57 * 23219280) + 9999999) / 10000000);
                            }
                            int[] iArr6 = iArr4[i57];
                            i16 = i56;
                            i17 = (int) ((((iArr6[0] * j19) + ((iArr6[1] * j19) >> 31)) >> ((i58 - (i23 - 61)) - 31)) % 10);
                        } else {
                            i16 = i56;
                            i17 = 0;
                        }
                        i18 = i52 + i41;
                        if (1 >= i52) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (i52 < 23 && (((1 << (i52 - 1)) - 1) & i37) == 0) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        if (i39 % 2 == 1) {
                            i19 = 0;
                        } else {
                            i19 = 1;
                        }
                        if (i19 >= i52) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        z17 = z16;
                        i21 = i17;
                        z18 = z14;
                        i22 = i55;
                    }
                    int i59 = 1000000000;
                    int i61 = 10;
                    while (i61 > 0 && i22 < i59) {
                        i59 /= 10;
                        i61--;
                    }
                    int i62 = i18 + i61;
                    int i63 = i62 - 1;
                    if (i63 >= -3 && i63 < 7) {
                        z19 = false;
                    } else {
                        z19 = true;
                    }
                    if (z18 && !z12) {
                        i22--;
                    }
                    int i64 = 0;
                    while (true) {
                        int i65 = i22 / 10;
                        int i66 = i16 / 10;
                        if (i65 <= i66 || (i22 < 100 && z19)) {
                            break;
                        }
                        if (i16 % 10 == 0) {
                            z21 = true;
                        } else {
                            z21 = false;
                        }
                        z17 &= z21;
                        i21 = i15 % 10;
                        i15 /= 10;
                        i64++;
                        i22 = i65;
                        i16 = i66;
                    }
                    if (z17 && z12) {
                        while (i16 % 10 == 0 && (i22 >= 100 || !z19)) {
                            i22 /= 10;
                            i21 = i15 % 10;
                            i15 /= 10;
                            i16 /= 10;
                            i64++;
                        }
                    }
                    if (z15 && i21 == 5 && i15 % 2 == 0) {
                        i21 = 4;
                    }
                    if ((i15 == i16 && (!z17 || !z12)) || i21 >= 5) {
                        i24 = 1;
                    } else {
                        i24 = 0;
                    }
                    int i67 = i15 + i24;
                    int i68 = i61 - i64;
                    if (z13) {
                        i25 = i11 + 1;
                        cArr[i11] = c11;
                    } else {
                        i25 = i11;
                    }
                    if (z19) {
                        for (int i69 = 0; i69 < i68 - 1; i69++) {
                            int i71 = i67 % 10;
                            i67 /= 10;
                            cArr[(i25 + i68) - i69] = (char) (i71 + 48);
                        }
                        cArr[i25] = (char) ((i67 % 10) + 48);
                        cArr[i25 + 1] = '.';
                        int i72 = i25 + i68 + 1;
                        if (i68 == 1) {
                            cArr[i72] = c12;
                            i72++;
                        }
                        int i73 = i72 + 1;
                        cArr[i72] = 'E';
                        if (i63 < 0) {
                            cArr[i73] = c11;
                            i63 = -i63;
                            i73 = i72 + 2;
                        }
                        if (i63 >= 10) {
                            cArr[i73] = (char) ((i63 / 10) + 48);
                            i73++;
                        }
                        i26 = i73 + 1;
                        cArr[i73] = (char) ((i63 % 10) + 48);
                    } else if (i63 < 0) {
                        int i74 = i25 + 1;
                        cArr[i25] = c12;
                        int i75 = i25 + 2;
                        cArr[i74] = '.';
                        int i76 = -1;
                        while (i76 > i63) {
                            cArr[i75] = c12;
                            i76--;
                            i75++;
                        }
                        int i77 = i75;
                        for (int i78 = 0; i78 < i68; i78++) {
                            cArr[((i75 + i68) - i78) - 1] = (char) ((i67 % 10) + 48);
                            i67 /= 10;
                            i77++;
                        }
                        i26 = i77;
                    } else if (i62 >= i68) {
                        for (int i79 = 0; i79 < i68; i79++) {
                            cArr[((i25 + i68) - i79) - 1] = (char) ((i67 % 10) + 48);
                            i67 /= 10;
                        }
                        int i81 = i25 + i68;
                        while (i68 < i62) {
                            cArr[i81] = c12;
                            i68++;
                            i81++;
                        }
                        int i82 = i81 + 1;
                        cArr[i81] = '.';
                        i26 = i81 + 2;
                        cArr[i82] = c12;
                    } else {
                        int i83 = i25 + 1;
                        for (int i84 = 0; i84 < i68; i84++) {
                            if ((i68 - i84) - 1 == i63) {
                                cArr[((i83 + i68) - i84) - 1] = '.';
                                i83--;
                            }
                            cArr[((i83 + i68) - i84) - 1] = (char) ((i67 % 10) + 48);
                            i67 /= 10;
                        }
                        i26 = i25 + i68 + 1;
                    }
                    return i26 - i11;
                }
            }
            return i33 - i11;
        }
        return i34 - i11;
    }
}
