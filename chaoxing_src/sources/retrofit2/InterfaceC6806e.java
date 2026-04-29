package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public interface InterfaceC6806e<R, T> {
    /* renamed from: a */
    Type mo22233a();

    /* renamed from: b */
    T mo22234b(InterfaceC6804d<R> interfaceC6804d);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.e$a */
    public static abstract class a {
        @Nullable
        /* renamed from: a */
        public abstract InterfaceC6806e<?, ?> mo22238a(Type type, Annotation[] annotationArr, C6809f0 c6809f0);

        /* renamed from: b */
        public static Type m22274b(int i9, ParameterizedType parameterizedType) {
            return C6817j0.m22335g(i9, parameterizedType);
        }

        /* renamed from: c */
        public static Class<?> m22275c(Type type) {
            return C6817j0.m22336h(type);
        }
    }
}
