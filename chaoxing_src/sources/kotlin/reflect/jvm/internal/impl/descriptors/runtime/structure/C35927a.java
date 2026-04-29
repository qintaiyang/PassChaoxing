package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35927a {

    /* renamed from: a */
    @NotNull
    public static final C35927a f134497a = new C35927a();

    /* renamed from: b */
    @Nullable
    public static a f134498b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.a$a */
    public static final class a {

        /* renamed from: a */
        @Nullable
        public final Method f134499a;

        /* renamed from: b */
        @Nullable
        public final Method f134500b;

        @Nullable
        /* renamed from: a */
        public final Method m145813a() {
            return this.f134500b;
        }

        @Nullable
        /* renamed from: b */
        public final Method m145814b() {
            return this.f134499a;
        }

        public a(@Nullable Method method, @Nullable Method method2) {
            this.f134499a = method;
            this.f134500b = method2;
        }
    }

    /* renamed from: b */
    public final a m145810b(Object obj) {
        a aVar = f134498b;
        if (aVar != null) {
            return aVar;
        }
        a aVarM145809a = m145809a(obj);
        f134498b = aVarM145809a;
        return aVarM145809a;
    }

    @Nullable
    /* renamed from: c */
    public final Method m145811c(@NotNull Object recordComponent) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C35645f0.m144276p(recordComponent, "recordComponent");
        Method methodM145813a = m145810b(recordComponent).m145813a();
        if (methodM145813a == null) {
            return null;
        }
        Object objInvoke = methodM145813a.invoke(recordComponent, null);
        C35645f0.m144274n(objInvoke, "null cannot be cast to non-null type java.lang.reflect.Method");
        return (Method) objInvoke;
    }

    @Nullable
    /* renamed from: d */
    public final Class<?> m145812d(@NotNull Object recordComponent) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C35645f0.m144276p(recordComponent, "recordComponent");
        Method methodM145814b = m145810b(recordComponent).m145814b();
        if (methodM145814b == null) {
            return null;
        }
        Object objInvoke = methodM145814b.invoke(recordComponent, null);
        C35645f0.m144274n(objInvoke, "null cannot be cast to non-null type java.lang.Class<*>");
        return (Class) objInvoke;
    }

    /* renamed from: a */
    public final a m145809a(Object obj) {
        Class<?> cls = obj.getClass();
        try {
            return new a(cls.getMethod("getType", null), cls.getMethod("getAccessor", null));
        } catch (NoSuchMethodException unused) {
            return new a(null, null);
        }
    }
}
