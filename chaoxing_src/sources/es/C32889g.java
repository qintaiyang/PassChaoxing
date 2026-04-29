package es;

import android.util.Pair;
import androidx.activity.C0264s;
import androidx.annotation.NonNull;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import java.util.HashMap;
import java.util.Map;
import okhttp3.OkHttpClient;
import p678j9.C35095f;
import p678j9.InterfaceC35101l;
import p678j9.InterfaceC35105p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: es.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32889g implements InterfaceC35101l {

    /* renamed from: b */
    public static final Map<Pair<String, String>, OkHttpClient> f126751b = new HashMap();

    /* renamed from: a */
    public final Pair<String, String> f126752a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: es.g$a */
    public class a implements InterfaceC35105p {
        @Override // p678j9.InterfaceC35105p
        /* renamed from: a */
        public void mo133704a() {
            C32889g.f126751b.clear();
        }
    }

    static {
        C35095f.m139222d(new a());
    }

    /* renamed from: c */
    public static C32889g m133709c(@NonNull Pair<String, String> pair) {
        return new C32889g(pair);
    }

    @Override // p678j9.InterfaceC35101l
    @NonNull
    /* renamed from: a */
    public OkHttpClient mo132527a() {
        OkHttpClient okHttpClientBuild;
        Map<Pair<String, String>, OkHttpClient> map = f126751b;
        OkHttpClient okHttpClient = map.get(this.f126752a);
        if (okHttpClient != null) {
            return okHttpClient;
        }
        synchronized (C32889g.class) {
            try {
                okHttpClientBuild = map.get(this.f126752a);
                if (okHttpClientBuild == null) {
                    OkHttpClient.Builder builderNewBuilder = C35095f.m139226h().newBuilder();
                    Pair<String, String> pair = this.f126752a;
                    OkHttpClient.Builder builderAddInterceptor = builderNewBuilder.addInterceptor(new C32890h((String) pair.first, (String) pair.second));
                    okHttpClientBuild = !C0264s.m968a(builderAddInterceptor) ? builderAddInterceptor.build() : NBSOkHttp3Instrumentation.builderInit(builderAddInterceptor);
                    map.put(this.f126752a, okHttpClientBuild);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return okHttpClientBuild;
    }

    public C32889g(Pair<String, String> pair) {
        this.f126752a = pair;
    }
}
