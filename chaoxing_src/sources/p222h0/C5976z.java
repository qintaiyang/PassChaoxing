package p222h0;

import a0.i;
import com.airbnb.lottie.C3152k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import p232i0.C6006j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5976z {
    /* renamed from: a */
    public static i m20099a(JsonReader jsonReader, C3152k c3152k) throws IOException {
        boolean z9;
        if (jsonReader.mo6248l0() == JsonReader.Token.BEGIN_OBJECT) {
            z9 = true;
        } else {
            z9 = false;
        }
        return new i(c3152k, C5970t.m20081c(jsonReader, c3152k, C6006j.m20243e(), C5937a0.f18586a, z9, false));
    }
}
