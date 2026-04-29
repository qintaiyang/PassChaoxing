package p575fe;

import de.C32522f;
import ie.C33960f;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.apache.http.HttpHeaders;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: fe.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33042a implements Interceptor {

    /* renamed from: a */
    public Map<String, String> f127202a;

    /* renamed from: a */
    public C33042a m134268a(Map<String, String> header) {
        HashMap map = new HashMap();
        Map<String, String> map2 = this.f127202a;
        if (map2 != null) {
            map.putAll(map2);
        }
        if (header != null) {
            map.putAll(header);
        }
        return new C33042a(map);
    }

    public C33042a(Map<String, String> header) {
        this.f127202a = header;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        Map<String, String> map = this.f127202a;
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : this.f127202a.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (key != null && key.trim().length() > 0) {
                    builderNewBuilder.header(key.trim(), value);
                }
            }
            this.f127202a.put(HttpHeaders.ACCEPT_LANGUAGE, C32522f.m132394a());
            if (C33960f.m137137m(C32522f.m132401h())) {
                this.f127202a.put("User-Agent", C32522f.m132401h());
            }
        }
        return chain.proceed(builderNewBuilder.build());
    }
}
