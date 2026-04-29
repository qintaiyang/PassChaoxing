package p278m6;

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
/* renamed from: m6.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6238e implements InterfaceC7264k {

    /* renamed from: a */
    public static OkHttpClient f19190a;

    /* renamed from: b */
    public static OkHttpClient f19191b;

    /* renamed from: c */
    public static OkHttpClient m20735c() {
        if (f19191b == null) {
            f19191b = new C6238e().m20737b();
        }
        return f19191b;
    }

    /* renamed from: d */
    public static OkHttpClient m20736d() {
        if (f19190a == null) {
            f19190a = new C6238e().mo20732a();
        }
        return f19190a;
    }

    @Override // p352t4.InterfaceC7264k
    @NonNull
    /* renamed from: a */
    public OkHttpClient mo20732a() {
        OkHttpClient.Builder builderNewBuilder = C7255b.m24275h().newBuilder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder timeout = builderNewBuilder.connectTimeout(30L, timeUnit).readTimeout(30L, timeUnit);
        if (!C0069s.m32a(timeout)) {
            return timeout.build();
        }
        return NBSOkHttp3Instrumentation.builderInit(timeout);
    }

    /* renamed from: b */
    public OkHttpClient m20737b() {
        OkHttpClient.Builder builderNewBuilder = C7255b.m24275h().newBuilder();
        TimeUnit timeUnit = TimeUnit.DAYS;
        OkHttpClient.Builder timeout = builderNewBuilder.connectTimeout(1L, timeUnit).readTimeout(1L, timeUnit);
        if (!C0069s.m32a(timeout)) {
            return timeout.build();
        }
        return NBSOkHttp3Instrumentation.builderInit(timeout);
    }
}
