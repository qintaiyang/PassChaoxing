package b80;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b80.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC2907c extends InputStream {

    /* renamed from: a */
    public AbstractC2906b<?> f2910a;

    /* renamed from: b */
    public byte[] f2911b = new byte[1];

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (read(this.f2911b) == -1) {
            return -1;
        }
        return this.f2911b[0];
    }

    /* renamed from: a */
    public void mo4050a(InputStream inputStream) throws IOException {
        this.f2910a.mo4035b(inputStream);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f2910a.close();
    }

    /* renamed from: g */
    public byte[] m4051g() {
        return this.f2910a.m4046h();
    }

    public AbstractC2907c(AbstractC2906b<?> abstractC2906b) {
        this.f2910a = abstractC2906b;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        return this.f2910a.read(bArr, i11, i12);
    }

    /* renamed from: h */
    public void mo4052h(PushbackInputStream pushbackInputStream) throws IOException {
    }
}
