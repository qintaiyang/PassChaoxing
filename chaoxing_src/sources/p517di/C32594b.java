package p517di;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ie.C33964j;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;
import okhttp3.FormBody;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: di.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C32594b implements Interceptor {

    /* renamed from: b */
    public static final String f125959b = "appid";

    /* renamed from: c */
    public static final String f125960c = "B44F2B1D-03D0-47FF-A458-B734A9BF1FD2";

    /* renamed from: d */
    public static final String f125961d = "E39AB4163EC677E5BF3F80199945B1B4";

    /* renamed from: e */
    public static final String f125962e = "timestamp";

    /* renamed from: f */
    public static final String f125963f = "nonce";

    /* renamed from: g */
    public static final String f125964g = "signature";

    /* renamed from: a */
    public final Map<String, String> f125965a;

    public C32594b() {
        this(null);
    }

    public C32594b(@Nullable Map<String, String> fields) {
        this.f125965a = fields;
    }

    /* renamed from: a */
    public final String m132528a(Map<String, String> fields) throws NoSuchAlgorithmException {
        StringBuilder sb2 = new StringBuilder();
        for (String str : fields.keySet()) {
            sb2.append(str);
            sb2.append("#");
            sb2.append(fields.get(str));
            sb2.append("#");
        }
        sb2.append(f125961d);
        String strM137169c = C33964j.m137169c(sb2.toString());
        return strM137169c != null ? strM137169c.toUpperCase() : strM137169c;
    }

    @Override // okhttp3.Interceptor
    @NonNull
    public Response intercept(@NonNull Interceptor.Chain chain) throws NoSuchAlgorithmException, IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iNextInt = new Random().nextInt();
        TreeMap treeMap = new TreeMap();
        Map<String, String> map = this.f125965a;
        if (map != null) {
            treeMap.putAll(map);
            treeMap.put("timestamp", Long.toString(jCurrentTimeMillis));
            treeMap.put("appid", f125960c);
            treeMap.put("nonce", Integer.toString(iNextInt));
        } else {
            Request request = chain.request();
            HttpUrl httpUrlUrl = request.url();
            for (int i11 = 0; i11 < httpUrlUrl.querySize(); i11++) {
                treeMap.put(httpUrlUrl.queryParameterName(i11), httpUrlUrl.queryParameterValue(i11));
            }
            treeMap.put("timestamp", Long.toString(jCurrentTimeMillis));
            treeMap.put("appid", f125960c);
            treeMap.put("nonce", Integer.toString(iNextInt));
            if ("POST".equalsIgnoreCase(request.method())) {
                RequestBody requestBodyBody = request.body();
                if (requestBodyBody instanceof FormBody) {
                    FormBody formBody = (FormBody) requestBodyBody;
                    for (int i12 = 0; i12 < formBody.size(); i12++) {
                        treeMap.put(formBody.name(i12), formBody.value(i12));
                    }
                }
            }
        }
        return chain.proceed(chain.request().newBuilder().url(chain.request().url().newBuilder().addQueryParameter("timestamp", Long.toString(jCurrentTimeMillis)).addQueryParameter("appid", f125960c).addQueryParameter("nonce", Integer.toString(iNextInt)).addQueryParameter("signature", m132528a(treeMap)).build()).build());
    }
}
