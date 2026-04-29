package com.google.zxing.pdf417.decoder;

import com.google.zxing.FormatException;
import io.noties.markwon.ext.latex.C34207e;
import java.math.BigInteger;
import java.util.Arrays;
import p637hx.C33704d;
import p637hx.C33709i;
import sx.C40106c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class DecodedBitStreamParser {

    /* renamed from: A */
    public static final char[] f101801A = ";<>@[\\]_`~!\r\t,:\n-.$/\"|*()?{}'".toCharArray();

    /* renamed from: B */
    public static final char[] f101802B = "0123456789&\r\t,:#-.$/+%*=^".toCharArray();

    /* renamed from: C */
    public static final BigInteger[] f101803C;

    /* renamed from: D */
    public static final int f101804D = 2;

    /* renamed from: a */
    public static final int f101805a = 900;

    /* renamed from: b */
    public static final int f101806b = 901;

    /* renamed from: c */
    public static final int f101807c = 902;

    /* renamed from: d */
    public static final int f101808d = 924;

    /* renamed from: e */
    public static final int f101809e = 925;

    /* renamed from: f */
    public static final int f101810f = 926;

    /* renamed from: g */
    public static final int f101811g = 927;

    /* renamed from: h */
    public static final int f101812h = 928;

    /* renamed from: i */
    public static final int f101813i = 923;

    /* renamed from: j */
    public static final int f101814j = 922;

    /* renamed from: k */
    public static final int f101815k = 913;

    /* renamed from: l */
    public static final int f101816l = 15;

    /* renamed from: m */
    public static final int f101817m = 0;

    /* renamed from: n */
    public static final int f101818n = 1;

    /* renamed from: o */
    public static final int f101819o = 2;

    /* renamed from: p */
    public static final int f101820p = 3;

    /* renamed from: q */
    public static final int f101821q = 4;

    /* renamed from: r */
    public static final int f101822r = 5;

    /* renamed from: s */
    public static final int f101823s = 6;

    /* renamed from: t */
    public static final int f101824t = 25;

    /* renamed from: u */
    public static final int f101825u = 27;

    /* renamed from: v */
    public static final int f101826v = 27;

    /* renamed from: w */
    public static final int f101827w = 28;

    /* renamed from: x */
    public static final int f101828x = 28;

    /* renamed from: y */
    public static final int f101829y = 29;

    /* renamed from: z */
    public static final int f101830z = 29;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Mode {
        ALPHA,
        LOWER,
        MIXED,
        PUNCT,
        ALPHA_SHIFT,
        PUNCT_SHIFT
    }

    /* renamed from: a */
    public static int m108766a(int i11, int[] iArr, int i12, C33709i c33709i) throws FormatException {
        int i13;
        int i14;
        boolean z11 = false;
        while (i12 < iArr[0] && !z11) {
            while (true) {
                i13 = iArr[0];
                if (i12 >= i13 || iArr[i12] != 927) {
                    break;
                }
                c33709i.m136524f(iArr[i12 + 1]);
                i12 += 2;
            }
            if (i12 >= i13 || iArr[i12] >= 900) {
                z11 = true;
            } else {
                long j11 = 0;
                int i15 = 0;
                while (true) {
                    i14 = i12 + 1;
                    j11 = (j11 * 900) + iArr[i12];
                    i15++;
                    if (i15 >= 5 || i14 >= iArr[0] || iArr[i14] >= 900) {
                        break;
                    }
                    i12 = i14;
                }
                if (i15 != 5 || (i11 != 924 && (i14 >= iArr[0] || iArr[i14] >= 900))) {
                    i14 -= i15;
                    while (i14 < iArr[0] && !z11) {
                        int i16 = i14 + 1;
                        int i17 = iArr[i14];
                        if (i17 < 900) {
                            c33709i.m136519a((byte) i17);
                            i14 = i16;
                        } else if (i17 == 927) {
                            i14 += 2;
                            c33709i.m136524f(iArr[i16]);
                        } else {
                            z11 = true;
                        }
                    }
                } else {
                    for (int i18 = 0; i18 < 6; i18++) {
                        c33709i.m136519a((byte) (j11 >> ((5 - i18) * 8)));
                    }
                }
                i12 = i14;
            }
        }
        return i12;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0078, code lost:
    
        m108770e(r2, r1, r5, r12, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007b, code lost:
    
        return r11;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:17:0x003a. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:18:0x003d. Please report as an issue. */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m108772g(int[] iArr, int i11, C33709i c33709i) throws FormatException {
        int i12 = iArr[0];
        int[] iArr2 = new int[(i12 - i11) * 2];
        int[] iArr3 = new int[(i12 - i11) * 2];
        Mode mode = Mode.ALPHA;
        boolean z11 = false;
        while (true) {
            int i13 = 0;
            while (i11 < iArr[0] && !z11) {
                int i14 = i11 + 1;
                int i15 = iArr[i11];
                if (i15 < 900) {
                    iArr2[i13] = i15 / 30;
                    iArr2[i13 + 1] = i15 % 30;
                    i13 += 2;
                } else if (i15 == 913) {
                    iArr2[i13] = 913;
                    i11 += 2;
                    iArr3[i13] = iArr[i14];
                    i13++;
                } else if (i15 != 927) {
                    if (i15 != 928) {
                        switch (i15) {
                            case 900:
                                iArr2[i13] = 900;
                                i13++;
                                break;
                            case 901:
                            case 902:
                                break;
                            default:
                                switch (i15) {
                                }
                        }
                    }
                    z11 = true;
                } else {
                    Mode modeM108770e = m108770e(iArr2, iArr3, i13, c33709i, mode);
                    i11 += 2;
                    c33709i.m136524f(iArr[i14]);
                    int i16 = iArr[0];
                    if (i11 > i16) {
                        throw FormatException.getFormatInstance();
                    }
                    mode = modeM108770e;
                    iArr3 = new int[(i16 - i11) * 2];
                    iArr2 = new int[(i16 - i11) * 2];
                }
                i11 = i14;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.zxing.pdf417.decoder.DecodedBitStreamParser$a */
    public static /* synthetic */ class C27037a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f101831a;

        static {
            int[] iArr = new int[Mode.values().length];
            f101831a = iArr;
            try {
                iArr[Mode.ALPHA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f101831a[Mode.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f101831a[Mode.MIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f101831a[Mode.PUNCT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f101831a[Mode.ALPHA_SHIFT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f101831a[Mode.PUNCT_SHIFT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    static {
        BigInteger[] bigIntegerArr = new BigInteger[16];
        f101803C = bigIntegerArr;
        bigIntegerArr[0] = BigInteger.ONE;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        bigIntegerArr[1] = bigIntegerValueOf;
        int i11 = 2;
        while (true) {
            BigInteger[] bigIntegerArr2 = f101803C;
            if (i11 >= bigIntegerArr2.length) {
                return;
            }
            bigIntegerArr2[i11] = bigIntegerArr2[i11 - 1].multiply(bigIntegerValueOf);
            i11++;
        }
    }

    /* renamed from: b */
    public static C33704d m108767b(int[] iArr, String str) throws FormatException {
        C33709i c33709i = new C33709i(iArr.length * 2);
        int iM108772g = m108772g(iArr, 1, c33709i);
        C40106c c40106c = new C40106c();
        while (iM108772g < iArr[0]) {
            int i11 = iM108772g + 1;
            int i12 = iArr[iM108772g];
            if (i12 != 913) {
                switch (i12) {
                    case 900:
                        iM108772g = m108772g(iArr, i11, c33709i);
                        continue;
                    case 901:
                        break;
                    case 902:
                        iM108772g = m108771f(iArr, i11, c33709i);
                        continue;
                    default:
                        switch (i12) {
                            case f101814j /* 922 */:
                            case f101813i /* 923 */:
                                throw FormatException.getFormatInstance();
                            case 924:
                                break;
                            case 925:
                                iM108772g += 2;
                                continue;
                            case 926:
                                iM108772g += 3;
                                continue;
                            case 927:
                                iM108772g += 2;
                                c33709i.m136524f(iArr[i11]);
                                continue;
                            case 928:
                                iM108772g = m108769d(iArr, i11, c40106c);
                                continue;
                            default:
                                iM108772g = m108772g(iArr, iM108772g, c33709i);
                                continue;
                        }
                }
                iM108772g = m108766a(i12, iArr, i11, c33709i);
            } else {
                iM108772g += 2;
                c33709i.m136520b((char) iArr[i11]);
            }
        }
        if (c33709i.m136526h() && c40106c.m163044c() == null) {
            throw FormatException.getFormatInstance();
        }
        C33704d c33704d = new C33704d(null, c33709i.toString(), null, str);
        c33704d.m136503p(c40106c);
        return c33704d;
    }

    /* renamed from: c */
    public static String m108768c(int[] iArr, int i11) throws FormatException {
        BigInteger bigIntegerAdd = BigInteger.ZERO;
        for (int i12 = 0; i12 < i11; i12++) {
            bigIntegerAdd = bigIntegerAdd.add(f101803C[(i11 - i12) - 1].multiply(BigInteger.valueOf(iArr[i12])));
        }
        String string = bigIntegerAdd.toString();
        if (string.charAt(0) == '1') {
            return string.substring(1);
        }
        throw FormatException.getFormatInstance();
    }

    /* renamed from: d */
    public static int m108769d(int[] iArr, int i11, C40106c c40106c) throws FormatException {
        int i12;
        if (i11 + 2 > iArr[0]) {
            throw FormatException.getFormatInstance();
        }
        int[] iArr2 = new int[2];
        int i13 = 0;
        while (i13 < 2) {
            iArr2[i13] = iArr[i11];
            i13++;
            i11++;
        }
        String strM108768c = m108768c(iArr2, 2);
        if (strM108768c.isEmpty()) {
            c40106c.m163061t(0);
        } else {
            try {
                c40106c.m163061t(Integer.parseInt(strM108768c));
            } catch (NumberFormatException unused) {
                throw FormatException.getFormatInstance();
            }
        }
        StringBuilder sb2 = new StringBuilder();
        while (i11 < iArr[0] && i11 < iArr.length && (i12 = iArr[i11]) != 922 && i12 != 923) {
            sb2.append(String.format("%03d", Integer.valueOf(i12)));
            i11++;
        }
        if (sb2.length() == 0) {
            throw FormatException.getFormatInstance();
        }
        c40106c.m163055n(sb2.toString());
        int i14 = iArr[i11] == 923 ? i11 + 1 : -1;
        while (i11 < iArr[0]) {
            int i15 = iArr[i11];
            if (i15 == 922) {
                i11++;
                c40106c.m163058q(true);
            } else {
                if (i15 != 923) {
                    throw FormatException.getFormatInstance();
                }
                switch (iArr[i11 + 1]) {
                    case 0:
                        C33709i c33709i = new C33709i();
                        i11 = m108772g(iArr, i11 + 2, c33709i);
                        c40106c.m163056o(c33709i.toString());
                        break;
                    case 1:
                        C33709i c33709i2 = new C33709i();
                        i11 = m108771f(iArr, i11 + 2, c33709i2);
                        try {
                            c40106c.m163060s(Integer.parseInt(c33709i2.toString()));
                            break;
                        } catch (NumberFormatException unused2) {
                            throw FormatException.getFormatInstance();
                        }
                    case 2:
                        C33709i c33709i3 = new C33709i();
                        i11 = m108771f(iArr, i11 + 2, c33709i3);
                        try {
                            c40106c.m163063v(Long.parseLong(c33709i3.toString()));
                            break;
                        } catch (NumberFormatException unused3) {
                            throw FormatException.getFormatInstance();
                        }
                    case 3:
                        C33709i c33709i4 = new C33709i();
                        i11 = m108772g(iArr, i11 + 2, c33709i4);
                        c40106c.m163062u(c33709i4.toString());
                        break;
                    case 4:
                        C33709i c33709i5 = new C33709i();
                        i11 = m108772g(iArr, i11 + 2, c33709i5);
                        c40106c.m163053l(c33709i5.toString());
                        break;
                    case 5:
                        C33709i c33709i6 = new C33709i();
                        i11 = m108771f(iArr, i11 + 2, c33709i6);
                        try {
                            c40106c.m163057p(Long.parseLong(c33709i6.toString()));
                            break;
                        } catch (NumberFormatException unused4) {
                            throw FormatException.getFormatInstance();
                        }
                    case 6:
                        C33709i c33709i7 = new C33709i();
                        i11 = m108771f(iArr, i11 + 2, c33709i7);
                        try {
                            c40106c.m163054m(Integer.parseInt(c33709i7.toString()));
                            break;
                        } catch (NumberFormatException unused5) {
                            throw FormatException.getFormatInstance();
                        }
                    default:
                        throw FormatException.getFormatInstance();
                }
            }
        }
        if (i14 != -1) {
            int i16 = i11 - i14;
            if (c40106c.m163052k()) {
                i16--;
            }
            if (i16 > 0) {
                c40106c.m163059r(Arrays.copyOfRange(iArr, i14, i16 + i14));
            }
        }
        return i11;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0020. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004e A[FALL_THROUGH, PHI: r2 r3 r4
  0x004e: PHI (r2v15 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode) = 
  (r2v3 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r2v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r2v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r2v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r2v7 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r2v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r2v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r2v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r2v10 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r2v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r2v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r2v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r2v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r2v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
 binds: [B:71:0x00db, B:73:0x00e1, B:67:0x00cd, B:69:0x00d2, B:59:0x00b5, B:61:0x00ba, B:54:0x00a9, B:57:0x00af, B:45:0x0090, B:47:0x0095, B:41:0x0084, B:43:0x0088, B:24:0x0050, B:22:0x004d] A[DONT_GENERATE, DONT_INLINE]
  0x004e: PHI (r3v12 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode) = 
  (r3v2 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r3v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r3v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r3v3 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r3v4 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r3v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r3v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r3v5 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r3v6 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r3v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r3v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r3v7 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r3v14 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r3v15 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
 binds: [B:71:0x00db, B:73:0x00e1, B:67:0x00cd, B:69:0x00d2, B:59:0x00b5, B:61:0x00ba, B:54:0x00a9, B:57:0x00af, B:45:0x0090, B:47:0x0095, B:41:0x0084, B:43:0x0088, B:24:0x0050, B:22:0x004d] A[DONT_GENERATE, DONT_INLINE]
  0x004e: PHI (r4v13 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode) = 
  (r4v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r4v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r4v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r4v3 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r4v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r4v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r4v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r4v6 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r4v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r4v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r4v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r4v9 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r4v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
  (r4v1 com.google.zxing.pdf417.decoder.DecodedBitStreamParser$Mode)
 binds: [B:71:0x00db, B:73:0x00e1, B:67:0x00cd, B:69:0x00d2, B:59:0x00b5, B:61:0x00ba, B:54:0x00a9, B:57:0x00af, B:45:0x0090, B:47:0x0095, B:41:0x0084, B:43:0x0088, B:24:0x0050, B:22:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009c  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Mode m108770e(int[] iArr, int[] iArr2, int i11, C33709i c33709i, Mode mode) {
        int i12;
        char c11;
        Mode mode2;
        char c12;
        Mode mode3;
        Mode mode4 = mode;
        Mode mode5 = mode4;
        Mode mode6 = mode5;
        int i13 = 0;
        while (i13 < i11) {
            int i14 = iArr[i13];
            int i15 = C27037a.f101831a[mode5.ordinal()];
            char c13 = C34207e.f129636e;
            switch (i15) {
                case 1:
                    if (i14 < 26) {
                        i12 = i14 + 65;
                        c11 = (char) i12;
                        Mode mode7 = mode6;
                        mode6 = mode5;
                        c12 = c11;
                        mode3 = mode7;
                        break;
                    } else {
                        if (i14 != 900) {
                            if (i14 != 913) {
                                switch (i14) {
                                    case 26:
                                        break;
                                    case 27:
                                        mode4 = Mode.LOWER;
                                        break;
                                    case 28:
                                        mode4 = Mode.MIXED;
                                        break;
                                    case 29:
                                        mode6 = mode5;
                                        mode5 = Mode.PUNCT_SHIFT;
                                    default:
                                        c13 = 0;
                                        break;
                                }
                                mode3 = mode6;
                                mode6 = mode5;
                                c12 = c13;
                                break;
                            } else {
                                c33709i.m136520b((char) iArr2[i13]);
                            }
                            c13 = 0;
                            mode3 = mode6;
                            mode6 = mode5;
                            c12 = c13;
                        } else {
                            mode4 = Mode.ALPHA;
                        }
                        mode5 = mode4;
                        c13 = 0;
                        mode3 = mode6;
                        mode6 = mode5;
                        c12 = c13;
                    }
                case 2:
                    if (i14 < 26) {
                        i12 = i14 + 97;
                        c11 = (char) i12;
                        Mode mode72 = mode6;
                        mode6 = mode5;
                        c12 = c11;
                        mode3 = mode72;
                        break;
                    } else {
                        if (i14 != 900) {
                            if (i14 != 913) {
                                switch (i14) {
                                    case 27:
                                        mode2 = Mode.ALPHA_SHIFT;
                                        Mode mode8 = mode2;
                                        mode6 = mode5;
                                        mode5 = mode8;
                                    case 28:
                                        mode4 = Mode.MIXED;
                                        break;
                                    case 29:
                                        mode2 = Mode.PUNCT_SHIFT;
                                        Mode mode82 = mode2;
                                        mode6 = mode5;
                                        mode5 = mode82;
                                }
                                mode3 = mode6;
                                mode6 = mode5;
                                c12 = c13;
                                break;
                            } else {
                                c33709i.m136520b((char) iArr2[i13]);
                            }
                            c13 = 0;
                            mode3 = mode6;
                            mode6 = mode5;
                            c12 = c13;
                        } else {
                            mode4 = Mode.ALPHA;
                        }
                        mode5 = mode4;
                        c13 = 0;
                        mode3 = mode6;
                        mode6 = mode5;
                        c12 = c13;
                    }
                case 3:
                    if (i14 < 25) {
                        c11 = f101802B[i14];
                        Mode mode722 = mode6;
                        mode6 = mode5;
                        c12 = c11;
                        mode3 = mode722;
                        break;
                    } else if (i14 == 900) {
                        mode4 = Mode.ALPHA;
                        mode5 = mode4;
                        c13 = 0;
                        mode3 = mode6;
                        mode6 = mode5;
                        c12 = c13;
                        break;
                    } else {
                        if (i14 != 913) {
                            switch (i14) {
                                case 25:
                                    mode4 = Mode.PUNCT;
                                    mode5 = mode4;
                                case 27:
                                    mode4 = Mode.LOWER;
                                    mode5 = mode4;
                                case 29:
                                    mode6 = mode5;
                                    mode5 = Mode.PUNCT_SHIFT;
                            }
                            mode3 = mode6;
                            mode6 = mode5;
                            c12 = c13;
                        } else {
                            c33709i.m136520b((char) iArr2[i13]);
                        }
                        c13 = 0;
                        mode3 = mode6;
                        mode6 = mode5;
                        c12 = c13;
                    }
                case 4:
                    if (i14 >= 29) {
                        if (i14 == 29 || i14 == 900) {
                            mode4 = Mode.ALPHA;
                            mode5 = mode4;
                        } else if (i14 == 913) {
                            c33709i.m136520b((char) iArr2[i13]);
                        }
                        mode3 = mode6;
                        mode6 = mode5;
                        c12 = 0;
                        break;
                    } else {
                        c11 = f101801A[i14];
                        Mode mode7222 = mode6;
                        mode6 = mode5;
                        c12 = c11;
                        mode3 = mode7222;
                        break;
                    }
                case 5:
                    if (i14 < 26) {
                        c12 = (char) (i14 + 65);
                        mode3 = mode6;
                        break;
                    } else if (i14 != 26) {
                        mode5 = i14 != 900 ? mode6 : Mode.ALPHA;
                        c13 = 0;
                        mode3 = mode6;
                        mode6 = mode5;
                        c12 = c13;
                        break;
                    } else {
                        mode5 = mode6;
                        mode3 = mode6;
                        mode6 = mode5;
                        c12 = c13;
                    }
                case 6:
                    if (i14 < 29) {
                        c12 = f101801A[i14];
                        mode3 = mode6;
                        break;
                    } else if (i14 == 29 || i14 == 900) {
                        mode5 = Mode.ALPHA;
                        mode3 = mode6;
                        mode6 = mode5;
                        c12 = 0;
                        break;
                    } else {
                        if (i14 == 913) {
                            c33709i.m136520b((char) iArr2[i13]);
                        }
                        mode3 = mode6;
                        c12 = 0;
                    }
                default:
                    mode3 = mode6;
                    mode6 = mode5;
                    c12 = 0;
                    break;
            }
            if (c12 != 0) {
                c33709i.m136520b(c12);
            }
            i13++;
            mode5 = mode6;
            mode6 = mode3;
        }
        return mode4;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x003c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0007 A[SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m108771f(int[] iArr, int i11, C33709i c33709i) throws FormatException {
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
                    } else {
                        if (i15 != 900 && i15 != 901 && i15 != 927 && i15 != 928) {
                            switch (i15) {
                            }
                            if (i12 % 15 == 0 || i15 == 902 || z11) {
                                if (i12 > 0) {
                                    break;
                                }
                            }
                        }
                        z11 = true;
                        if (i12 % 15 == 0) {
                        }
                        if (i12 > 0) {
                        }
                    }
                    i11 = i14;
                    if (i12 % 15 == 0) {
                    }
                    if (i12 > 0) {
                        break;
                    }
                }
            }
            c33709i.m136522d(m108768c(iArr2, i12));
        }
        return i11;
    }
}
