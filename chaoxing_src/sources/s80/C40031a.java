package s80;

import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import retrofit2.InterfaceC39540i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s80.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C40031a<T> implements InterfaceC39540i<T, RequestBody> {

    /* renamed from: a */
    public static final C40031a<Object> f145941a = new C40031a<>();

    /* renamed from: b */
    public static final MediaType f145942b = MediaType.get("text/plain; charset=UTF-8");

    @Override // retrofit2.InterfaceC39540i
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public RequestBody mo19124b(T t11) throws IOException {
        return RequestBody.create(f145942b, String.valueOf(t11));
    }
}
