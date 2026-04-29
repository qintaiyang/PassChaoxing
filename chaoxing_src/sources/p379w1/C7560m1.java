package p379w1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.m1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7560m1<T> extends AbstractC7622u<T> {
    /* JADX WARN: Illegal instructions before constructor call */
    public C7560m1(String str, int i9, long j9, String str2, String str3, Field field) {
        Class cls = Long.TYPE;
        super(str, i9, j9, str2, str3, cls, cls, field, null);
    }

    /* renamed from: T */
    public long m25068T(T t9) {
        try {
            return this.f23250h.getLong(t9);
        } catch (IllegalAccessException | IllegalArgumentException e10) {
            throw new JSONException("field.get error, " + this.f23243a, e10);
        }
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: P */
    public void mo24934P(JSONWriter jSONWriter, T t9) {
        m25030v(jSONWriter, false, m25068T(t9));
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: a */
    public Object mo24935a(T t9) {
        return Long.valueOf(m25068T(t9));
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: q */
    public boolean mo24936q(JSONWriter jSONWriter, T t9) {
        mo25029u(jSONWriter, m25068T(t9));
        return true;
    }
}
