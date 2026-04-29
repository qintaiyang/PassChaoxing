package p222h0;

import android.graphics.Path;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.airbnb.lottie.C3152k;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.parser.moshi.JsonReader;
import j0.a;
import java.io.IOException;
import java.util.Collections;
import p178d0.C5657c;
import p178d0.C5658d;
import p178d0.C5660f;
import p190e0.C5782e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5966p {

    /* renamed from: a */
    public static final JsonReader.C3168a f18629a = JsonReader.C3168a.m6257a("nm", "g", "o", DispatchConstants.TIMESTAMP, "s", "e", "r", "hd");

    /* renamed from: b */
    public static final JsonReader.C3168a f18630b = JsonReader.C3168a.m6257a("p", "k");

    /* renamed from: a */
    public static C5782e m20069a(JsonReader jsonReader, C3152k c3152k) throws IOException {
        C5658d c5658d = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strMo6243f0 = null;
        GradientType gradientType = null;
        C5657c c5657cM20033g = null;
        C5660f c5660fM20035i = null;
        C5660f c5660fM20035i2 = null;
        boolean zMo6254q = false;
        while (jsonReader.mo6252p()) {
            switch (jsonReader.mo6250n0(f18629a)) {
                case 0:
                    strMo6243f0 = jsonReader.mo6243f0();
                    break;
                case 1:
                    jsonReader.mo6245h();
                    int iMo6241D = -1;
                    while (jsonReader.mo6252p()) {
                        int iMo6250n0 = jsonReader.mo6250n0(f18630b);
                        if (iMo6250n0 == 0) {
                            iMo6241D = jsonReader.mo6241D();
                        } else if (iMo6250n0 != 1) {
                            jsonReader.mo6251o0();
                            jsonReader.mo6253p0();
                        } else {
                            c5657cM20033g = C5942d.m20033g(jsonReader, c3152k, iMo6241D);
                        }
                    }
                    jsonReader.mo6247j();
                    break;
                case 2:
                    c5658d = C5942d.m20034h(jsonReader, c3152k);
                    break;
                case 3:
                    gradientType = jsonReader.mo6241D() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                    break;
                case 4:
                    c5660fM20035i = C5942d.m20035i(jsonReader, c3152k);
                    break;
                case 5:
                    c5660fM20035i2 = C5942d.m20035i(jsonReader, c3152k);
                    break;
                case 6:
                    fillType = jsonReader.mo6241D() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case 7:
                    zMo6254q = jsonReader.mo6254q();
                    break;
                default:
                    jsonReader.mo6251o0();
                    jsonReader.mo6253p0();
                    break;
            }
        }
        if (c5658d == null) {
            c5658d = new C5658d(Collections.singletonList(new a(100)));
        }
        return new C5782e(strMo6243f0, gradientType, fillType, c5657cM20033g, c5658d, c5660fM20035i, c5660fM20035i2, null, null, zMo6254q);
    }
}
