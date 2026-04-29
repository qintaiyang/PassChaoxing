package c80;

import java.io.IOException;
import java.io.OutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c80.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC3156c extends OutputStream {

    /* renamed from: a */
    public AbstractC3155b<?> f3787a;

    @Override // java.io.OutputStream
    public void write(int i11) throws IOException {
        write(new byte[]{(byte) i11});
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f3787a.close();
    }

    /* renamed from: g */
    public void mo5313g() throws IOException {
        this.f3787a.mo5306g();
    }

    /* renamed from: h */
    public long m5314h() {
        return this.f3787a.m5311i();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    public AbstractC3156c(AbstractC3155b<?> abstractC3155b) {
        this.f3787a = abstractC3155b;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i11, int i12) throws IOException {
        this.f3787a.write(bArr, i11, i12);
    }
}
