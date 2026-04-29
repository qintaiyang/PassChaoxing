package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import java.util.OptionalDouble;
import p1035w1.C40939f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.m6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40998m6 extends C40939f3.a {

    /* renamed from: b */
    public static final C40998m6 f149068b = new C40998m6();

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: c */
    public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (obj == null) {
            jSONWriter.mo10277g2();
            return;
        }
        OptionalDouble optionalDoubleM166117a = C40974j6.m166117a(obj);
        if (optionalDoubleM166117a.isPresent()) {
            jSONWriter.mo10229E1(optionalDoubleM166117a.getAsDouble());
        } else {
            jSONWriter.mo10277g2();
        }
    }

    @Override // p1035w1.C40939f3.a, p1035w1.InterfaceC41010o2
    /* renamed from: m */
    public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (obj == null) {
            jSONWriter.mo10277g2();
            return;
        }
        OptionalDouble optionalDoubleM166117a = C40974j6.m166117a(obj);
        if (optionalDoubleM166117a.isPresent()) {
            jSONWriter.mo10229E1(optionalDoubleM166117a.getAsDouble());
        } else {
            jSONWriter.mo10277g2();
        }
    }
}
