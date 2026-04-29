package p379w1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.a2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7461a2<T> extends AbstractC7494e<T> {
    @Override // p379w1.AbstractC7494e
    /* renamed from: q */
    public boolean mo24936q(JSONWriter jSONWriter, T t9) {
        try {
            String strTrim = (String) mo24935a(t9);
            if (strTrim == null && ((this.f23246d | jSONWriter.m6990f0()) & (JSONWriter.Feature.WriteNulls.mask | JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullStringAsEmpty.mask)) == 0) {
                return false;
            }
            if (this.f23259q && strTrim != null) {
                strTrim = strTrim.trim();
            }
            m25013N(jSONWriter, strTrim);
            return true;
        } catch (JSONException e10) {
            if (jSONWriter.m7034t0()) {
                return false;
            }
            throw e10;
        }
    }

    public C7461a2(String str, int i9, String str2, String str3, long j9, Method method) {
        super(str, i9, j9, str2, str3, String.class, String.class, null, method);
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
        String strTrim = (String) mo24935a(t9);
        if (this.f23259q && strTrim != null) {
            strTrim = strTrim.trim();
        }
        if (this.f23258p && jSONWriter.mo7044w0()) {
            jSONWriter.mo7036t2(strTrim);
        } else if (this.f23260r) {
            jSONWriter.mo7007k2(strTrim);
        } else {
            jSONWriter.mo7023p2(strTrim);
        }
    }
}
