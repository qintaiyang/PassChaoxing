package p610h0;

import androidx.annotation.Nullable;
import com.airbnb.lottie.C3677k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import p500d0.C32330b;
import p531e0.C32677h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33471f0 {

    /* renamed from: a */
    public static final JsonReader.C3693a f128192a = JsonReader.C3693a.m9545a("nm", "r", "hd");

    @Nullable
    /* renamed from: a */
    public static C32677h m135596a(JsonReader jsonReader, C3677k c3677k) throws IOException {
        boolean zMo9542q = false;
        String strMo9531f0 = null;
        C32330b c32330bM135585f = null;
        while (jsonReader.mo9540p()) {
            int iMo9538n0 = jsonReader.mo9538n0(f128192a);
            if (iMo9538n0 == 0) {
                strMo9531f0 = jsonReader.mo9531f0();
            } else if (iMo9538n0 == 1) {
                c32330bM135585f = C33466d.m135585f(jsonReader, c3677k, true);
            } else if (iMo9538n0 != 2) {
                jsonReader.mo9541p0();
            } else {
                zMo9542q = jsonReader.mo9542q();
            }
        }
        if (zMo9542q) {
            return null;
        }
        return new C32677h(strMo9531f0, c32330bM135585f);
    }
}
