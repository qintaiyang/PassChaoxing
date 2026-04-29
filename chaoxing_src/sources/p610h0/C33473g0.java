package p610h0;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import p669j0.C35008k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33473g0 implements InterfaceC33487n0<C35008k> {

    /* renamed from: a */
    public static final C33473g0 f128194a = new C33473g0();

    @Override // p610h0.InterfaceC33487n0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C35008k mo135567a(JsonReader jsonReader, float f11) throws IOException {
        boolean z11;
        if (jsonReader.mo9536l0() == JsonReader.Token.BEGIN_ARRAY) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            jsonReader.mo9532g();
        }
        float fMo9544v = (float) jsonReader.mo9544v();
        float fMo9544v2 = (float) jsonReader.mo9544v();
        while (jsonReader.mo9540p()) {
            jsonReader.mo9541p0();
        }
        if (z11) {
            jsonReader.mo9534i();
        }
        return new C35008k((fMo9544v / 100.0f) * f11, (fMo9544v2 / 100.0f) * f11);
    }
}
