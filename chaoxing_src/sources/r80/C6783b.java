package r80;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.l;
import retrofit2.InterfaceC6814i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r80.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6783b<T> implements InterfaceC6814i<T, RequestBody> {

    /* renamed from: c */
    public static final MediaType f20354c = MediaType.get("application/json; charset=UTF-8");

    /* renamed from: a */
    public final Gson f20355a;

    /* renamed from: b */
    public final TypeAdapter<T> f20356b;

    @Override // retrofit2.InterfaceC6814i
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public RequestBody mo15864b(T t9) throws IOException {
        l lVar = new l();
        bx.c cVarA = this.f20355a.A(new OutputStreamWriter(lVar.j0(), StandardCharsets.UTF_8));
        this.f20356b.i(cVarA, t9);
        cVarA.close();
        return RequestBody.create(f20354c, lVar.I());
    }

    public C6783b(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f20355a = gson;
        this.f20356b = typeAdapter;
    }
}
