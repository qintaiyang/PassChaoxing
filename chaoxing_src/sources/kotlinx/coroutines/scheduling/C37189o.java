package kotlinx.coroutines.scheduling;

import kotlin.coroutines.InterfaceC35450i;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.InterfaceC37170s1;
import kotlinx.coroutines.InterfaceC37239y1;
import kotlinx.coroutines.internal.C37068s;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.scheduling.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37189o extends CoroutineDispatcher {

    /* renamed from: a */
    @NotNull
    public static final C37189o f137478a = new C37189o();

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void dispatch(@NotNull InterfaceC35450i interfaceC35450i, @NotNull Runnable runnable) {
        C37177c.f137449g.m152985n0(runnable, C37188n.f137477j, false);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    @InterfaceC37239y1
    public void dispatchYield(@NotNull InterfaceC35450i interfaceC35450i, @NotNull Runnable runnable) {
        C37177c.f137449g.m152985n0(runnable, C37188n.f137477j, true);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    @InterfaceC37170s1
    @NotNull
    public CoroutineDispatcher limitedParallelism(int i11) {
        C37068s.m152564a(i11);
        if (i11 >= C37188n.f137471d) {
            return this;
        }
        return super.limitedParallelism(i11);
    }
}
