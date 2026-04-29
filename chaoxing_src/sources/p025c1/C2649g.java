package p025c1;

import com.alibaba.fastjson2.JSONException;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c1.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2649g implements Function {

    /* renamed from: a */
    public final Float f2065a;

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        if (obj == null) {
            return this.f2065a;
        }
        if (obj instanceof Boolean) {
            return Float.valueOf(((Boolean) obj).booleanValue() ? 1.0f : 0.0f);
        }
        if (obj instanceof Number) {
            return Float.valueOf(((Number) obj).floatValue());
        }
        throw new JSONException("can not cast to Float " + obj.getClass());
    }

    public C2649g(Float f10) {
        this.f2065a = f10;
    }
}
