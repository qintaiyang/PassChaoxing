package p1035w1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.i1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40961i1<T> extends AbstractC40953h1<T> {
    public C40961i1(String str, Type type, int i11, long j11, String str2, String str3, Type type2, Class cls, Field field) {
        super(str, type, i11, j11, str2, str3, type2, cls, field, null);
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
    public void mo165990P(JSONWriter jSONWriter, T t11) {
        String strM10260a1;
        List list = (List) mo165991a(t11);
        if (list == null) {
            jSONWriter.mo10277g2();
            return;
        }
        boolean zM10329x0 = jSONWriter.m10329x0();
        if (zM10329x0 && (strM10260a1 = jSONWriter.m10260a1(this.f148900a, list)) != null) {
            jSONWriter.mo10298n2(strM10260a1);
            jSONWriter.m10253X0(list);
        } else {
            mo166067L(jSONWriter, false, list);
            if (zM10329x0) {
                jSONWriter.m10253X0(list);
            }
        }
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: q */
    public boolean mo165992q(JSONWriter jSONWriter, T t11) {
        List<String> list = (List) mo165991a(t11);
        JSONWriter.C3839a c3839aM10265c0 = jSONWriter.m10265c0();
        if (list == null) {
            if (((this.f148903d | c3839aM10265c0.m10358j()) & (JSONWriter.Feature.WriteNulls.mask | JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullListAsEmpty.mask)) != 0) {
                m166061B(jSONWriter);
                jSONWriter.mo10294m1();
                return true;
            }
            return false;
        }
        String strM10263b1 = jSONWriter.m10263b1(this, list);
        if (strM10263b1 != null) {
            m166061B(jSONWriter);
            jSONWriter.mo10298n2(strM10263b1);
            jSONWriter.m10253X0(list);
            return true;
        }
        if (this.f148956t == String.class) {
            mo166068M(jSONWriter, true, list);
        } else {
            mo166067L(jSONWriter, true, list);
        }
        jSONWriter.m10253X0(list);
        return true;
    }
}
