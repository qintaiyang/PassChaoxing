package p761m6;

import androidx.activity.C0264s;
import androidx.annotation.NonNull;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import p956t4.C40159b;
import p956t4.InterfaceC40168k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: m6.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37667e implements InterfaceC40168k {

    /* renamed from: a */
    public static OkHttpClient f138736a;

    /* renamed from: b */
    public static OkHttpClient f138737b;

    /* renamed from: c */
    public static OkHttpClient m154746c() {
        if (f138737b == null) {
            f138737b = new C37667e().m154748b();
        }
        return f138737b;
    }

    /* renamed from: d */
    public static OkHttpClient m154747d() {
        if (f138736a == null) {
            f138736a = new C37667e().mo154743a();
        }
        return f138736a;
    }

    @Override // p956t4.InterfaceC40168k
    @NonNull
    /* renamed from: a */
    public OkHttpClient mo154743a() {
        OkHttpClient.Builder builderNewBuilder = C40159b.m163175h().newBuilder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder timeout = builderNewBuilder.connectTimeout(30L, timeUnit).readTimeout(30L, timeUnit);
        if (!C0264s.m968a(timeout)) {
            return timeout.build();
        }
        return NBSOkHttp3Instrumentation.builderInit(timeout);
    }

    /* renamed from: b */
    public OkHttpClient m154748b() {
        OkHttpClient.Builder builderNewBuilder = C40159b.m163175h().newBuilder();
        TimeUnit timeUnit = TimeUnit.DAYS;
        OkHttpClient.Builder timeout = builderNewBuilder.connectTimeout(1L, timeUnit).readTimeout(1L, timeUnit);
        if (!C0264s.m968a(timeout)) {
            return timeout.build();
        }
        return NBSOkHttp3Instrumentation.builderInit(timeout);
    }
}
