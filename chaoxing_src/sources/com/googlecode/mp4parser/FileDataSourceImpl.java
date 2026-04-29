package com.googlecode.mp4parser;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class FileDataSourceImpl implements DataSource {

    /* renamed from: fc */
    FileChannel f101968fc;
    String filename;

    public FileDataSourceImpl(File file) throws FileNotFoundException {
        this.f101968fc = new FileInputStream(file).getChannel();
        this.filename = file.getName();
    }

    @Override // com.googlecode.mp4parser.DataSource
    public long position() throws IOException {
        return this.f101968fc.position();
    }

    @Override // com.googlecode.mp4parser.DataSource, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f101968fc.close();
    }

    @Override // com.googlecode.mp4parser.DataSource
    public ByteBuffer map(long j11, long j12) throws IOException {
        return this.f101968fc.map(FileChannel.MapMode.READ_ONLY, j11, j12);
    }

    @Override // com.googlecode.mp4parser.DataSource
    public void position(long j11) throws IOException {
        this.f101968fc.position(j11);
    }

    @Override // com.googlecode.mp4parser.DataSource
    public int read(ByteBuffer byteBuffer) throws IOException {
        return this.f101968fc.read(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.DataSource
    public long size() throws IOException {
        return this.f101968fc.size();
    }

    public String toString() {
        return this.filename;
    }

    @Override // com.googlecode.mp4parser.DataSource
    public long transferTo(long j11, long j12, WritableByteChannel writableByteChannel) throws IOException {
        return this.f101968fc.transferTo(j11, j12, writableByteChannel);
    }

    public FileDataSourceImpl(String str) throws FileNotFoundException {
        File file = new File(str);
        this.f101968fc = new FileInputStream(file).getChannel();
        this.filename = file.getName();
    }

    public FileDataSourceImpl(FileChannel fileChannel) {
        this.f101968fc = fileChannel;
        this.filename = "unknown";
    }

    public FileDataSourceImpl(FileChannel fileChannel, String str) {
        this.f101968fc = fileChannel;
        this.filename = str;
    }
}
