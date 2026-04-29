package kotlinx.coroutines.reactive;

import h50.C33548f;
import kotlin.C35328a1;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C37095l0;
import kotlinx.coroutines.C37114p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.reactivestreams.Publisher;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nAwait.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Await.kt\nkotlinx/coroutines/reactive/AwaitKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,329:1\n314#2,11:330\n*S KotlinDebug\n*F\n+ 1 Await.kt\nkotlinx/coroutines/reactive/AwaitKt\n*L\n186#1:330,11\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class AwaitKt {
    @Nullable
    /* renamed from: d */
    public static final <T> Object m152758d(@NotNull Publisher<T> publisher, @NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        return m152764j(publisher, Mode.FIRST, null, interfaceC35446e, 2, null);
    }

    @Nullable
    /* renamed from: e */
    public static final <T> Object m152759e(@NotNull Publisher<T> publisher, T t11, @NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        return m152763i(publisher, Mode.FIRST_OR_DEFAULT, t11, interfaceC35446e);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object m152760f(@NotNull Publisher<T> publisher, @NotNull InterfaceC39199a<? extends T> interfaceC39199a, @NotNull InterfaceC35446e<? super T> interfaceC35446e) throws Throwable {
        AwaitKt$awaitFirstOrElse$1 awaitKt$awaitFirstOrElse$1;
        if (interfaceC35446e instanceof AwaitKt$awaitFirstOrElse$1) {
            awaitKt$awaitFirstOrElse$1 = (AwaitKt$awaitFirstOrElse$1) interfaceC35446e;
            int i11 = awaitKt$awaitFirstOrElse$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                awaitKt$awaitFirstOrElse$1.label = i11 - Integer.MIN_VALUE;
            } else {
                awaitKt$awaitFirstOrElse$1 = new AwaitKt$awaitFirstOrElse$1(interfaceC35446e);
            }
        }
        AwaitKt$awaitFirstOrElse$1 awaitKt$awaitFirstOrElse$12 = awaitKt$awaitFirstOrElse$1;
        Object objM152764j = awaitKt$awaitFirstOrElse$12.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = awaitKt$awaitFirstOrElse$12.label;
        if (i12 == 0) {
            C35328a1.m140697n(objM152764j);
            Mode mode = Mode.FIRST_OR_DEFAULT;
            awaitKt$awaitFirstOrElse$12.L$0 = interfaceC39199a;
            awaitKt$awaitFirstOrElse$12.label = 1;
            objM152764j = m152764j(publisher, mode, null, awaitKt$awaitFirstOrElse$12, 2, null);
            if (objM152764j == objM143544l) {
                return objM143544l;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC39199a = (InterfaceC39199a) awaitKt$awaitFirstOrElse$12.L$0;
            C35328a1.m140697n(objM152764j);
        }
        return objM152764j == null ? interfaceC39199a.invoke() : objM152764j;
    }

    @Nullable
    /* renamed from: g */
    public static final <T> Object m152761g(@NotNull Publisher<T> publisher, @NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        return m152764j(publisher, Mode.FIRST_OR_DEFAULT, null, interfaceC35446e, 2, null);
    }

    @Nullable
    /* renamed from: h */
    public static final <T> Object m152762h(@NotNull Publisher<T> publisher, @NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        return m152764j(publisher, Mode.LAST, null, interfaceC35446e, 2, null);
    }

    /* renamed from: i */
    public static final <T> Object m152763i(Publisher<T> publisher, Mode mode, T t11, InterfaceC35446e<? super T> interfaceC35446e) {
        C37114p c37114p = new C37114p(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e), 1);
        c37114p.initCancellability();
        C37137f.m152829e(publisher, c37114p.getContext()).subscribe(new AwaitKt$awaitOne$2$1(c37114p, mode, t11));
        Object result = c37114p.getResult();
        if (result == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        return result;
    }

    /* renamed from: j */
    public static /* synthetic */ Object m152764j(Publisher publisher, Mode mode, Object obj, InterfaceC35446e interfaceC35446e, int i11, Object obj2) {
        if ((i11 & 2) != 0) {
            obj = null;
        }
        return m152763i(publisher, mode, obj, interfaceC35446e);
    }

    @Nullable
    /* renamed from: k */
    public static final <T> Object m152765k(@NotNull Publisher<T> publisher, @NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        return m152764j(publisher, Mode.SINGLE, null, interfaceC35446e, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Deprecated without a replacement due to its name incorrectly conveying the behavior. Please consider using awaitFirstOrElse().")
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object m152767m(Publisher publisher, InterfaceC39199a interfaceC39199a, InterfaceC35446e interfaceC35446e) throws Throwable {
        AwaitKt$awaitSingleOrElse$1 awaitKt$awaitSingleOrElse$1;
        if (interfaceC35446e instanceof AwaitKt$awaitSingleOrElse$1) {
            awaitKt$awaitSingleOrElse$1 = (AwaitKt$awaitSingleOrElse$1) interfaceC35446e;
            int i11 = awaitKt$awaitSingleOrElse$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                awaitKt$awaitSingleOrElse$1.label = i11 - Integer.MIN_VALUE;
            } else {
                awaitKt$awaitSingleOrElse$1 = new AwaitKt$awaitSingleOrElse$1(interfaceC35446e);
            }
        }
        AwaitKt$awaitSingleOrElse$1 awaitKt$awaitSingleOrElse$12 = awaitKt$awaitSingleOrElse$1;
        Object objM152764j = awaitKt$awaitSingleOrElse$12.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = awaitKt$awaitSingleOrElse$12.label;
        if (i12 == 0) {
            C35328a1.m140697n(objM152764j);
            Mode mode = Mode.SINGLE_OR_DEFAULT;
            awaitKt$awaitSingleOrElse$12.L$0 = interfaceC39199a;
            awaitKt$awaitSingleOrElse$12.label = 1;
            objM152764j = m152764j(publisher, mode, null, awaitKt$awaitSingleOrElse$12, 2, null);
            if (objM152764j == objM143544l) {
                return objM143544l;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC39199a = (InterfaceC39199a) awaitKt$awaitSingleOrElse$12.L$0;
            C35328a1.m140697n(objM152764j);
        }
        return objM152764j == null ? interfaceC39199a.invoke() : objM152764j;
    }

    /* renamed from: o */
    public static final void m152769o(InterfaceC35450i interfaceC35450i, String str) {
        C37095l0.m152673b(interfaceC35450i, new IllegalStateException('\'' + str + "' was called after the publisher already signalled being in a terminal state"));
    }

    /* renamed from: p */
    public static final void m152770p(InterfaceC35450i interfaceC35450i, Mode mode) {
        C37095l0.m152673b(interfaceC35450i, new IllegalStateException("Only a single value was requested in '" + mode + "', but the publisher provided more"));
    }
}
