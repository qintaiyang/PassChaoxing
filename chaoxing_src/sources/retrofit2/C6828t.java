package retrofit2;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6828t {

    /* renamed from: a */
    public final Class<?> f20504a;

    /* renamed from: b */
    @Nullable
    public final Object f20505b;

    /* renamed from: c */
    public final Method f20506c;

    /* renamed from: d */
    public final List<?> f20507d;

    /* renamed from: d */
    public static <T> C6828t m22360d(Class<T> cls, T t9, Method method, List<?> list) {
        Objects.requireNonNull(cls, "service == null");
        Objects.requireNonNull(t9, "instance == null");
        Objects.requireNonNull(method, "method == null");
        Objects.requireNonNull(list, "arguments == null");
        return new C6828t(cls, t9, method, new ArrayList(list));
    }

    @Deprecated
    /* renamed from: e */
    public static C6828t m22361e(Method method, List<?> list) {
        Objects.requireNonNull(method, "method == null");
        Objects.requireNonNull(list, "arguments == null");
        return new C6828t(method.getDeclaringClass(), null, method, new ArrayList(list));
    }

    /* renamed from: a */
    public List<?> m22362a() {
        return this.f20507d;
    }

    @Nullable
    /* renamed from: b */
    public Object m22363b() {
        return this.f20505b;
    }

    /* renamed from: c */
    public Method m22364c() {
        return this.f20506c;
    }

    /* renamed from: f */
    public Class<?> m22365f() {
        return this.f20504a;
    }

    public String toString() {
        return String.format("%s.%s() %s", this.f20504a.getName(), this.f20506c.getName(), this.f20507d);
    }

    public C6828t(Class<?> cls, @Nullable Object obj, Method method, List<?> list) {
        this.f20504a = cls;
        this.f20505b = obj;
        this.f20506c = method;
        this.f20507d = Collections.unmodifiableList(list);
    }
}
