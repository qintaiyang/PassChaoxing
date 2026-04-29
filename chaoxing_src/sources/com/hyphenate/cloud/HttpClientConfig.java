package com.hyphenate.cloud;

import com.hyphenate.chat.EMClient;
import java.net.HttpURLConnection;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class HttpClientConfig {
    private static final String EASEMOB_PLATFORM = "Android";
    private static final String EASEMOB_USERSERVER_DOMAIN_ID = "hyphenate.com";
    public static int EM_DEFAULT_TIMEOUT = 60000;
    public static String EM_TIME_OUT_KEY = "em_timeout";
    private static final String TAG = "HttpClientConfig";

    public static String getDefaultUserAgent() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Easemob-SDK(Android) ");
        EMClient.getInstance();
        sb2.append(EMClient.VERSION);
        return sb2.toString();
    }

    public static String getEaseMobUserServerDomainId() {
        return EASEMOB_USERSERVER_DOMAIN_ID;
    }

    public static String getFileRemoteUrl(String str) {
        if (str.startsWith("http")) {
            return str;
        }
        return getFileDirRemoteUrl() + str;
    }

    public static String getNewHost(String str, String str2) {
        String strSubstring = str.substring(str.indexOf("/", 8));
        String strSubstring2 = strSubstring.substring(strSubstring.indexOf("/", 1));
        return str2 + strSubstring2.substring(strSubstring2.indexOf("/", 1));
    }

    public static int getTimeout(Map<String, String> map) {
        int i11 = EM_DEFAULT_TIMEOUT;
        if (map == null || map.get(EM_TIME_OUT_KEY) == null) {
            return i11;
        }
        int iIntValue = Integer.valueOf(map.get(EM_TIME_OUT_KEY)).intValue();
        map.remove(EM_TIME_OUT_KEY);
        return iIntValue;
    }

    public static String processUrl(String str) {
        if (str.contains("+")) {
            str = str.replaceAll("\\+", "%2B");
        }
        return str.contains("#") ? str.replaceAll("#", "%23") : str;
    }

    public static String getBaseUrlByAppKey() {
        return EMHttpClient.getInstance().chatConfig().m112958a(true, false);
    }

    public static String getFileDirRemoteUrl() {
        return getBaseUrlByAppKey() + "/chatfiles/";
    }

    public static Map<String, String> addDomainToHeaders(Map<String, String> map) {
        return map;
    }

    public static void checkAndProcessSSL(String str, HttpURLConnection httpURLConnection) {
    }
}
