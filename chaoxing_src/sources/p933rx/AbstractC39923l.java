package p933rx;

import p933rx.internal.util.C39919l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC39923l<T> implements InterfaceC39631f<T>, InterfaceC39924m {

    /* renamed from: e */
    public static final long f145580e = Long.MIN_VALUE;

    /* renamed from: a */
    public final C39919l f145581a;

    /* renamed from: b */
    public final AbstractC39923l<?> f145582b;

    /* renamed from: c */
    public InterfaceC39671g f145583c;

    /* renamed from: d */
    public long f145584d;

    public AbstractC39923l() {
        this(null, false);
    }

    public void setProducer(InterfaceC39671g interfaceC39671g) {
        long j11;
        AbstractC39923l<?> abstractC39923l;
        boolean z11;
        synchronized (this) {
            j11 = this.f145584d;
            this.f145583c = interfaceC39671g;
            abstractC39923l = this.f145582b;
            z11 = abstractC39923l != null && j11 == Long.MIN_VALUE;
        }
        if (z11) {
            abstractC39923l.setProducer(interfaceC39671g);
        } else if (j11 == Long.MIN_VALUE) {
            interfaceC39671g.request(Long.MAX_VALUE);
        } else {
            interfaceC39671g.request(j11);
        }
    }

    public AbstractC39923l(AbstractC39923l<?> abstractC39923l) {
        this(abstractC39923l, true);
    }

    /* renamed from: D */
    public final void m162243D(long j11) {
        long j12 = this.f145584d;
        if (j12 == Long.MIN_VALUE) {
            this.f145584d = j11;
            return;
        }
        long j13 = j12 + j11;
        if (j13 < 0) {
            this.f145584d = Long.MAX_VALUE;
        } else {
            this.f145584d = j13;
        }
    }

    /* renamed from: E */
    public final void m162244E(long j11) {
        if (j11 < 0) {
            throw new IllegalArgumentException("number requested cannot be negative: " + j11);
        }
        synchronized (this) {
            InterfaceC39671g interfaceC39671g = this.f145583c;
            if (interfaceC39671g != null) {
                interfaceC39671g.request(j11);
            } else {
                m162243D(j11);
            }
        }
    }

    @Override // p933rx.InterfaceC39924m
    public final boolean isUnsubscribed() {
        return this.f145581a.isUnsubscribed();
    }

    /* renamed from: l */
    public final void m162245l(InterfaceC39924m interfaceC39924m) {
        this.f145581a.m162238a(interfaceC39924m);
    }

    @Override // p933rx.InterfaceC39924m
    public final void unsubscribe() {
        this.f145581a.unsubscribe();
    }

    public AbstractC39923l(AbstractC39923l<?> abstractC39923l, boolean z11) {
        this.f145584d = Long.MIN_VALUE;
        this.f145582b = abstractC39923l;
        this.f145581a = (!z11 || abstractC39923l == null) ? new C39919l() : abstractC39923l.f145581a;
    }

    public void onStart() {
    }
}
