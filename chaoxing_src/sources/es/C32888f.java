package es;

import androidx.activity.C0264s;
import androidx.annotation.NonNull;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import java.util.HashMap;
import java.util.Map;
import okhttp3.Dns;
import okhttp3.OkHttpClient;
import p678j9.C35095f;
import p678j9.InterfaceC35101l;
import p678j9.InterfaceC35105p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: es.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32888f implements InterfaceC35101l {

    /* renamed from: b */
    public static final Map<Dns, OkHttpClient> f126749b;

    /* renamed from: a */
    public final Dns f126750a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: es.f$a */
    public class a implements InterfaceC35105p {
        @Override // p678j9.InterfaceC35105p
        /* renamed from: a */
        public void mo133704a() {
            C32888f.f126749b.clear();
        }
    }

    static {
        C35095f.m139222d(new a());
        f126749b = new HashMap();
    }

    /* renamed from: c */
    public static C32888f m133707c(Dns dns) {
        return new C32888f(dns);
    }

    @Override // p678j9.InterfaceC35101l
    @NonNull
    /* renamed from: a */
    public OkHttpClient mo132527a() {
        OkHttpClient okHttpClientBuild;
        Map<Dns, OkHttpClient> map = f126749b;
        OkHttpClient okHttpClient = map.get(this.f126750a);
        if (okHttpClient != null) {
            return okHttpClient;
        }
        synchronized (C32888f.class) {
            try {
                okHttpClientBuild = map.get(this.f126750a);
                if (okHttpClientBuild == null) {
                    OkHttpClient.Builder builderDns = C35095f.m139226h().newBuilder().dns(this.f126750a);
                    okHttpClientBuild = !C0264s.m968a(builderDns) ? builderDns.build() : NBSOkHttp3Instrumentation.builderInit(builderDns);
                    map.put(this.f126750a, okHttpClientBuild);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return okHttpClientBuild;
    }

    public C32888f(Dns dns) {
        this.f126750a = dns;
    }
}
