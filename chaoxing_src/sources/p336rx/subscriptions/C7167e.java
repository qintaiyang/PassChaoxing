package p336rx.subscriptions;

import java.util.concurrent.Future;
import p336rx.InterfaceC7141m;
import p336rx.functions.InterfaceC6862a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.subscriptions.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7167e {

    /* renamed from: a */
    public static final b f22500a = new b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.subscriptions.e$a */
    public static final class a implements InterfaceC7141m {

        /* renamed from: a */
        public final Future<?> f22501a;

        @Override // p336rx.InterfaceC7141m
        public boolean isUnsubscribed() {
            return this.f22501a.isCancelled();
        }

        @Override // p336rx.InterfaceC7141m
        public void unsubscribe() {
            this.f22501a.cancel(true);
        }

        public a(Future<?> future) {
            this.f22501a = future;
        }
    }

    /* renamed from: c */
    public static InterfaceC7141m m23966c(Future<?> future) {
        return new a(future);
    }

    /* renamed from: d */
    public static C7164b m23967d(InterfaceC7141m... interfaceC7141mArr) {
        return new C7164b(interfaceC7141mArr);
    }

    /* renamed from: e */
    public static InterfaceC7141m m23968e() {
        return f22500a;
    }

    public C7167e() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: a */
    public static InterfaceC7141m m23964a(InterfaceC6862a interfaceC6862a) {
        return C7163a.m23953b(interfaceC6862a);
    }

    /* renamed from: b */
    public static InterfaceC7141m m23965b() {
        return C7163a.m23952a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.subscriptions.e$b */
    public static final class b implements InterfaceC7141m {
        @Override // p336rx.InterfaceC7141m
        public boolean isUnsubscribed() {
            return true;
        }

        @Override // p336rx.InterfaceC7141m
        public void unsubscribe() {
        }
    }
}
