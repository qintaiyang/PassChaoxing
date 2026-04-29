package p610h0;

import android.graphics.PointF;
import com.airbnb.lottie.C3677k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import p500d0.C32334f;
import p500d0.InterfaceC32341m;
import p531e0.C32671b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33470f {

    /* renamed from: a */
    public static final JsonReader.C3693a f128191a = JsonReader.C3693a.m9545a("nm", "p", "s", "hd", "d");

    /* renamed from: a */
    public static C32671b m135595a(JsonReader jsonReader, C3677k c3677k, int i11) throws IOException {
        boolean z11 = i11 == 3;
        String strMo9531f0 = null;
        InterfaceC32341m<PointF, PointF> interfaceC32341mM135566b = null;
        C32334f c32334fM135588i = null;
        boolean zMo9542q = false;
        while (jsonReader.mo9540p()) {
            int iMo9538n0 = jsonReader.mo9538n0(f128191a);
            if (iMo9538n0 == 0) {
                strMo9531f0 = jsonReader.mo9531f0();
            } else if (iMo9538n0 == 1) {
                interfaceC32341mM135566b = C33460a.m135566b(jsonReader, c3677k);
            } else if (iMo9538n0 == 2) {
                c32334fM135588i = C33466d.m135588i(jsonReader, c3677k);
            } else if (iMo9538n0 == 3) {
                zMo9542q = jsonReader.mo9542q();
            } else if (iMo9538n0 != 4) {
                jsonReader.mo9539o0();
                jsonReader.mo9541p0();
            } else {
                z11 = jsonReader.mo9529D() == 3;
            }
        }
        return new C32671b(strMo9531f0, interfaceC32341mM135566b, c32334fM135588i, z11, zMo9542q);
    }
}
