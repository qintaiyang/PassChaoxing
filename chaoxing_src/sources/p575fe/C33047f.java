package p575fe;

import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Response;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: fe.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33047f implements Interceptor {

    /* renamed from: a */
    public InterfaceC33046e f127204a;

    public C33047f() {
    }

    public C33047f(InterfaceC33046e responseHandler) {
        this.f127204a = responseHandler;
    }

    /* renamed from: a */
    public void m134271a(InterfaceC33046e responseHandler) {
        this.f127204a = responseHandler;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        return this.f127204a.mo134269a(chain.proceed(chain.request()));
    }
}
