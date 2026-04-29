package org.jsoup.internal;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import org.jsoup.helper.Validate;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ConstrainableInputStream extends BufferedInputStream {
    private static final int DefaultSize = 32768;
    private final boolean capped;
    private boolean interrupted;
    private final int maxSize;
    private int remaining;
    private long startTime;
    private long timeout;

    public ByteBuffer readToByteBuffer(int i11) throws IOException {
        Validate.isTrue(i11 >= 0, "maxSize must be 0 (unlimited) or larger");
        boolean z11 = i11 > 0;
        int i12 = 32768;
        if (z11 && i11 < 32768) {
            i12 = i11;
        }
        byte[] bArr = new byte[i12];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i12);
        while (true) {
            int i13 = read(bArr, 0, z11 ? Math.min(i11, i12) : i12);
            if (i13 == -1) {
                break;
            }
            if (z11) {
                if (i13 >= i11) {
                    byteArrayOutputStream.write(bArr, 0, i11);
                    break;
                }
                i11 -= i13;
            }
            byteArrayOutputStream.write(bArr, 0, i13);
        }
        return ByteBuffer.wrap(byteArrayOutputStream.toByteArray());
    }

    private boolean expired() {
        return this.timeout != 0 && System.nanoTime() - this.startTime > this.timeout;
    }

    public static ConstrainableInputStream wrap(InputStream inputStream, int i11, int i12) {
        return inputStream instanceof ConstrainableInputStream ? (ConstrainableInputStream) inputStream : new ConstrainableInputStream(inputStream, i11, i12);
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        int i13;
        if (this.interrupted || (this.capped && this.remaining <= 0)) {
            return -1;
        }
        if (Thread.interrupted()) {
            this.interrupted = true;
            return -1;
        }
        if (expired()) {
            throw new SocketTimeoutException("Read timeout");
        }
        if (this.capped && i12 > (i13 = this.remaining)) {
            i12 = i13;
        }
        try {
            int i14 = super.read(bArr, i11, i12);
            this.remaining -= i14;
            return i14;
        } catch (SocketTimeoutException unused) {
            return 0;
        }
    }

    public ConstrainableInputStream timeout(long j11, long j12) {
        this.startTime = j11;
        this.timeout = j12 * 1000000;
        return this;
    }

    private ConstrainableInputStream(InputStream inputStream, int i11, int i12) {
        boolean z11;
        super(inputStream, i11);
        this.timeout = 0L;
        if (i12 >= 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        Validate.isTrue(z11);
        this.maxSize = i12;
        this.remaining = i12;
        this.capped = i12 != 0;
        this.startTime = System.nanoTime();
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        super.reset();
        this.remaining = this.maxSize - ((BufferedInputStream) this).markpos;
    }
}
