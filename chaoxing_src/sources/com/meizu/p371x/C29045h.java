package com.meizu.p371x;

import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.x.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C29045h implements InterfaceC29040c {

    /* renamed from: a */
    private final C29039b f109378a;

    /* renamed from: b */
    private final InterfaceC29049l f109379b;

    /* renamed from: c */
    private boolean f109380c;

    public C29045h(InterfaceC29049l interfaceC29049l) {
        this(interfaceC29049l, new C29039b());
    }

    @Override // com.meizu.p371x.InterfaceC29040c
    /* renamed from: a */
    public long mo116422a(InterfaceC29050m interfaceC29050m) throws IOException {
        if (interfaceC29050m == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j11 = 0;
        while (true) {
            long jMo116432b = interfaceC29050m.mo116432b(this.f109378a, 2048L);
            if (jMo116432b == -1) {
                return j11;
            }
            j11 += jMo116432b;
            m116470e();
        }
    }

    @Override // com.meizu.p371x.InterfaceC29040c
    public InterfaceC29040c write(byte[] bArr) throws IOException {
        if (this.f109380c) {
            throw new IllegalStateException("closed");
        }
        this.f109378a.write(bArr);
        return m116470e();
    }

    public C29045h(InterfaceC29049l interfaceC29049l, C29039b c29039b) {
        if (interfaceC29049l == null) {
            throw new IllegalArgumentException("sink == null");
        }
        this.f109378a = c29039b;
        this.f109379b = interfaceC29049l;
    }

    @Override // com.meizu.p371x.InterfaceC29040c
    /* renamed from: a */
    public C29039b mo116423a() {
        return this.f109378a;
    }

    @Override // com.meizu.p371x.InterfaceC29049l, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f109380c) {
            return;
        }
        try {
            C29039b c29039b = this.f109378a;
            long j11 = c29039b.f109365b;
            if (j11 > 0) {
                this.f109379b.mo116416a(c29039b, j11);
            }
            th = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.f109379b.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.f109380c = true;
        if (th != null) {
            C29052o.m116483a(th);
        }
    }

    /* renamed from: e */
    public InterfaceC29040c m116470e() throws IOException {
        if (this.f109380c) {
            throw new IllegalStateException("closed");
        }
        long jM116447g = this.f109378a.m116447g();
        if (jM116447g > 0) {
            this.f109379b.mo116416a(this.f109378a, jM116447g);
        }
        return this;
    }

    @Override // com.meizu.p371x.InterfaceC29049l, java.io.Flushable
    public void flush() throws IOException {
        if (this.f109380c) {
            throw new IllegalStateException("closed");
        }
        C29039b c29039b = this.f109378a;
        long j11 = c29039b.f109365b;
        if (j11 > 0) {
            this.f109379b.mo116416a(c29039b, j11);
        }
        this.f109379b.flush();
    }

    public String toString() {
        return "buffer(" + this.f109379b + ")";
    }

    @Override // com.meizu.p371x.InterfaceC29040c
    public InterfaceC29040c write(byte[] bArr, int i11, int i12) throws IOException {
        if (this.f109380c) {
            throw new IllegalStateException("closed");
        }
        this.f109378a.write(bArr, i11, i12);
        return m116470e();
    }

    @Override // com.meizu.p371x.InterfaceC29040c
    /* renamed from: a */
    public InterfaceC29040c mo116426a(long j11) throws IOException {
        if (this.f109380c) {
            throw new IllegalStateException("closed");
        }
        this.f109378a.mo116426a(j11);
        return m116470e();
    }

    @Override // com.meizu.p371x.InterfaceC29040c
    /* renamed from: a */
    public InterfaceC29040c mo116427a(C29042e c29042e) throws IOException {
        if (this.f109380c) {
            throw new IllegalStateException("closed");
        }
        this.f109378a.mo116427a(c29042e);
        return m116470e();
    }

    @Override // com.meizu.p371x.InterfaceC29040c
    /* renamed from: a */
    public InterfaceC29040c mo116428a(String str) throws IOException {
        if (this.f109380c) {
            throw new IllegalStateException("closed");
        }
        this.f109378a.mo116428a(str);
        return m116470e();
    }

    @Override // com.meizu.p371x.InterfaceC29049l
    /* renamed from: a */
    public void mo116416a(C29039b c29039b, long j11) throws IOException {
        if (this.f109380c) {
            throw new IllegalStateException("closed");
        }
        this.f109378a.mo116416a(c29039b, j11);
        m116470e();
    }
}
