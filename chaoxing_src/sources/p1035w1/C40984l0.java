package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Method;
import p037b1.InterfaceC2845j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.l0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40984l0 extends AbstractC40944g0 {

    /* renamed from: w */
    public final InterfaceC2845j f149020w;

    public C40984l0(String str, int i11, long j11, String str2, String str3, Method method, InterfaceC2845j interfaceC2845j) {
        super(str, i11, j11, str2, str3, Short.TYPE, null, method);
        this.f149020w = interfaceC2845j;
    }

    @Override // p1035w1.AbstractC40944g0, p1035w1.AbstractC40927e
    /* renamed from: P */
    public void mo165990P(JSONWriter jSONWriter, Object obj) {
        jSONWriter.mo10244O1(this.f149020w.m3094a(obj));
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: a */
    public Object mo165991a(Object obj) {
        return Short.valueOf(this.f149020w.m3094a(obj));
    }

    @Override // p1035w1.AbstractC40944g0, p1035w1.AbstractC40927e
    /* renamed from: q */
    public boolean mo165992q(JSONWriter jSONWriter, Object obj) {
        try {
            m166111R(jSONWriter, this.f149020w.m3094a(obj));
            return true;
        } catch (RuntimeException e11) {
            if (jSONWriter.m10316t0()) {
                return false;
            }
            throw e11;
        }
    }
}
