package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public interface InterfaceC39532e<R, T> {
    /* renamed from: a */
    Type mo135157a();

    /* renamed from: b */
    T mo135158b(InterfaceC39530d<R> interfaceC39530d);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.e$a */
    public static abstract class a {
        @Nullable
        /* renamed from: a */
        public abstract InterfaceC39532e<?, ?> mo135165a(Type type, Annotation[] annotationArr, C39535f0 c39535f0);

        /* renamed from: b */
        public static Type m160405b(int i11, ParameterizedType parameterizedType) {
            return C39543j0.m160465g(i11, parameterizedType);
        }

        /* renamed from: c */
        public static Class<?> m160406c(Type type) {
            return C39543j0.m160466h(type);
        }
    }
}
