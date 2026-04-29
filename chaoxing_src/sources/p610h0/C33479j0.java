package p610h0;

import com.airbnb.lottie.C3677k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import java.io.IOException;
import java.util.ArrayList;
import p531e0.C32680k;
import p531e0.InterfaceC32672c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.j0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33479j0 {

    /* renamed from: a */
    public static final JsonReader.C3693a f128206a = JsonReader.C3693a.m9545a("nm", "hd", AdvanceSetting.NETWORK_TYPE);

    /* renamed from: a */
    public static C32680k m135608a(JsonReader jsonReader, C3677k c3677k) throws IOException {
        ArrayList arrayList = new ArrayList();
        String strMo9531f0 = null;
        boolean zMo9542q = false;
        while (jsonReader.mo9540p()) {
            int iMo9538n0 = jsonReader.mo9538n0(f128206a);
            if (iMo9538n0 == 0) {
                strMo9531f0 = jsonReader.mo9531f0();
            } else if (iMo9538n0 == 1) {
                zMo9542q = jsonReader.mo9542q();
            } else if (iMo9538n0 != 2) {
                jsonReader.mo9541p0();
            } else {
                jsonReader.mo9532g();
                while (jsonReader.mo9540p()) {
                    InterfaceC32672c interfaceC32672cM135599a = C33474h.m135599a(jsonReader, c3677k);
                    if (interfaceC32672cM135599a != null) {
                        arrayList.add(interfaceC32672cM135599a);
                    }
                }
                jsonReader.mo9534i();
            }
        }
        return new C32680k(strMo9531f0, arrayList, zMo9542q);
    }
}
