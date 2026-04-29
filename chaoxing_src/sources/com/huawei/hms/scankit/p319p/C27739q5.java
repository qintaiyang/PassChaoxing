package com.huawei.hms.scankit.p319p;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.huawei.hms.hmsscankit.WriterException;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import kotlin.p721io.encoding.Base64;
import p794nx.C38027b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.q5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27739q5 {

    /* renamed from: c */
    private static final byte[] f104611c;

    /* renamed from: a */
    private static final byte[] f104609a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, ISO7816.INS_DISABLE_VERIF_REQ, 13, 9, ISO7816.INS_RESET_RETRY_CTR, 58, 35, 45, 46, ISO7816.INS_CHANGE_REF_DATA, InterfaceC3877j.a.f7824c0, 43, 37, 42, Base64.f133528k, 94, 0, ISO7816.INS_VERIFY_20, 0, 0, 0};

    /* renamed from: b */
    private static final byte[] f104610b = {59, 60, 62, InterfaceC3877j.a.f7832g0, 91, 92, 93, 95, 96, InterfaceC3877j.a.f7794C0, ISO7816.INS_VERIFY_21, 13, 9, ISO7816.INS_RESET_RETRY_CTR, 58, 10, 45, 46, ISO7816.INS_CHANGE_REF_DATA, InterfaceC3877j.a.f7824c0, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, InterfaceC3877j.a.f7790A0, 42, 40, 41, 63, InterfaceC3877j.a.f7870z0, InterfaceC3877j.a.f7792B0, 39, 0};

    /* renamed from: d */
    private static final byte[] f104612d = new byte[128];

    /* renamed from: e */
    private static final Charset f104613e = StandardCharsets.ISO_8859_1;

    /* renamed from: a */
    private static boolean m111886a(char c11) {
        if (c11 != ' ') {
            return c11 >= 'a' && c11 <= 'z';
        }
        return true;
    }

    /* renamed from: b */
    private static boolean m111888b(char c11) {
        if (c11 != ' ') {
            return c11 >= 'A' && c11 <= 'Z';
        }
        return true;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.q5$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f104614a;

        static {
            int[] iArr = new int[EnumC27806y0.values().length];
            f104614a = iArr;
            try {
                iArr[EnumC27806y0.TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f104614a[EnumC27806y0.BYTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f104614a[EnumC27806y0.NUMERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        byte[] bArr = new byte[128];
        f104611c = bArr;
        Arrays.fill(bArr, (byte) -1);
        int i11 = 0;
        int i12 = 0;
        while (true) {
            byte[] bArr2 = f104609a;
            if (i12 >= bArr2.length) {
                break;
            }
            byte b11 = bArr2[i12];
            if (b11 > 0) {
                f104611c[b11] = (byte) i12;
            }
            i12++;
        }
        Arrays.fill(f104612d, (byte) -1);
        while (true) {
            byte[] bArr3 = f104610b;
            if (i11 >= bArr3.length) {
                return;
            }
            byte b12 = bArr3[i11];
            if (b12 > 0) {
                f104612d[b12] = (byte) i11;
            }
            i11++;
        }
    }

    /* renamed from: a */
    public static String m111882a(String str, EnumC27806y0 enumC27806y0, Charset charset) throws WriterException {
        StringBuilder sb2 = new StringBuilder(str.length());
        if (charset == null) {
            charset = f104613e;
        } else if (f104613e.equals(charset)) {
            C27718o4.m111789a("PDF417", "else");
        } else {
            EnumC27714o0 enumC27714o0M111760a = EnumC27714o0.m111760a(charset.name());
            if (enumC27714o0M111760a != null) {
                m111883a(enumC27714o0M111760a.m111761a(), sb2);
            }
        }
        int length = str.length();
        int i11 = a.f104614a[enumC27806y0.ordinal()];
        if (i11 == 1) {
            m111880a(str, 0, length, sb2, 0);
        } else if (i11 == 2) {
            byte[] bytes = str.getBytes(charset);
            m111885a(bytes, 0, bytes.length, 1, sb2);
        } else if (i11 != 3) {
            int i12 = 0;
            int i13 = 0;
            loop0: while (true) {
                int iM111880a = 0;
                while (i12 < length) {
                    int iM111879a = m111879a(str, i12);
                    if (iM111879a >= 13) {
                        sb2.append((char) 902);
                        m111884a(str, i12, iM111879a, sb2);
                        i12 += iM111879a;
                        i13 = 2;
                    } else {
                        int iM111887b = m111887b(str, i12);
                        if (iM111887b >= 5 || iM111879a == length) {
                            if (i13 != 0) {
                                sb2.append((char) 900);
                                i13 = 0;
                                iM111880a = 0;
                            }
                            iM111880a = m111880a(str, i12, iM111887b, sb2, iM111880a);
                            i12 += iM111887b;
                        } else {
                            int iM111881a = m111881a(str, i12, charset);
                            if (iM111881a == 0) {
                                iM111881a = 1;
                            }
                            int i14 = iM111881a + i12;
                            byte[] bytes2 = str.substring(i12, i14).getBytes(charset);
                            if (bytes2.length == 1 && i13 == 0) {
                                m111885a(bytes2, 0, 1, 0, sb2);
                                i12 = i14;
                            } else {
                                m111885a(bytes2, 0, bytes2.length, i13, sb2);
                                i12 = i14;
                                i13 = 1;
                            }
                        }
                    }
                }
                break loop0;
            }
        } else {
            sb2.append((char) 902);
            m111884a(str, 0, length, sb2);
        }
        return sb2.toString();
    }

    /* renamed from: b */
    private static int m111887b(CharSequence charSequence, int i11) {
        int length = charSequence.length();
        int i12 = i11;
        while (i12 < length) {
            char cCharAt = charSequence.charAt(i12);
            int i13 = 0;
            while (i13 < 13 && m111889c(cCharAt) && i12 < length) {
                i13++;
                i12++;
                if (i12 < length) {
                    cCharAt = charSequence.charAt(i12);
                }
            }
            if (i13 >= 13) {
                return (i12 - i11) - i13;
            }
            if (i13 <= 0) {
                if (!m111892f(charSequence.charAt(i12))) {
                    break;
                }
                i12++;
            }
        }
        return i12 - i11;
    }

    /* renamed from: c */
    private static boolean m111889c(char c11) {
        return c11 >= '0' && c11 <= '9';
    }

    /* renamed from: d */
    private static boolean m111890d(char c11) {
        byte[] bArr = f104611c;
        if (C27795w7.m112303a(bArr, (int) c11)) {
            return bArr[c11] != -1;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    /* renamed from: e */
    private static boolean m111891e(char c11) {
        if (C27795w7.m112303a(f104611c, (int) c11)) {
            return f104612d[c11] != -1;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    /* renamed from: f */
    private static boolean m111892f(char c11) {
        if (c11 == '\t' || c11 == '\n' || c11 == '\r') {
            return true;
        }
        return c11 >= ' ' && c11 <= '~';
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x00f4 A[EDGE_INSN: B:73:0x00f4->B:55:0x00f4 BREAK  A[LOOP:0: B:3:0x000f->B:90:0x000f], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x000f A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int m111880a(CharSequence charSequence, int i11, int i12, StringBuilder sb2, int i13) {
        StringBuilder sb3 = new StringBuilder(i12);
        int i14 = i13;
        int i15 = 0;
        while (true) {
            int i16 = i11 + i15;
            char cCharAt = charSequence.charAt(i16);
            if (i14 != 0) {
                if (i14 != 1) {
                    if (i14 != 2) {
                        if (m111891e(cCharAt)) {
                            sb3.append((char) f104612d[cCharAt]);
                        } else {
                            sb3.append(C38027b.f140453o);
                            i14 = 0;
                        }
                    } else if (m111890d(cCharAt)) {
                        sb3.append((char) f104611c[cCharAt]);
                    } else if (m111888b(cCharAt)) {
                        sb3.append(C38027b.f140452n);
                        i14 = 0;
                    } else if (m111886a(cCharAt)) {
                        sb3.append((char) 27);
                        i14 = 1;
                    } else {
                        int i17 = i16 + 1;
                        if (i17 < i12 && m111891e(charSequence.charAt(i17))) {
                            sb3.append((char) 25);
                            i14 = 3;
                        } else {
                            sb3.append(C38027b.f140453o);
                            sb3.append((char) f104612d[cCharAt]);
                        }
                    }
                } else if (m111886a(cCharAt)) {
                    if (cCharAt == ' ') {
                        sb3.append((char) 26);
                    } else {
                        sb3.append((char) (cCharAt - 'a'));
                    }
                } else if (m111888b(cCharAt)) {
                    sb3.append((char) 27);
                    sb3.append((char) (cCharAt - 'A'));
                } else if (m111890d(cCharAt)) {
                    sb3.append(C38027b.f140452n);
                    i14 = 2;
                } else {
                    sb3.append(C38027b.f140453o);
                    sb3.append((char) f104612d[cCharAt]);
                }
                i15++;
                if (i15 < i12) {
                    break;
                }
            } else {
                if (m111888b(cCharAt)) {
                    if (cCharAt == ' ') {
                        sb3.append((char) 26);
                    } else {
                        sb3.append((char) (cCharAt - 'A'));
                    }
                } else if (m111886a(cCharAt)) {
                    sb3.append((char) 27);
                    i14 = 1;
                } else if (m111890d(cCharAt)) {
                    sb3.append(C38027b.f140452n);
                    i14 = 2;
                } else {
                    sb3.append(C38027b.f140453o);
                    sb3.append((char) f104612d[cCharAt]);
                }
                i15++;
                if (i15 < i12) {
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

    /* renamed from: a */
    private static void m111885a(byte[] bArr, int i11, int i12, int i13, StringBuilder sb2) {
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

    /* renamed from: a */
    private static void m111884a(String str, int i11, int i12, StringBuilder sb2) {
        StringBuilder sb3 = new StringBuilder((i12 / 3) + 1);
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(0L);
        int i13 = 0;
        while (i13 < i12) {
            sb3.setLength(0);
            int iMin = Math.min(44, i12 - i13);
            if (str.length() > 0) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append('1');
                int i14 = i11 + i13;
                sb4.append(str.substring(i14, i14 + iMin));
                BigInteger bigInteger = new BigInteger(sb4.toString());
                do {
                    sb3.append((char) bigInteger.mod(bigIntegerValueOf).intValue());
                    bigInteger = bigInteger.divide(bigIntegerValueOf);
                } while (!bigInteger.equals(bigIntegerValueOf2));
            }
            for (int length = sb3.length() - 1; length >= 0; length--) {
                sb2.append(sb3.charAt(length));
            }
            i13 += iMin;
        }
    }

    /* renamed from: a */
    private static int m111879a(CharSequence charSequence, int i11) {
        return C27608d4.m111219a(charSequence, i11);
    }

    /* renamed from: a */
    private static int m111881a(String str, int i11, Charset charset) throws WriterException {
        int i12;
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        int length = str.length();
        int i13 = i11;
        while (i13 < length) {
            char cCharAt = str.charAt(i13);
            int i14 = 0;
            while (i14 < 13 && m111889c(cCharAt) && (i12 = i13 + (i14 = i14 + 1)) < length) {
                cCharAt = str.charAt(i12);
            }
            if (i14 >= 13) {
                return i13 - i11;
            }
            char cCharAt2 = str.charAt(i13);
            if (!charsetEncoderNewEncoder.canEncode(cCharAt2)) {
                throw new WriterException("Non-encodable character detected: " + cCharAt2 + " (Unicode: " + ((int) cCharAt2) + ')');
            }
            i13++;
        }
        return i13 - i11;
    }

    /* renamed from: a */
    private static void m111883a(int i11, StringBuilder sb2) throws WriterException {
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
}
