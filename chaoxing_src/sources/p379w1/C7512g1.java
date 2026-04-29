package p379w1;

import b1.g;
import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.g1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7512g1 extends AbstractC7469b1 {

    /* renamed from: v */
    public final g f23292v;

    public C7512g1(String str, int i9, long j9, String str2, String str3, Method method, g gVar) {
        super(str, i9, j9, str2, str3, Byte.TYPE, null, method);
        this.f23292v = gVar;
    }

    @Override // p379w1.AbstractC7469b1, p379w1.AbstractC7494e
    /* renamed from: P */
    public void mo24934P(JSONWriter jSONWriter, Object obj) {
        jSONWriter.mo6962O1(this.f23292v.a(obj));
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: a */
    public Object mo24935a(Object obj) {
        return Byte.valueOf(this.f23292v.a(obj));
    }

    @Override // p379w1.AbstractC7469b1, p379w1.AbstractC7494e
    /* renamed from: q */
    public boolean mo24936q(JSONWriter jSONWriter, Object obj) {
        try {
            m24941R(jSONWriter, this.f23292v.a(obj));
            return true;
        } catch (RuntimeException e10) {
            if (jSONWriter.m7034t0()) {
                return false;
            }
            throw e10;
        }
    }
}
