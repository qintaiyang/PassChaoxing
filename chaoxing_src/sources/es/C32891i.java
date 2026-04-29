package es;

import android.util.Pair;
import androidx.activity.C0264s;
import androidx.annotation.NonNull;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import okhttp3.OkHttpClient;
import p678j9.C35095f;
import p678j9.InterfaceC35101l;
import p678j9.InterfaceC35105p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: es.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32891i implements InterfaceC35101l {

    /* renamed from: b */
    public static volatile OkHttpClient f126761b;

    /* renamed from: a */
    public final Pair<String, String> f126762a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: es.i$a */
    public class a implements InterfaceC35105p {
        @Override // p678j9.InterfaceC35105p
        /* renamed from: a */
        public void mo133704a() {
            OkHttpClient unused = C32891i.f126761b = null;
        }
    }

    static {
        C35095f.m139222d(new a());
    }

    /* renamed from: c */
    public static C32891i m133712c(@NonNull Pair<String, String> pair) {
        return new C32891i(pair);
    }

    @Override // p678j9.InterfaceC35101l
    @NonNull
    /* renamed from: a */
    public OkHttpClient mo132527a() {
        if (f126761b == null) {
            synchronized (C32891i.class) {
                try {
                    if (f126761b == null) {
                        OkHttpClient.Builder builderNewBuilder = C35095f.m139226h().newBuilder();
                        Pair<String, String> pair = this.f126762a;
                        OkHttpClient.Builder builderAddInterceptor = builderNewBuilder.addInterceptor(new C32892j((String) pair.first, (String) pair.second));
                        f126761b = !C0264s.m968a(builderAddInterceptor) ? builderAddInterceptor.build() : NBSOkHttp3Instrumentation.builderInit(builderAddInterceptor);
                    }
                } finally {
                }
            }
        }
        return f126761b;
    }

    public C32891i(Pair<String, String> pair) {
        this.f126762a = pair;
    }
}
