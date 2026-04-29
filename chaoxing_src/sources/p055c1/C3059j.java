package p055c1;

import com.alibaba.fastjson2.JSONException;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c1.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3059j implements Function {

    /* renamed from: a */
    public final Number f3435a;

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        if (obj == null) {
            return this.f3435a;
        }
        if (obj instanceof Boolean) {
            return Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
        }
        if (obj instanceof Number) {
            return obj;
        }
        throw new JSONException("can not cast to Number " + obj.getClass());
    }

    public C3059j(Number number) {
        this.f3435a = number;
    }
}
