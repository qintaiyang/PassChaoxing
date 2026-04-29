package de;

import com.xiaomi.mipush.sdk.Constants;
import ie.C33964j;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: de.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C32536t implements Interceptor {

    /* renamed from: a */
    public String f125889a;

    /* renamed from: b */
    public String f125890b;

    /* renamed from: a */
    public final String m132435a(Map<String, String> params, long time) {
        StringBuilder sb2 = new StringBuilder();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (params != null) {
            linkedHashMap.putAll(params);
        }
        linkedHashMap.put("token", this.f125889a);
        linkedHashMap.put("_time", time + "");
        int i11 = 0;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (str2 != null) {
                if (i11 > 0) {
                    try {
                        sb2.append("&");
                    } catch (UnsupportedEncodingException e11) {
                        e11.printStackTrace();
                    }
                }
                sb2.append(str);
                sb2.append("=");
                sb2.append(URLEncoder.encode(str2, "UTF-8").replaceAll("\\+", "%20"));
                i11++;
            }
        }
        sb2.append("&DESKey=");
        sb2.append(this.f125890b);
        return C33964j.m137169c(sb2.toString());
    }

    public C32536t(String token, String desKey) {
        this.f125889a = token;
        this.f125890b = desKey;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strReplace = UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HttpUrl httpUrlUrl = request.url();
        for (int i11 = 0; i11 < httpUrlUrl.querySize(); i11++) {
            linkedHashMap.put(httpUrlUrl.queryParameterName(i11), httpUrlUrl.queryParameterValue(i11));
        }
        linkedHashMap.put("_c_0_", strReplace);
        return chain.proceed(request.newBuilder().url(httpUrlUrl.newBuilder().addQueryParameter("_c_0_", strReplace).addQueryParameter("token", this.f125889a).addQueryParameter("_time", jCurrentTimeMillis + "").addQueryParameter("inf_enc", m132435a(linkedHashMap, jCurrentTimeMillis)).build()).build());
    }
}
