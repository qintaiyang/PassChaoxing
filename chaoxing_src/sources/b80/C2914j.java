package b80;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b80.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C2914j extends InputStream {

    /* renamed from: e */
    public static final int f2923e = 15;

    /* renamed from: a */
    public InputStream f2924a;

    /* renamed from: b */
    public long f2925b = 0;

    /* renamed from: c */
    public byte[] f2926c = new byte[1];

    /* renamed from: d */
    public long f2927d;

    /* renamed from: i */
    public final int m4063i(byte[] bArr, int i11) throws IOException {
        int length = bArr.length - i11;
        int i12 = 0;
        for (int i13 = 0; i11 < bArr.length && i12 != -1 && i13 < 15; i13++) {
            i12 += this.f2924a.read(bArr, i11, length);
            if (i12 > 0) {
                i11 += i12;
                length -= i12;
            }
        }
        return i11;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (read(this.f2926c) == -1) {
            return -1;
        }
        return this.f2926c[0];
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f2924a.close();
    }

    /* renamed from: g */
    public long m4061g() {
        return this.f2925b;
    }

    /* renamed from: h */
    public int m4062h(byte[] bArr) throws IOException {
        int i11 = this.f2924a.read(bArr);
        if (i11 == -1) {
            throw new IOException("Unexpected EOF reached when trying to read stream");
        }
        if (i11 == bArr.length) {
            return i11;
        }
        int iM4063i = m4063i(bArr, i11);
        if (iM4063i == bArr.length) {
            return iM4063i;
        }
        throw new IOException("Cannot read fully into byte buffer");
    }

    public C2914j(InputStream inputStream, long j11) {
        this.f2924a = inputStream;
        this.f2927d = j11;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        long j11 = this.f2927d;
        if (j11 != -1) {
            long j12 = this.f2925b;
            if (j12 >= j11) {
                return -1;
            }
            if (i12 > j11 - j12) {
                i12 = (int) (j11 - j12);
            }
        }
        int i13 = this.f2924a.read(bArr, i11, i12);
        if (i13 > 0) {
            this.f2925b += i13;
        }
        return i13;
    }
}
