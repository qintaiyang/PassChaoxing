package p222h0;

import androidx.annotation.Nullable;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.airbnb.lottie.C3152k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import p190e0.C5778a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5944e {

    /* renamed from: a */
    public static final JsonReader.C3168a f18594a = JsonReader.C3168a.m6257a("ef");

    /* renamed from: b */
    public static final JsonReader.C3168a f18595b = JsonReader.C3168a.m6257a("ty", DispatchConstants.VERSION);

    @Nullable
    /* renamed from: b */
    public static C5778a m20040b(JsonReader jsonReader, C3152k c3152k) throws IOException {
        C5778a c5778a = null;
        while (jsonReader.mo6252p()) {
            if (jsonReader.mo6250n0(f18594a) != 0) {
                jsonReader.mo6251o0();
                jsonReader.mo6253p0();
            } else {
                jsonReader.mo6244g();
                while (jsonReader.mo6252p()) {
                    C5778a c5778aM20039a = m20039a(jsonReader, c3152k);
                    if (c5778aM20039a != null) {
                        c5778a = c5778aM20039a;
                    }
                }
                jsonReader.mo6246i();
            }
        }
        return c5778a;
    }

    @Nullable
    /* renamed from: a */
    public static C5778a m20039a(JsonReader jsonReader, C3152k c3152k) throws IOException {
        jsonReader.mo6245h();
        C5778a c5778a = null;
        while (true) {
            boolean z9 = false;
            while (jsonReader.mo6252p()) {
                int iMo6250n0 = jsonReader.mo6250n0(f18595b);
                if (iMo6250n0 != 0) {
                    if (iMo6250n0 != 1) {
                        jsonReader.mo6251o0();
                        jsonReader.mo6253p0();
                    } else if (z9) {
                        c5778a = new C5778a(C5942d.m20031e(jsonReader, c3152k));
                    } else {
                        jsonReader.mo6253p0();
                    }
                } else if (jsonReader.mo6241D() == 0) {
                    z9 = true;
                }
            }
            jsonReader.mo6247j();
            return c5778a;
        }
    }
}
