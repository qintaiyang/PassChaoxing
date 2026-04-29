package x70;

import e80.C32752f0;
import java.security.InvalidKeyException;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.enums.AesKeyStrength;
import y70.C41603b;
import y70.C41604c;
import y70.C41606e;
import z70.C41889a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x70.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C41319c {

    /* renamed from: a */
    public static final int f150072a = 0;

    /* renamed from: b */
    public static byte[] m167170b(byte[] bArr, AesKeyStrength aesKeyStrength) {
        byte[] bArr2 = new byte[2];
        System.arraycopy(bArr, aesKeyStrength.getKeyLength() + aesKeyStrength.getMacLength(), bArr2, 0, 2);
        return bArr2;
    }

    /* renamed from: e */
    public static void m167173e(byte[] bArr, int i11) {
        bArr[0] = (byte) i11;
        bArr[1] = (byte) (i11 >> 8);
        bArr[2] = (byte) (i11 >> 16);
        bArr[3] = (byte) (i11 >> 24);
        for (int i12 = 4; i12 <= 15; i12++) {
            bArr[i12] = 0;
        }
    }

    /* renamed from: a */
    public static byte[] m167169a(byte[] bArr, char[] cArr, AesKeyStrength aesKeyStrength, boolean z11) throws ZipException {
        C41604c c41604c = new C41604c(new C41606e(C32752f0.f126343g, "ISO-8859-1", bArr, 1000));
        int keyLength = aesKeyStrength.getKeyLength();
        int macLength = aesKeyStrength.getMacLength();
        int i11 = keyLength + macLength + 2;
        byte[] bArrM168456f = c41604c.m168456f(cArr, i11, z11);
        if (bArrM168456f == null || bArrM168456f.length != i11) {
            throw new ZipException(String.format("Derived Key invalid for Key Length [%d] MAC Length [%d]", Integer.valueOf(keyLength), Integer.valueOf(macLength)));
        }
        return bArrM168456f;
    }

    /* renamed from: c */
    public static C41889a m167171c(byte[] bArr, AesKeyStrength aesKeyStrength) throws ZipException {
        int keyLength = aesKeyStrength.getKeyLength();
        byte[] bArr2 = new byte[keyLength];
        System.arraycopy(bArr, 0, bArr2, 0, keyLength);
        return new C41889a(bArr2);
    }

    /* renamed from: d */
    public static C41603b m167172d(byte[] bArr, AesKeyStrength aesKeyStrength) throws InvalidKeyException {
        int macLength = aesKeyStrength.getMacLength();
        byte[] bArr2 = new byte[macLength];
        System.arraycopy(bArr, aesKeyStrength.getKeyLength(), bArr2, 0, macLength);
        C41603b c41603b = new C41603b(C32752f0.f126343g);
        c41603b.mo168446b(bArr2);
        return c41603b;
    }
}
