package p379w1;

import com.alibaba.fastjson2.JSONException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.x0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7647x0<T> extends AbstractC7623u0<T> {
    public C7647x0(String str, int i9, long j9, String str2, String str3, Method method, Class cls) {
        super(str, i9, j9, str2, str3, cls, null, method);
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: a */
    public Object mo24935a(T t9) {
        try {
            return this.f23251i.invoke(t9, null);
        } catch (IllegalAccessException e10) {
            e = e10;
            throw new JSONException("invoke getter method error, " + this.f23243a, e);
        } catch (IllegalArgumentException e11) {
            e = e11;
            throw new JSONException("invoke getter method error, " + this.f23243a, e);
        } catch (InvocationTargetException e12) {
            e = e12;
            Throwable cause = e.getCause();
            String str = "invoke getter method error, " + this.f23243a;
            if (cause != null) {
                e = cause;
            }
            throw new JSONException(str, e);
        }
    }
}
