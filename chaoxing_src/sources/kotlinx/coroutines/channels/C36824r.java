package kotlinx.coroutines.channels;

import kotlinx.coroutines.C37114p;
import kotlinx.coroutines.InterfaceC37113o3;
import kotlinx.coroutines.internal.AbstractC37057m0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.channels.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36824r<E> implements InterfaceC37113o3 {

    /* renamed from: a */
    @InterfaceC38922g
    @NotNull
    public final C37114p<C36816j<? extends E>> f136809a;

    @Override // kotlinx.coroutines.InterfaceC37113o3
    public void invokeOnCancellation(@NotNull AbstractC37057m0<?> abstractC37057m0, int i11) {
        this.f136809a.invokeOnCancellation(abstractC37057m0, i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C36824r(@NotNull C37114p<? super C36816j<? extends E>> c37114p) {
        this.f136809a = c37114p;
    }
}
