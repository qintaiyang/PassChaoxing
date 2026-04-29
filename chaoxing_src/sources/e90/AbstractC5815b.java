package e90;

import androidx.camera.view.C0764k;
import f90.C5874c;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.InterfaceC6841d;
import p336rx.InterfaceC7141m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e90.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC5815b implements InterfaceC6841d, InterfaceC7141m {

    /* renamed from: b */
    public static final a f18239b = new a();

    /* renamed from: a */
    public final AtomicReference<InterfaceC7141m> f18240a = new AtomicReference<>();

    /* renamed from: a */
    public final void m19591a() {
        this.f18240a.set(f18239b);
    }

    @Override // p336rx.InterfaceC7141m
    public final boolean isUnsubscribed() {
        return this.f18240a.get() == f18239b;
    }

    @Override // p336rx.InterfaceC6841d
    public final void onSubscribe(InterfaceC7141m interfaceC7141m) {
        if (C0764k.m594a(this.f18240a, null, interfaceC7141m)) {
            onStart();
            return;
        }
        interfaceC7141m.unsubscribe();
        if (this.f18240a.get() != f18239b) {
            C5874c.m19755I(new IllegalStateException("Subscription already set!"));
        }
    }

    @Override // p336rx.InterfaceC7141m
    public final void unsubscribe() {
        InterfaceC7141m andSet;
        InterfaceC7141m interfaceC7141m = this.f18240a.get();
        a aVar = f18239b;
        if (interfaceC7141m == aVar || (andSet = this.f18240a.getAndSet(aVar)) == null || andSet == aVar) {
            return;
        }
        andSet.unsubscribe();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: e90.b$a */
    public static final class a implements InterfaceC7141m {
        @Override // p336rx.InterfaceC7141m
        public boolean isUnsubscribed() {
            return true;
        }

        @Override // p336rx.InterfaceC7141m
        public void unsubscribe() {
        }
    }

    public void onStart() {
    }
}
