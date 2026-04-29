package p933rx.internal.operators;

import java.util.concurrent.atomic.AtomicInteger;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.operators.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC39794n<T, R> extends AbstractC39923l<T> {

    /* renamed from: j */
    public static final int f144833j = 0;

    /* renamed from: k */
    public static final int f144834k = 1;

    /* renamed from: l */
    public static final int f144835l = 2;

    /* renamed from: m */
    public static final int f144836m = 3;

    /* renamed from: f */
    public final AbstractC39923l<? super R> f144837f;

    /* renamed from: g */
    public boolean f144838g;

    /* renamed from: h */
    public R f144839h;

    /* renamed from: i */
    public final AtomicInteger f144840i = new AtomicInteger();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.n$a */
    public static final class a implements InterfaceC39671g {

        /* renamed from: a */
        public final AbstractC39794n<?, ?> f144841a;

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            this.f144841a.m161901Q(j11);
        }

        public a(AbstractC39794n<?, ?> abstractC39794n) {
            this.f144841a = abstractC39794n;
        }
    }

    @Override // p933rx.InterfaceC39631f
    public void onError(Throwable th2) {
        this.f144839h = null;
        this.f144837f.onError(th2);
    }

    /* renamed from: J */
    public final void m161899J() {
        this.f144837f.onCompleted();
    }

    /* renamed from: K */
    public final void m161900K(R r11) {
        AbstractC39923l<? super R> abstractC39923l = this.f144837f;
        do {
            int i11 = this.f144840i.get();
            if (i11 == 2 || i11 == 3 || abstractC39923l.isUnsubscribed()) {
                return;
            }
            if (i11 == 1) {
                abstractC39923l.onNext(r11);
                if (!abstractC39923l.isUnsubscribed()) {
                    abstractC39923l.onCompleted();
                }
                this.f144840i.lazySet(3);
                return;
            }
            this.f144839h = r11;
        } while (!this.f144840i.compareAndSet(0, 2));
    }

    /* renamed from: Q */
    public final void m161901Q(long j11) {
        if (j11 < 0) {
            throw new IllegalArgumentException("n >= 0 required but it was " + j11);
        }
        if (j11 != 0) {
            AbstractC39923l<? super R> abstractC39923l = this.f144837f;
            do {
                int i11 = this.f144840i.get();
                if (i11 == 1 || i11 == 3 || abstractC39923l.isUnsubscribed()) {
                    return;
                }
                if (i11 == 2) {
                    if (this.f144840i.compareAndSet(2, 3)) {
                        abstractC39923l.onNext(this.f144839h);
                        if (abstractC39923l.isUnsubscribed()) {
                            return;
                        }
                        abstractC39923l.onCompleted();
                        return;
                    }
                    return;
                }
            } while (!this.f144840i.compareAndSet(0, 1));
        }
    }

    /* renamed from: S */
    public final void m161902S() {
        AbstractC39923l<? super R> abstractC39923l = this.f144837f;
        abstractC39923l.m162245l(this);
        abstractC39923l.setProducer(new a(this));
    }

    @Override // p933rx.InterfaceC39631f
    public void onCompleted() {
        if (this.f144838g) {
            m161900K(this.f144839h);
        } else {
            m161899J();
        }
    }

    public AbstractC39794n(AbstractC39923l<? super R> abstractC39923l) {
        this.f144837f = abstractC39923l;
    }

    /* renamed from: T */
    public final void m161903T(C39625e<? extends T> c39625e) {
        m161902S();
        c39625e.m161157H6(this);
    }

    @Override // p933rx.AbstractC39923l, e90.InterfaceC32785a
    public final void setProducer(InterfaceC39671g interfaceC39671g) {
        interfaceC39671g.request(Long.MAX_VALUE);
    }
}
