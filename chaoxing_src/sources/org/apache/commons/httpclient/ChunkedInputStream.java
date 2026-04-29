package org.apache.commons.httpclient;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import org.apache.commons.httpclient.util.EncodingUtil;
import org.apache.commons.httpclient.util.ExceptionUtil;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class ChunkedInputStream extends InputStream {
    private static final Log LOG;
    static /* synthetic */ Class class$org$apache$commons$httpclient$ChunkedInputStream;
    private boolean bof;
    private int chunkSize;
    private boolean closed;
    private boolean eof;

    /* renamed from: in */
    private InputStream f141272in;
    private HttpMethod method;
    private int pos;

    public ChunkedInputStream(InputStream inputStream, HttpMethod httpMethod) throws IOException {
        this.bof = true;
        this.eof = false;
        this.closed = false;
        this.method = null;
        if (inputStream == null) {
            throw new IllegalArgumentException("InputStream parameter may not be null");
        }
        this.f141272in = inputStream;
        this.method = httpMethod;
        this.pos = 0;
    }

    @Override // java.io.InputStream
    public int read() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        if (this.closed) {
            throw new IOException("Attempted read from closed stream.");
        }
        if (this.eof) {
            return -1;
        }
        if (this.pos >= this.chunkSize) {
            nextChunk();
            if (this.eof) {
                return -1;
            }
        }
        this.pos++;
        return this.f141272in.read();
    }

    static {
        Class clsClass$ = class$org$apache$commons$httpclient$ChunkedInputStream;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.commons.httpclient.ChunkedInputStream");
            class$org$apache$commons$httpclient$ChunkedInputStream = clsClass$;
        }
        LOG = LogFactory.getLog(clsClass$);
    }

    public static void exhaustInputStream(InputStream inputStream) throws IOException {
        while (inputStream.read(new byte[1024]) >= 0) {
        }
    }

    private static int getChunkSizeFromInputStream(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        char c11 = 0;
        while (c11 != 65535) {
            int i11 = inputStream.read();
            if (i11 == -1) {
                throw new IOException("chunked stream ended unexpectedly");
            }
            if (c11 != 0) {
                if (c11 != 1) {
                    if (c11 != 2) {
                        throw new RuntimeException("assertion failed");
                    }
                    if (i11 == 34) {
                        c11 = 0;
                    } else if (i11 == 92) {
                        byteArrayOutputStream.write(inputStream.read());
                    }
                    byteArrayOutputStream.write(i11);
                } else {
                    if (i11 != 10) {
                        throw new IOException("Protocol violation: Unexpected single newline character in chunk size");
                    }
                    c11 = 65535;
                }
            } else if (i11 != 13) {
                if (i11 == 34) {
                    c11 = 2;
                }
                byteArrayOutputStream.write(i11);
            } else {
                c11 = 1;
            }
        }
        String asciiString = EncodingUtil.getAsciiString(byteArrayOutputStream.toByteArray());
        int iIndexOf = asciiString.indexOf(59);
        if (iIndexOf > 0) {
            asciiString = asciiString.substring(0, iIndexOf);
        }
        String strTrim = asciiString.trim();
        try {
            return Integer.parseInt(strTrim.trim(), 16);
        } catch (NumberFormatException unused) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Bad chunk size: ");
            stringBuffer.append(strTrim);
            throw new IOException(stringBuffer.toString());
        }
    }

    private void nextChunk() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        if (!this.bof) {
            readCRLF();
        }
        int chunkSizeFromInputStream = getChunkSizeFromInputStream(this.f141272in);
        this.chunkSize = chunkSizeFromInputStream;
        this.bof = false;
        this.pos = 0;
        if (chunkSizeFromInputStream == 0) {
            this.eof = true;
            parseTrailerHeaders();
        }
    }

    private void parseTrailerHeaders() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        try {
            HttpMethod httpMethod = this.method;
            Header[] headers = HttpParser.parseHeaders(this.f141272in, httpMethod != null ? httpMethod.getParams().getHttpElementCharset() : "US-ASCII");
            if (this.method != null) {
                for (Header header : headers) {
                    this.method.addResponseFooter(header);
                }
            }
        } catch (HttpException e11) {
            LOG.error("Error parsing trailer headers", e11);
            IOException iOException = new IOException(e11.getMessage());
            ExceptionUtil.initCause(iOException, e11);
            throw iOException;
        }
    }

    private void readCRLF() throws IOException {
        int i11 = this.f141272in.read();
        int i12 = this.f141272in.read();
        if (i11 == 13 && i12 == 10) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("CRLF expected at end of chunk: ");
        stringBuffer.append(i11);
        stringBuffer.append("/");
        stringBuffer.append(i12);
        throw new IOException(stringBuffer.toString());
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        try {
            if (!this.eof) {
                exhaustInputStream(this);
            }
        } finally {
            this.eof = true;
            this.closed = true;
        }
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        if (!this.closed) {
            if (this.eof) {
                return -1;
            }
            if (this.pos >= this.chunkSize) {
                nextChunk();
                if (this.eof) {
                    return -1;
                }
            }
            int i13 = this.f141272in.read(bArr, i11, Math.min(i12, this.chunkSize - this.pos));
            this.pos += i13;
            return i13;
        }
        throw new IOException("Attempted read from closed stream.");
    }

    public ChunkedInputStream(InputStream inputStream) throws IOException {
        this(inputStream, null);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }
}
