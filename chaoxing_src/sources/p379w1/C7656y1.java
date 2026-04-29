package p379w1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.y1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7656y1<T> extends AbstractC7494e<T> {
    public C7656y1(String str, int i9, long j9, String str2, String str3, Field field) {
        super(str, i9, j9, str2, str3, String.class, String.class, field, null);
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: a */
    public Object mo24935a(Object obj) {
        try {
            return this.f23250h.get(obj);
        } catch (IllegalAccessException | IllegalArgumentException e10) {
            throw new JSONException("field.get error, " + this.f23243a, e10);
        }
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: P */
    public void mo24934P(JSONWriter jSONWriter, Object obj) {
        String strTrim = (String) mo24935a(obj);
        if (strTrim == null) {
            jSONWriter.mo6995g2();
            return;
        }
        if (this.f23259q) {
            strTrim = strTrim.trim();
        }
        if (this.f23260r) {
            jSONWriter.mo7007k2(strTrim);
        } else {
            jSONWriter.mo7023p2(strTrim);
        }
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: q */
    public boolean mo24936q(JSONWriter jSONWriter, T t9) {
        String strTrim = (String) mo24935a(t9);
        if (strTrim == null) {
            long jM6990f0 = this.f23246d | jSONWriter.m6990f0();
            long j9 = JSONWriter.Feature.WriteNulls.mask;
            long j10 = JSONWriter.Feature.NullAsDefaultValue.mask;
            long j11 = JSONWriter.Feature.WriteNullStringAsEmpty.mask;
            if (((j9 | j10 | j11) & jM6990f0) != 0 && (JSONWriter.Feature.NotWriteDefaultValue.mask & jM6990f0) == 0) {
                if (strTrim == null && (jM6990f0 & (j10 | j11)) != 0) {
                    m25005B(jSONWriter);
                    jSONWriter.mo7023p2("");
                    return true;
                }
            } else {
                return false;
            }
        }
        if (this.f23259q && strTrim != null) {
            strTrim = strTrim.trim();
        }
        m25005B(jSONWriter);
        if (this.f23258p && jSONWriter.mo7044w0()) {
            jSONWriter.mo7036t2(strTrim);
        } else if (this.f23260r) {
            jSONWriter.mo7007k2(strTrim);
        } else {
            jSONWriter.mo7023p2(strTrim);
        }
        return true;
    }
}
