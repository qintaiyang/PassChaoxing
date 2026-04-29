package p610h0;

import android.graphics.Path;
import com.airbnb.lottie.C3677k;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.fanzhou.scholarship.p293ui.C26024o;
import java.io.IOException;
import java.util.Collections;
import p500d0.C32331c;
import p500d0.C32332d;
import p500d0.C32334f;
import p531e0.C32674e;
import p669j0.C34998a;
import p996uq.C40559g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33490p {

    /* renamed from: a */
    public static final JsonReader.C3693a f128223a = JsonReader.C3693a.m9545a("nm", C40559g.f147957g, C26024o.f99856g, "t", "s", "e", "r", "hd");

    /* renamed from: b */
    public static final JsonReader.C3693a f128224b = JsonReader.C3693a.m9545a("p", "k");

    /* renamed from: a */
    public static C32674e m135622a(JsonReader jsonReader, C3677k c3677k) throws IOException {
        C32332d c32332d = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strMo9531f0 = null;
        GradientType gradientType = null;
        C32331c c32331cM135586g = null;
        C32334f c32334fM135588i = null;
        C32334f c32334fM135588i2 = null;
        boolean zMo9542q = false;
        while (jsonReader.mo9540p()) {
            switch (jsonReader.mo9538n0(f128223a)) {
                case 0:
                    strMo9531f0 = jsonReader.mo9531f0();
                    break;
                case 1:
                    jsonReader.mo9533h();
                    int iMo9529D = -1;
                    while (jsonReader.mo9540p()) {
                        int iMo9538n0 = jsonReader.mo9538n0(f128224b);
                        if (iMo9538n0 == 0) {
                            iMo9529D = jsonReader.mo9529D();
                        } else if (iMo9538n0 != 1) {
                            jsonReader.mo9539o0();
                            jsonReader.mo9541p0();
                        } else {
                            c32331cM135586g = C33466d.m135586g(jsonReader, c3677k, iMo9529D);
                        }
                    }
                    jsonReader.mo9535j();
                    break;
                case 2:
                    c32332d = C33466d.m135587h(jsonReader, c3677k);
                    break;
                case 3:
                    gradientType = jsonReader.mo9529D() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                    break;
                case 4:
                    c32334fM135588i = C33466d.m135588i(jsonReader, c3677k);
                    break;
                case 5:
                    c32334fM135588i2 = C33466d.m135588i(jsonReader, c3677k);
                    break;
                case 6:
                    fillType = jsonReader.mo9529D() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case 7:
                    zMo9542q = jsonReader.mo9542q();
                    break;
                default:
                    jsonReader.mo9539o0();
                    jsonReader.mo9541p0();
                    break;
            }
        }
        if (c32332d == null) {
            c32332d = new C32332d(Collections.singletonList(new C34998a(100)));
        }
        return new C32674e(strMo9531f0, gradientType, fillType, c32331cM135586g, c32332d, c32334fM135588i, c32334fM135588i2, null, null, zMo9542q);
    }
}
