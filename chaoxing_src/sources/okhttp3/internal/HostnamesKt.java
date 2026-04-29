package okhttp3.internal;

import com.alibaba.android.arouter.utils.C3734b;
import com.xiaomi.mipush.sdk.Constants;
import java.net.IDN;
import java.net.InetAddress;
import java.util.Locale;
import kotlin.jvm.internal.C35645f0;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import okio.C38223l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class HostnamesKt {
    private static final boolean decodeIpv4Suffix(String str, int i11, int i12, byte[] bArr, int i13) {
        int i14 = i13;
        while (i11 < i12) {
            if (i14 == bArr.length) {
                return false;
            }
            if (i14 != i13) {
                if (str.charAt(i11) != '.') {
                    return false;
                }
                i11++;
            }
            int i15 = i11;
            int i16 = 0;
            while (i15 < i12) {
                char cCharAt = str.charAt(i15);
                if (C35645f0.m144280t(cCharAt, 48) < 0 || C35645f0.m144280t(cCharAt, 57) > 0) {
                    break;
                }
                if ((i16 == 0 && i11 != i15) || (i16 = ((i16 * 10) + cCharAt) - 48) > 255) {
                    return false;
                }
                i15++;
            }
            if (i15 - i11 == 0) {
                return false;
            }
            bArr[i14] = (byte) i16;
            i14++;
            i11 = i15;
        }
        return i14 == i13 + 4;
    }

    private static final String inet6AddressToAscii(byte[] bArr) {
        int i11 = -1;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i13 < bArr.length) {
            int i15 = i13;
            while (i15 < 16 && bArr[i15] == 0 && bArr[i15 + 1] == 0) {
                i15 += 2;
            }
            int i16 = i15 - i13;
            if (i16 > i14 && i16 >= 4) {
                i11 = i13;
                i14 = i16;
            }
            i13 = i15 + 2;
        }
        C38223l c38223l = new C38223l();
        while (i12 < bArr.length) {
            if (i12 == i11) {
                c38223l.writeByte(58);
                i12 += i14;
                if (i12 == 16) {
                    c38223l.writeByte(58);
                }
            } else {
                if (i12 > 0) {
                    c38223l.writeByte(58);
                }
                c38223l.mo157232H((Util.and(bArr[i12], 255) << 8) | Util.and(bArr[i12 + 1], 255));
                i12 += 2;
            }
        }
        return c38223l.mo157140K();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0094, code lost:
    
        if (r11 == 16) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0096, code lost:
    
        if (r12 != (-1)) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0098, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0099, code lost:
    
        r0 = r11 - r12;
        java.lang.System.arraycopy(r8, r12, r8, 16 - r0, r0);
        java.util.Arrays.fill(r8, r12, (16 - r11) + r12, (byte) 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a9, code lost:
    
        return java.net.InetAddress.getByAddress(r8);
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final InetAddress decodeIpv6(String str, int i11, int i12) {
        String str2;
        int i13;
        byte[] bArr = new byte[16];
        int i14 = i11;
        int i15 = 0;
        int i16 = -1;
        int i17 = -1;
        while (true) {
            if (i14 < i12) {
                if (i15 != 16) {
                    int i18 = i14 + 2;
                    if (i18 <= i12 && C36670g0.m149882I2(str, "::", i14, false, 4, null)) {
                        if (i16 == -1) {
                            i15 += 2;
                            if (i18 != i12) {
                                str2 = str;
                                i16 = i15;
                                i17 = i18;
                                i14 = i17;
                                int i19 = 0;
                                while (i14 < i12) {
                                }
                                i13 = i14 - i17;
                                if (i13 == 0) {
                                    break;
                                }
                                break;
                                break;
                            }
                            i16 = i15;
                            break;
                        }
                        return null;
                    }
                    if (i15 != 0) {
                        if (C36670g0.m149882I2(str, Constants.COLON_SEPARATOR, i14, false, 4, null)) {
                            i14++;
                        } else {
                            if (!C36670g0.m149882I2(str, C3734b.f7400h, i14, false, 4, null) || !decodeIpv4Suffix(str, i17, i12, bArr, i15 - 2)) {
                                return null;
                            }
                            i15 += 2;
                        }
                    }
                    str2 = str;
                    i17 = i14;
                    i14 = i17;
                    int i192 = 0;
                    while (i14 < i12) {
                        int hexDigit = Util.parseHexDigit(str2.charAt(i14));
                        if (hexDigit == -1) {
                            break;
                        }
                        i192 = (i192 << 4) + hexDigit;
                        i14++;
                    }
                    i13 = i14 - i17;
                    if (i13 == 0 || i13 > 4) {
                        break;
                    }
                    int i21 = i15 + 1;
                    bArr[i15] = (byte) ((i192 >>> 8) & 255);
                    i15 += 2;
                    bArr[i21] = (byte) (i192 & 255);
                } else {
                    return null;
                }
            } else {
                break;
            }
        }
        return null;
    }

    @Nullable
    public static final String toCanonicalHost(@NotNull String str) {
        C35645f0.m144276p(str, "<this>");
        if (!C36680l0.m150209n3(str, Constants.COLON_SEPARATOR, false, 2, null)) {
            try {
                String ascii = IDN.toASCII(str);
                C35645f0.m144275o(ascii, "toASCII(host)");
                Locale US = Locale.US;
                C35645f0.m144275o(US, "US");
                String lowerCase = ascii.toLowerCase(US);
                C35645f0.m144275o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                if (lowerCase.length() == 0) {
                    return null;
                }
                if (containsInvalidHostnameAsciiCodes(lowerCase)) {
                    return null;
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress inetAddressDecodeIpv6 = (C36670g0.m149884J2(str, "[", false, 2, null) && C36670g0.m149919b2(str, "]", false, 2, null)) ? decodeIpv6(str, 1, str.length() - 1) : decodeIpv6(str, 0, str.length());
        if (inetAddressDecodeIpv6 == null) {
            return null;
        }
        byte[] address = inetAddressDecodeIpv6.getAddress();
        if (address.length == 16) {
            C35645f0.m144275o(address, "address");
            return inet6AddressToAscii(address);
        }
        if (address.length == 4) {
            return inetAddressDecodeIpv6.getHostAddress();
        }
        throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
    }

    private static final boolean containsInvalidHostnameAsciiCodes(String str) {
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (C35645f0.m144280t(cCharAt, 31) <= 0 || C35645f0.m144280t(cCharAt, 127) >= 0 || C36680l0.m150104I3(" #%/:?@[\\]", cCharAt, 0, false, 6, null) != -1) {
                return true;
            }
        }
        return false;
    }
}
