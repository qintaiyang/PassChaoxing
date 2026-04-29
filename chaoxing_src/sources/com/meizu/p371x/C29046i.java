package com.meizu.p371x;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.x.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C29046i implements InterfaceC29041d {

    /* renamed from: a */
    private final C29039b f109381a;

    /* renamed from: b */
    private final InterfaceC29050m f109382b;

    /* renamed from: c */
    private boolean f109383c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.x.i$a */
    public class a extends InputStream {
        @Override // java.io.InputStream
        public int read() throws IOException {
            if (C29046i.this.f109383c) {
                throw new IOException("closed");
            }
            if (C29046i.this.f109381a.f109365b == 0 && C29046i.this.f109382b.mo116432b(C29046i.this.f109381a, 2048L) == -1) {
                return -1;
            }
            return C29046i.this.f109381a.m116449i() & 255;
        }

        public a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            if (C29046i.this.f109383c) {
                throw new IOException("closed");
            }
            return (int) Math.min(C29046i.this.f109381a.f109365b, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C29046i.this.close();
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i11, int i12) throws IOException {
            if (C29046i.this.f109383c) {
                throw new IOException("closed");
            }
            C29052o.m116482a(bArr.length, i11, i12);
            if (C29046i.this.f109381a.f109365b == 0 && C29046i.this.f109382b.mo116432b(C29046i.this.f109381a, 2048L) == -1) {
                return -1;
            }
            return C29046i.this.f109381a.read(bArr, i11, i12);
        }

        public String toString() {
            return C29046i.this + ".inputStream()";
        }
    }

    public C29046i(InterfaceC29050m interfaceC29050m) {
        this(interfaceC29050m, new C29039b());
    }

    @Override // com.meizu.p371x.InterfaceC29050m
    /* renamed from: b */
    public long mo116432b(C29039b c29039b, long j11) throws IOException {
        if (c29039b == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j11 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j11);
        }
        if (this.f109383c) {
            throw new IllegalStateException("closed");
        }
        C29039b c29039b2 = this.f109381a;
        if (c29039b2.f109365b == 0 && this.f109382b.mo116432b(c29039b2, 2048L) == -1) {
            return -1L;
        }
        return this.f109381a.mo116432b(c29039b, Math.min(j11, this.f109381a.f109365b));
    }

    public C29046i(InterfaceC29050m interfaceC29050m, C29039b c29039b) {
        if (interfaceC29050m == null) {
            throw new IllegalArgumentException("source == null");
        }
        this.f109381a = c29039b;
        this.f109382b = interfaceC29050m;
    }

    @Override // com.meizu.p371x.InterfaceC29041d
    /* renamed from: c */
    public InputStream mo116440c() {
        return new a();
    }

    @Override // com.meizu.p371x.InterfaceC29050m, java.io.Closeable, java.lang.AutoCloseable, com.meizu.p371x.InterfaceC29049l
    public void close() throws IOException {
        if (this.f109383c) {
            return;
        }
        this.f109383c = true;
        this.f109382b.close();
        this.f109381a.m116445e();
    }

    @Override // com.meizu.p371x.InterfaceC29041d
    /* renamed from: d */
    public String mo116443d() throws IOException {
        this.f109381a.mo116422a(this.f109382b);
        return this.f109381a.mo116443d();
    }

    public String toString() {
        return "buffer(" + this.f109382b + ")";
    }

    @Override // com.meizu.p371x.InterfaceC29041d
    /* renamed from: b */
    public byte[] mo116437b() throws IOException {
        this.f109381a.mo116422a(this.f109382b);
        return this.f109381a.mo116437b();
    }
}
