package p379w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Method;
import java.util.function.ToLongFunction;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.a1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7460a1<T> extends AbstractC7623u0<T> {

    /* renamed from: w */
    public final ToLongFunction f23162w;

    public C7460a1(String str, int i9, long j9, String str2, String str3, Method method, ToLongFunction toLongFunction) {
        super(str, i9, j9, str2, str3, Long.TYPE, null, method);
        this.f23162w = toLongFunction;
    }

    @Override // p379w1.AbstractC7623u0, p379w1.AbstractC7494e
    /* renamed from: P */
    public void mo24934P(JSONWriter jSONWriter, T t9) {
        jSONWriter.mo6964Q1(this.f23162w.applyAsLong(t9));
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: a */
    public Object mo24935a(T t9) {
        return Long.valueOf(this.f23162w.applyAsLong(t9));
    }

    @Override // p379w1.AbstractC7623u0, p379w1.AbstractC7494e
    /* renamed from: q */
    public boolean mo24936q(JSONWriter jSONWriter, T t9) {
        try {
            mo25010I(jSONWriter, this.f23162w.applyAsLong(t9));
            return true;
        } catch (RuntimeException e10) {
            if (jSONWriter.m7034t0()) {
                return false;
            }
            throw e10;
        }
    }
}
