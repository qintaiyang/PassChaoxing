package p222h0;

import androidx.annotation.Nullable;
import com.airbnb.lottie.C3152k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import p178d0.C5656b;
import p190e0.C5785h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5947f0 {

    /* renamed from: a */
    public static final JsonReader.C3168a f18598a = JsonReader.C3168a.m6257a("nm", "r", "hd");

    @Nullable
    /* renamed from: a */
    public static C5785h m20043a(JsonReader jsonReader, C3152k c3152k) throws IOException {
        boolean zMo6254q = false;
        String strMo6243f0 = null;
        C5656b c5656bM20032f = null;
        while (jsonReader.mo6252p()) {
            int iMo6250n0 = jsonReader.mo6250n0(f18598a);
            if (iMo6250n0 == 0) {
                strMo6243f0 = jsonReader.mo6243f0();
            } else if (iMo6250n0 == 1) {
                c5656bM20032f = C5942d.m20032f(jsonReader, c3152k, true);
            } else if (iMo6250n0 != 2) {
                jsonReader.mo6253p0();
            } else {
                zMo6254q = jsonReader.mo6254q();
            }
        }
        if (zMo6254q) {
            return null;
        }
        return new C5785h(strMo6243f0, c5656bM20032f);
    }
}
