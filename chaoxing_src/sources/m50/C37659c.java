package m50;

import java.io.IOException;
import java.io.InputStream;
import kotlin.collections.C35407q;
import kotlin.jvm.internal.C35645f0;
import kotlin.p721io.encoding.Base64;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC37660d
/* renamed from: m50.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37659c extends InputStream {

    /* renamed from: a */
    @NotNull
    public final InputStream f138707a;

    /* renamed from: b */
    @NotNull
    public final Base64 f138708b;

    /* renamed from: c */
    public boolean f138709c;

    /* renamed from: d */
    public boolean f138710d;

    /* renamed from: e */
    @NotNull
    public final byte[] f138711e;

    /* renamed from: f */
    @NotNull
    public final byte[] f138712f;

    /* renamed from: g */
    @NotNull
    public final byte[] f138713g;

    /* renamed from: h */
    public int f138714h;

    /* renamed from: i */
    public int f138715i;

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i11 = this.f138714h;
        if (i11 < this.f138715i) {
            int i12 = this.f138713g[i11] & 255;
            this.f138714h = i11 + 1;
            m154737j();
            return i12;
        }
        int i13 = read(this.f138711e, 0, 1);
        if (i13 == -1) {
            return -1;
        }
        if (i13 == 1) {
            return this.f138711e[0] & 255;
        }
        throw new IllegalStateException("Unreachable");
    }

    public C37659c(@NotNull InputStream input, @NotNull Base64 base64) {
        C35645f0.m144276p(input, "input");
        C35645f0.m144276p(base64, "base64");
        this.f138707a = input;
        this.f138708b = base64;
        this.f138711e = new byte[1];
        this.f138712f = new byte[1024];
        this.f138713g = new byte[1024];
    }

    /* renamed from: a */
    public final void m154732a(byte[] bArr, int i11, int i12) {
        byte[] bArr2 = this.f138713g;
        int i13 = this.f138714h;
        C35407q.m143091v0(bArr2, bArr, i11, i13, i13 + i12);
        this.f138714h += i12;
        m154737j();
    }

    /* renamed from: b */
    public final int m154733b(byte[] bArr, int i11, int i12, int i13) {
        int i14 = this.f138715i;
        this.f138715i = i14 + this.f138708b.m143776p(this.f138712f, this.f138713g, i14, 0, i13);
        int iMin = Math.min(m154734g(), i12 - i11);
        m154732a(bArr, i11, iMin);
        m154738p();
        return iMin;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f138709c) {
            return;
        }
        this.f138709c = true;
        this.f138707a.close();
    }

    /* renamed from: g */
    public final int m154734g() {
        return this.f138715i - this.f138714h;
    }

    /* renamed from: h */
    public final int m154735h(int i11) throws IOException {
        this.f138712f[i11] = Base64.f133528k;
        if ((i11 & 3) != 2) {
            return i11 + 1;
        }
        int iM154736i = m154736i();
        if (iM154736i >= 0) {
            this.f138712f[i11 + 1] = (byte) iM154736i;
        }
        return i11 + 2;
    }

    /* renamed from: i */
    public final int m154736i() throws IOException {
        int i11;
        if (!this.f138708b.m143762H()) {
            return this.f138707a.read();
        }
        do {
            i11 = this.f138707a.read();
            if (i11 == -1) {
                break;
            }
        } while (!C37658b.m154731e(i11));
        return i11;
    }

    /* renamed from: j */
    public final void m154737j() {
        if (this.f138714h == this.f138715i) {
            this.f138714h = 0;
            this.f138715i = 0;
        }
    }

    /* renamed from: p */
    public final void m154738p() {
        byte[] bArr = this.f138713g;
        int length = bArr.length;
        int i11 = this.f138715i;
        if ((this.f138712f.length / 4) * 3 > length - i11) {
            C35407q.m143091v0(bArr, bArr, 0, this.f138714h, i11);
            this.f138715i -= this.f138714h;
            this.f138714h = 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0079, code lost:
    
        if (r3 != r11) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x007b, code lost:
    
        if (r4 == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x007d, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007f, code lost:
    
        return r3 - r11;
     */
    @Override // java.io.InputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int read(@NotNull byte[] destination, int i11, int i12) throws IOException {
        int i13;
        boolean z11;
        C35645f0.m144276p(destination, "destination");
        if (i11 >= 0 && i12 >= 0 && (i13 = i11 + i12) <= destination.length) {
            if (!this.f138709c) {
                if (this.f138710d) {
                    return -1;
                }
                if (i12 == 0) {
                    return 0;
                }
                if (m154734g() >= i12) {
                    m154732a(destination, i11, i12);
                    return i12;
                }
                int iM154734g = (((i12 - m154734g()) + 2) / 3) * 4;
                int iM154733b = i11;
                while (true) {
                    boolean z12 = this.f138710d;
                    if (z12 || iM154734g <= 0) {
                        break;
                    }
                    int iMin = Math.min(this.f138712f.length, iM154734g);
                    int iM154735h = 0;
                    while (true) {
                        z11 = this.f138710d;
                        if (z11 || iM154735h >= iMin) {
                            break;
                        }
                        int iM154736i = m154736i();
                        if (iM154736i == -1) {
                            this.f138710d = true;
                        } else if (iM154736i != 61) {
                            this.f138712f[iM154735h] = (byte) iM154736i;
                            iM154735h++;
                        } else {
                            iM154735h = m154735h(iM154735h);
                            this.f138710d = true;
                        }
                    }
                    if (!z11 && iM154735h != iMin) {
                        throw new IllegalStateException("Check failed.");
                    }
                    iM154734g -= iM154735h;
                    iM154733b += m154733b(destination, iM154733b, i13, iM154735h);
                }
            } else {
                throw new IOException("The input stream is closed.");
            }
        } else {
            throw new IndexOutOfBoundsException("offset: " + i11 + ", length: " + i12 + ", buffer size: " + destination.length);
        }
    }
}
