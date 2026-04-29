package org.apache.http.impl.p827io;

import java.io.IOException;
import java.io.InputStream;
import org.apache.http.ConnectionClosedException;
import org.apache.http.p828io.BufferInfo;
import org.apache.http.p828io.SessionInputBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class ContentLengthInputStream extends InputStream {
    private static final int BUFFER_SIZE = 2048;
    private long contentLength;

    /* renamed from: in */
    private SessionInputBuffer f141285in;
    private long pos = 0;
    private boolean closed = false;

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.closed) {
            throw new IOException("Attempted read from closed stream.");
        }
        if (this.pos >= this.contentLength) {
            return -1;
        }
        int i11 = this.f141285in.read();
        if (i11 != -1) {
            this.pos++;
            return i11;
        }
        if (this.pos >= this.contentLength) {
            return i11;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Premature end of Content-Length delimited message body (expected: ");
        stringBuffer.append(this.contentLength);
        stringBuffer.append("; received: ");
        stringBuffer.append(this.pos);
        throw new ConnectionClosedException(stringBuffer.toString());
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        SessionInputBuffer sessionInputBuffer = this.f141285in;
        if (sessionInputBuffer instanceof BufferInfo) {
            return Math.min(((BufferInfo) sessionInputBuffer).length(), (int) (this.contentLength - this.pos));
        }
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        try {
            if (this.pos < this.contentLength) {
                do {
                } while (read(new byte[2048]) >= 0);
            }
        } finally {
            this.closed = true;
        }
    }

    @Override // java.io.InputStream
    public long skip(long j11) throws IOException {
        int i11;
        if (j11 <= 0) {
            return 0L;
        }
        byte[] bArr = new byte[2048];
        long jMin = Math.min(j11, this.contentLength - this.pos);
        long j12 = 0;
        while (jMin > 0 && (i11 = read(bArr, 0, (int) Math.min(2048L, jMin))) != -1) {
            long j13 = i11;
            j12 += j13;
            jMin -= j13;
        }
        return j12;
    }

    public ContentLengthInputStream(SessionInputBuffer sessionInputBuffer, long j11) {
        this.f141285in = null;
        if (sessionInputBuffer != null) {
            if (j11 >= 0) {
                this.f141285in = sessionInputBuffer;
                this.contentLength = j11;
                return;
            }
            throw new IllegalArgumentException("Content length may not be negative");
        }
        throw new IllegalArgumentException("Input stream may not be null");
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
            int i13 = this.f141285in.read(bArr, i11, i12);
            if (i13 != -1 || this.pos >= this.contentLength) {
                if (i13 > 0) {
                    this.pos += i13;
                }
                return i13;
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Premature end of Content-Length delimited message body (expected: ");
            stringBuffer.append(this.contentLength);
            stringBuffer.append("; received: ");
            stringBuffer.append(this.pos);
            throw new ConnectionClosedException(stringBuffer.toString());
        }
        throw new IOException("Attempted read from closed stream.");
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }
}
