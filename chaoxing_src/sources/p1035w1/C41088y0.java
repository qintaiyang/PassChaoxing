package p1035w1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.y0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41088y0<T> extends AbstractC41056u0<T> {
    public C41088y0(String str, int i11, long j11, String str2, String str3, Field field) {
        super(str, i11, j11, str2, str3, Long.TYPE, field, null);
    }

    @Override // p1035w1.AbstractC41056u0, p1035w1.AbstractC40927e
    /* renamed from: P */
    public void mo165990P(JSONWriter jSONWriter, T t11) {
        try {
            jSONWriter.mo10246Q1(this.f148907h.getLong(t11));
        } catch (IllegalAccessException | IllegalArgumentException e11) {
            throw new JSONException("field.get error, " + this.f148900a, e11);
        }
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

    @Override // p1035w1.AbstractC41056u0, p1035w1.AbstractC40927e
    /* renamed from: q */
    public boolean mo165992q(JSONWriter jSONWriter, T t11) throws IllegalAccessException, IllegalArgumentException {
        try {
            long j11 = this.f148907h.getLong(t11);
            if (j11 == 0 && jSONWriter.m10313s0(JSONWriter.Feature.NotWriteDefaultValue)) {
                return false;
            }
            mo166066I(jSONWriter, j11);
            return true;
        } catch (IllegalAccessException | IllegalArgumentException e11) {
            throw new JSONException("field.get error, " + this.f148900a, e11);
        }
    }
}
