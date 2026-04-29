package p610h0;

import android.graphics.Path;
import com.airbnb.lottie.C3677k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.fanzhou.scholarship.p293ui.C26024o;
import java.io.IOException;
import java.util.Collections;
import p500d0.C32329a;
import p500d0.C32332d;
import p531e0.C32679j;
import p669j0.C34998a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.i0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33477i0 {

    /* renamed from: a */
    public static final JsonReader.C3693a f128200a = JsonReader.C3693a.m9545a("nm", "c", C26024o.f99856g, "fillEnabled", "r", "hd");

    /* renamed from: a */
    public static C32679j m135602a(JsonReader jsonReader, C3677k c3677k) throws IOException {
        C32332d c32332d = null;
        String strMo9531f0 = null;
        C32329a c32329aM135582c = null;
        int iMo9529D = 1;
        boolean zMo9542q = false;
        boolean zMo9542q2 = false;
        while (jsonReader.mo9540p()) {
            int iMo9538n0 = jsonReader.mo9538n0(f128200a);
            if (iMo9538n0 == 0) {
                strMo9531f0 = jsonReader.mo9531f0();
            } else if (iMo9538n0 == 1) {
                c32329aM135582c = C33466d.m135582c(jsonReader, c3677k);
            } else if (iMo9538n0 == 2) {
                c32332d = C33466d.m135587h(jsonReader, c3677k);
            } else if (iMo9538n0 == 3) {
                zMo9542q = jsonReader.mo9542q();
            } else if (iMo9538n0 == 4) {
                iMo9529D = jsonReader.mo9529D();
            } else if (iMo9538n0 != 5) {
                jsonReader.mo9539o0();
                jsonReader.mo9541p0();
            } else {
                zMo9542q2 = jsonReader.mo9542q();
            }
        }
        if (c32332d == null) {
            c32332d = new C32332d(Collections.singletonList(new C34998a(100)));
        }
        return new C32679j(strMo9531f0, zMo9542q, iMo9529D == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, c32329aM135582c, c32332d, zMo9542q2);
    }
}
