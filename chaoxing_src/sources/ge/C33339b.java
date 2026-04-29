package ge;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.C38223l;
import p052bx.C3033c;
import retrofit2.InterfaceC39540i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: ge.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33339b<T> implements InterfaceC39540i<T, RequestBody> {

    /* renamed from: c */
    public static final MediaType f127876c = MediaType.parse("application/json; charset=UTF-8");

    /* renamed from: d */
    public static final Charset f127877d = Charset.forName("UTF-8");

    /* renamed from: a */
    public final Gson f127878a;

    /* renamed from: b */
    public final TypeAdapter<T> f127879b;

    @Override // retrofit2.InterfaceC39540i
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public RequestBody mo19124b(T value) throws IOException {
        C38223l c38223l = new C38223l();
        C3033c c3033cM107910A = this.f127878a.m107910A(new OutputStreamWriter(c38223l.mo157241j0(), f127877d));
        this.f127879b.mo18838i(c3033cM107910A, value);
        c3033cM107910A.close();
        return RequestBody.create(f127876c, c38223l.mo157139I());
    }

    public C33339b(Gson gson, TypeAdapter<T> adapter) {
        this.f127878a = gson;
        this.f127879b = adapter;
    }
}
