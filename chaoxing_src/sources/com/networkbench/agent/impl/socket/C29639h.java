package com.networkbench.agent.impl.socket;

import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import java.io.IOException;
import java.io.OutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.socket.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29639h extends OutputStream {

    /* renamed from: b */
    private static final InterfaceC29242e f111976b = C29243f.m117462a();

    /* renamed from: a */
    private OutputStream f111977a;

    /* renamed from: c */
    private C29641j f111978c;

    @Override // java.io.OutputStream
    public void write(int i11) throws IOException {
        this.f111977a.write(i11);
        this.f111978c.m119171a(System.currentTimeMillis());
        f111976b.mo117454a("HttpRequestParsingOutputStream write(int oneByte) time:" + System.currentTimeMillis());
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f111977a.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.f111977a.flush();
    }

    public C29639h(C29641j c29641j, OutputStream outputStream) {
        if (outputStream != null && c29641j != null) {
            f111976b.mo117454a("HttpRequestParsingOutputStream init time:" + System.currentTimeMillis());
            this.f111977a = outputStream;
            this.f111978c = c29641j;
            return;
        }
        throw new NullPointerException("outputStream delegate or monitorStreamReadWrite was null");
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.f111977a.write(bArr);
        this.f111978c.m119171a(System.currentTimeMillis());
        f111976b.mo117454a("HttpRequestParsingOutputStream write(byte[] buffer) time:" + System.currentTimeMillis());
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i11, int i12) throws IOException {
        this.f111977a.write(bArr, i11, i12);
        this.f111978c.m119171a(System.currentTimeMillis());
        f111976b.mo117454a("HttpRequestParsingOutputStream write(byte[] buffer, int offset, int count) time:" + System.currentTimeMillis());
    }
}
