package p203f2;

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
public class C5837e {

    /* renamed from: a */
    public static String f18332a = "DESede/CBC/PKCS5Padding";

    /* renamed from: b */
    public static byte[] m19675b(String str, byte[] bArr, String str2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "DESede");
            Cipher cipher = Cipher.getInstance(f18332a);
            cipher.init(2, secretKeySpec, new IvParameterSpec(C5835c.m19671a(cipher, str2)));
            return cipher.doFinal(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: d */
    public static byte[] m19677d(String str, byte[] bArr, String str2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "DESede");
            Cipher cipher = Cipher.getInstance(f18332a);
            cipher.init(1, secretKeySpec, new IvParameterSpec(C5835c.m19671a(cipher, str2)));
            return cipher.doFinal(bArr);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static String m19674a(String str, String str2, String str3) {
        try {
            return new String(m19675b(str, C5833a.m19666d(str2), str3));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static String m19676c(String str, String str2, String str3) {
        try {
            return C5833a.m19664b(m19677d(str, str2.getBytes(), str3));
        } catch (Exception unused) {
            return null;
        }
    }
}
