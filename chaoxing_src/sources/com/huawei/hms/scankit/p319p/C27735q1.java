package com.huawei.hms.scankit.p319p;

import com.google.zxing.pdf417.decoder.DecodedBitStreamParser;
import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.q1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27735q1 {

    /* renamed from: a */
    private static final char[] f104593a = ";<>@[\\]_`~!\r\t,:\n-.$/\"|*()?{}'".toCharArray();

    /* renamed from: b */
    private static final char[] f104594b = "0123456789&\r\t,:#-.$/+%*=^".toCharArray();

    /* renamed from: c */
    private static final BigInteger[] f104595c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.q1$b */
    public enum b {
        ALPHA,
        LOWER,
        MIXED,
        PUNCT,
        ALPHA_SHIFT,
        PUNCT_SHIFT
    }

    /* renamed from: a */
    private static boolean m111868a(int i11) {
        return i11 == 901 || i11 == 924 || i11 == 902 || i11 == 928 || i11 == 923 || i11 == 922;
    }

    /* renamed from: b */
    private static int m111870b(int[] iArr, int i11, StringBuilder sb2) throws C27573a {
        int i12 = iArr[0];
        int[] iArr2 = new int[(i12 - i11) * 2];
        int[] iArr3 = new int[(i12 - i11) * 2];
        boolean z11 = false;
        int i13 = 0;
        while (i11 < iArr[0] && !z11) {
            int i14 = i11 + 1;
            int i15 = iArr[i11];
            if (i15 < 900) {
                iArr2[i13] = i15 / 30;
                iArr2[i13 + 1] = i15 % 30;
                i13 += 2;
            } else if (i15 == 900) {
                iArr2[i13] = 900;
                i13++;
            } else if (i15 == 913) {
                iArr2[i13] = 913;
                i11 += 2;
                iArr3[i13] = iArr[i14];
                i13++;
            } else {
                if (!m111868a(i15)) {
                    throw C27573a.m110993a();
                }
                z11 = true;
            }
            i11 = i14;
        }
        m111867a(iArr2, iArr3, i13, sb2);
        return i11;
    }

    /* renamed from: c */
    private static b[] m111872c(StringBuilder sb2, int[] iArr, b bVar, b bVar2, int[] iArr2) throws C27573a {
        b bVar3;
        int i11 = iArr2[1];
        if (i11 < 26) {
            iArr2[2] = (char) (i11 + 97);
        } else if (i11 == 900) {
            bVar = b.ALPHA;
        } else if (i11 != 913) {
            switch (i11) {
                case 26:
                    iArr2[2] = 32;
                    break;
                case 27:
                    bVar3 = b.ALPHA_SHIFT;
                    bVar2 = bVar;
                    bVar = bVar3;
                    break;
                case 28:
                    bVar = b.MIXED;
                    break;
                case 29:
                    bVar3 = b.PUNCT_SHIFT;
                    bVar2 = bVar;
                    bVar = bVar3;
                    break;
                default:
                    throw C27573a.m110993a();
            }
        } else {
            sb2.append((char) iArr[iArr2[0]]);
        }
        return new b[]{bVar, bVar2};
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static b[] m111873d(StringBuilder sb2, int[] iArr, b bVar, b bVar2, int[] iArr2) throws C27573a {
        int i11 = iArr2[1];
        if (i11 < 25) {
            iArr2[2] = f104594b[i11];
        } else if (i11 == 900) {
            bVar = b.ALPHA;
        } else if (i11 != 913) {
            switch (i11) {
                case 25:
                    bVar = b.PUNCT;
                    break;
                case 26:
                    iArr2[2] = 32;
                    break;
                case 27:
                    bVar = b.LOWER;
                    break;
                case 28:
                    break;
                case 29:
                    bVar2 = bVar;
                    bVar = b.PUNCT_SHIFT;
                    break;
                default:
                    throw C27573a.m110993a();
            }
        } else {
            sb2.append((char) iArr[iArr2[0]]);
        }
        return new b[]{bVar, bVar2};
    }

    /* renamed from: e */
    private static b[] m111874e(StringBuilder sb2, int[] iArr, b bVar, b bVar2, int[] iArr2) throws C27573a {
        int i11 = iArr2[1];
        if (i11 < 29) {
            iArr2[2] = f104593a[i11];
        } else if (i11 == 29 || i11 == 900) {
            bVar = b.ALPHA;
        } else {
            if (i11 != 913) {
                throw C27573a.m110993a();
            }
            sb2.append((char) iArr[iArr2[0]]);
        }
        return new b[]{bVar, bVar2};
    }

    /* renamed from: f */
    private static b[] m111875f(StringBuilder sb2, int[] iArr, b bVar, b bVar2, int[] iArr2) throws C27573a {
        b bVar3;
        int i11 = iArr2[1];
        if (i11 < 29) {
            iArr2[2] = f104593a[i11];
        } else {
            if (i11 == 29 || i11 == 900) {
                bVar3 = b.ALPHA;
                return new b[]{bVar3, bVar2};
            }
            if (i11 != 913) {
                throw C27573a.m110993a();
            }
            sb2.append((char) iArr[iArr2[0]]);
        }
        bVar3 = bVar2;
        return new b[]{bVar3, bVar2};
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.q1$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f104596a;

        static {
            int[] iArr = new int[b.values().length];
            f104596a = iArr;
            try {
                iArr[b.ALPHA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f104596a[b.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f104596a[b.MIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f104596a[b.PUNCT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f104596a[b.ALPHA_SHIFT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f104596a[b.PUNCT_SHIFT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    static {
        BigInteger[] bigIntegerArr = new BigInteger[16];
        f104595c = bigIntegerArr;
        bigIntegerArr[0] = BigInteger.ONE;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        bigIntegerArr[1] = bigIntegerValueOf;
        int i11 = 2;
        while (true) {
            BigInteger[] bigIntegerArr2 = f104595c;
            if (i11 >= bigIntegerArr2.length) {
                return;
            }
            bigIntegerArr2[i11] = bigIntegerArr2[i11 - 1].multiply(bigIntegerValueOf);
            i11++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
    
        if (r0.length() == 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
    
        if (r4 != java.nio.charset.StandardCharsets.ISO_8859_1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0059, code lost:
    
        r7 = r0.length();
        r3 = new byte[r7];
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005f, code lost:
    
        if (r2 >= r7) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0061, code lost:
    
        r3[r2] = (byte) r0.charAt(r2);
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0074, code lost:
    
        r7 = new com.huawei.hms.scankit.p319p.C27789w1(null, new java.lang.String(r3, com.huawei.hms.scankit.p319p.C27601c7.m111186a(r3, r9)), null, r8);
        r7.m112200a(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0081, code lost:
    
        throw com.huawei.hms.scankit.p319p.C27573a.m110993a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0082, code lost:
    
        r7 = new com.huawei.hms.scankit.p319p.C27789w1(null, r0.toString(), null, r8);
        r7.m112200a(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008e, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0093, code lost:
    
        throw com.huawei.hms.scankit.p319p.C27573a.m110993a();
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C27789w1 m111864a(int[] iArr, String str, Map<EnumC27685l1, ?> map) throws C27573a {
        int[] iArr2;
        int iM111861a;
        StringBuilder sb2 = new StringBuilder(iArr.length * 2);
        Charset charset = StandardCharsets.ISO_8859_1;
        int i11 = iArr[1];
        C27757s5 c27757s5 = new C27757s5();
        Charset charsetForName = charset;
        int i12 = i11;
        int i13 = 2;
        while (true) {
            int i14 = 0;
            int i15 = iArr[0];
            if (i13 > i15 || (i13 == i15 && sb2.length() > 0)) {
                break;
            }
            if (i12 == 927) {
                iM111861a = i13 + 1;
                charsetForName = Charset.forName(EnumC27714o0.m111759a(iArr[i13]).name());
                iArr2 = iArr;
            } else {
                iArr2 = iArr;
                iM111861a = m111861a(sb2, i12, iArr2, i13, charsetForName, c27757s5);
            }
            if (iM111861a >= iArr2.length) {
                throw C27573a.m110993a();
            }
            i13 = iM111861a + 1;
            i12 = iArr2[iM111861a];
            iArr = iArr2;
        }
    }

    /* renamed from: b */
    private static b[] m111871b(StringBuilder sb2, int[] iArr, b bVar, b bVar2, int[] iArr2) throws C27573a {
        b bVar3;
        int i11 = iArr2[1];
        if (i11 < 26) {
            iArr2[2] = (char) (i11 + 65);
        } else {
            if (i11 != 26) {
                if (i11 == 900) {
                    bVar3 = b.ALPHA;
                    return new b[]{bVar3, bVar2};
                }
                throw C27573a.m110993a();
            }
            iArr2[2] = 32;
        }
        bVar3 = bVar2;
        return new b[]{bVar3, bVar2};
    }

    /* renamed from: a */
    private static int m111861a(StringBuilder sb2, int i11, int[] iArr, int i12, Charset charset, C27757s5 c27757s5) throws C27573a {
        if (i11 == 913) {
            int i13 = i12 + 1;
            sb2.append((char) iArr[i12]);
            return i13;
        }
        if (i11 != 928) {
            switch (i11) {
                case 900:
                    return m111870b(iArr, i12, sb2);
                case 901:
                    break;
                case 902:
                    return m111863a(iArr, i12, sb2);
                default:
                    switch (i11) {
                        case DecodedBitStreamParser.f101814j /* 922 */:
                        case DecodedBitStreamParser.f101813i /* 923 */:
                            throw C27573a.m110993a();
                        case 924:
                            break;
                        case 925:
                            return i12 + 1;
                        case 926:
                            return i12 + 2;
                        default:
                            return m111870b(iArr, i12 - 1, sb2);
                    }
            }
            return m111859a(i11, iArr, charset, i12, sb2);
        }
        return m111862a(iArr, i12, c27757s5);
    }

    /* renamed from: a */
    public static int m111862a(int[] iArr, int i11, C27757s5 c27757s5) throws C27573a {
        int i12 = 0;
        if (i11 + 2 <= iArr[0]) {
            int[] iArr2 = new int[2];
            while (i12 < 2) {
                iArr2[i12] = iArr[i11];
                i12++;
                i11++;
            }
            try {
                c27757s5.m112020c(Integer.parseInt(m111865a(iArr2, 2)));
                StringBuilder sb2 = new StringBuilder();
                int iM111870b = m111870b(iArr, i11, sb2);
                c27757s5.m112019b(sb2.toString());
                int i13 = iArr[iM111870b] == 923 ? iM111870b + 1 : -1;
                m111866a(iM111870b, iArr, c27757s5);
                if (i13 != -1) {
                    int i14 = iM111870b - i13;
                    if (c27757s5.m112016a()) {
                        i14--;
                    }
                    c27757s5.m112015a(Arrays.copyOfRange(iArr, i13, i14 + i13));
                }
                return iM111870b;
            } catch (Exception unused) {
                throw C27573a.m110993a();
            }
        }
        throw C27573a.m110993a();
    }

    /* renamed from: a */
    private static void m111866a(int i11, int[] iArr, C27757s5 c27757s5) throws C27573a {
        while (i11 < iArr[0]) {
            int i12 = iArr[i11];
            if (i12 == 923) {
                int i13 = iArr[i11 + 1];
                if (i13 == 0) {
                    StringBuilder sb2 = new StringBuilder();
                    i11 = m111870b(iArr, i11 + 2, sb2);
                    c27757s5.m112021c(sb2.toString());
                } else if (i13 == 3) {
                    StringBuilder sb3 = new StringBuilder();
                    i11 = m111870b(iArr, i11 + 2, sb3);
                    c27757s5.m112022d(sb3.toString());
                } else if (i13 == 4) {
                    StringBuilder sb4 = new StringBuilder();
                    i11 = m111870b(iArr, i11 + 2, sb4);
                    c27757s5.m112013a(sb4.toString());
                } else if (i13 == 1) {
                    StringBuilder sb5 = new StringBuilder();
                    i11 = m111863a(iArr, i11 + 2, sb5);
                    c27757s5.m112017b(Integer.parseInt(sb5.toString()));
                } else if (i13 == 2) {
                    StringBuilder sb6 = new StringBuilder();
                    i11 = m111863a(iArr, i11 + 2, sb6);
                    c27757s5.m112018b(Long.parseLong(sb6.toString()));
                } else if (i13 == 6) {
                    StringBuilder sb7 = new StringBuilder();
                    i11 = m111863a(iArr, i11 + 2, sb7);
                    c27757s5.m112011a(Integer.parseInt(sb7.toString()));
                } else if (i13 == 5) {
                    StringBuilder sb8 = new StringBuilder();
                    i11 = m111863a(iArr, i11 + 2, sb8);
                    c27757s5.m112012a(Long.parseLong(sb8.toString()));
                } else {
                    throw C27573a.m110993a();
                }
            } else if (i12 == 922) {
                i11++;
                c27757s5.m112014a(true);
            } else {
                throw C27573a.m110993a();
            }
        }
    }

    /* renamed from: a */
    private static void m111867a(int[] iArr, int[] iArr2, int i11, StringBuilder sb2) throws C27573a {
        b bVar = b.ALPHA;
        b bVar2 = bVar;
        int i12 = 0;
        while (i12 < i11) {
            int[] iArr3 = {i12, iArr[i12], 0};
            b[] bVarArrM111869a = {bVar, bVar2};
            switch (a.f104596a[bVar.ordinal()]) {
                case 1:
                    bVarArrM111869a = m111869a(sb2, iArr2, bVar, bVar2, iArr3);
                    break;
                case 2:
                    bVarArrM111869a = m111872c(sb2, iArr2, bVar, bVar2, iArr3);
                    break;
                case 3:
                    bVarArrM111869a = m111873d(sb2, iArr2, bVar, bVar2, iArr3);
                    break;
                case 4:
                    bVarArrM111869a = m111874e(sb2, iArr2, bVar, bVar2, iArr3);
                    break;
                case 5:
                    bVarArrM111869a = m111871b(sb2, iArr2, bVar, bVar2, iArr3);
                    break;
                case 6:
                    bVarArrM111869a = m111875f(sb2, iArr2, bVar, bVar2, iArr3);
                    break;
            }
            bVar = bVarArrM111869a[0];
            bVar2 = bVarArrM111869a[1];
            int i13 = iArr3[0];
            char c11 = (char) iArr3[2];
            if (c11 != 0) {
                sb2.append(c11);
            }
            i12 = i13 + 1;
        }
    }

    /* renamed from: a */
    private static b[] m111869a(StringBuilder sb2, int[] iArr, b bVar, b bVar2, int[] iArr2) throws C27573a {
        int i11 = iArr2[1];
        if (i11 < 26) {
            iArr2[2] = (char) (i11 + 65);
        } else if (i11 == 900) {
            bVar = b.ALPHA;
        } else if (i11 != 913) {
            switch (i11) {
                case 26:
                    iArr2[2] = 32;
                    break;
                case 27:
                    bVar = b.LOWER;
                    break;
                case 28:
                    bVar = b.MIXED;
                    break;
                case 29:
                    bVar2 = bVar;
                    bVar = b.PUNCT_SHIFT;
                    break;
                default:
                    throw C27573a.m110993a();
            }
        } else {
            sb2.append((char) iArr[iArr2[0]]);
        }
        return new b[]{bVar, bVar2};
    }

    /* renamed from: a */
    private static int m111859a(int i11, int[] iArr, Charset charset, int i12, StringBuilder sb2) throws C27573a {
        int iM111860a;
        int i13;
        int i14;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i15 = 0;
        long j11 = 0;
        boolean z11 = false;
        if (i11 == 901) {
            int[] iArr2 = new int[6];
            int i16 = i12 + 1;
            int i17 = iArr[i12];
            while (true) {
                i14 = iArr[0];
                if (i16 < i14 && !z11) {
                    int i18 = i15 + 1;
                    iArr2[i15] = i17;
                    j11 = (j11 * 900) + i17;
                    int i19 = i16 + 1;
                    i17 = iArr[i16];
                    if (i17 != 928) {
                        switch (i17) {
                            case 900:
                            case 901:
                            case 902:
                                break;
                            default:
                                switch (i17) {
                                    case DecodedBitStreamParser.f101814j /* 922 */:
                                    case DecodedBitStreamParser.f101813i /* 923 */:
                                    case 924:
                                        break;
                                    default:
                                        if (i18 % 5 != 0 || i18 <= 0) {
                                            i16 = i19;
                                            i15 = i18;
                                            break;
                                        } else {
                                            for (int i21 = 0; i21 < 6; i21++) {
                                                byteArrayOutputStream.write((byte) (j11 >> ((5 - i21) * 8)));
                                            }
                                            j11 = 0;
                                            i16 = i19;
                                            i15 = 0;
                                            break;
                                        }
                                        break;
                                }
                        }
                    }
                    z11 = true;
                    i15 = i18;
                }
            }
            if (i16 == i14 && i17 < 900) {
                iArr2[i15] = i17;
                i15++;
            }
            for (i13 = 0; i13 < i15; i13++) {
                byteArrayOutputStream.write((byte) iArr2[i13]);
            }
            iM111860a = i16;
        } else {
            iM111860a = i11 == 924 ? m111860a(i12, iArr, false, 0, 0L, byteArrayOutputStream) : i12;
        }
        sb2.append(new String(byteArrayOutputStream.toByteArray(), charset));
        return iM111860a;
    }

    /* renamed from: a */
    private static int m111860a(int i11, int[] iArr, boolean z11, int i12, long j11, ByteArrayOutputStream byteArrayOutputStream) throws C27573a {
        while (i11 < iArr[0] && !z11) {
            int i13 = i11 + 1;
            int i14 = iArr[i11];
            if (i14 < 900) {
                i12++;
                j11 = (j11 * 900) + i14;
                i11 = i13;
            } else {
                if (i14 != 928) {
                    switch (i14) {
                        default:
                            switch (i14) {
                                case DecodedBitStreamParser.f101814j /* 922 */:
                                case DecodedBitStreamParser.f101813i /* 923 */:
                                case 924:
                                    break;
                                default:
                                    throw C27573a.m110993a();
                            }
                        case 900:
                        case 901:
                        case 902:
                            z11 = true;
                            break;
                    }
                }
                z11 = true;
            }
            if (i12 % 5 == 0 && i12 > 0) {
                for (int i15 = 0; i15 < 6; i15++) {
                    byteArrayOutputStream.write((byte) (j11 >> ((5 - i15) * 8)));
                }
                j11 = 0;
                i12 = 0;
            }
        }
        return i11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0046, code lost:
    
        return r9;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int m111863a(int[] iArr, int i11, StringBuilder sb2) throws C27573a {
        int[] iArr2 = new int[15];
        boolean z11 = false;
        while (true) {
            int i12 = 0;
            while (true) {
                int i13 = iArr[0];
                if (i11 < i13 && !z11) {
                    int i14 = i11 + 1;
                    int i15 = iArr[i11];
                    if (i14 == i13) {
                        z11 = true;
                    }
                    if (i15 < 900) {
                        iArr2[i12] = i15;
                        i12++;
                        i11 = i14;
                    } else {
                        if (i15 != 900 && i15 != 901 && i15 != 928) {
                            switch (i15) {
                                case DecodedBitStreamParser.f101814j /* 922 */:
                                case DecodedBitStreamParser.f101813i /* 923 */:
                                case 924:
                                    break;
                                default:
                                    throw C27573a.m110993a();
                            }
                        }
                        z11 = true;
                    }
                    if (i12 % 15 == 0 || i15 == 902 || z11) {
                        if (i12 > 0) {
                            break;
                        }
                    }
                }
            }
            sb2.append(m111865a(iArr2, i12));
        }
    }

    /* renamed from: a */
    private static String m111865a(int[] iArr, int i11) throws C27573a {
        BigInteger bigIntegerAdd = BigInteger.ZERO;
        for (int i12 = 0; i12 < i11; i12++) {
            bigIntegerAdd = bigIntegerAdd.add(f104595c[(i11 - i12) - 1].multiply(BigInteger.valueOf(iArr[i12])));
        }
        String string = bigIntegerAdd.toString();
        if (string.charAt(0) == '1') {
            return string.substring(1);
        }
        throw C27573a.m110993a();
    }
}
