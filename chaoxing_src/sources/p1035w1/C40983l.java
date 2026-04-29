package p1035w1;

import com.alibaba.fastjson2.JSONException;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40983l extends AbstractC40975k {
    public C40983l(String str, int i11, long j11, String str2, String str3, Field field, Class cls) {
        super(str, i11, j11, str2, str3, cls, cls, field, null);
    }

    /* renamed from: R */
    public Boolean m166119R(Object obj) {
        try {
            return Boolean.valueOf(this.f148907h.getBoolean(obj));
        } catch (IllegalAccessException e11) {
            throw new JSONException("get field error", e11);
        }
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: a */
    public Object mo165991a(Object obj) {
        try {
            return Boolean.valueOf(this.f148907h.getBoolean(obj));
        } catch (IllegalAccessException | IllegalArgumentException e11) {
            throw new JSONException("field.get error, " + this.f148900a, e11);
        }
    }
}
