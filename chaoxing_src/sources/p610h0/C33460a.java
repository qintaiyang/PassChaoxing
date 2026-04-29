package p610h0;

import android.graphics.PointF;
import com.airbnb.lottie.C3677k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import p500d0.C32330b;
import p500d0.C32333e;
import p500d0.C32337i;
import p500d0.InterfaceC32341m;
import p641i0.C33739j;
import p669j0.C34998a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33460a {

    /* renamed from: a */
    public static final JsonReader.C3693a f128179a = JsonReader.C3693a.m9545a("k", "x", "y");

    /* renamed from: a */
    public static C32333e m135565a(JsonReader jsonReader, C3677k c3677k) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.mo9536l0() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.mo9532g();
            while (jsonReader.mo9540p()) {
                arrayList.add(C33500z.m135652a(jsonReader, c3677k));
            }
            jsonReader.mo9534i();
            C33495u.m135641b(arrayList);
        } else {
            arrayList.add(new C34998a(C33493s.m135629e(jsonReader, C33739j.m136672e())));
        }
        return new C32333e(arrayList);
    }

    /* renamed from: b */
    public static InterfaceC32341m<PointF, PointF> m135566b(JsonReader jsonReader, C3677k c3677k) throws IOException {
        jsonReader.mo9533h();
        C32333e c32333eM135565a = null;
        C32330b c32330bM135584e = null;
        C32330b c32330bM135584e2 = null;
        boolean z11 = false;
        while (jsonReader.mo9536l0() != JsonReader.Token.END_OBJECT) {
            int iMo9538n0 = jsonReader.mo9538n0(f128179a);
            if (iMo9538n0 != 0) {
                if (iMo9538n0 != 1) {
                    if (iMo9538n0 != 2) {
                        jsonReader.mo9539o0();
                        jsonReader.mo9541p0();
                    } else if (jsonReader.mo9536l0() == JsonReader.Token.STRING) {
                        jsonReader.mo9541p0();
                        z11 = true;
                    } else {
                        c32330bM135584e2 = C33466d.m135584e(jsonReader, c3677k);
                    }
                } else if (jsonReader.mo9536l0() == JsonReader.Token.STRING) {
                    jsonReader.mo9541p0();
                    z11 = true;
                } else {
                    c32330bM135584e = C33466d.m135584e(jsonReader, c3677k);
                }
            } else {
                c32333eM135565a = m135565a(jsonReader, c3677k);
            }
        }
        jsonReader.mo9535j();
        if (z11) {
            c3677k.m9368a("Lottie doesn't support expressions.");
        }
        if (c32333eM135565a != null) {
            return c32333eM135565a;
        }
        return new C32337i(c32330bM135584e, c32330bM135584e2);
    }
}
