package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40943g<T> extends AbstractC40927e<T> {

    /* renamed from: t */
    public final Function<T, BigDecimal> f148945t;

    @Override // p1035w1.AbstractC40927e
    /* renamed from: q */
    public boolean mo165992q(JSONWriter jSONWriter, T t11) {
        try {
            BigDecimal bigDecimal = (BigDecimal) this.f148945t.apply(t11);
            if (bigDecimal == null && ((this.f148903d | jSONWriter.m10272f0()) & JSONWriter.Feature.WriteNulls.mask) == 0) {
                return false;
            }
            m166061B(jSONWriter);
            jSONWriter.mo10224C1(bigDecimal);
            return true;
        } catch (RuntimeException e11) {
            if (jSONWriter.m10316t0()) {
                return false;
            }
            throw e11;
        }
    }

    public C40943g(String str, int i11, long j11, String str2, String str3, Method method, Function<T, BigDecimal> function) {
        super(str, i11, j11, str2, str3, BigDecimal.class, BigDecimal.class, null, method);
        this.f148945t = function;
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: P */
    public void mo165990P(JSONWriter jSONWriter, T t11) {
        jSONWriter.mo10224C1((BigDecimal) this.f148945t.apply(t11));
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: a */
    public Object mo165991a(T t11) {
        return this.f148945t.apply(t11);
    }
}
