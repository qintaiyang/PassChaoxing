package p933rx.subscriptions;

import androidx.camera.view.C0959k;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p933rx.InterfaceC39924m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class RefCountSubscription implements InterfaceC39924m {

    /* renamed from: c */
    public static final C39945a f145713c = new C39945a(false, 0);

    /* renamed from: a */
    public final InterfaceC39924m f145714a;

    /* renamed from: b */
    public final AtomicReference<C39945a> f145715b = new AtomicReference<>(f145713c);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.subscriptions.RefCountSubscription$a */
    public static final class C39945a {

        /* renamed from: a */
        public final boolean f145716a;

        /* renamed from: b */
        public final int f145717b;

        /* renamed from: a */
        public C39945a m162395a() {
            return new C39945a(this.f145716a, this.f145717b + 1);
        }

        /* renamed from: b */
        public C39945a m162396b() {
            return new C39945a(this.f145716a, this.f145717b - 1);
        }

        /* renamed from: c */
        public C39945a m162397c() {
            return new C39945a(true, this.f145717b);
        }

        public C39945a(boolean z11, int i11) {
            this.f145716a = z11;
            this.f145717b = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class InnerSubscription extends AtomicInteger implements InterfaceC39924m {
        private static final long serialVersionUID = 7005765588239987643L;
        final RefCountSubscription parent;

        @Override // p933rx.InterfaceC39924m
        public void unsubscribe() {
            if (compareAndSet(0, 1)) {
                this.parent.m162393b();
            }
        }

        public InnerSubscription(RefCountSubscription refCountSubscription) {
            this.parent = refCountSubscription;
        }

        @Override // p933rx.InterfaceC39924m
        public boolean isUnsubscribed() {
            if (get() != 0) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: a */
    public InterfaceC39924m m162392a() {
        C39945a c39945a;
        AtomicReference<C39945a> atomicReference = this.f145715b;
        do {
            c39945a = atomicReference.get();
            if (c39945a.f145716a) {
                return C39950e.m162414e();
            }
        } while (!C0959k.m1530a(atomicReference, c39945a, c39945a.m162395a()));
        return new InnerSubscription(this);
    }

    /* renamed from: b */
    public void m162393b() {
        C39945a c39945a;
        C39945a c39945aM162396b;
        AtomicReference<C39945a> atomicReference = this.f145715b;
        do {
            c39945a = atomicReference.get();
            c39945aM162396b = c39945a.m162396b();
        } while (!C0959k.m1530a(atomicReference, c39945a, c39945aM162396b));
        m162394c(c39945aM162396b);
    }

    /* renamed from: c */
    public final void m162394c(C39945a c39945a) {
        if (c39945a.f145716a && c39945a.f145717b == 0) {
            this.f145714a.unsubscribe();
        }
    }

    @Override // p933rx.InterfaceC39924m
    public boolean isUnsubscribed() {
        return this.f145715b.get().f145716a;
    }

    @Override // p933rx.InterfaceC39924m
    public void unsubscribe() {
        C39945a c39945a;
        C39945a c39945aM162397c;
        AtomicReference<C39945a> atomicReference = this.f145715b;
        do {
            c39945a = atomicReference.get();
            if (c39945a.f145716a) {
                return;
            } else {
                c39945aM162397c = c39945a.m162397c();
            }
        } while (!C0959k.m1530a(atomicReference, c39945a, c39945aM162397c));
        m162394c(c39945aM162397c);
    }

    public RefCountSubscription(InterfaceC39924m interfaceC39924m) {
        if (interfaceC39924m != null) {
            this.f145714a = interfaceC39924m;
            return;
        }
        throw new IllegalArgumentException("s");
    }
}
