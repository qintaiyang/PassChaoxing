package kotlin.reflect.full;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nKAnnotatedElements.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KAnnotatedElements.kt\nkotlin/reflect/full/Java8RepeatableContainerLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,102:1\n1#2:103\n*E\n"})
/* renamed from: kotlin.reflect.full.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35729a {

    /* renamed from: a */
    @NotNull
    public static final C35729a f133782a = new C35729a();

    /* renamed from: b */
    @Nullable
    public static a f133783b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.full.a$a */
    public static final class a {

        /* renamed from: a */
        @Nullable
        public final Class<? extends Annotation> f133784a;

        /* renamed from: b */
        @Nullable
        public final Method f133785b;

        @Nullable
        /* renamed from: a */
        public final Class<? extends Annotation> m144880a() {
            return this.f133784a;
        }

        @Nullable
        /* renamed from: b */
        public final Method m144881b() {
            return this.f133785b;
        }

        public a(@Nullable Class<? extends Annotation> cls, @Nullable Method method) {
            this.f133784a = cls;
            this.f133785b = method;
        }
    }

    /* renamed from: a */
    public final a m144878a() throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("java.lang.annotation.Repeatable");
            C35645f0.m144274n(cls, "null cannot be cast to non-null type java.lang.Class<out kotlin.Annotation>");
            return new a(cls, cls.getMethod("value", null));
        } catch (ClassNotFoundException unused) {
            return new a(null, null);
        }
    }

    @Nullable
    /* renamed from: b */
    public final Class<? extends Annotation> m144879b(@NotNull Class<? extends Annotation> klass) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Annotation annotation;
        Method methodM144881b;
        C35645f0.m144276p(klass, "klass");
        a aVarM144878a = f133783b;
        if (aVarM144878a == null) {
            synchronized (this) {
                aVarM144878a = f133783b;
                if (aVarM144878a == null) {
                    aVarM144878a = f133782a.m144878a();
                    f133783b = aVarM144878a;
                }
            }
        }
        Class clsM144880a = aVarM144878a.m144880a();
        if (clsM144880a == null || (annotation = klass.getAnnotation(clsM144880a)) == null || (methodM144881b = aVarM144878a.m144881b()) == null) {
            return null;
        }
        Object objInvoke = methodM144881b.invoke(annotation, null);
        C35645f0.m144274n(objInvoke, "null cannot be cast to non-null type java.lang.Class<out kotlin.Annotation>");
        return (Class) objInvoke;
    }
}
