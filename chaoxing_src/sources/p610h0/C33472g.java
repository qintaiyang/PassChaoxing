package p610h0;

import android.graphics.Color;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33472g implements InterfaceC33487n0<Integer> {

    /* renamed from: a */
    public static final C33472g f128193a = new C33472g();

    @Override // p610h0.InterfaceC33487n0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer mo135567a(JsonReader jsonReader, float f11) throws IOException {
        boolean z11;
        double dMo9544v;
        if (jsonReader.mo9536l0() == JsonReader.Token.BEGIN_ARRAY) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            jsonReader.mo9532g();
        }
        double dMo9544v2 = jsonReader.mo9544v();
        double dMo9544v3 = jsonReader.mo9544v();
        double dMo9544v4 = jsonReader.mo9544v();
        if (jsonReader.mo9536l0() == JsonReader.Token.NUMBER) {
            dMo9544v = jsonReader.mo9544v();
        } else {
            dMo9544v = 1.0d;
        }
        if (z11) {
            jsonReader.mo9534i();
        }
        if (dMo9544v2 <= 1.0d && dMo9544v3 <= 1.0d && dMo9544v4 <= 1.0d) {
            dMo9544v2 *= 255.0d;
            dMo9544v3 *= 255.0d;
            dMo9544v4 *= 255.0d;
            if (dMo9544v <= 1.0d) {
                dMo9544v *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dMo9544v, (int) dMo9544v2, (int) dMo9544v3, (int) dMo9544v4));
    }
}
