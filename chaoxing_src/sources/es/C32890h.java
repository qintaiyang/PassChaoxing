package es;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import okhttp3.FormBody;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: es.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32890h implements Interceptor {

    /* renamed from: e */
    public static final String f126753e = "_time";

    /* renamed from: f */
    public static final String f126754f = "token";

    /* renamed from: g */
    public static final String f126755g = "inf_enc";

    /* renamed from: h */
    public static final String f126756h = "_key";

    /* renamed from: a */
    public final String f126757a;

    /* renamed from: b */
    public final String f126758b;

    /* renamed from: c */
    public final String f126759c;

    /* renamed from: d */
    public final Map<String, String> f126760d;

    public C32890h(@NonNull String str, @NonNull String str2) {
        this(str, str2, null);
    }

    public C32890h(@NonNull String str, @NonNull String str2, @Nullable Map<String, String> map) {
        this.f126757a = "_c_0_";
        this.f126758b = str;
        this.f126759c = str2;
        this.f126760d = map;
    }

    /* renamed from: a */
    private String m133710a(Map<String, String> map) {
        ArrayList arrayList = new ArrayList(map.keySet());
        Collections.sort(arrayList);
        StringBuilder sb2 = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (sb2.length() > 0) {
                sb2.append("&");
            }
            String str2 = map.get(str);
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
        sb2.append(this.f126759c);
        try {
            return C32899q.m133726b(sb2.toString());
        } catch (Exception e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // okhttp3.Interceptor
    @NonNull
    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strReplace = UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
        HashMap map = new HashMap();
        Map<String, String> map2 = this.f126760d;
        if (map2 != null) {
            map.putAll(map2);
            map.put("_time", Long.toString(jCurrentTimeMillis));
            map.put("token", this.f126758b);
            map.put("_c_0_", strReplace);
        } else {
            Request request = chain.request();
            HttpUrl httpUrlUrl = request.url();
            for (int i11 = 0; i11 < httpUrlUrl.querySize(); i11++) {
                map.put(httpUrlUrl.queryParameterName(i11), httpUrlUrl.queryParameterValue(i11));
            }
            map.put("_c_0_", strReplace);
            map.put("_time", Long.toString(jCurrentTimeMillis));
            map.put("token", this.f126758b);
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
        return chain.proceed(chain.request().newBuilder().url(chain.request().url().newBuilder().addQueryParameter("_c_0_", strReplace).addQueryParameter("_time", Long.toString(jCurrentTimeMillis)).addQueryParameter("token", this.f126758b).addQueryParameter("inf_enc", m133710a(map)).build()).build());
    }
}
