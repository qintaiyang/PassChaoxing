package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.C35645f0;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.channels.InterfaceC36823q;
import kotlinx.coroutines.channels.InterfaceC36825s;
import kotlinx.coroutines.flow.C36953g;
import kotlinx.coroutines.flow.InterfaceC36951e;
import kotlinx.coroutines.flow.InterfaceC36952f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class FlowExtKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1", m135786f = "FlowExt.kt", m135787i = {0}, m135788l = {91}, m135789m = "invokeSuspend", m135790n = {"$this$callbackFlow"}, m135791s = {"L$0"})
    /* renamed from: androidx.lifecycle.FlowExtKt$flowWithLifecycle$1 */
    public static final class C16941<T> extends SuspendLambda implements InterfaceC39214p<InterfaceC36823q<? super T>, InterfaceC35446e<? super C35487h2>, Object> {
        final /* synthetic */ Lifecycle $lifecycle;
        final /* synthetic */ Lifecycle.State $minActiveState;
        final /* synthetic */ InterfaceC36951e<T> $this_flowWithLifecycle;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @InterfaceC33546d(m135785c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1", m135786f = "FlowExt.kt", m135787i = {}, m135788l = {92}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
        /* renamed from: androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
            final /* synthetic */ InterfaceC36823q<T> $$this$callbackFlow;
            final /* synthetic */ InterfaceC36951e<T> $this_flowWithLifecycle;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(InterfaceC36951e<? extends T> interfaceC36951e, InterfaceC36823q<? super T> interfaceC36823q, InterfaceC35446e<? super AnonymousClass1> interfaceC35446e) {
                super(2, interfaceC35446e);
                this.$this_flowWithLifecycle = interfaceC36951e;
                this.$$this$callbackFlow = interfaceC36823q;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
                return new AnonymousClass1(this.$this_flowWithLifecycle, this.$$this$callbackFlow, interfaceC35446e);
            }

            @Override // q50.InterfaceC39214p
            @Nullable
            public final Object invoke(@NotNull InterfaceC37110o0 interfaceC37110o0, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
                return ((AnonymousClass1) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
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
                    InterfaceC36951e<T> interfaceC36951e = this.$this_flowWithLifecycle;
                    final InterfaceC36823q<T> interfaceC36823q = this.$$this$callbackFlow;
                    InterfaceC36952f<? super T> interfaceC36952f = new InterfaceC36952f() { // from class: androidx.lifecycle.FlowExtKt.flowWithLifecycle.1.1.1
                        @Override // kotlinx.coroutines.flow.InterfaceC36952f
                        @Nullable
                        public final Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
                            Object objMo151192x = interfaceC36823q.mo151192x(t11, interfaceC35446e);
                            return objMo151192x == C35460b.m143544l() ? objMo151192x : C35487h2.f133515a;
                        }
                    };
                    this.label = 1;
                    if (interfaceC36951e.collect(interfaceC36952f, this) == objM143544l) {
                        return objM143544l;
                    }
                }
                return C35487h2.f133515a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C16941(Lifecycle lifecycle, Lifecycle.State state, InterfaceC36951e<? extends T> interfaceC36951e, InterfaceC35446e<? super C16941> interfaceC35446e) {
            super(2, interfaceC35446e);
            this.$lifecycle = lifecycle;
            this.$minActiveState = state;
            this.$this_flowWithLifecycle = interfaceC36951e;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
            C16941 c16941 = new C16941(this.$lifecycle, this.$minActiveState, this.$this_flowWithLifecycle, interfaceC35446e);
            c16941.L$0 = obj;
            return c16941;
        }

        @Override // q50.InterfaceC39214p
        @Nullable
        public final Object invoke(@NotNull InterfaceC36823q<? super T> interfaceC36823q, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C16941) create(interfaceC36823q, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            InterfaceC36823q interfaceC36823q;
            Object objM143544l = C35460b.m143544l();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 == 1) {
                    interfaceC36823q = (InterfaceC36823q) this.L$0;
                    C35328a1.m140697n(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                C35328a1.m140697n(obj);
                InterfaceC36823q interfaceC36823q2 = (InterfaceC36823q) this.L$0;
                Lifecycle lifecycle = this.$lifecycle;
                Lifecycle.State state = this.$minActiveState;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_flowWithLifecycle, interfaceC36823q2, null);
                this.L$0 = interfaceC36823q2;
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, anonymousClass1, this) == objM143544l) {
                    return objM143544l;
                }
                interfaceC36823q = interfaceC36823q2;
            }
            InterfaceC36825s.a.m151612a(interfaceC36823q, null, 1, null);
            return C35487h2.f133515a;
        }
    }

    @NotNull
    public static final <T> InterfaceC36951e<T> flowWithLifecycle(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull Lifecycle lifecycle, @NotNull Lifecycle.State minActiveState) {
        C35645f0.m144276p(interfaceC36951e, "<this>");
        C35645f0.m144276p(lifecycle, "lifecycle");
        C35645f0.m144276p(minActiveState, "minActiveState");
        return C36953g.m152211s(new C16941(lifecycle, minActiveState, interfaceC36951e, null));
    }

    public static /* synthetic */ InterfaceC36951e flowWithLifecycle$default(InterfaceC36951e interfaceC36951e, Lifecycle lifecycle, Lifecycle.State state, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            state = Lifecycle.State.STARTED;
        }
        return flowWithLifecycle(interfaceC36951e, lifecycle, state);
    }
}
