package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import h50.C33548f;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.InterfaceC36762y0;
import kotlin.Result;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.AbstractC37102m2;
import kotlinx.coroutines.C36829d1;
import kotlinx.coroutines.C37114p;
import kotlinx.coroutines.CoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nWithLifecycleState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WithLifecycleState.kt\nandroidx/lifecycle/WithLifecycleStateKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,206:1\n154#1,8:207\n154#1,8:215\n154#1,8:223\n154#1,8:231\n43#1,5:239\n154#1,8:244\n43#1,5:252\n154#1,8:257\n154#1,8:265\n154#1,8:273\n154#1,8:281\n314#2,11:289\n*S KotlinDebug\n*F\n+ 1 WithLifecycleState.kt\nandroidx/lifecycle/WithLifecycleStateKt\n*L\n47#1:207,8\n58#1:215,8\n71#1:223,8\n84#1:231,8\n98#1:239,5\n98#1:244,8\n98#1:252,5\n98#1:257,8\n111#1:265,8\n124#1:273,8\n137#1:281,8\n177#1:289,11\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class WithLifecycleStateKt {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nWithLifecycleState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WithLifecycleState.kt\nandroidx/lifecycle/WithLifecycleStateKt$withStateAtLeastUnchecked$2\n*L\n1#1,206:1\n*E\n"})
    /* renamed from: androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2 */
    public static final class C17122<R> extends Lambda implements InterfaceC39199a<R> {
        final /* synthetic */ InterfaceC39199a<R> $block;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C17122(InterfaceC39199a<? extends R> interfaceC39199a) {
            super(0);
            this.$block = interfaceC39199a;
        }

        @Override // q50.InterfaceC39199a
        public final R invoke() {
            return this.$block.invoke();
        }
    }

    @Nullable
    public static final <R> Object withCreated(@NotNull Lifecycle lifecycle, @NotNull InterfaceC39199a<? extends R> interfaceC39199a, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
        Lifecycle.State state = Lifecycle.State.CREATED;
        AbstractC37102m2 abstractC37102m2Mo151095n0 = C36829d1.m151623e().mo151095n0();
        boolean zIsDispatchNeeded = abstractC37102m2Mo151095n0.isDispatchNeeded(interfaceC35446e.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return interfaceC39199a.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, abstractC37102m2Mo151095n0, new C17122(interfaceC39199a), interfaceC35446e);
    }

    private static final <R> Object withCreated$$forInline(Lifecycle lifecycle, InterfaceC39199a<? extends R> interfaceC39199a, InterfaceC35446e<? super R> interfaceC35446e) {
        Lifecycle.State state = Lifecycle.State.CREATED;
        C36829d1.m151623e().mo151095n0();
        C35639c0.m144234e(3);
        throw null;
    }

    @Nullable
    public static final <R> Object withResumed(@NotNull Lifecycle lifecycle, @NotNull InterfaceC39199a<? extends R> interfaceC39199a, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
        Lifecycle.State state = Lifecycle.State.RESUMED;
        AbstractC37102m2 abstractC37102m2Mo151095n0 = C36829d1.m151623e().mo151095n0();
        boolean zIsDispatchNeeded = abstractC37102m2Mo151095n0.isDispatchNeeded(interfaceC35446e.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return interfaceC39199a.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, abstractC37102m2Mo151095n0, new C17122(interfaceC39199a), interfaceC35446e);
    }

    private static final <R> Object withResumed$$forInline(Lifecycle lifecycle, InterfaceC39199a<? extends R> interfaceC39199a, InterfaceC35446e<? super R> interfaceC35446e) {
        Lifecycle.State state = Lifecycle.State.RESUMED;
        C36829d1.m151623e().mo151095n0();
        C35639c0.m144234e(3);
        throw null;
    }

    @Nullable
    public static final <R> Object withStarted(@NotNull Lifecycle lifecycle, @NotNull InterfaceC39199a<? extends R> interfaceC39199a, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
        Lifecycle.State state = Lifecycle.State.STARTED;
        AbstractC37102m2 abstractC37102m2Mo151095n0 = C36829d1.m151623e().mo151095n0();
        boolean zIsDispatchNeeded = abstractC37102m2Mo151095n0.isDispatchNeeded(interfaceC35446e.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return interfaceC39199a.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, abstractC37102m2Mo151095n0, new C17122(interfaceC39199a), interfaceC35446e);
    }

    private static final <R> Object withStarted$$forInline(Lifecycle lifecycle, InterfaceC39199a<? extends R> interfaceC39199a, InterfaceC35446e<? super R> interfaceC35446e) {
        Lifecycle.State state = Lifecycle.State.STARTED;
        C36829d1.m151623e().mo151095n0();
        C35639c0.m144234e(3);
        throw null;
    }

    @Nullable
    public static final <R> Object withStateAtLeast(@NotNull Lifecycle lifecycle, @NotNull Lifecycle.State state, @NotNull InterfaceC39199a<? extends R> interfaceC39199a, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
        if (state.compareTo(Lifecycle.State.CREATED) < 0) {
            throw new IllegalArgumentException(("target state must be CREATED or greater, found " + state).toString());
        }
        AbstractC37102m2 abstractC37102m2Mo151095n0 = C36829d1.m151623e().mo151095n0();
        boolean zIsDispatchNeeded = abstractC37102m2Mo151095n0.isDispatchNeeded(interfaceC35446e.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return interfaceC39199a.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, abstractC37102m2Mo151095n0, new C17122(interfaceC39199a), interfaceC35446e);
    }

    private static final <R> Object withStateAtLeast$$forInline(Lifecycle lifecycle, Lifecycle.State state, InterfaceC39199a<? extends R> interfaceC39199a, InterfaceC35446e<? super R> interfaceC35446e) {
        if (state.compareTo(Lifecycle.State.CREATED) >= 0) {
            C36829d1.m151623e().mo151095n0();
            C35639c0.m144234e(3);
            throw null;
        }
        throw new IllegalArgumentException(("target state must be CREATED or greater, found " + state).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.lifecycle.LifecycleObserver, androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1] */
    @InterfaceC36762y0
    @Nullable
    public static final <R> Object suspendWithStateAtLeastUnchecked(@NotNull final Lifecycle lifecycle, @NotNull final Lifecycle.State state, boolean z11, @NotNull final CoroutineDispatcher coroutineDispatcher, @NotNull final InterfaceC39199a<? extends R> interfaceC39199a, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
        final C37114p c37114p = new C37114p(IntrinsicsKt__IntrinsicsJvmKt.m143537e(interfaceC35446e), 1);
        c37114p.initCancellability();
        final ?? r12 = new LifecycleEventObserver() { // from class: androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(@NotNull LifecycleOwner source, @NotNull Lifecycle.Event event) {
                Object objM170506constructorimpl;
                C35645f0.m144276p(source, "source");
                C35645f0.m144276p(event, "event");
                if (event != Lifecycle.Event.Companion.upTo(state)) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        lifecycle.removeObserver(this);
                        InterfaceC35446e interfaceC35446e2 = c37114p;
                        Result.C35324a c35324a = Result.Companion;
                        interfaceC35446e2.resumeWith(Result.m170506constructorimpl(C35328a1.m140684a(new LifecycleDestroyedException())));
                        return;
                    }
                    return;
                }
                lifecycle.removeObserver(this);
                InterfaceC35446e interfaceC35446e3 = c37114p;
                InterfaceC39199a<R> interfaceC39199a2 = interfaceC39199a;
                try {
                    Result.C35324a c35324a2 = Result.Companion;
                    objM170506constructorimpl = Result.m170506constructorimpl(interfaceC39199a2.invoke());
                } catch (Throwable th2) {
                    Result.C35324a c35324a3 = Result.Companion;
                    objM170506constructorimpl = Result.m170506constructorimpl(C35328a1.m140684a(th2));
                }
                interfaceC35446e3.resumeWith(objM170506constructorimpl);
            }
        };
        if (z11) {
            coroutineDispatcher.dispatch(EmptyCoroutineContext.INSTANCE, new Runnable() { // from class: androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$1
                @Override // java.lang.Runnable
                public final void run() {
                    lifecycle.addObserver(r12);
                }
            });
        } else {
            lifecycle.addObserver(r12);
        }
        c37114p.invokeOnCancellation(new InterfaceC39210l<Throwable, C35487h2>() { // from class: androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$2
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2) {
                invoke2(th2);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable Throwable th2) {
                CoroutineDispatcher coroutineDispatcher2 = coroutineDispatcher;
                EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
                if (!coroutineDispatcher2.isDispatchNeeded(emptyCoroutineContext)) {
                    lifecycle.removeObserver(r12);
                    return;
                }
                CoroutineDispatcher coroutineDispatcher3 = coroutineDispatcher;
                final Lifecycle lifecycle2 = lifecycle;
                final C1711xfdb59cc4 c1711xfdb59cc4 = r12;
                coroutineDispatcher3.dispatch(emptyCoroutineContext, new Runnable() { // from class: androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$2.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        lifecycle2.removeObserver(c1711xfdb59cc4);
                    }
                });
            }
        });
        Object result = c37114p.getResult();
        if (result == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        return result;
    }

    @InterfaceC36762y0
    @Nullable
    public static final <R> Object withStateAtLeastUnchecked(@NotNull Lifecycle lifecycle, @NotNull Lifecycle.State state, @NotNull InterfaceC39199a<? extends R> interfaceC39199a, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
        AbstractC37102m2 abstractC37102m2Mo151095n0 = C36829d1.m151623e().mo151095n0();
        boolean zIsDispatchNeeded = abstractC37102m2Mo151095n0.isDispatchNeeded(interfaceC35446e.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getCurrentState() != Lifecycle.State.DESTROYED) {
                if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                    return interfaceC39199a.invoke();
                }
            } else {
                throw new LifecycleDestroyedException();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, abstractC37102m2Mo151095n0, new C17122(interfaceC39199a), interfaceC35446e);
    }

    @InterfaceC36762y0
    private static final <R> Object withStateAtLeastUnchecked$$forInline(Lifecycle lifecycle, Lifecycle.State state, InterfaceC39199a<? extends R> interfaceC39199a, InterfaceC35446e<? super R> interfaceC35446e) {
        C36829d1.m151623e().mo151095n0();
        C35639c0.m144234e(3);
        throw null;
    }

    private static final <R> Object withCreated$$forInline(LifecycleOwner lifecycleOwner, InterfaceC39199a<? extends R> interfaceC39199a, InterfaceC35446e<? super R> interfaceC35446e) {
        lifecycleOwner.getLifecycle();
        Lifecycle.State state = Lifecycle.State.CREATED;
        C36829d1.m151623e().mo151095n0();
        C35639c0.m144234e(3);
        throw null;
    }

    private static final <R> Object withResumed$$forInline(LifecycleOwner lifecycleOwner, InterfaceC39199a<? extends R> interfaceC39199a, InterfaceC35446e<? super R> interfaceC35446e) {
        lifecycleOwner.getLifecycle();
        Lifecycle.State state = Lifecycle.State.RESUMED;
        C36829d1.m151623e().mo151095n0();
        C35639c0.m144234e(3);
        throw null;
    }

    private static final <R> Object withStarted$$forInline(LifecycleOwner lifecycleOwner, InterfaceC39199a<? extends R> interfaceC39199a, InterfaceC35446e<? super R> interfaceC35446e) {
        lifecycleOwner.getLifecycle();
        Lifecycle.State state = Lifecycle.State.STARTED;
        C36829d1.m151623e().mo151095n0();
        C35639c0.m144234e(3);
        throw null;
    }

    private static final <R> Object withStateAtLeast$$forInline(LifecycleOwner lifecycleOwner, Lifecycle.State state, InterfaceC39199a<? extends R> interfaceC39199a, InterfaceC35446e<? super R> interfaceC35446e) {
        lifecycleOwner.getLifecycle();
        if (state.compareTo(Lifecycle.State.CREATED) >= 0) {
            C36829d1.m151623e().mo151095n0();
            C35639c0.m144234e(3);
            throw null;
        }
        throw new IllegalArgumentException(("target state must be CREATED or greater, found " + state).toString());
    }

    @Nullable
    public static final <R> Object withCreated(@NotNull LifecycleOwner lifecycleOwner, @NotNull InterfaceC39199a<? extends R> interfaceC39199a, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        Lifecycle.State state = Lifecycle.State.CREATED;
        AbstractC37102m2 abstractC37102m2Mo151095n0 = C36829d1.m151623e().mo151095n0();
        boolean zIsDispatchNeeded = abstractC37102m2Mo151095n0.isDispatchNeeded(interfaceC35446e.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getCurrentState() != Lifecycle.State.DESTROYED) {
                if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                    return interfaceC39199a.invoke();
                }
            } else {
                throw new LifecycleDestroyedException();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, abstractC37102m2Mo151095n0, new C17122(interfaceC39199a), interfaceC35446e);
    }

    @Nullable
    public static final <R> Object withResumed(@NotNull LifecycleOwner lifecycleOwner, @NotNull InterfaceC39199a<? extends R> interfaceC39199a, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        Lifecycle.State state = Lifecycle.State.RESUMED;
        AbstractC37102m2 abstractC37102m2Mo151095n0 = C36829d1.m151623e().mo151095n0();
        boolean zIsDispatchNeeded = abstractC37102m2Mo151095n0.isDispatchNeeded(interfaceC35446e.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getCurrentState() != Lifecycle.State.DESTROYED) {
                if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                    return interfaceC39199a.invoke();
                }
            } else {
                throw new LifecycleDestroyedException();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, abstractC37102m2Mo151095n0, new C17122(interfaceC39199a), interfaceC35446e);
    }

    @Nullable
    public static final <R> Object withStarted(@NotNull LifecycleOwner lifecycleOwner, @NotNull InterfaceC39199a<? extends R> interfaceC39199a, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        Lifecycle.State state = Lifecycle.State.STARTED;
        AbstractC37102m2 abstractC37102m2Mo151095n0 = C36829d1.m151623e().mo151095n0();
        boolean zIsDispatchNeeded = abstractC37102m2Mo151095n0.isDispatchNeeded(interfaceC35446e.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getCurrentState() != Lifecycle.State.DESTROYED) {
                if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                    return interfaceC39199a.invoke();
                }
            } else {
                throw new LifecycleDestroyedException();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, abstractC37102m2Mo151095n0, new C17122(interfaceC39199a), interfaceC35446e);
    }

    @Nullable
    public static final <R> Object withStateAtLeast(@NotNull LifecycleOwner lifecycleOwner, @NotNull Lifecycle.State state, @NotNull InterfaceC39199a<? extends R> interfaceC39199a, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        if (state.compareTo(Lifecycle.State.CREATED) >= 0) {
            AbstractC37102m2 abstractC37102m2Mo151095n0 = C36829d1.m151623e().mo151095n0();
            boolean zIsDispatchNeeded = abstractC37102m2Mo151095n0.isDispatchNeeded(interfaceC35446e.getContext());
            if (!zIsDispatchNeeded) {
                if (lifecycle.getCurrentState() != Lifecycle.State.DESTROYED) {
                    if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                        return interfaceC39199a.invoke();
                    }
                } else {
                    throw new LifecycleDestroyedException();
                }
            }
            return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, abstractC37102m2Mo151095n0, new C17122(interfaceC39199a), interfaceC35446e);
        }
        throw new IllegalArgumentException(("target state must be CREATED or greater, found " + state).toString());
    }
}
