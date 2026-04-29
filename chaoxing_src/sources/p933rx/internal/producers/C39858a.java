package p933rx.internal.producers;

import p933rx.InterfaceC39671g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.producers.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39858a implements InterfaceC39671g {

    /* renamed from: g */
    public static final InterfaceC39671g f145352g = new a();

    /* renamed from: a */
    public long f145353a;

    /* renamed from: b */
    public InterfaceC39671g f145354b;

    /* renamed from: c */
    public boolean f145355c;

    /* renamed from: d */
    public long f145356d;

    /* renamed from: e */
    public long f145357e;

    /* renamed from: f */
    public InterfaceC39671g f145358f;

    /* renamed from: a */
    public void m162065a() {
        while (true) {
            synchronized (this) {
                try {
                    long j11 = this.f145356d;
                    long j12 = this.f145357e;
                    InterfaceC39671g interfaceC39671g = this.f145358f;
                    if (j11 == 0 && j12 == 0 && interfaceC39671g == null) {
                        this.f145355c = false;
                        return;
                    }
                    this.f145356d = 0L;
                    this.f145357e = 0L;
                    this.f145358f = null;
                    long j13 = this.f145353a;
                    if (j13 != Long.MAX_VALUE) {
                        long j14 = j13 + j11;
                        if (j14 < 0 || j14 == Long.MAX_VALUE) {
                            this.f145353a = Long.MAX_VALUE;
                            j13 = Long.MAX_VALUE;
                        } else {
                            j13 = j14 - j12;
                            if (j13 < 0) {
                                throw new IllegalStateException("more produced than requested");
                            }
                            this.f145353a = j13;
                        }
                    }
                    if (interfaceC39671g == null) {
                        InterfaceC39671g interfaceC39671g2 = this.f145354b;
                        if (interfaceC39671g2 != null && j11 != 0) {
                            interfaceC39671g2.request(j11);
                        }
                    } else if (interfaceC39671g == f145352g) {
                        this.f145354b = null;
                    } else {
                        this.f145354b = interfaceC39671g;
                        interfaceC39671g.request(j13);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: c */
    public void m162067c(InterfaceC39671g interfaceC39671g) {
        synchronized (this) {
            try {
                if (this.f145355c) {
                    if (interfaceC39671g == null) {
                        interfaceC39671g = f145352g;
                    }
                    this.f145358f = interfaceC39671g;
                    return;
                }
                this.f145355c = true;
                try {
                    this.f145354b = interfaceC39671g;
                    if (interfaceC39671g != null) {
                        interfaceC39671g.request(this.f145353a);
                    }
                    m162065a();
                } catch (Throwable th2) {
                    synchronized (this) {
                        this.f145355c = false;
                        throw th2;
                    }
                }
            } finally {
            }
        }
    }

    /* renamed from: b */
    public void m162066b(long j11) {
        if (j11 <= 0) {
            throw new IllegalArgumentException("n > 0 required");
        }
        synchronized (this) {
            try {
                if (this.f145355c) {
                    this.f145357e += j11;
                    return;
                }
                this.f145355c = true;
                try {
                    long j12 = this.f145353a;
                    if (j12 != Long.MAX_VALUE) {
                        long j13 = j12 - j11;
                        if (j13 < 0) {
                            throw new IllegalStateException("more items arrived than were requested");
                        }
                        this.f145353a = j13;
                    }
                    m162065a();
                } catch (Throwable th2) {
                    synchronized (this) {
                        this.f145355c = false;
                        throw th2;
                    }
                }
            } finally {
            }
        }
    }

    @Override // p933rx.InterfaceC39671g
    public void request(long j11) {
        if (j11 < 0) {
            throw new IllegalArgumentException("n >= 0 required");
        }
        if (j11 == 0) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f145355c) {
                    this.f145356d += j11;
                    return;
                }
                this.f145355c = true;
                try {
                    long j12 = this.f145353a + j11;
                    if (j12 < 0) {
                        j12 = Long.MAX_VALUE;
                    }
                    this.f145353a = j12;
                    InterfaceC39671g interfaceC39671g = this.f145354b;
                    if (interfaceC39671g != null) {
                        interfaceC39671g.request(j11);
                    }
                    m162065a();
                } catch (Throwable th2) {
                    synchronized (this) {
                        this.f145355c = false;
                        throw th2;
                    }
                }
            } finally {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.producers.a$a */
    public static class a implements InterfaceC39671g {
        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
        }
    }
}
