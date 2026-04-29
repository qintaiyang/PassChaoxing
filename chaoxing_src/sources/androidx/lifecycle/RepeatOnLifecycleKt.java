package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import h50.C33548f;
import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.Result;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.AbstractC37102m2;
import kotlinx.coroutines.C36829d1;
import kotlinx.coroutines.C37017h;
import kotlinx.coroutines.C37084j;
import kotlinx.coroutines.C37114p;
import kotlinx.coroutines.C37115p0;
import kotlinx.coroutines.InterfaceC36798c2;
import kotlinx.coroutines.InterfaceC37109o;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.sync.InterfaceC37214a;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p501d1.InterfaceC32369r;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class RepeatOnLifecycleKt {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3", m135786f = "RepeatOnLifecycle.kt", m135787i = {}, m135788l = {84}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3 */
    public static final class C17023 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
        final /* synthetic */ InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> $block;
        final /* synthetic */ Lifecycle.State $state;
        final /* synthetic */ Lifecycle $this_repeatOnLifecycle;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @InterfaceC35673t0({"SMAP\nRepeatOnLifecycle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RepeatOnLifecycle.kt\nandroidx/lifecycle/RepeatOnLifecycleKt$repeatOnLifecycle$3$1\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,165:1\n314#2,11:166\n*S KotlinDebug\n*F\n+ 1 RepeatOnLifecycle.kt\nandroidx/lifecycle/RepeatOnLifecycleKt$repeatOnLifecycle$3$1\n*L\n97#1:166,11\n*E\n"})
        @InterfaceC33546d(m135785c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1", m135786f = "RepeatOnLifecycle.kt", m135787i = {0, 0}, m135788l = {InterfaceC32369r.f125171T0}, m135789m = "invokeSuspend", m135790n = {"launchedJob", "observer"}, m135791s = {"L$0", "L$1"})
        /* renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
            final /* synthetic */ InterfaceC37110o0 $$this$coroutineScope;
            final /* synthetic */ InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> $block;
            final /* synthetic */ Lifecycle.State $state;
            final /* synthetic */ Lifecycle $this_repeatOnLifecycle;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(Lifecycle lifecycle, Lifecycle.State state, InterfaceC37110o0 interfaceC37110o0, InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p, InterfaceC35446e<? super AnonymousClass1> interfaceC35446e) {
                super(2, interfaceC35446e);
                this.$this_repeatOnLifecycle = lifecycle;
                this.$state = state;
                this.$$this$coroutineScope = interfaceC37110o0;
                this.$block = interfaceC39214p;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
                return new AnonymousClass1(this.$this_repeatOnLifecycle, this.$state, this.$$this$coroutineScope, this.$block, interfaceC35446e);
            }

            @Override // q50.InterfaceC39214p
            @Nullable
            public final Object invoke(@NotNull InterfaceC37110o0 interfaceC37110o0, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
                return ((AnonymousClass1) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
            }

            /* JADX WARN: Removed duplicated region for block: B:28:0x00b1  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x00ba  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x00c8  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00d1  */
            /* JADX WARN: Removed duplicated region for block: B:45:? A[SYNTHETIC] */
            /* JADX WARN: Type inference failed for: r4v3, types: [T, androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1, java.lang.Object] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Ref.ObjectRef objectRef;
                Throwable th2;
                Ref.ObjectRef objectRef2;
                InterfaceC36798c2 interfaceC36798c2;
                LifecycleEventObserver lifecycleEventObserver;
                InterfaceC36798c2 interfaceC36798c22;
                LifecycleEventObserver lifecycleEventObserver2;
                Object objM143544l = C35460b.m143544l();
                int i11 = this.label;
                if (i11 != 0) {
                    if (i11 == 1) {
                        objectRef = (Ref.ObjectRef) this.L$1;
                        objectRef2 = (Ref.ObjectRef) this.L$0;
                        try {
                            C35328a1.m140697n(obj);
                            interfaceC36798c22 = (InterfaceC36798c2) objectRef2.element;
                            if (interfaceC36798c22 != null) {
                                InterfaceC36798c2.a.m151162b(interfaceC36798c22, null, 1, null);
                            }
                            lifecycleEventObserver2 = (LifecycleEventObserver) objectRef.element;
                            if (lifecycleEventObserver2 != null) {
                                this.$this_repeatOnLifecycle.removeObserver(lifecycleEventObserver2);
                            }
                            return C35487h2.f133515a;
                        } catch (Throwable th3) {
                            th2 = th3;
                            interfaceC36798c2 = (InterfaceC36798c2) objectRef2.element;
                            if (interfaceC36798c2 != null) {
                            }
                            lifecycleEventObserver = (LifecycleEventObserver) objectRef.element;
                            if (lifecycleEventObserver == null) {
                            }
                        }
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    C35328a1.m140697n(obj);
                    if (this.$this_repeatOnLifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                        return C35487h2.f133515a;
                    }
                    final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                    objectRef = new Ref.ObjectRef();
                    try {
                        Lifecycle.State state = this.$state;
                        Lifecycle lifecycle = this.$this_repeatOnLifecycle;
                        final InterfaceC37110o0 interfaceC37110o0 = this.$$this$coroutineScope;
                        final InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> interfaceC39214p = this.$block;
                        this.L$0 = objectRef3;
                        this.L$1 = objectRef;
                        this.L$2 = state;
                        this.L$3 = lifecycle;
                        this.L$4 = interfaceC37110o0;
                        this.L$5 = interfaceC39214p;
                        this.label = 1;
                        final C37114p c37114p = new C37114p(IntrinsicsKt__IntrinsicsJvmKt.m143537e(this), 1);
                        c37114p.initCancellability();
                        Lifecycle.Event.Companion companion = Lifecycle.Event.Companion;
                        final Lifecycle.Event eventUpTo = companion.upTo(state);
                        final Lifecycle.Event eventDownFrom = companion.downFrom(state);
                        final InterfaceC37214a interfaceC37214aM153112b = MutexKt.m153112b(false, 1, null);
                        ?? r42 = new LifecycleEventObserver() { // from class: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1

                            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                            @InterfaceC35673t0({"SMAP\nRepeatOnLifecycle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RepeatOnLifecycle.kt\nandroidx/lifecycle/RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,165:1\n107#2,10:166\n*S KotlinDebug\n*F\n+ 1 RepeatOnLifecycle.kt\nandroidx/lifecycle/RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1\n*L\n109#1:166,10\n*E\n"})
                            @InterfaceC33546d(m135785c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1", m135786f = "RepeatOnLifecycle.kt", m135787i = {0, 1}, m135788l = {InterfaceC32369r.f125179X0, 110}, m135789m = "invokeSuspend", m135790n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, m135791s = {"L$0", "L$0"})
                            /* renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1 */
                            public static final class C17031 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
                                final /* synthetic */ InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> $block;
                                final /* synthetic */ InterfaceC37214a $mutex;
                                Object L$0;
                                Object L$1;
                                int label;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                public C17031(InterfaceC37214a interfaceC37214a, InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p, InterfaceC35446e<? super C17031> interfaceC35446e) {
                                    super(2, interfaceC35446e);
                                    this.$mutex = interfaceC37214a;
                                    this.$block = interfaceC39214p;
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                @NotNull
                                public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
                                    return new C17031(this.$mutex, this.$block, interfaceC35446e);
                                }

                                @Override // q50.InterfaceC39214p
                                @Nullable
                                public final Object invoke(@NotNull InterfaceC37110o0 interfaceC37110o0, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
                                    return ((C17031) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                @Nullable
                                public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                                    InterfaceC37214a interfaceC37214a;
                                    InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> interfaceC39214p;
                                    InterfaceC37214a interfaceC37214a2;
                                    Throwable th2;
                                    Object objM143544l = C35460b.m143544l();
                                    int i11 = this.label;
                                    try {
                                        if (i11 != 0) {
                                            if (i11 != 1) {
                                                if (i11 == 2) {
                                                    interfaceC37214a2 = (InterfaceC37214a) this.L$0;
                                                    try {
                                                        C35328a1.m140697n(obj);
                                                        C35487h2 c35487h2 = C35487h2.f133515a;
                                                        interfaceC37214a2.unlock(null);
                                                        return c35487h2;
                                                    } catch (Throwable th3) {
                                                        th2 = th3;
                                                        interfaceC37214a2.unlock(null);
                                                        throw th2;
                                                    }
                                                }
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                            interfaceC39214p = (InterfaceC39214p) this.L$1;
                                            InterfaceC37214a interfaceC37214a3 = (InterfaceC37214a) this.L$0;
                                            C35328a1.m140697n(obj);
                                            interfaceC37214a = interfaceC37214a3;
                                        } else {
                                            C35328a1.m140697n(obj);
                                            interfaceC37214a = this.$mutex;
                                            interfaceC39214p = this.$block;
                                            this.L$0 = interfaceC37214a;
                                            this.L$1 = interfaceC39214p;
                                            this.label = 1;
                                            if (interfaceC37214a.lock(null, this) != objM143544l) {
                                            }
                                            return objM143544l;
                                        }
                                        RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 = new RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1(interfaceC39214p, null);
                                        this.L$0 = interfaceC37214a;
                                        this.L$1 = null;
                                        this.label = 2;
                                        if (C37115p0.m152719g(repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1, this) != objM143544l) {
                                            interfaceC37214a2 = interfaceC37214a;
                                            C35487h2 c35487h22 = C35487h2.f133515a;
                                            interfaceC37214a2.unlock(null);
                                            return c35487h22;
                                        }
                                        return objM143544l;
                                    } catch (Throwable th4) {
                                        interfaceC37214a2 = interfaceC37214a;
                                        th2 = th4;
                                        interfaceC37214a2.unlock(null);
                                        throw th2;
                                    }
                                }
                            }

                            /* JADX WARN: Type inference failed for: r9v5, types: [T, kotlinx.coroutines.c2] */
                            @Override // androidx.lifecycle.LifecycleEventObserver
                            public final void onStateChanged(@NotNull LifecycleOwner lifecycleOwner, @NotNull Lifecycle.Event event) {
                                C35645f0.m144276p(lifecycleOwner, "<anonymous parameter 0>");
                                C35645f0.m144276p(event, "event");
                                if (event == eventUpTo) {
                                    objectRef3.element = C37084j.m152652f(interfaceC37110o0, null, null, new C17031(interfaceC37214aM153112b, interfaceC39214p, null), 3, null);
                                    return;
                                }
                                if (event == eventDownFrom) {
                                    InterfaceC36798c2 interfaceC36798c23 = objectRef3.element;
                                    if (interfaceC36798c23 != null) {
                                        InterfaceC36798c2.a.m151162b(interfaceC36798c23, null, 1, null);
                                    }
                                    objectRef3.element = null;
                                }
                                if (event == Lifecycle.Event.ON_DESTROY) {
                                    InterfaceC37109o<C35487h2> interfaceC37109o = c37114p;
                                    Result.C35324a c35324a = Result.Companion;
                                    interfaceC37109o.resumeWith(Result.m170506constructorimpl(C35487h2.f133515a));
                                }
                            }
                        };
                        objectRef.element = r42;
                        C35645f0.m144274n(r42, "null cannot be cast to non-null type androidx.lifecycle.LifecycleEventObserver");
                        lifecycle.addObserver((LifecycleEventObserver) r42);
                        Object result = c37114p.getResult();
                        if (result == C35460b.m143544l()) {
                            C33548f.m135800c(this);
                        }
                        if (result == objM143544l) {
                            return objM143544l;
                        }
                        objectRef2 = objectRef3;
                        interfaceC36798c22 = (InterfaceC36798c2) objectRef2.element;
                        if (interfaceC36798c22 != null) {
                        }
                        lifecycleEventObserver2 = (LifecycleEventObserver) objectRef.element;
                        if (lifecycleEventObserver2 != null) {
                        }
                        return C35487h2.f133515a;
                    } catch (Throwable th4) {
                        th2 = th4;
                        objectRef2 = objectRef3;
                        interfaceC36798c2 = (InterfaceC36798c2) objectRef2.element;
                        if (interfaceC36798c2 != null) {
                            InterfaceC36798c2.a.m151162b(interfaceC36798c2, null, 1, null);
                        }
                        lifecycleEventObserver = (LifecycleEventObserver) objectRef.element;
                        if (lifecycleEventObserver == null) {
                            this.$this_repeatOnLifecycle.removeObserver(lifecycleEventObserver);
                            throw th2;
                        }
                        throw th2;
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C17023(Lifecycle lifecycle, Lifecycle.State state, InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p, InterfaceC35446e<? super C17023> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$this_repeatOnLifecycle = lifecycle;
            this.$state = state;
            this.$block = interfaceC39214p;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
            C17023 c17023 = new C17023(this.$this_repeatOnLifecycle, this.$state, this.$block, interfaceC35446e);
            c17023.L$0 = obj;
            return c17023;
        }

        @Override // q50.InterfaceC39214p
        @Nullable
        public final Object invoke(@NotNull InterfaceC37110o0 interfaceC37110o0, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C17023) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objM143544l = C35460b.m143544l();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 == 1) {
                    C35328a1.m140697n(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                C35328a1.m140697n(obj);
                InterfaceC37110o0 interfaceC37110o0 = (InterfaceC37110o0) this.L$0;
                AbstractC37102m2 abstractC37102m2Mo151095n0 = C36829d1.m151623e().mo151095n0();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_repeatOnLifecycle, this.$state, interfaceC37110o0, this.$block, null);
                this.label = 1;
                if (C37017h.m152350h(abstractC37102m2Mo151095n0, anonymousClass1, this) == objM143544l) {
                    return objM143544l;
                }
            }
            return C35487h2.f133515a;
        }
    }

    @Nullable
    public static final Object repeatOnLifecycle(@NotNull Lifecycle lifecycle, @NotNull Lifecycle.State state, @NotNull InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        if (state == Lifecycle.State.INITIALIZED) {
            throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
        }
        if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
            return C35487h2.f133515a;
        }
        Object objM152719g = C37115p0.m152719g(new C17023(lifecycle, state, interfaceC39214p, null), interfaceC35446e);
        return objM152719g == C35460b.m143544l() ? objM152719g : C35487h2.f133515a;
    }

    @Nullable
    public static final Object repeatOnLifecycle(@NotNull LifecycleOwner lifecycleOwner, @NotNull Lifecycle.State state, @NotNull InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        Object objRepeatOnLifecycle = repeatOnLifecycle(lifecycleOwner.getLifecycle(), state, interfaceC39214p, interfaceC35446e);
        return objRepeatOnLifecycle == C35460b.m143544l() ? objRepeatOnLifecycle : C35487h2.f133515a;
    }
}
