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
public interface InterfaceC39540i<F, T> {
    @Nullable
    /* renamed from: b */
    T mo19124b(F f11) throws IOException;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.i$a */
    public static abstract class a {
        @Nullable
        /* renamed from: c */
        public InterfaceC39540i<?, RequestBody> mo135153c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C39535f0 c39535f0) {
            return null;
        }

        @Nullable
        /* renamed from: d */
        public InterfaceC39540i<ResponseBody, ?> mo135154d(Type type, Annotation[] annotationArr, C39535f0 c39535f0) {
            return null;
        }

        @Nullable
        /* renamed from: e */
        public InterfaceC39540i<?, String> mo140441e(Type type, Annotation[] annotationArr, C39535f0 c39535f0) {
            return null;
        }

        /* renamed from: a */
        public static Type m160453a(int i11, ParameterizedType parameterizedType) {
            return C39543j0.m160465g(i11, parameterizedType);
        }

        /* renamed from: b */
        public static Class<?> m160454b(Type type) {
            return C39543j0.m160466h(type);
        }
    }
}
