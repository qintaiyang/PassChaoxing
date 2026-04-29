package x70;

import d80.C32447a;
import java.util.Arrays;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.enums.AesKeyStrength;
import y70.C41603b;
import z70.C41889a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x70.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C41317a implements InterfaceC41320d {

    /* renamed from: a */
    public C41889a f150057a;

    /* renamed from: b */
    public C41603b f150058b;

    /* renamed from: c */
    public int f150059c = 1;

    /* renamed from: d */
    public byte[] f150060d = new byte[16];

    /* renamed from: e */
    public byte[] f150061e = new byte[16];

    @Override // x70.InterfaceC41320d
    /* renamed from: a */
    public int mo4055a(byte[] bArr, int i11, int i12) throws ZipException, IllegalStateException {
        int i13 = i11;
        while (true) {
            int i14 = i11 + i12;
            if (i13 >= i14) {
                return i12;
            }
            int i15 = i13 + 16;
            int i16 = i15 <= i14 ? 16 : i14 - i13;
            this.f150058b.m168450f(bArr, i13, i16);
            C41319c.m167173e(this.f150060d, this.f150059c);
            this.f150057a.m169341e(this.f150060d, this.f150061e);
            for (int i17 = 0; i17 < i16; i17++) {
                int i18 = i13 + i17;
                bArr[i18] = (byte) (bArr[i18] ^ this.f150061e[i17]);
            }
            this.f150059c++;
            i13 = i15;
        }
    }

    /* renamed from: b */
    public byte[] m167162b() {
        return this.f150058b.m168448d();
    }

    /* renamed from: c */
    public final void m167163c(byte[] bArr, byte[] bArr2, char[] cArr, C32447a c32447a, boolean z11) throws ZipException {
        if (cArr == null || cArr.length <= 0) {
            throw new ZipException("empty or null password provided for AES decryption", ZipException.Type.WRONG_PASSWORD);
        }
        AesKeyStrength aesKeyStrengthM132099c = c32447a.m132099c();
        byte[] bArrM167169a = C41319c.m167169a(bArr, cArr, aesKeyStrengthM132099c, z11);
        if (!Arrays.equals(bArr2, C41319c.m167170b(bArrM167169a, aesKeyStrengthM132099c))) {
            throw new ZipException("Wrong Password", ZipException.Type.WRONG_PASSWORD);
        }
        this.f150057a = C41319c.m167171c(bArrM167169a, aesKeyStrengthM132099c);
        this.f150058b = C41319c.m167172d(bArrM167169a, aesKeyStrengthM132099c);
    }

    public C41317a(C32447a c32447a, char[] cArr, byte[] bArr, byte[] bArr2, boolean z11) throws ZipException {
        m167163c(bArr, bArr2, cArr, c32447a, z11);
    }
}
