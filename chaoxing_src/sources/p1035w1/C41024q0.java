package p1035w1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.q0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41024q0<T> extends AbstractC40992m0<T> {
    /* JADX WARN: Illegal instructions before constructor call */
    public C41024q0(String str, int i11, long j11, String str2, String str3, Field field) {
        Class cls = Integer.TYPE;
        super(str, i11, j11, str2, str3, cls, cls, field, null);
    }

    @Override // p1035w1.AbstractC40992m0, p1035w1.AbstractC40927e
    /* renamed from: P */
    public void mo165990P(JSONWriter jSONWriter, Object obj) {
        try {
            jSONWriter.mo10244O1(this.f148907h.getInt(obj));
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

    @Override // p1035w1.AbstractC40992m0, p1035w1.AbstractC40927e
    /* renamed from: q */
    public boolean mo165992q(JSONWriter jSONWriter, T t11) throws IllegalAccessException, IllegalArgumentException {
        try {
            int i11 = this.f148907h.getInt(t11);
            if (i11 == 0 && jSONWriter.m10313s0(JSONWriter.Feature.NotWriteDefaultValue)) {
                return false;
            }
            mo166065H(jSONWriter, i11);
            return true;
        } catch (IllegalAccessException | IllegalArgumentException e11) {
            throw new JSONException("field.get error, " + this.f148900a, e11);
        }
    }
}
