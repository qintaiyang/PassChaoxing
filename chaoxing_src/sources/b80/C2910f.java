package b80;

import d80.C32456j;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import net.lingala.zip4j.model.enums.RandomAccessFileMode;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b80.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C2910f extends AbstractC2912h {

    /* renamed from: a */
    public RandomAccessFile f2916a;

    @Override // java.io.InputStream
    public int read() throws IOException {
        return this.f2916a.read();
    }

    @Override // b80.AbstractC2912h
    /* renamed from: a */
    public void mo4056a(C32456j c32456j) throws IOException {
        this.f2916a.seek(c32456j.m132193T());
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        RandomAccessFile randomAccessFile = this.f2916a;
        if (randomAccessFile != null) {
            randomAccessFile.close();
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    public C2910f(File file) throws IOException {
        this.f2916a = new C2911g(file, RandomAccessFileMode.READ.getValue());
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        return this.f2916a.read(bArr, i11, i12);
    }
}
