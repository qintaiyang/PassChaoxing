package p379w1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.y0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7655y0<T> extends AbstractC7623u0<T> {
    public C7655y0(String str, int i9, long j9, String str2, String str3, Field field) {
        super(str, i9, j9, str2, str3, Long.TYPE, field, null);
    }

    @Override // p379w1.AbstractC7623u0, p379w1.AbstractC7494e
    /* renamed from: P */
    public void mo24934P(JSONWriter jSONWriter, T t9) {
        try {
            jSONWriter.mo6964Q1(this.f23250h.getLong(t9));
        } catch (IllegalAccessException | IllegalArgumentException e10) {
            throw new JSONException("field.get error, " + this.f23243a, e10);
        }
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

    @Override // p379w1.AbstractC7623u0, p379w1.AbstractC7494e
    /* renamed from: q */
    public boolean mo24936q(JSONWriter jSONWriter, T t9) throws IllegalAccessException, IllegalArgumentException {
        try {
            long j9 = this.f23250h.getLong(t9);
            if (j9 == 0 && jSONWriter.m7031s0(JSONWriter.Feature.NotWriteDefaultValue)) {
                return false;
            }
            mo25010I(jSONWriter, j9);
            return true;
        } catch (IllegalAccessException | IllegalArgumentException e10) {
            throw new JSONException("field.get error, " + this.f23243a, e10);
        }
    }
}
