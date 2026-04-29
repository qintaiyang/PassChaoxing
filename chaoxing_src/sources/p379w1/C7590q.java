package p379w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7590q<T> extends AbstractC7622u<T> {

    /* renamed from: E */
    public final Function<T, Calendar> f23483E;

    public C7590q(String str, int i9, long j9, String str2, String str3, Method method, Function<T, Calendar> function) {
        super(str, i9, j9, str2, str3, Calendar.class, Calendar.class, null, method);
        this.f23483E = function;
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: P */
    public void mo24934P(JSONWriter jSONWriter, T t9) {
        Calendar calendar = (Calendar) this.f23483E.apply(t9);
        if (calendar == null) {
            jSONWriter.mo6995g2();
        } else {
            m25030v(jSONWriter, false, calendar.getTimeInMillis());
        }
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: a */
    public Object mo24935a(T t9) {
        return this.f23483E.apply(t9);
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: q */
    public boolean mo24936q(JSONWriter jSONWriter, T t9) {
        Calendar calendar = (Calendar) this.f23483E.apply(t9);
        if (calendar != null) {
            mo25029u(jSONWriter, calendar.getTimeInMillis());
            return true;
        }
        if (((this.f23246d | jSONWriter.m6990f0()) & JSONWriter.Feature.WriteNulls.mask) == 0) {
            return false;
        }
        m25005B(jSONWriter);
        jSONWriter.mo6995g2();
        return true;
    }
}
