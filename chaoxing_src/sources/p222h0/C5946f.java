package p222h0;

import android.graphics.PointF;
import cn.bingoogolapple.swipebacklayout.C2706d;
import com.airbnb.lottie.C3152k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import p178d0.C5660f;
import p178d0.InterfaceC5667m;
import p190e0.C5779b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5946f {

    /* renamed from: a */
    public static final JsonReader.C3168a f18597a = JsonReader.C3168a.m6257a("nm", "p", "s", "hd", C2706d.f2295l);

    /* renamed from: a */
    public static C5779b m20042a(JsonReader jsonReader, C3152k c3152k, int i9) throws IOException {
        boolean z9 = i9 == 3;
        String strMo6243f0 = null;
        InterfaceC5667m<PointF, PointF> interfaceC5667mM20013b = null;
        C5660f c5660fM20035i = null;
        boolean zMo6254q = false;
        while (jsonReader.mo6252p()) {
            int iMo6250n0 = jsonReader.mo6250n0(f18597a);
            if (iMo6250n0 == 0) {
                strMo6243f0 = jsonReader.mo6243f0();
            } else if (iMo6250n0 == 1) {
                interfaceC5667mM20013b = C5936a.m20013b(jsonReader, c3152k);
            } else if (iMo6250n0 == 2) {
                c5660fM20035i = C5942d.m20035i(jsonReader, c3152k);
            } else if (iMo6250n0 == 3) {
                zMo6254q = jsonReader.mo6254q();
            } else if (iMo6250n0 != 4) {
                jsonReader.mo6251o0();
                jsonReader.mo6253p0();
            } else {
                z9 = jsonReader.mo6241D() == 3;
            }
        }
        return new C5779b(strMo6243f0, interfaceC5667mM20013b, c5660fM20035i, z9, zMo6254q);
    }
}
