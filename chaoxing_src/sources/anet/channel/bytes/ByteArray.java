package anet.channel.bytes;

import anet.channel.bytes.C2609a;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class ByteArray implements Comparable<ByteArray> {
    final byte[] buffer;
    int bufferLength;
    int dataLength;

    public static ByteArray wrap(byte[] bArr, int i11) {
        if (bArr == null || i11 < 0 || i11 > bArr.length) {
            return null;
        }
        return new ByteArray(bArr, i11);
    }

    public static ByteArray create(int i11) {
        return new ByteArray(null, i11);
    }

    @Override // java.lang.Comparable
    public int compareTo(ByteArray byteArray) {
        int i11 = this.bufferLength;
        int i12 = byteArray.bufferLength;
        if (i11 != i12) {
            return i11 - i12;
        }
        if (this.buffer == null) {
            return -1;
        }
        if (byteArray.buffer == null) {
            return 1;
        }
        return hashCode() - byteArray.hashCode();
    }

    public byte[] getBuffer() {
        return this.buffer;
    }

    public int getBufferLength() {
        return this.bufferLength;
    }

    public int getDataLength() {
        return this.dataLength;
    }

    public int readFrom(InputStream inputStream) throws IOException {
        int i11 = inputStream.read(this.buffer, 0, this.bufferLength);
        this.dataLength = i11 != -1 ? i11 : 0;
        return i11;
    }

    public void recycle() {
        if (this.bufferLength == 0) {
            return;
        }
        C2609a.a.f2035a.m2387a(this);
    }

    public void setDataLength(int i11) {
        this.dataLength = i11;
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        outputStream.write(this.buffer, 0, this.dataLength);
    }

    private ByteArray(byte[] bArr, int i11) {
        bArr = bArr == null ? new byte[i11] : bArr;
        this.buffer = bArr;
        this.bufferLength = bArr.length;
        this.dataLength = i11;
    }

    public static ByteArray wrap(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return wrap(bArr, bArr.length);
    }
}
