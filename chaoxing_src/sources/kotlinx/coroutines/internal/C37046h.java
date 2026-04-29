package kotlinx.coroutines.internal;

import kotlin.coroutines.InterfaceC35450i;
import kotlinx.coroutines.InterfaceC37110o0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.internal.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37046h implements InterfaceC37110o0 {

    /* renamed from: a */
    @NotNull
    public final InterfaceC35450i f137205a;

    @Override // kotlinx.coroutines.InterfaceC37110o0
    @NotNull
    public InterfaceC35450i getCoroutineContext() {
        return this.f137205a;
    }

    @NotNull
    public String toString() {
        return "CoroutineScope(coroutineContext=" + getCoroutineContext() + ')';
    }

    public C37046h(@NotNull InterfaceC35450i interfaceC35450i) {
        this.f137205a = interfaceC35450i;
    }
}
