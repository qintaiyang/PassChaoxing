package p933rx.subscriptions;

import java.util.concurrent.Future;
import p933rx.InterfaceC39924m;
import p933rx.functions.InterfaceC39645a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.subscriptions.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39950e {

    /* renamed from: a */
    public static final b f145724a = new b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.subscriptions.e$a */
    public static final class a implements InterfaceC39924m {

        /* renamed from: a */
        public final Future<?> f145725a;

        @Override // p933rx.InterfaceC39924m
        public boolean isUnsubscribed() {
            return this.f145725a.isCancelled();
        }

        @Override // p933rx.InterfaceC39924m
        public void unsubscribe() {
            this.f145725a.cancel(true);
        }

        public a(Future<?> future) {
            this.f145725a = future;
        }
    }

    /* renamed from: c */
    public static InterfaceC39924m m162412c(Future<?> future) {
        return new a(future);
    }

    /* renamed from: d */
    public static C39947b m162413d(InterfaceC39924m... interfaceC39924mArr) {
        return new C39947b(interfaceC39924mArr);
    }

    /* renamed from: e */
    public static InterfaceC39924m m162414e() {
        return f145724a;
    }

    public C39950e() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: a */
    public static InterfaceC39924m m162410a(InterfaceC39645a interfaceC39645a) {
        return C39946a.m162399b(interfaceC39645a);
    }

    /* renamed from: b */
    public static InterfaceC39924m m162411b() {
        return C39946a.m162398a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.subscriptions.e$b */
    public static final class b implements InterfaceC39924m {
        @Override // p933rx.InterfaceC39924m
        public boolean isUnsubscribed() {
            return true;
        }

        @Override // p933rx.InterfaceC39924m
        public void unsubscribe() {
        }
    }
}
