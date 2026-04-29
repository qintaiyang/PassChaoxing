package r80;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import okhttp3.ResponseBody;
import p052bx.C3031a;
import retrofit2.InterfaceC39540i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r80.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39491c<T> implements InterfaceC39540i<ResponseBody, T> {

    /* renamed from: a */
    public final Gson f143285a;

    /* renamed from: b */
    public final TypeAdapter<T> f143286b;

    @Override // retrofit2.InterfaceC39540i
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public T mo19124b(ResponseBody responseBody) throws IOException {
        C3031a c3031aM107942z = this.f143285a.m107942z(responseBody.charStream());
        try {
            T tMo18837e = this.f143286b.mo18837e(c3031aM107942z);
            if (c3031aM107942z.mo4741y0() == JsonToken.END_DOCUMENT) {
                return tMo18837e;
            }
            throw new JsonIOException("JSON document was not fully consumed.");
        } finally {
            responseBody.close();
        }
    }

    public C39491c(Gson gson, TypeAdapter<T> typeAdapter) {
        this.f143285a = gson;
        this.f143286b = typeAdapter;
    }
}
