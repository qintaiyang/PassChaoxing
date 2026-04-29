package p336rx.internal.operators;

import java.util.concurrent.atomic.AtomicInteger;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.operators.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC7011n<T, R> extends AbstractC7140l<T> {

    /* renamed from: j */
    public static final int f21609j = 0;

    /* renamed from: k */
    public static final int f21610k = 1;

    /* renamed from: l */
    public static final int f21611l = 2;

    /* renamed from: m */
    public static final int f21612m = 3;

    /* renamed from: f */
    public final AbstractC7140l<? super R> f21613f;

    /* renamed from: g */
    public boolean f21614g;

    /* renamed from: h */
    public R f21615h;

    /* renamed from: i */
    public final AtomicInteger f21616i = new AtomicInteger();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.n$a */
    public static final class a implements InterfaceC6888g {

        /* renamed from: a */
        public final AbstractC7011n<?, ?> f21617a;

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            this.f21617a.m23455Q(j9);
        }

        public a(AbstractC7011n<?, ?> abstractC7011n) {
            this.f21617a = abstractC7011n;
        }
    }

    @Override // p336rx.InterfaceC6848f
    public void onError(Throwable th) {
        this.f21615h = null;
        this.f21613f.onError(th);
    }

    /* renamed from: J */
    public final void m23453J() {
        this.f21613f.onCompleted();
    }

    /* renamed from: K */
    public final void m23454K(R r9) {
        AbstractC7140l<? super R> abstractC7140l = this.f21613f;
        do {
            int i9 = this.f21616i.get();
            if (i9 == 2 || i9 == 3 || abstractC7140l.isUnsubscribed()) {
                return;
            }
            if (i9 == 1) {
                abstractC7140l.onNext(r9);
                if (!abstractC7140l.isUnsubscribed()) {
                    abstractC7140l.onCompleted();
                }
                this.f21616i.lazySet(3);
                return;
            }
            this.f21615h = r9;
        } while (!this.f21616i.compareAndSet(0, 2));
    }

    /* renamed from: Q */
    public final void m23455Q(long j9) {
        if (j9 < 0) {
            throw new IllegalArgumentException("n >= 0 required but it was " + j9);
        }
        if (j9 != 0) {
            AbstractC7140l<? super R> abstractC7140l = this.f21613f;
            do {
                int i9 = this.f21616i.get();
                if (i9 == 1 || i9 == 3 || abstractC7140l.isUnsubscribed()) {
                    return;
                }
                if (i9 == 2) {
                    if (this.f21616i.compareAndSet(2, 3)) {
                        abstractC7140l.onNext(this.f21615h);
                        if (abstractC7140l.isUnsubscribed()) {
                            return;
                        }
                        abstractC7140l.onCompleted();
                        return;
                    }
                    return;
                }
            } while (!this.f21616i.compareAndSet(0, 1));
        }
    }

    /* renamed from: S */
    public final void m23456S() {
        AbstractC7140l<? super R> abstractC7140l = this.f21613f;
        abstractC7140l.m23799l(this);
        abstractC7140l.setProducer(new a(this));
    }

    @Override // p336rx.InterfaceC6848f
    public void onCompleted() {
        if (this.f21614g) {
            m23454K(this.f21615h);
        } else {
            m23453J();
        }
    }

    public AbstractC7011n(AbstractC7140l<? super R> abstractC7140l) {
        this.f21613f = abstractC7140l;
    }

    /* renamed from: T */
    public final void m23457T(C6842e<? extends T> c6842e) {
        m23456S();
        c6842e.m22711H6(this);
    }

    @Override // p336rx.AbstractC7140l, e90.InterfaceC5814a
    public final void setProducer(InterfaceC6888g interfaceC6888g) {
        interfaceC6888g.request(Long.MAX_VALUE);
    }
}
