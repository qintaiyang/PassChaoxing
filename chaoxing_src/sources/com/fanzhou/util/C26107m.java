package com.fanzhou.util;

import java.io.File;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import okhttp3.FormBody;
import okhttp3.RequestBody;
import okio.C38239s0;
import okio.InterfaceC38198g1;
import p678j9.C35095f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.util.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26107m {

    /* renamed from: a */
    public static String f100226a = "com.superlib/3.9.4.2010_ANDROID_2.6";

    /* renamed from: c */
    public static String m106670c(String param, String charsetName) {
        return m106671d(param, charsetName, 1);
    }

    /* renamed from: b */
    public static String m106669b(String param) {
        return m106670c(param, "utf-8");
    }

    /* renamed from: d */
    public static String m106671d(String param, String charsetName, int times) {
        if (param == null) {
            return null;
        }
        for (int i11 = 0; i11 < times; i11++) {
            try {
                param = URLEncoder.encode(param, charsetName).replaceAll("\\+", "%20");
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
            }
        }
        return param;
    }

    /* renamed from: g */
    public static String m106674g(String url) {
        if (url == null) {
            return null;
        }
        int iIndexOf = url.startsWith("http://") ? url.indexOf("/", 7) : url.startsWith("https://") ? url.indexOf("/", 8) : url.startsWith("ftp://") ? url.indexOf("/", 6) : -1;
        return iIndexOf == -1 ? url : url.substring(0, iIndexOf);
    }

    /* renamed from: i */
    public static String m106676i(String url, Map<String, String> nameValuePairs) {
        try {
            FormBody.Builder builder = new FormBody.Builder();
            for (Map.Entry<String, String> entry : nameValuePairs.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    builder.add(entry.getKey(), entry.getValue());
                }
            }
            return C35095f.m139230l(url).m139280q(builder.build()).m139277n().m139179k();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: k */
    public static String m106678k(String url, Map<String, String> nameValuePairs) throws Exception {
        FormBody.Builder builder = new FormBody.Builder();
        for (Map.Entry<String, String> entry : nameValuePairs.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                builder.add(entry.getKey(), entry.getValue());
            }
        }
        return C35095f.m139230l(url).m139280q(builder.build()).m139277n().m139179k();
    }

    /* renamed from: m */
    public static Map<String, List<String>> m106680m(URL url) throws UnsupportedEncodingException {
        String[] strArrSplit;
        int i11;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String query = url.getQuery();
        if (!C26117w.m106865q(query) && (strArrSplit = query.split("&")) != null) {
            for (String str : strArrSplit) {
                int iIndexOf = str.indexOf("=");
                String strDecode = iIndexOf > 0 ? URLDecoder.decode(str.substring(0, iIndexOf), "UTF-8") : str;
                if (!linkedHashMap.containsKey(strDecode)) {
                    linkedHashMap.put(strDecode, new LinkedList());
                }
                ((List) linkedHashMap.get(strDecode)).add((iIndexOf <= 0 || str.length() <= (i11 = iIndexOf + 1)) ? null : URLDecoder.decode(str.substring(i11), "UTF-8"));
            }
        }
        return linkedHashMap;
    }

    /* renamed from: a */
    public static long m106668a(String downloadUrl, File saveFile) throws Exception {
        try {
            if (saveFile.exists()) {
                saveFile.delete();
            }
            if (saveFile.getParentFile() != null && !saveFile.getParentFile().exists()) {
                saveFile.getParentFile().mkdirs();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        InputStream inputStreamM139172b = C35095f.m139230l(downloadUrl).m139277n().m139172b();
        try {
            InterfaceC38198g1 interfaceC38198g1M157786u = C38239s0.m157786u(inputStreamM139172b);
            try {
                long jMo157239X = C38239s0.m157769d(C38239s0.m157779n(saveFile)).mo157239X(interfaceC38198g1M157786u);
                if (interfaceC38198g1M157786u != null) {
                    interfaceC38198g1M157786u.close();
                }
                if (inputStreamM139172b != null) {
                    inputStreamM139172b.close();
                }
                return jMo157239X;
            } finally {
            }
        } catch (Throwable th2) {
            if (inputStreamM139172b != null) {
                try {
                    inputStreamM139172b.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: e */
    public static String m106672e(String urlStr) {
        if (C26115u.m106829l(urlStr)) {
            return urlStr;
        }
        try {
            URL url = new URL(urlStr);
            return new URI(url.getProtocol(), url.getUserInfo(), url.getHost(), url.getPort(), url.getPath(), url.getQuery(), url.getRef()).toURL().toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            return urlStr;
        }
    }

    /* renamed from: f */
    public static byte[] m106673f(String urlPath) throws Exception {
        return C35095f.m139230l(urlPath).m139277n().m139174d();
    }

    /* renamed from: h */
    public static String m106675h(String url) {
        try {
            return C35095f.m139230l(url).m139277n().m139179k();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: j */
    public static String m106677j(String url) throws Exception {
        return C35095f.m139230l(url).m139277n().m139179k();
    }

    /* renamed from: l */
    public static String m106679l(String url, RequestBody requestBody) throws Exception {
        return C35095f.m139230l(url).m139280q(requestBody).m139277n().m139179k();
    }
}
