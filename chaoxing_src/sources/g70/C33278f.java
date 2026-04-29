package g70;

import java.time.Duration;
import java.time.temporal.ChronoUnit;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.InterfaceC37219t1;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.C36953g;
import kotlinx.coroutines.flow.InterfaceC36951e;
import kotlinx.coroutines.selects.C37195a;
import kotlinx.coroutines.selects.InterfaceC37196b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: g70.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C33278f {
    /* renamed from: a */
    public static final long m135061a(Duration duration) {
        if (duration.compareTo(Duration.ZERO) <= 0) {
            return 0L;
        }
        if (duration.compareTo(ChronoUnit.MILLIS.getDuration()) <= 0) {
            return 1L;
        }
        if (duration.getSeconds() < 9223372036854775L || (duration.getSeconds() == 9223372036854775L && duration.getNano() < 807000000)) {
            return duration.toMillis();
        }
        return Long.MAX_VALUE;
    }

    @InterfaceC37219t1
    @NotNull
    /* renamed from: b */
    public static final <T> InterfaceC36951e<T> m135062b(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull Duration duration) {
        return C36953g.m152150a0(interfaceC36951e, m135061a(duration));
    }

    @Nullable
    /* renamed from: c */
    public static final Object m135063c(@NotNull Duration duration, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        Object objM151018b = DelayKt.m151018b(m135061a(duration), interfaceC35446e);
        if (objM151018b == C35460b.m143544l()) {
            return objM151018b;
        }
        return C35487h2.f133515a;
    }

    /* renamed from: d */
    public static final <R> void m135064d(@NotNull InterfaceC37196b<? super R> interfaceC37196b, @NotNull Duration duration, @NotNull InterfaceC39210l<? super InterfaceC35446e<? super R>, ? extends Object> interfaceC39210l) {
        C37195a.m153076a(interfaceC37196b, m135061a(duration), interfaceC39210l);
    }

    @InterfaceC37219t1
    @NotNull
    /* renamed from: e */
    public static final <T> InterfaceC36951e<T> m135065e(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull Duration duration) {
        return C36953g.m152076B1(interfaceC36951e, m135061a(duration));
    }

    @Nullable
    /* renamed from: f */
    public static final <T> Object m135066f(@NotNull Duration duration, @NotNull InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39214p, @NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        return TimeoutKt.m151080c(m135061a(duration), interfaceC39214p, interfaceC35446e);
    }

    @Nullable
    /* renamed from: g */
    public static final <T> Object m135067g(@NotNull Duration duration, @NotNull InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39214p, @NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        return TimeoutKt.m151082e(m135061a(duration), interfaceC39214p, interfaceC35446e);
    }
}
