package s80;

import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import retrofit2.InterfaceC6814i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s80.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7223a<T> implements InterfaceC6814i<T, RequestBody> {

    /* renamed from: a */
    public static final C7223a<Object> f22650a = new C7223a<>();

    /* renamed from: b */
    public static final MediaType f22651b = MediaType.get("text/plain; charset=UTF-8");

    @Override // retrofit2.InterfaceC6814i
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public RequestBody mo15864b(T t9) throws IOException {
        return RequestBody.create(f22651b, String.valueOf(t9));
    }
}
