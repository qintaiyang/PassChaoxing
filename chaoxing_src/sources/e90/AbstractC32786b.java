package e90;

import androidx.camera.view.C0959k;
import f90.C33015c;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.InterfaceC39624d;
import p933rx.InterfaceC39924m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e90.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC32786b implements InterfaceC39624d, InterfaceC39924m {

    /* renamed from: b */
    public static final a f126380b = new a();

    /* renamed from: a */
    public final AtomicReference<InterfaceC39924m> f126381a = new AtomicReference<>();

    /* renamed from: a */
    public final void m133278a() {
        this.f126381a.set(f126380b);
    }

    @Override // p933rx.InterfaceC39924m
    public final boolean isUnsubscribed() {
        return this.f126381a.get() == f126380b;
    }

    @Override // p933rx.InterfaceC39624d
    public final void onSubscribe(InterfaceC39924m interfaceC39924m) {
        if (C0959k.m1530a(this.f126381a, null, interfaceC39924m)) {
            onStart();
            return;
        }
        interfaceC39924m.unsubscribe();
        if (this.f126381a.get() != f126380b) {
            C33015c.m134136I(new IllegalStateException("Subscription already set!"));
        }
    }

    @Override // p933rx.InterfaceC39924m
    public final void unsubscribe() {
        InterfaceC39924m andSet;
        InterfaceC39924m interfaceC39924m = this.f126381a.get();
        a aVar = f126380b;
        if (interfaceC39924m == aVar || (andSet = this.f126381a.getAndSet(aVar)) == null || andSet == aVar) {
            return;
        }
        andSet.unsubscribe();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e90.b$a */
    public static final class a implements InterfaceC39924m {
        @Override // p933rx.InterfaceC39924m
        public boolean isUnsubscribed() {
            return true;
        }

        @Override // p933rx.InterfaceC39924m
        public void unsubscribe() {
        }
    }

    public void onStart() {
    }
}
