package p222h0;

import anet.channel.strategy.dispatch.DispatchConstants;
import cn.bingoogolapple.swipebacklayout.C2706d;
import com.airbnb.lottie.C3152k;
import com.airbnb.lottie.model.content.C3159a;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.parser.moshi.JsonReader;
import j0.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import p178d0.C5656b;
import p178d0.C5657c;
import p178d0.C5658d;
import p178d0.C5660f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5967q {

    /* renamed from: a */
    public static final JsonReader.C3168a f18631a = JsonReader.C3168a.m6257a("nm", "g", "o", DispatchConstants.TIMESTAMP, "s", "e", "w", "lc", "lj", "ml", "hd", C2706d.f2295l);

    /* renamed from: b */
    public static final JsonReader.C3168a f18632b = JsonReader.C3168a.m6257a("p", "k");

    /* renamed from: c */
    public static final JsonReader.C3168a f18633c = JsonReader.C3168a.m6257a("n", DispatchConstants.VERSION);

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0026. Please report as an issue. */
    /* renamed from: a */
    public static C3159a m20070a(JsonReader jsonReader, C3152k c3152k) throws IOException {
        C5658d c5658d;
        ArrayList arrayList = new ArrayList();
        GradientType gradientType = null;
        C5658d c5658dM20034h = null;
        String strMo6243f0 = null;
        C5657c c5657cM20033g = null;
        C5660f c5660fM20035i = null;
        C5660f c5660fM20035i2 = null;
        C5656b c5656bM20031e = null;
        ShapeStroke.LineCapType lineCapType = null;
        ShapeStroke.LineJoinType lineJoinType = null;
        C5656b c5656b = null;
        float fMo6256v = 0.0f;
        boolean zMo6254q = false;
        while (jsonReader.mo6252p()) {
            GradientType gradientType2 = gradientType;
            switch (jsonReader.mo6250n0(f18631a)) {
                case 0:
                    strMo6243f0 = jsonReader.mo6243f0();
                    gradientType = gradientType2;
                    break;
                case 1:
                    c5658d = c5658dM20034h;
                    jsonReader.mo6245h();
                    int iMo6241D = -1;
                    while (jsonReader.mo6252p()) {
                        int iMo6250n0 = jsonReader.mo6250n0(f18632b);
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
                    gradientType = gradientType2;
                    c5658dM20034h = c5658d;
                    break;
                case 2:
                    c5658dM20034h = C5942d.m20034h(jsonReader, c3152k);
                    gradientType = gradientType2;
                    break;
                case 3:
                    c5658d = c5658dM20034h;
                    gradientType = jsonReader.mo6241D() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                    c5658dM20034h = c5658d;
                    break;
                case 4:
                    c5660fM20035i = C5942d.m20035i(jsonReader, c3152k);
                    gradientType = gradientType2;
                    break;
                case 5:
                    c5660fM20035i2 = C5942d.m20035i(jsonReader, c3152k);
                    gradientType = gradientType2;
                    break;
                case 6:
                    c5656bM20031e = C5942d.m20031e(jsonReader, c3152k);
                    gradientType = gradientType2;
                    break;
                case 7:
                    c5658d = c5658dM20034h;
                    lineCapType = ShapeStroke.LineCapType.values()[jsonReader.mo6241D() - 1];
                    gradientType = gradientType2;
                    c5658dM20034h = c5658d;
                    break;
                case 8:
                    c5658d = c5658dM20034h;
                    lineJoinType = ShapeStroke.LineJoinType.values()[jsonReader.mo6241D() - 1];
                    gradientType = gradientType2;
                    c5658dM20034h = c5658d;
                    break;
                case 9:
                    c5658d = c5658dM20034h;
                    fMo6256v = (float) jsonReader.mo6256v();
                    gradientType = gradientType2;
                    c5658dM20034h = c5658d;
                    break;
                case 10:
                    zMo6254q = jsonReader.mo6254q();
                    gradientType = gradientType2;
                    break;
                case 11:
                    jsonReader.mo6244g();
                    while (jsonReader.mo6252p()) {
                        jsonReader.mo6245h();
                        String strMo6243f02 = null;
                        C5656b c5656bM20031e2 = null;
                        while (jsonReader.mo6252p()) {
                            int iMo6250n02 = jsonReader.mo6250n0(f18633c);
                            if (iMo6250n02 != 0) {
                                C5658d c5658d2 = c5658dM20034h;
                                if (iMo6250n02 != 1) {
                                    jsonReader.mo6251o0();
                                    jsonReader.mo6253p0();
                                } else {
                                    c5656bM20031e2 = C5942d.m20031e(jsonReader, c3152k);
                                }
                                c5658dM20034h = c5658d2;
                            } else {
                                strMo6243f02 = jsonReader.mo6243f0();
                            }
                        }
                        C5658d c5658d3 = c5658dM20034h;
                        jsonReader.mo6247j();
                        if (strMo6243f02.equals("o")) {
                            c5656b = c5656bM20031e2;
                        } else {
                            if (strMo6243f02.equals(C2706d.f2295l) || strMo6243f02.equals("g")) {
                                c3152k.m6103y(true);
                                arrayList.add(c5656bM20031e2);
                            }
                            c5658dM20034h = c5658d3;
                        }
                        c5658dM20034h = c5658d3;
                    }
                    c5658d = c5658dM20034h;
                    jsonReader.mo6246i();
                    if (arrayList.size() == 1) {
                        arrayList.add((C5656b) arrayList.get(0));
                    }
                    gradientType = gradientType2;
                    c5658dM20034h = c5658d;
                    break;
                default:
                    jsonReader.mo6251o0();
                    jsonReader.mo6253p0();
                    gradientType = gradientType2;
                    break;
            }
        }
        C5658d c5658d4 = c5658dM20034h;
        return new C3159a(strMo6243f0, gradientType, c5657cM20033g, c5658d4 == null ? new C5658d(Collections.singletonList(new a(100))) : c5658d4, c5660fM20035i, c5660fM20035i2, c5656bM20031e, lineCapType, lineJoinType, fMo6256v, arrayList, c5656b, zMo6254q);
    }
}
