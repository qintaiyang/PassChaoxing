package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import h50.InterfaceC33546d;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.C35645f0;
import kotlinx.coroutines.C36829d1;
import kotlinx.coroutines.C37020h2;
import kotlinx.coroutines.C37084j;
import kotlinx.coroutines.InterfaceC37110o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class LifecycleCoroutineScopeImpl extends LifecycleCoroutineScope implements LifecycleEventObserver {

    @NotNull
    private final InterfaceC35450i coroutineContext;

    @NotNull
    private final Lifecycle lifecycle;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1", m135786f = "Lifecycle.kt", m135787i = {}, m135788l = {}, m135789m = "invokeSuspend", m135790n = {}, m135791s = {})
    /* renamed from: androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1 */
    public static final class C16991 extends SuspendLambda implements InterfaceC39214p<InterfaceC37110o0, InterfaceC35446e<? super C35487h2>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C16991(InterfaceC35446e<? super C16991> interfaceC35446e) {
            super(2, interfaceC35446e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final InterfaceC35446e<C35487h2> create(@Nullable Object obj, @NotNull InterfaceC35446e<?> interfaceC35446e) {
            C16991 c16991 = LifecycleCoroutineScopeImpl.this.new C16991(interfaceC35446e);
            c16991.L$0 = obj;
            return c16991;
        }

        @Override // q50.InterfaceC39214p
        @Nullable
        public final Object invoke(@NotNull InterfaceC37110o0 interfaceC37110o0, @Nullable InterfaceC35446e<? super C35487h2> interfaceC35446e) {
            return ((C16991) create(interfaceC37110o0, interfaceC35446e)).invokeSuspend(C35487h2.f133515a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            C35460b.m143544l();
            if (this.label == 0) {
                C35328a1.m140697n(obj);
                InterfaceC37110o0 interfaceC37110o0 = (InterfaceC37110o0) this.L$0;
                if (LifecycleCoroutineScopeImpl.this.getLifecycle$lifecycle_common().getCurrentState().compareTo(Lifecycle.State.INITIALIZED) < 0) {
                    C37020h2.m152365i(interfaceC37110o0.getCoroutineContext(), null, 1, null);
                } else {
                    LifecycleCoroutineScopeImpl.this.getLifecycle$lifecycle_common().addObserver(LifecycleCoroutineScopeImpl.this);
                }
                return C35487h2.f133515a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public LifecycleCoroutineScopeImpl(@NotNull Lifecycle lifecycle, @NotNull InterfaceC35450i coroutineContext) {
        C35645f0.m144276p(lifecycle, "lifecycle");
        C35645f0.m144276p(coroutineContext, "coroutineContext");
        this.lifecycle = lifecycle;
        this.coroutineContext = coroutineContext;
        if (getLifecycle$lifecycle_common().getCurrentState() == Lifecycle.State.DESTROYED) {
            C37020h2.m152365i(getCoroutineContext(), null, 1, null);
        }
    }

    @Override // kotlinx.coroutines.InterfaceC37110o0
    @NotNull
    public InterfaceC35450i getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // androidx.lifecycle.LifecycleCoroutineScope
    @NotNull
    public Lifecycle getLifecycle$lifecycle_common() {
        return this.lifecycle;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(@NotNull LifecycleOwner source, @NotNull Lifecycle.Event event) {
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(event, "event");
        if (getLifecycle$lifecycle_common().getCurrentState().compareTo(Lifecycle.State.DESTROYED) <= 0) {
            getLifecycle$lifecycle_common().removeObserver(this);
            C37020h2.m152365i(getCoroutineContext(), null, 1, null);
        }
    }

    public final void register() {
        C37084j.m152652f(this, C36829d1.m151623e().mo151095n0(), null, new C16991(null), 2, null);
    }
}
