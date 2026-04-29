package c80;

import java.io.IOException;
import java.io.OutputStream;
import net.lingala.zip4j.exception.ZipException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c80.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C3157d extends OutputStream implements InterfaceC3160g {

    /* renamed from: a */
    public OutputStream f3788a;

    /* renamed from: b */
    public long f3789b = 0;

    @Override // java.io.OutputStream
    public void write(int i11) throws IOException {
        write(new byte[]{(byte) i11});
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f3788a.close();
    }

    @Override // c80.InterfaceC3160g
    /* renamed from: g */
    public long mo5316g() throws IOException {
        OutputStream outputStream = this.f3788a;
        return outputStream instanceof C3161h ? ((C3161h) outputStream).mo5316g() : this.f3789b;
    }

    /* renamed from: i */
    public long m5318i() throws IOException {
        OutputStream outputStream = this.f3788a;
        return outputStream instanceof C3161h ? ((C3161h) outputStream).mo5316g() : this.f3789b;
    }

    /* renamed from: j */
    public long m5319j() throws IOException {
        OutputStream outputStream = this.f3788a;
        return outputStream instanceof C3161h ? ((C3161h) outputStream).mo5316g() : this.f3789b;
    }

    /* renamed from: q */
    public boolean m5321q() {
        OutputStream outputStream = this.f3788a;
        return (outputStream instanceof C3161h) && ((C3161h) outputStream).m5332q();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    public C3157d(OutputStream outputStream) {
        this.f3788a = outputStream;
    }

    /* renamed from: a */
    public boolean m5315a(int i11) throws ZipException {
        if (!m5321q()) {
            return false;
        }
        return ((C3161h) this.f3788a).m5327a(i11);
    }

    @Override // c80.InterfaceC3160g
    /* renamed from: h */
    public int mo5317h() {
        if (m5321q()) {
            return ((C3161h) this.f3788a).mo5317h();
        }
        return 0;
    }

    /* renamed from: p */
    public long m5320p() {
        if (m5321q()) {
            return ((C3161h) this.f3788a).m5329i();
        }
        return 0L;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i11, int i12) throws IOException {
        this.f3788a.write(bArr, i11, i12);
        this.f3789b += i12;
    }
}
