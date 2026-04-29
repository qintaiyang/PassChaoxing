package kotlinx.coroutines.rx2;

import io.reactivex.InterfaceC34862s;
import kotlin.C36585s;
import kotlin.coroutines.InterfaceC35450i;
import kotlinx.coroutines.AbstractC36777a;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.rx2.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37155g<T> extends AbstractC36777a<T> {

    /* renamed from: a */
    @NotNull
    public final InterfaceC34862s<T> f137400a;

    public C37155g(@NotNull InterfaceC35450i interfaceC35450i, @NotNull InterfaceC34862s<T> interfaceC34862s) {
        super(interfaceC35450i, false, true);
        this.f137400a = interfaceC34862s;
    }

    @Override // kotlinx.coroutines.AbstractC36777a
    public void onCancelled(@NotNull Throwable th2, boolean z11) {
        try {
            if (this.f137400a.tryOnError(th2)) {
                return;
            }
        } catch (Throwable th3) {
            C36585s.m149258a(th2, th3);
        }
        C37150b.m152899a(th2, getContext());
    }

    @Override // kotlinx.coroutines.AbstractC36777a
    public void onCompleted(T t11) {
        try {
            if (t11 == null) {
                this.f137400a.onComplete();
            } else {
                this.f137400a.onSuccess(t11);
            }
        } catch (Throwable th2) {
            C37150b.m152899a(th2, getContext());
        }
    }
}
