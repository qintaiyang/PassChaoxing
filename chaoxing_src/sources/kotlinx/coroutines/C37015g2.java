package kotlinx.coroutines;

import java.util.concurrent.Future;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.g2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final /* synthetic */ class C37015g2 {
    /* renamed from: a */
    public static final void m152340a(@NotNull InterfaceC37109o<?> interfaceC37109o, @NotNull Future<?> future) {
        interfaceC37109o.invokeOnCancellation(new C37089k(future));
    }

    @InterfaceC37239y1
    @NotNull
    /* renamed from: b */
    public static final InterfaceC37014g1 m152341b(@NotNull InterfaceC36798c2 interfaceC36798c2, @NotNull Future<?> future) {
        return interfaceC36798c2.invokeOnCompletion(new C37094l(future));
    }
}
