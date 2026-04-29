package kotlinx.coroutines;

import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36742u;
import kotlin.coroutines.AbstractC35442a;
import kotlin.coroutines.AbstractC35443b;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35447f;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.internal.C37054l;
import kotlinx.coroutines.internal.C37066r;
import kotlinx.coroutines.internal.C37068s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class CoroutineDispatcher extends AbstractC35442a implements InterfaceC35447f {

    @NotNull
    public static final Key Key = new Key(null);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC36742u
    public static final class Key extends AbstractC35443b<InterfaceC35447f, CoroutineDispatcher> {
        public /* synthetic */ Key(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Key() {
            super(InterfaceC35447f.f133496v0, new InterfaceC39210l<InterfaceC35450i.b, CoroutineDispatcher>() { // from class: kotlinx.coroutines.CoroutineDispatcher.Key.1
                @Override // q50.InterfaceC39210l
                @Nullable
                public final CoroutineDispatcher invoke(@NotNull InterfaceC35450i.b bVar) {
                    if (bVar instanceof CoroutineDispatcher) {
                        return (CoroutineDispatcher) bVar;
                    }
                    return null;
                }
            });
        }
    }

    public abstract void dispatch(@NotNull InterfaceC35450i interfaceC35450i, @NotNull Runnable runnable);

    public boolean isDispatchNeeded(@NotNull InterfaceC35450i interfaceC35450i) {
        return true;
    }

    public CoroutineDispatcher() {
        super(InterfaceC35447f.f133496v0);
    }

    @Override // kotlin.coroutines.InterfaceC35447f
    @NotNull
    public final <T> InterfaceC35446e<T> interceptContinuation(@NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        return new C37054l(this, interfaceC35446e);
    }

    @Override // kotlin.coroutines.InterfaceC35447f
    public final void releaseInterceptedContinuation(@NotNull InterfaceC35446e<?> interfaceC35446e) {
        C35645f0.m144274n(interfaceC35446e, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        ((C37054l) interfaceC35446e).release$kotlinx_coroutines_core();
    }

    @NotNull
    public String toString() {
        return C37125r0.m152748a(this) + '@' + C37125r0.m152749b(this);
    }

    @InterfaceC37239y1
    public void dispatchYield(@NotNull InterfaceC35450i interfaceC35450i, @NotNull Runnable runnable) {
        dispatch(interfaceC35450i, runnable);
    }

    @Override // kotlin.coroutines.AbstractC35442a, kotlin.coroutines.InterfaceC35450i.b, kotlin.coroutines.InterfaceC35450i
    @Nullable
    public <E extends InterfaceC35450i.b> E get(@NotNull InterfaceC35450i.c<E> cVar) {
        return (E) InterfaceC35447f.a.m143512b(this, cVar);
    }

    @InterfaceC37170s1
    @NotNull
    public CoroutineDispatcher limitedParallelism(int i11) {
        C37068s.m152564a(i11);
        return new C37066r(this, i11);
    }

    @Override // kotlin.coroutines.AbstractC35442a, kotlin.coroutines.InterfaceC35450i.b, kotlin.coroutines.InterfaceC35450i
    @NotNull
    public InterfaceC35450i minusKey(@NotNull InterfaceC35450i.c<?> cVar) {
        return InterfaceC35447f.a.m143513c(this, cVar);
    }

    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "Operator '+' on two CoroutineDispatcher objects is meaningless. CoroutineDispatcher is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The dispatcher to the right of `+` just replaces the dispatcher to the left.")
    @NotNull
    public final CoroutineDispatcher plus(@NotNull CoroutineDispatcher coroutineDispatcher) {
        return coroutineDispatcher;
    }
}
