package com.googlecode.mp4parser;

import com.googlecode.mp4parser.util.CastUtils;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class DirectFileReadDataSource implements DataSource {
    private static final int TRANSFER_SIZE = 8192;
    private String filename;
    private RandomAccessFile raf;

    @Override // com.googlecode.mp4parser.DataSource
    public long position() throws IOException {
        return this.raf.getFilePointer();
    }

    @Override // com.googlecode.mp4parser.DataSource, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.raf.close();
    }

    @Override // com.googlecode.mp4parser.DataSource
    public ByteBuffer map(long j11, long j12) throws IOException {
        this.raf.seek(j11);
        byte[] bArr = new byte[CastUtils.l2i(j12)];
        this.raf.readFully(bArr);
        return ByteBuffer.wrap(bArr);
    }

    @Override // com.googlecode.mp4parser.DataSource
    public void position(long j11) throws IOException {
        this.raf.seek(j11);
    }

    @Override // com.googlecode.mp4parser.DataSource
    public long size() throws IOException {
        return this.raf.length();
    }

    public String toString() {
        return this.filename;
    }

    public DirectFileReadDataSource(File file) throws IOException {
        this.raf = new RandomAccessFile(file, "r");
        this.filename = file.getName();
    }

    @Override // com.googlecode.mp4parser.DataSource
    public int read(ByteBuffer byteBuffer) throws IOException {
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[8192];
        int i11 = 0;
        int i12 = 0;
        while (i11 < iRemaining) {
            i12 = this.raf.read(bArr, 0, Math.min(iRemaining - i11, 8192));
            if (i12 < 0) {
                break;
            }
            i11 += i12;
            byteBuffer.put(bArr, 0, i12);
        }
        if (i12 < 0 && i11 == 0) {
            return -1;
        }
        return i11;
    }

    public int readAllInOnce(ByteBuffer byteBuffer) throws IOException {
        byte[] bArr = new byte[byteBuffer.remaining()];
        int i11 = this.raf.read(bArr);
        byteBuffer.put(bArr, 0, i11);
        return i11;
    }

    @Override // com.googlecode.mp4parser.DataSource
    public long transferTo(long j11, long j12, WritableByteChannel writableByteChannel) throws IOException {
        return writableByteChannel.write(map(j11, j12));
    }
}
