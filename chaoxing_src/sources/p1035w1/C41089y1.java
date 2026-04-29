package p1035w1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.y1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41089y1<T> extends AbstractC40927e<T> {
    public C41089y1(String str, int i11, long j11, String str2, String str3, Field field) {
        super(str, i11, j11, str2, str3, String.class, String.class, field, null);
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: a */
    public Object mo165991a(Object obj) {
        try {
            return this.f148907h.get(obj);
        } catch (IllegalAccessException | IllegalArgumentException e11) {
            throw new JSONException("field.get error, " + this.f148900a, e11);
        }
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: P */
    public void mo165990P(JSONWriter jSONWriter, Object obj) {
        String strTrim = (String) mo165991a(obj);
        if (strTrim == null) {
            jSONWriter.mo10277g2();
            return;
        }
        if (this.f148916q) {
            strTrim = strTrim.trim();
        }
        if (this.f148917r) {
            jSONWriter.mo10289k2(strTrim);
        } else {
            jSONWriter.mo10305p2(strTrim);
        }
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: q */
    public boolean mo165992q(JSONWriter jSONWriter, T t11) {
        String strTrim = (String) mo165991a(t11);
        if (strTrim == null) {
            long jM10272f0 = this.f148903d | jSONWriter.m10272f0();
            long j11 = JSONWriter.Feature.WriteNulls.mask;
            long j12 = JSONWriter.Feature.NullAsDefaultValue.mask;
            long j13 = JSONWriter.Feature.WriteNullStringAsEmpty.mask;
            if (((j11 | j12 | j13) & jM10272f0) != 0 && (JSONWriter.Feature.NotWriteDefaultValue.mask & jM10272f0) == 0) {
                if (strTrim == null && (jM10272f0 & (j12 | j13)) != 0) {
                    m166061B(jSONWriter);
                    jSONWriter.mo10305p2("");
                    return true;
                }
            } else {
                return false;
            }
        }
        if (this.f148916q && strTrim != null) {
            strTrim = strTrim.trim();
        }
        m166061B(jSONWriter);
        if (this.f148915p && jSONWriter.mo10326w0()) {
            jSONWriter.mo10318t2(strTrim);
        } else if (this.f148917r) {
            jSONWriter.mo10289k2(strTrim);
        } else {
            jSONWriter.mo10305p2(strTrim);
        }
        return true;
    }
}
