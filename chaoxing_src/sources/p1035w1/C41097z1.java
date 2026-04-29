package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Method;
import java.util.function.Function;
import p1141z0.C41821c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.z1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41097z1<T> extends AbstractC40927e<T> {

    /* renamed from: t */
    public Function<T, String> f149237t;

    /* renamed from: u */
    public final boolean f149238u;

    /* renamed from: v */
    public final boolean f149239v;

    /* renamed from: w */
    public final boolean f149240w;

    @Override // p1035w1.AbstractC40927e
    /* renamed from: q */
    public boolean mo165992q(JSONWriter jSONWriter, T t11) {
        try {
            String strTrim = (String) this.f149237t.apply(t11);
            if (strTrim == null && ((this.f148903d | jSONWriter.m10272f0()) & (JSONWriter.Feature.WriteNulls.mask | JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullStringAsEmpty.mask)) == 0) {
                return false;
            }
            m166061B(jSONWriter);
            if (strTrim == null && (this.f148903d & (JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullStringAsEmpty.mask)) != 0) {
                jSONWriter.mo10305p2("");
                return true;
            }
            if (this.f149239v && strTrim != null) {
                strTrim = strTrim.trim();
            }
            if (this.f149238u && jSONWriter.mo10326w0()) {
                jSONWriter.mo10318t2(strTrim);
            } else if (this.f149240w) {
                jSONWriter.mo10289k2(strTrim);
            } else {
                jSONWriter.mo10305p2(strTrim);
            }
            return true;
        } catch (RuntimeException e11) {
            if (jSONWriter.m10316t0()) {
                return false;
            }
            throw e11;
        }
    }

    public C41097z1(String str, int i11, long j11, String str2, String str3, Method method, Function<T, String> function) {
        super(str, i11, j11, str2, str3, String.class, String.class, null, method);
        this.f149237t = function;
        this.f149238u = "symbol".equals(str2);
        this.f149239v = "trim".equals(str2);
        this.f149240w = (C41821c.f151790q & j11) != 0;
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: P */
    public void mo165990P(JSONWriter jSONWriter, T t11) {
        String strTrim = (String) this.f149237t.apply(t11);
        if (this.f149239v && strTrim != null) {
            strTrim = strTrim.trim();
        }
        if (this.f149238u && jSONWriter.mo10326w0()) {
            jSONWriter.mo10318t2(strTrim);
        } else if (this.f149240w) {
            jSONWriter.mo10289k2(strTrim);
        } else {
            jSONWriter.mo10305p2(strTrim);
        }
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: a */
    public Object mo165991a(T t11) {
        return this.f149237t.apply(t11);
    }
}
