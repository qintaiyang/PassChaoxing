package kotlin.reflect.jvm.internal;

import java.lang.ref.SoftReference;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36564q {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.q$a */
    public static class a<T> extends c<T> implements InterfaceC39199a<T> {

        /* renamed from: b */
        public final InterfaceC39199a<T> f136287b;

        /* renamed from: c */
        public volatile SoftReference<Object> f136288c;

        /* renamed from: f */
        public static /* synthetic */ void m149195f(int i11) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal", "<init>"));
        }

        public a(@Nullable T t11, @NotNull InterfaceC39199a<T> interfaceC39199a) {
            if (interfaceC39199a == null) {
                m149195f(0);
            }
            this.f136288c = null;
            this.f136287b = interfaceC39199a;
            if (t11 != null) {
                this.f136288c = new SoftReference<>(m149197a(t11));
            }
        }

        @Override // kotlin.reflect.jvm.internal.C36564q.c, q50.InterfaceC39199a
        public T invoke() {
            Object obj;
            SoftReference<Object> softReference = this.f136288c;
            if (softReference != null && (obj = softReference.get()) != null) {
                return m149199e(obj);
            }
            T tInvoke = this.f136287b.invoke();
            this.f136288c = new SoftReference<>(m149197a(tInvoke));
            return tInvoke;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.q$b */
    public static class b<T> extends c<T> {

        /* renamed from: b */
        public final InterfaceC39199a<T> f136289b;

        /* renamed from: c */
        public volatile Object f136290c;

        /* renamed from: f */
        private static /* synthetic */ void m149196f(int i11) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties$LazyVal", "<init>"));
        }

        public b(@NotNull InterfaceC39199a<T> interfaceC39199a) {
            if (interfaceC39199a == null) {
                m149196f(0);
            }
            this.f136290c = null;
            this.f136289b = interfaceC39199a;
        }

        @Override // kotlin.reflect.jvm.internal.C36564q.c, q50.InterfaceC39199a
        public T invoke() {
            Object obj = this.f136290c;
            if (obj != null) {
                return m149199e(obj);
            }
            T tInvoke = this.f136289b.invoke();
            this.f136290c = m149197a(tInvoke);
            return tInvoke;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.q$c */
    public static abstract class c<T> {

        /* renamed from: a */
        public static final Object f136291a = new a();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.reflect.jvm.internal.q$c$a */
        public static class a {
        }

        public abstract T invoke();

        /* renamed from: a */
        public Object m149197a(T t11) {
            return t11 == null ? f136291a : t11;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: e */
        public T m149199e(Object obj) {
            if (obj == f136291a) {
                return null;
            }
            return obj;
        }

        /* renamed from: b */
        public final T m149198b(Object obj, Object obj2) {
            return invoke();
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m149191a(int i11) {
        Object[] objArr = new Object[3];
        objArr[0] = "initializer";
        objArr[1] = "kotlin/reflect/jvm/internal/ReflectProperties";
        if (i11 == 1 || i11 == 2) {
            objArr[2] = "lazySoft";
        } else {
            objArr[2] = "lazy";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @NotNull
    /* renamed from: b */
    public static <T> b<T> m149192b(@NotNull InterfaceC39199a<T> interfaceC39199a) {
        if (interfaceC39199a == null) {
            m149191a(0);
        }
        return new b<>(interfaceC39199a);
    }

    @NotNull
    /* renamed from: c */
    public static <T> a<T> m149193c(@Nullable T t11, @NotNull InterfaceC39199a<T> interfaceC39199a) {
        if (interfaceC39199a == null) {
            m149191a(1);
        }
        return new a<>(t11, interfaceC39199a);
    }

    @NotNull
    /* renamed from: d */
    public static <T> a<T> m149194d(@NotNull InterfaceC39199a<T> interfaceC39199a) {
        if (interfaceC39199a == null) {
            m149191a(2);
        }
        return m149193c(null, interfaceC39199a);
    }
}
