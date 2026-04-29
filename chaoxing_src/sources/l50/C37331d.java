package l50;

import b70.C2903e;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import k50.C35264a;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.random.Random;
import kotlin.text.C36681m;
import kotlin.time.Instant;
import kotlin.time.InterfaceC36718e;
import kotlin.time.InterfaceC36729n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import x50.C41312a;
import y50.C41568l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l50.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37331d extends C35264a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nJDK8PlatformImplementations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JDK8PlatformImplementations.kt\nkotlin/internal/jdk8/JDK8PlatformImplementations$ReflectSdkVersion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n1#2:77\n*E\n"})
    /* renamed from: l50.d$a */
    public static final class a {

        /* renamed from: a */
        @NotNull
        public static final a f137901a = new a();

        /* renamed from: b */
        @InterfaceC38922g
        @Nullable
        public static final Integer f137902b;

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
            f137902b = num;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: l50.d$c */
    public static final class c implements InterfaceC36718e {
        @Override // kotlin.time.InterfaceC36718e
        /* renamed from: a */
        public Instant mo150623a() {
            return Instant.Companion.m150564a(System.currentTimeMillis());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: l50.d$b */
    public static final class b implements InterfaceC36718e {
        @Override // kotlin.time.InterfaceC36718e
        /* renamed from: a */
        public Instant mo150623a() {
            java.time.Instant instantNow = java.time.Instant.now();
            C35645f0.m144275o(instantNow, "now(...)");
            return C2903e.m4033b(instantNow);
        }
    }

    @Override // j50.C35070m
    @NotNull
    /* renamed from: b */
    public Random mo139110b() {
        return m153594f(34) ? new C41312a() : super.mo139110b();
    }

    @Override // j50.C35070m
    @Nullable
    /* renamed from: c */
    public C36681m mo139111c(@NotNull MatchResult matchResult, @NotNull String name) {
        C35645f0.m144276p(matchResult, "matchResult");
        C35645f0.m144276p(name, "name");
        Matcher matcher = matchResult instanceof Matcher ? (Matcher) matchResult : null;
        if (matcher == null) {
            throw new UnsupportedOperationException("Retrieving groups by name is not supported on this platform.");
        }
        C41568l c41568l = new C41568l(matcher.start(name), matcher.end(name) - 1);
        if (c41568l.getStart().intValue() < 0) {
            return null;
        }
        String strGroup = matcher.group(name);
        C35645f0.m144275o(strGroup, "group(...)");
        return new C36681m(strGroup, c41568l);
    }

    @Override // j50.C35070m
    @InterfaceC36729n
    @NotNull
    /* renamed from: e */
    public InterfaceC36718e mo139113e() {
        return m153594f(26) ? new b() : new c();
    }

    /* renamed from: f */
    public final boolean m153594f(int i11) {
        Integer num = a.f137902b;
        return num == null || num.intValue() >= i11;
    }
}
