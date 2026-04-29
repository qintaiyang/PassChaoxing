package androidx.camera.core.impl.utils;

import androidx.annotation.RequiresApi;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class ByteOrderedDataOutputStream extends FilterOutputStream {
    private ByteOrder mByteOrder;
    final OutputStream mOutputStream;

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.mOutputStream.write(bArr);
    }

    public void writeUnsignedInt(long j11) throws IOException {
        writeInt((int) j11);
    }

    public void writeUnsignedShort(int i11) throws IOException {
        writeShort((short) i11);
    }

    public void setByteOrder(ByteOrder byteOrder) {
        this.mByteOrder = byteOrder;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i11, int i12) throws IOException {
        this.mOutputStream.write(bArr, i11, i12);
    }

    public void writeByte(int i11) throws IOException {
        this.mOutputStream.write(i11);
    }

    public void writeInt(int i11) throws IOException {
        ByteOrder byteOrder = this.mByteOrder;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.mOutputStream.write(i11 & 255);
            this.mOutputStream.write((i11 >>> 8) & 255);
            this.mOutputStream.write((i11 >>> 16) & 255);
            this.mOutputStream.write((i11 >>> 24) & 255);
            return;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.mOutputStream.write((i11 >>> 24) & 255);
            this.mOutputStream.write((i11 >>> 16) & 255);
            this.mOutputStream.write((i11 >>> 8) & 255);
            this.mOutputStream.write(i11 & 255);
        }
    }

    public void writeShort(short s11) throws IOException {
        ByteOrder byteOrder = this.mByteOrder;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.mOutputStream.write(s11 & 255);
            this.mOutputStream.write((s11 >>> 8) & 255);
        } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.mOutputStream.write((s11 >>> 8) & 255);
            this.mOutputStream.write(s11 & 255);
        }
    }

    public ByteOrderedDataOutputStream(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.mOutputStream = outputStream;
        this.mByteOrder = byteOrder;
    }
}
