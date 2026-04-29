package kotlinx.coroutines.rx2;

import io.reactivex.InterfaceC34335c;
import kotlin.C35487h2;
import kotlin.C36585s;
import kotlin.coroutines.InterfaceC35450i;
import kotlinx.coroutines.AbstractC36777a;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.rx2.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37151c extends AbstractC36777a<C35487h2> {

    /* renamed from: a */
    @NotNull
    public final InterfaceC34335c f137394a;

    public C37151c(@NotNull InterfaceC35450i interfaceC35450i, @NotNull InterfaceC34335c interfaceC34335c) {
        super(interfaceC35450i, false, true);
        this.f137394a = interfaceC34335c;
    }

    @Override // kotlinx.coroutines.AbstractC36777a
    /* renamed from: k0, reason: merged with bridge method [inline-methods] */
    public void onCompleted(@NotNull C35487h2 c35487h2) {
        try {
            this.f137394a.onComplete();
        } catch (Throwable th2) {
            C37150b.m152899a(th2, getContext());
        }
    }

    @Override // kotlinx.coroutines.AbstractC36777a
    public void onCancelled(@NotNull Throwable th2, boolean z11) {
        try {
            if (this.f137394a.tryOnError(th2)) {
                return;
            }
        } catch (Throwable th3) {
            C36585s.m149258a(th2, th3);
        }
        C37150b.m152899a(th2, getContext());
    }
}
