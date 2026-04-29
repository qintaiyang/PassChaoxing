package kotlinx.coroutines.internal;

import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.internal.j0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37051j0 {

    /* renamed from: a */
    @InterfaceC38922g
    @NotNull
    public final LockFreeLinkedListNode f137207a;

    @NotNull
    public String toString() {
        return "Removed[" + this.f137207a + ']';
    }

    public C37051j0(@NotNull LockFreeLinkedListNode lockFreeLinkedListNode) {
        this.f137207a = lockFreeLinkedListNode;
    }
}
