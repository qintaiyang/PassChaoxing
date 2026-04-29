package p570f9;

import android.util.Base64;
import com.chaoxing.android.crypto.Ciphertext;
import com.chaoxing.android.crypto.Plaintext;
import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Random;
import kotlin.text.C36700v0;
import p563f2.C32947a;
import p563f2.C32950d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f9.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33006l {

    /* renamed from: a */
    public static final char[] f127135a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'A', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '`', '!', '@', '#', '$', '%', '^', C36700v0.f136560d, '*', '(', ')', '-', C32947a.f126952h, '[', ']', '.', '/', '~', '{', '}', '|', ':', C36700v0.f136561e, C36700v0.f136562f, '?'};

    /* renamed from: b */
    public static final String f127136b = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQC/DnmeqZX/yc7zqQDsahg3PNqeSCpP4koVxqWs\nziuq6hdDJfaNiP6Jxlr6FiuV8nQtiUNkWLzY3xE/1Y5WeeQoy5fAs2R9lNo3p6DaI4Aqe4LzWst0\nN9YTf0ZzYh+QWPq1zt5OPkiquiq89XBWVkoONsTqRYoYTwacuJp6xz22dwIDAQAB";

    /* renamed from: c */
    public static final byte[] f127137c;

    /* renamed from: d */
    public static final byte[] f127138d;

    /* renamed from: e */
    public static final String f127139e;

    static {
        byte[] bArrM134114a = m134114a(8);
        try {
            Ciphertext ciphertextMo134099a = C32999e.m134111j(new C33010p(f127136b)).mo134099a(new Plaintext(bArrM134114a));
            f127137c = bArrM134114a;
            f127138d = bArrM134114a;
            f127139e = ciphertextMo134099a.getBytes_Base64();
        } catch (Exception e11) {
            e11.printStackTrace();
            throw new RuntimeException(e11);
        }
    }

    /* renamed from: b */
    public static String[] m134115b() throws Exception {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(C32950d.f126955a);
        keyPairGenerator.initialize(1024);
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        PrivateKey privateKey = keyPairGenerateKeyPair.getPrivate();
        PublicKey publicKey = keyPairGenerateKeyPair.getPublic();
        return new String[]{Base64.encodeToString(privateKey.getEncoded(), 0), Base64.encodeToString(publicKey.getEncoded(), 0)};
    }

    /* renamed from: c */
    public static String m134116c(int size) {
        StringBuilder sb2 = new StringBuilder();
        Random random = new Random();
        for (int i11 = 0; i11 < size; i11++) {
            char[] cArr = f127135a;
            sb2.append(cArr[random.nextInt(cArr.length)]);
        }
        return sb2.toString();
    }

    /* renamed from: a */
    public static byte[] m134114a(int size) {
        return m134116c(size).getBytes(StandardCharsets.UTF_8);
    }
}
