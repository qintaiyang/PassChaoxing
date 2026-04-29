package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Method;
import java.util.function.ToLongFunction;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.a1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40893a1<T> extends AbstractC41056u0<T> {

    /* renamed from: w */
    public final ToLongFunction f148819w;

    public C40893a1(String str, int i11, long j11, String str2, String str3, Method method, ToLongFunction toLongFunction) {
        super(str, i11, j11, str2, str3, Long.TYPE, null, method);
        this.f148819w = toLongFunction;
    }

    @Override // p1035w1.AbstractC41056u0, p1035w1.AbstractC40927e
    /* renamed from: P */
    public void mo165990P(JSONWriter jSONWriter, T t11) {
        jSONWriter.mo10246Q1(this.f148819w.applyAsLong(t11));
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: a */
    public Object mo165991a(T t11) {
        return Long.valueOf(this.f148819w.applyAsLong(t11));
    }

    @Override // p1035w1.AbstractC41056u0, p1035w1.AbstractC40927e
    /* renamed from: q */
    public boolean mo165992q(JSONWriter jSONWriter, T t11) {
        try {
            mo166066I(jSONWriter, this.f148819w.applyAsLong(t11));
            return true;
        } catch (RuntimeException e11) {
            if (jSONWriter.m10316t0()) {
                return false;
            }
            throw e11;
        }
    }
}
