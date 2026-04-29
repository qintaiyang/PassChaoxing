package c80;

import java.io.IOException;
import java.io.OutputStream;
import net.lingala.zip4j.model.ZipParameters;
import x70.InterfaceC41321e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c80.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC3155b<T extends InterfaceC41321e> extends OutputStream {

    /* renamed from: a */
    public C3163j f3785a;

    /* renamed from: b */
    public T f3786b;

    /* renamed from: j */
    public abstract T mo5307j(OutputStream outputStream, ZipParameters zipParameters, char[] cArr, boolean z11) throws IOException;

    @Override // java.io.OutputStream
    public void write(int i11) throws IOException {
        this.f3785a.write(i11);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f3785a.close();
    }

    /* renamed from: g */
    public void mo5306g() throws IOException {
        this.f3785a.m5334g();
    }

    /* renamed from: h */
    public T m5310h() {
        return this.f3786b;
    }

    /* renamed from: i */
    public long m5311i() {
        return this.f3785a.m5335h();
    }

    /* renamed from: p */
    public void m5312p(byte[] bArr) throws IOException {
        this.f3785a.write(bArr);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.f3785a.write(bArr);
    }

    public AbstractC3155b(C3163j c3163j, ZipParameters zipParameters, char[] cArr, boolean z11) throws IOException {
        this.f3785a = c3163j;
        this.f3786b = (T) mo5307j(c3163j, zipParameters, cArr, z11);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i11, int i12) throws IOException {
        this.f3786b.mo5324a(bArr, i11, i12);
        this.f3785a.write(bArr, i11, i12);
    }
}
