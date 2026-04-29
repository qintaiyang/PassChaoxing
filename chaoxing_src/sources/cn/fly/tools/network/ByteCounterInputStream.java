package cn.fly.tools.network;

import cn.fly.tools.proguard.PublicMemberKeeper;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ByteCounterInputStream extends InputStream implements PublicMemberKeeper {

    /* renamed from: a */
    private InputStream f5800a;

    /* renamed from: b */
    private long f5801b;

    /* renamed from: c */
    private OnReadListener f5802c;

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i11 = this.f5800a.read();
        if (i11 >= 0) {
            long j11 = this.f5801b + 1;
            this.f5801b = j11;
            OnReadListener onReadListener = this.f5802c;
            if (onReadListener != null) {
                onReadListener.onRead(j11);
            }
        }
        return i11;
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.f5800a.reset();
        this.f5801b = 0L;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f5800a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f5800a.close();
    }

    @Override // java.io.InputStream
    public void mark(int i11) {
        this.f5800a.mark(i11);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f5800a.markSupported();
    }

    public void setOnInputStreamReadListener(OnReadListener onReadListener) {
        this.f5802c = onReadListener;
    }

    @Override // java.io.InputStream
    public long skip(long j11) throws IOException {
        return this.f5800a.skip(j11);
    }

    public ByteCounterInputStream(InputStream inputStream) {
        this.f5800a = inputStream;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        int i13 = this.f5800a.read(bArr, i11, i12);
        if (i13 > 0) {
            long j11 = this.f5801b + i13;
            this.f5801b = j11;
            OnReadListener onReadListener = this.f5802c;
            if (onReadListener != null) {
                onReadListener.onRead(j11);
            }
        }
        return i13;
    }
}
