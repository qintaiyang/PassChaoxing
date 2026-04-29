package p379w1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.i1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7528i1<T> extends AbstractC7520h1<T> {
    public C7528i1(String str, Type type, int i9, long j9, String str2, String str3, Type type2, Class cls, Field field) {
        super(str, type, i9, j9, str2, str3, type2, cls, field, null);
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: a */
    public Object mo24935a(Object obj) {
        try {
            return this.f23250h.get(obj);
        } catch (IllegalAccessException | IllegalArgumentException e10) {
            throw new JSONException("field.get error, " + this.f23243a, e10);
        }
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: P */
    public void mo24934P(JSONWriter jSONWriter, T t9) {
        String strM6978a1;
        List list = (List) mo24935a(t9);
        if (list == null) {
            jSONWriter.mo6995g2();
            return;
        }
        boolean zM7047x0 = jSONWriter.m7047x0();
        if (zM7047x0 && (strM6978a1 = jSONWriter.m6978a1(this.f23243a, list)) != null) {
            jSONWriter.mo7016n2(strM6978a1);
            jSONWriter.m6971X0(list);
        } else {
            mo25011L(jSONWriter, false, list);
            if (zM7047x0) {
                jSONWriter.m6971X0(list);
            }
        }
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: q */
    public boolean mo24936q(JSONWriter jSONWriter, T t9) {
        List<String> list = (List) mo24935a(t9);
        JSONWriter.C3313a c3313aM6983c0 = jSONWriter.m6983c0();
        if (list == null) {
            if (((this.f23246d | c3313aM6983c0.m7076j()) & (JSONWriter.Feature.WriteNulls.mask | JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullListAsEmpty.mask)) != 0) {
                m25005B(jSONWriter);
                jSONWriter.mo7012m1();
                return true;
            }
            return false;
        }
        String strM6981b1 = jSONWriter.m6981b1(this, list);
        if (strM6981b1 != null) {
            m25005B(jSONWriter);
            jSONWriter.mo7016n2(strM6981b1);
            jSONWriter.m6971X0(list);
            return true;
        }
        if (this.f23299t == String.class) {
            mo25012M(jSONWriter, true, list);
        } else {
            mo25011L(jSONWriter, true, list);
        }
        jSONWriter.m6971X0(list);
        return true;
    }
}
