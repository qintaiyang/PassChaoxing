package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlinx.coroutines.internal.C37055l0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.flow.internal.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36971g<T> extends C37055l0<T> {
    @Override // kotlinx.coroutines.JobSupport
    public boolean childCancelled(@NotNull Throwable th2) {
        if (th2 instanceof ChildCancelledException) {
            return true;
        }
        return cancelImpl$kotlinx_coroutines_core(th2);
    }

    public C36971g(@NotNull InterfaceC35450i interfaceC35450i, @NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        super(interfaceC35450i, interfaceC35446e);
    }
}
