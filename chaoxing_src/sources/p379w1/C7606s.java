package p379w1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7606s<T> extends AbstractC7494e<T> {
    /* JADX WARN: Illegal instructions before constructor call */
    public C7606s(String str, int i9, String str2, String str3, Field field) {
        Class cls = Character.TYPE;
        super(str, i9, 0L, str2, str3, cls, cls, field, null);
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: a */
    public Object mo24935a(Object obj) {
        try {
            return Character.valueOf(this.f23250h.getChar(obj));
        } catch (IllegalAccessException | IllegalArgumentException e10) {
            throw new JSONException("field.get error, " + this.f23243a, e10);
        }
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: P */
    public void mo24934P(JSONWriter jSONWriter, Object obj) {
        jSONWriter.mo7038u1(((Character) mo24935a(obj)).charValue());
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: q */
    public boolean mo24936q(JSONWriter jSONWriter, T t9) {
        char cCharValue = ((Character) mo24935a(t9)).charValue();
        m25005B(jSONWriter);
        jSONWriter.mo7038u1(cCharValue);
        return true;
    }
}
