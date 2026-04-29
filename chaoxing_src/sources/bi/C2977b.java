package bi;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.List;
import org.json.JSONException;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bi.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2977b {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bi.b$a */
    public static class a<X> implements ParameterizedType {

        /* renamed from: a */
        public Class<?> f3145a;

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return new Type[]{this.f3145a};
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return List.class;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(Class<X> wrapped) {
            this.f3145a = wrapped;
        }
    }

    /* renamed from: a */
    public static <T> T m4394a(String str, Class<T> cls) throws JSONException {
        return (T) C41243d.m166798a().m107935r(str, cls);
    }

    /* renamed from: b */
    public static <T> List<T> m4395b(String json, Class<T> clazz) throws JSONException {
        return (List) C41243d.m166798a().m107936s(json, new a(clazz));
    }
}
