package kotlinx.coroutines;

import h50.C33543a;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.internal.C37075v0;
import kotlinx.coroutines.internal.C37077w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nThreadContextElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThreadContextElement.kt\nkotlinx/coroutines/ThreadContextElementKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,288:1\n266#1:289\n1#2:290\n*S KotlinDebug\n*F\n+ 1 ThreadContextElement.kt\nkotlinx/coroutines/ThreadContextElementKt\n*L\n287#1:289\n*E\n"})
/* renamed from: kotlinx.coroutines.d3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36831d3 {
    /* renamed from: d */
    public static final Object m151631d(ThreadLocal<?> threadLocal, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        C35639c0.m144234e(3);
        throw null;
    }

    /* renamed from: f */
    public static final Object m151633f(ThreadLocal<?> threadLocal, InterfaceC35446e<? super Boolean> interfaceC35446e) {
        C35639c0.m144234e(3);
        throw null;
    }

    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC36799c3<T> m151628a(@NotNull ThreadLocal<T> threadLocal, T t11) {
        return new C37075v0(t11, threadLocal);
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC36799c3 m151629b(ThreadLocal threadLocal, Object obj, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            obj = threadLocal.get();
        }
        return m151628a(threadLocal, obj);
    }

    @Nullable
    /* renamed from: c */
    public static final Object m151630c(@NotNull ThreadLocal<?> threadLocal, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        if (interfaceC35446e.getContext().get(new C37077w0(threadLocal)) != null) {
            return C35487h2.f133515a;
        }
        throw new IllegalStateException(("ThreadLocal " + threadLocal + " is missing from context " + interfaceC35446e.getContext()).toString());
    }

    @Nullable
    /* renamed from: e */
    public static final Object m151632e(@NotNull ThreadLocal<?> threadLocal, @NotNull InterfaceC35446e<? super Boolean> interfaceC35446e) {
        boolean z11;
        if (interfaceC35446e.getContext().get(new C37077w0(threadLocal)) != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        return C33543a.m135777a(z11);
    }
}
