package p379w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Method;
import java.util.function.Function;
import p408z0.C7865c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.z1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7664z1<T> extends AbstractC7494e<T> {

    /* renamed from: t */
    public Function<T, String> f23580t;

    /* renamed from: u */
    public final boolean f23581u;

    /* renamed from: v */
    public final boolean f23582v;

    /* renamed from: w */
    public final boolean f23583w;

    @Override // p379w1.AbstractC7494e
    /* renamed from: q */
    public boolean mo24936q(JSONWriter jSONWriter, T t9) {
        try {
            String strTrim = (String) this.f23580t.apply(t9);
            if (strTrim == null && ((this.f23246d | jSONWriter.m6990f0()) & (JSONWriter.Feature.WriteNulls.mask | JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullStringAsEmpty.mask)) == 0) {
                return false;
            }
            m25005B(jSONWriter);
            if (strTrim == null && (this.f23246d & (JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullStringAsEmpty.mask)) != 0) {
                jSONWriter.mo7023p2("");
                return true;
            }
            if (this.f23582v && strTrim != null) {
                strTrim = strTrim.trim();
            }
            if (this.f23581u && jSONWriter.mo7044w0()) {
                jSONWriter.mo7036t2(strTrim);
            } else if (this.f23583w) {
                jSONWriter.mo7007k2(strTrim);
            } else {
                jSONWriter.mo7023p2(strTrim);
            }
            return true;
        } catch (RuntimeException e10) {
            if (jSONWriter.m7034t0()) {
                return false;
            }
            throw e10;
        }
    }

    public C7664z1(String str, int i9, long j9, String str2, String str3, Method method, Function<T, String> function) {
        super(str, i9, j9, str2, str3, String.class, String.class, null, method);
        this.f23580t = function;
        this.f23581u = "symbol".equals(str2);
        this.f23582v = "trim".equals(str2);
        this.f23583w = (C7865c.f24530q & j9) != 0;
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: P */
    public void mo24934P(JSONWriter jSONWriter, T t9) {
        String strTrim = (String) this.f23580t.apply(t9);
        if (this.f23582v && strTrim != null) {
            strTrim = strTrim.trim();
        }
        if (this.f23581u && jSONWriter.mo7044w0()) {
            jSONWriter.mo7036t2(strTrim);
        } else if (this.f23583w) {
            jSONWriter.mo7007k2(strTrim);
        } else {
            jSONWriter.mo7023p2(strTrim);
        }
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: a */
    public Object mo24935a(T t9) {
        return this.f23580t.apply(t9);
    }
}
