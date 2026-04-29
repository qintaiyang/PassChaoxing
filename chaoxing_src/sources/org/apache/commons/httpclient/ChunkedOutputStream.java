package org.apache.commons.httpclient;

import java.io.IOException;
import java.io.OutputStream;
import org.apache.commons.httpclient.util.EncodingUtil;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class ChunkedOutputStream extends OutputStream {
    private static final byte[] CRLF;
    private static final byte[] ENDCHUNK;
    private static final byte[] ZERO = {48};
    private byte[] cache;
    private int cachePosition;
    private OutputStream stream;
    private boolean wroteLastChunk;

    static {
        byte[] bArr = {13, 10};
        CRLF = bArr;
        ENDCHUNK = bArr;
    }

    public ChunkedOutputStream(OutputStream outputStream, int i11) throws IOException {
        this.stream = null;
        this.cachePosition = 0;
        this.wroteLastChunk = false;
        this.cache = new byte[i11];
        this.stream = outputStream;
    }

    @Override // java.io.OutputStream
    public void write(int i11) throws IOException {
        byte[] bArr = this.cache;
        int i12 = this.cachePosition;
        bArr[i12] = (byte) i11;
        int i13 = i12 + 1;
        this.cachePosition = i13;
        if (i13 == bArr.length) {
            flushCache();
        }
    }

    public void finish() throws IOException {
        if (this.wroteLastChunk) {
            return;
        }
        flushCache();
        writeClosingChunk();
        this.wroteLastChunk = true;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.stream.flush();
    }

    public void flushCache() throws IOException {
        if (this.cachePosition > 0) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(Integer.toHexString(this.cachePosition));
            stringBuffer.append("\r\n");
            byte[] asciiBytes = EncodingUtil.getAsciiBytes(stringBuffer.toString());
            this.stream.write(asciiBytes, 0, asciiBytes.length);
            this.stream.write(this.cache, 0, this.cachePosition);
            OutputStream outputStream = this.stream;
            byte[] bArr = ENDCHUNK;
            outputStream.write(bArr, 0, bArr.length);
            this.cachePosition = 0;
        }
    }

    public void flushCacheWithAppend(byte[] bArr, int i11, int i12) throws IOException {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(Integer.toHexString(this.cachePosition + i12));
        stringBuffer.append("\r\n");
        byte[] asciiBytes = EncodingUtil.getAsciiBytes(stringBuffer.toString());
        this.stream.write(asciiBytes, 0, asciiBytes.length);
        this.stream.write(this.cache, 0, this.cachePosition);
        this.stream.write(bArr, i11, i12);
        OutputStream outputStream = this.stream;
        byte[] bArr2 = ENDCHUNK;
        outputStream.write(bArr2, 0, bArr2.length);
        this.cachePosition = 0;
    }

    public void writeClosingChunk() throws IOException {
        OutputStream outputStream = this.stream;
        byte[] bArr = ZERO;
        outputStream.write(bArr, 0, bArr.length);
        OutputStream outputStream2 = this.stream;
        byte[] bArr2 = CRLF;
        outputStream2.write(bArr2, 0, bArr2.length);
        OutputStream outputStream3 = this.stream;
        byte[] bArr3 = ENDCHUNK;
        outputStream3.write(bArr3, 0, bArr3.length);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        finish();
        super.close();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i11, int i12) throws IOException {
        byte[] bArr2 = this.cache;
        int length = bArr2.length;
        int i13 = this.cachePosition;
        if (i12 >= length - i13) {
            flushCacheWithAppend(bArr, i11, i12);
        } else {
            System.arraycopy(bArr, i11, bArr2, i13, i12);
            this.cachePosition += i12;
        }
    }

    public ChunkedOutputStream(OutputStream outputStream) throws IOException {
        this(outputStream, 2048);
    }
}
