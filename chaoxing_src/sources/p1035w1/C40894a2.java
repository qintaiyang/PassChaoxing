package p1035w1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.a2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40894a2<T> extends AbstractC40927e<T> {
    @Override // p1035w1.AbstractC40927e
    /* renamed from: q */
    public boolean mo165992q(JSONWriter jSONWriter, T t11) {
        try {
            String strTrim = (String) mo165991a(t11);
            if (strTrim == null && ((this.f148903d | jSONWriter.m10272f0()) & (JSONWriter.Feature.WriteNulls.mask | JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullStringAsEmpty.mask)) == 0) {
                return false;
            }
            if (this.f148916q && strTrim != null) {
                strTrim = strTrim.trim();
            }
            m166069N(jSONWriter, strTrim);
            return true;
        } catch (JSONException e11) {
            if (jSONWriter.m10316t0()) {
                return false;
            }
            throw e11;
        }
    }

    public C40894a2(String str, int i11, String str2, String str3, long j11, Method method) {
        super(str, i11, j11, str2, str3, String.class, String.class, null, method);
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
        String strTrim = (String) mo165991a(t11);
        if (this.f148916q && strTrim != null) {
            strTrim = strTrim.trim();
        }
        if (this.f148915p && jSONWriter.mo10326w0()) {
            jSONWriter.mo10318t2(strTrim);
        } else if (this.f148917r) {
            jSONWriter.mo10289k2(strTrim);
        } else {
            jSONWriter.mo10305p2(strTrim);
        }
    }
}
