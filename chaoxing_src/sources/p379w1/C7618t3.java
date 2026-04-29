package p379w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.t3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7618t3 extends C7585p2<Exception> {
    public C7618t3(Class cls, long j9, List<AbstractC7494e> list) {
        super(cls, null, null, j9, list);
    }

    @Override // p379w1.C7585p2, p379w1.InterfaceC7577o2
    /* renamed from: c */
    public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (jSONWriter.mo7044w0()) {
            mo6503m(jSONWriter, obj, obj2, type, j9);
            return;
        }
        if (mo6491F(jSONWriter)) {
            mo6502l(jSONWriter, obj);
            return;
        }
        jSONWriter.mo6994g1();
        mo6492G(jSONWriter);
        int size = this.f23456g.size();
        for (int i9 = 0; i9 < size; i9++) {
            this.f23456g.get(i9).mo24936q(jSONWriter, obj);
        }
        jSONWriter.mo6999i();
    }

    @Override // p379w1.C7585p2, p379w1.InterfaceC7577o2
    /* renamed from: m */
    public void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        m25077f(jSONWriter);
        int size = this.f23456g.size();
        jSONWriter.mo6994g1();
        for (int i9 = 0; i9 < size; i9++) {
            this.f23456g.get(i9).mo24936q(jSONWriter, obj);
        }
        jSONWriter.mo6999i();
    }
}
