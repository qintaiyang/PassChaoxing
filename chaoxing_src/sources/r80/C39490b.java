package r80;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.C38223l;
import p052bx.C3033c;
import retrofit2.InterfaceC39540i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r80.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39490b<T> implements InterfaceC39540i<T, RequestBody> {

    /* renamed from: c */
    public static final MediaType f143282c = MediaType.get("application/json; charset=UTF-8");

    /* renamed from: a */
    public final Gson f143283a;

    /* renamed from: b */
    public final TypeAdapter<T> f143284b;

    @Override // retrofit2.InterfaceC39540i
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public RequestBody mo19124b(T t11) throws IOException {
        C38223l c38223l = new C38223l();
        C3033c c3033cM107910A = this.f143283a.m107910A(new OutputStreamWriter(c38223l.mo157241j0(), StandardCharsets.UTF_8));
        this.f143284b.mo18838i(c3033cM107910A, t11);
        c3033cM107910A.close();
        return RequestBody.create(f143282c, c38223l.mo157139I());
    }

    public C39490b(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f143283a = gson;
        this.f143284b = typeAdapter;
    }
}
