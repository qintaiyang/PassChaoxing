package p222h0;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import p024c0.C2636b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5962n {

    /* renamed from: a */
    public static final JsonReader.C3168a f18627a = JsonReader.C3168a.m6257a("fFamily", "fName", "fStyle", "ascent");

    /* renamed from: a */
    public static C2636b m20063a(JsonReader jsonReader) throws IOException {
        jsonReader.mo6245h();
        String strMo6243f0 = null;
        String strMo6243f02 = null;
        String strMo6243f03 = null;
        float fMo6256v = 0.0f;
        while (jsonReader.mo6252p()) {
            int iMo6250n0 = jsonReader.mo6250n0(f18627a);
            if (iMo6250n0 != 0) {
                if (iMo6250n0 != 1) {
                    if (iMo6250n0 != 2) {
                        if (iMo6250n0 != 3) {
                            jsonReader.mo6251o0();
                            jsonReader.mo6253p0();
                        } else {
                            fMo6256v = (float) jsonReader.mo6256v();
                        }
                    } else {
                        strMo6243f03 = jsonReader.mo6243f0();
                    }
                } else {
                    strMo6243f02 = jsonReader.mo6243f0();
                }
            } else {
                strMo6243f0 = jsonReader.mo6243f0();
            }
        }
        jsonReader.mo6247j();
        return new C2636b(strMo6243f0, strMo6243f02, strMo6243f03, fMo6256v);
    }
}
