package com.networkbench.agent.impl.socket;

import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.socket.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29640i extends InputStream {

    /* renamed from: b */
    private static final InterfaceC29242e f111979b = C29243f.m117462a();

    /* renamed from: a */
    private InputStream f111980a;

    /* renamed from: c */
    private C29641j f111981c;

    @Override // java.io.InputStream
    public synchronized void mark(int i11) {
        this.f111980a.mark(i11);
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i11 = this.f111980a.read();
        this.f111981c.m119176c(System.currentTimeMillis());
        f111979b.mo117454a("HttpResponseParsingInputStream read() time:" + System.currentTimeMillis());
        return i11;
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.f111980a.reset();
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f111980a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f111980a.close();
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f111980a.markSupported();
    }

    @Override // java.io.InputStream
    public long skip(long j11) throws IOException {
        return this.f111980a.skip(j11);
    }

    public C29640i(C29641j c29641j, InputStream inputStream) {
        if (inputStream != null && c29641j != null) {
            this.f111980a = inputStream;
            this.f111981c = c29641j;
            f111979b.mo117454a("HttpResponseParsingInputStream init time:" + System.currentTimeMillis());
            return;
        }
        throw new NullPointerException("inputStream delegate or monitorStreamReadWrite was null");
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        int i11 = this.f111980a.read(bArr);
        this.f111981c.m119176c(System.currentTimeMillis());
        f111979b.mo117454a("HttpResponseParsingInputStream read(byte[] buffer) time:" + System.currentTimeMillis());
        return i11;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        int i13 = this.f111980a.read(bArr, i11, i12);
        this.f111981c.m119176c(System.currentTimeMillis());
        f111979b.mo117454a("HttpResponseParsingInputStream read(byte[] buffer, int byteOffset, int byteCount) time:" + System.currentTimeMillis());
        return i13;
    }
}
