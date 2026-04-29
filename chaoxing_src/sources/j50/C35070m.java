package j50;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.regex.MatchResult;
import kotlin.collections.C35340a0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35407q;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.random.C35716b;
import kotlin.random.Random;
import kotlin.text.C36681m;
import kotlin.time.InterfaceC36718e;
import kotlin.time.InterfaceC36729n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nPlatformImplementations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformImplementations.kt\nkotlin/internal/PlatformImplementations\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,86:1\n1#2:87\n*E\n"})
/* renamed from: j50.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35070m {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nPlatformImplementations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformImplementations.kt\nkotlin/internal/PlatformImplementations$ReflectThrowable\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,86:1\n1#2:87\n*E\n"})
    /* renamed from: j50.m$a */
    public static final class a {

        /* renamed from: a */
        @NotNull
        public static final a f132553a = new a();

        /* renamed from: b */
        @InterfaceC38922g
        @Nullable
        public static final Method f132554b;

        /* renamed from: c */
        @InterfaceC38922g
        @Nullable
        public static final Method f132555c;

        static {
            Method method;
            Method method2;
            Method[] methods = Throwable.class.getMethods();
            C35645f0.m144273m(methods);
            int length = methods.length;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                method = null;
                if (i12 >= length) {
                    method2 = null;
                    break;
                }
                method2 = methods[i12];
                if (C35645f0.m144267g(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    C35645f0.m144275o(parameterTypes, "getParameterTypes(...)");
                    if (C35645f0.m144267g(C35340a0.m141120Lt(parameterTypes), Throwable.class)) {
                        break;
                    }
                }
                i12++;
            }
            f132554b = method2;
            int length2 = methods.length;
            while (true) {
                if (i11 >= length2) {
                    break;
                }
                Method method3 = methods[i11];
                if (C35645f0.m144267g(method3.getName(), "getSuppressed")) {
                    method = method3;
                    break;
                }
                i11++;
            }
            f132555c = method;
        }
    }

    /* renamed from: a */
    public void mo139109a(@NotNull Throwable cause, @NotNull Throwable exception) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C35645f0.m144276p(cause, "cause");
        C35645f0.m144276p(exception, "exception");
        Method method = a.f132554b;
        if (method != null) {
            method.invoke(cause, exception);
        }
    }

    @NotNull
    /* renamed from: b */
    public Random mo139110b() {
        return new C35716b();
    }

    @Nullable
    /* renamed from: c */
    public C36681m mo139111c(@NotNull MatchResult matchResult, @NotNull String name) {
        C35645f0.m144276p(matchResult, "matchResult");
        C35645f0.m144276p(name, "name");
        throw new UnsupportedOperationException("Retrieving groups by name is not supported on this platform.");
    }

    @NotNull
    /* renamed from: d */
    public List<Throwable> mo139112d(@NotNull Throwable exception) {
        Object objInvoke;
        List<Throwable> listM143078t;
        C35645f0.m144276p(exception, "exception");
        Method method = a.f132555c;
        return (method == null || (objInvoke = method.invoke(exception, null)) == null || (listM143078t = C35407q.m143078t((Throwable[]) objInvoke)) == null) ? C35381h0.m142535J() : listM143078t;
    }

    @InterfaceC36729n
    @NotNull
    /* renamed from: e */
    public InterfaceC36718e mo139113e() {
        throw new UnsupportedOperationException("getSystemClock should not be called on the base PlatformImplementations.");
    }
}
