package com.huawei.secure.android.common.webview;

import android.annotation.TargetApi;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.URLUtil;
import com.alibaba.android.arouter.utils.C3734b;
import com.huawei.secure.android.common.util.LogsUtil;
import java.net.MalformedURLException;
import java.net.URL;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class UriUtil {

    /* renamed from: a */
    private static final String f105494a = "UriUtil";

    public static boolean isUrlHostAndPathInWhitelist(String str, String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            LogsUtil.m112840e(f105494a, "whitelist is null");
            return false;
        }
        for (String str2 : strArr) {
            if (isUrlHostAndPathMatchWhitelist(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isUrlHostInWhitelist(String str, String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            LogsUtil.m112840e(f105494a, "whitelist is null");
            return false;
        }
        for (String str2 : strArr) {
            if (isUrlHostMatchWhitelist(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isUrlHostSameWhitelist(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return TextUtils.equals(getHostByURI(str), m112900a(str2));
        }
        Log.e(f105494a, "isUrlHostSameWhitelist: url or host is null");
        return false;
    }

    @TargetApi(9)
    public static String getHostByURI(String str) {
        if (TextUtils.isEmpty(str)) {
            LogsUtil.m112846i(f105494a, "url is null");
            return str;
        }
        try {
            if (URLUtil.isNetworkUrl(str)) {
                return new URL(str.replaceAll("[\\\\#]", "/")).getHost();
            }
            LogsUtil.m112840e(f105494a, "url don't starts with http or https");
            return "";
        } catch (MalformedURLException e11) {
            LogsUtil.m112840e(f105494a, "getHostByURI error  MalformedURLException : " + e11.getMessage());
            return "";
        }
    }

    /* renamed from: a */
    private static String m112900a(String str) {
        if (TextUtils.isEmpty(str)) {
            LogsUtil.m112846i(f105494a, "whiteListUrl is null");
            return null;
        }
        if (!URLUtil.isNetworkUrl(str)) {
            return str;
        }
        return getHostByURI(str);
    }

    public static boolean isUrlHostAndPathMatchWhitelist(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (!str.contains("..") && !str.contains("@")) {
                if (!str2.equals(str)) {
                    if (!str.startsWith(str2 + "?")) {
                        if (!str.startsWith(str2 + "#")) {
                            if (!str2.endsWith("/")) {
                                return false;
                            }
                            if (Uri.parse(str).getPathSegments().size() - Uri.parse(str2).getPathSegments().size() != 1) {
                                return false;
                            }
                            return str.startsWith(str2);
                        }
                    }
                }
                return true;
            }
            Log.e(f105494a, "url contains unsafe char");
        }
        return false;
    }

    public static boolean isUrlHostMatchWhitelist(String str, String str2) {
        String hostByURI = getHostByURI(str);
        if (!TextUtils.isEmpty(hostByURI) && !TextUtils.isEmpty(str2)) {
            String strM112900a = m112900a(str2);
            if (TextUtils.isEmpty(strM112900a)) {
                Log.e(f105494a, "whitelist host is null");
                return false;
            }
            if (strM112900a.equals(hostByURI)) {
                return true;
            }
            if (hostByURI.endsWith(strM112900a)) {
                try {
                    String strSubstring = hostByURI.substring(0, hostByURI.length() - strM112900a.length());
                    if (!strSubstring.endsWith(C3734b.f7400h)) {
                        return false;
                    }
                    return strSubstring.matches("^[A-Za-z0-9.-]+$");
                } catch (IndexOutOfBoundsException e11) {
                    LogsUtil.m112840e(f105494a, "IndexOutOfBoundsException" + e11.getMessage());
                } catch (Exception e12) {
                    LogsUtil.m112840e(f105494a, "Exception : " + e12.getMessage());
                    return false;
                }
            }
            return false;
        }
        LogsUtil.m112840e(f105494a, "url or whitelist is null");
        return false;
    }

    public static boolean isUrlHostSameWhitelist(String str, String[] strArr) {
        if (strArr != null && strArr.length != 0) {
            for (String str2 : strArr) {
                if (isUrlHostSameWhitelist(str, str2)) {
                    return true;
                }
            }
            return false;
        }
        LogsUtil.m112840e(f105494a, "whitelist is null");
        return false;
    }
}
