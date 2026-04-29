package p1100xv;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ge.InterfaceC33338a;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import okhttp3.FormBody;
import okhttp3.HttpUrl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xv.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41488a {
    @NonNull
    /* renamed from: a */
    public static String m167901a(@NonNull String s11) {
        String strQueryParameter = HttpUrl.get(InterfaceC33338a.f127875a).newBuilder().addQueryParameter("a", s11).build().queryParameter("a");
        Objects.requireNonNull(strQueryParameter);
        return strQueryParameter;
    }

    @Nullable
    /* renamed from: b */
    public static String m167902b(@NonNull Map<String, String> queries) {
        HttpUrl.Builder builderNewBuilder = HttpUrl.get(InterfaceC33338a.f127875a).newBuilder();
        for (Map.Entry<String, String> entry : queries.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key != null && value != null) {
                builderNewBuilder.addQueryParameter(key, value);
            }
        }
        return builderNewBuilder.build().encodedQuery();
    }

    @NonNull
    /* renamed from: d */
    public static FormBody m167904d(@NonNull Map<String, String> fields) {
        FormBody.Builder builder = new FormBody.Builder();
        for (Map.Entry<String, String> entry : fields.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                builder.add(entry.getKey(), entry.getValue());
            }
        }
        return builder.build();
    }

    @NonNull
    /* renamed from: f */
    public static Map<String, String> m167906f(@NonNull String url) {
        HashMap map = new HashMap();
        HttpUrl httpUrl = HttpUrl.get(url);
        for (int i11 = 0; i11 < httpUrl.querySize(); i11++) {
            map.put(httpUrl.queryParameterName(i11), httpUrl.queryParameterValue(i11));
        }
        return map;
    }

    @NonNull
    /* renamed from: c */
    public static String m167903c(@NonNull String url) {
        return HttpUrl.get(url).toString();
    }

    @Nullable
    /* renamed from: e */
    public static String m167905e(@NonNull String url, @NonNull String name, @Nullable String defaultValue) {
        String strQueryParameter = HttpUrl.get(Uri.parse(url).buildUpon().scheme("https").build().toString()).queryParameter(name);
        if (strQueryParameter != null) {
            return strQueryParameter;
        }
        return defaultValue;
    }
}
