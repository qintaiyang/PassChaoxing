package p336rx;

import p336rx.internal.util.C7136l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public abstract class AbstractC7140l<T> implements InterfaceC6848f<T>, InterfaceC7141m {

    /* renamed from: e */
    public static final long f22356e = Long.MIN_VALUE;

    /* renamed from: a */
    public final C7136l f22357a;

    /* renamed from: b */
    public final AbstractC7140l<?> f22358b;

    /* renamed from: c */
    public InterfaceC6888g f22359c;

    /* renamed from: d */
    public long f22360d;

    public AbstractC7140l() {
        this(null, false);
    }

    public void setProducer(InterfaceC6888g interfaceC6888g) {
        long j9;
        AbstractC7140l<?> abstractC7140l;
        boolean z9;
        synchronized (this) {
            j9 = this.f22360d;
            this.f22359c = interfaceC6888g;
            abstractC7140l = this.f22358b;
            z9 = abstractC7140l != null && j9 == Long.MIN_VALUE;
        }
        if (z9) {
            abstractC7140l.setProducer(interfaceC6888g);
        } else if (j9 == Long.MIN_VALUE) {
            interfaceC6888g.request(Long.MAX_VALUE);
        } else {
            interfaceC6888g.request(j9);
        }
    }

    public AbstractC7140l(AbstractC7140l<?> abstractC7140l) {
        this(abstractC7140l, true);
    }

    /* renamed from: D */
    public final void m23797D(long j9) {
        long j10 = this.f22360d;
        if (j10 == Long.MIN_VALUE) {
            this.f22360d = j9;
            return;
        }
        long j11 = j10 + j9;
        if (j11 < 0) {
            this.f22360d = Long.MAX_VALUE;
        } else {
            this.f22360d = j11;
        }
    }

    /* renamed from: E */
    public final void m23798E(long j9) {
        if (j9 < 0) {
            throw new IllegalArgumentException("number requested cannot be negative: " + j9);
        }
        synchronized (this) {
            InterfaceC6888g interfaceC6888g = this.f22359c;
            if (interfaceC6888g != null) {
                interfaceC6888g.request(j9);
            } else {
                m23797D(j9);
            }
        }
    }

    @Override // p336rx.InterfaceC7141m
    public final boolean isUnsubscribed() {
        return this.f22357a.isUnsubscribed();
    }

    /* renamed from: l */
    public final void m23799l(InterfaceC7141m interfaceC7141m) {
        this.f22357a.m23792a(interfaceC7141m);
    }

    @Override // p336rx.InterfaceC7141m
    public final void unsubscribe() {
        this.f22357a.unsubscribe();
    }

    public AbstractC7140l(AbstractC7140l<?> abstractC7140l, boolean z9) {
        this.f22360d = Long.MIN_VALUE;
        this.f22358b = abstractC7140l;
        this.f22357a = (!z9 || abstractC7140l == null) ? new C7136l() : abstractC7140l.f22357a;
    }

    public void onStart() {
    }
}
