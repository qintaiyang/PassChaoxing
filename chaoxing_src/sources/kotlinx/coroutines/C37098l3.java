package kotlinx.coroutines;

import kotlin.coroutines.InterfaceC35450i;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.l3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37098l3 extends CoroutineDispatcher {

    /* renamed from: a */
    @NotNull
    public static final C37098l3 f137291a = new C37098l3();

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public boolean isDispatchNeeded(@NotNull InterfaceC35450i interfaceC35450i) {
        return false;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void dispatch(@NotNull InterfaceC35450i interfaceC35450i, @NotNull Runnable runnable) {
        C37118p3 c37118p3 = (C37118p3) interfaceC35450i.get(C37118p3.f137309b);
        if (c37118p3 == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        c37118p3.f137310a = true;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    @InterfaceC37170s1
    @NotNull
    public CoroutineDispatcher limitedParallelism(int i11) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    @NotNull
    public String toString() {
        return "Dispatchers.Unconfined";
    }
}
