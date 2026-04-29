package b80;

import d80.C32457k;
import e80.C32760j0;
import java.io.IOException;
import java.io.InputStream;
import net.lingala.zip4j.model.enums.CompressionMethod;
import x70.InterfaceC41320d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b80.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC2906b<T extends InterfaceC41320d> extends InputStream {

    /* renamed from: a */
    public C2914j f2905a;

    /* renamed from: b */
    public T f2906b;

    /* renamed from: c */
    public byte[] f2907c;

    /* renamed from: d */
    public byte[] f2908d = new byte[1];

    /* renamed from: e */
    public C32457k f2909e;

    /* renamed from: p */
    public abstract T mo4042p(C32457k c32457k, char[] cArr, boolean z11) throws IOException;

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (read(this.f2908d) == -1) {
            return -1;
        }
        return this.f2908d[0] & 255;
    }

    /* renamed from: a */
    public final void m4044a(byte[] bArr, int i11) {
        byte[] bArr2 = this.f2907c;
        if (bArr2 != null) {
            System.arraycopy(bArr, 0, bArr2, 0, i11);
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f2905a.close();
    }

    /* renamed from: g */
    public T m4045g() {
        return this.f2906b;
    }

    /* renamed from: h */
    public byte[] m4046h() {
        return this.f2907c;
    }

    /* renamed from: i */
    public C32457k m4047i() {
        return this.f2909e;
    }

    /* renamed from: j */
    public long m4048j() {
        return this.f2905a.m4061g();
    }

    /* renamed from: q */
    public int m4049q(byte[] bArr) throws IOException {
        return this.f2905a.m4062h(bArr);
    }

    public AbstractC2906b(C2914j c2914j, C32457k c32457k, char[] cArr, int i11, boolean z11) throws IOException {
        this.f2905a = c2914j;
        this.f2906b = (T) mo4042p(c32457k, cArr, z11);
        this.f2909e = c32457k;
        if (C32760j0.m133219i(c32457k).equals(CompressionMethod.DEFLATE)) {
            this.f2907c = new byte[i11];
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        int iM133223m = C32760j0.m133223m(this.f2905a, bArr, i11, i12);
        if (iM133223m > 0) {
            m4044a(bArr, iM133223m);
            this.f2906b.mo4055a(bArr, i11, iM133223m);
        }
        return iM133223m;
    }

    /* renamed from: b */
    public void mo4035b(InputStream inputStream) throws IOException {
    }
}
