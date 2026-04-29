package p1035w1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41031r<T> extends AbstractC40927e<T> {
    public C41031r(String str, int i11, long j11, String str2, String str3, Method method, Class cls) {
        super(str, i11, j11, str2, str3, cls, cls, null, method);
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: a */
    public Object mo165991a(T t11) {
        try {
            return this.f148908i.invoke(t11, null);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e11) {
            throw new JSONException("invoke getter method error, " + this.f148900a, e11);
        }
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: P */
    public void mo165990P(JSONWriter jSONWriter, T t11) {
        Character ch2 = (Character) mo165991a(t11);
        if (ch2 == null) {
            jSONWriter.mo10277g2();
        } else {
            jSONWriter.mo10320u1(ch2.charValue());
        }
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: q */
    public boolean mo165992q(JSONWriter jSONWriter, T t11) {
        Character ch2 = (Character) mo165991a(t11);
        if (ch2 == null) {
            return false;
        }
        m166061B(jSONWriter);
        jSONWriter.mo10320u1(ch2.charValue());
        return true;
    }
}
