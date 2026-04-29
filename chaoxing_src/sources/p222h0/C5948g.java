package p222h0;

import android.graphics.Color;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5948g implements InterfaceC5963n0<Integer> {

    /* renamed from: a */
    public static final C5948g f18599a = new C5948g();

    @Override // p222h0.InterfaceC5963n0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer mo20014a(JsonReader jsonReader, float f10) throws IOException {
        boolean z9;
        double dMo6256v;
        if (jsonReader.mo6248l0() == JsonReader.Token.BEGIN_ARRAY) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z9) {
            jsonReader.mo6244g();
        }
        double dMo6256v2 = jsonReader.mo6256v();
        double dMo6256v3 = jsonReader.mo6256v();
        double dMo6256v4 = jsonReader.mo6256v();
        if (jsonReader.mo6248l0() == JsonReader.Token.NUMBER) {
            dMo6256v = jsonReader.mo6256v();
        } else {
            dMo6256v = 1.0d;
        }
        if (z9) {
            jsonReader.mo6246i();
        }
        if (dMo6256v2 <= 1.0d && dMo6256v3 <= 1.0d && dMo6256v4 <= 1.0d) {
            dMo6256v2 *= 255.0d;
            dMo6256v3 *= 255.0d;
            dMo6256v4 *= 255.0d;
            if (dMo6256v <= 1.0d) {
                dMo6256v *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dMo6256v, (int) dMo6256v2, (int) dMo6256v3, (int) dMo6256v4));
    }
}
