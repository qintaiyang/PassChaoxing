package p610h0;

import com.airbnb.lottie.C3677k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.fanzhou.scholarship.p293ui.C26024o;
import java.io.IOException;
import p500d0.C32330b;
import p500d0.C32340l;
import p531e0.C32676g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.e0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33469e0 {

    /* renamed from: a */
    public static final JsonReader.C3693a f128190a = JsonReader.C3693a.m9545a("nm", "c", C26024o.f99856g, "tr", "hd");

    /* renamed from: a */
    public static C32676g m135594a(JsonReader jsonReader, C3677k c3677k) throws IOException {
        String strMo9531f0 = null;
        C32330b c32330bM135585f = null;
        C32330b c32330bM135585f2 = null;
        C32340l c32340lM135578g = null;
        boolean zMo9542q = false;
        while (jsonReader.mo9540p()) {
            int iMo9538n0 = jsonReader.mo9538n0(f128190a);
            if (iMo9538n0 == 0) {
                strMo9531f0 = jsonReader.mo9531f0();
            } else if (iMo9538n0 == 1) {
                c32330bM135585f = C33466d.m135585f(jsonReader, c3677k, false);
            } else if (iMo9538n0 == 2) {
                c32330bM135585f2 = C33466d.m135585f(jsonReader, c3677k, false);
            } else if (iMo9538n0 == 3) {
                c32340lM135578g = C33464c.m135578g(jsonReader, c3677k);
            } else if (iMo9538n0 != 4) {
                jsonReader.mo9541p0();
            } else {
                zMo9542q = jsonReader.mo9542q();
            }
        }
        return new C32676g(strMo9531f0, c32330bM135585f, c32330bM135585f2, c32340lM135578g, zMo9542q);
    }
}
