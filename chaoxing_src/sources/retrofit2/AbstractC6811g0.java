package retrofit2;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import javax.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC6811g0<T> {
    @Nullable
    /* renamed from: a */
    public abstract T mo22319a(Object obj, Object[] objArr);

    /* renamed from: b */
    public static <T> AbstractC6811g0<T> m22318b(C6809f0 c6809f0, Class<?> cls, Method method) {
        C6805d0 c6805d0M22262b = C6805d0.m22262b(c6809f0, cls, method);
        Type genericReturnType = method.getGenericReturnType();
        if (!C6817j0.m22338j(genericReturnType)) {
            if (genericReturnType != Void.TYPE) {
                return AbstractC6827s.m22358f(c6809f0, method, c6805d0M22262b);
            }
            throw C6817j0.m22342n(method, "Service methods cannot return void.", new Object[0]);
        }
        throw C6817j0.m22342n(method, "Method return type must not include a type variable or wildcard: %s", genericReturnType);
    }
}
