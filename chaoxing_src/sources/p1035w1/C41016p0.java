package p1035w1;

import com.alibaba.fastjson2.JSONException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.p0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41016p0<T> extends AbstractC40992m0<T> {
    public C41016p0(String str, int i11, long j11, String str2, String str3, Method method, Class cls) {
        super(str, i11, j11, str2, str3, cls, cls, null, method);
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: a */
    public Object mo165991a(T t11) {
        try {
            return this.f148908i.invoke(t11, null);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e11) {
            throw new JSONException("invoke getter method error, " + this.f148900a, e11);
        }
    }
}
