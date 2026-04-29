package p379w1;

import com.alibaba.fastjson2.JSONException;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7550l extends AbstractC7542k {
    public C7550l(String str, int i9, long j9, String str2, String str3, Field field, Class cls) {
        super(str, i9, j9, str2, str3, cls, cls, field, null);
    }

    /* renamed from: R */
    public Boolean m25063R(Object obj) {
        try {
            return Boolean.valueOf(this.f23250h.getBoolean(obj));
        } catch (IllegalAccessException e10) {
            throw new JSONException("get field error", e10);
        }
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: a */
    public Object mo24935a(Object obj) {
        try {
            return Boolean.valueOf(this.f23250h.getBoolean(obj));
        } catch (IllegalAccessException | IllegalArgumentException e10) {
            throw new JSONException("field.get error, " + this.f23243a, e10);
        }
    }
}
