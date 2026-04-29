package com.alibaba.fastjson2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3319b {

    /* renamed from: C */
    public static final int f6020C;

    /* renamed from: D */
    public static final int f6021D;

    /* renamed from: E */
    public static final /* synthetic */ boolean f6022E = false;

    /* renamed from: a */
    public static final int f6023a = 53;

    /* renamed from: b */
    public static final int f6024b = 1023;

    /* renamed from: c */
    public static final long f6025c = Long.MIN_VALUE;

    /* renamed from: d */
    public static final long f6026d = 9218868437227405312L;

    /* renamed from: e */
    public static final long f6027e = 4503599627370495L;

    /* renamed from: f */
    public static final int f6028f = 24;

    /* renamed from: g */
    public static final int f6029g = 127;

    /* renamed from: h */
    public static final int f6030h = 8388607;

    /* renamed from: i */
    public static final int f6031i = 2139095040;

    /* renamed from: j */
    public static final int f6032j = Integer.MIN_VALUE;

    /* renamed from: k */
    public static final int f6033k = 52;

    /* renamed from: l */
    public static final long f6034l = 4503599627370496L;

    /* renamed from: m */
    public static final int f6035m = 15;

    /* renamed from: n */
    public static final int f6036n = 308;

    /* renamed from: o */
    public static final int f6037o = -324;

    /* renamed from: p */
    public static final int f6038p = 1100;

    /* renamed from: q */
    public static final int f6039q = 23;

    /* renamed from: r */
    public static final int f6040r = 8388608;

    /* renamed from: s */
    public static final int f6041s = 7;

    /* renamed from: t */
    public static final int f6042t = 38;

    /* renamed from: u */
    public static final int f6043u = -45;

    /* renamed from: v */
    public static final int f6044v = 200;

    /* renamed from: w */
    public static final int f6045w = 9;

    /* renamed from: x */
    public static final int f6046x = 324;

    /* renamed from: y */
    public static final double[] f6047y = {1.0d, 10.0d, 100.0d, 1000.0d, 10000.0d, 100000.0d, 1000000.0d, 1.0E7d, 1.0E8d, 1.0E9d, 1.0E10d, 1.0E11d, 1.0E12d, 1.0E13d, 1.0E14d, 1.0E15d, 1.0E16d, 1.0E17d, 1.0E18d, 1.0E19d, 1.0E20d, 1.0E21d, 1.0E22d};

    /* renamed from: z */
    public static final float[] f6048z = {1.0f, 10.0f, 100.0f, 1000.0f, 10000.0f, 100000.0f, 1000000.0f, 1.0E7f, 1.0E8f, 1.0E9f, 1.0E10f};

    /* renamed from: A */
    public static final double[] f6018A = {1.0E16d, 1.0E32d, 1.0E64d, 1.0E128d, 1.0E256d};

    /* renamed from: B */
    public static final double[] f6019B = {1.0E-16d, 1.0E-32d, 1.0E-64d, 1.0E-128d, 1.0E-256d};

    static {
        f6020C = r0.length - 1;
        f6021D = r1.length - 1;
    }

    /* renamed from: a */
    public static double m7116a(boolean z9, int i9, char[] cArr, int i10) {
        int i11;
        long j9;
        int i12;
        int i13;
        C3315a c3315aM7110q;
        boolean z10;
        int iMin = Math.min(i10, 16);
        int i14 = cArr[0] - '0';
        int iMin2 = Math.min(iMin, 9);
        for (int i15 = 1; i15 < iMin2; i15++) {
            i14 = ((i14 * 10) + cArr[i15]) - 48;
        }
        long j10 = i14;
        while (iMin2 < iMin) {
            j10 = (j10 * 10) + (cArr[iMin2] - '0');
            iMin2++;
        }
        double d10 = j10;
        int i16 = i9 - iMin;
        if (i10 <= 15) {
            if (i16 == 0 || d10 == 0.0d) {
                return z9 ? -d10 : d10;
            }
            if (i16 >= 0) {
                int i17 = f6020C;
                if (i16 <= i17) {
                    double d11 = d10 * f6047y[i16];
                    return z9 ? -d11 : d11;
                }
                int i18 = 15 - iMin;
                if (i16 <= i17 + i18) {
                    double[] dArr = f6047y;
                    double d12 = d10 * dArr[i18] * dArr[i16 - i18];
                    return z9 ? -d12 : d12;
                }
            } else if (i16 >= (-f6020C)) {
                double d13 = d10 / f6047y[-i16];
                return z9 ? -d13 : d13;
            }
        }
        if (i16 > 0) {
            if (i9 > 309) {
                return z9 ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY;
            }
            int i19 = i16 & 15;
            if (i19 != 0) {
                d10 *= f6047y[i19];
            }
            int i20 = i16 >> 4;
            if (i20 != 0) {
                int i21 = 0;
                while (i20 > 1) {
                    if ((i20 & 1) != 0) {
                        d10 *= f6018A[i21];
                    }
                    i21++;
                    i20 >>= 1;
                }
                double[] dArr2 = f6018A;
                double d14 = dArr2[i21] * d10;
                if (!Double.isInfinite(d14)) {
                    d10 = d14;
                } else {
                    if (Double.isInfinite((d10 / 2.0d) * dArr2[i21])) {
                        return z9 ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY;
                    }
                    d10 = Double.MAX_VALUE;
                }
            }
        } else if (i16 < 0) {
            int i22 = -i16;
            if (i9 < -325) {
                return z9 ? -0.0d : 0.0d;
            }
            int i23 = i22 & 15;
            if (i23 != 0) {
                d10 /= f6047y[i23];
            }
            int i24 = i22 >> 4;
            if (i24 != 0) {
                int i25 = 0;
                while (i24 > 1) {
                    if ((i24 & 1) != 0) {
                        d10 *= f6019B[i25];
                    }
                    i25++;
                    i24 >>= 1;
                }
                double d15 = f6019B[i25];
                double d16 = d10 * d15;
                if (d16 != 0.0d) {
                    d10 = d16;
                } else {
                    if (d10 * 2.0d * d15 == 0.0d) {
                        return z9 ? -0.0d : 0.0d;
                    }
                    d10 = Double.MIN_VALUE;
                }
            }
        }
        double d17 = d10;
        if (i10 > 1100) {
            cArr[1100] = '1';
            i11 = 1101;
        } else {
            i11 = i10;
        }
        C3315a c3315a = new C3315a(j10, cArr, iMin, i11);
        int i26 = i9 - i11;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d17);
        int iMax = Math.max(0, -i26);
        int iMax2 = Math.max(0, i26);
        C3315a c3315aM7109p = c3315a.m7109p(iMax2, 0);
        c3315aM7109p.m7105i();
        C3315a c3315aM7104g = null;
        int i27 = 0;
        while (true) {
            int i28 = (int) (jDoubleToRawLongBits >>> 52);
            long j11 = f6027e & jDoubleToRawLongBits;
            if (i28 > 0) {
                j9 = j11 | 4503599627370496L;
            } else {
                int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j11) - 11;
                j9 = j11 << iNumberOfLeadingZeros;
                i28 = 1 - iNumberOfLeadingZeros;
            }
            int i29 = i28 - 1023;
            int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j9);
            long j12 = j9 >>> iNumberOfTrailingZeros;
            int i30 = (i28 - 1075) + iNumberOfTrailingZeros;
            int i31 = 53 - iNumberOfTrailingZeros;
            if (i30 >= 0) {
                i13 = iMax + i30;
                i12 = iMax2;
            } else {
                i12 = iMax2 - i30;
                i13 = iMax;
            }
            int i32 = i29 <= -1023 ? i29 + iNumberOfTrailingZeros + 1023 : iNumberOfTrailingZeros + 1;
            int i33 = i13 + i32;
            int i34 = i12 + i32;
            int iMin3 = Math.min(i33, Math.min(i34, i13));
            int i35 = i34 - iMin3;
            int i36 = i13 - iMin3;
            C3315a c3315aM7100t = C3315a.m7100t(j12, iMax, i33 - iMin3);
            if (c3315aM7104g == null || i27 != i35) {
                c3315aM7104g = c3315aM7109p.m7104g(i35);
                i27 = i35;
            }
            int iM7101d = c3315aM7100t.m7101d(c3315aM7104g);
            if (iM7101d <= 0) {
                if (iM7101d >= 0) {
                    break;
                }
                c3315aM7110q = c3315aM7104g.m7110q(c3315aM7100t);
                z10 = false;
            } else {
                c3315aM7110q = c3315aM7100t.m7103f(c3315aM7104g);
                if (i31 != 1 || i30 <= -1022 || i36 - 1 >= 0) {
                    z10 = true;
                } else {
                    c3315aM7110q = c3315aM7110q.m7104g(1);
                    z10 = true;
                    i36 = 0;
                }
            }
            int iM7102e = c3315aM7110q.m7102e(iMax, i36);
            if (iM7102e < 0) {
                break;
            }
            if (iM7102e != 0) {
                jDoubleToRawLongBits += z10 ? -1L : 1L;
                if (jDoubleToRawLongBits == 0 || jDoubleToRawLongBits == f6026d) {
                    break;
                }
            } else if ((jDoubleToRawLongBits & 1) != 0) {
                jDoubleToRawLongBits += z10 ? -1L : 1L;
            }
        }
        if (z9) {
            jDoubleToRawLongBits |= Long.MIN_VALUE;
        }
        return Double.longBitsToDouble(jDoubleToRawLongBits);
    }

    /* renamed from: b */
    public static float m7117b(boolean z9, int i9, char[] cArr, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        C3315a c3315aM7110q;
        boolean z10;
        int i15 = 8;
        int iMin = Math.min(i10, 8);
        int i16 = cArr[0] - '0';
        for (int i17 = 1; i17 < iMin; i17++) {
            i16 = ((i16 * 10) + cArr[i17]) - 48;
        }
        float f10 = i16;
        int i18 = i9 - iMin;
        if (i10 <= 7) {
            if (i18 == 0 || f10 == 0.0f) {
                return z9 ? -f10 : f10;
            }
            if (i18 >= 0) {
                int i19 = f6021D;
                if (i18 <= i19) {
                    float f11 = f10 * f6048z[i18];
                    return z9 ? -f11 : f11;
                }
                int i20 = 7 - iMin;
                if (i18 <= i19 + i20) {
                    float[] fArr = f6048z;
                    float f12 = f10 * fArr[i20] * fArr[i18 - i20];
                    return z9 ? -f12 : f12;
                }
            } else if (i18 >= (-f6021D)) {
                float f13 = f10 / f6048z[-i18];
                return z9 ? -f13 : f13;
            }
        } else if (i9 >= i10 && i10 + i9 <= 15) {
            long j9 = i16;
            while (iMin < i10) {
                j9 = (j9 * 10) + (cArr[iMin] - '0');
                iMin++;
            }
            float f14 = (float) (j9 * f6047y[i9 - i10]);
            return z9 ? -f14 : f14;
        }
        double d10 = f10;
        if (i18 > 0) {
            if (i9 > 39) {
                return z9 ? Float.NEGATIVE_INFINITY : Float.POSITIVE_INFINITY;
            }
            int i21 = i18 & 15;
            if (i21 != 0) {
                d10 *= f6047y[i21];
            }
            int i22 = i18 >> 4;
            if (i22 != 0) {
                int i23 = 0;
                while (i22 > 0) {
                    if ((i22 & 1) != 0) {
                        d10 *= f6018A[i23];
                    }
                    i23++;
                    i22 >>= 1;
                }
            }
        } else if (i18 < 0) {
            int i24 = -i18;
            if (i9 < -46) {
                return z9 ? -0.0f : 0.0f;
            }
            int i25 = i24 & 15;
            if (i25 != 0) {
                d10 /= f6047y[i25];
            }
            int i26 = i24 >> 4;
            if (i26 != 0) {
                int i27 = 0;
                while (i26 > 0) {
                    if ((i26 & 1) != 0) {
                        d10 *= f6019B[i27];
                    }
                    i27++;
                    i26 >>= 1;
                }
            }
        }
        float fMax = Math.max(Float.MIN_VALUE, Math.min(Float.MAX_VALUE, (float) d10));
        if (i10 > 200) {
            cArr[200] = '1';
            i11 = 201;
        } else {
            i11 = i10;
        }
        C3315a c3315a = new C3315a(i16, cArr, iMin, i11);
        int i28 = i9 - i11;
        int iFloatToRawIntBits = Float.floatToRawIntBits(fMax);
        int iMax = Math.max(0, -i28);
        int iMax2 = Math.max(0, i28);
        C3315a c3315aM7109p = c3315a.m7109p(iMax2, 0);
        c3315aM7109p.m7105i();
        C3315a c3315aM7104g = null;
        int i29 = 0;
        while (true) {
            int i30 = iFloatToRawIntBits >>> 23;
            int i31 = 8388607 & iFloatToRawIntBits;
            if (i30 > 0) {
                i12 = i31 | 8388608;
            } else {
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i31) - i15;
                i12 = i31 << iNumberOfLeadingZeros;
                i30 = 1 - iNumberOfLeadingZeros;
            }
            int i32 = i30 - 127;
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i12);
            int i33 = i12 >>> iNumberOfTrailingZeros;
            int i34 = (i30 - 150) + iNumberOfTrailingZeros;
            int i35 = 24 - iNumberOfTrailingZeros;
            if (i34 >= 0) {
                i14 = iMax + i34;
                i13 = iMax2;
            } else {
                i13 = iMax2 - i34;
                i14 = iMax;
            }
            int i36 = i32 <= -127 ? i32 + iNumberOfTrailingZeros + 127 : iNumberOfTrailingZeros + 1;
            int i37 = i14 + i36;
            int i38 = i13 + i36;
            int iMin2 = Math.min(i37, Math.min(i38, i14));
            int i39 = i38 - iMin2;
            int i40 = i14 - iMin2;
            C3315a c3315aM7100t = C3315a.m7100t(i33, iMax, i37 - iMin2);
            if (c3315aM7104g == null || i29 != i39) {
                c3315aM7104g = c3315aM7109p.m7104g(i39);
                i29 = i39;
            }
            int iM7101d = c3315aM7100t.m7101d(c3315aM7104g);
            if (iM7101d <= 0) {
                if (iM7101d >= 0) {
                    break;
                }
                c3315aM7110q = c3315aM7104g.m7110q(c3315aM7100t);
                z10 = false;
            } else {
                c3315aM7110q = c3315aM7100t.m7103f(c3315aM7104g);
                if (i35 != 1 || i34 <= -126 || i40 - 1 >= 0) {
                    z10 = true;
                } else {
                    c3315aM7110q = c3315aM7110q.m7104g(1);
                    z10 = true;
                    i40 = 0;
                }
            }
            int iM7102e = c3315aM7110q.m7102e(iMax, i40);
            if (iM7102e < 0) {
                break;
            }
            if (iM7102e != 0) {
                iFloatToRawIntBits += z10 ? -1 : 1;
                if (iFloatToRawIntBits == 0 || iFloatToRawIntBits == 2139095040) {
                    break;
                }
                i15 = 8;
            } else if ((iFloatToRawIntBits & 1) != 0) {
                iFloatToRawIntBits += z10 ? -1 : 1;
            }
        }
        if (z9) {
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
    public static double m7118c(byte[] bArr, int i9, int i10) throws NumberFormatException {
        boolean z9;
        int i11;
        boolean z10;
        int i12;
        boolean z11;
        int i13;
        int i14;
        int i15;
        boolean z12;
        boolean z13;
        byte b2;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22 = i9 + i10;
        if (i10 == 0) {
            throw new NumberFormatException("empty String");
        }
        byte b10 = bArr[i9];
        if (b10 == 43) {
            z9 = false;
        } else {
            if (b10 != 45) {
                i11 = i9;
                z9 = false;
                z10 = false;
                char[] cArr = new char[i10];
                i12 = 0;
                z11 = false;
                i13 = 0;
                while (i11 < i22) {
                    byte b11 = bArr[i11];
                    if (b11 != 48) {
                        if (b11 != 46) {
                            break;
                        }
                        if (z11) {
                            throw new NumberFormatException("multiple points");
                        }
                        int i23 = i11 - i9;
                        if (z10) {
                            i23--;
                        }
                        i13 = i23;
                        z11 = true;
                    } else {
                        i12++;
                    }
                    i11++;
                }
                int i24 = 0;
                i14 = 0;
                while (i11 < i22) {
                    byte b12 = bArr[i11];
                    if (b12 >= 49 && b12 <= 57) {
                        cArr[i24] = (char) b12;
                        i24++;
                        i14 = 0;
                    } else if (b12 != 48) {
                        if (b12 != 46) {
                            break;
                        }
                        if (z11) {
                            throw new NumberFormatException("multiple points");
                        }
                        int i25 = i11 - i9;
                        if (z10) {
                            i25--;
                        }
                        i13 = i25;
                        z11 = true;
                    } else {
                        cArr[i24] = (char) b12;
                        i14++;
                        i24++;
                    }
                    i11++;
                }
                i15 = i24 - i14;
                z12 = i15 != 0;
                if (z12 || i12 != 0) {
                    int i26 = !z11 ? i13 - i12 : i15 + i14;
                    if (i11 < i22 || !((b2 = bArr[i11]) == 101 || b2 == 69)) {
                        z13 = z12;
                    } else {
                        int i27 = i11 + 1;
                        byte b13 = bArr[i27];
                        if (b13 == 43) {
                            i16 = 1;
                        } else if (b13 != 45) {
                            i17 = 1;
                            i18 = i27;
                            i19 = 0;
                            boolean z14 = false;
                            while (true) {
                                if (i18 < i22) {
                                    z13 = z12;
                                    break;
                                }
                                if (i19 >= 214748364) {
                                    z14 = true;
                                }
                                i20 = i18 + 1;
                                i21 = bArr[i18];
                                z13 = z12;
                                if (i21 < 48 || i21 > 57) {
                                    break;
                                }
                                i19 = (i19 * 10) + (i21 - 48);
                                i18 = i20;
                                z12 = z13;
                            }
                            int i28 = i15 + f6046x + i14;
                            i26 = (!z14 || i19 > i28) ? i17 * i28 : i26 + (i17 * i19);
                            if (i18 != i27) {
                                i11 = i18;
                            }
                        } else {
                            i16 = -1;
                        }
                        int i29 = i11 + 2;
                        i17 = i16;
                        i27 = i29;
                        i18 = i27;
                        i19 = 0;
                        boolean z142 = false;
                        while (true) {
                            if (i18 < i22) {
                            }
                            i19 = (i19 * 10) + (i21 - 48);
                            i18 = i20;
                            z12 = z13;
                        }
                        int i282 = i15 + f6046x + i14;
                        if (z142) {
                            if (i18 != i27) {
                            }
                        }
                    }
                    if (i11 < i22 || i11 == i22 - 1) {
                        if (z13) {
                            return m7116a(z9, i26, cArr, i15);
                        }
                        return 0.0d;
                    }
                }
                throw new NumberFormatException("For input string: \"" + new String(bArr, i9, i10) + "\"");
            }
            z9 = true;
        }
        i11 = i9 + 1;
        z10 = true;
        char[] cArr2 = new char[i10];
        i12 = 0;
        z11 = false;
        i13 = 0;
        while (i11 < i22) {
        }
        int i242 = 0;
        i14 = 0;
        while (i11 < i22) {
        }
        i15 = i242 - i14;
        if (i15 != 0) {
        }
        if (z12) {
            if (!z11) {
            }
            if (i11 < i22) {
                z13 = z12;
                if (i11 < i22) {
                }
                if (z13) {
                }
            }
        }
        throw new NumberFormatException("For input string: \"" + new String(bArr, i9, i10) + "\"");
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
    public static double m7119d(char[] cArr, int i9, int i10) throws NumberFormatException {
        boolean z9;
        int i11;
        boolean z10;
        int i12;
        boolean z11;
        int i13;
        int i14;
        int i15;
        boolean z12;
        boolean z13;
        char c10;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        char c11;
        int i21 = i9 + i10;
        if (i10 == 0) {
            throw new NumberFormatException("empty String");
        }
        char c12 = cArr[i9];
        if (c12 == '+') {
            z9 = false;
        } else {
            if (c12 != '-') {
                i11 = i9;
                z9 = false;
                z10 = false;
                char[] cArr2 = new char[i10];
                i12 = 0;
                z11 = false;
                i13 = 0;
                while (i11 < i21) {
                    char c13 = cArr[i11];
                    if (c13 != '0') {
                        if (c13 != '.') {
                            break;
                        }
                        if (z11) {
                            throw new NumberFormatException("multiple points");
                        }
                        int i22 = i11 - i9;
                        if (z10) {
                            i22--;
                        }
                        i13 = i22;
                        z11 = true;
                    } else {
                        i12++;
                    }
                    i11++;
                }
                int i23 = 0;
                i14 = 0;
                while (i11 < i21) {
                    char c14 = cArr[i11];
                    if (c14 >= '1' && c14 <= '9') {
                        cArr2[i23] = c14;
                        i23++;
                        i14 = 0;
                    } else if (c14 != '0') {
                        if (c14 != '.') {
                            break;
                        }
                        if (z11) {
                            throw new NumberFormatException("multiple points");
                        }
                        int i24 = i11 - i9;
                        if (z10) {
                            i24--;
                        }
                        i13 = i24;
                        z11 = true;
                    } else {
                        cArr2[i23] = c14;
                        i14++;
                        i23++;
                    }
                    i11++;
                }
                i15 = i23 - i14;
                z12 = i15 != 0;
                if (z12 || i12 != 0) {
                    int i25 = !z11 ? i13 - i12 : i15 + i14;
                    if (i11 < i21 || !((c10 = cArr[i11]) == 'e' || c10 == 'E')) {
                        z13 = z12;
                    } else {
                        int i26 = i11 + 1;
                        char c15 = cArr[i26];
                        if (c15 == '+') {
                            i16 = 1;
                        } else if (c15 != '-') {
                            i17 = 1;
                            i18 = i26;
                            i19 = 0;
                            boolean z14 = false;
                            while (true) {
                                if (i18 < i21) {
                                    z13 = z12;
                                    break;
                                }
                                if (i19 >= 214748364) {
                                    z14 = true;
                                }
                                i20 = i18 + 1;
                                c11 = cArr[i18];
                                z13 = z12;
                                if (c11 < '0' || c11 > '9') {
                                    break;
                                }
                                i19 = (i19 * 10) + (c11 - '0');
                                i18 = i20;
                                z12 = z13;
                            }
                            int i27 = i15 + f6046x + i14;
                            i25 = (!z14 || i19 > i27) ? i17 * i27 : i25 + (i17 * i19);
                            if (i18 != i26) {
                                i11 = i18;
                            }
                        } else {
                            i16 = -1;
                        }
                        int i28 = i11 + 2;
                        i17 = i16;
                        i26 = i28;
                        i18 = i26;
                        i19 = 0;
                        boolean z142 = false;
                        while (true) {
                            if (i18 < i21) {
                            }
                            i19 = (i19 * 10) + (c11 - '0');
                            i18 = i20;
                            z12 = z13;
                        }
                        int i272 = i15 + f6046x + i14;
                        if (z142) {
                            if (i18 != i26) {
                            }
                        }
                    }
                    if (i11 < i21 || i11 == i21 - 1) {
                        if (z13) {
                            return m7116a(z9, i25, cArr2, i15);
                        }
                        return 0.0d;
                    }
                }
                throw new NumberFormatException("For input string: \"" + new String(cArr, i9, i10) + "\"");
            }
            z9 = true;
        }
        i11 = i9 + 1;
        z10 = true;
        char[] cArr22 = new char[i10];
        i12 = 0;
        z11 = false;
        i13 = 0;
        while (i11 < i21) {
        }
        int i232 = 0;
        i14 = 0;
        while (i11 < i21) {
        }
        i15 = i232 - i14;
        if (i15 != 0) {
        }
        if (z12) {
            if (!z11) {
            }
            if (i11 < i21) {
                z13 = z12;
                if (i11 < i21) {
                }
                if (z13) {
                }
            }
        }
        throw new NumberFormatException("For input string: \"" + new String(cArr, i9, i10) + "\"");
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
    public static float m7120e(byte[] bArr, int i9, int i10) throws NumberFormatException {
        boolean z9;
        int i11;
        boolean z10;
        int i12;
        boolean z11;
        int i13;
        int i14;
        int i15;
        boolean z12;
        boolean z13;
        byte b2;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22 = i9 + i10;
        if (i10 == 0) {
            throw new NumberFormatException("empty String");
        }
        byte b10 = bArr[i9];
        if (b10 == 43) {
            z9 = false;
        } else {
            if (b10 != 45) {
                i11 = i9;
                z9 = false;
                z10 = false;
                char[] cArr = new char[i10];
                i12 = 0;
                z11 = false;
                i13 = 0;
                while (i11 < i22) {
                    byte b11 = bArr[i11];
                    if (b11 != 48) {
                        if (b11 != 46) {
                            break;
                        }
                        if (z11) {
                            throw new NumberFormatException("multiple points");
                        }
                        int i23 = i11 - i9;
                        if (z10) {
                            i23--;
                        }
                        i13 = i23;
                        z11 = true;
                    } else {
                        i12++;
                    }
                    i11++;
                }
                int i24 = 0;
                i14 = 0;
                while (i11 < i22) {
                    byte b12 = bArr[i11];
                    if (b12 >= 49 && b12 <= 57) {
                        cArr[i24] = (char) b12;
                        i24++;
                        i14 = 0;
                    } else if (b12 != 48) {
                        if (b12 != 46) {
                            break;
                        }
                        if (z11) {
                            throw new NumberFormatException("multiple points");
                        }
                        int i25 = i11 - i9;
                        if (z10) {
                            i25--;
                        }
                        i13 = i25;
                        z11 = true;
                    } else {
                        cArr[i24] = (char) b12;
                        i14++;
                        i24++;
                    }
                    i11++;
                }
                i15 = i24 - i14;
                z12 = i15 != 0;
                if (z12 || i12 != 0) {
                    int i26 = !z11 ? i13 - i12 : i15 + i14;
                    if (i11 < i22 || !((b2 = bArr[i11]) == 101 || b2 == 69)) {
                        z13 = z12;
                    } else {
                        int i27 = i11 + 1;
                        byte b13 = bArr[i27];
                        if (b13 == 43) {
                            i16 = 1;
                        } else if (b13 != 45) {
                            i17 = 1;
                            i18 = i27;
                            i19 = 0;
                            boolean z14 = false;
                            while (true) {
                                if (i18 < i22) {
                                    z13 = z12;
                                    break;
                                }
                                if (i19 >= 214748364) {
                                    z14 = true;
                                }
                                i20 = i18 + 1;
                                i21 = bArr[i18];
                                z13 = z12;
                                if (i21 < 48 || i21 > 57) {
                                    break;
                                }
                                i19 = (i19 * 10) + (i21 - 48);
                                i18 = i20;
                                z12 = z13;
                            }
                            int i28 = i15 + f6046x + i14;
                            i26 = (!z14 || i19 > i28) ? i17 * i28 : i26 + (i17 * i19);
                            if (i18 != i27) {
                                i11 = i18;
                            }
                        } else {
                            i16 = -1;
                        }
                        int i29 = i11 + 2;
                        i17 = i16;
                        i27 = i29;
                        i18 = i27;
                        i19 = 0;
                        boolean z142 = false;
                        while (true) {
                            if (i18 < i22) {
                            }
                            i19 = (i19 * 10) + (i21 - 48);
                            i18 = i20;
                            z12 = z13;
                        }
                        int i282 = i15 + f6046x + i14;
                        if (z142) {
                            if (i18 != i27) {
                            }
                        }
                    }
                    if (i11 < i22 || i11 == i22 - 1) {
                        if (z13) {
                            return m7117b(z9, i26, cArr, i15);
                        }
                        return 0.0f;
                    }
                }
                throw new NumberFormatException("For input string: \"" + new String(bArr, i9, i10) + "\"");
            }
            z9 = true;
        }
        i11 = i9 + 1;
        z10 = true;
        char[] cArr2 = new char[i10];
        i12 = 0;
        z11 = false;
        i13 = 0;
        while (i11 < i22) {
        }
        int i242 = 0;
        i14 = 0;
        while (i11 < i22) {
        }
        i15 = i242 - i14;
        if (i15 != 0) {
        }
        if (z12) {
            if (!z11) {
            }
            if (i11 < i22) {
                z13 = z12;
                if (i11 < i22) {
                }
                if (z13) {
                }
            }
        }
        throw new NumberFormatException("For input string: \"" + new String(bArr, i9, i10) + "\"");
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
    public static float m7121f(char[] cArr, int i9, int i10) throws NumberFormatException {
        boolean z9;
        int i11;
        boolean z10;
        int i12;
        boolean z11;
        int i13;
        int i14;
        int i15;
        boolean z12;
        boolean z13;
        char c10;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        char c11;
        int i21 = i9 + i10;
        if (i10 == 0) {
            throw new NumberFormatException("empty String");
        }
        char c12 = cArr[i9];
        if (c12 == '+') {
            z9 = false;
        } else {
            if (c12 != '-') {
                i11 = i9;
                z9 = false;
                z10 = false;
                char[] cArr2 = new char[i10];
                i12 = 0;
                z11 = false;
                i13 = 0;
                while (i11 < i21) {
                    char c13 = cArr[i11];
                    if (c13 != '0') {
                        if (c13 != '.') {
                            break;
                        }
                        if (z11) {
                            throw new NumberFormatException("multiple points");
                        }
                        int i22 = i11 - i9;
                        if (z10) {
                            i22--;
                        }
                        i13 = i22;
                        z11 = true;
                    } else {
                        i12++;
                    }
                    i11++;
                }
                int i23 = 0;
                i14 = 0;
                while (i11 < i21) {
                    char c14 = cArr[i11];
                    if (c14 >= '1' && c14 <= '9') {
                        cArr2[i23] = c14;
                        i23++;
                        i14 = 0;
                    } else if (c14 != '0') {
                        if (c14 != '.') {
                            break;
                        }
                        if (z11) {
                            throw new NumberFormatException("multiple points");
                        }
                        int i24 = i11 - i9;
                        if (z10) {
                            i24--;
                        }
                        i13 = i24;
                        z11 = true;
                    } else {
                        cArr2[i23] = c14;
                        i14++;
                        i23++;
                    }
                    i11++;
                }
                i15 = i23 - i14;
                z12 = i15 != 0;
                if (z12 || i12 != 0) {
                    int i25 = !z11 ? i13 - i12 : i15 + i14;
                    if (i11 < i21 || !((c10 = cArr[i11]) == 'e' || c10 == 'E')) {
                        z13 = z12;
                    } else {
                        int i26 = i11 + 1;
                        char c15 = cArr[i26];
                        if (c15 == '+') {
                            i16 = 1;
                        } else if (c15 != '-') {
                            i17 = 1;
                            i18 = i26;
                            i19 = 0;
                            boolean z14 = false;
                            while (true) {
                                if (i18 < i21) {
                                    z13 = z12;
                                    break;
                                }
                                if (i19 >= 214748364) {
                                    z14 = true;
                                }
                                i20 = i18 + 1;
                                c11 = cArr[i18];
                                z13 = z12;
                                if (c11 < '0' || c11 > '9') {
                                    break;
                                }
                                i19 = (i19 * 10) + (c11 - '0');
                                i18 = i20;
                                z12 = z13;
                            }
                            int i27 = i15 + f6046x + i14;
                            i25 = (!z14 || i19 > i27) ? i17 * i27 : i25 + (i17 * i19);
                            if (i18 != i26) {
                                i11 = i18;
                            }
                        } else {
                            i16 = -1;
                        }
                        int i28 = i11 + 2;
                        i17 = i16;
                        i26 = i28;
                        i18 = i26;
                        i19 = 0;
                        boolean z142 = false;
                        while (true) {
                            if (i18 < i21) {
                            }
                            i19 = (i19 * 10) + (c11 - '0');
                            i18 = i20;
                            z12 = z13;
                        }
                        int i272 = i15 + f6046x + i14;
                        if (z142) {
                            if (i18 != i26) {
                            }
                        }
                    }
                    if (i11 < i21 || i11 == i21 - 1) {
                        if (z13) {
                            return m7117b(z9, i25, cArr2, i15);
                        }
                        return 0.0f;
                    }
                }
                throw new NumberFormatException("For input string: \"" + new String(cArr, i9, i10) + "\"");
            }
            z9 = true;
        }
        i11 = i9 + 1;
        z10 = true;
        char[] cArr22 = new char[i10];
        i12 = 0;
        z11 = false;
        i13 = 0;
        while (i11 < i21) {
        }
        int i232 = 0;
        i14 = 0;
        while (i11 < i21) {
        }
        i15 = i232 - i14;
        if (i15 != 0) {
        }
        if (z12) {
            if (!z11) {
            }
            if (i11 < i21) {
                z13 = z12;
                if (i11 < i21) {
                }
                if (z13) {
                }
            }
        }
        throw new NumberFormatException("For input string: \"" + new String(cArr, i9, i10) + "\"");
    }
}
