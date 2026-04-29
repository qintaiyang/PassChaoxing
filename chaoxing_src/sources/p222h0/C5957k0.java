package p222h0;

import com.airbnb.lottie.C3152k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import p178d0.C5662h;
import p190e0.C5789l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.k0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5957k0 {

    /* renamed from: a */
    public static JsonReader.C3168a f18620a = JsonReader.C3168a.m6257a("nm", "ind", "ks", "hd");

    /* renamed from: a */
    public static C5789l m20058a(JsonReader jsonReader, C3152k c3152k) throws IOException {
        String strMo6243f0 = null;
        C5662h c5662hM20037k = null;
        int iMo6241D = 0;
        boolean zMo6254q = false;
        while (jsonReader.mo6252p()) {
            int iMo6250n0 = jsonReader.mo6250n0(f18620a);
            if (iMo6250n0 == 0) {
                strMo6243f0 = jsonReader.mo6243f0();
            } else if (iMo6250n0 == 1) {
                iMo6241D = jsonReader.mo6241D();
            } else if (iMo6250n0 == 2) {
                c5662hM20037k = C5942d.m20037k(jsonReader, c3152k);
            } else if (iMo6250n0 != 3) {
                jsonReader.mo6253p0();
            } else {
                zMo6254q = jsonReader.mo6254q();
            }
        }
        return new C5789l(strMo6243f0, iMo6241D, c5662hM20037k, zMo6254q);
    }
}
