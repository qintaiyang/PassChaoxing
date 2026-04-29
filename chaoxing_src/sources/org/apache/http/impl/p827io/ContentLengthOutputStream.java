package org.apache.http.impl.p827io;

import java.io.IOException;
import java.io.OutputStream;
import org.apache.http.p828io.SessionOutputBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class ContentLengthOutputStream extends OutputStream {
    private final long contentLength;
    private final SessionOutputBuffer out;
    private long total = 0;
    private boolean closed = false;

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i11, int i12) throws IOException {
        if (this.closed) {
            throw new IOException("Attempted write to closed stream.");
        }
        long j11 = this.total;
        long j12 = this.contentLength;
        if (j11 < j12) {
            long j13 = j12 - j11;
            if (i12 > j13) {
                i12 = (int) j13;
            }
            this.out.write(bArr, i11, i12);
            this.total += i12;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.out.flush();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.out.flush();
    }

    public ContentLengthOutputStream(SessionOutputBuffer sessionOutputBuffer, long j11) {
        if (sessionOutputBuffer != null) {
            if (j11 >= 0) {
                this.out = sessionOutputBuffer;
                this.contentLength = j11;
                return;
            }
            throw new IllegalArgumentException("Content length may not be negative");
        }
        throw new IllegalArgumentException("Session output buffer may not be null");
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(int i11) throws IOException {
        if (this.closed) {
            throw new IOException("Attempted write to closed stream.");
        }
        if (this.total < this.contentLength) {
            this.out.write(i11);
            this.total++;
        }
    }
}
