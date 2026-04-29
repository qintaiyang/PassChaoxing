package p1035w1;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41039s<T> extends AbstractC40927e<T> {
    /* JADX WARN: Illegal instructions before constructor call */
    public C41039s(String str, int i11, String str2, String str3, Field field) {
        Class cls = Character.TYPE;
        super(str, i11, 0L, str2, str3, cls, cls, field, null);
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: a */
    public Object mo165991a(Object obj) {
        try {
            return Character.valueOf(this.f148907h.getChar(obj));
        } catch (IllegalAccessException | IllegalArgumentException e11) {
            throw new JSONException("field.get error, " + this.f148900a, e11);
        }
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: P */
    public void mo165990P(JSONWriter jSONWriter, Object obj) {
        jSONWriter.mo10320u1(((Character) mo165991a(obj)).charValue());
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: q */
    public boolean mo165992q(JSONWriter jSONWriter, T t11) {
        char cCharValue = ((Character) mo165991a(t11)).charValue();
        m166061B(jSONWriter);
        jSONWriter.mo10320u1(cCharValue);
        return true;
    }
}
