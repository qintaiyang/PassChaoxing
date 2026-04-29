package x70;

import java.security.SecureRandom;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.enums.AesKeyStrength;
import y70.C41603b;
import z70.C41889a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x70.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C41318b implements InterfaceC41321e {

    /* renamed from: a */
    public C41889a f150062a;

    /* renamed from: b */
    public C41603b f150063b;

    /* renamed from: d */
    public boolean f150065d;

    /* renamed from: g */
    public final byte[] f150068g;

    /* renamed from: h */
    public final byte[] f150069h;

    /* renamed from: i */
    public byte[] f150070i;

    /* renamed from: j */
    public byte[] f150071j;

    /* renamed from: c */
    public final SecureRandom f150064c = new SecureRandom();

    /* renamed from: e */
    public int f150066e = 1;

    /* renamed from: f */
    public int f150067f = 0;

    @Override // x70.InterfaceC41321e
    /* renamed from: a */
    public int mo5324a(byte[] bArr, int i11, int i12) throws ZipException, IllegalStateException {
        int i13;
        if (this.f150065d) {
            throw new ZipException("AES Encrypter is in finished state (A non 16 byte block has already been passed to encrypter)");
        }
        if (i12 % 16 != 0) {
            this.f150065d = true;
        }
        int i14 = i11;
        while (true) {
            int i15 = i11 + i12;
            if (i14 >= i15) {
                return i12;
            }
            int i16 = i14 + 16;
            this.f150067f = i16 <= i15 ? 16 : i15 - i14;
            C41319c.m167173e(this.f150068g, this.f150066e);
            this.f150062a.m169341e(this.f150068g, this.f150069h);
            int i17 = 0;
            while (true) {
                i13 = this.f150067f;
                if (i17 < i13) {
                    int i18 = i14 + i17;
                    bArr[i18] = (byte) (bArr[i18] ^ this.f150069h[i17]);
                    i17++;
                }
            }
            this.f150063b.m168450f(bArr, i14, i13);
            this.f150066e++;
            i14 = i16;
        }
    }

    @Override // x70.InterfaceC41321e
    /* renamed from: b */
    public int mo5325b(byte[] bArr) throws ZipException {
        if (bArr != null) {
            return mo5324a(bArr, 0, bArr.length);
        }
        throw new ZipException("input bytes are null, cannot perform AES encryption");
    }

    /* renamed from: c */
    public final byte[] m167164c(int i11) throws ZipException {
        if (i11 != 8 && i11 != 16) {
            throw new ZipException("invalid salt size, cannot generate salt");
        }
        int i12 = i11 == 8 ? 2 : 4;
        byte[] bArr = new byte[i11];
        for (int i13 = 0; i13 < i12; i13++) {
            int iNextInt = this.f150064c.nextInt();
            int i14 = i13 * 4;
            bArr[i14] = (byte) (iNextInt >> 24);
            bArr[i14 + 1] = (byte) (iNextInt >> 16);
            bArr[i14 + 2] = (byte) (iNextInt >> 8);
            bArr[i14 + 3] = (byte) iNextInt;
        }
        return bArr;
    }

    /* renamed from: d */
    public byte[] m167165d() {
        return this.f150070i;
    }

    /* renamed from: e */
    public byte[] m167166e() {
        byte[] bArr = new byte[10];
        System.arraycopy(this.f150063b.m168448d(), 0, bArr, 0, 10);
        return bArr;
    }

    /* renamed from: f */
    public byte[] m167167f() {
        return this.f150071j;
    }

    public C41318b(char[] cArr, AesKeyStrength aesKeyStrength, boolean z11) throws ZipException {
        if (cArr != null && cArr.length != 0) {
            if (aesKeyStrength != AesKeyStrength.KEY_STRENGTH_128 && aesKeyStrength != AesKeyStrength.KEY_STRENGTH_256) {
                throw new ZipException("Invalid AES key strength");
            }
            this.f150065d = false;
            this.f150069h = new byte[16];
            this.f150068g = new byte[16];
            m167168g(cArr, aesKeyStrength, z11);
            return;
        }
        throw new ZipException("input password is empty or null");
    }

    /* renamed from: g */
    public final void m167168g(char[] cArr, AesKeyStrength aesKeyStrength, boolean z11) throws ZipException {
        byte[] bArrM167164c = m167164c(aesKeyStrength.getSaltLength());
        this.f150071j = bArrM167164c;
        byte[] bArrM167169a = C41319c.m167169a(bArrM167164c, cArr, aesKeyStrength, z11);
        this.f150070i = C41319c.m167170b(bArrM167169a, aesKeyStrength);
        this.f150062a = C41319c.m167171c(bArrM167169a, aesKeyStrength);
        this.f150063b = C41319c.m167172d(bArrM167169a, aesKeyStrength);
    }
}
