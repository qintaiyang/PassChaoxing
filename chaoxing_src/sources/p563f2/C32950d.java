package p563f2;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import p774n2.C37848d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f2.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32950d {

    /* renamed from: a */
    public static final String f126955a = "RSA";

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x002f: MOVE (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:45), block:B:11:0x002f */
    /* renamed from: a */
    public static byte[] m133989a(String str, String str2) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2;
        ByteArrayOutputStream byteArrayOutputStream3 = null;
        try {
        } catch (Throwable th2) {
            th = th2;
            byteArrayOutputStream3 = byteArrayOutputStream;
        }
        try {
            try {
                PublicKey publicKeyM133990b = m133990b(f126955a, str2);
                Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                cipher.init(1, publicKeyM133990b);
                byte[] bytes = str.getBytes("UTF-8");
                int blockSize = cipher.getBlockSize();
                byteArrayOutputStream2 = new ByteArrayOutputStream();
                for (int i11 = 0; i11 < bytes.length; i11 += blockSize) {
                    try {
                        byteArrayOutputStream2.write(cipher.doFinal(bytes, i11, bytes.length - i11 < blockSize ? bytes.length - i11 : blockSize));
                    } catch (Exception e11) {
                        e = e11;
                        C37848d.m155690e(e);
                        if (byteArrayOutputStream2 != null) {
                            byteArrayOutputStream2.close();
                        }
                        return null;
                    }
                }
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                byteArrayOutputStream2.close();
                return byteArray;
            } catch (IOException e12) {
                C37848d.m155690e(e12);
                return null;
            }
        } catch (Exception e13) {
            e = e13;
            byteArrayOutputStream2 = null;
        } catch (Throwable th3) {
            th = th3;
            if (byteArrayOutputStream3 != null) {
                try {
                    byteArrayOutputStream3.close();
                } catch (IOException e14) {
                    C37848d.m155690e(e14);
                }
            }
            throw th;
        }
    }

    /* renamed from: b */
    public static PublicKey m133990b(String str, String str2) throws Exception {
        return KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(C32947a.m133983d(str2)));
    }
}
