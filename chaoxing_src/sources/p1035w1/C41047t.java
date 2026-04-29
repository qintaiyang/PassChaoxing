package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Method;
import p037b1.InterfaceC2843h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41047t extends AbstractC40927e {

    /* renamed from: t */
    public final InterfaceC2843h f149174t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C41047t(String str, int i11, long j11, String str2, String str3, Method method, InterfaceC2843h interfaceC2843h) {
        Class cls = Character.TYPE;
        super(str, i11, j11, str2, str3, cls, cls, null, method);
        this.f149174t = interfaceC2843h;
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: P */
    public void mo165990P(JSONWriter jSONWriter, Object obj) {
        jSONWriter.mo10320u1(this.f149174t.m3092a(obj));
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: a */
    public Object mo165991a(Object obj) {
        return Character.valueOf(this.f149174t.m3092a(obj));
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: q */
    public boolean mo165992q(JSONWriter jSONWriter, Object obj) {
        char cM3092a = this.f149174t.m3092a(obj);
        m166061B(jSONWriter);
        jSONWriter.mo10320u1(cM3092a);
        return true;
    }
}
