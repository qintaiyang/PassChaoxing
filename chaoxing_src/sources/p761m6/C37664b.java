package p761m6;

import android.util.Pair;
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
/* renamed from: m6.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37664b implements InterfaceC40168k {

    /* renamed from: a */
    public static final Pair<String, String> f138723a = new Pair<>("686900735edb4fa6af7fe7145db9b1d3", "1bff35622fa8458dae1d60a84b135cbb");

    /* renamed from: b */
    public static OkHttpClient f138724b;

    /* renamed from: b */
    public static OkHttpClient m154742b() {
        if (f138724b == null) {
            f138724b = new C37664b().mo154743a();
        }
        return f138724b;
    }

    @Override // p956t4.InterfaceC40168k
    @NonNull
    /* renamed from: a */
    public OkHttpClient mo154743a() {
        OkHttpClient.Builder builderNewBuilder = C40159b.m163175h().newBuilder();
        Pair<String, String> pair = f138723a;
        OkHttpClient.Builder builderAddInterceptor = builderNewBuilder.addInterceptor(new C37663a((String) pair.first, (String) pair.second));
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder timeout = builderAddInterceptor.connectTimeout(30L, timeUnit).readTimeout(30L, timeUnit);
        if (!C0264s.m968a(timeout)) {
            return timeout.build();
        }
        return NBSOkHttp3Instrumentation.builderInit(timeout);
    }
}
