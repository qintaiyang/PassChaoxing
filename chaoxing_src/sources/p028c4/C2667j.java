package p028c4;

import androidx.annotation.NonNull;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c4.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2667j extends FilterInputStream {

    /* renamed from: b */
    public static final int f2198b = Integer.MIN_VALUE;

    /* renamed from: c */
    public static final int f2199c = -1;

    /* renamed from: a */
    public int f2200a;

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i9) {
        super.mark(i9);
        this.f2200a = i9;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (m2144g(1L) == -1) {
            return -1;
        }
        int i9 = super.read();
        m2145h(1L);
        return i9;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        super.reset();
        this.f2200a = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        int i9 = this.f2200a;
        return i9 == Integer.MIN_VALUE ? super.available() : Math.min(i9, super.available());
    }

    /* renamed from: g */
    public final long m2144g(long j9) {
        int i9 = this.f2200a;
        if (i9 == 0) {
            return -1L;
        }
        return (i9 == Integer.MIN_VALUE || j9 <= ((long) i9)) ? j9 : i9;
    }

    /* renamed from: h */
    public final void m2145h(long j9) {
        int i9 = this.f2200a;
        if (i9 == Integer.MIN_VALUE || j9 == -1) {
            return;
        }
        this.f2200a = (int) (i9 - j9);
    }

    public C2667j(@NonNull InputStream inputStream) {
        super(inputStream);
        this.f2200a = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j9) throws IOException {
        long jM2144g = m2144g(j9);
        if (jM2144g == -1) {
            return 0L;
        }
        long jSkip = super.skip(jM2144g);
        m2145h(jSkip);
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(@NonNull byte[] bArr, int i9, int i10) throws IOException {
        int iM2144g = (int) m2144g(i10);
        if (iM2144g == -1) {
            return -1;
        }
        int i11 = super.read(bArr, i9, iM2144g);
        m2145h(i11);
        return i11;
    }
}
