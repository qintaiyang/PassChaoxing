package p222h0;

import anet.channel.strategy.dispatch.DispatchConstants;
import com.airbnb.lottie.C3152k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import p178d0.C5655a;
import p178d0.C5656b;
import p178d0.C5665k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5938b {

    /* renamed from: a */
    public static final JsonReader.C3168a f18587a = JsonReader.C3168a.m6257a("a");

    /* renamed from: b */
    public static final JsonReader.C3168a f18588b = JsonReader.C3168a.m6257a("fc", "sc", "sw", DispatchConstants.TIMESTAMP);

    /* renamed from: a */
    public static C5665k m20016a(JsonReader jsonReader, C3152k c3152k) throws IOException {
        jsonReader.mo6245h();
        C5665k c5665kM20017b = null;
        while (jsonReader.mo6252p()) {
            if (jsonReader.mo6250n0(f18587a) != 0) {
                jsonReader.mo6251o0();
                jsonReader.mo6253p0();
            } else {
                c5665kM20017b = m20017b(jsonReader, c3152k);
            }
        }
        jsonReader.mo6247j();
        if (c5665kM20017b == null) {
            return new C5665k(null, null, null, null);
        }
        return c5665kM20017b;
    }

    /* renamed from: b */
    public static C5665k m20017b(JsonReader jsonReader, C3152k c3152k) throws IOException {
        jsonReader.mo6245h();
        C5655a c5655aM20029c = null;
        C5655a c5655aM20029c2 = null;
        C5656b c5656bM20031e = null;
        C5656b c5656bM20031e2 = null;
        while (jsonReader.mo6252p()) {
            int iMo6250n0 = jsonReader.mo6250n0(f18588b);
            if (iMo6250n0 != 0) {
                if (iMo6250n0 != 1) {
                    if (iMo6250n0 != 2) {
                        if (iMo6250n0 != 3) {
                            jsonReader.mo6251o0();
                            jsonReader.mo6253p0();
                        } else {
                            c5656bM20031e2 = C5942d.m20031e(jsonReader, c3152k);
                        }
                    } else {
                        c5656bM20031e = C5942d.m20031e(jsonReader, c3152k);
                    }
                } else {
                    c5655aM20029c2 = C5942d.m20029c(jsonReader, c3152k);
                }
            } else {
                c5655aM20029c = C5942d.m20029c(jsonReader, c3152k);
            }
        }
        jsonReader.mo6247j();
        return new C5665k(c5655aM20029c, c5655aM20029c2, c5656bM20031e, c5656bM20031e2);
    }
}
