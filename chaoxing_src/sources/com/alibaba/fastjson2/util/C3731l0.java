package com.alibaba.fastjson2.util;

import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import com.alibaba.fastjson2.InterfaceC3351j;
import p179d1.C5684o;
import p232i0.C6006j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.util.l0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3731l0 {

    /* renamed from: a */
    public static final int[][] f7203a = {new int[]{536870912, 0}, new int[]{671088640, 0}, new int[]{838860800, 0}, new int[]{1048576000, 0}, new int[]{655360000, 0}, new int[]{819200000, 0}, new int[]{1024000000, 0}, new int[]{640000000, 0}, new int[]{800000000, 0}, new int[]{C6006j.f18715a, 0}, new int[]{625000000, 0}, new int[]{781250000, 0}, new int[]{976562500, 0}, new int[]{610351562, BasicMeasure.EXACTLY}, new int[]{762939453, C5684o.f17438p}, new int[]{953674316, 872415232}, new int[]{596046447, 1619001344}, new int[]{745058059, 1486880768}, new int[]{931322574, 1321730048}, new int[]{582076609, 289210368}, new int[]{727595761, 898383872}, new int[]{909494701, 1659850752}, new int[]{568434188, 1305842176}, new int[]{710542735, 1632302720}, new int[]{888178419, 1503507488}, new int[]{555111512, 671256724}, new int[]{693889390, 839070905}, new int[]{867361737, 2122580455}, new int[]{542101086, 521306416}, new int[]{677626357, 1725374844}, new int[]{847032947, 546105819}, new int[]{1058791184, 145761362}, new int[]{661744490, 91100851}, new int[]{827180612, 1187617888}, new int[]{1033975765, 1484522360}, new int[]{646234853, 1196261931}, new int[]{807793566, 2032198326}, new int[]{1009741958, 1466506084}, new int[]{631088724, 379695390}, new int[]{788860905, 474619238}, new int[]{986076131, 1130144959}, new int[]{616297582, 437905143}, new int[]{770371977, 1621123253}, new int[]{962964972, 415791331}, new int[]{601853107, 1333611405}, new int[]{752316384, 1130143345}, new int[]{940395480, 1412679181}};

    /* renamed from: b */
    public static final int[][] f7204b = {new int[]{C5684o.f17438p, 1}, new int[]{214748364, 1717986919}, new int[]{171798691, 1803886265}, new int[]{137438953, 1013612282}, new int[]{219902325, 1192282922}, new int[]{175921860, 953826338}, new int[]{140737488, 763061070}, new int[]{225179981, 791400982}, new int[]{180143985, 203624056}, new int[]{144115188, 162899245}, new int[]{230584300, 1978625710}, new int[]{184467440, 1582900568}, new int[]{147573952, 1266320455}, new int[]{236118324, 308125809}, new int[]{188894659, 675997377}, new int[]{151115727, 970294631}, new int[]{241785163, 1981968139}, new int[]{193428131, 297084323}, new int[]{154742504, 1955654377}, new int[]{247588007, 1840556814}, new int[]{198070406, 613451992}, new int[]{158456325, 61264864}, new int[]{253530120, 98023782}, new int[]{202824096, 78419026}, new int[]{162259276, 1780722139}, new int[]{259614842, 1990161963}, new int[]{207691874, 733136111}, new int[]{166153499, 1016005619}, new int[]{265845599, 337118801}, new int[]{212676479, 699191770}, new int[]{170141183, 988850146}};

    /* renamed from: c */
    public static String m7883c(float f10) {
        char[] cArr = new char[15];
        return new String(cArr, 0, m7882b(f10, cArr, 0));
    }

    /* renamed from: a */
    public static int m7881a(float f10, byte[] bArr, int i9) {
        int i10;
        boolean z9;
        boolean z10;
        int i11;
        boolean z11;
        byte b2;
        byte b10;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z12;
        boolean z13;
        int i17;
        boolean z14;
        boolean z15;
        int i18;
        boolean z16;
        int i19;
        int i20;
        boolean z17;
        int i21;
        int i22;
        int i23;
        boolean z18;
        long j9;
        int i24;
        int i25;
        int i26;
        int i27;
        boolean z19;
        int i28;
        int i29;
        int i30;
        if (Float.isNaN(f10)) {
            bArr[i9] = InterfaceC3351j.a.f6127r0;
            bArr[i9 + 1] = 97;
            i30 = i9 + 3;
            bArr[i9 + 2] = InterfaceC3351j.a.f6127r0;
        } else {
            if (f10 == Float.POSITIVE_INFINITY) {
                bArr[i9] = 73;
                bArr[i9 + 1] = 110;
                bArr[i9 + 2] = 102;
                bArr[i9 + 3] = InterfaceC3351j.a.f6129s0;
                bArr[i9 + 4] = 110;
                bArr[i9 + 5] = InterfaceC3351j.a.f6129s0;
                bArr[i9 + 6] = 116;
                i29 = i9 + 8;
                bArr[i9 + 7] = InterfaceC3351j.a.f6139x0;
            } else if (f10 == Float.NEGATIVE_INFINITY) {
                bArr[i9] = 45;
                bArr[i9 + 1] = 73;
                bArr[i9 + 2] = 110;
                bArr[i9 + 3] = 102;
                bArr[i9 + 4] = InterfaceC3351j.a.f6129s0;
                bArr[i9 + 5] = 110;
                bArr[i9 + 6] = InterfaceC3351j.a.f6129s0;
                bArr[i9 + 7] = 116;
                i30 = i9 + 9;
                bArr[i9 + 8] = InterfaceC3351j.a.f6139x0;
            } else {
                int iFloatToIntBits = Float.floatToIntBits(f10);
                if (iFloatToIntBits == 0) {
                    bArr[i9] = InterfaceC3351j.a.f6099d0;
                    bArr[i9 + 1] = 46;
                    i30 = i9 + 3;
                    bArr[i9 + 2] = InterfaceC3351j.a.f6099d0;
                } else if (iFloatToIntBits == Integer.MIN_VALUE) {
                    bArr[i9] = 45;
                    bArr[i9 + 1] = InterfaceC3351j.a.f6099d0;
                    bArr[i9 + 2] = 46;
                    i29 = i9 + 4;
                    bArr[i9 + 3] = InterfaceC3351j.a.f6099d0;
                } else {
                    int i31 = (iFloatToIntBits >> 23) & 255;
                    int i32 = 8388607 & iFloatToIntBits;
                    if (i31 == 0) {
                        i10 = -149;
                    } else {
                        i10 = i31 - 150;
                        i32 |= 8388608;
                    }
                    if (iFloatToIntBits < 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if ((i32 & 1) == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    int i33 = i32 * 4;
                    int i34 = i33 + 2;
                    if (i32 == 8388608 && i31 > 1) {
                        i11 = 1;
                    } else {
                        i11 = 2;
                    }
                    int i35 = i33 - i11;
                    int i36 = i10 - 2;
                    if (i36 >= 0) {
                        b2 = 45;
                        i16 = (int) ((i36 * 3010299) / 10000000);
                        if (i16 == 0) {
                            i24 = 1;
                            j9 = 9999999;
                        } else {
                            j9 = 9999999;
                            i24 = (int) (((i16 * 23219280) + 9999999) / 10000000);
                        }
                        int[][] iArr = f7204b;
                        int[] iArr2 = iArr[i16];
                        b10 = InterfaceC3351j.a.f6099d0;
                        long j10 = iArr2[0];
                        long j11 = iArr2[1];
                        long j12 = i33;
                        int i37 = ((i24 + 58) + ((-i36) + i16)) - 31;
                        int i38 = (int) (((j12 * j10) + ((j12 * j11) >> 31)) >> i37);
                        z11 = z9;
                        long j13 = i34;
                        int i39 = (int) (((j13 * j10) + ((j13 * j11) >> 31)) >> i37);
                        long j14 = i35;
                        int i40 = (int) (((j10 * j14) + ((j14 * j11) >> 31)) >> i37);
                        if (i16 != 0 && (i39 - 1) / 10 <= i40 / 10) {
                            int i41 = i16 - 1;
                            i25 = i40;
                            i26 = i39;
                            if (i41 == 0) {
                                i28 = 1;
                            } else {
                                i28 = (int) (((i41 * 23219280) + j9) / 10000000);
                            }
                            int[] iArr3 = iArr[i41];
                            i27 = (int) ((((iArr3[0] * j12) + ((j12 * iArr3[1]) >> 31)) >> (((r6 - 1) + (i28 + 58)) - 31)) % 10);
                        } else {
                            i25 = i40;
                            i26 = i39;
                            i27 = 0;
                        }
                        int i42 = 0;
                        while (i34 > 0 && i34 % 5 == 0) {
                            i34 /= 5;
                            i42++;
                        }
                        int i43 = 0;
                        while (i33 > 0 && i33 % 5 == 0) {
                            i33 /= 5;
                            i43++;
                        }
                        int i44 = 0;
                        while (i35 > 0 && i35 % 5 == 0) {
                            i35 /= 5;
                            i44++;
                        }
                        if (i42 >= i16) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        if (i43 >= i16) {
                            z19 = true;
                        } else {
                            z19 = false;
                        }
                        if (i44 >= i16) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        i13 = i38;
                        z13 = z19;
                        i18 = i27;
                        i19 = i26;
                        i14 = i25;
                    } else {
                        z11 = z9;
                        b2 = 45;
                        b10 = InterfaceC3351j.a.f6099d0;
                        int i45 = -i36;
                        int i46 = (int) ((i45 * 6989700) / 10000000);
                        int i47 = i45 - i46;
                        if (i47 == 0) {
                            i12 = 1;
                        } else {
                            i12 = (int) (((i47 * 23219280) + 9999999) / 10000000);
                        }
                        int[][] iArr4 = f7203a;
                        int[] iArr5 = iArr4[i47];
                        long j15 = iArr5[0];
                        long j16 = iArr5[1];
                        int i48 = (i46 - (i12 - 61)) - 31;
                        long j17 = i33;
                        i13 = (int) (((j17 * j15) + ((j17 * j16) >> 31)) >> i48);
                        long j18 = i34;
                        int i49 = (int) (((j18 * j15) + ((j18 * j16) >> 31)) >> i48);
                        long j19 = i35;
                        int i50 = (int) (((j15 * j19) + ((j19 * j16) >> 31)) >> i48);
                        if (i46 != 0 && (i49 - 1) / 10 <= i50 / 10) {
                            int i51 = i47 + 1;
                            int i52 = i46 - 1;
                            if (i51 == 0) {
                                i20 = 1;
                            } else {
                                i20 = (int) (((i51 * 23219280) + 9999999) / 10000000);
                            }
                            int[] iArr6 = iArr4[i51];
                            i14 = i50;
                            i15 = (int) ((((iArr6[0] * j17) + ((iArr6[1] * j17) >> 31)) >> ((i52 - (i20 - 61)) - 31)) % 10);
                        } else {
                            i14 = i50;
                            i15 = 0;
                        }
                        i16 = i46 + i36;
                        if (1 >= i46) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (i46 < 23 && (((1 << (i46 - 1)) - 1) & i33) == 0) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (i35 % 2 == 1) {
                            i17 = 0;
                        } else {
                            i17 = 1;
                        }
                        if (i17 >= i46) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z14;
                        i18 = i15;
                        z16 = z12;
                        i19 = i49;
                    }
                    int i53 = C6006j.f18715a;
                    int i54 = 10;
                    while (i54 > 0 && i19 < i53) {
                        i53 /= 10;
                        i54--;
                    }
                    int i55 = i16 + i54;
                    int i56 = i55 - 1;
                    if (i56 >= -3 && i56 < 7) {
                        z17 = false;
                    } else {
                        z17 = true;
                    }
                    if (z16 && !z10) {
                        i19--;
                    }
                    int i57 = 0;
                    while (true) {
                        int i58 = i19 / 10;
                        int i59 = i14 / 10;
                        if (i58 <= i59 || (i19 < 100 && z17)) {
                            break;
                        }
                        if (i14 % 10 == 0) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        z15 &= z18;
                        i18 = i13 % 10;
                        i13 /= 10;
                        i57++;
                        i19 = i58;
                        i14 = i59;
                    }
                    if (z15 && z10) {
                        while (i14 % 10 == 0 && (i19 >= 100 || !z17)) {
                            i19 /= 10;
                            i18 = i13 % 10;
                            i13 /= 10;
                            i14 /= 10;
                            i57++;
                        }
                    }
                    if (z13 && i18 == 5 && i13 % 2 == 0) {
                        i18 = 4;
                    }
                    if ((i13 == i14 && (!z15 || !z10)) || i18 >= 5) {
                        i21 = 1;
                    } else {
                        i21 = 0;
                    }
                    int i60 = i13 + i21;
                    int i61 = i54 - i57;
                    if (z11) {
                        i22 = i9 + 1;
                        bArr[i9] = b2;
                    } else {
                        i22 = i9;
                    }
                    if (z17) {
                        for (int i62 = 0; i62 < i61 - 1; i62++) {
                            int i63 = i60 % 10;
                            i60 /= 10;
                            bArr[(i22 + i61) - i62] = (byte) (i63 + 48);
                        }
                        bArr[i22] = (byte) ((i60 % 10) + 48);
                        bArr[i22 + 1] = 46;
                        int i64 = i22 + i61 + 1;
                        if (i61 == 1) {
                            bArr[i64] = b10;
                            i64++;
                        }
                        int i65 = i64 + 1;
                        bArr[i64] = 69;
                        if (i56 < 0) {
                            bArr[i65] = b2;
                            i56 = -i56;
                            i65 = i64 + 2;
                        }
                        if (i56 >= 10) {
                            bArr[i65] = (byte) ((i56 / 10) + 48);
                            i65++;
                        }
                        i23 = i65 + 1;
                        bArr[i65] = (byte) ((i56 % 10) + 48);
                    } else if (i56 < 0) {
                        int i66 = i22 + 1;
                        bArr[i22] = b10;
                        int i67 = i22 + 2;
                        bArr[i66] = 46;
                        int i68 = -1;
                        while (i68 > i56) {
                            bArr[i67] = b10;
                            i68--;
                            i67++;
                        }
                        int i69 = i67;
                        for (int i70 = 0; i70 < i61; i70++) {
                            bArr[((i67 + i61) - i70) - 1] = (byte) ((i60 % 10) + 48);
                            i60 /= 10;
                            i69++;
                        }
                        i23 = i69;
                    } else if (i55 >= i61) {
                        for (int i71 = 0; i71 < i61; i71++) {
                            bArr[((i22 + i61) - i71) - 1] = (byte) ((i60 % 10) + 48);
                            i60 /= 10;
                        }
                        int i72 = i22 + i61;
                        while (i61 < i55) {
                            bArr[i72] = b10;
                            i61++;
                            i72++;
                        }
                        int i73 = i72 + 1;
                        bArr[i72] = 46;
                        i23 = i72 + 2;
                        bArr[i73] = b10;
                    } else {
                        int i74 = i22 + 1;
                        for (int i75 = 0; i75 < i61; i75++) {
                            if ((i61 - i75) - 1 == i56) {
                                bArr[((i74 + i61) - i75) - 1] = 46;
                                i74--;
                            }
                            bArr[((i74 + i61) - i75) - 1] = (byte) ((i60 % 10) + 48);
                            i60 /= 10;
                        }
                        i23 = i22 + i61 + 1;
                    }
                    return i23 - i9;
                }
            }
            return i29 - i9;
        }
        return i30 - i9;
    }

    /* renamed from: b */
    public static int m7882b(float f10, char[] cArr, int i9) {
        int i10;
        boolean z9;
        boolean z10;
        int i11;
        boolean z11;
        char c10;
        char c11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z12;
        boolean z13;
        int i17;
        boolean z14;
        boolean z15;
        int i18;
        boolean z16;
        int i19;
        int i20;
        boolean z17;
        int i21;
        int i22;
        int i23;
        boolean z18;
        long j9;
        int i24;
        int i25;
        int i26;
        int i27;
        boolean z19;
        int i28;
        int i29;
        int i30;
        if (Float.isNaN(f10)) {
            cArr[i9] = 'N';
            cArr[i9 + 1] = 'a';
            i30 = i9 + 3;
            cArr[i9 + 2] = 'N';
        } else {
            if (f10 == Float.POSITIVE_INFINITY) {
                cArr[i9] = 'I';
                cArr[i9 + 1] = 'n';
                cArr[i9 + 2] = 'f';
                cArr[i9 + 3] = 'i';
                cArr[i9 + 4] = 'n';
                cArr[i9 + 5] = 'i';
                cArr[i9 + 6] = 't';
                i29 = i9 + 8;
                cArr[i9 + 7] = 'y';
            } else if (f10 == Float.NEGATIVE_INFINITY) {
                cArr[i9] = '-';
                cArr[i9 + 1] = 'I';
                cArr[i9 + 2] = 'n';
                cArr[i9 + 3] = 'f';
                cArr[i9 + 4] = 'i';
                cArr[i9 + 5] = 'n';
                cArr[i9 + 6] = 'i';
                cArr[i9 + 7] = 't';
                i30 = i9 + 9;
                cArr[i9 + 8] = 'y';
            } else {
                int iFloatToIntBits = Float.floatToIntBits(f10);
                if (iFloatToIntBits == 0) {
                    cArr[i9] = '0';
                    cArr[i9 + 1] = '.';
                    i30 = i9 + 3;
                    cArr[i9 + 2] = '0';
                } else if (iFloatToIntBits == Integer.MIN_VALUE) {
                    cArr[i9] = '-';
                    cArr[i9 + 1] = '0';
                    cArr[i9 + 2] = '.';
                    i29 = i9 + 4;
                    cArr[i9 + 3] = '0';
                } else {
                    int i31 = (iFloatToIntBits >> 23) & 255;
                    int i32 = 8388607 & iFloatToIntBits;
                    if (i31 == 0) {
                        i10 = -149;
                    } else {
                        i10 = i31 - 150;
                        i32 |= 8388608;
                    }
                    if (iFloatToIntBits < 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    if ((i32 & 1) == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    int i33 = i32 * 4;
                    int i34 = i33 + 2;
                    if (i32 == 8388608 && i31 > 1) {
                        i11 = 1;
                    } else {
                        i11 = 2;
                    }
                    int i35 = i33 - i11;
                    int i36 = i10 - 2;
                    if (i36 >= 0) {
                        c10 = '-';
                        i16 = (int) ((i36 * 3010299) / 10000000);
                        if (i16 == 0) {
                            i24 = 1;
                            j9 = 9999999;
                        } else {
                            j9 = 9999999;
                            i24 = (int) (((i16 * 23219280) + 9999999) / 10000000);
                        }
                        int[][] iArr = f7204b;
                        int[] iArr2 = iArr[i16];
                        c11 = '0';
                        long j10 = iArr2[0];
                        long j11 = iArr2[1];
                        long j12 = i33;
                        int i37 = ((i24 + 58) + ((-i36) + i16)) - 31;
                        int i38 = (int) (((j12 * j10) + ((j12 * j11) >> 31)) >> i37);
                        z11 = z9;
                        long j13 = i34;
                        int i39 = (int) (((j13 * j10) + ((j13 * j11) >> 31)) >> i37);
                        long j14 = i35;
                        int i40 = (int) (((j10 * j14) + ((j14 * j11) >> 31)) >> i37);
                        if (i16 != 0 && (i39 - 1) / 10 <= i40 / 10) {
                            int i41 = i16 - 1;
                            i25 = i40;
                            i26 = i39;
                            if (i41 == 0) {
                                i28 = 1;
                            } else {
                                i28 = (int) (((i41 * 23219280) + j9) / 10000000);
                            }
                            int[] iArr3 = iArr[i41];
                            i27 = (int) ((((iArr3[0] * j12) + ((j12 * iArr3[1]) >> 31)) >> (((r6 - 1) + (i28 + 58)) - 31)) % 10);
                        } else {
                            i25 = i40;
                            i26 = i39;
                            i27 = 0;
                        }
                        int i42 = 0;
                        while (i34 > 0 && i34 % 5 == 0) {
                            i34 /= 5;
                            i42++;
                        }
                        int i43 = 0;
                        while (i33 > 0 && i33 % 5 == 0) {
                            i33 /= 5;
                            i43++;
                        }
                        int i44 = 0;
                        while (i35 > 0 && i35 % 5 == 0) {
                            i35 /= 5;
                            i44++;
                        }
                        if (i42 >= i16) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        if (i43 >= i16) {
                            z19 = true;
                        } else {
                            z19 = false;
                        }
                        if (i44 >= i16) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        i13 = i38;
                        z13 = z19;
                        i18 = i27;
                        i19 = i26;
                        i14 = i25;
                    } else {
                        z11 = z9;
                        c10 = '-';
                        c11 = '0';
                        int i45 = -i36;
                        int i46 = (int) ((i45 * 6989700) / 10000000);
                        int i47 = i45 - i46;
                        if (i47 == 0) {
                            i12 = 1;
                        } else {
                            i12 = (int) (((i47 * 23219280) + 9999999) / 10000000);
                        }
                        int[][] iArr4 = f7203a;
                        int[] iArr5 = iArr4[i47];
                        long j15 = iArr5[0];
                        long j16 = iArr5[1];
                        int i48 = (i46 - (i12 - 61)) - 31;
                        long j17 = i33;
                        i13 = (int) (((j17 * j15) + ((j17 * j16) >> 31)) >> i48);
                        long j18 = i34;
                        int i49 = (int) (((j18 * j15) + ((j18 * j16) >> 31)) >> i48);
                        long j19 = i35;
                        int i50 = (int) (((j15 * j19) + ((j19 * j16) >> 31)) >> i48);
                        if (i46 != 0 && (i49 - 1) / 10 <= i50 / 10) {
                            int i51 = i47 + 1;
                            int i52 = i46 - 1;
                            if (i51 == 0) {
                                i20 = 1;
                            } else {
                                i20 = (int) (((i51 * 23219280) + 9999999) / 10000000);
                            }
                            int[] iArr6 = iArr4[i51];
                            i14 = i50;
                            i15 = (int) ((((iArr6[0] * j17) + ((iArr6[1] * j17) >> 31)) >> ((i52 - (i20 - 61)) - 31)) % 10);
                        } else {
                            i14 = i50;
                            i15 = 0;
                        }
                        i16 = i46 + i36;
                        if (1 >= i46) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (i46 < 23 && (((1 << (i46 - 1)) - 1) & i33) == 0) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (i35 % 2 == 1) {
                            i17 = 0;
                        } else {
                            i17 = 1;
                        }
                        if (i17 >= i46) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = z14;
                        i18 = i15;
                        z16 = z12;
                        i19 = i49;
                    }
                    int i53 = C6006j.f18715a;
                    int i54 = 10;
                    while (i54 > 0 && i19 < i53) {
                        i53 /= 10;
                        i54--;
                    }
                    int i55 = i16 + i54;
                    int i56 = i55 - 1;
                    if (i56 >= -3 && i56 < 7) {
                        z17 = false;
                    } else {
                        z17 = true;
                    }
                    if (z16 && !z10) {
                        i19--;
                    }
                    int i57 = 0;
                    while (true) {
                        int i58 = i19 / 10;
                        int i59 = i14 / 10;
                        if (i58 <= i59 || (i19 < 100 && z17)) {
                            break;
                        }
                        if (i14 % 10 == 0) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        z15 &= z18;
                        i18 = i13 % 10;
                        i13 /= 10;
                        i57++;
                        i19 = i58;
                        i14 = i59;
                    }
                    if (z15 && z10) {
                        while (i14 % 10 == 0 && (i19 >= 100 || !z17)) {
                            i19 /= 10;
                            i18 = i13 % 10;
                            i13 /= 10;
                            i14 /= 10;
                            i57++;
                        }
                    }
                    if (z13 && i18 == 5 && i13 % 2 == 0) {
                        i18 = 4;
                    }
                    if ((i13 == i14 && (!z15 || !z10)) || i18 >= 5) {
                        i21 = 1;
                    } else {
                        i21 = 0;
                    }
                    int i60 = i13 + i21;
                    int i61 = i54 - i57;
                    if (z11) {
                        i22 = i9 + 1;
                        cArr[i9] = c10;
                    } else {
                        i22 = i9;
                    }
                    if (z17) {
                        for (int i62 = 0; i62 < i61 - 1; i62++) {
                            int i63 = i60 % 10;
                            i60 /= 10;
                            cArr[(i22 + i61) - i62] = (char) (i63 + 48);
                        }
                        cArr[i22] = (char) ((i60 % 10) + 48);
                        cArr[i22 + 1] = '.';
                        int i64 = i22 + i61 + 1;
                        if (i61 == 1) {
                            cArr[i64] = c11;
                            i64++;
                        }
                        int i65 = i64 + 1;
                        cArr[i64] = 'E';
                        if (i56 < 0) {
                            cArr[i65] = c10;
                            i56 = -i56;
                            i65 = i64 + 2;
                        }
                        if (i56 >= 10) {
                            cArr[i65] = (char) ((i56 / 10) + 48);
                            i65++;
                        }
                        i23 = i65 + 1;
                        cArr[i65] = (char) ((i56 % 10) + 48);
                    } else if (i56 < 0) {
                        int i66 = i22 + 1;
                        cArr[i22] = c11;
                        int i67 = i22 + 2;
                        cArr[i66] = '.';
                        int i68 = -1;
                        while (i68 > i56) {
                            cArr[i67] = c11;
                            i68--;
                            i67++;
                        }
                        int i69 = i67;
                        for (int i70 = 0; i70 < i61; i70++) {
                            cArr[((i67 + i61) - i70) - 1] = (char) ((i60 % 10) + 48);
                            i60 /= 10;
                            i69++;
                        }
                        i23 = i69;
                    } else if (i55 >= i61) {
                        for (int i71 = 0; i71 < i61; i71++) {
                            cArr[((i22 + i61) - i71) - 1] = (char) ((i60 % 10) + 48);
                            i60 /= 10;
                        }
                        int i72 = i22 + i61;
                        while (i61 < i55) {
                            cArr[i72] = c11;
                            i61++;
                            i72++;
                        }
                        int i73 = i72 + 1;
                        cArr[i72] = '.';
                        i23 = i72 + 2;
                        cArr[i73] = c11;
                    } else {
                        int i74 = i22 + 1;
                        for (int i75 = 0; i75 < i61; i75++) {
                            if ((i61 - i75) - 1 == i56) {
                                cArr[((i74 + i61) - i75) - 1] = '.';
                                i74--;
                            }
                            cArr[((i74 + i61) - i75) - 1] = (char) ((i60 % 10) + 48);
                            i60 /= 10;
                        }
                        i23 = i22 + i61 + 1;
                    }
                    return i23 - i9;
                }
            }
            return i29 - i9;
        }
        return i30 - i9;
    }
}
