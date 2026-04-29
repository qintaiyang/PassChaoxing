package p933rx.internal.schedulers;

import java.util.concurrent.TimeUnit;
import p933rx.AbstractC39672h;
import p933rx.InterfaceC39924m;
import p933rx.functions.InterfaceC39645a;
import p933rx.subscriptions.C39946a;
import p933rx.subscriptions.C39950e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.schedulers.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39869e extends AbstractC39672h {

    /* renamed from: a */
    public static final C39869e f145438a = new C39869e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.schedulers.e$a */
    public final class a extends AbstractC39672h.a implements InterfaceC39924m {

        /* renamed from: a */
        public final C39946a f145439a = new C39946a();

        @Override // p933rx.AbstractC39672h.a
        public InterfaceC39924m schedule(InterfaceC39645a interfaceC39645a, long j11, TimeUnit timeUnit) {
            return schedule(new C39874j(interfaceC39645a, this, C39869e.this.mo135088b() + timeUnit.toMillis(j11)));
        }

        public a() {
        }

        @Override // p933rx.InterfaceC39924m
        public boolean isUnsubscribed() {
            return this.f145439a.isUnsubscribed();
        }

        @Override // p933rx.InterfaceC39924m
        public void unsubscribe() {
            this.f145439a.unsubscribe();
        }

        @Override // p933rx.AbstractC39672h.a
        public InterfaceC39924m schedule(InterfaceC39645a interfaceC39645a) {
            interfaceC39645a.call();
            return C39950e.m162414e();
        }
    }

    @Override // p933rx.AbstractC39672h
    /* renamed from: a */
    public AbstractC39672h.a mo135074a() {
        return new a();
    }
}
