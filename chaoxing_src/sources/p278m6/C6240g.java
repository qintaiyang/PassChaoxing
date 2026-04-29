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
/* renamed from: m6.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6240g implements InterfaceC7264k {

    /* renamed from: a */
    public static OkHttpClient f19194a;

    /* renamed from: b */
    public static OkHttpClient f19195b;

    /* renamed from: c */
    public static OkHttpClient m20739c() {
        if (f19195b == null) {
            f19195b = new C6240g().m20741b();
        }
        return f19195b;
    }

    /* renamed from: d */
    public static OkHttpClient m20740d() {
        if (f19194a == null) {
            f19194a = new C6240g().mo20732a();
        }
        return f19194a;
    }

    @Override // p352t4.InterfaceC7264k
    @NonNull
    /* renamed from: a */
    public OkHttpClient mo20732a() {
        OkHttpClient.Builder builderAddInterceptor = C7255b.m24275h().newBuilder().addInterceptor(C7255b.m24277j());
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder timeout = builderAddInterceptor.connectTimeout(30L, timeUnit).readTimeout(30L, timeUnit);
        if (!C0069s.m32a(timeout)) {
            return timeout.build();
        }
        return NBSOkHttp3Instrumentation.builderInit(timeout);
    }

    /* renamed from: b */
    public OkHttpClient m20741b() {
        OkHttpClient.Builder builderAddInterceptor = C7255b.m24275h().newBuilder().addInterceptor(C7255b.m24277j());
        TimeUnit timeUnit = TimeUnit.DAYS;
        OkHttpClient.Builder timeout = builderAddInterceptor.connectTimeout(1L, timeUnit).readTimeout(1L, timeUnit);
        if (!C0069s.m32a(timeout)) {
            return timeout.build();
        }
        return NBSOkHttp3Instrumentation.builderInit(timeout);
    }
}
