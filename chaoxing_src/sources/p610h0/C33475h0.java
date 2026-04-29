package p610h0;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.fanzhou.scholarship.p293ui.C26024o;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p054c0.C3040a;
import p531e0.C32678i;
import p641i0.C33738i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.h0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33475h0 implements InterfaceC33487n0<C32678i> {

    /* renamed from: a */
    public static final C33475h0 f128196a = new C33475h0();

    /* renamed from: b */
    public static final JsonReader.C3693a f128197b = JsonReader.C3693a.m9545a("c", "v", "i", C26024o.f99856g);

    @Override // p610h0.InterfaceC33487n0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C32678i mo135567a(JsonReader jsonReader, float f11) throws IOException {
        if (jsonReader.mo9536l0() == JsonReader.Token.BEGIN_ARRAY) {
            jsonReader.mo9532g();
        }
        jsonReader.mo9533h();
        List<PointF> listM135630f = null;
        List<PointF> listM135630f2 = null;
        List<PointF> listM135630f3 = null;
        boolean zMo9542q = false;
        while (jsonReader.mo9540p()) {
            int iMo9538n0 = jsonReader.mo9538n0(f128197b);
            if (iMo9538n0 != 0) {
                if (iMo9538n0 != 1) {
                    if (iMo9538n0 != 2) {
                        if (iMo9538n0 != 3) {
                            jsonReader.mo9539o0();
                            jsonReader.mo9541p0();
                        } else {
                            listM135630f3 = C33493s.m135630f(jsonReader, f11);
                        }
                    } else {
                        listM135630f2 = C33493s.m135630f(jsonReader, f11);
                    }
                } else {
                    listM135630f = C33493s.m135630f(jsonReader, f11);
                }
            } else {
                zMo9542q = jsonReader.mo9542q();
            }
        }
        jsonReader.mo9535j();
        if (jsonReader.mo9536l0() == JsonReader.Token.END_ARRAY) {
            jsonReader.mo9534i();
        }
        if (listM135630f != null && listM135630f2 != null && listM135630f3 != null) {
            if (listM135630f.isEmpty()) {
                return new C32678i(new PointF(), false, Collections.EMPTY_LIST);
            }
            int size = listM135630f.size();
            PointF pointF = listM135630f.get(0);
            ArrayList arrayList = new ArrayList(size);
            for (int i11 = 1; i11 < size; i11++) {
                PointF pointF2 = listM135630f.get(i11);
                int i12 = i11 - 1;
                arrayList.add(new C3040a(C33738i.m136655a(listM135630f.get(i12), listM135630f3.get(i12)), C33738i.m136655a(pointF2, listM135630f2.get(i11)), pointF2));
            }
            if (zMo9542q) {
                PointF pointF3 = listM135630f.get(0);
                int i13 = size - 1;
                arrayList.add(new C3040a(C33738i.m136655a(listM135630f.get(i13), listM135630f3.get(i13)), C33738i.m136655a(pointF3, listM135630f2.get(0)), pointF3));
            }
            return new C32678i(pointF, zMo9542q, arrayList);
        }
        throw new IllegalArgumentException("Shape data was missing information.");
    }
}
