package p379w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7510g<T> extends AbstractC7494e<T> {

    /* renamed from: t */
    public final Function<T, BigDecimal> f23288t;

    @Override // p379w1.AbstractC7494e
    /* renamed from: q */
    public boolean mo24936q(JSONWriter jSONWriter, T t9) {
        try {
            BigDecimal bigDecimal = (BigDecimal) this.f23288t.apply(t9);
            if (bigDecimal == null && ((this.f23246d | jSONWriter.m6990f0()) & JSONWriter.Feature.WriteNulls.mask) == 0) {
                return false;
            }
            m25005B(jSONWriter);
            jSONWriter.mo6942C1(bigDecimal);
            return true;
        } catch (RuntimeException e10) {
            if (jSONWriter.m7034t0()) {
                return false;
            }
            throw e10;
        }
    }

    public C7510g(String str, int i9, long j9, String str2, String str3, Method method, Function<T, BigDecimal> function) {
        super(str, i9, j9, str2, str3, BigDecimal.class, BigDecimal.class, null, method);
        this.f23288t = function;
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: P */
    public void mo24934P(JSONWriter jSONWriter, T t9) {
        jSONWriter.mo6942C1((BigDecimal) this.f23288t.apply(t9));
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: a */
    public Object mo24935a(T t9) {
        return this.f23288t.apply(t9);
    }
}
