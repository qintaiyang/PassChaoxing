package p203f2;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import p284n2.C6271d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f2.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5836d {

    /* renamed from: a */
    public static final String f18331a = "RSA";

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x002f: MOVE (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:45), block:B:11:0x002f */
    /* renamed from: a */
    public static byte[] m19672a(String str, String str2) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2;
        ByteArrayOutputStream byteArrayOutputStream3 = null;
        try {
        } catch (Throwable th) {
            th = th;
            byteArrayOutputStream3 = byteArrayOutputStream;
        }
        try {
            try {
                PublicKey publicKeyM19673b = m19673b(f18331a, str2);
                Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                cipher.init(1, publicKeyM19673b);
                byte[] bytes = str.getBytes("UTF-8");
                int blockSize = cipher.getBlockSize();
                byteArrayOutputStream2 = new ByteArrayOutputStream();
                for (int i9 = 0; i9 < bytes.length; i9 += blockSize) {
                    try {
                        byteArrayOutputStream2.write(cipher.doFinal(bytes, i9, bytes.length - i9 < blockSize ? bytes.length - i9 : blockSize));
                    } catch (Exception e10) {
                        e = e10;
                        C6271d.m20878e(e);
                        if (byteArrayOutputStream2 != null) {
                            byteArrayOutputStream2.close();
                        }
                        return null;
                    }
                }
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                byteArrayOutputStream2.close();
                return byteArray;
            } catch (IOException e11) {
                C6271d.m20878e(e11);
                return null;
            }
        } catch (Exception e12) {
            e = e12;
            byteArrayOutputStream2 = null;
        } catch (Throwable th2) {
            th = th2;
            if (byteArrayOutputStream3 != null) {
                try {
                    byteArrayOutputStream3.close();
                } catch (IOException e13) {
                    C6271d.m20878e(e13);
                }
            }
            throw th;
        }
    }

    /* renamed from: b */
    public static PublicKey m19673b(String str, String str2) throws Exception {
        return KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(C5833a.m19666d(str2)));
    }
}
