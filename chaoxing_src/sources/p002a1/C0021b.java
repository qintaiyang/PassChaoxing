package p002a1;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import p1141z0.C41821c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a1.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0021b {

    /* renamed from: a */
    public final Class f84a;

    /* renamed from: b */
    public final Method f85b;

    /* renamed from: c */
    public final Field f86c;

    /* renamed from: d */
    public final String f87d;

    /* renamed from: e */
    public final String f88e;

    /* renamed from: f */
    public final Class f89f;

    /* renamed from: g */
    public final Type f90g;

    /* renamed from: h */
    public final long f91h;

    /* renamed from: i */
    public final String f92i;

    /* renamed from: a */
    public <T extends Annotation> T m91a(Class<T> cls) {
        Field field;
        Method method = this.f85b;
        T t11 = method != null ? (T) method.getAnnotation(cls) : null;
        return (t11 != null || (field = this.f86c) == null) ? t11 : (T) field.getAnnotation(cls);
    }

    /* renamed from: b */
    public Class<?> m92b() {
        return this.f84a;
    }

    /* renamed from: c */
    public long m93c() {
        return this.f91h;
    }

    /* renamed from: d */
    public Field m94d() {
        return this.f86c;
    }

    /* renamed from: e */
    public Class<?> m95e() {
        return this.f89f;
    }

    /* renamed from: f */
    public Type m96f() {
        return this.f90g;
    }

    /* renamed from: g */
    public String m97g() {
        return this.f92i;
    }

    /* renamed from: h */
    public String m98h() {
        return this.f88e;
    }

    /* renamed from: i */
    public Method m99i() {
        return this.f85b;
    }

    /* renamed from: j */
    public String m100j() {
        return this.f87d;
    }

    /* renamed from: k */
    public boolean m101k() {
        return (this.f91h & C41821c.f151790q) != 0;
    }

    public C0021b(Class cls, Method method, Field field, String str, String str2, Class cls2, Type type, long j11, String str3) {
        this.f84a = cls;
        this.f85b = method;
        this.f86c = field;
        this.f87d = str;
        this.f88e = str2;
        this.f89f = cls2;
        this.f90g = type;
        this.f91h = j11;
        this.f92i = str3;
    }
}
