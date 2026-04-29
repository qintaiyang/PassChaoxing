package p610h0;

import android.graphics.PointF;
import com.airbnb.lottie.C3677k;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.meizu.cloud.pushsdk.notification.model.AdvertisementOption;
import java.io.IOException;
import p500d0.C32330b;
import p500d0.InterfaceC32341m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33465c0 {

    /* renamed from: a */
    public static final JsonReader.C3693a f128186a = JsonReader.C3693a.m9545a("nm", "sy", AdvertisementOption.PRIORITY_VALID_TIME, "p", "r", "or", "os", "ir", "is", "hd", "d");

    /* renamed from: a */
    public static PolystarShape m135579a(JsonReader jsonReader, C3677k c3677k, int i11) throws IOException {
        boolean z11 = i11 == 3;
        String strMo9531f0 = null;
        PolystarShape.Type typeForValue = null;
        C32330b c32330bM135585f = null;
        InterfaceC32341m<PointF, PointF> interfaceC32341mM135566b = null;
        C32330b c32330bM135585f2 = null;
        C32330b c32330bM135584e = null;
        C32330b c32330bM135584e2 = null;
        C32330b c32330bM135585f3 = null;
        C32330b c32330bM135585f4 = null;
        boolean zMo9542q = false;
        while (jsonReader.mo9540p()) {
            switch (jsonReader.mo9538n0(f128186a)) {
                case 0:
                    strMo9531f0 = jsonReader.mo9531f0();
                    break;
                case 1:
                    typeForValue = PolystarShape.Type.forValue(jsonReader.mo9529D());
                    break;
                case 2:
                    c32330bM135585f = C33466d.m135585f(jsonReader, c3677k, false);
                    break;
                case 3:
                    interfaceC32341mM135566b = C33460a.m135566b(jsonReader, c3677k);
                    break;
                case 4:
                    c32330bM135585f2 = C33466d.m135585f(jsonReader, c3677k, false);
                    break;
                case 5:
                    c32330bM135584e2 = C33466d.m135584e(jsonReader, c3677k);
                    break;
                case 6:
                    c32330bM135585f4 = C33466d.m135585f(jsonReader, c3677k, false);
                    break;
                case 7:
                    c32330bM135584e = C33466d.m135584e(jsonReader, c3677k);
                    break;
                case 8:
                    c32330bM135585f3 = C33466d.m135585f(jsonReader, c3677k, false);
                    break;
                case 9:
                    zMo9542q = jsonReader.mo9542q();
                    break;
                case 10:
                    if (jsonReader.mo9529D() != 3) {
                        z11 = false;
                        break;
                    } else {
                        z11 = true;
                        break;
                    }
                default:
                    jsonReader.mo9539o0();
                    jsonReader.mo9541p0();
                    break;
            }
        }
        return new PolystarShape(strMo9531f0, typeForValue, c32330bM135585f, interfaceC32341mM135566b, c32330bM135585f2, c32330bM135584e, c32330bM135584e2, c32330bM135585f3, c32330bM135585f4, zMo9542q, z11);
    }
}
