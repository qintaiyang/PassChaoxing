package p1035w1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40891a extends AbstractC40901b0 {
    public C40891a(String str, int i11, long j11, String str2, String str3, Class cls, Field field) {
        super(str, i11, j11, str2, str3, cls, field, null);
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: a */
    public Object mo165991a(Object obj) {
        try {
            return this.f148907h.get(obj);
        } catch (IllegalAccessException | IllegalArgumentException e11) {
            throw new JSONException("field.get error, " + this.f148900a, e11);
        }
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: P */
    public void mo165990P(JSONWriter jSONWriter, Object obj) {
        jSONWriter.mo10235H1((Enum) mo165991a(obj));
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: q */
    public boolean mo165992q(JSONWriter jSONWriter, Object obj) {
        Enum r72 = (Enum) mo165991a(obj);
        if (r72 == null) {
            if (((this.f148903d | jSONWriter.m10272f0()) & JSONWriter.Feature.WriteNulls.mask) != 0) {
                m166061B(jSONWriter);
                jSONWriter.mo10277g2();
                return true;
            }
            return false;
        }
        if (jSONWriter.mo10326w0()) {
            mo165995A(jSONWriter, r72);
        } else {
            mo165996z(jSONWriter, r72);
        }
        return true;
    }
}
