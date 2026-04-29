package com.google.zxing.qrcode.encoder;

import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.qrcode.decoder.C27061g;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import com.google.zxing.qrcode.encoder.MinimalEncoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import p637hx.C33701a;
import p637hx.C33715o;
import p698jx.C35226a;
import p698jx.C35229d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.qrcode.encoder.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27073c {

    /* renamed from: a */
    public static final int[] f101948a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    /* renamed from: b */
    public static final Charset f101949b = StandardCharsets.ISO_8859_1;

    /* renamed from: l */
    public static Mode m109009l(String str) {
        return m109010m(str, null);
    }

    /* renamed from: n */
    public static C27061g m109011n(int i11, ErrorCorrectionLevel errorCorrectionLevel) throws WriterException {
        for (int i12 = 1; i12 <= 40; i12++) {
            C27061g c27061gM108894i = C27061g.m108894i(i12);
            if (m109021x(i11, c27061gM108894i, errorCorrectionLevel)) {
                return c27061gM108894i;
            }
        }
        throw new WriterException("Data too big");
    }

    /* renamed from: o */
    public static C27076f m109012o(String str, ErrorCorrectionLevel errorCorrectionLevel) throws WriterException {
        return m109013p(str, errorCorrectionLevel, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C27076f m109013p(String str, ErrorCorrectionLevel errorCorrectionLevel, Map<EncodeHintType, ?> map) throws NumberFormatException, WriterException {
        boolean z11;
        boolean z12;
        C27061g c27061gM109019v;
        C27061g c27061gM108980e;
        C33701a c33701a;
        Mode mode;
        CharacterSetECI characterSetECI;
        int iM109008k;
        boolean z13 = false;
        if (map != null) {
            EncodeHintType encodeHintType = EncodeHintType.GS1_FORMAT;
            z11 = map.containsKey(encodeHintType) && Boolean.parseBoolean(map.get(encodeHintType).toString());
        }
        if (map != null) {
            EncodeHintType encodeHintType2 = EncodeHintType.QR_COMPACT;
            z12 = map.containsKey(encodeHintType2) && Boolean.parseBoolean(map.get(encodeHintType2).toString());
        }
        Object obj = f101949b;
        if (map != null && map.containsKey(EncodeHintType.CHARACTER_SET)) {
            z13 = true;
        }
        Charset charsetForName = z13 ? Charset.forName(map.get(EncodeHintType.CHARACTER_SET).toString()) : obj;
        if (z12) {
            mode = Mode.BYTE;
            if (charsetForName.equals(obj)) {
                charsetForName = null;
            }
            MinimalEncoder.C27070c c27070cM108958i = MinimalEncoder.m108958i(str, null, charsetForName, z11, errorCorrectionLevel);
            c33701a = new C33701a();
            c27070cM108958i.m108977b(c33701a);
            c27061gM108980e = c27070cM108958i.m108980e();
        } else {
            Mode modeM109010m = m109010m(str, charsetForName);
            C33701a c33701a2 = new C33701a();
            Mode mode2 = Mode.BYTE;
            if (modeM109010m == mode2 && z13 && (characterSetECI = CharacterSetECI.getCharacterSetECI(charsetForName)) != null) {
                m109001d(characterSetECI, c33701a2);
            }
            if (z11) {
                m109004g(Mode.FNC1_FIRST_POSITION, c33701a2);
            }
            m109004g(modeM109010m, c33701a2);
            C33701a c33701a3 = new C33701a();
            m109000c(str, modeM109010m, c33701a3, charsetForName);
            if (map != null) {
                EncodeHintType encodeHintType3 = EncodeHintType.QR_VERSION;
                if (map.containsKey(encodeHintType3)) {
                    c27061gM109019v = C27061g.m108894i(Integer.parseInt(map.get(encodeHintType3).toString()));
                    if (!m109021x(m109006i(modeM109010m, c33701a2, c33701a3, c27061gM109019v), c27061gM109019v, errorCorrectionLevel)) {
                        throw new WriterException("Data too big for requested version");
                    }
                } else {
                    c27061gM109019v = m109019v(errorCorrectionLevel, modeM109010m, c33701a2, c33701a3);
                }
                C33701a c33701a4 = new C33701a();
                c33701a4.m136440b(c33701a2);
                m109003f(modeM109010m == mode2 ? c33701a3.m136451o() : str.length(), c27061gM109019v, modeM109010m, c33701a4);
                c33701a4.m136440b(c33701a3);
                c27061gM108980e = c27061gM109019v;
                c33701a = c33701a4;
                mode = modeM109010m;
            }
        }
        C27061g.b bVarM108898f = c27061gM108980e.m108898f(errorCorrectionLevel);
        int iM108899h = c27061gM108980e.m108899h() - bVarM108898f.m108906d();
        m109020w(iM108899h, c33701a);
        C33701a c33701aM109017t = m109017t(c33701a, c27061gM108980e.m108899h(), iM108899h, bVarM108898f.m108905c());
        C27076f c27076f = new C27076f();
        c27076f.m109055g(errorCorrectionLevel);
        c27076f.m109058j(mode);
        c27076f.m109059k(c27061gM108980e);
        int iM108897e = c27061gM108980e.m108897e();
        C27072b c27072b = new C27072b(iM108897e, iM108897e);
        if (map != null) {
            EncodeHintType encodeHintType4 = EncodeHintType.QR_MASK_PATTERN;
            if (map.containsKey(encodeHintType4)) {
                iM109008k = Integer.parseInt(map.get(encodeHintType4).toString());
                if (!C27076f.m109049f(iM109008k)) {
                    iM109008k = -1;
                }
            }
        }
        if (iM109008k == -1) {
            iM109008k = m109008k(c33701aM109017t, errorCorrectionLevel, c27061gM108980e, c27072b);
        }
        c27076f.m109056h(iM109008k);
        C27075e.m109030a(c33701aM109017t, errorCorrectionLevel, c27061gM108980e, iM109008k, c27072b);
        c27076f.m109057i(c27072b);
        return c27076f;
    }

    /* renamed from: q */
    public static byte[] m109014q(byte[] bArr, int i11) {
        int length = bArr.length;
        int[] iArr = new int[length + i11];
        for (int i12 = 0; i12 < length; i12++) {
            iArr[i12] = bArr[i12] & 255;
        }
        new C35229d(C35226a.f133068l).m140184b(iArr, i11);
        byte[] bArr2 = new byte[i11];
        for (int i13 = 0; i13 < i11; i13++) {
            bArr2[i13] = (byte) iArr[length + i13];
        }
        return bArr2;
    }

    /* renamed from: v */
    public static C27061g m109019v(ErrorCorrectionLevel errorCorrectionLevel, Mode mode, C33701a c33701a, C33701a c33701a2) throws WriterException {
        return m109011n(m109006i(mode, c33701a, c33701a2, m109011n(m109006i(mode, c33701a, c33701a2, C27061g.m108894i(1)), errorCorrectionLevel)), errorCorrectionLevel);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.zxing.qrcode.encoder.c$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f101950a;

        static {
            int[] iArr = new int[Mode.values().length];
            f101950a = iArr;
            try {
                iArr[Mode.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f101950a[Mode.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f101950a[Mode.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f101950a[Mode.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: c */
    public static void m109000c(String str, Mode mode, C33701a c33701a, Charset charset) throws WriterException {
        int i11 = a.f101950a[mode.ordinal()];
        if (i11 == 1) {
            m109005h(str, c33701a);
            return;
        }
        if (i11 == 2) {
            m108999b(str, c33701a);
            return;
        }
        if (i11 == 3) {
            m108998a(str, c33701a, charset);
        } else {
            if (i11 == 4) {
                m109002e(str, c33701a);
                return;
            }
            throw new WriterException("Invalid mode: " + mode);
        }
    }

    /* renamed from: d */
    public static void m109001d(CharacterSetECI characterSetECI, C33701a c33701a) {
        c33701a.m136441c(Mode.ECI.getBits(), 4);
        c33701a.m136441c(characterSetECI.getValue(), 8);
    }

    /* renamed from: e */
    public static void m109002e(String str, C33701a c33701a) throws WriterException {
        int i11;
        byte[] bytes = str.getBytes(C33715o.f129066b);
        if (bytes.length % 2 != 0) {
            throw new WriterException("Kanji byte size not even");
        }
        int length = bytes.length - 1;
        for (int i12 = 0; i12 < length; i12 += 2) {
            int i13 = ((bytes[i12] & 255) << 8) | (bytes[i12 + 1] & 255);
            int i14 = 33088;
            if (i13 >= 33088 && i13 <= 40956) {
                i11 = i13 - i14;
            } else if (i13 < 57408 || i13 > 60351) {
                i11 = -1;
            } else {
                i14 = 49472;
                i11 = i13 - i14;
            }
            if (i11 == -1) {
                throw new WriterException("Invalid byte sequence");
            }
            c33701a.m136441c(((i11 >> 8) * 192) + (i11 & 255), 13);
        }
    }

    /* renamed from: m */
    public static Mode m109010m(String str, Charset charset) {
        if (C33715o.f129066b.equals(charset) && m109018u(str)) {
            return Mode.KANJI;
        }
        boolean z11 = false;
        boolean z12 = false;
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt >= '0' && cCharAt <= '9') {
                z12 = true;
            } else {
                if (m109015r(cCharAt) == -1) {
                    return Mode.BYTE;
                }
                z11 = true;
            }
        }
        return z11 ? Mode.ALPHANUMERIC : z12 ? Mode.NUMERIC : Mode.BYTE;
    }

    /* renamed from: r */
    public static int m109015r(int i11) {
        int[] iArr = f101948a;
        if (i11 < iArr.length) {
            return iArr[i11];
        }
        return -1;
    }

    /* renamed from: s */
    public static void m109016s(int i11, int i12, int i13, int i14, int[] iArr, int[] iArr2) throws WriterException {
        if (i14 >= i13) {
            throw new WriterException("Block ID too large");
        }
        int i15 = i11 % i13;
        int i16 = i13 - i15;
        int i17 = i11 / i13;
        int i18 = i17 + 1;
        int i19 = i12 / i13;
        int i21 = i19 + 1;
        int i22 = i17 - i19;
        int i23 = i18 - i21;
        if (i22 != i23) {
            throw new WriterException("EC bytes mismatch");
        }
        if (i13 != i16 + i15) {
            throw new WriterException("RS blocks mismatch");
        }
        if (i11 != ((i19 + i22) * i16) + ((i21 + i23) * i15)) {
            throw new WriterException("Total bytes mismatch");
        }
        if (i14 < i16) {
            iArr[0] = i19;
            iArr2[0] = i22;
        } else {
            iArr[0] = i21;
            iArr2[0] = i23;
        }
    }

    /* renamed from: u */
    public static boolean m109018u(String str) {
        byte[] bytes = str.getBytes(C33715o.f129066b);
        int length = bytes.length;
        if (length % 2 != 0) {
            return false;
        }
        for (int i11 = 0; i11 < length; i11 += 2) {
            int i12 = bytes[i11] & 255;
            if ((i12 < 129 || i12 > 159) && (i12 < 224 || i12 > 235)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: w */
    public static void m109020w(int i11, C33701a c33701a) throws WriterException {
        int i12 = i11 * 8;
        if (c33701a.m136450n() > i12) {
            throw new WriterException("data bits cannot fit in the QR Code" + c33701a.m136450n() + " > " + i12);
        }
        for (int i13 = 0; i13 < 4 && c33701a.m136450n() < i12; i13++) {
            c33701a.m136439a(false);
        }
        int iM136450n = c33701a.m136450n() & 7;
        if (iM136450n > 0) {
            while (iM136450n < 8) {
                c33701a.m136439a(false);
                iM136450n++;
            }
        }
        int iM136451o = i11 - c33701a.m136451o();
        for (int i14 = 0; i14 < iM136451o; i14++) {
            c33701a.m136441c((i14 & 1) == 0 ? 236 : 17, 8);
        }
        if (c33701a.m136450n() != i12) {
            throw new WriterException("Bits size does not equal capacity");
        }
    }

    /* renamed from: a */
    public static void m108998a(String str, C33701a c33701a, Charset charset) {
        for (byte b11 : str.getBytes(charset)) {
            c33701a.m136441c(b11, 8);
        }
    }

    /* renamed from: b */
    public static void m108999b(CharSequence charSequence, C33701a c33701a) throws WriterException {
        int length = charSequence.length();
        int i11 = 0;
        while (i11 < length) {
            int iM109015r = m109015r(charSequence.charAt(i11));
            if (iM109015r != -1) {
                int i12 = i11 + 1;
                if (i12 < length) {
                    int iM109015r2 = m109015r(charSequence.charAt(i12));
                    if (iM109015r2 != -1) {
                        c33701a.m136441c((iM109015r * 45) + iM109015r2, 11);
                        i11 += 2;
                    } else {
                        throw new WriterException();
                    }
                } else {
                    c33701a.m136441c(iM109015r, 6);
                    i11 = i12;
                }
            } else {
                throw new WriterException();
            }
        }
    }

    /* renamed from: f */
    public static void m109003f(int i11, C27061g c27061g, Mode mode, C33701a c33701a) throws WriterException {
        int characterCountBits = mode.getCharacterCountBits(c27061g);
        int i12 = 1 << characterCountBits;
        if (i11 < i12) {
            c33701a.m136441c(i11, characterCountBits);
            return;
        }
        throw new WriterException(i11 + " is bigger than " + (i12 - 1));
    }

    /* renamed from: g */
    public static void m109004g(Mode mode, C33701a c33701a) {
        c33701a.m136441c(mode.getBits(), 4);
    }

    /* renamed from: h */
    public static void m109005h(CharSequence charSequence, C33701a c33701a) {
        int length = charSequence.length();
        int i11 = 0;
        while (i11 < length) {
            int iCharAt = charSequence.charAt(i11) - '0';
            int i12 = i11 + 2;
            if (i12 < length) {
                c33701a.m136441c((iCharAt * 100) + ((charSequence.charAt(i11 + 1) - '0') * 10) + (charSequence.charAt(i12) - '0'), 10);
                i11 += 3;
            } else {
                i11++;
                if (i11 < length) {
                    c33701a.m136441c((iCharAt * 10) + (charSequence.charAt(i11) - '0'), 7);
                    i11 = i12;
                } else {
                    c33701a.m136441c(iCharAt, 4);
                }
            }
        }
    }

    /* renamed from: i */
    public static int m109006i(Mode mode, C33701a c33701a, C33701a c33701a2, C27061g c27061g) {
        return c33701a.m136450n() + mode.getCharacterCountBits(c27061g) + c33701a2.m136450n();
    }

    /* renamed from: j */
    public static int m109007j(C27072b c27072b) {
        return C27074d.m109022a(c27072b) + C27074d.m109024c(c27072b) + C27074d.m109025d(c27072b) + C27074d.m109026e(c27072b);
    }

    /* renamed from: k */
    public static int m109008k(C33701a c33701a, ErrorCorrectionLevel errorCorrectionLevel, C27061g c27061g, C27072b c27072b) throws WriterException {
        int i11 = Integer.MAX_VALUE;
        int i12 = -1;
        for (int i13 = 0; i13 < 8; i13++) {
            C27075e.m109030a(c33701a, errorCorrectionLevel, c27061g, i13, c27072b);
            int iM109007j = m109007j(c27072b);
            if (iM109007j < i11) {
                i12 = i13;
                i11 = iM109007j;
            }
        }
        return i12;
    }

    /* renamed from: t */
    public static C33701a m109017t(C33701a c33701a, int i11, int i12, int i13) throws WriterException {
        if (c33701a.m136451o() == i12) {
            ArrayList arrayList = new ArrayList(i13);
            int i14 = 0;
            int i15 = 0;
            int iMax = 0;
            int iMax2 = 0;
            while (i14 < i13) {
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                int i16 = i11;
                int i17 = i12;
                int i18 = i13;
                m109016s(i16, i17, i18, i14, iArr, iArr2);
                int i19 = iArr[0];
                byte[] bArr = new byte[i19];
                c33701a.m136457v(i15 * 8, bArr, 0, i19);
                byte[] bArrM109014q = m109014q(bArr, iArr2[0]);
                arrayList.add(new C27071a(bArr, bArrM109014q));
                iMax = Math.max(iMax, i19);
                iMax2 = Math.max(iMax2, bArrM109014q.length);
                i15 += iArr[0];
                i14++;
                i11 = i16;
                i12 = i17;
                i13 = i18;
            }
            int i21 = i11;
            if (i12 == i15) {
                C33701a c33701a2 = new C33701a();
                for (int i22 = 0; i22 < iMax; i22++) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        byte[] bArrM108988a = ((C27071a) it.next()).m108988a();
                        if (i22 < bArrM108988a.length) {
                            c33701a2.m136441c(bArrM108988a[i22], 8);
                        }
                    }
                }
                for (int i23 = 0; i23 < iMax2; i23++) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        byte[] bArrM108989b = ((C27071a) it2.next()).m108989b();
                        if (i23 < bArrM108989b.length) {
                            c33701a2.m136441c(bArrM108989b[i23], 8);
                        }
                    }
                }
                if (i21 == c33701a2.m136451o()) {
                    return c33701a2;
                }
                throw new WriterException("Interleaving error: " + i21 + " and " + c33701a2.m136451o() + " differ.");
            }
            throw new WriterException("Data bytes does not match offset");
        }
        throw new WriterException("Number of bits and data bytes does not match");
    }

    /* renamed from: x */
    public static boolean m109021x(int i11, C27061g c27061g, ErrorCorrectionLevel errorCorrectionLevel) {
        if (c27061g.m108899h() - c27061g.m108898f(errorCorrectionLevel).m108906d() >= (i11 + 7) / 8) {
            return true;
        }
        return false;
    }
}
