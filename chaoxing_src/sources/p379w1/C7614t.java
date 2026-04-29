package p379w1;

import b1.h;
import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7614t extends AbstractC7494e {

    /* renamed from: t */
    public final h f23517t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C7614t(String str, int i9, long j9, String str2, String str3, Method method, h hVar) {
        Class cls = Character.TYPE;
        super(str, i9, j9, str2, str3, cls, cls, null, method);
        this.f23517t = hVar;
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: P */
    public void mo24934P(JSONWriter jSONWriter, Object obj) {
        jSONWriter.mo7038u1(this.f23517t.a(obj));
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: a */
    public Object mo24935a(Object obj) {
        return Character.valueOf(this.f23517t.a(obj));
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: q */
    public boolean mo24936q(JSONWriter jSONWriter, Object obj) {
        char cA = this.f23517t.a(obj);
        m25005B(jSONWriter);
        jSONWriter.mo7038u1(cA);
        return true;
    }
}
