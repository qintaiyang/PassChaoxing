package p610h0;

import com.airbnb.lottie.C3677k;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.chaoxing.mobile.login.C16774n;
import com.fanzhou.document.SpeechInfo;
import com.fanzhou.scholarship.p293ui.C26024o;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import p500d0.C32329a;
import p500d0.C32330b;
import p500d0.C32332d;
import p669j0.C34998a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.l0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33483l0 {

    /* renamed from: a */
    public static final JsonReader.C3693a f128216a = JsonReader.C3693a.m9545a("nm", "c", SpeechInfo.WORD, C26024o.f99856g, "lc", "lj", "ml", "hd", "d");

    /* renamed from: b */
    public static final JsonReader.C3693a f128217b = JsonReader.C3693a.m9545a(C16774n.f59671j, "v");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [d0.b] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* renamed from: a */
    public static ShapeStroke m135613a(JsonReader jsonReader, C3677k c3677k) throws IOException {
        ?? M135584e;
        ArrayList arrayList = new ArrayList();
        String strMo9531f0 = null;
        C32332d c32332d = null;
        C32330b c32330b = null;
        C32329a c32329aM135582c = null;
        C32330b c32330bM135584e = null;
        ShapeStroke.LineCapType lineCapType = null;
        ShapeStroke.LineJoinType lineJoinType = null;
        String str = null;
        float fMo9544v = 0.0f;
        boolean zMo9542q = false;
        while (jsonReader.mo9540p()) {
            switch (jsonReader.mo9538n0(f128216a)) {
                case 0:
                    strMo9531f0 = jsonReader.mo9531f0();
                    break;
                case 1:
                    c32329aM135582c = C33466d.m135582c(jsonReader, c3677k);
                    break;
                case 2:
                    c32330bM135584e = C33466d.m135584e(jsonReader, c3677k);
                    break;
                case 3:
                    c32332d = C33466d.m135587h(jsonReader, c3677k);
                    break;
                case 4:
                    lineCapType = ShapeStroke.LineCapType.values()[jsonReader.mo9529D() - 1];
                    break;
                case 5:
                    lineJoinType = ShapeStroke.LineJoinType.values()[jsonReader.mo9529D() - 1];
                    break;
                case 6:
                    fMo9544v = (float) jsonReader.mo9544v();
                    break;
                case 7:
                    zMo9542q = jsonReader.mo9542q();
                    break;
                case 8:
                    jsonReader.mo9532g();
                    while (jsonReader.mo9540p()) {
                        jsonReader.mo9533h();
                        String strMo9531f02 = str;
                        M135584e = strMo9531f02;
                        while (jsonReader.mo9540p()) {
                            int iMo9538n0 = jsonReader.mo9538n0(f128217b);
                            if (iMo9538n0 == 0) {
                                strMo9531f02 = jsonReader.mo9531f0();
                            } else if (iMo9538n0 != 1) {
                                jsonReader.mo9539o0();
                                jsonReader.mo9541p0();
                            } else {
                                M135584e = C33466d.m135584e(jsonReader, c3677k);
                            }
                            M135584e = M135584e;
                        }
                        jsonReader.mo9535j();
                        strMo9531f02.getClass();
                        switch (strMo9531f02) {
                            case "d":
                            case "g":
                                c3677k.m9392y(true);
                                arrayList.add(M135584e);
                                break;
                            case "o":
                                c32330b = M135584e;
                                break;
                        }
                        str = null;
                    }
                    jsonReader.mo9534i();
                    if (arrayList.size() == 1) {
                        arrayList.add((C32330b) arrayList.get(0));
                        break;
                    }
                    break;
                default:
                    jsonReader.mo9541p0();
                    continue;
            }
            str = null;
        }
        if (c32332d == null) {
            c32332d = new C32332d(Collections.singletonList(new C34998a(100)));
        }
        return new ShapeStroke(strMo9531f0, c32330b, arrayList, c32329aM135582c, c32332d, c32330bM135584e, lineCapType, lineJoinType, fMo9544v, zMo9542q);
    }
}
