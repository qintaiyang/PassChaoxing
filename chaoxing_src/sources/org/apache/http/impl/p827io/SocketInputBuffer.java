package org.apache.http.impl.p827io;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import org.apache.http.p828io.EofSensor;
import org.apache.http.params.HttpParams;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class SocketInputBuffer extends AbstractSessionInputBuffer implements EofSensor {
    private static final Class SOCKET_TIMEOUT_CLASS = SocketTimeoutExceptionClass();
    private boolean eof;
    private final Socket socket;

    private static Class SocketTimeoutExceptionClass() {
        try {
            return Class.forName("java.net.SocketTimeoutException");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    private static boolean isSocketTimeoutException(InterruptedIOException interruptedIOException) {
        Class cls = SOCKET_TIMEOUT_CLASS;
        if (cls != null) {
            return cls.isInstance(interruptedIOException);
        }
        return true;
    }

    @Override // org.apache.http.p828io.EofSensor
    public boolean isEof() {
        return this.eof;
    }

    public SocketInputBuffer(Socket socket, int i11, HttpParams httpParams) throws IOException {
        if (socket != null) {
            this.socket = socket;
            this.eof = false;
            i11 = i11 < 0 ? socket.getReceiveBufferSize() : i11;
            init(socket.getInputStream(), i11 < 1024 ? 1024 : i11, httpParams);
            return;
        }
        throw new IllegalArgumentException("Socket may not be null");
    }

    @Override // org.apache.http.impl.p827io.AbstractSessionInputBuffer
    public int fillBuffer() throws IOException {
        boolean z11;
        int iFillBuffer = super.fillBuffer();
        if (iFillBuffer == -1) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.eof = z11;
        return iFillBuffer;
    }

    @Override // org.apache.http.p828io.SessionInputBuffer
    public boolean isDataAvailable(int i11) throws IOException {
        boolean zHasBufferedData = hasBufferedData();
        if (!zHasBufferedData) {
            int soTimeout = this.socket.getSoTimeout();
            try {
                this.socket.setSoTimeout(i11);
                fillBuffer();
                return hasBufferedData();
            } catch (InterruptedIOException e11) {
                if (!isSocketTimeoutException(e11)) {
                    throw e11;
                }
            } finally {
                this.socket.setSoTimeout(soTimeout);
            }
        }
        return zHasBufferedData;
    }
}
