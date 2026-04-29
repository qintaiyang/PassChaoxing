package p1030vx;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.google.zxing.WriterException;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.pdf417.encoder.Compaction;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import kotlin.p721io.encoding.Base64;
import p637hx.C33713m;
import p637hx.InterfaceC33708h;
import p794nx.C38027b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vx.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C40840f {

    /* renamed from: a */
    public static final int f148615a = 0;

    /* renamed from: b */
    public static final int f148616b = 1;

    /* renamed from: c */
    public static final int f148617c = 2;

    /* renamed from: d */
    public static final int f148618d = 0;

    /* renamed from: e */
    public static final int f148619e = 1;

    /* renamed from: f */
    public static final int f148620f = 2;

    /* renamed from: g */
    public static final int f148621g = 3;

    /* renamed from: h */
    public static final int f148622h = 900;

    /* renamed from: i */
    public static final int f148623i = 901;

    /* renamed from: j */
    public static final int f148624j = 902;

    /* renamed from: k */
    public static final int f148625k = 913;

    /* renamed from: l */
    public static final int f148626l = 924;

    /* renamed from: m */
    public static final int f148627m = 925;

    /* renamed from: n */
    public static final int f148628n = 926;

    /* renamed from: o */
    public static final int f148629o = 927;

    /* renamed from: r */
    public static final byte[] f148632r;

    /* renamed from: u */
    public static final /* synthetic */ boolean f148635u = false;

    /* renamed from: p */
    public static final byte[] f148630p = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, ISO7816.INS_DISABLE_VERIF_REQ, 13, 9, ISO7816.INS_RESET_RETRY_CTR, 58, 35, 45, 46, ISO7816.INS_CHANGE_REF_DATA, InterfaceC3877j.a.f7824c0, 43, 37, 42, Base64.f133528k, 94, 0, ISO7816.INS_VERIFY_20, 0, 0, 0};

    /* renamed from: q */
    public static final byte[] f148631q = {59, 60, 62, InterfaceC3877j.a.f7832g0, 91, 92, 93, 95, 96, InterfaceC3877j.a.f7794C0, ISO7816.INS_VERIFY_21, 13, 9, ISO7816.INS_RESET_RETRY_CTR, 58, 10, 45, 46, ISO7816.INS_CHANGE_REF_DATA, InterfaceC3877j.a.f7824c0, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, InterfaceC3877j.a.f7790A0, 42, 40, 41, 63, InterfaceC3877j.a.f7870z0, InterfaceC3877j.a.f7792B0, 39, 0};

    /* renamed from: s */
    public static final byte[] f148633s = new byte[128];

    /* renamed from: t */
    public static final Charset f148634t = StandardCharsets.ISO_8859_1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: vx.f$b */
    public static final class b implements InterfaceC33708h {

        /* renamed from: a */
        public String f148637a;

        public /* synthetic */ b(String str, a aVar) {
            this(str);
        }

        @Override // p637hx.InterfaceC33708h
        /* renamed from: a */
        public int mo136516a(int i11) {
            return -1;
        }

        @Override // p637hx.InterfaceC33708h
        /* renamed from: b */
        public boolean mo136517b(int i11, int i12) {
            return i11 + i12 <= this.f148637a.length();
        }

        @Override // p637hx.InterfaceC33708h
        /* renamed from: c */
        public boolean mo136518c(int i11) {
            return false;
        }

        public b(String str) {
            this.f148637a = str;
        }

        @Override // p637hx.InterfaceC33708h
        public char charAt(int i11) {
            return this.f148637a.charAt(i11);
        }

        @Override // p637hx.InterfaceC33708h
        public int length() {
            return this.f148637a.length();
        }

        @Override // p637hx.InterfaceC33708h
        public CharSequence subSequence(int i11, int i12) {
            return this.f148637a.subSequence(i11, i12);
        }

        public String toString() {
            return this.f148637a;
        }
    }

    /* renamed from: d */
    public static void m165804d(byte[] bArr, int i11, int i12, int i13, StringBuilder sb2) {
        int i14;
        if (i12 == 1 && i13 == 0) {
            sb2.append((char) 913);
        } else if (i12 % 6 == 0) {
            sb2.append((char) 924);
        } else {
            sb2.append((char) 901);
        }
        if (i12 >= 6) {
            char[] cArr = new char[5];
            i14 = i11;
            while ((i11 + i12) - i14 >= 6) {
                long j11 = 0;
                for (int i15 = 0; i15 < 6; i15++) {
                    j11 = (j11 << 8) + (bArr[i14 + i15] & 255);
                }
                for (int i16 = 0; i16 < 5; i16++) {
                    cArr[i16] = (char) (j11 % 900);
                    j11 /= 900;
                }
                for (int i17 = 4; i17 >= 0; i17--) {
                    sb2.append(cArr[i17]);
                }
                i14 += 6;
            }
        } else {
            i14 = i11;
        }
        while (i14 < i11 + i12) {
            sb2.append((char) (bArr[i14] & 255));
            i14++;
        }
    }

    /* renamed from: f */
    public static void m165806f(InterfaceC33708h interfaceC33708h, int i11, int i12, int i13, StringBuilder sb2) throws WriterException {
        int iMin = Math.min(i12 + i11, interfaceC33708h.length());
        int i14 = i11;
        while (true) {
            if (i14 >= iMin || !interfaceC33708h.mo136518c(i14)) {
                int i15 = i14;
                while (i15 < iMin && !interfaceC33708h.mo136518c(i15)) {
                    i15++;
                }
                int i16 = i15 - i14;
                if (i16 <= 0) {
                    return;
                }
                m165804d(m165816p(interfaceC33708h, i14, i15), 0, i16, i14 == i11 ? i13 : 1, sb2);
                i14 = i15;
            } else {
                m165809i(interfaceC33708h.mo136516a(i14), sb2);
                i14++;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: vx.f$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f148636a;

        static {
            int[] iArr = new int[Compaction.values().length];
            f148636a = iArr;
            try {
                iArr[Compaction.TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f148636a[Compaction.BYTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f148636a[Compaction.NUMERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        byte[] bArr = new byte[128];
        f148632r = bArr;
        Arrays.fill(bArr, (byte) -1);
        int i11 = 0;
        int i12 = 0;
        while (true) {
            byte[] bArr2 = f148630p;
            if (i12 >= bArr2.length) {
                break;
            }
            byte b11 = bArr2[i12];
            if (b11 > 0) {
                f148632r[b11] = (byte) i12;
            }
            i12++;
        }
        Arrays.fill(f148633s, (byte) -1);
        while (true) {
            byte[] bArr3 = f148631q;
            if (i11 >= bArr3.length) {
                return;
            }
            byte b12 = bArr3[i11];
            if (b12 > 0) {
                f148633s[b12] = (byte) i11;
            }
            i11++;
        }
    }

    /* renamed from: a */
    public static int m165801a(InterfaceC33708h interfaceC33708h, int i11, Charset charset) throws WriterException {
        CharsetEncoder charsetEncoderNewEncoder = charset == null ? null : charset.newEncoder();
        int length = interfaceC33708h.length();
        int i12 = i11;
        while (i12 < length) {
            int i13 = 0;
            int i14 = i12;
            while (i13 < 13 && !interfaceC33708h.mo136518c(i14) && m165812l(interfaceC33708h.charAt(i14)) && (i14 = i12 + (i13 = i13 + 1)) < length) {
            }
            if (i13 >= 13) {
                return i12 - i11;
            }
            if (charsetEncoderNewEncoder != null && !charsetEncoderNewEncoder.canEncode(interfaceC33708h.charAt(i12))) {
                char cCharAt = interfaceC33708h.charAt(i12);
                throw new WriterException("Non-encodable character detected: " + cCharAt + " (Unicode: " + ((int) cCharAt) + ')');
            }
            i12++;
        }
        return i12 - i11;
    }

    /* renamed from: g */
    public static void m165807g(InterfaceC33708h interfaceC33708h, int i11, int i12, StringBuilder sb2) {
        StringBuilder sb3 = new StringBuilder((i12 / 3) + 1);
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(0L);
        int i13 = 0;
        while (i13 < i12) {
            sb3.setLength(0);
            int iMin = Math.min(44, i12 - i13);
            StringBuilder sb4 = new StringBuilder();
            sb4.append("1");
            int i14 = i11 + i13;
            sb4.append((Object) interfaceC33708h.subSequence(i14, i14 + iMin));
            BigInteger bigInteger = new BigInteger(sb4.toString());
            do {
                sb3.append((char) bigInteger.mod(bigIntegerValueOf).intValue());
                bigInteger = bigInteger.divide(bigIntegerValueOf);
            } while (!bigInteger.equals(bigIntegerValueOf2));
            for (int length = sb3.length() - 1; length >= 0; length--) {
                sb2.append(sb3.charAt(length));
            }
            i13 += iMin;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x000f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x010b A[EDGE_INSN: B:80:0x010b->B:60:0x010b BREAK  A[LOOP:0: B:3:0x000f->B:98:0x000f], SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m165808h(InterfaceC33708h interfaceC33708h, int i11, int i12, StringBuilder sb2, int i13) throws WriterException {
        StringBuilder sb3 = new StringBuilder(i12);
        int i14 = i13;
        int i15 = 0;
        while (true) {
            int i16 = i11 + i15;
            if (interfaceC33708h.mo136518c(i16)) {
                m165809i(interfaceC33708h.mo136516a(i16), sb2);
                i15++;
            } else {
                char cCharAt = interfaceC33708h.charAt(i16);
                if (i14 != 0) {
                    if (i14 != 1) {
                        if (i14 != 2) {
                            if (m165814n(cCharAt)) {
                                sb3.append((char) f148633s[cCharAt]);
                            } else {
                                sb3.append(C38027b.f140453o);
                                i14 = 0;
                            }
                        } else if (m165813m(cCharAt)) {
                            sb3.append((char) f148632r[cCharAt]);
                        } else if (m165811k(cCharAt)) {
                            sb3.append(C38027b.f140452n);
                            i14 = 0;
                        } else if (m165810j(cCharAt)) {
                            sb3.append((char) 27);
                            i14 = 1;
                        } else {
                            int i17 = i16 + 1;
                            if (i17 >= i12 || interfaceC33708h.mo136518c(i17) || !m165814n(interfaceC33708h.charAt(i17))) {
                                sb3.append(C38027b.f140453o);
                                sb3.append((char) f148633s[cCharAt]);
                            } else {
                                sb3.append((char) 25);
                                i14 = 3;
                            }
                        }
                    } else if (m165810j(cCharAt)) {
                        if (cCharAt == ' ') {
                            sb3.append((char) 26);
                        } else {
                            sb3.append((char) (cCharAt - 'a'));
                        }
                    } else if (m165811k(cCharAt)) {
                        sb3.append((char) 27);
                        sb3.append((char) (cCharAt - 'A'));
                    } else if (m165813m(cCharAt)) {
                        sb3.append(C38027b.f140452n);
                        i14 = 2;
                    } else {
                        sb3.append(C38027b.f140453o);
                        sb3.append((char) f148633s[cCharAt]);
                    }
                    i15++;
                    if (i15 < i12) {
                        break;
                    }
                } else {
                    if (m165811k(cCharAt)) {
                        if (cCharAt == ' ') {
                            sb3.append((char) 26);
                        } else {
                            sb3.append((char) (cCharAt - 'A'));
                        }
                    } else if (m165810j(cCharAt)) {
                        sb3.append((char) 27);
                        i14 = 1;
                    } else if (m165813m(cCharAt)) {
                        sb3.append(C38027b.f140452n);
                        i14 = 2;
                    } else {
                        sb3.append(C38027b.f140453o);
                        sb3.append((char) f148633s[cCharAt]);
                    }
                    i15++;
                    if (i15 < i12) {
                    }
                }
            }
        }
        int length = sb3.length();
        char cCharAt2 = 0;
        for (int i18 = 0; i18 < length; i18++) {
            if (i18 % 2 != 0) {
                cCharAt2 = (char) ((cCharAt2 * C38027b.f140454p) + sb3.charAt(i18));
                sb2.append(cCharAt2);
            } else {
                cCharAt2 = sb3.charAt(i18);
            }
        }
        if (length % 2 != 0) {
            sb2.append((char) ((cCharAt2 * C38027b.f140454p) + 29));
        }
        return i14;
    }

    /* renamed from: i */
    public static void m165809i(int i11, StringBuilder sb2) throws WriterException {
        if (i11 >= 0 && i11 < 900) {
            sb2.append((char) 927);
            sb2.append((char) i11);
            return;
        }
        if (i11 < 810900) {
            sb2.append((char) 926);
            sb2.append((char) ((i11 / 900) - 1));
            sb2.append((char) (i11 % 900));
        } else if (i11 < 811800) {
            sb2.append((char) 925);
            sb2.append((char) (810900 - i11));
        } else {
            throw new WriterException("ECI number not in valid range from 0..811799, but was " + i11);
        }
    }

    /* renamed from: j */
    public static boolean m165810j(char c11) {
        if (c11 != ' ') {
            return c11 >= 'a' && c11 <= 'z';
        }
        return true;
    }

    /* renamed from: k */
    public static boolean m165811k(char c11) {
        if (c11 != ' ') {
            return c11 >= 'A' && c11 <= 'Z';
        }
        return true;
    }

    /* renamed from: l */
    public static boolean m165812l(char c11) {
        return c11 >= '0' && c11 <= '9';
    }

    /* renamed from: m */
    public static boolean m165813m(char c11) {
        return f148632r[c11] != -1;
    }

    /* renamed from: n */
    public static boolean m165814n(char c11) {
        return f148633s[c11] != -1;
    }

    /* renamed from: o */
    public static boolean m165815o(char c11) {
        if (c11 == '\t' || c11 == '\n' || c11 == '\r') {
            return true;
        }
        return c11 >= ' ' && c11 <= '~';
    }

    /* renamed from: p */
    public static byte[] m165816p(InterfaceC33708h interfaceC33708h, int i11, int i12) {
        byte[] bArr = new byte[i12 - i11];
        for (int i13 = i11; i13 < i12; i13++) {
            bArr[i13 - i11] = (byte) (interfaceC33708h.charAt(i13) & 255);
        }
        return bArr;
    }

    /* renamed from: b */
    public static int m165802b(InterfaceC33708h interfaceC33708h, int i11) {
        int length = interfaceC33708h.length();
        int i12 = 0;
        if (i11 < length) {
            while (i11 < length && !interfaceC33708h.mo136518c(i11) && m165812l(interfaceC33708h.charAt(i11))) {
                i12++;
                i11++;
            }
        }
        return i12;
    }

    /* renamed from: c */
    public static int m165803c(InterfaceC33708h interfaceC33708h, int i11) {
        int length = interfaceC33708h.length();
        int i12 = i11;
        while (i12 < length) {
            int i13 = 0;
            while (i13 < 13 && i12 < length && !interfaceC33708h.mo136518c(i12) && m165812l(interfaceC33708h.charAt(i12))) {
                i13++;
                i12++;
            }
            if (i13 >= 13) {
                return (i12 - i11) - i13;
            }
            if (i13 <= 0) {
                if (interfaceC33708h.mo136518c(i12) || !m165815o(interfaceC33708h.charAt(i12))) {
                    break;
                }
                i12++;
            }
        }
        return i12 - i11;
    }

    /* renamed from: e */
    public static String m165805e(String str, Compaction compaction, Charset charset, boolean z11) throws WriterException {
        InterfaceC33708h bVar;
        CharacterSetECI characterSetECI;
        Charset charset2;
        byte[] bytes;
        if (!str.isEmpty()) {
            if (charset == null && !z11) {
                for (int i11 = 0; i11 < str.length(); i11++) {
                    if (str.charAt(i11) > 255) {
                        throw new WriterException("Non-encodable character detected: " + str.charAt(i11) + " (Unicode: " + ((int) str.charAt(i11)) + "). Consider specifying EncodeHintType.PDF417_AUTO_ECI and/or EncodeTypeHint.CHARACTER_SET.");
                    }
                }
            }
            StringBuilder sb2 = new StringBuilder(str.length());
            a aVar = null;
            if (z11) {
                bVar = new C33713m(str, charset, -1);
            } else {
                bVar = new b(str, aVar);
                if (charset == null) {
                    charset = f148634t;
                } else if (!f148634t.equals(charset) && (characterSetECI = CharacterSetECI.getCharacterSetECI(charset)) != null) {
                    m165809i(characterSetECI.getValue(), sb2);
                }
            }
            int length = bVar.length();
            int i12 = a.f148636a[compaction.ordinal()];
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 != 3) {
                        int i13 = 0;
                        int iM165808h = 0;
                        int i14 = 0;
                        while (i13 < length) {
                            while (i13 < length && bVar.mo136518c(i13)) {
                                m165809i(bVar.mo136516a(i13), sb2);
                                i13++;
                            }
                            if (i13 >= length) {
                                break;
                            }
                            int iM165802b = m165802b(bVar, i13);
                            if (iM165802b >= 13) {
                                sb2.append((char) 902);
                                m165807g(bVar, i13, iM165802b, sb2);
                                i13 += iM165802b;
                                iM165808h = 0;
                                i14 = 2;
                            } else {
                                int iM165803c = m165803c(bVar, i13);
                                if (iM165803c < 5 && iM165802b != length) {
                                    if (z11) {
                                        charset2 = null;
                                    } else {
                                        charset2 = charset;
                                    }
                                    int iM165801a = m165801a(bVar, i13, charset2);
                                    if (iM165801a == 0) {
                                        iM165801a = 1;
                                    }
                                    if (z11) {
                                        bytes = null;
                                    } else {
                                        bytes = bVar.subSequence(i13, i13 + iM165801a).toString().getBytes(charset);
                                    }
                                    if (((bytes == null && iM165801a == 1) || (bytes != null && bytes.length == 1)) && i14 == 0) {
                                        if (z11) {
                                            m165806f(bVar, i13, 1, 0, sb2);
                                        } else {
                                            m165804d(bytes, 0, 1, 0, sb2);
                                        }
                                    } else {
                                        if (z11) {
                                            m165806f(bVar, i13, i13 + iM165801a, i14, sb2);
                                        } else {
                                            m165804d(bytes, 0, bytes.length, i14, sb2);
                                        }
                                        iM165808h = 0;
                                        i14 = 1;
                                    }
                                    i13 += iM165801a;
                                } else {
                                    if (i14 != 0) {
                                        sb2.append((char) 900);
                                        iM165808h = 0;
                                        i14 = 0;
                                    }
                                    iM165808h = m165808h(bVar, i13, iM165803c, sb2, iM165808h);
                                    i13 += iM165803c;
                                }
                            }
                        }
                    } else {
                        sb2.append((char) 902);
                        m165807g(bVar, 0, length, sb2);
                    }
                } else if (z11) {
                    m165806f(bVar, 0, bVar.length(), 0, sb2);
                } else {
                    byte[] bytes2 = bVar.toString().getBytes(charset);
                    m165804d(bytes2, 0, bytes2.length, 1, sb2);
                }
            } else {
                m165808h(bVar, 0, length, sb2, 0);
            }
            return sb2.toString();
        }
        throw new WriterException("Empty message not allowed");
    }
}
