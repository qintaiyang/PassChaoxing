package p610h0;

import androidx.annotation.Nullable;
import com.airbnb.lottie.C3677k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import p531e0.C32670a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33468e {

    /* renamed from: a */
    public static final JsonReader.C3693a f128188a = JsonReader.C3693a.m9545a("ef");

    /* renamed from: b */
    public static final JsonReader.C3693a f128189b = JsonReader.C3693a.m9545a("ty", "v");

    @Nullable
    /* renamed from: b */
    public static C32670a m135593b(JsonReader jsonReader, C3677k c3677k) throws IOException {
        C32670a c32670a = null;
        while (jsonReader.mo9540p()) {
            if (jsonReader.mo9538n0(f128188a) != 0) {
                jsonReader.mo9539o0();
                jsonReader.mo9541p0();
            } else {
                jsonReader.mo9532g();
                while (jsonReader.mo9540p()) {
                    C32670a c32670aM135592a = m135592a(jsonReader, c3677k);
                    if (c32670aM135592a != null) {
                        c32670a = c32670aM135592a;
                    }
                }
                jsonReader.mo9534i();
            }
        }
        return c32670a;
    }

    @Nullable
    /* renamed from: a */
    public static C32670a m135592a(JsonReader jsonReader, C3677k c3677k) throws IOException {
        jsonReader.mo9533h();
        C32670a c32670a = null;
        while (true) {
            boolean z11 = false;
            while (jsonReader.mo9540p()) {
                int iMo9538n0 = jsonReader.mo9538n0(f128189b);
                if (iMo9538n0 != 0) {
                    if (iMo9538n0 != 1) {
                        jsonReader.mo9539o0();
                        jsonReader.mo9541p0();
                    } else if (z11) {
                        c32670a = new C32670a(C33466d.m135584e(jsonReader, c3677k));
                    } else {
                        jsonReader.mo9541p0();
                    }
                } else if (jsonReader.mo9529D() == 0) {
                    z11 = true;
                }
            }
            jsonReader.mo9535j();
            return c32670a;
        }
    }
}
