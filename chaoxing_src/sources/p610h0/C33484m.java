package p610h0;

import com.airbnb.lottie.C3677k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.fanzhou.document.SpeechInfo;
import java.io.IOException;
import java.util.ArrayList;
import p054c0.C3042c;
import p531e0.C32680k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33484m {

    /* renamed from: a */
    public static final JsonReader.C3693a f128218a = JsonReader.C3693a.m9545a("ch", "size", SpeechInfo.WORD, "style", "fFamily", "data");

    /* renamed from: b */
    public static final JsonReader.C3693a f128219b = JsonReader.C3693a.m9545a("shapes");

    /* renamed from: a */
    public static C3042c m135614a(JsonReader jsonReader, C3677k c3677k) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.mo9533h();
        double dMo9544v = 0.0d;
        String strMo9531f0 = null;
        String strMo9531f02 = null;
        double dMo9544v2 = 0.0d;
        char cCharAt = 0;
        while (jsonReader.mo9540p()) {
            int iMo9538n0 = jsonReader.mo9538n0(f128218a);
            if (iMo9538n0 == 0) {
                cCharAt = jsonReader.mo9531f0().charAt(0);
            } else if (iMo9538n0 == 1) {
                dMo9544v2 = jsonReader.mo9544v();
            } else if (iMo9538n0 == 2) {
                dMo9544v = jsonReader.mo9544v();
            } else if (iMo9538n0 == 3) {
                strMo9531f0 = jsonReader.mo9531f0();
            } else if (iMo9538n0 == 4) {
                strMo9531f02 = jsonReader.mo9531f0();
            } else if (iMo9538n0 != 5) {
                jsonReader.mo9539o0();
                jsonReader.mo9541p0();
            } else {
                jsonReader.mo9533h();
                while (jsonReader.mo9540p()) {
                    if (jsonReader.mo9538n0(f128219b) != 0) {
                        jsonReader.mo9539o0();
                        jsonReader.mo9541p0();
                    } else {
                        jsonReader.mo9532g();
                        while (jsonReader.mo9540p()) {
                            arrayList.add((C32680k) C33474h.m135599a(jsonReader, c3677k));
                        }
                        jsonReader.mo9534i();
                    }
                }
                jsonReader.mo9535j();
            }
        }
        jsonReader.mo9535j();
        return new C3042c(arrayList, cCharAt, dMo9544v2, dMo9544v, strMo9531f0, strMo9531f02);
    }
}
