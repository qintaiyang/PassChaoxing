package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicReference;
import p1035w1.C40939f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.z3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41099z3 extends C40939f3.a {

    /* renamed from: c */
    public static final C41099z3 f149241c = new C41099z3(null);

    /* renamed from: b */
    public final Class f149242b;

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: c */
    public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (obj == null) {
            jSONWriter.mo10277g2();
            return;
        }
        Object obj3 = ((AtomicReference) obj).get();
        if (obj3 == null) {
            jSONWriter.mo10277g2();
        }
        jSONWriter.mo10291l1(obj3);
    }

    @Override // p1035w1.C40939f3.a, p1035w1.InterfaceC41010o2
    /* renamed from: m */
    public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (obj == null) {
            jSONWriter.mo10277g2();
            return;
        }
        Object obj3 = ((AtomicReference) obj).get();
        if (obj3 == null) {
            jSONWriter.mo10277g2();
        }
        jSONWriter.mo10291l1(obj3);
    }

    public C41099z3(Class cls) {
        this.f149242b = cls;
    }
}
