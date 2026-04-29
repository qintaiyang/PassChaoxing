package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41023q<T> extends AbstractC41055u<T> {

    /* renamed from: E */
    public final Function<T, Calendar> f149140E;

    public C41023q(String str, int i11, long j11, String str2, String str3, Method method, Function<T, Calendar> function) {
        super(str, i11, j11, str2, str3, Calendar.class, Calendar.class, null, method);
        this.f149140E = function;
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: P */
    public void mo165990P(JSONWriter jSONWriter, T t11) {
        Calendar calendar = (Calendar) this.f149140E.apply(t11);
        if (calendar == null) {
            jSONWriter.mo10277g2();
        } else {
            m166086v(jSONWriter, false, calendar.getTimeInMillis());
        }
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: a */
    public Object mo165991a(T t11) {
        return this.f149140E.apply(t11);
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: q */
    public boolean mo165992q(JSONWriter jSONWriter, T t11) {
        Calendar calendar = (Calendar) this.f149140E.apply(t11);
        if (calendar != null) {
            mo166085u(jSONWriter, calendar.getTimeInMillis());
            return true;
        }
        if (((this.f148903d | jSONWriter.m10272f0()) & JSONWriter.Feature.WriteNulls.mask) == 0) {
            return false;
        }
        m166061B(jSONWriter);
        jSONWriter.mo10277g2();
        return true;
    }
}
