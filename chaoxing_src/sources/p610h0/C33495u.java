package p610h0;

import com.airbnb.lottie.C3677k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p001a0.C0008i;
import p669j0.C34998a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33495u {

    /* renamed from: a */
    public static JsonReader.C3693a f128236a = JsonReader.C3693a.m9545a("k");

    /* renamed from: a */
    public static <T> List<C34998a<T>> m135640a(JsonReader jsonReader, C3677k c3677k, float f11, InterfaceC33487n0<T> interfaceC33487n0, boolean z11) throws IOException {
        JsonReader jsonReader2;
        C3677k c3677k2;
        float f12;
        InterfaceC33487n0<T> interfaceC33487n02;
        boolean z12;
        ArrayList arrayList = new ArrayList();
        if (jsonReader.mo9536l0() == JsonReader.Token.STRING) {
            c3677k.m9368a("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.mo9533h();
        while (jsonReader.mo9540p()) {
            if (jsonReader.mo9538n0(f128236a) != 0) {
                jsonReader.mo9541p0();
            } else if (jsonReader.mo9536l0() == JsonReader.Token.BEGIN_ARRAY) {
                jsonReader.mo9532g();
                if (jsonReader.mo9536l0() == JsonReader.Token.NUMBER) {
                    JsonReader jsonReader3 = jsonReader;
                    C3677k c3677k3 = c3677k;
                    float f13 = f11;
                    InterfaceC33487n0<T> interfaceC33487n03 = interfaceC33487n0;
                    boolean z13 = z11;
                    C34998a c34998aM135634c = C33494t.m135634c(jsonReader3, c3677k3, f13, interfaceC33487n03, false, z13);
                    jsonReader2 = jsonReader3;
                    c3677k2 = c3677k3;
                    f12 = f13;
                    interfaceC33487n02 = interfaceC33487n03;
                    z12 = z13;
                    arrayList.add(c34998aM135634c);
                } else {
                    jsonReader2 = jsonReader;
                    c3677k2 = c3677k;
                    f12 = f11;
                    interfaceC33487n02 = interfaceC33487n0;
                    z12 = z11;
                    while (jsonReader2.mo9540p()) {
                        arrayList.add(C33494t.m135634c(jsonReader2, c3677k2, f12, interfaceC33487n02, true, z12));
                    }
                }
                jsonReader2.mo9534i();
                jsonReader = jsonReader2;
                c3677k = c3677k2;
                f11 = f12;
                interfaceC33487n0 = interfaceC33487n02;
                z11 = z12;
            } else {
                JsonReader jsonReader4 = jsonReader;
                arrayList.add(C33494t.m135634c(jsonReader4, c3677k, f11, interfaceC33487n0, false, z11));
                jsonReader = jsonReader4;
            }
        }
        jsonReader.mo9535j();
        m135641b(arrayList);
        return arrayList;
    }

    /* renamed from: b */
    public static <T> void m135641b(List<? extends C34998a<T>> list) {
        int i11;
        T t11;
        int size = list.size();
        int i12 = 0;
        while (true) {
            i11 = size - 1;
            if (i12 >= i11) {
                break;
            }
            C34998a<T> c34998a = list.get(i12);
            i12++;
            C34998a<T> c34998a2 = list.get(i12);
            c34998a.f132440h = Float.valueOf(c34998a2.f132439g);
            if (c34998a.f132435c == null && (t11 = c34998a2.f132434b) != null) {
                c34998a.f132435c = t11;
                if (c34998a instanceof C0008i) {
                    ((C0008i) c34998a).m59i();
                }
            }
        }
        C34998a<T> c34998a3 = list.get(i11);
        if ((c34998a3.f132434b == null || c34998a3.f132435c == null) && list.size() > 1) {
            list.remove(c34998a3);
        }
    }
}
