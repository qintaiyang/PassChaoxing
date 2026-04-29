package r80;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.InterfaceC6814i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r80.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6784c<T> implements InterfaceC6814i<ResponseBody, T> {

    /* renamed from: a */
    public final Gson f20357a;

    /* renamed from: b */
    public final TypeAdapter<T> f20358b;

    @Override // retrofit2.InterfaceC6814i
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public T mo15864b(ResponseBody responseBody) throws IOException {
        bx.a aVarZ = this.f20357a.z(responseBody.charStream());
        try {
            T t9 = (T) this.f20358b.e(aVarZ);
            if (aVarZ.y0() == JsonToken.END_DOCUMENT) {
                return t9;
            }
            throw new JsonIOException("JSON document was not fully consumed.");
        } finally {
            responseBody.close();
        }
    }

    public C6784c(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f20357a = gson;
        this.f20358b = typeAdapter;
    }
}
