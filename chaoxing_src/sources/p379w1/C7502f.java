package p379w1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Field;
import java.math.BigDecimal;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7502f<T> extends AbstractC7494e<T> {
    public C7502f(String str, int i9, long j9, String str2, String str3, Field field) {
        super(str, i9, j9, str2, str3, BigDecimal.class, BigDecimal.class, field, null);
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: a */
    public Object mo24935a(T t9) {
        try {
            return this.f23250h.get(t9);
        } catch (IllegalAccessException | IllegalArgumentException e10) {
            throw new JSONException("field.get error, " + this.f23243a, e10);
        }
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: P */
    public void mo24934P(JSONWriter jSONWriter, T t9) {
        jSONWriter.mo6942C1((BigDecimal) mo24935a(t9));
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: q */
    public boolean mo24936q(JSONWriter jSONWriter, T t9) {
        BigDecimal bigDecimal = (BigDecimal) mo24935a(t9);
        if (bigDecimal == null && ((this.f23246d | jSONWriter.m6990f0()) & JSONWriter.Feature.WriteNulls.mask) == 0) {
            return false;
        }
        m25005B(jSONWriter);
        long j9 = this.f23246d;
        if (j9 != 0) {
            jSONWriter.mo6945D1(bigDecimal, j9);
            return true;
        }
        jSONWriter.mo6942C1(bigDecimal);
        return true;
    }
}
