package p222h0;

import a0.i;
import com.airbnb.lottie.C3152k;
import com.airbnb.lottie.parser.moshi.JsonReader;
import j0.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h0.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5971u {

    /* renamed from: a */
    public static JsonReader.C3168a f18642a = JsonReader.C3168a.m6257a("k");

    /* renamed from: a */
    public static <T> List<a<T>> m20087a(JsonReader jsonReader, C3152k c3152k, float f10, InterfaceC5963n0<T> interfaceC5963n0, boolean z9) throws IOException {
        JsonReader jsonReader2;
        C3152k c3152k2;
        float f11;
        InterfaceC5963n0<T> interfaceC5963n02;
        boolean z10;
        ArrayList arrayList = new ArrayList();
        if (jsonReader.mo6248l0() == JsonReader.Token.STRING) {
            c3152k.m6079a("Lottie doesn't support expressions.");
            return arrayList;
        }
        jsonReader.mo6245h();
        while (jsonReader.mo6252p()) {
            if (jsonReader.mo6250n0(f18642a) != 0) {
                jsonReader.mo6253p0();
            } else if (jsonReader.mo6248l0() == JsonReader.Token.BEGIN_ARRAY) {
                jsonReader.mo6244g();
                if (jsonReader.mo6248l0() == JsonReader.Token.NUMBER) {
                    JsonReader jsonReader3 = jsonReader;
                    C3152k c3152k3 = c3152k;
                    float f12 = f10;
                    InterfaceC5963n0<T> interfaceC5963n03 = interfaceC5963n0;
                    boolean z11 = z9;
                    a aVarM20081c = C5970t.m20081c(jsonReader3, c3152k3, f12, interfaceC5963n03, false, z11);
                    jsonReader2 = jsonReader3;
                    c3152k2 = c3152k3;
                    f11 = f12;
                    interfaceC5963n02 = interfaceC5963n03;
                    z10 = z11;
                    arrayList.add(aVarM20081c);
                } else {
                    jsonReader2 = jsonReader;
                    c3152k2 = c3152k;
                    f11 = f10;
                    interfaceC5963n02 = interfaceC5963n0;
                    z10 = z9;
                    while (jsonReader2.mo6252p()) {
                        arrayList.add(C5970t.m20081c(jsonReader2, c3152k2, f11, interfaceC5963n02, true, z10));
                    }
                }
                jsonReader2.mo6246i();
                jsonReader = jsonReader2;
                c3152k = c3152k2;
                f10 = f11;
                interfaceC5963n0 = interfaceC5963n02;
                z9 = z10;
            } else {
                JsonReader jsonReader4 = jsonReader;
                arrayList.add(C5970t.m20081c(jsonReader4, c3152k, f10, interfaceC5963n0, false, z9));
                jsonReader = jsonReader4;
            }
        }
        jsonReader.mo6247j();
        m20088b(arrayList);
        return arrayList;
    }

    /* renamed from: b */
    public static <T> void m20088b(List<? extends a<T>> list) {
        int i9;
        Object obj;
        int size = list.size();
        int i10 = 0;
        while (true) {
            i9 = size - 1;
            if (i10 >= i9) {
                break;
            }
            i iVar = (a) list.get(i10);
            i10++;
            a<T> aVar = list.get(i10);
            ((a) iVar).h = Float.valueOf(aVar.g);
            if (((a) iVar).c == null && (obj = aVar.b) != null) {
                ((a) iVar).c = obj;
                if (iVar instanceof i) {
                    iVar.i();
                }
            }
        }
        a<T> aVar2 = list.get(i9);
        if ((aVar2.b == null || aVar2.c == null) && list.size() > 1) {
            list.remove(aVar2);
        }
    }
}
