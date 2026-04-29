package p610h0;

import com.airbnb.lottie.C3677k;
import com.airbnb.lottie.model.content.C3684a;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.chaoxing.mobile.login.C16774n;
import com.fanzhou.document.SpeechInfo;
import com.fanzhou.scholarship.p293ui.C26024o;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import p500d0.C32330b;
import p500d0.C32331c;
import p500d0.C32332d;
import p500d0.C32334f;
import p669j0.C34998a;
import p996uq.C40559g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33491q {

    /* renamed from: a */
    public static final JsonReader.C3693a f128225a = JsonReader.C3693a.m9545a("nm", C40559g.f147957g, C26024o.f99856g, "t", "s", "e", SpeechInfo.WORD, "lc", "lj", "ml", "hd", "d");

    /* renamed from: b */
    public static final JsonReader.C3693a f128226b = JsonReader.C3693a.m9545a("p", "k");

    /* renamed from: c */
    public static final JsonReader.C3693a f128227c = JsonReader.C3693a.m9545a(C16774n.f59671j, "v");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0026. Please report as an issue. */
    /* renamed from: a */
    public static C3684a m135623a(JsonReader jsonReader, C3677k c3677k) throws IOException {
        C32332d c32332d;
        ArrayList arrayList = new ArrayList();
        GradientType gradientType = null;
        C32332d c32332dM135587h = null;
        String strMo9531f0 = null;
        C32331c c32331cM135586g = null;
        C32334f c32334fM135588i = null;
        C32334f c32334fM135588i2 = null;
        C32330b c32330bM135584e = null;
        ShapeStroke.LineCapType lineCapType = null;
        ShapeStroke.LineJoinType lineJoinType = null;
        C32330b c32330b = null;
        float fMo9544v = 0.0f;
        boolean zMo9542q = false;
        while (jsonReader.mo9540p()) {
            GradientType gradientType2 = gradientType;
            switch (jsonReader.mo9538n0(f128225a)) {
                case 0:
                    strMo9531f0 = jsonReader.mo9531f0();
                    gradientType = gradientType2;
                    break;
                case 1:
                    c32332d = c32332dM135587h;
                    jsonReader.mo9533h();
                    int iMo9529D = -1;
                    while (jsonReader.mo9540p()) {
                        int iMo9538n0 = jsonReader.mo9538n0(f128226b);
                        if (iMo9538n0 == 0) {
                            iMo9529D = jsonReader.mo9529D();
                        } else if (iMo9538n0 != 1) {
                            jsonReader.mo9539o0();
                            jsonReader.mo9541p0();
                        } else {
                            c32331cM135586g = C33466d.m135586g(jsonReader, c3677k, iMo9529D);
                        }
                    }
                    jsonReader.mo9535j();
                    gradientType = gradientType2;
                    c32332dM135587h = c32332d;
                    break;
                case 2:
                    c32332dM135587h = C33466d.m135587h(jsonReader, c3677k);
                    gradientType = gradientType2;
                    break;
                case 3:
                    c32332d = c32332dM135587h;
                    gradientType = jsonReader.mo9529D() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                    c32332dM135587h = c32332d;
                    break;
                case 4:
                    c32334fM135588i = C33466d.m135588i(jsonReader, c3677k);
                    gradientType = gradientType2;
                    break;
                case 5:
                    c32334fM135588i2 = C33466d.m135588i(jsonReader, c3677k);
                    gradientType = gradientType2;
                    break;
                case 6:
                    c32330bM135584e = C33466d.m135584e(jsonReader, c3677k);
                    gradientType = gradientType2;
                    break;
                case 7:
                    c32332d = c32332dM135587h;
                    lineCapType = ShapeStroke.LineCapType.values()[jsonReader.mo9529D() - 1];
                    gradientType = gradientType2;
                    c32332dM135587h = c32332d;
                    break;
                case 8:
                    c32332d = c32332dM135587h;
                    lineJoinType = ShapeStroke.LineJoinType.values()[jsonReader.mo9529D() - 1];
                    gradientType = gradientType2;
                    c32332dM135587h = c32332d;
                    break;
                case 9:
                    c32332d = c32332dM135587h;
                    fMo9544v = (float) jsonReader.mo9544v();
                    gradientType = gradientType2;
                    c32332dM135587h = c32332d;
                    break;
                case 10:
                    zMo9542q = jsonReader.mo9542q();
                    gradientType = gradientType2;
                    break;
                case 11:
                    jsonReader.mo9532g();
                    while (jsonReader.mo9540p()) {
                        jsonReader.mo9533h();
                        String strMo9531f02 = null;
                        C32330b c32330bM135584e2 = null;
                        while (jsonReader.mo9540p()) {
                            int iMo9538n02 = jsonReader.mo9538n0(f128227c);
                            if (iMo9538n02 != 0) {
                                C32332d c32332d2 = c32332dM135587h;
                                if (iMo9538n02 != 1) {
                                    jsonReader.mo9539o0();
                                    jsonReader.mo9541p0();
                                } else {
                                    c32330bM135584e2 = C33466d.m135584e(jsonReader, c3677k);
                                }
                                c32332dM135587h = c32332d2;
                            } else {
                                strMo9531f02 = jsonReader.mo9531f0();
                            }
                        }
                        C32332d c32332d3 = c32332dM135587h;
                        jsonReader.mo9535j();
                        if (strMo9531f02.equals(C26024o.f99856g)) {
                            c32330b = c32330bM135584e2;
                        } else {
                            if (strMo9531f02.equals("d") || strMo9531f02.equals(C40559g.f147957g)) {
                                c3677k.m9392y(true);
                                arrayList.add(c32330bM135584e2);
                            }
                            c32332dM135587h = c32332d3;
                        }
                        c32332dM135587h = c32332d3;
                    }
                    c32332d = c32332dM135587h;
                    jsonReader.mo9534i();
                    if (arrayList.size() == 1) {
                        arrayList.add((C32330b) arrayList.get(0));
                    }
                    gradientType = gradientType2;
                    c32332dM135587h = c32332d;
                    break;
                default:
                    jsonReader.mo9539o0();
                    jsonReader.mo9541p0();
                    gradientType = gradientType2;
                    break;
            }
        }
        C32332d c32332d4 = c32332dM135587h;
        return new C3684a(strMo9531f0, gradientType, c32331cM135586g, c32332d4 == null ? new C32332d(Collections.singletonList(new C34998a(100))) : c32332d4, c32334fM135588i, c32334fM135588i2, c32330bM135584e, lineCapType, lineJoinType, fMo9544v, arrayList, c32330b, zMo9542q);
    }
}
