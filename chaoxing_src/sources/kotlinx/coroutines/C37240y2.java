package kotlinx.coroutines;

import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35450i;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.y2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C37240y2 extends AbstractC36777a<C35487h2> {
    public C37240y2(@NotNull InterfaceC35450i interfaceC35450i, boolean z11) {
        super(interfaceC35450i, true, z11);
    }

    @Override // kotlinx.coroutines.JobSupport
    public boolean handleJobException(@NotNull Throwable th2) {
        C37095l0.m152673b(getContext(), th2);
        return true;
    }
}
