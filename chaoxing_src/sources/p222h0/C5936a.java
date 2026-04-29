package p222h0;

import android.graphics.PointF;
import com.airbnb.lottie.C3152k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import j0.a;
import java.io.IOException;
import java.util.ArrayList;
import p178d0.C5656b;
import p178d0.C5659e;
import p178d0.C5663i;
import p178d0.InterfaceC5667m;
import p232i0.C6006j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5936a {

    /* renamed from: a */
    public static final JsonReader.C3168a f18585a = JsonReader.C3168a.m6257a("k", "x", "y");

    /* renamed from: a */
    public static C5659e m20012a(JsonReader jsonReader, C3152k c3152k) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (jsonReader.mo6248l0() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.mo6244g();
            while (jsonReader.mo6252p()) {
                arrayList.add(C5976z.m20099a(jsonReader, c3152k));
            }
            jsonReader.mo6246i();
            C5971u.m20088b(arrayList);
        } else {
            arrayList.add(new a(C5969s.m20076e(jsonReader, C6006j.m20243e())));
        }
        return new C5659e(arrayList);
    }

    /* renamed from: b */
    public static InterfaceC5667m<PointF, PointF> m20013b(JsonReader jsonReader, C3152k c3152k) throws IOException {
        jsonReader.mo6245h();
        C5659e c5659eM20012a = null;
        C5656b c5656bM20031e = null;
        C5656b c5656bM20031e2 = null;
        boolean z9 = false;
        while (jsonReader.mo6248l0() != JsonReader.Token.END_OBJECT) {
            int iMo6250n0 = jsonReader.mo6250n0(f18585a);
            if (iMo6250n0 != 0) {
                if (iMo6250n0 != 1) {
                    if (iMo6250n0 != 2) {
                        jsonReader.mo6251o0();
                        jsonReader.mo6253p0();
                    } else if (jsonReader.mo6248l0() == JsonReader.Token.STRING) {
                        jsonReader.mo6253p0();
                        z9 = true;
                    } else {
                        c5656bM20031e2 = C5942d.m20031e(jsonReader, c3152k);
                    }
                } else if (jsonReader.mo6248l0() == JsonReader.Token.STRING) {
                    jsonReader.mo6253p0();
                    z9 = true;
                } else {
                    c5656bM20031e = C5942d.m20031e(jsonReader, c3152k);
                }
            } else {
                c5659eM20012a = m20012a(jsonReader, c3152k);
            }
        }
        jsonReader.mo6247j();
        if (z9) {
            c3152k.m6079a("Lottie doesn't support expressions.");
        }
        if (c5659eM20012a != null) {
            return c5659eM20012a;
        }
        return new C5663i(c5656bM20031e, c5656bM20031e2);
    }
}
