package p336rx.subscriptions;

import androidx.camera.view.C0764k;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p336rx.InterfaceC7141m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class RefCountSubscription implements InterfaceC7141m {

    /* renamed from: c */
    public static final C7162a f22489c = new C7162a(false, 0);

    /* renamed from: a */
    public final InterfaceC7141m f22490a;

    /* renamed from: b */
    public final AtomicReference<C7162a> f22491b = new AtomicReference<>(f22489c);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.subscriptions.RefCountSubscription$a */
    public static final class C7162a {

        /* renamed from: a */
        public final boolean f22492a;

        /* renamed from: b */
        public final int f22493b;

        /* renamed from: a */
        public C7162a m23949a() {
            return new C7162a(this.f22492a, this.f22493b + 1);
        }

        /* renamed from: b */
        public C7162a m23950b() {
            return new C7162a(this.f22492a, this.f22493b - 1);
        }

        /* renamed from: c */
        public C7162a m23951c() {
            return new C7162a(true, this.f22493b);
        }

        public C7162a(boolean z9, int i9) {
            this.f22492a = z9;
            this.f22493b = i9;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class InnerSubscription extends AtomicInteger implements InterfaceC7141m {
        private static final long serialVersionUID = 7005765588239987643L;
        final RefCountSubscription parent;

        @Override // p336rx.InterfaceC7141m
        public void unsubscribe() {
            if (compareAndSet(0, 1)) {
                this.parent.m23947b();
            }
        }

        public InnerSubscription(RefCountSubscription refCountSubscription) {
            this.parent = refCountSubscription;
        }

        @Override // p336rx.InterfaceC7141m
        public boolean isUnsubscribed() {
            if (get() != 0) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: a */
    public InterfaceC7141m m23946a() {
        C7162a c7162a;
        AtomicReference<C7162a> atomicReference = this.f22491b;
        do {
            c7162a = atomicReference.get();
            if (c7162a.f22492a) {
                return C7167e.m23968e();
            }
        } while (!C0764k.m594a(atomicReference, c7162a, c7162a.m23949a()));
        return new InnerSubscription(this);
    }

    /* renamed from: b */
    public void m23947b() {
        C7162a c7162a;
        C7162a c7162aM23950b;
        AtomicReference<C7162a> atomicReference = this.f22491b;
        do {
            c7162a = atomicReference.get();
            c7162aM23950b = c7162a.m23950b();
        } while (!C0764k.m594a(atomicReference, c7162a, c7162aM23950b));
        m23948c(c7162aM23950b);
    }

    /* renamed from: c */
    public final void m23948c(C7162a c7162a) {
        if (c7162a.f22492a && c7162a.f22493b == 0) {
            this.f22490a.unsubscribe();
        }
    }

    @Override // p336rx.InterfaceC7141m
    public boolean isUnsubscribed() {
        return this.f22491b.get().f22492a;
    }

    @Override // p336rx.InterfaceC7141m
    public void unsubscribe() {
        C7162a c7162a;
        C7162a c7162aM23951c;
        AtomicReference<C7162a> atomicReference = this.f22491b;
        do {
            c7162a = atomicReference.get();
            if (c7162a.f22492a) {
                return;
            } else {
                c7162aM23951c = c7162a.m23951c();
            }
        } while (!C0764k.m594a(atomicReference, c7162a, c7162aM23951c));
        m23948c(c7162aM23951c);
    }

    public RefCountSubscription(InterfaceC7141m interfaceC7141m) {
        if (interfaceC7141m != null) {
            this.f22490a = interfaceC7141m;
            return;
        }
        throw new IllegalArgumentException("s");
    }
}
