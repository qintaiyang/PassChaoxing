package com.alibaba.fastjson2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3845b {

    /* renamed from: C */
    public static final int f7747C;

    /* renamed from: D */
    public static final int f7748D;

    /* renamed from: E */
    public static final /* synthetic */ boolean f7749E = false;

    /* renamed from: a */
    public static final int f7750a = 53;

    /* renamed from: b */
    public static final int f7751b = 1023;

    /* renamed from: c */
    public static final long f7752c = Long.MIN_VALUE;

    /* renamed from: d */
    public static final long f7753d = 9218868437227405312L;

    /* renamed from: e */
    public static final long f7754e = 4503599627370495L;

    /* renamed from: f */
    public static final int f7755f = 24;

    /* renamed from: g */
    public static final int f7756g = 127;

    /* renamed from: h */
    public static final int f7757h = 8388607;

    /* renamed from: i */
    public static final int f7758i = 2139095040;

    /* renamed from: j */
    public static final int f7759j = Integer.MIN_VALUE;

    /* renamed from: k */
    public static final int f7760k = 52;

    /* renamed from: l */
    public static final long f7761l = 4503599627370496L;

    /* renamed from: m */
    public static final int f7762m = 15;

    /* renamed from: n */
    public static final int f7763n = 308;

    /* renamed from: o */
    public static final int f7764o = -324;

    /* renamed from: p */
    public static final int f7765p = 1100;

    /* renamed from: q */
    public static final int f7766q = 23;

    /* renamed from: r */
    public static final int f7767r = 8388608;

    /* renamed from: s */
    public static final int f7768s = 7;

    /* renamed from: t */
    public static final int f7769t = 38;

    /* renamed from: u */
    public static final int f7770u = -45;

    /* renamed from: v */
    public static final int f7771v = 200;

    /* renamed from: w */
    public static final int f7772w = 9;

    /* renamed from: x */
    public static final int f7773x = 324;

    /* renamed from: y */
    public static final double[] f7774y = {1.0d, 10.0d, 100.0d, 1000.0d, 10000.0d, 100000.0d, 1000000.0d, 1.0E7d, 1.0E8d, 1.0E9d, 1.0E10d, 1.0E11d, 1.0E12d, 1.0E13d, 1.0E14d, 1.0E15d, 1.0E16d, 1.0E17d, 1.0E18d, 1.0E19d, 1.0E20d, 1.0E21d, 1.0E22d};

    /* renamed from: z */
    public static final float[] f7775z = {1.0f, 10.0f, 100.0f, 1000.0f, 10000.0f, 100000.0f, 1000000.0f, 1.0E7f, 1.0E8f, 1.0E9f, 1.0E10f};

    /* renamed from: A */
    public static final double[] f7745A = {1.0E16d, 1.0E32d, 1.0E64d, 1.0E128d, 1.0E256d};

    /* renamed from: B */
    public static final double[] f7746B = {1.0E-16d, 1.0E-32d, 1.0E-64d, 1.0E-128d, 1.0E-256d};

    static {
        f7747C = r0.length - 1;
        f7748D = r1.length - 1;
    }

    /* renamed from: a */
    public static double m10398a(boolean z11, int i11, char[] cArr, int i12) {
        int i13;
        long j11;
        int i14;
        int i15;
        C3841a c3841aM10392q;
        boolean z12;
        int iMin = Math.min(i12, 16);
        int i16 = cArr[0] - '0';
        int iMin2 = Math.min(iMin, 9);
        for (int i17 = 1; i17 < iMin2; i17++) {
            i16 = ((i16 * 10) + cArr[i17]) - 48;
        }
        long j12 = i16;
        while (iMin2 < iMin) {
            j12 = (j12 * 10) + (cArr[iMin2] - '0');
            iMin2++;
        }
        double d11 = j12;
        int i18 = i11 - iMin;
        if (i12 <= 15) {
            if (i18 == 0 || d11 == 0.0d) {
                return z11 ? -d11 : d11;
            }
            if (i18 >= 0) {
                int i19 = f7747C;
                if (i18 <= i19) {
                    double d12 = d11 * f7774y[i18];
                    return z11 ? -d12 : d12;
                }
                int i21 = 15 - iMin;
                if (i18 <= i19 + i21) {
                    double[] dArr = f7774y;
                    double d13 = d11 * dArr[i21] * dArr[i18 - i21];
                    return z11 ? -d13 : d13;
                }
            } else if (i18 >= (-f7747C)) {
                double d14 = d11 / f7774y[-i18];
                return z11 ? -d14 : d14;
            }
        }
        if (i18 > 0) {
            if (i11 > 309) {
                return z11 ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY;
            }
            int i22 = i18 & 15;
            if (i22 != 0) {
                d11 *= f7774y[i22];
            }
            int i23 = i18 >> 4;
            if (i23 != 0) {
                int i24 = 0;
                while (i23 > 1) {
                    if ((i23 & 1) != 0) {
                        d11 *= f7745A[i24];
                    }
                    i24++;
                    i23 >>= 1;
                }
                double[] dArr2 = f7745A;
                double d15 = dArr2[i24] * d11;
                if (!Double.isInfinite(d15)) {
                    d11 = d15;
                } else {
                    if (Double.isInfinite((d11 / 2.0d) * dArr2[i24])) {
                        return z11 ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY;
                    }
                    d11 = Double.MAX_VALUE;
                }
            }
        } else if (i18 < 0) {
            int i25 = -i18;
            if (i11 < -325) {
                return z11 ? -0.0d : 0.0d;
            }
            int i26 = i25 & 15;
            if (i26 != 0) {
                d11 /= f7774y[i26];
            }
            int i27 = i25 >> 4;
            if (i27 != 0) {
                int i28 = 0;
                while (i27 > 1) {
                    if ((i27 & 1) != 0) {
                        d11 *= f7746B[i28];
                    }
                    i28++;
                    i27 >>= 1;
                }
                double d16 = f7746B[i28];
                double d17 = d11 * d16;
                if (d17 != 0.0d) {
                    d11 = d17;
                } else {
                    if (d11 * 2.0d * d16 == 0.0d) {
                        return z11 ? -0.0d : 0.0d;
                    }
                    d11 = Double.MIN_VALUE;
                }
            }
        }
        double d18 = d11;
        if (i12 > 1100) {
            cArr[1100] = '1';
            i13 = 1101;
        } else {
            i13 = i12;
        }
        C3841a c3841a = new C3841a(j12, cArr, iMin, i13);
        int i29 = i11 - i13;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d18);
        int iMax = Math.max(0, -i29);
        int iMax2 = Math.max(0, i29);
        C3841a c3841aM10391p = c3841a.m10391p(iMax2, 0);
        c3841aM10391p.m10387i();
        C3841a c3841aM10386g = null;
        int i31 = 0;
        while (true) {
            int i32 = (int) (jDoubleToRawLongBits >>> 52);
            long j13 = f7754e & jDoubleToRawLongBits;
            if (i32 > 0) {
                j11 = j13 | 4503599627370496L;
            } else {
                int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j13) - 11;
                j11 = j13 << iNumberOfLeadingZeros;
                i32 = 1 - iNumberOfLeadingZeros;
            }
            int i33 = i32 - 1023;
            int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j11);
            long j14 = j11 >>> iNumberOfTrailingZeros;
            int i34 = (i32 - 1075) + iNumberOfTrailingZeros;
            int i35 = 53 - iNumberOfTrailingZeros;
            if (i34 >= 0) {
                i15 = iMax + i34;
                i14 = iMax2;
            } else {
                i14 = iMax2 - i34;
                i15 = iMax;
            }
            int i36 = i33 <= -1023 ? i33 + iNumberOfTrailingZeros + 1023 : iNumberOfTrailingZeros + 1;
            int i37 = i15 + i36;
            int i38 = i14 + i36;
            int iMin3 = Math.min(i37, Math.min(i38, i15));
            int i39 = i38 - iMin3;
            int i41 = i15 - iMin3;
            C3841a c3841aM10382t = C3841a.m10382t(j14, iMax, i37 - iMin3);
            if (c3841aM10386g == null || i31 != i39) {
                c3841aM10386g = c3841aM10391p.m10386g(i39);
                i31 = i39;
            }
            int iM10383d = c3841aM10382t.m10383d(c3841aM10386g);
            if (iM10383d <= 0) {
                if (iM10383d >= 0) {
                    break;
                }
                c3841aM10392q = c3841aM10386g.m10392q(c3841aM10382t);
                z12 = false;
            } else {
                c3841aM10392q = c3841aM10382t.m10385f(c3841aM10386g);
                if (i35 != 1 || i34 <= -1022 || i41 - 1 >= 0) {
                    z12 = true;
                } else {
                    c3841aM10392q = c3841aM10392q.m10386g(1);
                    z12 = true;
                    i41 = 0;
                }
            }
            int iM10384e = c3841aM10392q.m10384e(iMax, i41);
            if (iM10384e < 0) {
                break;
            }
            if (iM10384e != 0) {
                jDoubleToRawLongBits += z12 ? -1L : 1L;
                if (jDoubleToRawLongBits == 0 || jDoubleToRawLongBits == f7753d) {
                    break;
                }
            } else if ((jDoubleToRawLongBits & 1) != 0) {
                jDoubleToRawLongBits += z12 ? -1L : 1L;
            }
        }
        if (z11) {
            jDoubleToRawLongBits |= Long.MIN_VALUE;
        }
        return Double.longBitsToDouble(jDoubleToRawLongBits);
    }

    /* renamed from: b */
    public static float m10399b(boolean z11, int i11, char[] cArr, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        C3841a c3841aM10392q;
        boolean z12;
        int i17 = 8;
        int iMin = Math.min(i12, 8);
        int i18 = cArr[0] - '0';
        for (int i19 = 1; i19 < iMin; i19++) {
            i18 = ((i18 * 10) + cArr[i19]) - 48;
        }
        float f11 = i18;
        int i21 = i11 - iMin;
        if (i12 <= 7) {
            if (i21 == 0 || f11 == 0.0f) {
                return z11 ? -f11 : f11;
            }
            if (i21 >= 0) {
                int i22 = f7748D;
                if (i21 <= i22) {
                    float f12 = f11 * f7775z[i21];
                    return z11 ? -f12 : f12;
                }
                int i23 = 7 - iMin;
                if (i21 <= i22 + i23) {
                    float[] fArr = f7775z;
                    float f13 = f11 * fArr[i23] * fArr[i21 - i23];
                    return z11 ? -f13 : f13;
                }
            } else if (i21 >= (-f7748D)) {
                float f14 = f11 / f7775z[-i21];
                return z11 ? -f14 : f14;
            }
        } else if (i11 >= i12 && i12 + i11 <= 15) {
            long j11 = i18;
            while (iMin < i12) {
                j11 = (j11 * 10) + (cArr[iMin] - '0');
                iMin++;
            }
            float f15 = (float) (j11 * f7774y[i11 - i12]);
            return z11 ? -f15 : f15;
        }
        double d11 = f11;
        if (i21 > 0) {
            if (i11 > 39) {
                return z11 ? Float.NEGATIVE_INFINITY : Float.POSITIVE_INFINITY;
            }
            int i24 = i21 & 15;
            if (i24 != 0) {
                d11 *= f7774y[i24];
            }
            int i25 = i21 >> 4;
            if (i25 != 0) {
                int i26 = 0;
                while (i25 > 0) {
                    if ((i25 & 1) != 0) {
                        d11 *= f7745A[i26];
                    }
                    i26++;
                    i25 >>= 1;
                }
            }
        } else if (i21 < 0) {
            int i27 = -i21;
            if (i11 < -46) {
                return z11 ? -0.0f : 0.0f;
            }
            int i28 = i27 & 15;
            if (i28 != 0) {
                d11 /= f7774y[i28];
            }
            int i29 = i27 >> 4;
            if (i29 != 0) {
                int i31 = 0;
                while (i29 > 0) {
                    if ((i29 & 1) != 0) {
                        d11 *= f7746B[i31];
                    }
                    i31++;
                    i29 >>= 1;
                }
            }
        }
        float fMax = Math.max(Float.MIN_VALUE, Math.min(Float.MAX_VALUE, (float) d11));
        if (i12 > 200) {
            cArr[200] = '1';
            i13 = 201;
        } else {
            i13 = i12;
        }
        C3841a c3841a = new C3841a(i18, cArr, iMin, i13);
        int i32 = i11 - i13;
        int iFloatToRawIntBits = Float.floatToRawIntBits(fMax);
        int iMax = Math.max(0, -i32);
        int iMax2 = Math.max(0, i32);
        C3841a c3841aM10391p = c3841a.m10391p(iMax2, 0);
        c3841aM10391p.m10387i();
        C3841a c3841aM10386g = null;
        int i33 = 0;
        while (true) {
            int i34 = iFloatToRawIntBits >>> 23;
            int i35 = 8388607 & iFloatToRawIntBits;
            if (i34 > 0) {
                i14 = i35 | 8388608;
            } else {
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i35) - i17;
                i14 = i35 << iNumberOfLeadingZeros;
                i34 = 1 - iNumberOfLeadingZeros;
            }
            int i36 = i34 - 127;
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i14);
            int i37 = i14 >>> iNumberOfTrailingZeros;
            int i38 = (i34 - 150) + iNumberOfTrailingZeros;
            int i39 = 24 - iNumberOfTrailingZeros;
            if (i38 >= 0) {
                i16 = iMax + i38;
                i15 = iMax2;
            } else {
                i15 = iMax2 - i38;
                i16 = iMax;
            }
            int i41 = i36 <= -127 ? i36 + iNumberOfTrailingZeros + 127 : iNumberOfTrailingZeros + 1;
            int i42 = i16 + i41;
            int i43 = i15 + i41;
            int iMin2 = Math.min(i42, Math.min(i43, i16));
            int i44 = i43 - iMin2;
            int i45 = i16 - iMin2;
            C3841a c3841aM10382t = C3841a.m10382t(i37, iMax, i42 - iMin2);
            if (c3841aM10386g == null || i33 != i44) {
                c3841aM10386g = c3841aM10391p.m10386g(i44);
                i33 = i44;
            }
            int iM10383d = c3841aM10382t.m10383d(c3841aM10386g);
            if (iM10383d <= 0) {
                if (iM10383d >= 0) {
                    break;
                }
                c3841aM10392q = c3841aM10386g.m10392q(c3841aM10382t);
                z12 = false;
            } else {
                c3841aM10392q = c3841aM10382t.m10385f(c3841aM10386g);
                if (i39 != 1 || i38 <= -126 || i45 - 1 >= 0) {
                    z12 = true;
                } else {
                    c3841aM10392q = c3841aM10392q.m10386g(1);
                    z12 = true;
                    i45 = 0;
                }
            }
            int iM10384e = c3841aM10392q.m10384e(iMax, i45);
            if (iM10384e < 0) {
                break;
            }
            if (iM10384e != 0) {
                iFloatToRawIntBits += z12 ? -1 : 1;
                if (iFloatToRawIntBits == 0 || iFloatToRawIntBits == 2139095040) {
                    break;
                }
                i17 = 8;
            } else if ((iFloatToRawIntBits & 1) != 0) {
                iFloatToRawIntBits += z12 ? -1 : 1;
            }
        }
        if (z11) {
            iFloatToRawIntBits |= Integer.MIN_VALUE;
        }
        return Float.intBitsToFloat(iFloatToRawIntBits);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002e A[Catch: StringIndexOutOfBoundsException -> 0x0119, TRY_ENTER, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0119, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002e, B:17:0x0032, B:24:0x0041, B:20:0x0039, B:22:0x003d, B:25:0x0046, B:26:0x004b, B:30:0x0053, B:33:0x005b, B:44:0x0083, B:36:0x006a, B:40:0x007b, B:42:0x007f, B:45:0x008a, B:46:0x008f, B:47:0x0090, B:54:0x009d, B:57:0x00a3, B:63:0x00b1, B:76:0x00d6, B:79:0x00e2, B:81:0x00ed, B:85:0x00f6, B:90:0x0102, B:95:0x010b, B:86:0x00fa, B:70:0x00c2, B:55:0x009f, B:10:0x001b, B:97:0x0110, B:98:0x0118), top: B:102:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0053 A[Catch: StringIndexOutOfBoundsException -> 0x0119, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0119, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002e, B:17:0x0032, B:24:0x0041, B:20:0x0039, B:22:0x003d, B:25:0x0046, B:26:0x004b, B:30:0x0053, B:33:0x005b, B:44:0x0083, B:36:0x006a, B:40:0x007b, B:42:0x007f, B:45:0x008a, B:46:0x008f, B:47:0x0090, B:54:0x009d, B:57:0x00a3, B:63:0x00b1, B:76:0x00d6, B:79:0x00e2, B:81:0x00ed, B:85:0x00f6, B:90:0x0102, B:95:0x010b, B:86:0x00fa, B:70:0x00c2, B:55:0x009f, B:10:0x001b, B:97:0x0110, B:98:0x0118), top: B:102:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009d A[Catch: StringIndexOutOfBoundsException -> 0x0119, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0119, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002e, B:17:0x0032, B:24:0x0041, B:20:0x0039, B:22:0x003d, B:25:0x0046, B:26:0x004b, B:30:0x0053, B:33:0x005b, B:44:0x0083, B:36:0x006a, B:40:0x007b, B:42:0x007f, B:45:0x008a, B:46:0x008f, B:47:0x0090, B:54:0x009d, B:57:0x00a3, B:63:0x00b1, B:76:0x00d6, B:79:0x00e2, B:81:0x00ed, B:85:0x00f6, B:90:0x0102, B:95:0x010b, B:86:0x00fa, B:70:0x00c2, B:55:0x009f, B:10:0x001b, B:97:0x0110, B:98:0x0118), top: B:102:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009f A[Catch: StringIndexOutOfBoundsException -> 0x0119, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0119, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002e, B:17:0x0032, B:24:0x0041, B:20:0x0039, B:22:0x003d, B:25:0x0046, B:26:0x004b, B:30:0x0053, B:33:0x005b, B:44:0x0083, B:36:0x006a, B:40:0x007b, B:42:0x007f, B:45:0x008a, B:46:0x008f, B:47:0x0090, B:54:0x009d, B:57:0x00a3, B:63:0x00b1, B:76:0x00d6, B:79:0x00e2, B:81:0x00ed, B:85:0x00f6, B:90:0x0102, B:95:0x010b, B:86:0x00fa, B:70:0x00c2, B:55:0x009f, B:10:0x001b, B:97:0x0110, B:98:0x0118), top: B:102:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fa A[Catch: StringIndexOutOfBoundsException -> 0x0119, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0119, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002e, B:17:0x0032, B:24:0x0041, B:20:0x0039, B:22:0x003d, B:25:0x0046, B:26:0x004b, B:30:0x0053, B:33:0x005b, B:44:0x0083, B:36:0x006a, B:40:0x007b, B:42:0x007f, B:45:0x008a, B:46:0x008f, B:47:0x0090, B:54:0x009d, B:57:0x00a3, B:63:0x00b1, B:76:0x00d6, B:79:0x00e2, B:81:0x00ed, B:85:0x00f6, B:90:0x0102, B:95:0x010b, B:86:0x00fa, B:70:0x00c2, B:55:0x009f, B:10:0x001b, B:97:0x0110, B:98:0x0118), top: B:102:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0108 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010b A[Catch: StringIndexOutOfBoundsException -> 0x0119, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0119, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002e, B:17:0x0032, B:24:0x0041, B:20:0x0039, B:22:0x003d, B:25:0x0046, B:26:0x004b, B:30:0x0053, B:33:0x005b, B:44:0x0083, B:36:0x006a, B:40:0x007b, B:42:0x007f, B:45:0x008a, B:46:0x008f, B:47:0x0090, B:54:0x009d, B:57:0x00a3, B:63:0x00b1, B:76:0x00d6, B:79:0x00e2, B:81:0x00ed, B:85:0x00f6, B:90:0x0102, B:95:0x010b, B:86:0x00fa, B:70:0x00c2, B:55:0x009f, B:10:0x001b, B:97:0x0110, B:98:0x0118), top: B:102:0x0008 }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static double m10400c(byte[] bArr, int i11, int i12) throws NumberFormatException {
        boolean z11;
        int i13;
        boolean z12;
        int i14;
        boolean z13;
        int i15;
        int i16;
        int i17;
        boolean z14;
        boolean z15;
        byte b11;
        int i18;
        int i19;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25 = i11 + i12;
        if (i12 == 0) {
            throw new NumberFormatException("empty String");
        }
        byte b12 = bArr[i11];
        if (b12 == 43) {
            z11 = false;
        } else {
            if (b12 != 45) {
                i13 = i11;
                z11 = false;
                z12 = false;
                char[] cArr = new char[i12];
                i14 = 0;
                z13 = false;
                i15 = 0;
                while (i13 < i25) {
                    byte b13 = bArr[i13];
                    if (b13 != 48) {
                        if (b13 != 46) {
                            break;
                        }
                        if (z13) {
                            throw new NumberFormatException("multiple points");
                        }
                        int i26 = i13 - i11;
                        if (z12) {
                            i26--;
                        }
                        i15 = i26;
                        z13 = true;
                    } else {
                        i14++;
                    }
                    i13++;
                }
                int i27 = 0;
                i16 = 0;
                while (i13 < i25) {
                    byte b14 = bArr[i13];
                    if (b14 >= 49 && b14 <= 57) {
                        cArr[i27] = (char) b14;
                        i27++;
                        i16 = 0;
                    } else if (b14 != 48) {
                        if (b14 != 46) {
                            break;
                        }
                        if (z13) {
                            throw new NumberFormatException("multiple points");
                        }
                        int i28 = i13 - i11;
                        if (z12) {
                            i28--;
                        }
                        i15 = i28;
                        z13 = true;
                    } else {
                        cArr[i27] = (char) b14;
                        i16++;
                        i27++;
                    }
                    i13++;
                }
                i17 = i27 - i16;
                z14 = i17 != 0;
                if (z14 || i14 != 0) {
                    int i29 = !z13 ? i15 - i14 : i17 + i16;
                    if (i13 < i25 || !((b11 = bArr[i13]) == 101 || b11 == 69)) {
                        z15 = z14;
                    } else {
                        int i31 = i13 + 1;
                        byte b15 = bArr[i31];
                        if (b15 == 43) {
                            i18 = 1;
                        } else if (b15 != 45) {
                            i19 = 1;
                            i21 = i31;
                            i22 = 0;
                            boolean z16 = false;
                            while (true) {
                                if (i21 < i25) {
                                    z15 = z14;
                                    break;
                                }
                                if (i22 >= 214748364) {
                                    z16 = true;
                                }
                                i23 = i21 + 1;
                                i24 = bArr[i21];
                                z15 = z14;
                                if (i24 < 48 || i24 > 57) {
                                    break;
                                }
                                i22 = (i22 * 10) + (i24 - 48);
                                i21 = i23;
                                z14 = z15;
                            }
                            int i32 = i17 + f7773x + i16;
                            i29 = (!z16 || i22 > i32) ? i19 * i32 : i29 + (i19 * i22);
                            if (i21 != i31) {
                                i13 = i21;
                            }
                        } else {
                            i18 = -1;
                        }
                        int i33 = i13 + 2;
                        i19 = i18;
                        i31 = i33;
                        i21 = i31;
                        i22 = 0;
                        boolean z162 = false;
                        while (true) {
                            if (i21 < i25) {
                            }
                            i22 = (i22 * 10) + (i24 - 48);
                            i21 = i23;
                            z14 = z15;
                        }
                        int i322 = i17 + f7773x + i16;
                        if (z162) {
                            if (i21 != i31) {
                            }
                        }
                    }
                    if (i13 < i25 || i13 == i25 - 1) {
                        if (z15) {
                            return m10398a(z11, i29, cArr, i17);
                        }
                        return 0.0d;
                    }
                }
                throw new NumberFormatException("For input string: \"" + new String(bArr, i11, i12) + "\"");
            }
            z11 = true;
        }
        i13 = i11 + 1;
        z12 = true;
        char[] cArr2 = new char[i12];
        i14 = 0;
        z13 = false;
        i15 = 0;
        while (i13 < i25) {
        }
        int i272 = 0;
        i16 = 0;
        while (i13 < i25) {
        }
        i17 = i272 - i16;
        if (i17 != 0) {
        }
        if (z14) {
            if (!z13) {
            }
            if (i13 < i25) {
                z15 = z14;
                if (i13 < i25) {
                }
                if (z15) {
                }
            }
        }
        throw new NumberFormatException("For input string: \"" + new String(bArr, i11, i12) + "\"");
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x00e9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002e A[Catch: StringIndexOutOfBoundsException -> 0x0117, TRY_ENTER, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0117, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002e, B:17:0x0032, B:24:0x0041, B:20:0x0039, B:22:0x003d, B:25:0x0046, B:26:0x004b, B:30:0x0053, B:33:0x005b, B:44:0x0081, B:36:0x0069, B:40:0x0079, B:42:0x007d, B:45:0x0088, B:46:0x008d, B:47:0x008e, B:54:0x009b, B:57:0x00a1, B:63:0x00af, B:76:0x00d4, B:79:0x00e0, B:81:0x00eb, B:85:0x00f4, B:90:0x0100, B:95:0x0109, B:86:0x00f8, B:70:0x00c0, B:55:0x009d, B:10:0x001b, B:97:0x010e, B:98:0x0116), top: B:102:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0053 A[Catch: StringIndexOutOfBoundsException -> 0x0117, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0117, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002e, B:17:0x0032, B:24:0x0041, B:20:0x0039, B:22:0x003d, B:25:0x0046, B:26:0x004b, B:30:0x0053, B:33:0x005b, B:44:0x0081, B:36:0x0069, B:40:0x0079, B:42:0x007d, B:45:0x0088, B:46:0x008d, B:47:0x008e, B:54:0x009b, B:57:0x00a1, B:63:0x00af, B:76:0x00d4, B:79:0x00e0, B:81:0x00eb, B:85:0x00f4, B:90:0x0100, B:95:0x0109, B:86:0x00f8, B:70:0x00c0, B:55:0x009d, B:10:0x001b, B:97:0x010e, B:98:0x0116), top: B:102:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009b A[Catch: StringIndexOutOfBoundsException -> 0x0117, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0117, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002e, B:17:0x0032, B:24:0x0041, B:20:0x0039, B:22:0x003d, B:25:0x0046, B:26:0x004b, B:30:0x0053, B:33:0x005b, B:44:0x0081, B:36:0x0069, B:40:0x0079, B:42:0x007d, B:45:0x0088, B:46:0x008d, B:47:0x008e, B:54:0x009b, B:57:0x00a1, B:63:0x00af, B:76:0x00d4, B:79:0x00e0, B:81:0x00eb, B:85:0x00f4, B:90:0x0100, B:95:0x0109, B:86:0x00f8, B:70:0x00c0, B:55:0x009d, B:10:0x001b, B:97:0x010e, B:98:0x0116), top: B:102:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009d A[Catch: StringIndexOutOfBoundsException -> 0x0117, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0117, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002e, B:17:0x0032, B:24:0x0041, B:20:0x0039, B:22:0x003d, B:25:0x0046, B:26:0x004b, B:30:0x0053, B:33:0x005b, B:44:0x0081, B:36:0x0069, B:40:0x0079, B:42:0x007d, B:45:0x0088, B:46:0x008d, B:47:0x008e, B:54:0x009b, B:57:0x00a1, B:63:0x00af, B:76:0x00d4, B:79:0x00e0, B:81:0x00eb, B:85:0x00f4, B:90:0x0100, B:95:0x0109, B:86:0x00f8, B:70:0x00c0, B:55:0x009d, B:10:0x001b, B:97:0x010e, B:98:0x0116), top: B:102:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f8 A[Catch: StringIndexOutOfBoundsException -> 0x0117, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0117, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002e, B:17:0x0032, B:24:0x0041, B:20:0x0039, B:22:0x003d, B:25:0x0046, B:26:0x004b, B:30:0x0053, B:33:0x005b, B:44:0x0081, B:36:0x0069, B:40:0x0079, B:42:0x007d, B:45:0x0088, B:46:0x008d, B:47:0x008e, B:54:0x009b, B:57:0x00a1, B:63:0x00af, B:76:0x00d4, B:79:0x00e0, B:81:0x00eb, B:85:0x00f4, B:90:0x0100, B:95:0x0109, B:86:0x00f8, B:70:0x00c0, B:55:0x009d, B:10:0x001b, B:97:0x010e, B:98:0x0116), top: B:102:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0106 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0109 A[Catch: StringIndexOutOfBoundsException -> 0x0117, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0117, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002e, B:17:0x0032, B:24:0x0041, B:20:0x0039, B:22:0x003d, B:25:0x0046, B:26:0x004b, B:30:0x0053, B:33:0x005b, B:44:0x0081, B:36:0x0069, B:40:0x0079, B:42:0x007d, B:45:0x0088, B:46:0x008d, B:47:0x008e, B:54:0x009b, B:57:0x00a1, B:63:0x00af, B:76:0x00d4, B:79:0x00e0, B:81:0x00eb, B:85:0x00f4, B:90:0x0100, B:95:0x0109, B:86:0x00f8, B:70:0x00c0, B:55:0x009d, B:10:0x001b, B:97:0x010e, B:98:0x0116), top: B:102:0x0008 }] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static double m10401d(char[] cArr, int i11, int i12) throws NumberFormatException {
        boolean z11;
        int i13;
        boolean z12;
        int i14;
        boolean z13;
        int i15;
        int i16;
        int i17;
        boolean z14;
        boolean z15;
        char c11;
        int i18;
        int i19;
        int i21;
        int i22;
        int i23;
        char c12;
        int i24 = i11 + i12;
        if (i12 == 0) {
            throw new NumberFormatException("empty String");
        }
        char c13 = cArr[i11];
        if (c13 == '+') {
            z11 = false;
        } else {
            if (c13 != '-') {
                i13 = i11;
                z11 = false;
                z12 = false;
                char[] cArr2 = new char[i12];
                i14 = 0;
                z13 = false;
                i15 = 0;
                while (i13 < i24) {
                    char c14 = cArr[i13];
                    if (c14 != '0') {
                        if (c14 != '.') {
                            break;
                        }
                        if (z13) {
                            throw new NumberFormatException("multiple points");
                        }
                        int i25 = i13 - i11;
                        if (z12) {
                            i25--;
                        }
                        i15 = i25;
                        z13 = true;
                    } else {
                        i14++;
                    }
                    i13++;
                }
                int i26 = 0;
                i16 = 0;
                while (i13 < i24) {
                    char c15 = cArr[i13];
                    if (c15 >= '1' && c15 <= '9') {
                        cArr2[i26] = c15;
                        i26++;
                        i16 = 0;
                    } else if (c15 != '0') {
                        if (c15 != '.') {
                            break;
                        }
                        if (z13) {
                            throw new NumberFormatException("multiple points");
                        }
                        int i27 = i13 - i11;
                        if (z12) {
                            i27--;
                        }
                        i15 = i27;
                        z13 = true;
                    } else {
                        cArr2[i26] = c15;
                        i16++;
                        i26++;
                    }
                    i13++;
                }
                i17 = i26 - i16;
                z14 = i17 != 0;
                if (z14 || i14 != 0) {
                    int i28 = !z13 ? i15 - i14 : i17 + i16;
                    if (i13 < i24 || !((c11 = cArr[i13]) == 'e' || c11 == 'E')) {
                        z15 = z14;
                    } else {
                        int i29 = i13 + 1;
                        char c16 = cArr[i29];
                        if (c16 == '+') {
                            i18 = 1;
                        } else if (c16 != '-') {
                            i19 = 1;
                            i21 = i29;
                            i22 = 0;
                            boolean z16 = false;
                            while (true) {
                                if (i21 < i24) {
                                    z15 = z14;
                                    break;
                                }
                                if (i22 >= 214748364) {
                                    z16 = true;
                                }
                                i23 = i21 + 1;
                                c12 = cArr[i21];
                                z15 = z14;
                                if (c12 < '0' || c12 > '9') {
                                    break;
                                }
                                i22 = (i22 * 10) + (c12 - '0');
                                i21 = i23;
                                z14 = z15;
                            }
                            int i31 = i17 + f7773x + i16;
                            i28 = (!z16 || i22 > i31) ? i19 * i31 : i28 + (i19 * i22);
                            if (i21 != i29) {
                                i13 = i21;
                            }
                        } else {
                            i18 = -1;
                        }
                        int i32 = i13 + 2;
                        i19 = i18;
                        i29 = i32;
                        i21 = i29;
                        i22 = 0;
                        boolean z162 = false;
                        while (true) {
                            if (i21 < i24) {
                            }
                            i22 = (i22 * 10) + (c12 - '0');
                            i21 = i23;
                            z14 = z15;
                        }
                        int i312 = i17 + f7773x + i16;
                        if (z162) {
                            if (i21 != i29) {
                            }
                        }
                    }
                    if (i13 < i24 || i13 == i24 - 1) {
                        if (z15) {
                            return m10398a(z11, i28, cArr2, i17);
                        }
                        return 0.0d;
                    }
                }
                throw new NumberFormatException("For input string: \"" + new String(cArr, i11, i12) + "\"");
            }
            z11 = true;
        }
        i13 = i11 + 1;
        z12 = true;
        char[] cArr22 = new char[i12];
        i14 = 0;
        z13 = false;
        i15 = 0;
        while (i13 < i24) {
        }
        int i262 = 0;
        i16 = 0;
        while (i13 < i24) {
        }
        i17 = i262 - i16;
        if (i17 != 0) {
        }
        if (z14) {
            if (!z13) {
            }
            if (i13 < i24) {
                z15 = z14;
                if (i13 < i24) {
                }
                if (z15) {
                }
            }
        }
        throw new NumberFormatException("For input string: \"" + new String(cArr, i11, i12) + "\"");
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002e A[Catch: StringIndexOutOfBoundsException -> 0x0118, TRY_ENTER, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0118, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002e, B:17:0x0032, B:24:0x0041, B:20:0x0039, B:22:0x003d, B:25:0x0046, B:26:0x004b, B:30:0x0053, B:33:0x005b, B:44:0x0083, B:36:0x006a, B:40:0x007b, B:42:0x007f, B:45:0x008a, B:46:0x008f, B:47:0x0090, B:54:0x009d, B:57:0x00a3, B:63:0x00b1, B:76:0x00d6, B:79:0x00e2, B:81:0x00ed, B:85:0x00f6, B:90:0x0102, B:95:0x010a, B:86:0x00fa, B:70:0x00c2, B:55:0x009f, B:10:0x001b, B:97:0x010f, B:98:0x0117), top: B:102:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0053 A[Catch: StringIndexOutOfBoundsException -> 0x0118, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0118, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002e, B:17:0x0032, B:24:0x0041, B:20:0x0039, B:22:0x003d, B:25:0x0046, B:26:0x004b, B:30:0x0053, B:33:0x005b, B:44:0x0083, B:36:0x006a, B:40:0x007b, B:42:0x007f, B:45:0x008a, B:46:0x008f, B:47:0x0090, B:54:0x009d, B:57:0x00a3, B:63:0x00b1, B:76:0x00d6, B:79:0x00e2, B:81:0x00ed, B:85:0x00f6, B:90:0x0102, B:95:0x010a, B:86:0x00fa, B:70:0x00c2, B:55:0x009f, B:10:0x001b, B:97:0x010f, B:98:0x0117), top: B:102:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009d A[Catch: StringIndexOutOfBoundsException -> 0x0118, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0118, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002e, B:17:0x0032, B:24:0x0041, B:20:0x0039, B:22:0x003d, B:25:0x0046, B:26:0x004b, B:30:0x0053, B:33:0x005b, B:44:0x0083, B:36:0x006a, B:40:0x007b, B:42:0x007f, B:45:0x008a, B:46:0x008f, B:47:0x0090, B:54:0x009d, B:57:0x00a3, B:63:0x00b1, B:76:0x00d6, B:79:0x00e2, B:81:0x00ed, B:85:0x00f6, B:90:0x0102, B:95:0x010a, B:86:0x00fa, B:70:0x00c2, B:55:0x009f, B:10:0x001b, B:97:0x010f, B:98:0x0117), top: B:102:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009f A[Catch: StringIndexOutOfBoundsException -> 0x0118, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0118, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002e, B:17:0x0032, B:24:0x0041, B:20:0x0039, B:22:0x003d, B:25:0x0046, B:26:0x004b, B:30:0x0053, B:33:0x005b, B:44:0x0083, B:36:0x006a, B:40:0x007b, B:42:0x007f, B:45:0x008a, B:46:0x008f, B:47:0x0090, B:54:0x009d, B:57:0x00a3, B:63:0x00b1, B:76:0x00d6, B:79:0x00e2, B:81:0x00ed, B:85:0x00f6, B:90:0x0102, B:95:0x010a, B:86:0x00fa, B:70:0x00c2, B:55:0x009f, B:10:0x001b, B:97:0x010f, B:98:0x0117), top: B:102:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fa A[Catch: StringIndexOutOfBoundsException -> 0x0118, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0118, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002e, B:17:0x0032, B:24:0x0041, B:20:0x0039, B:22:0x003d, B:25:0x0046, B:26:0x004b, B:30:0x0053, B:33:0x005b, B:44:0x0083, B:36:0x006a, B:40:0x007b, B:42:0x007f, B:45:0x008a, B:46:0x008f, B:47:0x0090, B:54:0x009d, B:57:0x00a3, B:63:0x00b1, B:76:0x00d6, B:79:0x00e2, B:81:0x00ed, B:85:0x00f6, B:90:0x0102, B:95:0x010a, B:86:0x00fa, B:70:0x00c2, B:55:0x009f, B:10:0x001b, B:97:0x010f, B:98:0x0117), top: B:102:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0108 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010a A[Catch: StringIndexOutOfBoundsException -> 0x0118, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0118, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002e, B:17:0x0032, B:24:0x0041, B:20:0x0039, B:22:0x003d, B:25:0x0046, B:26:0x004b, B:30:0x0053, B:33:0x005b, B:44:0x0083, B:36:0x006a, B:40:0x007b, B:42:0x007f, B:45:0x008a, B:46:0x008f, B:47:0x0090, B:54:0x009d, B:57:0x00a3, B:63:0x00b1, B:76:0x00d6, B:79:0x00e2, B:81:0x00ed, B:85:0x00f6, B:90:0x0102, B:95:0x010a, B:86:0x00fa, B:70:0x00c2, B:55:0x009f, B:10:0x001b, B:97:0x010f, B:98:0x0117), top: B:102:0x0008 }] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float m10402e(byte[] bArr, int i11, int i12) throws NumberFormatException {
        boolean z11;
        int i13;
        boolean z12;
        int i14;
        boolean z13;
        int i15;
        int i16;
        int i17;
        boolean z14;
        boolean z15;
        byte b11;
        int i18;
        int i19;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25 = i11 + i12;
        if (i12 == 0) {
            throw new NumberFormatException("empty String");
        }
        byte b12 = bArr[i11];
        if (b12 == 43) {
            z11 = false;
        } else {
            if (b12 != 45) {
                i13 = i11;
                z11 = false;
                z12 = false;
                char[] cArr = new char[i12];
                i14 = 0;
                z13 = false;
                i15 = 0;
                while (i13 < i25) {
                    byte b13 = bArr[i13];
                    if (b13 != 48) {
                        if (b13 != 46) {
                            break;
                        }
                        if (z13) {
                            throw new NumberFormatException("multiple points");
                        }
                        int i26 = i13 - i11;
                        if (z12) {
                            i26--;
                        }
                        i15 = i26;
                        z13 = true;
                    } else {
                        i14++;
                    }
                    i13++;
                }
                int i27 = 0;
                i16 = 0;
                while (i13 < i25) {
                    byte b14 = bArr[i13];
                    if (b14 >= 49 && b14 <= 57) {
                        cArr[i27] = (char) b14;
                        i27++;
                        i16 = 0;
                    } else if (b14 != 48) {
                        if (b14 != 46) {
                            break;
                        }
                        if (z13) {
                            throw new NumberFormatException("multiple points");
                        }
                        int i28 = i13 - i11;
                        if (z12) {
                            i28--;
                        }
                        i15 = i28;
                        z13 = true;
                    } else {
                        cArr[i27] = (char) b14;
                        i16++;
                        i27++;
                    }
                    i13++;
                }
                i17 = i27 - i16;
                z14 = i17 != 0;
                if (z14 || i14 != 0) {
                    int i29 = !z13 ? i15 - i14 : i17 + i16;
                    if (i13 < i25 || !((b11 = bArr[i13]) == 101 || b11 == 69)) {
                        z15 = z14;
                    } else {
                        int i31 = i13 + 1;
                        byte b15 = bArr[i31];
                        if (b15 == 43) {
                            i18 = 1;
                        } else if (b15 != 45) {
                            i19 = 1;
                            i21 = i31;
                            i22 = 0;
                            boolean z16 = false;
                            while (true) {
                                if (i21 < i25) {
                                    z15 = z14;
                                    break;
                                }
                                if (i22 >= 214748364) {
                                    z16 = true;
                                }
                                i23 = i21 + 1;
                                i24 = bArr[i21];
                                z15 = z14;
                                if (i24 < 48 || i24 > 57) {
                                    break;
                                }
                                i22 = (i22 * 10) + (i24 - 48);
                                i21 = i23;
                                z14 = z15;
                            }
                            int i32 = i17 + f7773x + i16;
                            i29 = (!z16 || i22 > i32) ? i19 * i32 : i29 + (i19 * i22);
                            if (i21 != i31) {
                                i13 = i21;
                            }
                        } else {
                            i18 = -1;
                        }
                        int i33 = i13 + 2;
                        i19 = i18;
                        i31 = i33;
                        i21 = i31;
                        i22 = 0;
                        boolean z162 = false;
                        while (true) {
                            if (i21 < i25) {
                            }
                            i22 = (i22 * 10) + (i24 - 48);
                            i21 = i23;
                            z14 = z15;
                        }
                        int i322 = i17 + f7773x + i16;
                        if (z162) {
                            if (i21 != i31) {
                            }
                        }
                    }
                    if (i13 < i25 || i13 == i25 - 1) {
                        if (z15) {
                            return m10399b(z11, i29, cArr, i17);
                        }
                        return 0.0f;
                    }
                }
                throw new NumberFormatException("For input string: \"" + new String(bArr, i11, i12) + "\"");
            }
            z11 = true;
        }
        i13 = i11 + 1;
        z12 = true;
        char[] cArr2 = new char[i12];
        i14 = 0;
        z13 = false;
        i15 = 0;
        while (i13 < i25) {
        }
        int i272 = 0;
        i16 = 0;
        while (i13 < i25) {
        }
        i17 = i272 - i16;
        if (i17 != 0) {
        }
        if (z14) {
            if (!z13) {
            }
            if (i13 < i25) {
                z15 = z14;
                if (i13 < i25) {
                }
                if (z15) {
                }
            }
        }
        throw new NumberFormatException("For input string: \"" + new String(bArr, i11, i12) + "\"");
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x00e9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002e A[Catch: StringIndexOutOfBoundsException -> 0x0116, TRY_ENTER, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0116, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002e, B:17:0x0032, B:24:0x0041, B:20:0x0039, B:22:0x003d, B:25:0x0046, B:26:0x004b, B:30:0x0053, B:33:0x005b, B:44:0x0081, B:36:0x0069, B:40:0x0079, B:42:0x007d, B:45:0x0088, B:46:0x008d, B:47:0x008e, B:54:0x009b, B:57:0x00a1, B:63:0x00af, B:76:0x00d4, B:79:0x00e0, B:81:0x00eb, B:85:0x00f4, B:90:0x0100, B:95:0x0108, B:86:0x00f8, B:70:0x00c0, B:55:0x009d, B:10:0x001b, B:97:0x010d, B:98:0x0115), top: B:102:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0053 A[Catch: StringIndexOutOfBoundsException -> 0x0116, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0116, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002e, B:17:0x0032, B:24:0x0041, B:20:0x0039, B:22:0x003d, B:25:0x0046, B:26:0x004b, B:30:0x0053, B:33:0x005b, B:44:0x0081, B:36:0x0069, B:40:0x0079, B:42:0x007d, B:45:0x0088, B:46:0x008d, B:47:0x008e, B:54:0x009b, B:57:0x00a1, B:63:0x00af, B:76:0x00d4, B:79:0x00e0, B:81:0x00eb, B:85:0x00f4, B:90:0x0100, B:95:0x0108, B:86:0x00f8, B:70:0x00c0, B:55:0x009d, B:10:0x001b, B:97:0x010d, B:98:0x0115), top: B:102:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009b A[Catch: StringIndexOutOfBoundsException -> 0x0116, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0116, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002e, B:17:0x0032, B:24:0x0041, B:20:0x0039, B:22:0x003d, B:25:0x0046, B:26:0x004b, B:30:0x0053, B:33:0x005b, B:44:0x0081, B:36:0x0069, B:40:0x0079, B:42:0x007d, B:45:0x0088, B:46:0x008d, B:47:0x008e, B:54:0x009b, B:57:0x00a1, B:63:0x00af, B:76:0x00d4, B:79:0x00e0, B:81:0x00eb, B:85:0x00f4, B:90:0x0100, B:95:0x0108, B:86:0x00f8, B:70:0x00c0, B:55:0x009d, B:10:0x001b, B:97:0x010d, B:98:0x0115), top: B:102:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009d A[Catch: StringIndexOutOfBoundsException -> 0x0116, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0116, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002e, B:17:0x0032, B:24:0x0041, B:20:0x0039, B:22:0x003d, B:25:0x0046, B:26:0x004b, B:30:0x0053, B:33:0x005b, B:44:0x0081, B:36:0x0069, B:40:0x0079, B:42:0x007d, B:45:0x0088, B:46:0x008d, B:47:0x008e, B:54:0x009b, B:57:0x00a1, B:63:0x00af, B:76:0x00d4, B:79:0x00e0, B:81:0x00eb, B:85:0x00f4, B:90:0x0100, B:95:0x0108, B:86:0x00f8, B:70:0x00c0, B:55:0x009d, B:10:0x001b, B:97:0x010d, B:98:0x0115), top: B:102:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f8 A[Catch: StringIndexOutOfBoundsException -> 0x0116, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0116, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002e, B:17:0x0032, B:24:0x0041, B:20:0x0039, B:22:0x003d, B:25:0x0046, B:26:0x004b, B:30:0x0053, B:33:0x005b, B:44:0x0081, B:36:0x0069, B:40:0x0079, B:42:0x007d, B:45:0x0088, B:46:0x008d, B:47:0x008e, B:54:0x009b, B:57:0x00a1, B:63:0x00af, B:76:0x00d4, B:79:0x00e0, B:81:0x00eb, B:85:0x00f4, B:90:0x0100, B:95:0x0108, B:86:0x00f8, B:70:0x00c0, B:55:0x009d, B:10:0x001b, B:97:0x010d, B:98:0x0115), top: B:102:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0106 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0108 A[Catch: StringIndexOutOfBoundsException -> 0x0116, TryCatch #0 {StringIndexOutOfBoundsException -> 0x0116, blocks: (B:4:0x000a, B:11:0x001e, B:15:0x002e, B:17:0x0032, B:24:0x0041, B:20:0x0039, B:22:0x003d, B:25:0x0046, B:26:0x004b, B:30:0x0053, B:33:0x005b, B:44:0x0081, B:36:0x0069, B:40:0x0079, B:42:0x007d, B:45:0x0088, B:46:0x008d, B:47:0x008e, B:54:0x009b, B:57:0x00a1, B:63:0x00af, B:76:0x00d4, B:79:0x00e0, B:81:0x00eb, B:85:0x00f4, B:90:0x0100, B:95:0x0108, B:86:0x00f8, B:70:0x00c0, B:55:0x009d, B:10:0x001b, B:97:0x010d, B:98:0x0115), top: B:102:0x0008 }] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float m10403f(char[] cArr, int i11, int i12) throws NumberFormatException {
        boolean z11;
        int i13;
        boolean z12;
        int i14;
        boolean z13;
        int i15;
        int i16;
        int i17;
        boolean z14;
        boolean z15;
        char c11;
        int i18;
        int i19;
        int i21;
        int i22;
        int i23;
        char c12;
        int i24 = i11 + i12;
        if (i12 == 0) {
            throw new NumberFormatException("empty String");
        }
        char c13 = cArr[i11];
        if (c13 == '+') {
            z11 = false;
        } else {
            if (c13 != '-') {
                i13 = i11;
                z11 = false;
                z12 = false;
                char[] cArr2 = new char[i12];
                i14 = 0;
                z13 = false;
                i15 = 0;
                while (i13 < i24) {
                    char c14 = cArr[i13];
                    if (c14 != '0') {
                        if (c14 != '.') {
                            break;
                        }
                        if (z13) {
                            throw new NumberFormatException("multiple points");
                        }
                        int i25 = i13 - i11;
                        if (z12) {
                            i25--;
                        }
                        i15 = i25;
                        z13 = true;
                    } else {
                        i14++;
                    }
                    i13++;
                }
                int i26 = 0;
                i16 = 0;
                while (i13 < i24) {
                    char c15 = cArr[i13];
                    if (c15 >= '1' && c15 <= '9') {
                        cArr2[i26] = c15;
                        i26++;
                        i16 = 0;
                    } else if (c15 != '0') {
                        if (c15 != '.') {
                            break;
                        }
                        if (z13) {
                            throw new NumberFormatException("multiple points");
                        }
                        int i27 = i13 - i11;
                        if (z12) {
                            i27--;
                        }
                        i15 = i27;
                        z13 = true;
                    } else {
                        cArr2[i26] = c15;
                        i16++;
                        i26++;
                    }
                    i13++;
                }
                i17 = i26 - i16;
                z14 = i17 != 0;
                if (z14 || i14 != 0) {
                    int i28 = !z13 ? i15 - i14 : i17 + i16;
                    if (i13 < i24 || !((c11 = cArr[i13]) == 'e' || c11 == 'E')) {
                        z15 = z14;
                    } else {
                        int i29 = i13 + 1;
                        char c16 = cArr[i29];
                        if (c16 == '+') {
                            i18 = 1;
                        } else if (c16 != '-') {
                            i19 = 1;
                            i21 = i29;
                            i22 = 0;
                            boolean z16 = false;
                            while (true) {
                                if (i21 < i24) {
                                    z15 = z14;
                                    break;
                                }
                                if (i22 >= 214748364) {
                                    z16 = true;
                                }
                                i23 = i21 + 1;
                                c12 = cArr[i21];
                                z15 = z14;
                                if (c12 < '0' || c12 > '9') {
                                    break;
                                }
                                i22 = (i22 * 10) + (c12 - '0');
                                i21 = i23;
                                z14 = z15;
                            }
                            int i31 = i17 + f7773x + i16;
                            i28 = (!z16 || i22 > i31) ? i19 * i31 : i28 + (i19 * i22);
                            if (i21 != i29) {
                                i13 = i21;
                            }
                        } else {
                            i18 = -1;
                        }
                        int i32 = i13 + 2;
                        i19 = i18;
                        i29 = i32;
                        i21 = i29;
                        i22 = 0;
                        boolean z162 = false;
                        while (true) {
                            if (i21 < i24) {
                            }
                            i22 = (i22 * 10) + (c12 - '0');
                            i21 = i23;
                            z14 = z15;
                        }
                        int i312 = i17 + f7773x + i16;
                        if (z162) {
                            if (i21 != i29) {
                            }
                        }
                    }
                    if (i13 < i24 || i13 == i24 - 1) {
                        if (z15) {
                            return m10399b(z11, i28, cArr2, i17);
                        }
                        return 0.0f;
                    }
                }
                throw new NumberFormatException("For input string: \"" + new String(cArr, i11, i12) + "\"");
            }
            z11 = true;
        }
        i13 = i11 + 1;
        z12 = true;
        char[] cArr22 = new char[i12];
        i14 = 0;
        z13 = false;
        i15 = 0;
        while (i13 < i24) {
        }
        int i262 = 0;
        i16 = 0;
        while (i13 < i24) {
        }
        i17 = i262 - i16;
        if (i17 != 0) {
        }
        if (z14) {
            if (!z13) {
            }
            if (i13 < i24) {
                z15 = z14;
                if (i13 < i24) {
                }
                if (z15) {
                }
            }
        }
        throw new NumberFormatException("For input string: \"" + new String(cArr, i11, i12) + "\"");
    }
}
