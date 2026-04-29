package p563f2;

import android.text.TextUtils;
import java.security.SecureRandom;
import javax.crypto.Cipher;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f2.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32949c {
    /* renamed from: a */
    public static byte[] m133988a(Cipher cipher, String str) {
        SecureRandom secureRandom = new SecureRandom();
        int blockSize = cipher.getBlockSize();
        if (TextUtils.isEmpty(str)) {
            str = String.valueOf(secureRandom.nextDouble());
        }
        int i11 = blockSize * 2;
        byte[] bArr = new byte[i11];
        byte[] bArr2 = new byte[blockSize];
        secureRandom.nextBytes(bArr2);
        for (int i12 = 1; i12 < i11; i12++) {
            byte bCodePointAt = (byte) (str.codePointAt(i12 % str.length()) & 127);
            bArr[i12] = bCodePointAt;
            if (i12 >= blockSize) {
                bArr[i12] = (byte) (bArr[0] & bCodePointAt);
            }
        }
        System.arraycopy(bArr, blockSize, bArr2, 0, blockSize);
        return bArr2;
    }
}
