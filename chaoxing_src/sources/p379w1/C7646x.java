package p379w1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7646x<T> extends AbstractC7622u<T> {
    public C7646x(String str, int i9, long j9, String str2, String str3, Class cls, Method method) {
        super(str, i9, j9, str2, str3, cls, cls, null, method);
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: a */
    public Object mo24935a(Object obj) {
        try {
            return this.f23251i.invoke(obj, null);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e10) {
            throw new JSONException("invoke getter method error, " + this.f23243a, e10);
        }
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: P */
    public void mo24934P(JSONWriter jSONWriter, T t9) {
        Date date = (Date) mo24935a(t9);
        if (date == null) {
            jSONWriter.mo6995g2();
        } else {
            m25030v(jSONWriter, false, date.getTime());
        }
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: q */
    public boolean mo24936q(JSONWriter jSONWriter, T t9) {
        Date date = (Date) mo24935a(t9);
        if (date == null) {
            if (((this.f23246d | jSONWriter.m6990f0()) & JSONWriter.Feature.WriteNulls.mask) != 0) {
                m25005B(jSONWriter);
                jSONWriter.mo6995g2();
                return true;
            }
            return false;
        }
        mo25029u(jSONWriter, date.getTime());
        return true;
    }
}
