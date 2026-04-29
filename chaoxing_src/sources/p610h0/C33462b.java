package p610h0;

import com.airbnb.lottie.C3677k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.fanzhou.document.SpeechInfo;
import com.ksyun.media.player.p329d.C28264d;
import java.io.IOException;
import p500d0.C32329a;
import p500d0.C32330b;
import p500d0.C32339k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33462b {

    /* renamed from: a */
    public static final JsonReader.C3693a f128181a = JsonReader.C3693a.m9545a("a");

    /* renamed from: b */
    public static final JsonReader.C3693a f128182b = JsonReader.C3693a.m9545a("fc", SpeechInfo.SCORE, C28264d.f106600ap, "t");

    /* renamed from: a */
    public static C32339k m135569a(JsonReader jsonReader, C3677k c3677k) throws IOException {
        jsonReader.mo9533h();
        C32339k c32339kM135570b = null;
        while (jsonReader.mo9540p()) {
            if (jsonReader.mo9538n0(f128181a) != 0) {
                jsonReader.mo9539o0();
                jsonReader.mo9541p0();
            } else {
                c32339kM135570b = m135570b(jsonReader, c3677k);
            }
        }
        jsonReader.mo9535j();
        if (c32339kM135570b == null) {
            return new C32339k(null, null, null, null);
        }
        return c32339kM135570b;
    }

    /* renamed from: b */
    public static C32339k m135570b(JsonReader jsonReader, C3677k c3677k) throws IOException {
        jsonReader.mo9533h();
        C32329a c32329aM135582c = null;
        C32329a c32329aM135582c2 = null;
        C32330b c32330bM135584e = null;
        C32330b c32330bM135584e2 = null;
        while (jsonReader.mo9540p()) {
            int iMo9538n0 = jsonReader.mo9538n0(f128182b);
            if (iMo9538n0 != 0) {
                if (iMo9538n0 != 1) {
                    if (iMo9538n0 != 2) {
                        if (iMo9538n0 != 3) {
                            jsonReader.mo9539o0();
                            jsonReader.mo9541p0();
                        } else {
                            c32330bM135584e2 = C33466d.m135584e(jsonReader, c3677k);
                        }
                    } else {
                        c32330bM135584e = C33466d.m135584e(jsonReader, c3677k);
                    }
                } else {
                    c32329aM135582c2 = C33466d.m135582c(jsonReader, c3677k);
                }
            } else {
                c32329aM135582c = C33466d.m135582c(jsonReader, c3677k);
            }
        }
        jsonReader.mo9535j();
        return new C32339k(c32329aM135582c, c32329aM135582c2, c32330bM135584e, c32330bM135584e2);
    }
}
