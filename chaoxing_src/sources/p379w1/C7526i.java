package p379w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7526i<T> extends AbstractC7494e<T> {

    /* renamed from: t */
    public final Function<T, BigInteger> f23311t;

    public C7526i(String str, int i9, long j9, String str2, String str3, Method method, Function<T, BigInteger> function) {
        super(str, i9, j9, str2, str3, BigInteger.class, BigInteger.class, null, method);
        this.f23311t = function;
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: a */
    public Object mo24935a(T t9) {
        return this.f23311t.apply(t9);
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: q */
    public boolean mo24936q(JSONWriter jSONWriter, T t9) {
        BigInteger bigInteger = (BigInteger) this.f23311t.apply(t9);
        if (bigInteger == null && ((this.f23246d | jSONWriter.m6990f0()) & JSONWriter.Feature.WriteNulls.mask) == 0) {
            return false;
        }
        m25005B(jSONWriter);
        jSONWriter.mo7022p1(bigInteger, this.f23246d);
        return true;
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: P */
    public void mo24934P(JSONWriter jSONWriter, T t9) {
        jSONWriter.mo7022p1((BigInteger) mo24935a(t9), this.f23246d);
    }
}
