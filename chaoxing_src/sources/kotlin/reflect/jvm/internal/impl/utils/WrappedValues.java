package kotlin.reflect.jvm.internal.impl.utils;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class WrappedValues {

    /* renamed from: a */
    public static final Object f136255a = new C36549a();

    /* renamed from: b */
    public static volatile boolean f136256b = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class WrappedProcessCanceledException extends RuntimeException {
        public WrappedProcessCanceledException(Throwable th2) {
            super("Rethrow stored exception", th2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.utils.WrappedValues$a */
    public static class C36549a {
        public String toString() {
            return "NULL_VALUE";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.utils.WrappedValues$b */
    public static final class C36550b {

        /* renamed from: a */
        public final Throwable f136257a;

        public /* synthetic */ C36550b(Throwable th2, C36549a c36549a) {
            this(th2);
        }

        /* renamed from: a */
        public static /* synthetic */ void m149110a(int i11) {
            String str = i11 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i11 != 1 ? 3 : 2];
            if (i11 != 1) {
                objArr[0] = "throwable";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues$ThrowableWrapper";
            }
            if (i11 != 1) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues$ThrowableWrapper";
            } else {
                objArr[1] = "getThrowable";
            }
            if (i11 != 1) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i11 == 1) {
                throw new IllegalStateException(str2);
            }
        }

        public C36550b(@NotNull Throwable th2) {
            if (th2 == null) {
                m149110a(0);
            }
            this.f136257a = th2;
        }

        @NotNull
        /* renamed from: b */
        public Throwable m149111b() {
            Throwable th2 = this.f136257a;
            if (th2 == null) {
                m149110a(1);
            }
            return th2;
        }

        public String toString() {
            return this.f136257a.toString();
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m149104a(int i11) {
        String str = (i11 == 1 || i11 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 1 || i11 == 2) ? 2 : 3];
        if (i11 == 1 || i11 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues";
        } else if (i11 != 3) {
            objArr[0] = "value";
        } else {
            objArr[0] = "throwable";
        }
        if (i11 == 1 || i11 == 2) {
            objArr[1] = "escapeNull";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues";
        }
        if (i11 != 1 && i11 != 2) {
            if (i11 == 3) {
                objArr[2] = "escapeThrowable";
            } else if (i11 != 4) {
                objArr[2] = "unescapeNull";
            } else {
                objArr[2] = "unescapeExceptionOrNull";
            }
        }
        String str2 = String.format(str, objArr);
        if (i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @NotNull
    /* renamed from: b */
    public static <V> Object m149105b(@Nullable V v11) {
        if (v11 == null && (v11 = (V) f136255a) == null) {
            m149104a(1);
        }
        return v11;
    }

    @NotNull
    /* renamed from: c */
    public static Object m149106c(@NotNull Throwable th2) {
        if (th2 == null) {
            m149104a(3);
        }
        return new C36550b(th2, null);
    }

    @Nullable
    /* renamed from: d */
    public static <V> V m149107d(@NotNull Object obj) {
        if (obj == null) {
            m149104a(4);
        }
        return (V) m149108e(m149109f(obj));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    /* renamed from: e */
    public static <V> V m149108e(@NotNull Object obj) {
        if (obj == 0) {
            m149104a(0);
        }
        if (obj == f136255a) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    /* renamed from: f */
    public static <V> V m149109f(@Nullable Object obj) {
        if (!(obj instanceof C36550b)) {
            return obj;
        }
        Throwable thM149111b = ((C36550b) obj).m149111b();
        if (f136256b && C36554d.m149130a(thM149111b)) {
            throw new WrappedProcessCanceledException(thM149111b);
        }
        throw C36554d.m149131b(thM149111b);
    }
}
