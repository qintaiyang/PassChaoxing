package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC37239y1
/* renamed from: kotlinx.coroutines.p2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37117p2 implements InterfaceC37014g1, InterfaceC37221u {

    /* renamed from: a */
    @NotNull
    public static final C37117p2 f137308a = new C37117p2();

    @Override // kotlinx.coroutines.InterfaceC37221u
    /* renamed from: a */
    public boolean mo152728a(@NotNull Throwable th2) {
        return false;
    }

    @Override // kotlinx.coroutines.InterfaceC37221u
    @Nullable
    public InterfaceC36798c2 getParent() {
        return null;
    }

    @NotNull
    public String toString() {
        return "NonDisposableHandle";
    }

    @Override // kotlinx.coroutines.InterfaceC37014g1
    public void dispose() {
    }
}
