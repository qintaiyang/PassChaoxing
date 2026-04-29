package anet.channel.strategy.utils;

import android.text.TextUtils;
import anet.channel.strategy.dispatch.DispatchConstants;
import anet.channel.util.ALog;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.strategy.utils.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2512d {
    /* renamed from: a */
    public static boolean m1710a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        char[] charArray = str.toCharArray();
        if (charArray.length < 7 || charArray.length > 15) {
            return false;
        }
        int i2 = 0;
        int i3 = 0;
        for (char c2 : charArray) {
            if (c2 >= '0' && c2 <= '9') {
                i3 = ((i3 * 10) + c2) - 48;
                if (i3 > 255) {
                    return false;
                }
            } else {
                if (c2 != '.' || (i2 = i2 + 1) > 3) {
                    return false;
                }
                i3 = 0;
            }
        }
        return true;
    }

    /* renamed from: d */
    public static String m1713d(String str) {
        return str == null ? "" : str;
    }

    /* renamed from: b */
    public static boolean m1711b(String str) {
        int i2;
        boolean z;
        int i3;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        char[] charArray = str.toCharArray();
        if (charArray.length < 2) {
            return false;
        }
        if (charArray[0] == ':') {
            if (charArray[1] != ':') {
                return false;
            }
            i2 = 1;
            z = false;
            i3 = 1;
        } else {
            i2 = 0;
            z = false;
            i3 = 0;
        }
        int i4 = 0;
        boolean z2 = true;
        while (i2 < charArray.length) {
            char c2 = charArray[i2];
            int iDigit = Character.digit(c2, 16);
            if (iDigit != -1) {
                i4 = (i4 << 4) + iDigit;
                if (i4 > 65535) {
                    return false;
                }
                z2 = false;
            } else {
                if (c2 != ':' || (i3 = i3 + 1) > 7) {
                    return false;
                }
                if (z2) {
                    if (z) {
                        return false;
                    }
                    z = true;
                } else {
                    i4 = 0;
                    z2 = true;
                }
            }
            i2++;
        }
        if (!z && i3 < 7) {
            return false;
        }
        return true;
    }

    /* renamed from: c */
    public static boolean m1712c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        char[] charArray = str.toCharArray();
        if (charArray.length <= 0 || charArray.length > 255) {
            return false;
        }
        boolean z = false;
        for (char c2 : charArray) {
            if ((c2 >= 'A' && c2 <= 'Z') || ((c2 >= 'a' && c2 <= 'z') || c2 == '*')) {
                z = true;
            } else if ((c2 < '0' || c2 > '9') && c2 != '.' && c2 != '-') {
                return false;
            }
        }
        return z;
    }

    /* renamed from: a */
    public static String m1708a(long j2) {
        StringBuilder sb = new StringBuilder(16);
        long j3 = 1000000000;
        do {
            sb.append(j2 / j3);
            sb.append('.');
            j2 %= j3;
            j3 /= 1000;
        } while (j3 > 0);
        sb.setLength(sb.length() - 1);
        return sb.toString();
    }

    /* renamed from: a */
    public static String m1709a(Map<String, String> map, String str) {
        if (map != null && !map.isEmpty()) {
            StringBuilder sb = new StringBuilder(64);
            try {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (entry.getKey() != null) {
                        sb.append(URLEncoder.encode(entry.getKey(), str));
                        sb.append("=");
                        sb.append(URLEncoder.encode(m1713d(entry.getValue()), str).replace("+", "%20"));
                        sb.append(DispatchConstants.SIGN_SPLIT_SYMBOL);
                    }
                }
                sb.deleteCharAt(sb.length() - 1);
            } catch (UnsupportedEncodingException e2) {
                ALog.m1717e("Request", "format params failed", null, e2, new Object[0]);
            }
            return sb.toString();
        }
        return "";
    }
}
