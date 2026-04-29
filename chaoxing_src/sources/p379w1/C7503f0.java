package p379w1;

import b1.i;
import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7503f0 extends AbstractC7494e {

    /* renamed from: t */
    public final i f23277t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C7503f0(String str, int i9, long j9, String str2, String str3, Method method, i iVar) {
        Class cls = Float.TYPE;
        super(str, i9, j9, str2, str3, cls, cls, null, method);
        this.f23277t = iVar;
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: P */
    public void mo24934P(JSONWriter jSONWriter, Object obj) {
        jSONWriter.mo6955I1(this.f23277t.a(obj));
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: a */
    public Object mo24935a(Object obj) {
        return Float.valueOf(this.f23277t.a(obj));
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: q */
    public boolean mo24936q(JSONWriter jSONWriter, Object obj) {
        try {
            float fA = this.f23277t.a(obj);
            m25005B(jSONWriter);
            jSONWriter.mo6955I1(fA);
            return true;
        } catch (RuntimeException e10) {
            if (jSONWriter.m7034t0()) {
                return false;
            }
            throw e10;
        }
    }
}
