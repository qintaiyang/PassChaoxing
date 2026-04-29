package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Method;
import p037b1.InterfaceC2844i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40936f0 extends AbstractC40927e {

    /* renamed from: t */
    public final InterfaceC2844i f148934t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C40936f0(String str, int i11, long j11, String str2, String str3, Method method, InterfaceC2844i interfaceC2844i) {
        Class cls = Float.TYPE;
        super(str, i11, j11, str2, str3, cls, cls, null, method);
        this.f148934t = interfaceC2844i;
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: P */
    public void mo165990P(JSONWriter jSONWriter, Object obj) {
        jSONWriter.mo10237I1(this.f148934t.m3093a(obj));
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: a */
    public Object mo165991a(Object obj) {
        return Float.valueOf(this.f148934t.m3093a(obj));
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: q */
    public boolean mo165992q(JSONWriter jSONWriter, Object obj) {
        try {
            float fM3093a = this.f148934t.m3093a(obj);
            m166061B(jSONWriter);
            jSONWriter.mo10237I1(fM3093a);
            return true;
        } catch (RuntimeException e11) {
            if (jSONWriter.m10316t0()) {
                return false;
            }
            throw e11;
        }
    }
}
