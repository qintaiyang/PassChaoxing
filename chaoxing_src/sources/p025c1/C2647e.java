package p025c1;

import com.alibaba.fastjson2.JSONException;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c1.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2647e implements Function {

    /* renamed from: a */
    public final Byte f2063a;

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        if (obj == null) {
            return this.f2063a;
        }
        if (obj instanceof Boolean) {
            return Byte.valueOf(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (obj instanceof Number) {
            return Byte.valueOf(((Number) obj).byteValue());
        }
        throw new JSONException("can not cast to Byte " + obj.getClass());
    }

    public C2647e(Byte b2) {
        this.f2063a = b2;
    }
}
