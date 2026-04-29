package p055c1;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import java.util.List;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c1.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3055f implements Function {

    /* renamed from: a */
    public final Double f3431a;

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        if (obj == null) {
            return this.f3431a;
        }
        if (obj instanceof Boolean) {
            return Double.valueOf(((Boolean) obj).booleanValue() ? 1.0d : 0.0d);
        }
        if (obj instanceof Number) {
            return Double.valueOf(((Number) obj).doubleValue());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            return str.isEmpty() ? this.f3431a : Double.valueOf(Double.parseDouble(str));
        }
        if (!(obj instanceof List)) {
            throw new JSONException("can not cast to Double " + obj.getClass());
        }
        List list = (List) obj;
        JSONArray jSONArray = new JSONArray(list.size());
        for (int i11 = 0; i11 < list.size(); i11++) {
            jSONArray.add(apply(list.get(i11)));
        }
        return jSONArray;
    }

    public C3055f(Double d11) {
        this.f3431a = d11;
    }
}
