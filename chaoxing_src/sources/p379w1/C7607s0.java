package p379w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Method;
import java.util.function.ToIntFunction;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.s0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7607s0 extends AbstractC7559m0 {

    /* renamed from: w */
    public final ToIntFunction f23512w;

    /* JADX WARN: Illegal instructions before constructor call */
    public C7607s0(String str, int i9, long j9, String str2, String str3, Method method, ToIntFunction toIntFunction) {
        Class cls = Integer.TYPE;
        super(str, i9, j9, str2, str3, cls, cls, null, method);
        this.f23512w = toIntFunction;
    }

    @Override // p379w1.AbstractC7559m0, p379w1.AbstractC7494e
    /* renamed from: P */
    public void mo24934P(JSONWriter jSONWriter, Object obj) {
        jSONWriter.mo6962O1(this.f23512w.applyAsInt(obj));
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: a */
    public Object mo24935a(Object obj) {
        return Integer.valueOf(this.f23512w.applyAsInt(obj));
    }

    @Override // p379w1.AbstractC7559m0, p379w1.AbstractC7494e
    /* renamed from: q */
    public boolean mo24936q(JSONWriter jSONWriter, Object obj) {
        try {
            mo25009H(jSONWriter, this.f23512w.applyAsInt(obj));
            return true;
        } catch (RuntimeException e10) {
            if (jSONWriter.m7034t0()) {
                return false;
            }
            throw e10;
        }
    }
}
