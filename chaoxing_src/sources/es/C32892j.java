package es;

import androidx.annotation.NonNull;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: es.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32892j implements Interceptor {

    /* renamed from: a */
    public final String f126763a = "_time";

    /* renamed from: b */
    public final String f126764b = "token";

    /* renamed from: c */
    public final String f126765c = "_key";

    /* renamed from: d */
    public final String f126766d = "_c_0_";

    /* renamed from: e */
    public final String f126767e = "inf_enc";

    /* renamed from: f */
    public final String f126768f;

    /* renamed from: g */
    public final String f126769g;

    public C32892j(@NonNull String str, @NonNull String str2) {
        this.f126768f = str;
        this.f126769g = str2;
    }

    @Override // okhttp3.Interceptor
    @NonNull
    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strReplace = UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
        Request request = chain.request();
        HttpUrl httpUrlUrl = request.url();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i11 = 0; i11 < httpUrlUrl.querySize(); i11++) {
            String strQueryParameterName = httpUrlUrl.queryParameterName(i11);
            String strQueryParameterValue = httpUrlUrl.queryParameterValue(i11);
            if (strQueryParameterValue == null) {
                strQueryParameterValue = "";
            }
            linkedHashMap.put(strQueryParameterName, strQueryParameterValue);
        }
        linkedHashMap.put("_c_0_", strReplace);
        linkedHashMap.put("_time", Long.toString(jCurrentTimeMillis));
        linkedHashMap.put("token", this.f126768f);
        linkedHashMap.put("_key", this.f126769g);
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (sb2.length() > 0) {
                sb2.append("&");
            }
            sb2.append((String) entry.getKey());
            sb2.append("=");
            sb2.append((String) entry.getValue());
        }
        try {
            return chain.proceed(request.newBuilder().url(httpUrlUrl.newBuilder().addQueryParameter("_c_0_", strReplace).addQueryParameter("_time", Long.toString(jCurrentTimeMillis)).addQueryParameter("token", this.f126768f).addQueryParameter("inf_enc", C32899q.m133726b(sb2.toString())).build()).build());
        } catch (Exception e11) {
            throw new RuntimeException(e11);
        }
    }
}
