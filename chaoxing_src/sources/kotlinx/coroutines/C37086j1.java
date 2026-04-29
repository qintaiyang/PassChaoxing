package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.j1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37086j1 implements InterfaceC37231w1 {

    /* renamed from: a */
    public final boolean f137268a;

    @Override // kotlinx.coroutines.InterfaceC37231w1
    @Nullable
    /* renamed from: b */
    public C37107n2 mo151065b() {
        return null;
    }

    @Override // kotlinx.coroutines.InterfaceC37231w1
    public boolean isActive() {
        return this.f137268a;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Empty{");
        sb2.append(isActive() ? "Active" : "New");
        sb2.append('}');
        return sb2.toString();
    }

    public C37086j1(boolean z11) {
        this.f137268a = z11;
    }
}
