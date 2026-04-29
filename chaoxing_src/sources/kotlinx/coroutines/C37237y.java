package kotlinx.coroutines;

import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.C35645f0;
import kotlinx.coroutines.selects.InterfaceC37199e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37237y<T> extends JobSupport implements InterfaceC37233x<T> {
    public C37237y(@Nullable InterfaceC36798c2 interfaceC36798c2) {
        super(true);
        initParentJob(interfaceC36798c2);
    }

    @Override // kotlinx.coroutines.JobSupport
    public boolean getOnCancelComplete$kotlinx_coroutines_core() {
        return true;
    }

    @Override // kotlinx.coroutines.InterfaceC37233x
    /* renamed from: a */
    public boolean mo153177a(@NotNull Throwable th2) {
        return makeCompleting$kotlinx_coroutines_core(new C36796c0(th2, false, 2, null));
    }

    @Override // kotlinx.coroutines.InterfaceC37222u0
    @NotNull
    /* renamed from: c0 */
    public InterfaceC37199e<T> mo153158c0() {
        InterfaceC37199e<T> interfaceC37199e = (InterfaceC37199e<T>) getOnAwaitInternal();
        C35645f0.m144274n(interfaceC37199e, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectClause1<T of kotlinx.coroutines.CompletableDeferredImpl>");
        return interfaceC37199e;
    }

    @Override // kotlinx.coroutines.InterfaceC37222u0
    /* renamed from: h */
    public T mo153159h() {
        return (T) getCompletedInternal$kotlinx_coroutines_core();
    }

    @Override // kotlinx.coroutines.InterfaceC37222u0
    @Nullable
    /* renamed from: i */
    public Object mo153160i(@NotNull InterfaceC35446e<? super T> interfaceC35446e) throws Throwable {
        Object objAwaitInternal = awaitInternal(interfaceC35446e);
        C35460b.m143544l();
        return objAwaitInternal;
    }

    @Override // kotlinx.coroutines.InterfaceC37233x
    /* renamed from: q */
    public boolean mo153178q(T t11) {
        return makeCompleting$kotlinx_coroutines_core(t11);
    }
}
