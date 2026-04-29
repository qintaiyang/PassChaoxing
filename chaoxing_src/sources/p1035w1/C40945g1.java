package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Method;
import p037b1.InterfaceC2842g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.g1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40945g1 extends AbstractC40902b1 {

    /* renamed from: v */
    public final InterfaceC2842g f148949v;

    public C40945g1(String str, int i11, long j11, String str2, String str3, Method method, InterfaceC2842g interfaceC2842g) {
        super(str, i11, j11, str2, str3, Byte.TYPE, null, method);
        this.f148949v = interfaceC2842g;
    }

    @Override // p1035w1.AbstractC40902b1, p1035w1.AbstractC40927e
    /* renamed from: P */
    public void mo165990P(JSONWriter jSONWriter, Object obj) {
        jSONWriter.mo10244O1(this.f148949v.m3091a(obj));
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: a */
    public Object mo165991a(Object obj) {
        return Byte.valueOf(this.f148949v.m3091a(obj));
    }

    @Override // p1035w1.AbstractC40902b1, p1035w1.AbstractC40927e
    /* renamed from: q */
    public boolean mo165992q(JSONWriter jSONWriter, Object obj) {
        try {
            m165997R(jSONWriter, this.f148949v.m3091a(obj));
            return true;
        } catch (RuntimeException e11) {
            if (jSONWriter.m10316t0()) {
                return false;
            }
            throw e11;
        }
    }
}
