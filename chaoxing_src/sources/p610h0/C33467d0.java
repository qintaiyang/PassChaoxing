package p610h0;

import android.graphics.PointF;
import com.airbnb.lottie.C3677k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import p500d0.C32330b;
import p500d0.C32334f;
import p500d0.InterfaceC32341m;
import p531e0.C32675f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33467d0 {

    /* renamed from: a */
    public static final JsonReader.C3693a f128187a = JsonReader.C3693a.m9545a("nm", "p", "s", "r", "hd");

    /* renamed from: a */
    public static C32675f m135591a(JsonReader jsonReader, C3677k c3677k) throws IOException {
        String strMo9531f0 = null;
        InterfaceC32341m<PointF, PointF> interfaceC32341mM135566b = null;
        C32334f c32334fM135588i = null;
        C32330b c32330bM135584e = null;
        boolean zMo9542q = false;
        while (jsonReader.mo9540p()) {
            int iMo9538n0 = jsonReader.mo9538n0(f128187a);
            if (iMo9538n0 == 0) {
                strMo9531f0 = jsonReader.mo9531f0();
            } else if (iMo9538n0 == 1) {
                interfaceC32341mM135566b = C33460a.m135566b(jsonReader, c3677k);
            } else if (iMo9538n0 == 2) {
                c32334fM135588i = C33466d.m135588i(jsonReader, c3677k);
            } else if (iMo9538n0 == 3) {
                c32330bM135584e = C33466d.m135584e(jsonReader, c3677k);
            } else if (iMo9538n0 != 4) {
                jsonReader.mo9541p0();
            } else {
                zMo9542q = jsonReader.mo9542q();
            }
        }
        return new C32675f(strMo9531f0, interfaceC32341mM135566b, c32334fM135588i, c32330bM135584e, zMo9542q);
    }
}
