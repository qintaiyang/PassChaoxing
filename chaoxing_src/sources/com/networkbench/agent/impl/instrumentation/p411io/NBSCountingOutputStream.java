package com.networkbench.agent.impl.instrumentation.p411io;

import java.io.IOException;
import java.io.OutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class NBSCountingOutputStream extends OutputStream implements NBSStreamCompleteListenerSource {
    private final OutputStream impl;
    private long count = 0;
    private final C29459a listenerManager = new C29459a();

    /* renamed from: a */
    private void m118569a() {
        if (this.listenerManager.m118575a()) {
            return;
        }
        this.listenerManager.m118573a(new NBSStreamCompleteEvent(this, this.count));
    }

    @Override // java.io.OutputStream
    public void write(int i11) throws IOException {
        try {
            this.impl.write(i11);
            this.count++;
        } catch (IOException e11) {
            m118570a(e11);
            throw e11;
        }
    }

    @Override // com.networkbench.agent.impl.instrumentation.p411io.NBSStreamCompleteListenerSource
    public void addStreamCompleteListener(NBSStreamCompleteListener nBSStreamCompleteListener) {
        C29459a c29459a = this.listenerManager;
        if (c29459a != null) {
            c29459a.m118574a(nBSStreamCompleteListener);
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            this.impl.close();
            m118569a();
        } catch (IOException e11) {
            m118570a(e11);
            throw e11;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        try {
            this.impl.flush();
        } catch (IOException e11) {
            m118570a(e11);
            throw e11;
        }
    }

    public long getCount() {
        return this.count;
    }

    @Override // com.networkbench.agent.impl.instrumentation.p411io.NBSStreamCompleteListenerSource
    public void removeStreamCompleteListener(NBSStreamCompleteListener nBSStreamCompleteListener) {
        this.listenerManager.m118577b(nBSStreamCompleteListener);
    }

    public NBSCountingOutputStream(OutputStream outputStream) {
        this.impl = outputStream;
    }

    /* renamed from: a */
    private void m118570a(Exception exc) {
        if (this.listenerManager.m118575a()) {
            return;
        }
        this.listenerManager.m118576b(new NBSStreamCompleteEvent(this, this.count, exc));
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        try {
            this.impl.write(bArr);
            this.count += bArr.length;
        } catch (IOException e11) {
            m118570a(e11);
            throw e11;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i11, int i12) throws IOException {
        try {
            this.impl.write(bArr, i11, i12);
            this.count += i12;
        } catch (IOException e11) {
            m118570a(e11);
            throw e11;
        }
    }
}
