package s80;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.C6809f0;
import retrofit2.InterfaceC6814i;
import s80.C7224b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s80.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7225c extends InterfaceC6814i.a {
    /* renamed from: f */
    public static C7225c m24184f() {
        return new C7225c();
    }

    @Override // retrofit2.InterfaceC6814i.a
    @Nullable
    /* renamed from: c */
    public InterfaceC6814i<?, RequestBody> mo21618c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C6809f0 c6809f0) {
        if (type == String.class || type == Boolean.TYPE || type == Boolean.class || type == Byte.TYPE || type == Byte.class || type == Character.TYPE || type == Character.class || type == Double.TYPE || type == Double.class || type == Float.TYPE || type == Float.class || type == Integer.TYPE || type == Integer.class || type == Long.TYPE || type == Long.class || type == Short.TYPE || type == Short.class) {
            return C7223a.f22650a;
        }
        return null;
    }

    @Override // retrofit2.InterfaceC6814i.a
    @Nullable
    /* renamed from: d */
    public InterfaceC6814i<ResponseBody, ?> mo21619d(Type type, Annotation[] annotationArr, C6809f0 c6809f0) {
        if (type == String.class) {
            return C7224b.i.f22660a;
        }
        if (type == Boolean.class || type == Boolean.TYPE) {
            return C7224b.a.f22652a;
        }
        if (type == Byte.class || type == Byte.TYPE) {
            return C7224b.b.f22653a;
        }
        if (type == Character.class || type == Character.TYPE) {
            return C7224b.c.f22654a;
        }
        if (type == Double.class || type == Double.TYPE) {
            return C7224b.d.f22655a;
        }
        if (type == Float.class || type == Float.TYPE) {
            return C7224b.e.f22656a;
        }
        if (type == Integer.class || type == Integer.TYPE) {
            return C7224b.f.f22657a;
        }
        if (type == Long.class || type == Long.TYPE) {
            return C7224b.g.f22658a;
        }
        if (type == Short.class || type == Short.TYPE) {
            return C7224b.h.f22659a;
        }
        return null;
    }
}
