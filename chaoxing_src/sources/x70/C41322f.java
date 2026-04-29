package x70;

import net.lingala.zip4j.exception.ZipException;
import z70.C41890b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x70.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C41322f implements InterfaceC41320d {

    /* renamed from: a */
    public C41890b f150073a = new C41890b();

    @Override // x70.InterfaceC41320d
    /* renamed from: a */
    public int mo4055a(byte[] bArr, int i11, int i12) throws ZipException {
        if (i11 < 0 || i12 < 0) {
            throw new ZipException("one of the input parameters were null in standard decrypt data");
        }
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            byte bM169347b = (byte) (((bArr[i13] & 255) ^ this.f150073a.m169347b()) & 255);
            this.f150073a.m169349d(bM169347b);
            bArr[i13] = bM169347b;
        }
        return i12;
    }

    /* renamed from: b */
    public final void m167174b(byte[] bArr, char[] cArr, long j11, long j12, boolean z11) throws ZipException {
        byte bM169347b;
        if (cArr == null || cArr.length <= 0) {
            throw new ZipException("Wrong password!", ZipException.Type.WRONG_PASSWORD);
        }
        this.f150073a.m169348c(cArr, z11);
        int i11 = 0;
        byte b11 = bArr[0];
        while (i11 < 12) {
            i11++;
            if (i11 == 12 && (bM169347b = (byte) (this.f150073a.m169347b() ^ b11)) != ((byte) (j12 >> 24)) && bM169347b != ((byte) (j11 >> 8))) {
                throw new ZipException("Wrong password!", ZipException.Type.WRONG_PASSWORD);
            }
            C41890b c41890b = this.f150073a;
            c41890b.m169349d((byte) (c41890b.m169347b() ^ b11));
            if (i11 != 12) {
                b11 = bArr[i11];
            }
        }
    }

    public C41322f(char[] cArr, long j11, long j12, byte[] bArr, boolean z11) throws ZipException {
        m167174b(bArr, cArr, j12, j11, z11);
    }
}
