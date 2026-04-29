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
public final class C39554t {

    /* renamed from: a */
    public final Class<?> f143490a;

    /* renamed from: b */
    @Nullable
    public final Object f143491b;

    /* renamed from: c */
    public final Method f143492c;

    /* renamed from: d */
    public final List<?> f143493d;

    /* renamed from: d */
    public static <T> C39554t m160490d(Class<T> cls, T t11, Method method, List<?> list) {
        Objects.requireNonNull(cls, "service == null");
        Objects.requireNonNull(t11, "instance == null");
        Objects.requireNonNull(method, "method == null");
        Objects.requireNonNull(list, "arguments == null");
        return new C39554t(cls, t11, method, new ArrayList(list));
    }

    @Deprecated
    /* renamed from: e */
    public static C39554t m160491e(Method method, List<?> list) {
        Objects.requireNonNull(method, "method == null");
        Objects.requireNonNull(list, "arguments == null");
        return new C39554t(method.getDeclaringClass(), null, method, new ArrayList(list));
    }

    /* renamed from: a */
    public List<?> m160492a() {
        return this.f143493d;
    }

    @Nullable
    /* renamed from: b */
    public Object m160493b() {
        return this.f143491b;
    }

    /* renamed from: c */
    public Method m160494c() {
        return this.f143492c;
    }

    /* renamed from: f */
    public Class<?> m160495f() {
        return this.f143490a;
    }

    public String toString() {
        return String.format("%s.%s() %s", this.f143490a.getName(), this.f143492c.getName(), this.f143493d);
    }

    public C39554t(Class<?> cls, @Nullable Object obj, Method method, List<?> list) {
        this.f143490a = cls;
        this.f143491b = obj;
        this.f143492c = method;
        this.f143493d = Collections.unmodifiableList(list);
    }
}
