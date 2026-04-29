package x70;

import java.security.SecureRandom;
import net.lingala.zip4j.exception.ZipException;
import z70.C41890b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x70.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C41323g implements InterfaceC41321e {

    /* renamed from: a */
    public final C41890b f150074a = new C41890b();

    /* renamed from: b */
    public byte[] f150075b;

    @Override // x70.InterfaceC41321e
    /* renamed from: a */
    public int mo5324a(byte[] bArr, int i11, int i12) throws ZipException {
        if (i12 < 0) {
            throw new ZipException("invalid length specified to decrpyt data");
        }
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            bArr[i13] = m167175c(bArr[i13]);
        }
        return i12;
    }

    /* renamed from: c */
    public byte m167175c(byte b11) {
        byte bM169347b = (byte) ((this.f150074a.m169347b() & 255) ^ b11);
        this.f150074a.m169349d(b11);
        return bM169347b;
    }

    /* renamed from: d */
    public byte[] m167176d() {
        byte[] bArr = new byte[12];
        SecureRandom secureRandom = new SecureRandom();
        for (int i11 = 0; i11 < 12; i11++) {
            bArr[i11] = m167175c((byte) secureRandom.nextInt(256));
        }
        return bArr;
    }

    /* renamed from: e */
    public byte[] m167177e() {
        return this.f150075b;
    }

    /* renamed from: f */
    public final void m167178f(char[] cArr, long j11, boolean z11) throws ZipException {
        if (cArr == null || cArr.length <= 0) {
            throw new ZipException("input password is null or empty, cannot initialize standard encrypter");
        }
        this.f150074a.m169348c(cArr, z11);
        this.f150075b = m167176d();
        this.f150074a.m169348c(cArr, z11);
        byte[] bArr = this.f150075b;
        bArr[11] = (byte) (j11 >>> 24);
        bArr[10] = (byte) (j11 >>> 16);
        mo5325b(bArr);
    }

    public C41323g(char[] cArr, long j11, boolean z11) throws ZipException {
        m167178f(cArr, j11, z11);
    }

    @Override // x70.InterfaceC41321e
    /* renamed from: b */
    public int mo5325b(byte[] bArr) throws ZipException {
        bArr.getClass();
        return mo5324a(bArr, 0, bArr.length);
    }
}
