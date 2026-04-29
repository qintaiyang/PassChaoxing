package p610h0;

import com.airbnb.lottie.C3677k;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.fanzhou.scholarship.p293ui.C26024o;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import java.io.IOException;
import p500d0.C32330b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.m0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33485m0 {

    /* renamed from: a */
    public static final JsonReader.C3693a f128220a = JsonReader.C3693a.m9545a("s", "e", C26024o.f99856g, "nm", NBSSpanMetricUnit.Minute, "hd");

    /* renamed from: a */
    public static ShapeTrimPath m135615a(JsonReader jsonReader, C3677k c3677k) throws IOException {
        String strMo9531f0 = null;
        ShapeTrimPath.Type typeForId = null;
        C32330b c32330bM135585f = null;
        C32330b c32330bM135585f2 = null;
        C32330b c32330bM135585f3 = null;
        boolean zMo9542q = false;
        while (jsonReader.mo9540p()) {
            int iMo9538n0 = jsonReader.mo9538n0(f128220a);
            if (iMo9538n0 == 0) {
                c32330bM135585f = C33466d.m135585f(jsonReader, c3677k, false);
            } else if (iMo9538n0 == 1) {
                c32330bM135585f2 = C33466d.m135585f(jsonReader, c3677k, false);
            } else if (iMo9538n0 == 2) {
                c32330bM135585f3 = C33466d.m135585f(jsonReader, c3677k, false);
            } else if (iMo9538n0 == 3) {
                strMo9531f0 = jsonReader.mo9531f0();
            } else if (iMo9538n0 == 4) {
                typeForId = ShapeTrimPath.Type.forId(jsonReader.mo9529D());
            } else if (iMo9538n0 != 5) {
                jsonReader.mo9541p0();
            } else {
                zMo9542q = jsonReader.mo9542q();
            }
        }
        return new ShapeTrimPath(strMo9531f0, typeForId, c32330bM135585f, c32330bM135585f2, c32330bM135585f3, zMo9542q);
    }
}
