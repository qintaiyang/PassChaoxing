package p222h0;

import android.graphics.Path;
import com.airbnb.lottie.C3152k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import j0.a;
import java.io.IOException;
import java.util.Collections;
import p178d0.C5655a;
import p178d0.C5658d;
import p190e0.C5787j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.i0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5953i0 {

    /* renamed from: a */
    public static final JsonReader.C3168a f18606a = JsonReader.C3168a.m6257a("nm", "c", "o", "fillEnabled", "r", "hd");

    /* renamed from: a */
    public static C5787j m20049a(JsonReader jsonReader, C3152k c3152k) throws IOException {
        C5658d c5658d = null;
        String strMo6243f0 = null;
        C5655a c5655aM20029c = null;
        int iMo6241D = 1;
        boolean zMo6254q = false;
        boolean zMo6254q2 = false;
        while (jsonReader.mo6252p()) {
            int iMo6250n0 = jsonReader.mo6250n0(f18606a);
            if (iMo6250n0 == 0) {
                strMo6243f0 = jsonReader.mo6243f0();
            } else if (iMo6250n0 == 1) {
                c5655aM20029c = C5942d.m20029c(jsonReader, c3152k);
            } else if (iMo6250n0 == 2) {
                c5658d = C5942d.m20034h(jsonReader, c3152k);
            } else if (iMo6250n0 == 3) {
                zMo6254q = jsonReader.mo6254q();
            } else if (iMo6250n0 == 4) {
                iMo6241D = jsonReader.mo6241D();
            } else if (iMo6250n0 != 5) {
                jsonReader.mo6251o0();
                jsonReader.mo6253p0();
            } else {
                zMo6254q2 = jsonReader.mo6254q();
            }
        }
        if (c5658d == null) {
            c5658d = new C5658d(Collections.singletonList(new a(100)));
        }
        return new C5787j(strMo6243f0, zMo6254q, iMo6241D == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, c5655aM20029c, c5658d, zMo6254q2);
    }
}
