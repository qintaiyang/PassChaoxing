package org.apache.commons.httpclient;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
class AutoCloseInputStream extends FilterInputStream {
    private boolean selfClosed;
    private boolean streamOpen;
    private ResponseConsumedWatcher watcher;

    private void checkClose(int i11) throws IOException {
        if (i11 == -1) {
            notifyWatcher();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (!isReadAllowed()) {
            return -1;
        }
        int i11 = super.read();
        checkClose(i11);
        return i11;
    }

    private boolean isReadAllowed() throws IOException {
        boolean z11 = this.streamOpen;
        if (z11 || !this.selfClosed) {
            return z11;
        }
        throw new IOException("Attempted read on closed stream.");
    }

    private void notifyWatcher() throws IOException {
        if (this.streamOpen) {
            super.close();
            this.streamOpen = false;
            ResponseConsumedWatcher responseConsumedWatcher = this.watcher;
            if (responseConsumedWatcher != null) {
                responseConsumedWatcher.responseConsumed();
            }
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.selfClosed) {
            return;
        }
        this.selfClosed = true;
        notifyWatcher();
    }

    public AutoCloseInputStream(InputStream inputStream, ResponseConsumedWatcher responseConsumedWatcher) {
        super(inputStream);
        this.streamOpen = true;
        this.selfClosed = false;
        this.watcher = responseConsumedWatcher;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        if (isReadAllowed()) {
            return super.available();
        }
        return 0;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        if (!isReadAllowed()) {
            return -1;
        }
        int i13 = super.read(bArr, i11, i12);
        checkClose(i13);
        return i13;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        if (!isReadAllowed()) {
            return -1;
        }
        int i11 = super.read(bArr);
        checkClose(i11);
        return i11;
    }
}
