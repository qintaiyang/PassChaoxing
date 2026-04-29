package p1035w1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Field;
import java.math.BigDecimal;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40935f<T> extends AbstractC40927e<T> {
    public C40935f(String str, int i11, long j11, String str2, String str3, Field field) {
        super(str, i11, j11, str2, str3, BigDecimal.class, BigDecimal.class, field, null);
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: a */
    public Object mo165991a(T t11) {
        try {
            return this.f148907h.get(t11);
        } catch (IllegalAccessException | IllegalArgumentException e11) {
            throw new JSONException("field.get error, " + this.f148900a, e11);
        }
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: P */
    public void mo165990P(JSONWriter jSONWriter, T t11) {
        jSONWriter.mo10224C1((BigDecimal) mo165991a(t11));
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: q */
    public boolean mo165992q(JSONWriter jSONWriter, T t11) {
        BigDecimal bigDecimal = (BigDecimal) mo165991a(t11);
        if (bigDecimal == null && ((this.f148903d | jSONWriter.m10272f0()) & JSONWriter.Feature.WriteNulls.mask) == 0) {
            return false;
        }
        m166061B(jSONWriter);
        long j11 = this.f148903d;
        if (j11 != 0) {
            jSONWriter.mo10227D1(bigDecimal, j11);
            return true;
        }
        jSONWriter.mo10224C1(bigDecimal);
        return true;
    }
}
