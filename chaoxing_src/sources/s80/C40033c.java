package s80;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.C39535f0;
import retrofit2.InterfaceC39540i;
import s80.C40032b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s80.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C40033c extends InterfaceC39540i.a {
    /* renamed from: f */
    public static C40033c m162728f() {
        return new C40033c();
    }

    @Override // retrofit2.InterfaceC39540i.a
    @Nullable
    /* renamed from: c */
    public InterfaceC39540i<?, RequestBody> mo135153c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C39535f0 c39535f0) {
        if (type == String.class || type == Boolean.TYPE || type == Boolean.class || type == Byte.TYPE || type == Byte.class || type == Character.TYPE || type == Character.class || type == Double.TYPE || type == Double.class || type == Float.TYPE || type == Float.class || type == Integer.TYPE || type == Integer.class || type == Long.TYPE || type == Long.class || type == Short.TYPE || type == Short.class) {
            return C40031a.f145941a;
        }
        return null;
    }

    @Override // retrofit2.InterfaceC39540i.a
    @Nullable
    /* renamed from: d */
    public InterfaceC39540i<ResponseBody, ?> mo135154d(Type type, Annotation[] annotationArr, C39535f0 c39535f0) {
        if (type == String.class) {
            return C40032b.i.f145951a;
        }
        if (type == Boolean.class || type == Boolean.TYPE) {
            return C40032b.a.f145943a;
        }
        if (type == Byte.class || type == Byte.TYPE) {
            return C40032b.b.f145944a;
        }
        if (type == Character.class || type == Character.TYPE) {
            return C40032b.c.f145945a;
        }
        if (type == Double.class || type == Double.TYPE) {
            return C40032b.d.f145946a;
        }
        if (type == Float.class || type == Float.TYPE) {
            return C40032b.e.f145947a;
        }
        if (type == Integer.class || type == Integer.TYPE) {
            return C40032b.f.f145948a;
        }
        if (type == Long.class || type == Long.TYPE) {
            return C40032b.g.f145949a;
        }
        if (type == Short.class || type == Short.TYPE) {
            return C40032b.h.f145950a;
        }
        return null;
    }
}
