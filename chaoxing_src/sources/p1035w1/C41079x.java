package p1035w1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41079x<T> extends AbstractC41055u<T> {
    public C41079x(String str, int i11, long j11, String str2, String str3, Class cls, Method method) {
        super(str, i11, j11, str2, str3, cls, cls, null, method);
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
        Date date = (Date) mo165991a(t11);
        if (date == null) {
            jSONWriter.mo10277g2();
        } else {
            m166086v(jSONWriter, false, date.getTime());
        }
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: q */
    public boolean mo165992q(JSONWriter jSONWriter, T t11) {
        Date date = (Date) mo165991a(t11);
        if (date == null) {
            if (((this.f148903d | jSONWriter.m10272f0()) & JSONWriter.Feature.WriteNulls.mask) != 0) {
                m166061B(jSONWriter);
                jSONWriter.mo10277g2();
                return true;
            }
            return false;
        }
        mo166085u(jSONWriter, date.getTime());
        return true;
    }
}
