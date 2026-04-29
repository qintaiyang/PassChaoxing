package ge;

import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import okhttp3.ResponseBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: ge.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractC33340c<T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ge.c$a */
    public class a implements ParameterizedType {

        /* renamed from: a */
        public final /* synthetic */ Type[] f127880a;

        /* renamed from: b */
        public final /* synthetic */ Class f127881b;

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        public a(final Type[] val$types, final Class val$clazz) {
            this.f127880a = val$types;
            this.f127881b = val$clazz;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.f127880a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f127881b;
        }
    }

    /* renamed from: a */
    public abstract T mo879a(ResponseBody body) throws IOException;

    /* renamed from: b */
    public static ParameterizedType m135151b(final Class clazz, final Type... types) {
        return new a(types, clazz);
    }
}
