package p058c4;

import androidx.annotation.NonNull;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c4.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3112j extends FilterInputStream {

    /* renamed from: b */
    public static final int f3689b = Integer.MIN_VALUE;

    /* renamed from: c */
    public static final int f3690c = -1;

    /* renamed from: a */
    public int f3691a;

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i11) {
        super.mark(i11);
        this.f3691a = i11;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (m5075g(1L) == -1) {
            return -1;
        }
        int i11 = super.read();
        m5076h(1L);
        return i11;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        super.reset();
        this.f3691a = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        int i11 = this.f3691a;
        return i11 == Integer.MIN_VALUE ? super.available() : Math.min(i11, super.available());
    }

    /* renamed from: g */
    public final long m5075g(long j11) {
        int i11 = this.f3691a;
        if (i11 == 0) {
            return -1L;
        }
        return (i11 == Integer.MIN_VALUE || j11 <= ((long) i11)) ? j11 : i11;
    }

    /* renamed from: h */
    public final void m5076h(long j11) {
        int i11 = this.f3691a;
        if (i11 == Integer.MIN_VALUE || j11 == -1) {
            return;
        }
        this.f3691a = (int) (i11 - j11);
    }

    public C3112j(@NonNull InputStream inputStream) {
        super(inputStream);
        this.f3691a = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j11) throws IOException {
        long jM5075g = m5075g(j11);
        if (jM5075g == -1) {
            return 0L;
        }
        long jSkip = super.skip(jM5075g);
        m5076h(jSkip);
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(@NonNull byte[] bArr, int i11, int i12) throws IOException {
        int iM5075g = (int) m5075g(i12);
        if (iM5075g == -1) {
            return -1;
        }
        int i13 = super.read(bArr, i11, iM5075g);
        m5076h(i13);
        return i13;
    }
}
