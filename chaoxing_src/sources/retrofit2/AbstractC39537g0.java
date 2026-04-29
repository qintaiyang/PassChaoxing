package retrofit2;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import javax.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.g0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC39537g0<T> {
    @Nullable
    /* renamed from: a */
    public abstract T mo160450a(Object obj, Object[] objArr);

    /* renamed from: b */
    public static <T> AbstractC39537g0<T> m160449b(C39535f0 c39535f0, Class<?> cls, Method method) {
        C39531d0 c39531d0M160393b = C39531d0.m160393b(c39535f0, cls, method);
        Type genericReturnType = method.getGenericReturnType();
        if (!C39543j0.m160468j(genericReturnType)) {
            if (genericReturnType != Void.TYPE) {
                return AbstractC39553s.m160488f(c39535f0, method, c39531d0M160393b);
            }
            throw C39543j0.m160472n(method, "Service methods cannot return void.", new Object[0]);
        }
        throw C39543j0.m160472n(method, "Method return type must not include a type variable or wildcard: %s", genericReturnType);
    }
}
