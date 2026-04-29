package p379w1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.q0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7591q0<T> extends AbstractC7559m0<T> {
    /* JADX WARN: Illegal instructions before constructor call */
    public C7591q0(String str, int i9, long j9, String str2, String str3, Field field) {
        Class cls = Integer.TYPE;
        super(str, i9, j9, str2, str3, cls, cls, field, null);
    }

    @Override // p379w1.AbstractC7559m0, p379w1.AbstractC7494e
    /* renamed from: P */
    public void mo24934P(JSONWriter jSONWriter, Object obj) {
        try {
            jSONWriter.mo6962O1(this.f23250h.getInt(obj));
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

    @Override // p379w1.AbstractC7559m0, p379w1.AbstractC7494e
    /* renamed from: q */
    public boolean mo24936q(JSONWriter jSONWriter, T t9) throws IllegalAccessException, IllegalArgumentException {
        try {
            int i9 = this.f23250h.getInt(t9);
            if (i9 == 0 && jSONWriter.m7031s0(JSONWriter.Feature.NotWriteDefaultValue)) {
                return false;
            }
            mo25009H(jSONWriter, i9);
            return true;
        } catch (IllegalAccessException | IllegalArgumentException e10) {
            throw new JSONException("field.get error, " + this.f23243a, e10);
        }
    }
}
