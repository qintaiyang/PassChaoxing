package p761m6;

import androidx.annotation.NonNull;
import com.chaoxing.aicommon.utils.C5668m;
import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;
import okhttp3.FormBody;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m6.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37668f implements Interceptor {

    /* renamed from: a */
    public static final String f138738a = "54de87f2cf5644208118825976b3ac70";

    /* renamed from: b */
    public static final String f138739b = "mcl6x3to4r0wo6409vjm076wywl8luu6";

    /* renamed from: a */
    public static String m154749a(Map<String, String> fields, long time) {
        StringBuilder sb2 = new StringBuilder();
        for (String str : fields.keySet()) {
            sb2.append(str);
            String str2 = fields.get(str);
            if (str2 != null) {
                sb2.append(str2);
            }
        }
        sb2.append("apiKey");
        sb2.append(f138738a);
        sb2.append("timestamp");
        sb2.append(time);
        sb2.append(f138739b);
        try {
            return C5668m.m18904c(sb2.toString());
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // okhttp3.Interceptor
    @NonNull
    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        TreeMap treeMap = new TreeMap();
        Request request = chain.request();
        HttpUrl httpUrlUrl = request.url();
        for (int i11 = 0; i11 < httpUrlUrl.querySize(); i11++) {
            treeMap.put(httpUrlUrl.queryParameterName(i11), httpUrlUrl.queryParameterValue(i11));
        }
        if ("POST".equalsIgnoreCase(request.method())) {
            RequestBody requestBodyBody = request.body();
            if (requestBodyBody instanceof FormBody) {
                FormBody formBody = (FormBody) requestBodyBody;
                for (int i12 = 0; i12 < formBody.size(); i12++) {
                    treeMap.put(formBody.name(i12), formBody.value(i12));
                }
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        return chain.proceed(chain.request().newBuilder().url(chain.request().url().newBuilder().addQueryParameter("apiKey", f138738a).addQueryParameter("timestamp", String.valueOf(jCurrentTimeMillis)).addQueryParameter("sign", m154749a(treeMap, jCurrentTimeMillis)).build()).build());
    }
}
