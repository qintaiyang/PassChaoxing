package p278m6;

import androidx.annotation.NonNull;
import anet.channel.request.Request;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.chaoxing.aicommon.utils.C5142m;
import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;
import okhttp3.FormBody;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m6.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6239f implements Interceptor {

    /* renamed from: a */
    public static final String f19192a = "54de87f2cf5644208118825976b3ac70";

    /* renamed from: b */
    public static final String f19193b = "mcl6x3to4r0wo6409vjm076wywl8luu6";

    /* renamed from: a */
    public static String m20738a(Map<String, String> fields, long time) {
        StringBuilder sb = new StringBuilder();
        for (String str : fields.keySet()) {
            sb.append(str);
            String str2 = fields.get(str);
            if (str2 != null) {
                sb.append(str2);
            }
        }
        sb.append("apiKey");
        sb.append(f19192a);
        sb.append("timestamp");
        sb.append(time);
        sb.append(f19193b);
        try {
            return C5142m.m15644c(sb.toString());
        } catch (Exception unused) {
            return "";
        }
    }

    @NonNull
    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        TreeMap treeMap = new TreeMap();
        Request request = chain.request();
        HttpUrl httpUrlUrl = request.url();
        for (int i9 = 0; i9 < httpUrlUrl.querySize(); i9++) {
            treeMap.put(httpUrlUrl.queryParameterName(i9), httpUrlUrl.queryParameterValue(i9));
        }
        if (Request.Method.POST.equalsIgnoreCase(request.method())) {
            FormBody formBodyBody = request.body();
            if (formBodyBody instanceof FormBody) {
                FormBody formBody = formBodyBody;
                for (int i10 = 0; i10 < formBody.size(); i10++) {
                    treeMap.put(formBody.name(i10), formBody.value(i10));
                }
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        return chain.proceed(chain.request().newBuilder().url(chain.request().url().newBuilder().addQueryParameter("apiKey", f19192a).addQueryParameter("timestamp", String.valueOf(jCurrentTimeMillis)).addQueryParameter(DispatchConstants.SIGN, m20738a(treeMap, jCurrentTimeMillis)).build()).build());
    }
}
