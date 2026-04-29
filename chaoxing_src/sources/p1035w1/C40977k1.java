package p1035w1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.k1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40977k1<T> extends AbstractC40953h1<T> {
    public C40977k1(String str, Type type, int i11, long j11, String str2, String str3, Method method, Type type2, Class cls) {
        super(str, type, i11, j11, str2, str3, type2, cls, null, method);
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: q */
    public boolean mo165992q(JSONWriter jSONWriter, T t11) {
        try {
            List list = (List) mo165991a(t11);
            long jM10272f0 = this.f148903d | jSONWriter.m10272f0();
            if (list == null) {
                if ((jM10272f0 & (JSONWriter.Feature.WriteNulls.mask | JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullListAsEmpty.mask)) == 0) {
                    return false;
                }
                m166061B(jSONWriter);
                jSONWriter.mo10294m1();
                return true;
            }
            if ((jM10272f0 & JSONWriter.Feature.NotWriteEmptyArray.mask) != 0 && list.isEmpty()) {
                return false;
            }
            mo166067L(jSONWriter, true, list);
            return true;
        } catch (JSONException e11) {
            if (jSONWriter.m10316t0()) {
                return false;
            }
            throw e11;
        }
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: a */
    public Object mo165991a(Object obj) {
        try {
            return this.f148908i.invoke(obj, null);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e11) {
            throw new JSONException("invoke getter method error, " + this.f148900a, e11);
        }
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: P */
    public void mo165990P(JSONWriter jSONWriter, T t11) {
        List list = (List) mo165991a(t11);
        if (list == null) {
            jSONWriter.mo10277g2();
        } else {
            mo166067L(jSONWriter, false, list);
        }
    }
}
