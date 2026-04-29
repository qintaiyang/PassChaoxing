package n20;

import com.squareup.moshi.AbstractC30154h;
import com.squareup.moshi.AbstractC30163q;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader;
import java.io.IOException;
import javax.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n20.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C37856a<T> extends AbstractC30154h<T> {

    /* renamed from: a */
    public final AbstractC30154h<T> f139793a;

    @Override // com.squareup.moshi.AbstractC30154h
    /* renamed from: m */
    public void mo121130m(AbstractC30163q abstractC30163q, @Nullable T t11) throws IOException {
        if (t11 != null) {
            this.f139793a.mo121130m(abstractC30163q, t11);
            return;
        }
        throw new JsonDataException("Unexpected null at " + abstractC30163q.getPath());
    }

    /* renamed from: p */
    public AbstractC30154h<T> m155783p() {
        return this.f139793a;
    }

    public String toString() {
        return this.f139793a + ".nonNull()";
    }

    public C37856a(AbstractC30154h<T> abstractC30154h) {
        this.f139793a = abstractC30154h;
    }

    @Override // com.squareup.moshi.AbstractC30154h
    @Nullable
    /* renamed from: b */
    public T mo121129b(JsonReader jsonReader) throws IOException {
        if (jsonReader.mo121989q0() != JsonReader.Token.NULL) {
            return this.f139793a.mo121129b(jsonReader);
        }
        throw new JsonDataException("Unexpected null at " + jsonReader.getPath());
    }
}
