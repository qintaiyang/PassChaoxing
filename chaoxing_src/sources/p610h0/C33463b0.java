package p610h0;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33463b0 implements InterfaceC33487n0<PointF> {

    /* renamed from: a */
    public static final C33463b0 f128183a = new C33463b0();

    @Override // p610h0.InterfaceC33487n0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public PointF mo135567a(JsonReader jsonReader, float f11) throws IOException {
        JsonReader.Token tokenMo9536l0 = jsonReader.mo9536l0();
        if (tokenMo9536l0 == JsonReader.Token.BEGIN_ARRAY) {
            return C33493s.m135629e(jsonReader, f11);
        }
        if (tokenMo9536l0 == JsonReader.Token.BEGIN_OBJECT) {
            return C33493s.m135629e(jsonReader, f11);
        }
        if (tokenMo9536l0 == JsonReader.Token.NUMBER) {
            PointF pointF = new PointF(((float) jsonReader.mo9544v()) * f11, ((float) jsonReader.mo9544v()) * f11);
            while (jsonReader.mo9540p()) {
                jsonReader.mo9541p0();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + tokenMo9536l0);
    }
}
