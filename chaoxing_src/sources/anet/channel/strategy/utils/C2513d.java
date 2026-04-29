package anet.channel.strategy.utils;

import android.text.TextUtils;
import anet.channel.util.ALog;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Map;
import org.slf4j.Marker;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.strategy.utils.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2513d {
    /* renamed from: a */
    public static boolean m1710a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        char[] charArray = str.toCharArray();
        if (charArray.length < 7 || charArray.length > 15) {
            return false;
        }
        int i9 = 0;
        int i10 = 0;
        for (char c10 : charArray) {
            if (c10 >= '0' && c10 <= '9') {
                i10 = ((i10 * 10) + c10) - 48;
                if (i10 > 255) {
                    return false;
                }
            } else {
                if (c10 != '.' || (i9 = i9 + 1) > 3) {
                    return false;
                }
                i10 = 0;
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
        int i9;
        boolean z9;
        int i10;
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
            i9 = 1;
            z9 = false;
            i10 = 1;
        } else {
            i9 = 0;
            z9 = false;
            i10 = 0;
        }
        int i11 = 0;
        boolean z10 = true;
        while (i9 < charArray.length) {
            char c10 = charArray[i9];
            int iDigit = Character.digit(c10, 16);
            if (iDigit != -1) {
                i11 = (i11 << 4) + iDigit;
                if (i11 > 65535) {
                    return false;
                }
                z10 = false;
            } else {
                if (c10 != ':' || (i10 = i10 + 1) > 7) {
                    return false;
                }
                if (z10) {
                    if (z9) {
                        return false;
                    }
                    z9 = true;
                } else {
                    i11 = 0;
                    z10 = true;
                }
            }
            i9++;
        }
        if (!z9 && i10 < 7) {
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
        boolean z9 = false;
        for (char c10 : charArray) {
            if ((c10 >= 'A' && c10 <= 'Z') || ((c10 >= 'a' && c10 <= 'z') || c10 == '*')) {
                z9 = true;
            } else if ((c10 < '0' || c10 > '9') && c10 != '.' && c10 != '-') {
                return false;
            }
        }
        return z9;
    }

    /* renamed from: a */
    public static String m1708a(long j9) {
        StringBuilder sb = new StringBuilder(16);
        long j10 = 1000000000;
        do {
            sb.append(j9 / j10);
            sb.append('.');
            j9 %= j10;
            j10 /= 1000;
        } while (j10 > 0);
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
                        sb.append(URLEncoder.encode(m1713d(entry.getValue()), str).replace(Marker.ANY_NON_NULL_MARKER, "%20"));
                        sb.append("&");
                    }
                }
                sb.deleteCharAt(sb.length() - 1);
            } catch (UnsupportedEncodingException e10) {
                ALog.m1717e("Request", "format params failed", null, e10, new Object[0]);
            }
            return sb.toString();
        }
        return "";
    }
}
