package kotlinx.coroutines.rx2;

import io.reactivex.InterfaceC34352g0;
import io.reactivex.InterfaceC34876t;
import io.reactivex.disposables.InterfaceC34340b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.channels.BufferedChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38939x;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.rx2.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37167s<T> extends BufferedChannel<T> implements InterfaceC34352g0<T>, InterfaceC34876t<T> {

    /* renamed from: m */
    @NotNull
    public static final AtomicReferenceFieldUpdater f137419m = AtomicReferenceFieldUpdater.newUpdater(C37167s.class, Object.class, "_subscription");

    @InterfaceC38939x
    @Nullable
    private volatile Object _subscription;

    /* JADX WARN: Multi-variable type inference failed */
    public C37167s() {
        super(Integer.MAX_VALUE, null, 2, 0 == true ? 1 : 0);
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onComplete() {
        mo151191w(null);
    }

    @Override // kotlinx.coroutines.channels.BufferedChannel
    /* renamed from: I0 */
    public void mo151253I0() {
        InterfaceC34340b interfaceC34340b = (InterfaceC34340b) f137419m.getAndSet(this, null);
        if (interfaceC34340b != null) {
            interfaceC34340b.dispose();
        }
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onSubscribe(@NotNull InterfaceC34340b interfaceC34340b) {
        f137419m.set(this, interfaceC34340b);
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onError(@NotNull Throwable th2) {
        mo151191w(th2);
    }

    @Override // io.reactivex.InterfaceC34352g0
    public void onNext(@NotNull T t11) {
        mo151188e(t11);
    }

    @Override // io.reactivex.InterfaceC34876t
    public void onSuccess(@NotNull T t11) {
        mo151188e(t11);
        mo151191w(null);
    }
}
