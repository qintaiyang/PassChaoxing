package p563f2;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f2.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32951e {

    /* renamed from: a */
    public static String f126956a = "DESede/CBC/PKCS5Padding";

    /* renamed from: b */
    public static byte[] m133992b(String str, byte[] bArr, String str2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "DESede");
            Cipher cipher = Cipher.getInstance(f126956a);
            cipher.init(2, secretKeySpec, new IvParameterSpec(C32949c.m133988a(cipher, str2)));
            return cipher.doFinal(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: d */
    public static byte[] m133994d(String str, byte[] bArr, String str2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "DESede");
            Cipher cipher = Cipher.getInstance(f126956a);
            cipher.init(1, secretKeySpec, new IvParameterSpec(C32949c.m133988a(cipher, str2)));
            return cipher.doFinal(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static String m133991a(String str, String str2, String str3) {
        try {
            return new String(m133992b(str, C32947a.m133983d(str2), str3));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static String m133993c(String str, String str2, String str3) {
        try {
            return C32947a.m133981b(m133994d(str, str2.getBytes(), str3));
        } catch (Exception unused) {
            return null;
        }
    }
}
