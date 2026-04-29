package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.t3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41051t3 extends C41018p2<Exception> {
    public C41051t3(Class cls, long j11, List<AbstractC40927e> list) {
        super(cls, null, null, j11, list);
    }

    @Override // p1035w1.C41018p2, p1035w1.InterfaceC41010o2
    /* renamed from: c */
    public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (jSONWriter.mo10326w0()) {
            mo9791m(jSONWriter, obj, obj2, type, j11);
            return;
        }
        if (mo9779F(jSONWriter)) {
            mo9790l(jSONWriter, obj);
            return;
        }
        jSONWriter.mo10276g1();
        mo9780G(jSONWriter);
        int size = this.f149113g.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.f149113g.get(i11).mo165992q(jSONWriter, obj);
        }
        jSONWriter.mo10281i();
    }

    @Override // p1035w1.C41018p2, p1035w1.InterfaceC41010o2
    /* renamed from: m */
    public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        m166133f(jSONWriter);
        int size = this.f149113g.size();
        jSONWriter.mo10276g1();
        for (int i11 = 0; i11 < size; i11++) {
            this.f149113g.get(i11).mo165992q(jSONWriter, obj);
        }
        jSONWriter.mo10281i();
    }
}
