package p379w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import java.util.Map;
import p379w1.C7506f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.m5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7564m5 extends C7506f3.a {

    /* renamed from: b */
    public static final C7564m5 f23410b = new C7564m5();

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: c */
    public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        Map.Entry entry = (Map.Entry) obj;
        if (entry == null) {
            jSONWriter.mo6995g2();
            return;
        }
        jSONWriter.mo6994g1();
        jSONWriter.mo7009l1(entry.getKey());
        jSONWriter.mo7042v1();
        jSONWriter.mo7009l1(entry.getValue());
        jSONWriter.mo6999i();
    }

    @Override // p379w1.C7506f3.a, p379w1.InterfaceC7577o2
    /* renamed from: m */
    public void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        Map.Entry entry = (Map.Entry) obj;
        if (entry == null) {
            jSONWriter.mo6995g2();
            return;
        }
        jSONWriter.mo6988e1(2);
        jSONWriter.mo7009l1(entry.getKey());
        jSONWriter.mo7009l1(entry.getValue());
    }
}
