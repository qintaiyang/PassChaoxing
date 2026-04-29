package com.googlecode.mp4parser.authoring.tracks;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class CleanInputStream extends FilterInputStream {
    int prev;
    int prevprev;

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i11 = super.read();
        if (i11 == 3 && this.prevprev == 0 && this.prev == 0) {
            this.prevprev = -1;
            this.prev = -1;
            i11 = super.read();
        }
        this.prevprev = this.prev;
        this.prev = i11;
        return i11;
    }

    public CleanInputStream(InputStream inputStream) {
        super(inputStream);
        this.prevprev = -1;
        this.prev = -1;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        bArr.getClass();
        if (i11 < 0 || i12 < 0 || i12 > bArr.length - i11) {
            throw new IndexOutOfBoundsException();
        }
        if (i12 == 0) {
            return 0;
        }
        int i13 = read();
        if (i13 == -1) {
            return -1;
        }
        bArr[i11] = (byte) i13;
        int i14 = 1;
        while (i14 < i12) {
            try {
                int i15 = read();
                if (i15 == -1) {
                    break;
                }
                bArr[i11 + i14] = (byte) i15;
                i14++;
            } catch (IOException unused) {
            }
        }
        return i14;
    }
}
