package org.apache.http.impl.p827io;

import java.io.IOException;
import java.io.OutputStream;
import org.apache.http.p828io.SessionOutputBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class ChunkedOutputStream extends OutputStream {
    private byte[] cache;
    private int cachePosition;
    private boolean closed;
    private final SessionOutputBuffer out;
    private boolean wroteLastChunk;

    public ChunkedOutputStream(SessionOutputBuffer sessionOutputBuffer, int i11) throws IOException {
        this.cachePosition = 0;
        this.wroteLastChunk = false;
        this.closed = false;
        this.cache = new byte[i11];
        this.out = sessionOutputBuffer;
    }

    @Override // java.io.OutputStream
    public void write(int i11) throws IOException {
        if (this.closed) {
            throw new IOException("Attempted write to closed stream.");
        }
        byte[] bArr = this.cache;
        int i12 = this.cachePosition;
        bArr[i12] = (byte) i11;
        int i13 = i12 + 1;
        this.cachePosition = i13;
        if (i13 == bArr.length) {
            flushCache();
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        this.closed = true;
        finish();
        this.out.flush();
    }

    public void finish() throws IOException {
        if (this.wroteLastChunk) {
            return;
        }
        flushCache();
        writeClosingChunk();
        this.wroteLastChunk = true;
    }

    public void flushCache() throws IOException {
        int i11 = this.cachePosition;
        if (i11 > 0) {
            this.out.writeLine(Integer.toHexString(i11));
            this.out.write(this.cache, 0, this.cachePosition);
            this.out.writeLine("");
            this.cachePosition = 0;
        }
    }

    public void flushCacheWithAppend(byte[] bArr, int i11, int i12) throws IOException {
        this.out.writeLine(Integer.toHexString(this.cachePosition + i12));
        this.out.write(this.cache, 0, this.cachePosition);
        this.out.write(bArr, i11, i12);
        this.out.writeLine("");
        this.cachePosition = 0;
    }

    public void writeClosingChunk() throws IOException {
        this.out.writeLine("0");
        this.out.writeLine("");
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        flushCache();
        this.out.flush();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    public ChunkedOutputStream(SessionOutputBuffer sessionOutputBuffer) throws IOException {
        this(sessionOutputBuffer, 2048);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i11, int i12) throws IOException {
        if (!this.closed) {
            byte[] bArr2 = this.cache;
            int length = bArr2.length;
            int i13 = this.cachePosition;
            if (i12 >= length - i13) {
                flushCacheWithAppend(bArr, i11, i12);
                return;
            } else {
                System.arraycopy(bArr, i11, bArr2, i13, i12);
                this.cachePosition += i12;
                return;
            }
        }
        throw new IOException("Attempted write to closed stream.");
    }
}
