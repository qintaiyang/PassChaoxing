package es;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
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
/* renamed from: es.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32887e implements Interceptor {

    /* renamed from: d */
    public static final String f126743d = "cxsign";

    /* renamed from: e */
    public static final String f126744e = "cxtime";

    /* renamed from: f */
    public static final String f126745f = "cxcid";

    /* renamed from: a */
    public final InterfaceC32884b f126746a;

    /* renamed from: b */
    public final InterfaceC32897o f126747b;

    /* renamed from: c */
    public final Map<String, String> f126748c;

    public C32887e(@NonNull InterfaceC32884b interfaceC32884b, @NonNull InterfaceC32897o interfaceC32897o) {
        this(interfaceC32884b, interfaceC32897o, null);
    }

    public C32887e(@NonNull InterfaceC32884b interfaceC32884b, @NonNull InterfaceC32897o interfaceC32897o, @Nullable Map<String, String> map) {
        this.f126746a = interfaceC32884b;
        this.f126747b = interfaceC32897o;
        this.f126748c = map;
    }

    /* renamed from: a */
    public final String m133705a(Map<String, String> map) {
        ArrayList arrayList = new ArrayList(map.keySet());
        Collections.sort(arrayList);
        StringBuilder sb2 = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            String str2 = map.get(str);
            sb2.append(str);
            if (str2 == null) {
                str2 = "";
            }
            sb2.append(str2);
        }
        sb2.append(this.f126747b.get());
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
        HashMap map = new HashMap();
        Map<String, String> map2 = this.f126748c;
        if (map2 != null) {
            map.putAll(map2);
            map.put("cxtime", Long.toString(jCurrentTimeMillis));
            map.put("cxcid", this.f126746a.get());
        } else {
            Request request = chain.request();
            HttpUrl httpUrlUrl = request.url();
            for (int i11 = 0; i11 < httpUrlUrl.querySize(); i11++) {
                map.put(httpUrlUrl.queryParameterName(i11), httpUrlUrl.queryParameterValue(i11));
            }
            map.put("cxtime", Long.toString(jCurrentTimeMillis));
            map.put("cxcid", this.f126746a.get());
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
        String strM133705a = m133705a(map);
        return chain.proceed(chain.request().newBuilder().header(f126743d, strM133705a).url(chain.request().url().newBuilder().addQueryParameter("cxtime", Long.toString(jCurrentTimeMillis)).addQueryParameter("cxcid", this.f126746a.get()).build()).build());
    }
}
