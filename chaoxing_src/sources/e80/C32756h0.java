package e80;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.util.Arrays;
import net.lingala.zip4j.exception.ZipException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e80.h0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C32756h0 {

    /* renamed from: a */
    public final byte[] f126363a = new byte[2];

    /* renamed from: b */
    public final byte[] f126364b = new byte[4];

    /* renamed from: c */
    public final byte[] f126365c = new byte[8];

    /* renamed from: a */
    public final void m133186a(InputStream inputStream, byte[] bArr, int i11) throws IOException {
        if (C32760j0.m133223m(inputStream, bArr, 0, i11) != i11) {
            throw new ZipException("Could not fill buffer");
        }
    }

    /* renamed from: d */
    public int m133189d(byte[] bArr) {
        return m133190e(bArr, 0);
    }

    /* renamed from: j */
    public long m133195j(byte[] bArr, int i11) {
        if (bArr.length - i11 < 8) {
            m133199n(this.f126365c);
        }
        System.arraycopy(bArr, i11, this.f126365c, 0, Math.min(bArr.length - i11, 8));
        byte[] bArr2 = this.f126365c;
        return (bArr2[0] & 255) | ((((((((((((((bArr2[7] & 255) << 8) | (bArr2[6] & 255)) << 8) | (bArr2[5] & 255)) << 8) | (bArr2[4] & 255)) << 8) | (bArr2[3] & 255)) << 8) | (bArr2[2] & 255)) << 8) | (bArr2[1] & 255)) << 8);
    }

    /* renamed from: n */
    public final void m133199n(byte[] bArr) {
        Arrays.fill(bArr, (byte) 0);
    }

    /* renamed from: b */
    public int m133187b(InputStream inputStream) throws IOException {
        m133186a(inputStream, this.f126364b, 4);
        return m133189d(this.f126364b);
    }

    /* renamed from: c */
    public int m133188c(RandomAccessFile randomAccessFile) throws IOException {
        randomAccessFile.readFully(this.f126364b);
        return m133189d(this.f126364b);
    }

    /* renamed from: e */
    public int m133190e(byte[] bArr, int i11) {
        return ((((bArr[i11 + 3] & 255) << 8) | (bArr[i11 + 2] & 255)) << 16) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8);
    }

    /* renamed from: f */
    public long m133191f(InputStream inputStream) throws IOException {
        byte[] bArr = this.f126365c;
        m133186a(inputStream, bArr, bArr.length);
        return m133195j(this.f126365c, 0);
    }

    /* renamed from: g */
    public long m133192g(InputStream inputStream, int i11) throws IOException {
        m133199n(this.f126365c);
        m133186a(inputStream, this.f126365c, i11);
        return m133195j(this.f126365c, 0);
    }

    /* renamed from: h */
    public long m133193h(RandomAccessFile randomAccessFile) throws IOException {
        randomAccessFile.readFully(this.f126365c);
        return m133195j(this.f126365c, 0);
    }

    /* renamed from: i */
    public long m133194i(RandomAccessFile randomAccessFile, int i11) throws IOException {
        m133199n(this.f126365c);
        randomAccessFile.readFully(this.f126365c, 0, i11);
        return m133195j(this.f126365c, 0);
    }

    /* renamed from: k */
    public int m133196k(InputStream inputStream) throws IOException {
        byte[] bArr = this.f126363a;
        m133186a(inputStream, bArr, bArr.length);
        return m133198m(this.f126363a, 0);
    }

    /* renamed from: l */
    public int m133197l(RandomAccessFile randomAccessFile) throws IOException {
        randomAccessFile.readFully(this.f126363a);
        return m133198m(this.f126363a, 0);
    }

    /* renamed from: m */
    public int m133198m(byte[] bArr, int i11) {
        return ((bArr[i11 + 1] & 255) << 8) | (bArr[i11] & 255);
    }

    /* renamed from: o */
    public void m133200o(OutputStream outputStream, int i11) throws IOException {
        m133201p(this.f126364b, 0, i11);
        outputStream.write(this.f126364b);
    }

    /* renamed from: p */
    public void m133201p(byte[] bArr, int i11, int i12) {
        bArr[i11 + 3] = (byte) (i12 >>> 24);
        bArr[i11 + 2] = (byte) (i12 >>> 16);
        bArr[i11 + 1] = (byte) (i12 >>> 8);
        bArr[i11] = (byte) (i12 & 255);
    }

    /* renamed from: q */
    public void m133202q(OutputStream outputStream, long j11) throws IOException {
        m133203r(this.f126365c, 0, j11);
        outputStream.write(this.f126365c);
    }

    /* renamed from: r */
    public void m133203r(byte[] bArr, int i11, long j11) {
        bArr[i11 + 7] = (byte) (j11 >>> 56);
        bArr[i11 + 6] = (byte) (j11 >>> 48);
        bArr[i11 + 5] = (byte) (j11 >>> 40);
        bArr[i11 + 4] = (byte) (j11 >>> 32);
        bArr[i11 + 3] = (byte) (j11 >>> 24);
        bArr[i11 + 2] = (byte) (j11 >>> 16);
        bArr[i11 + 1] = (byte) (j11 >>> 8);
        bArr[i11] = (byte) (j11 & 255);
    }

    /* renamed from: s */
    public void m133204s(OutputStream outputStream, int i11) throws IOException {
        m133205t(this.f126363a, 0, i11);
        outputStream.write(this.f126363a);
    }

    /* renamed from: t */
    public void m133205t(byte[] bArr, int i11, int i12) {
        bArr[i11 + 1] = (byte) (i12 >>> 8);
        bArr[i11] = (byte) (i12 & 255);
    }
}
