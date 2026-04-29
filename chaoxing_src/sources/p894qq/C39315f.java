package p894qq;

import com.chaoxing.reader.CReader;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import java.util.concurrent.TimeUnit;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: qq.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C39315f {

    /* renamed from: a */
    public Interceptor[] f142977a;

    /* renamed from: b */
    public InterfaceC39310a f142978b;

    /* renamed from: b */
    public static C39315f m160028b() {
        return new C39315f();
    }

    /* renamed from: a */
    public OkHttpClient m160029a() {
        OkHttpClient.Builder builderNewBuilder = NBSOkHttp3Instrumentation.init().newBuilder();
        builderNewBuilder.addInterceptor(new C39312c());
        Interceptor[] interceptorArr = this.f142977a;
        if (interceptorArr != null) {
            for (Interceptor interceptor : interceptorArr) {
                builderNewBuilder.addInterceptor(interceptor);
            }
        }
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builderNewBuilder.readTimeout(60L, timeUnit);
        builderNewBuilder.connectTimeout(60L, timeUnit);
        InterfaceC39310a interfaceC39310a = this.f142978b;
        if (interfaceC39310a != null) {
            builderNewBuilder.cookieJar(new C39316g(interfaceC39310a));
        } else if (CReader.get().getCookieHandler() != null) {
            builderNewBuilder.cookieJar(new C39316g(CReader.get().getCookieHandler()));
        } else {
            builderNewBuilder.cookieJar(new C39316g(new C39311b()));
        }
        if (CReader.DEVELOP) {
            HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor();
            httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
            builderNewBuilder.addInterceptor(httpLoggingInterceptor);
        }
        return NBSOkHttp3Instrumentation.builderInit(builderNewBuilder);
    }

    /* renamed from: c */
    public void m160030c(InterfaceC39310a cookieHandler) {
        this.f142978b = cookieHandler;
    }

    /* renamed from: d */
    public C39315f m160031d(Interceptor... interceptors) {
        this.f142977a = interceptors;
        return this;
    }
}
