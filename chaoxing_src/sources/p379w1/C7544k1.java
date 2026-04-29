package p379w1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.k1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7544k1<T> extends AbstractC7520h1<T> {
    public C7544k1(String str, Type type, int i9, long j9, String str2, String str3, Method method, Type type2, Class cls) {
        super(str, type, i9, j9, str2, str3, type2, cls, null, method);
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: q */
    public boolean mo24936q(JSONWriter jSONWriter, T t9) {
        try {
            List list = (List) mo24935a(t9);
            long jM6990f0 = this.f23246d | jSONWriter.m6990f0();
            if (list == null) {
                if ((jM6990f0 & (JSONWriter.Feature.WriteNulls.mask | JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullListAsEmpty.mask)) == 0) {
                    return false;
                }
                m25005B(jSONWriter);
                jSONWriter.mo7012m1();
                return true;
            }
            if ((jM6990f0 & JSONWriter.Feature.NotWriteEmptyArray.mask) != 0 && list.isEmpty()) {
                return false;
            }
            mo25011L(jSONWriter, true, list);
            return true;
        } catch (JSONException e10) {
            if (jSONWriter.m7034t0()) {
                return false;
            }
            throw e10;
        }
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
        List list = (List) mo24935a(t9);
        if (list == null) {
            jSONWriter.mo6995g2();
        } else {
            mo25011L(jSONWriter, false, list);
        }
    }
}
