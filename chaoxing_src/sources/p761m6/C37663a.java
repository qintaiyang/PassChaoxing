package p761m6;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicommon.utils.C5668m;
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
/* renamed from: m6.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37663a implements Interceptor {

    /* renamed from: d */
    public static final String f138716d = "_time";

    /* renamed from: e */
    public static final String f138717e = "token";

    /* renamed from: f */
    public static final String f138718f = "inf_enc";

    /* renamed from: g */
    public static final String f138719g = "_key";

    /* renamed from: a */
    public final String f138720a;

    /* renamed from: b */
    public final String f138721b;

    /* renamed from: c */
    public final Map<String, String> f138722c;

    public C37663a(@NonNull String token, @NonNull String key) {
        this(token, key, null);
    }

    public C37663a(@NonNull String token, @NonNull String key, @Nullable Map<String, String> fields) {
        this.f138720a = token;
        this.f138721b = key;
        this.f138722c = fields;
    }

    /* renamed from: a */
    public final String m154741a(Map<String, String> fields) {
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
        sb2.append(this.f138721b);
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
        Map<String, String> map2 = this.f138722c;
        if (map2 != null) {
            map.putAll(map2);
            map.put("_time", Long.toString(jCurrentTimeMillis));
            map.put("token", this.f138720a);
        } else {
            Request request = chain.request();
            HttpUrl httpUrlUrl = request.url();
            for (int i11 = 0; i11 < httpUrlUrl.querySize(); i11++) {
                map.put(httpUrlUrl.queryParameterName(i11), httpUrlUrl.queryParameterValue(i11));
            }
            map.put("_time", Long.toString(jCurrentTimeMillis));
            map.put("token", this.f138720a);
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
        return chain.proceed(chain.request().newBuilder().url(chain.request().url().newBuilder().addQueryParameter("_time", Long.toString(jCurrentTimeMillis)).addQueryParameter("token", this.f138720a).addQueryParameter("inf_enc", m154741a(map)).build()).build());
    }
}
