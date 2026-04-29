package kotlinx.coroutines.flow;

import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class StartedLazily implements InterfaceC36988r {
    @Override // kotlinx.coroutines.flow.InterfaceC36988r
    @NotNull
    /* renamed from: a */
    public InterfaceC36951e<SharingCommand> mo152057a(@NotNull InterfaceC36991u<Integer> interfaceC36991u) {
        return C36953g.m152099J0(new StartedLazily$command$1(interfaceC36991u, null));
    }

    @NotNull
    public String toString() {
        return "SharingStarted.Lazily";
    }
}
