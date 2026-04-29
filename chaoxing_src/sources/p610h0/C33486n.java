package p610h0;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import p054c0.C3041b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33486n {

    /* renamed from: a */
    public static final JsonReader.C3693a f128221a = JsonReader.C3693a.m9545a("fFamily", "fName", "fStyle", "ascent");

    /* renamed from: a */
    public static C3041b m135616a(JsonReader jsonReader) throws IOException {
        jsonReader.mo9533h();
        String strMo9531f0 = null;
        String strMo9531f02 = null;
        String strMo9531f03 = null;
        float fMo9544v = 0.0f;
        while (jsonReader.mo9540p()) {
            int iMo9538n0 = jsonReader.mo9538n0(f128221a);
            if (iMo9538n0 != 0) {
                if (iMo9538n0 != 1) {
                    if (iMo9538n0 != 2) {
                        if (iMo9538n0 != 3) {
                            jsonReader.mo9539o0();
                            jsonReader.mo9541p0();
                        } else {
                            fMo9544v = (float) jsonReader.mo9544v();
                        }
                    } else {
                        strMo9531f03 = jsonReader.mo9531f0();
                    }
                } else {
                    strMo9531f02 = jsonReader.mo9531f0();
                }
            } else {
                strMo9531f0 = jsonReader.mo9531f0();
            }
        }
        jsonReader.mo9535j();
        return new C3041b(strMo9531f0, strMo9531f02, strMo9531f03, fMo9544v);
    }
}
