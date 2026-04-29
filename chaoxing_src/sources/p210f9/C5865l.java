package p210f9;

import android.util.Base64;
import com.chaoxing.android.crypto.Ciphertext;
import com.chaoxing.android.crypto.Plaintext;
import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Random;
import p203f2.C5833a;
import p203f2.C5836d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f9.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5865l {

    /* renamed from: a */
    public static final char[] f18452a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'A', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '`', '!', '@', '#', '$', '%', '^', '&', '*', '(', ')', '-', C5833a.f18328h, '[', ']', '.', '/', '~', '{', '}', '|', ':', '<', '>', '?'};

    /* renamed from: b */
    public static final String f18453b = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQC/DnmeqZX/yc7zqQDsahg3PNqeSCpP4koVxqWs\nziuq6hdDJfaNiP6Jxlr6FiuV8nQtiUNkWLzY3xE/1Y5WeeQoy5fAs2R9lNo3p6DaI4Aqe4LzWst0\nN9YTf0ZzYh+QWPq1zt5OPkiquiq89XBWVkoONsTqRYoYTwacuJp6xz22dwIDAQAB";

    /* renamed from: c */
    public static final byte[] f18454c;

    /* renamed from: d */
    public static final byte[] f18455d;

    /* renamed from: e */
    public static final String f18456e;

    static {
        byte[] bArrM19733a = m19733a(8);
        try {
            Ciphertext ciphertextMo19718a = C5858e.m19730j(new C5869p(f18453b)).mo19718a(new Plaintext(bArrM19733a));
            f18454c = bArrM19733a;
            f18455d = bArrM19733a;
            f18456e = ciphertextMo19718a.getBytes_Base64();
        } catch (Exception e10) {
            e10.printStackTrace();
            throw new RuntimeException(e10);
        }
    }

    /* renamed from: b */
    public static String[] m19734b() throws Exception {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(C5836d.f18331a);
        keyPairGenerator.initialize(1024);
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        PrivateKey privateKey = keyPairGenerateKeyPair.getPrivate();
        PublicKey publicKey = keyPairGenerateKeyPair.getPublic();
        return new String[]{Base64.encodeToString(privateKey.getEncoded(), 0), Base64.encodeToString(publicKey.getEncoded(), 0)};
    }

    /* renamed from: c */
    public static String m19735c(int size) {
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i9 = 0; i9 < size; i9++) {
            char[] cArr = f18452a;
            sb.append(cArr[random.nextInt(cArr.length)]);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static byte[] m19733a(int size) {
        return m19735c(size).getBytes(StandardCharsets.UTF_8);
    }
}
