package ge;

import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.InterfaceC39540i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: ge.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33342e<T> implements InterfaceC39540i<ResponseBody, T> {

    /* renamed from: a */
    public AbstractC33340c<T> f127884a;

    @Override // retrofit2.InterfaceC39540i
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public T mo19124b(ResponseBody body) throws IOException {
        return this.f127884a.mo879a(body);
    }

    public C33342e(AbstractC33340c<T> converter) {
        this.f127884a = converter;
    }
}
