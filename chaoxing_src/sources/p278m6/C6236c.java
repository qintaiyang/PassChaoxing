package p278m6;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import anet.channel.request.Request;
import com.chaoxing.aicommon.utils.C5142m;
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
import okhttp3.Response;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m6.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6236c implements Interceptor {

    /* renamed from: d */
    public static final String f19179d = "_time";

    /* renamed from: e */
    public static final String f19180e = "token";

    /* renamed from: f */
    public static final String f19181f = "copyRight";

    /* renamed from: g */
    public static final String f19182g = "industry";

    /* renamed from: h */
    public static final String f19183h = "inf_enc";

    /* renamed from: i */
    public static final String f19184i = "_key";

    /* renamed from: a */
    public final String f19185a;

    /* renamed from: b */
    public final String f19186b;

    /* renamed from: c */
    public final Map<String, String> f19187c;

    public C6236c(@NonNull String token, @NonNull String key) {
        this(token, key, null);
    }

    public C6236c(@NonNull String token, @NonNull String key, @Nullable Map<String, String> fields) {
        this.f19185a = token;
        this.f19186b = key;
        this.f19187c = fields;
    }

    /* renamed from: a */
    private String m20733a(Map<String, String> fields) {
        ArrayList arrayList = new ArrayList(fields.keySet());
        Collections.sort(arrayList);
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (sb.length() > 0) {
                sb.append("&");
            }
            String str2 = fields.get(str);
            sb.append(str);
            sb.append("=");
            if (str2 == null) {
                str2 = "";
            }
            sb.append(str2);
        }
        sb.append("&");
        sb.append("_key");
        sb.append("=");
        sb.append(this.f19186b);
        try {
            return C5142m.m15644c(sb.toString());
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        }
    }

    @NonNull
    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map = new HashMap();
        Map<String, String> map2 = this.f19187c;
        if (map2 != null) {
            map.putAll(map2);
            map.put("_time", Long.toString(jCurrentTimeMillis));
            map.put("token", this.f19185a);
            map.put(f19181f, AiAccountManager.m15657c().m15659d().getCopyRight() + "");
            map.put(f19182g, AiAccountManager.m15657c().m15659d().getIndustry() + "");
        } else {
            Request request = chain.request();
            HttpUrl httpUrlUrl = request.url();
            for (int i9 = 0; i9 < httpUrlUrl.querySize(); i9++) {
                map.put(httpUrlUrl.queryParameterName(i9), httpUrlUrl.queryParameterValue(i9));
            }
            map.put("_time", Long.toString(jCurrentTimeMillis));
            map.put("token", this.f19185a);
            map.put(f19181f, AiAccountManager.m15657c().m15659d().getCopyRight() + "");
            map.put(f19182g, AiAccountManager.m15657c().m15659d().getIndustry() + "");
            if (Request.Method.POST.equalsIgnoreCase(request.method())) {
                FormBody formBodyBody = request.body();
                if (formBodyBody instanceof FormBody) {
                    FormBody formBody = formBodyBody;
                    for (int i10 = 0; i10 < formBody.size(); i10++) {
                        map.put(formBody.name(i10), formBody.value(i10));
                    }
                }
            }
        }
        return chain.proceed(chain.request().newBuilder().url(chain.request().url().newBuilder().addQueryParameter("_time", Long.toString(jCurrentTimeMillis)).addQueryParameter("token", this.f19185a).addQueryParameter("inf_enc", m20733a(map)).addQueryParameter(f19181f, AiAccountManager.m15657c().m15659d().getCopyRight() + "").addQueryParameter(f19182g, AiAccountManager.m15657c().m15659d().getIndustry() + "").build()).build());
    }
}
