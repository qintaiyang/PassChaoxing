package p222h0;

import com.airbnb.lottie.C3152k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import p024c0.C2637c;
import p190e0.C5788k;
import p234i2.AbstractC6021e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5960m {

    /* renamed from: a */
    public static final JsonReader.C3168a f18624a = JsonReader.C3168a.m6257a("ch", "size", "w", "style", "fFamily", AbstractC6021e.f18737m);

    /* renamed from: b */
    public static final JsonReader.C3168a f18625b = JsonReader.C3168a.m6257a("shapes");

    /* renamed from: a */
    public static C2637c m20061a(JsonReader jsonReader, C3152k c3152k) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.mo6245h();
        double dMo6256v = 0.0d;
        String strMo6243f0 = null;
        String strMo6243f02 = null;
        double dMo6256v2 = 0.0d;
        char cCharAt = 0;
        while (jsonReader.mo6252p()) {
            int iMo6250n0 = jsonReader.mo6250n0(f18624a);
            if (iMo6250n0 == 0) {
                cCharAt = jsonReader.mo6243f0().charAt(0);
            } else if (iMo6250n0 == 1) {
                dMo6256v2 = jsonReader.mo6256v();
            } else if (iMo6250n0 == 2) {
                dMo6256v = jsonReader.mo6256v();
            } else if (iMo6250n0 == 3) {
                strMo6243f0 = jsonReader.mo6243f0();
            } else if (iMo6250n0 == 4) {
                strMo6243f02 = jsonReader.mo6243f0();
            } else if (iMo6250n0 != 5) {
                jsonReader.mo6251o0();
                jsonReader.mo6253p0();
            } else {
                jsonReader.mo6245h();
                while (jsonReader.mo6252p()) {
                    if (jsonReader.mo6250n0(f18625b) != 0) {
                        jsonReader.mo6251o0();
                        jsonReader.mo6253p0();
                    } else {
                        jsonReader.mo6244g();
                        while (jsonReader.mo6252p()) {
                            arrayList.add((C5788k) C5950h.m20046a(jsonReader, c3152k));
                        }
                        jsonReader.mo6246i();
                    }
                }
                jsonReader.mo6247j();
            }
        }
        jsonReader.mo6247j();
        return new C2637c(arrayList, cCharAt, dMo6256v2, dMo6256v, strMo6243f0, strMo6243f02);
    }
}
