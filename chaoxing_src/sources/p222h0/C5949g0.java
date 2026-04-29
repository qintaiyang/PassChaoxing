package p222h0;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import p242j0.C6049k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5949g0 implements InterfaceC5963n0<C6049k> {

    /* renamed from: a */
    public static final C5949g0 f18600a = new C5949g0();

    @Override // p222h0.InterfaceC5963n0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C6049k mo20014a(JsonReader jsonReader, float f10) throws IOException {
        boolean z9;
        if (jsonReader.mo6248l0() == JsonReader.Token.BEGIN_ARRAY) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z9) {
            jsonReader.mo6244g();
        }
        float fMo6256v = (float) jsonReader.mo6256v();
        float fMo6256v2 = (float) jsonReader.mo6256v();
        while (jsonReader.mo6252p()) {
            jsonReader.mo6253p0();
        }
        if (z9) {
            jsonReader.mo6246i();
        }
        return new C6049k((fMo6256v / 100.0f) * f10, (fMo6256v2 / 100.0f) * f10);
    }
}
