package anet.channel.strategy.utils;

import android.text.TextUtils;
import anet.channel.util.ALog;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Map;
import org.easydarwin.util.C38398C;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.strategy.utils.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2708d {
    /* renamed from: a */
    public static boolean m2646a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        char[] charArray = str.toCharArray();
        if (charArray.length < 7 || charArray.length > 15) {
            return false;
        }
        int i11 = 0;
        int i12 = 0;
        for (char c11 : charArray) {
            if (c11 >= '0' && c11 <= '9') {
                i12 = ((i12 * 10) + c11) - 48;
                if (i12 > 255) {
                    return false;
                }
            } else {
                if (c11 != '.' || (i11 = i11 + 1) > 3) {
                    return false;
                }
                i12 = 0;
            }
        }
        return true;
    }

    /* renamed from: d */
    public static String m2649d(String str) {
        return str == null ? "" : str;
    }

    /* renamed from: b */
    public static boolean m2647b(String str) {
        int i11;
        boolean z11;
        int i12;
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
            i11 = 1;
            z11 = false;
            i12 = 1;
        } else {
            i11 = 0;
            z11 = false;
            i12 = 0;
        }
        int i13 = 0;
        boolean z12 = true;
        while (i11 < charArray.length) {
            char c11 = charArray[i11];
            int iDigit = Character.digit(c11, 16);
            if (iDigit != -1) {
                i13 = (i13 << 4) + iDigit;
                if (i13 > 65535) {
                    return false;
                }
                z12 = false;
            } else {
                if (c11 != ':' || (i12 = i12 + 1) > 7) {
                    return false;
                }
                if (z12) {
                    if (z11) {
                        return false;
                    }
                    z11 = true;
                } else {
                    i13 = 0;
                    z12 = true;
                }
            }
            i11++;
        }
        if (!z11 && i12 < 7) {
            return false;
        }
        return true;
    }

    /* renamed from: c */
    public static boolean m2648c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        char[] charArray = str.toCharArray();
        if (charArray.length <= 0 || charArray.length > 255) {
            return false;
        }
        boolean z11 = false;
        for (char c11 : charArray) {
            if ((c11 >= 'A' && c11 <= 'Z') || ((c11 >= 'a' && c11 <= 'z') || c11 == '*')) {
                z11 = true;
            } else if ((c11 < '0' || c11 > '9') && c11 != '.' && c11 != '-') {
                return false;
            }
        }
        return z11;
    }

    /* renamed from: a */
    public static String m2644a(long j11) {
        StringBuilder sb2 = new StringBuilder(16);
        long j12 = C38398C.NANOS_PER_SECOND;
        do {
            sb2.append(j11 / j12);
            sb2.append('.');
            j11 %= j12;
            j12 /= 1000;
        } while (j12 > 0);
        sb2.setLength(sb2.length() - 1);
        return sb2.toString();
    }

    /* renamed from: a */
    public static String m2645a(Map<String, String> map, String str) {
        if (map != null && !map.isEmpty()) {
            StringBuilder sb2 = new StringBuilder(64);
            try {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (entry.getKey() != null) {
                        sb2.append(URLEncoder.encode(entry.getKey(), str));
                        sb2.append("=");
                        sb2.append(URLEncoder.encode(m2649d(entry.getValue()), str).replace("+", "%20"));
                        sb2.append("&");
                    }
                }
                sb2.deleteCharAt(sb2.length() - 1);
            } catch (UnsupportedEncodingException e11) {
                ALog.m2653e("Request", "format params failed", null, e11, new Object[0]);
            }
            return sb2.toString();
        }
        return "";
    }
}
