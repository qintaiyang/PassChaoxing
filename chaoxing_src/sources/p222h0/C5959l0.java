package p222h0;

import anet.channel.strategy.dispatch.DispatchConstants;
import cn.bingoogolapple.swipebacklayout.C2706d;
import com.airbnb.lottie.C3152k;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.parser.moshi.JsonReader;
import j0.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import p178d0.C5655a;
import p178d0.C5656b;
import p178d0.C5658d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.l0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5959l0 {

    /* renamed from: a */
    public static final JsonReader.C3168a f18622a = JsonReader.C3168a.m6257a("nm", "c", "w", "o", "lc", "lj", "ml", "hd", C2706d.f2295l);

    /* renamed from: b */
    public static final JsonReader.C3168a f18623b = JsonReader.C3168a.m6257a("n", DispatchConstants.VERSION);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [d0.b] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* renamed from: a */
    public static ShapeStroke m20060a(JsonReader jsonReader, C3152k c3152k) throws IOException {
        ?? M20031e;
        ArrayList arrayList = new ArrayList();
        String strMo6243f0 = null;
        C5658d c5658d = null;
        C5656b c5656b = null;
        C5655a c5655aM20029c = null;
        C5656b c5656bM20031e = null;
        ShapeStroke.LineCapType lineCapType = null;
        ShapeStroke.LineJoinType lineJoinType = null;
        String str = null;
        float fMo6256v = 0.0f;
        boolean zMo6254q = false;
        while (jsonReader.mo6252p()) {
            switch (jsonReader.mo6250n0(f18622a)) {
                case 0:
                    strMo6243f0 = jsonReader.mo6243f0();
                    break;
                case 1:
                    c5655aM20029c = C5942d.m20029c(jsonReader, c3152k);
                    break;
                case 2:
                    c5656bM20031e = C5942d.m20031e(jsonReader, c3152k);
                    break;
                case 3:
                    c5658d = C5942d.m20034h(jsonReader, c3152k);
                    break;
                case 4:
                    lineCapType = ShapeStroke.LineCapType.values()[jsonReader.mo6241D() - 1];
                    break;
                case 5:
                    lineJoinType = ShapeStroke.LineJoinType.values()[jsonReader.mo6241D() - 1];
                    break;
                case 6:
                    fMo6256v = (float) jsonReader.mo6256v();
                    break;
                case 7:
                    zMo6254q = jsonReader.mo6254q();
                    break;
                case 8:
                    jsonReader.mo6244g();
                    while (jsonReader.mo6252p()) {
                        jsonReader.mo6245h();
                        String strMo6243f02 = str;
                        M20031e = strMo6243f02;
                        while (jsonReader.mo6252p()) {
                            int iMo6250n0 = jsonReader.mo6250n0(f18623b);
                            if (iMo6250n0 == 0) {
                                strMo6243f02 = jsonReader.mo6243f0();
                            } else if (iMo6250n0 != 1) {
                                jsonReader.mo6251o0();
                                jsonReader.mo6253p0();
                            } else {
                                M20031e = C5942d.m20031e(jsonReader, c3152k);
                            }
                            M20031e = M20031e;
                        }
                        jsonReader.mo6247j();
                        strMo6243f02.getClass();
                        switch (strMo6243f02) {
                            case "d":
                            case "g":
                                c3152k.m6103y(true);
                                arrayList.add(M20031e);
                                break;
                            case "o":
                                c5656b = M20031e;
                                break;
                        }
                        str = null;
                    }
                    jsonReader.mo6246i();
                    if (arrayList.size() == 1) {
                        arrayList.add((C5656b) arrayList.get(0));
                        break;
                    }
                    break;
                default:
                    jsonReader.mo6253p0();
                    continue;
            }
            str = null;
        }
        if (c5658d == null) {
            c5658d = new C5658d(Collections.singletonList(new a(100)));
        }
        return new ShapeStroke(strMo6243f0, c5656b, arrayList, c5655aM20029c, c5658d, c5656bM20031e, lineCapType, lineJoinType, fMo6256v, zMo6254q);
    }
}
