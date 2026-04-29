package org.apache.http.impl.p827io;

import java.io.IOException;
import java.io.InputStream;
import org.apache.http.p828io.BufferInfo;
import org.apache.http.p828io.HttpTransportMetrics;
import org.apache.http.p828io.SessionInputBuffer;
import org.apache.http.params.CoreConnectionPNames;
import org.apache.http.params.HttpParams;
import org.apache.http.params.HttpProtocolParams;
import org.apache.http.util.ByteArrayBuffer;
import org.apache.http.util.CharArrayBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractSessionInputBuffer implements SessionInputBuffer, BufferInfo {
    private byte[] buffer;
    private int bufferlen;
    private int bufferpos;
    private InputStream instream;
    private HttpTransportMetricsImpl metrics;
    private ByteArrayBuffer linebuffer = null;
    private String charset = "US-ASCII";
    private boolean ascii = true;
    private int maxLineLen = -1;
    private int minChunkLimit = 512;

    @Override // org.apache.http.p828io.SessionInputBuffer
    public int read() throws IOException {
        while (!hasBufferedData()) {
            if (fillBuffer() == -1) {
                return -1;
            }
        }
        byte[] bArr = this.buffer;
        int i11 = this.bufferpos;
        this.bufferpos = i11 + 1;
        return bArr[i11] & 255;
    }

    @Override // org.apache.http.p828io.SessionInputBuffer
    public int readLine(CharArrayBuffer charArrayBuffer) throws IOException {
        if (charArrayBuffer == null) {
            throw new IllegalArgumentException("Char array buffer may not be null");
        }
        boolean z11 = true;
        int iFillBuffer = 0;
        while (z11) {
            int iLocateLF = locateLF();
            if (iLocateLF == -1) {
                if (hasBufferedData()) {
                    int i11 = this.bufferlen;
                    int i12 = this.bufferpos;
                    this.linebuffer.append(this.buffer, i12, i11 - i12);
                    this.bufferpos = this.bufferlen;
                }
                iFillBuffer = fillBuffer();
                if (iFillBuffer == -1) {
                }
                if (this.maxLineLen <= 0 && this.linebuffer.length() >= this.maxLineLen) {
                    throw new IOException("Maximum line length limit exceeded");
                }
            } else {
                if (this.linebuffer.isEmpty()) {
                    return lineFromReadBuffer(charArrayBuffer, iLocateLF);
                }
                int i13 = iLocateLF + 1;
                int i14 = this.bufferpos;
                this.linebuffer.append(this.buffer, i14, i13 - i14);
                this.bufferpos = i13;
            }
            z11 = false;
            if (this.maxLineLen <= 0) {
            }
        }
        if (iFillBuffer == -1 && this.linebuffer.isEmpty()) {
            return -1;
        }
        return lineFromLineBuffer(charArrayBuffer);
    }

    private int lineFromLineBuffer(CharArrayBuffer charArrayBuffer) throws IOException {
        int length = this.linebuffer.length();
        if (length > 0) {
            if (this.linebuffer.byteAt(length - 1) == 10) {
                length--;
                this.linebuffer.setLength(length);
            }
            if (length > 0 && this.linebuffer.byteAt(length - 1) == 13) {
                this.linebuffer.setLength(length - 1);
            }
        }
        int length2 = this.linebuffer.length();
        if (this.ascii) {
            charArrayBuffer.append(this.linebuffer, 0, length2);
        } else {
            String str = new String(this.linebuffer.buffer(), 0, length2, this.charset);
            length2 = str.length();
            charArrayBuffer.append(str);
        }
        this.linebuffer.clear();
        return length2;
    }

    private int lineFromReadBuffer(CharArrayBuffer charArrayBuffer, int i11) throws IOException {
        int i12 = this.bufferpos;
        this.bufferpos = i11 + 1;
        if (i11 > 0 && this.buffer[i11 - 1] == 13) {
            i11--;
        }
        int i13 = i11 - i12;
        if (this.ascii) {
            charArrayBuffer.append(this.buffer, i12, i13);
            return i13;
        }
        String str = new String(this.buffer, i12, i13, this.charset);
        charArrayBuffer.append(str);
        return str.length();
    }

    private int locateLF() {
        for (int i11 = this.bufferpos; i11 < this.bufferlen; i11++) {
            if (this.buffer[i11] == 10) {
                return i11;
            }
        }
        return -1;
    }

    @Override // org.apache.http.p828io.BufferInfo
    public int capacity() {
        return this.buffer.length;
    }

    public HttpTransportMetricsImpl createTransportMetrics() {
        return new HttpTransportMetricsImpl();
    }

    public int fillBuffer() throws IOException {
        int i11 = this.bufferpos;
        if (i11 > 0) {
            int i12 = this.bufferlen - i11;
            if (i12 > 0) {
                byte[] bArr = this.buffer;
                System.arraycopy(bArr, i11, bArr, 0, i12);
            }
            this.bufferpos = 0;
            this.bufferlen = i12;
        }
        int i13 = this.bufferlen;
        byte[] bArr2 = this.buffer;
        int i14 = this.instream.read(bArr2, i13, bArr2.length - i13);
        if (i14 == -1) {
            return -1;
        }
        this.bufferlen = i13 + i14;
        this.metrics.incrementBytesTransferred(i14);
        return i14;
    }

    @Override // org.apache.http.p828io.SessionInputBuffer
    public HttpTransportMetrics getMetrics() {
        return this.metrics;
    }

    public boolean hasBufferedData() {
        return this.bufferpos < this.bufferlen;
    }

    public void init(InputStream inputStream, int i11, HttpParams httpParams) {
        if (inputStream == null) {
            throw new IllegalArgumentException("Input stream may not be null");
        }
        if (i11 <= 0) {
            throw new IllegalArgumentException("Buffer size may not be negative or zero");
        }
        if (httpParams == null) {
            throw new IllegalArgumentException("HTTP parameters may not be null");
        }
        this.instream = inputStream;
        this.buffer = new byte[i11];
        this.bufferpos = 0;
        this.bufferlen = 0;
        this.linebuffer = new ByteArrayBuffer(i11);
        String httpElementCharset = HttpProtocolParams.getHttpElementCharset(httpParams);
        this.charset = httpElementCharset;
        this.ascii = httpElementCharset.equalsIgnoreCase("US-ASCII") || this.charset.equalsIgnoreCase("ASCII");
        this.maxLineLen = httpParams.getIntParameter(CoreConnectionPNames.MAX_LINE_LENGTH, -1);
        this.minChunkLimit = httpParams.getIntParameter(CoreConnectionPNames.MIN_CHUNK_LIMIT, 512);
        this.metrics = createTransportMetrics();
    }

    @Override // org.apache.http.p828io.BufferInfo
    public int length() {
        return this.bufferlen - this.bufferpos;
    }

    @Override // org.apache.http.p828io.BufferInfo
    public int available() {
        return capacity() - length();
    }

    @Override // org.apache.http.p828io.SessionInputBuffer
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        if (bArr == null) {
            return 0;
        }
        if (hasBufferedData()) {
            int iMin = Math.min(i12, this.bufferlen - this.bufferpos);
            System.arraycopy(this.buffer, this.bufferpos, bArr, i11, iMin);
            this.bufferpos += iMin;
            return iMin;
        }
        if (i12 > this.minChunkLimit) {
            int i13 = this.instream.read(bArr, i11, i12);
            if (i13 > 0) {
                this.metrics.incrementBytesTransferred(i13);
            }
            return i13;
        }
        while (!hasBufferedData()) {
            if (fillBuffer() == -1) {
                return -1;
            }
        }
        int iMin2 = Math.min(i12, this.bufferlen - this.bufferpos);
        System.arraycopy(this.buffer, this.bufferpos, bArr, i11, iMin2);
        this.bufferpos += iMin2;
        return iMin2;
    }

    @Override // org.apache.http.p828io.SessionInputBuffer
    public int read(byte[] bArr) throws IOException {
        if (bArr == null) {
            return 0;
        }
        return read(bArr, 0, bArr.length);
    }

    @Override // org.apache.http.p828io.SessionInputBuffer
    public String readLine() throws IOException {
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(64);
        if (readLine(charArrayBuffer) != -1) {
            return charArrayBuffer.toString();
        }
        return null;
    }
}
