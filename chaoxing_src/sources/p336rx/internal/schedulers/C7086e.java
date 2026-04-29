package p336rx.internal.schedulers;

import java.util.concurrent.TimeUnit;
import p336rx.AbstractC6889h;
import p336rx.InterfaceC7141m;
import p336rx.functions.InterfaceC6862a;
import p336rx.subscriptions.C7163a;
import p336rx.subscriptions.C7167e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.schedulers.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7086e extends AbstractC6889h {

    /* renamed from: a */
    public static final C7086e f22214a = new C7086e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.schedulers.e$a */
    public final class a extends AbstractC6889h.a implements InterfaceC7141m {

        /* renamed from: a */
        public final C7163a f22215a = new C7163a();

        @Override // p336rx.AbstractC6889h.a
        public InterfaceC7141m schedule(InterfaceC6862a interfaceC6862a, long j9, TimeUnit timeUnit) {
            return schedule(new C7091j(interfaceC6862a, this, C7086e.this.mo19993b() + timeUnit.toMillis(j9)));
        }

        public a() {
        }

        @Override // p336rx.InterfaceC7141m
        public boolean isUnsubscribed() {
            return this.f22215a.isUnsubscribed();
        }

        @Override // p336rx.InterfaceC7141m
        public void unsubscribe() {
            this.f22215a.unsubscribe();
        }

        @Override // p336rx.AbstractC6889h.a
        public InterfaceC7141m schedule(InterfaceC6862a interfaceC6862a) {
            interfaceC6862a.call();
            return C7167e.m23968e();
        }
    }

    @Override // p336rx.AbstractC6889h
    /* renamed from: a */
    public AbstractC6889h.a mo19979a() {
        return new a();
    }
}
