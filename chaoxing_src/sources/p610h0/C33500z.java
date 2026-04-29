package p610h0;

import com.airbnb.lottie.C3677k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import p001a0.C0008i;
import p641i0.C33739j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33500z {
    /* renamed from: a */
    public static C0008i m135652a(JsonReader jsonReader, C3677k c3677k) throws IOException {
        boolean z11;
        if (jsonReader.mo9536l0() == JsonReader.Token.BEGIN_OBJECT) {
            z11 = true;
        } else {
            z11 = false;
        }
        return new C0008i(c3677k, C33494t.m135634c(jsonReader, c3677k, C33739j.m136672e(), C33461a0.f128180a, z11, false));
    }
}
