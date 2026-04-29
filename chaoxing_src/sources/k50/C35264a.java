package k50;

import j50.C35070m;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import kotlin.collections.C35407q;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k50.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35264a extends C35070m {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nJDK7PlatformImplementations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JDK7PlatformImplementations.kt\nkotlin/internal/jdk7/JDK7PlatformImplementations$ReflectSdkVersion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,38:1\n1#2:39\n*E\n"})
    /* renamed from: k50.a$a */
    public static final class a {

        /* renamed from: a */
        @NotNull
        public static final a f133178a = new a();

        /* renamed from: b */
        @InterfaceC38922g
        @Nullable
        public static final Integer f133179b;

        static {
            Object obj;
            Integer num = null;
            try {
                obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
            } catch (Throwable unused) {
            }
            Integer num2 = obj instanceof Integer ? (Integer) obj : null;
            if (num2 != null && num2.intValue() > 0) {
                num = num2;
            }
            f133179b = num;
        }
    }

    /* renamed from: f */
    private final boolean m140344f(int i11) {
        Integer num = a.f133179b;
        return num == null || num.intValue() >= i11;
    }

    @Override // j50.C35070m
    /* renamed from: a */
    public void mo139109a(@NotNull Throwable cause, @NotNull Throwable exception) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C35645f0.m144276p(cause, "cause");
        C35645f0.m144276p(exception, "exception");
        if (m140344f(19)) {
            cause.addSuppressed(exception);
        } else {
            super.mo139109a(cause, exception);
        }
    }

    @Override // j50.C35070m
    @NotNull
    /* renamed from: d */
    public List<Throwable> mo139112d(@NotNull Throwable exception) {
        C35645f0.m144276p(exception, "exception");
        if (!m140344f(19)) {
            return super.mo139112d(exception);
        }
        Throwable[] suppressed = exception.getSuppressed();
        C35645f0.m144275o(suppressed, "getSuppressed(...)");
        return C35407q.m143078t(suppressed);
    }
}
