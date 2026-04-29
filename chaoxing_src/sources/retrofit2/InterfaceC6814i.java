package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public interface InterfaceC6814i<F, T> {
    @Nullable
    /* renamed from: b */
    T mo15864b(F f10) throws IOException;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.i$a */
    public static abstract class a {
        @Nullable
        /* renamed from: c */
        public InterfaceC6814i<?, RequestBody> mo21618c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C6809f0 c6809f0) {
            return null;
        }

        @Nullable
        /* renamed from: d */
        public InterfaceC6814i<ResponseBody, ?> mo21619d(Type type, Annotation[] annotationArr, C6809f0 c6809f0) {
            return null;
        }

        @Nullable
        /* renamed from: e */
        public InterfaceC6814i<?, String> mo22324e(Type type, Annotation[] annotationArr, C6809f0 c6809f0) {
            return null;
        }

        /* renamed from: a */
        public static Type m22322a(int i9, ParameterizedType parameterizedType) {
            return C6817j0.m22335g(i9, parameterizedType);
        }

        /* renamed from: b */
        public static Class<?> m22323b(Type type) {
            return C6817j0.m22336h(type);
        }
    }
}
