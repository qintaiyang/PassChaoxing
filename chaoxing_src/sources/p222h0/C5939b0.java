package p222h0;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5939b0 implements InterfaceC5963n0<PointF> {

    /* renamed from: a */
    public static final C5939b0 f18589a = new C5939b0();

    @Override // p222h0.InterfaceC5963n0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public PointF mo20014a(JsonReader jsonReader, float f10) throws IOException {
        JsonReader.Token tokenMo6248l0 = jsonReader.mo6248l0();
        if (tokenMo6248l0 == JsonReader.Token.BEGIN_ARRAY) {
            return C5969s.m20076e(jsonReader, f10);
        }
        if (tokenMo6248l0 == JsonReader.Token.BEGIN_OBJECT) {
            return C5969s.m20076e(jsonReader, f10);
        }
        if (tokenMo6248l0 == JsonReader.Token.NUMBER) {
            PointF pointF = new PointF(((float) jsonReader.mo6256v()) * f10, ((float) jsonReader.mo6256v()) * f10);
            while (jsonReader.mo6252p()) {
                jsonReader.mo6253p0();
            }
            return pointF;
        }
        throw new IllegalArgumentException("Cannot convert json to point. Next token is " + tokenMo6248l0);
    }
}
