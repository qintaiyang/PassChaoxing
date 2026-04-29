package p575fe;

import ee.InterfaceC32809d;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: fe.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33045d implements Interceptor {

    /* renamed from: a */
    public InterfaceC32809d f127203a;

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request requestM133396a = this.f127203a.m133396a(chain.request());
        if (requestM133396a == null) {
            requestM133396a = chain.request();
        }
        return chain.proceed(requestM133396a);
    }

    public C33045d(InterfaceC32809d builder) {
        this.f127203a = builder;
    }
}
