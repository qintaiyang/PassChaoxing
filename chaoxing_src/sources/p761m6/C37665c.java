package p761m6;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicommon.utils.C5668m;
import com.chaoxing.aicore.account.AiAccountManager;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import okhttp3.FormBody;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m6.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37665c implements Interceptor {

    /* renamed from: d */
    public static final String f138725d = "_time";

    /* renamed from: e */
    public static final String f138726e = "token";

    /* renamed from: f */
    public static final String f138727f = "copyRight";

    /* renamed from: g */
    public static final String f138728g = "industry";

    /* renamed from: h */
    public static final String f138729h = "inf_enc";

    /* renamed from: i */
    public static final String f138730i = "_key";

    /* renamed from: a */
    public final String f138731a;

    /* renamed from: b */
    public final String f138732b;

    /* renamed from: c */
    public final Map<String, String> f138733c;

    public C37665c(@NonNull String token, @NonNull String key) {
        this(token, key, null);
    }

    public C37665c(@NonNull String token, @NonNull String key, @Nullable Map<String, String> fields) {
        this.f138731a = token;
        this.f138732b = key;
        this.f138733c = fields;
    }

    /* renamed from: a */
    private String m154744a(Map<String, String> fields) {
        ArrayList arrayList = new ArrayList(fields.keySet());
        Collections.sort(arrayList);
        StringBuilder sb2 = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (sb2.length() > 0) {
                sb2.append("&");
            }
            String str2 = fields.get(str);
            sb2.append(str);
            sb2.append("=");
            if (str2 == null) {
                str2 = "";
            }
            sb2.append(str2);
        }
        sb2.append("&");
        sb2.append("_key");
        sb2.append("=");
        sb2.append(this.f138732b);
        try {
            return C5668m.m18904c(sb2.toString());
        } catch (Exception e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // okhttp3.Interceptor
    @NonNull
    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map = new HashMap();
        Map<String, String> map2 = this.f138733c;
        if (map2 != null) {
            map.putAll(map2);
            map.put("_time", Long.toString(jCurrentTimeMillis));
            map.put("token", this.f138731a);
            map.put("copyRight", AiAccountManager.m18917c().m18919d().getCopyRight() + "");
            map.put("industry", AiAccountManager.m18917c().m18919d().getIndustry() + "");
        } else {
            Request request = chain.request();
            HttpUrl httpUrlUrl = request.url();
            for (int i11 = 0; i11 < httpUrlUrl.querySize(); i11++) {
                map.put(httpUrlUrl.queryParameterName(i11), httpUrlUrl.queryParameterValue(i11));
            }
            map.put("_time", Long.toString(jCurrentTimeMillis));
            map.put("token", this.f138731a);
            map.put("copyRight", AiAccountManager.m18917c().m18919d().getCopyRight() + "");
            map.put("industry", AiAccountManager.m18917c().m18919d().getIndustry() + "");
            if ("POST".equalsIgnoreCase(request.method())) {
                RequestBody requestBodyBody = request.body();
                if (requestBodyBody instanceof FormBody) {
                    FormBody formBody = (FormBody) requestBodyBody;
                    for (int i12 = 0; i12 < formBody.size(); i12++) {
                        map.put(formBody.name(i12), formBody.value(i12));
                    }
                }
            }
        }
        return chain.proceed(chain.request().newBuilder().url(chain.request().url().newBuilder().addQueryParameter("_time", Long.toString(jCurrentTimeMillis)).addQueryParameter("token", this.f138731a).addQueryParameter("inf_enc", m154744a(map)).addQueryParameter("copyRight", AiAccountManager.m18917c().m18919d().getCopyRight() + "").addQueryParameter("industry", AiAccountManager.m18917c().m18919d().getIndustry() + "").build()).build());
    }
}
