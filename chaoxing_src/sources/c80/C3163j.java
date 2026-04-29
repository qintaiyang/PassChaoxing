package c80;

import java.io.IOException;
import java.io.OutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c80.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C3163j extends OutputStream {

    /* renamed from: b */
    public OutputStream f3799b;

    /* renamed from: a */
    public long f3798a = 0;

    /* renamed from: c */
    public boolean f3800c = false;

    /* renamed from: g */
    public void m5334g() throws IOException {
        this.f3800c = true;
    }

    @Override // java.io.OutputStream
    public void write(int i11) throws IOException {
        write(new byte[]{(byte) i11});
    }

    /* renamed from: h */
    public long m5335h() {
        return this.f3798a;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    public C3163j(OutputStream outputStream) {
        this.f3799b = outputStream;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i11, int i12) throws IOException {
        if (!this.f3800c) {
            this.f3799b.write(bArr, i11, i12);
            this.f3798a += i12;
            return;
        }
        throw new IllegalStateException("ZipEntryOutputStream is closed");
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }
}
