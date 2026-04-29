package p222h0;

import com.airbnb.lottie.C3152k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import p178d0.C5656b;
import p178d0.C5666l;
import p190e0.C5784g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.e0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5945e0 {

    /* renamed from: a */
    public static final JsonReader.C3168a f18596a = JsonReader.C3168a.m6257a("nm", "c", "o", "tr", "hd");

    /* renamed from: a */
    public static C5784g m20041a(JsonReader jsonReader, C3152k c3152k) throws IOException {
        String strMo6243f0 = null;
        C5656b c5656bM20032f = null;
        C5656b c5656bM20032f2 = null;
        C5666l c5666lM20025g = null;
        boolean zMo6254q = false;
        while (jsonReader.mo6252p()) {
            int iMo6250n0 = jsonReader.mo6250n0(f18596a);
            if (iMo6250n0 == 0) {
                strMo6243f0 = jsonReader.mo6243f0();
            } else if (iMo6250n0 == 1) {
                c5656bM20032f = C5942d.m20032f(jsonReader, c3152k, false);
            } else if (iMo6250n0 == 2) {
                c5656bM20032f2 = C5942d.m20032f(jsonReader, c3152k, false);
            } else if (iMo6250n0 == 3) {
                c5666lM20025g = C5940c.m20025g(jsonReader, c3152k);
            } else if (iMo6250n0 != 4) {
                jsonReader.mo6253p0();
            } else {
                zMo6254q = jsonReader.mo6254q();
            }
        }
        return new C5784g(strMo6243f0, c5656bM20032f, c5656bM20032f2, c5666lM20025g, zMo6254q);
    }
}
