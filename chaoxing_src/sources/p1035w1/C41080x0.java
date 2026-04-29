package p1035w1;

import com.alibaba.fastjson2.JSONException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.x0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41080x0<T> extends AbstractC41056u0<T> {
    public C41080x0(String str, int i11, long j11, String str2, String str3, Method method, Class cls) {
        super(str, i11, j11, str2, str3, cls, null, method);
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: a */
    public Object mo165991a(T t11) {
        try {
            return this.f148908i.invoke(t11, null);
        } catch (IllegalAccessException e11) {
            e = e11;
            throw new JSONException("invoke getter method error, " + this.f148900a, e);
        } catch (IllegalArgumentException e12) {
            e = e12;
            throw new JSONException("invoke getter method error, " + this.f148900a, e);
        } catch (InvocationTargetException e13) {
            e = e13;
            Throwable cause = e.getCause();
            String str = "invoke getter method error, " + this.f148900a;
            if (cause != null) {
                e = cause;
            }
            throw new JSONException(str, e);
        }
    }
}
