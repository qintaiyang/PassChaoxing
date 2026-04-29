package p222h0;

import android.graphics.PointF;
import cn.bingoogolapple.swipebacklayout.C2706d;
import com.airbnb.lottie.C3152k;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import p178d0.C5656b;
import p178d0.InterfaceC5667m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5941c0 {

    /* renamed from: a */
    public static final JsonReader.C3168a f18592a = JsonReader.C3168a.m6257a("nm", "sy", "pt", "p", "r", "or", "os", "ir", "is", "hd", C2706d.f2295l);

    /* renamed from: a */
    public static PolystarShape m20026a(JsonReader jsonReader, C3152k c3152k, int i9) throws IOException {
        boolean z9 = i9 == 3;
        String strMo6243f0 = null;
        PolystarShape.Type typeForValue = null;
        C5656b c5656bM20032f = null;
        InterfaceC5667m<PointF, PointF> interfaceC5667mM20013b = null;
        C5656b c5656bM20032f2 = null;
        C5656b c5656bM20031e = null;
        C5656b c5656bM20031e2 = null;
        C5656b c5656bM20032f3 = null;
        C5656b c5656bM20032f4 = null;
        boolean zMo6254q = false;
        while (jsonReader.mo6252p()) {
            switch (jsonReader.mo6250n0(f18592a)) {
                case 0:
                    strMo6243f0 = jsonReader.mo6243f0();
                    break;
                case 1:
                    typeForValue = PolystarShape.Type.forValue(jsonReader.mo6241D());
                    break;
                case 2:
                    c5656bM20032f = C5942d.m20032f(jsonReader, c3152k, false);
                    break;
                case 3:
                    interfaceC5667mM20013b = C5936a.m20013b(jsonReader, c3152k);
                    break;
                case 4:
                    c5656bM20032f2 = C5942d.m20032f(jsonReader, c3152k, false);
                    break;
                case 5:
                    c5656bM20031e2 = C5942d.m20031e(jsonReader, c3152k);
                    break;
                case 6:
                    c5656bM20032f4 = C5942d.m20032f(jsonReader, c3152k, false);
                    break;
                case 7:
                    c5656bM20031e = C5942d.m20031e(jsonReader, c3152k);
                    break;
                case 8:
                    c5656bM20032f3 = C5942d.m20032f(jsonReader, c3152k, false);
                    break;
                case 9:
                    zMo6254q = jsonReader.mo6254q();
                    break;
                case 10:
                    if (jsonReader.mo6241D() != 3) {
                        z9 = false;
                        break;
                    } else {
                        z9 = true;
                        break;
                    }
                default:
                    jsonReader.mo6251o0();
                    jsonReader.mo6253p0();
                    break;
            }
        }
        return new PolystarShape(strMo6243f0, typeForValue, c5656bM20032f, interfaceC5667mM20013b, c5656bM20032f2, c5656bM20031e, c5656bM20031e2, c5656bM20032f3, c5656bM20032f4, zMo6254q, z9);
    }
}
