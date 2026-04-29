package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35929b {

    /* renamed from: a */
    @NotNull
    public static final C35929b f134504a = new C35929b();

    /* renamed from: b */
    @Nullable
    public static a f134505b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.b$a */
    public static final class a {

        /* renamed from: a */
        @Nullable
        public final Method f134506a;

        /* renamed from: b */
        @Nullable
        public final Method f134507b;

        /* renamed from: c */
        @Nullable
        public final Method f134508c;

        /* renamed from: d */
        @Nullable
        public final Method f134509d;

        @Nullable
        /* renamed from: a */
        public final Method m145824a() {
            return this.f134507b;
        }

        @Nullable
        /* renamed from: b */
        public final Method m145825b() {
            return this.f134509d;
        }

        @Nullable
        /* renamed from: c */
        public final Method m145826c() {
            return this.f134508c;
        }

        @Nullable
        /* renamed from: d */
        public final Method m145827d() {
            return this.f134506a;
        }

        public a(@Nullable Method method, @Nullable Method method2, @Nullable Method method3, @Nullable Method method4) {
            this.f134506a = method;
            this.f134507b = method2;
            this.f134508c = method3;
            this.f134509d = method4;
        }
    }

    /* renamed from: a */
    public final a m145818a() {
        try {
            return new a(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null));
        } catch (NoSuchMethodException unused) {
            return new a(null, null, null, null);
        }
    }

    /* renamed from: b */
    public final a m145819b() {
        a aVar = f134505b;
        if (aVar != null) {
            return aVar;
        }
        a aVarM145818a = m145818a();
        f134505b = aVarM145818a;
        return aVarM145818a;
    }

    @Nullable
    /* renamed from: c */
    public final Class<?>[] m145820c(@NotNull Class<?> clazz) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C35645f0.m144276p(clazz, "clazz");
        Method methodM145824a = m145819b().m145824a();
        if (methodM145824a == null) {
            return null;
        }
        Object objInvoke = methodM145824a.invoke(clazz, null);
        C35645f0.m144274n(objInvoke, "null cannot be cast to non-null type kotlin.Array<java.lang.Class<*>>");
        return (Class[]) objInvoke;
    }

    @Nullable
    /* renamed from: d */
    public final Object[] m145821d(@NotNull Class<?> clazz) {
        C35645f0.m144276p(clazz, "clazz");
        Method methodM145825b = m145819b().m145825b();
        if (methodM145825b == null) {
            return null;
        }
        return (Object[]) methodM145825b.invoke(clazz, null);
    }

    @Nullable
    /* renamed from: e */
    public final Boolean m145822e(@NotNull Class<?> clazz) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C35645f0.m144276p(clazz, "clazz");
        Method methodM145826c = m145819b().m145826c();
        if (methodM145826c == null) {
            return null;
        }
        Object objInvoke = methodM145826c.invoke(clazz, null);
        C35645f0.m144274n(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
        return (Boolean) objInvoke;
    }

    @Nullable
    /* renamed from: f */
    public final Boolean m145823f(@NotNull Class<?> clazz) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C35645f0.m144276p(clazz, "clazz");
        Method methodM145827d = m145819b().m145827d();
        if (methodM145827d == null) {
            return null;
        }
        Object objInvoke = methodM145827d.invoke(clazz, null);
        C35645f0.m144274n(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
        return (Boolean) objInvoke;
    }
}
