package p222h0;

import com.airbnb.lottie.C3152k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import p190e0.C5788k;
import p190e0.InterfaceC5780c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.j0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5955j0 {

    /* renamed from: a */
    public static final JsonReader.C3168a f18612a = JsonReader.C3168a.m6257a("nm", "hd", "it");

    /* renamed from: a */
    public static C5788k m20055a(JsonReader jsonReader, C3152k c3152k) throws IOException {
        ArrayList arrayList = new ArrayList();
        String strMo6243f0 = null;
        boolean zMo6254q = false;
        while (jsonReader.mo6252p()) {
            int iMo6250n0 = jsonReader.mo6250n0(f18612a);
            if (iMo6250n0 == 0) {
                strMo6243f0 = jsonReader.mo6243f0();
            } else if (iMo6250n0 == 1) {
                zMo6254q = jsonReader.mo6254q();
            } else if (iMo6250n0 != 2) {
                jsonReader.mo6253p0();
            } else {
                jsonReader.mo6244g();
                while (jsonReader.mo6252p()) {
                    InterfaceC5780c interfaceC5780cM20046a = C5950h.m20046a(jsonReader, c3152k);
                    if (interfaceC5780cM20046a != null) {
                        arrayList.add(interfaceC5780cM20046a);
                    }
                }
                jsonReader.mo6246i();
            }
        }
        return new C5788k(strMo6243f0, arrayList, zMo6254q);
    }
}
