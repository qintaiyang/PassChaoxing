package org.apache.commons.httpclient;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class ContentLengthInputStream extends InputStream {
    private boolean closed;
    private long contentLength;
    private long pos;
    private InputStream wrappedStream;

    public ContentLengthInputStream(InputStream inputStream, int i11) {
        this(inputStream, i11);
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.closed) {
            throw new IOException("Attempted read from closed stream.");
        }
        long j11 = this.pos;
        if (j11 >= this.contentLength) {
            return -1;
        }
        this.pos = j11 + 1;
        return this.wrappedStream.read();
    }

    public ContentLengthInputStream(InputStream inputStream, long j11) {
        this.pos = 0L;
        this.closed = false;
        this.wrappedStream = inputStream;
        this.contentLength = j11;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        if (this.closed) {
            return 0;
        }
        int iAvailable = this.wrappedStream.available();
        long j11 = this.pos;
        long j12 = iAvailable + j11;
        long j13 = this.contentLength;
        return j12 > j13 ? (int) (j13 - j11) : iAvailable;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        try {
            ChunkedInputStream.exhaustInputStream(this);
        } finally {
            this.closed = true;
        }
    }

    @Override // java.io.InputStream
    public long skip(long j11) throws IOException {
        long jSkip = this.wrappedStream.skip(Math.min(j11, this.contentLength - this.pos));
        if (jSkip > 0) {
            this.pos += jSkip;
        }
        return jSkip;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        if (!this.closed) {
            long j11 = this.pos;
            long j12 = this.contentLength;
            if (j11 >= j12) {
                return -1;
            }
            if (i12 + j11 > j12) {
                i12 = (int) (j12 - j11);
            }
            int i13 = this.wrappedStream.read(bArr, i11, i12);
            this.pos += i13;
            return i13;
        }
        throw new IOException("Attempted read from closed stream.");
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }
}
