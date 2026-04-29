package p336rx.internal.producers;

import p336rx.InterfaceC6888g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.producers.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7075a implements InterfaceC6888g {

    /* renamed from: g */
    public static final InterfaceC6888g f22128g = new a();

    /* renamed from: a */
    public long f22129a;

    /* renamed from: b */
    public InterfaceC6888g f22130b;

    /* renamed from: c */
    public boolean f22131c;

    /* renamed from: d */
    public long f22132d;

    /* renamed from: e */
    public long f22133e;

    /* renamed from: f */
    public InterfaceC6888g f22134f;

    /* renamed from: a */
    public void m23619a() {
        while (true) {
            synchronized (this) {
                try {
                    long j9 = this.f22132d;
                    long j10 = this.f22133e;
                    InterfaceC6888g interfaceC6888g = this.f22134f;
                    if (j9 == 0 && j10 == 0 && interfaceC6888g == null) {
                        this.f22131c = false;
                        return;
                    }
                    this.f22132d = 0L;
                    this.f22133e = 0L;
                    this.f22134f = null;
                    long j11 = this.f22129a;
                    if (j11 != Long.MAX_VALUE) {
                        long j12 = j11 + j9;
                        if (j12 < 0 || j12 == Long.MAX_VALUE) {
                            this.f22129a = Long.MAX_VALUE;
                            j11 = Long.MAX_VALUE;
                        } else {
                            j11 = j12 - j10;
                            if (j11 < 0) {
                                throw new IllegalStateException("more produced than requested");
                            }
                            this.f22129a = j11;
                        }
                    }
                    if (interfaceC6888g == null) {
                        InterfaceC6888g interfaceC6888g2 = this.f22130b;
                        if (interfaceC6888g2 != null && j9 != 0) {
                            interfaceC6888g2.request(j9);
                        }
                    } else if (interfaceC6888g == f22128g) {
                        this.f22130b = null;
                    } else {
                        this.f22130b = interfaceC6888g;
                        interfaceC6888g.request(j11);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* renamed from: c */
    public void m23621c(InterfaceC6888g interfaceC6888g) {
        synchronized (this) {
            try {
                if (this.f22131c) {
                    if (interfaceC6888g == null) {
                        interfaceC6888g = f22128g;
                    }
                    this.f22134f = interfaceC6888g;
                    return;
                }
                this.f22131c = true;
                try {
                    this.f22130b = interfaceC6888g;
                    if (interfaceC6888g != null) {
                        interfaceC6888g.request(this.f22129a);
                    }
                    m23619a();
                } catch (Throwable th) {
                    synchronized (this) {
                        this.f22131c = false;
                        throw th;
                    }
                }
            } finally {
            }
        }
    }

    /* renamed from: b */
    public void m23620b(long j9) {
        if (j9 <= 0) {
            throw new IllegalArgumentException("n > 0 required");
        }
        synchronized (this) {
            try {
                if (this.f22131c) {
                    this.f22133e += j9;
                    return;
                }
                this.f22131c = true;
                try {
                    long j10 = this.f22129a;
                    if (j10 != Long.MAX_VALUE) {
                        long j11 = j10 - j9;
                        if (j11 < 0) {
                            throw new IllegalStateException("more items arrived than were requested");
                        }
                        this.f22129a = j11;
                    }
                    m23619a();
                } catch (Throwable th) {
                    synchronized (this) {
                        this.f22131c = false;
                        throw th;
                    }
                }
            } finally {
            }
        }
    }

    @Override // p336rx.InterfaceC6888g
    public void request(long j9) {
        if (j9 < 0) {
            throw new IllegalArgumentException("n >= 0 required");
        }
        if (j9 == 0) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f22131c) {
                    this.f22132d += j9;
                    return;
                }
                this.f22131c = true;
                try {
                    long j10 = this.f22129a + j9;
                    if (j10 < 0) {
                        j10 = Long.MAX_VALUE;
                    }
                    this.f22129a = j10;
                    InterfaceC6888g interfaceC6888g = this.f22130b;
                    if (interfaceC6888g != null) {
                        interfaceC6888g.request(j9);
                    }
                    m23619a();
                } catch (Throwable th) {
                    synchronized (this) {
                        this.f22131c = false;
                        throw th;
                    }
                }
            } finally {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.producers.a$a */
    public static class a implements InterfaceC6888g {
        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
        }
    }
}
