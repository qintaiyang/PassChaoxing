package kotlinx.coroutines.channels;

import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35450i;
import kotlinx.coroutines.C37095l0;
import kotlinx.coroutines.channels.InterfaceC36825s;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.channels.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36822p<E> extends C36814h<E> implements InterfaceC36823q<E> {
    public C36822p(@NotNull InterfaceC35450i interfaceC35450i, @NotNull InterfaceC36813g<E> interfaceC36813g) {
        super(interfaceC35450i, interfaceC36813g, true, true);
    }

    @Override // kotlinx.coroutines.channels.InterfaceC36823q
    /* renamed from: g */
    public /* bridge */ /* synthetic */ InterfaceC36825s mo151483g() {
        return m151492g();
    }

    @Override // kotlinx.coroutines.AbstractC36777a, kotlinx.coroutines.JobSupport, kotlinx.coroutines.InterfaceC36798c2
    public boolean isActive() {
        return super.isActive();
    }

    @Override // kotlinx.coroutines.AbstractC36777a
    /* renamed from: l0, reason: merged with bridge method [inline-methods] */
    public void onCompleted(@NotNull C35487h2 c35487h2) {
        InterfaceC36825s.a.m151612a(m151493k0(), null, 1, null);
    }

    @Override // kotlinx.coroutines.AbstractC36777a
    public void onCancelled(@NotNull Throwable th2, boolean z11) {
        if (!m151493k0().mo151191w(th2) && !z11) {
            C37095l0.m152673b(getContext(), th2);
        }
    }
}
