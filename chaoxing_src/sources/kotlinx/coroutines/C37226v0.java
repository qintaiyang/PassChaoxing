package kotlinx.coroutines;

import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.C35645f0;
import kotlinx.coroutines.selects.InterfaceC37199e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.v0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37226v0<T> extends AbstractC36777a<T> implements InterfaceC37222u0<T> {
    public C37226v0(@NotNull InterfaceC35450i interfaceC35450i, boolean z11) {
        super(interfaceC35450i, true, z11);
    }

    /* renamed from: k0 */
    public static /* synthetic */ <T> Object m153167k0(C37226v0<T> c37226v0, InterfaceC35446e<? super T> interfaceC35446e) throws Throwable {
        Object objAwaitInternal = c37226v0.awaitInternal(interfaceC35446e);
        C35460b.m143544l();
        return objAwaitInternal;
    }

    @Override // kotlinx.coroutines.InterfaceC37222u0
    @NotNull
    /* renamed from: c0 */
    public InterfaceC37199e<T> mo153158c0() {
        InterfaceC37199e<T> interfaceC37199e = (InterfaceC37199e<T>) getOnAwaitInternal();
        C35645f0.m144274n(interfaceC37199e, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectClause1<T of kotlinx.coroutines.DeferredCoroutine>");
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
    public Object mo153160i(@NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        return m153167k0(this, interfaceC35446e);
    }
}
