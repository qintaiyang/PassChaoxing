package p610h0;

import com.airbnb.lottie.C3677k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import p500d0.C32336h;
import p531e0.C32681l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.k0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33481k0 {

    /* renamed from: a */
    public static JsonReader.C3693a f128214a = JsonReader.C3693a.m9545a("nm", "ind", "ks", "hd");

    /* renamed from: a */
    public static C32681l m135611a(JsonReader jsonReader, C3677k c3677k) throws IOException {
        String strMo9531f0 = null;
        C32336h c32336hM135590k = null;
        int iMo9529D = 0;
        boolean zMo9542q = false;
        while (jsonReader.mo9540p()) {
            int iMo9538n0 = jsonReader.mo9538n0(f128214a);
            if (iMo9538n0 == 0) {
                strMo9531f0 = jsonReader.mo9531f0();
            } else if (iMo9538n0 == 1) {
                iMo9529D = jsonReader.mo9529D();
            } else if (iMo9538n0 == 2) {
                c32336hM135590k = C33466d.m135590k(jsonReader, c3677k);
            } else if (iMo9538n0 != 3) {
                jsonReader.mo9541p0();
            } else {
                zMo9542q = jsonReader.mo9542q();
            }
        }
        return new C32681l(strMo9531f0, iMo9529D, c32336hM135590k, zMo9542q);
    }
}
