package p517di;

import androidx.activity.C0264s;
import androidx.annotation.NonNull;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import okhttp3.OkHttpClient;
import p678j9.C35095f;
import p678j9.InterfaceC35101l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: di.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C32593a implements InterfaceC35101l {

    /* renamed from: a */
    public static OkHttpClient f125958a;

    /* renamed from: b */
    public static OkHttpClient m132526b() {
        if (f125958a == null) {
            f125958a = new C32593a().mo132527a();
        }
        return f125958a;
    }

    @Override // p678j9.InterfaceC35101l
    @NonNull
    /* renamed from: a */
    public OkHttpClient mo132527a() {
        OkHttpClient.Builder builderAddInterceptor = C35095f.m139226h().newBuilder().addInterceptor(new C32594b());
        if (!C0264s.m968a(builderAddInterceptor)) {
            return builderAddInterceptor.build();
        }
        return NBSOkHttp3Instrumentation.builderInit(builderAddInterceptor);
    }
}
