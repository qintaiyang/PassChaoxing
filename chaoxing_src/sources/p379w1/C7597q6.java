package p379w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import java.util.OptionalInt;
import p379w1.C7506f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.q6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7597q6 extends C7506f3.a {

    /* renamed from: b */
    public static final C7597q6 f23500b = new C7597q6();

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: c */
    public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (obj == null) {
            jSONWriter.mo6995g2();
            return;
        }
        OptionalInt optionalIntM25070a = C7573n6.m25070a(obj);
        if (optionalIntM25070a.isPresent()) {
            jSONWriter.mo6962O1(optionalIntM25070a.getAsInt());
        } else {
            jSONWriter.mo6995g2();
        }
    }

    @Override // p379w1.C7506f3.a, p379w1.InterfaceC7577o2
    /* renamed from: m */
    public void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (obj == null) {
            jSONWriter.mo6995g2();
            return;
        }
        OptionalInt optionalIntM25070a = C7573n6.m25070a(obj);
        if (optionalIntM25070a.isPresent()) {
            jSONWriter.mo6962O1(optionalIntM25070a.getAsInt());
        } else {
            jSONWriter.mo6995g2();
        }
    }
}
