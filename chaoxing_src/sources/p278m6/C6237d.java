package p278m6;

import android.util.Pair;
import androidx.activity.C0069s;
import androidx.annotation.NonNull;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import p352t4.C7255b;
import p352t4.InterfaceC7264k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: m6.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6237d implements InterfaceC7264k {

    /* renamed from: a */
    public static final Pair<String, String> f19188a = new Pair<>("686900735edb4fa6af7fe7145db9b1d3", "1bff35622fa8458dae1d60a84b135cbb");

    /* renamed from: b */
    public static OkHttpClient f19189b;

    /* renamed from: b */
    public static OkHttpClient m20734b() {
        if (f19189b == null) {
            f19189b = new C6237d().mo20732a();
        }
        return f19189b;
    }

    @Override // p352t4.InterfaceC7264k
    @NonNull
    /* renamed from: a */
    public OkHttpClient mo20732a() {
        OkHttpClient.Builder builderNewBuilder = C7255b.m24275h().newBuilder();
        Pair<String, String> pair = f19188a;
        OkHttpClient.Builder builderAddInterceptor = builderNewBuilder.addInterceptor(new C6236c((String) pair.first, (String) pair.second));
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder timeout = builderAddInterceptor.connectTimeout(30L, timeUnit).readTimeout(30L, timeUnit);
        if (!C0069s.m32a(timeout)) {
            return timeout.build();
        }
        return NBSOkHttp3Instrumentation.builderInit(timeout);
    }
}
