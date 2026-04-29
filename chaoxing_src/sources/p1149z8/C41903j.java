package p1149z8;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLDecoder;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z8.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41903j {
    /* renamed from: a */
    public static Map<String, String> m169433a(String str) throws UnsupportedEncodingException {
        String[] strArrSplit;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            if (!TextUtils.isEmpty(str) && (strArrSplit = str.split("&")) != null) {
                for (String str2 : strArrSplit) {
                    int iIndexOf = str2.indexOf("=");
                    String strTrim = (iIndexOf > 0 ? str2.substring(0, iIndexOf) : str2).trim();
                    String strDecode = null;
                    if (iIndexOf > 0) {
                        try {
                            int i11 = iIndexOf + 1;
                            if (str2.length() > i11) {
                                strDecode = URLDecoder.decode(str2.substring(i11), "UTF-8");
                            }
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                    }
                    if (!TextUtils.isEmpty(strTrim)) {
                        linkedHashMap.put(strTrim, strDecode);
                    }
                }
            }
            return linkedHashMap;
        } catch (Exception e12) {
            e12.printStackTrace();
            return linkedHashMap;
        }
    }

    /* renamed from: b */
    public static Map<String, String> m169434b(URL url) {
        Map<String, String> mapM169433a = url != null ? m169433a(url.getQuery()) : null;
        return mapM169433a == null ? new LinkedHashMap() : mapM169433a;
    }
}
