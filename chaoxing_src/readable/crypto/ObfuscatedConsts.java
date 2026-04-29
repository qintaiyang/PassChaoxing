package mt;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: mt.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37811a {

    /* renamed from: a */
    public static byte[] f139581a = {90, 114, 67, 114, 78, 87, 108, 77, 117, 75, 49, 88, 56, InterfaceC3877j.a.f7838j0, InterfaceC3877j.a.f7836i0, 119};

    /* renamed from: b */
    public static byte[] f139582b = {67, 77, 115, 67, 67, 66, 88, ISO7816.INS_GENERATE_ASYMMETRIC_KEY_PAIR, 85, 67, 88, 103, 51, InterfaceC3877j.a.f7864w0, 65, 108};

    /* renamed from: c */
    public static final String f139583c = "AES";

    /* renamed from: d */
    public static final String f139584d = "AES/ECB/PKCS5Padding";

    /* renamed from: a */
    public static byte[] m155536a(byte[] data) throws Exception {
        return m155538c(data, m155546k(f139581a), f139584d);
    }

    /* renamed from: b */
    public static byte[] m155537b(byte[] data, Key key) throws Exception {
        return m155538c(data, key, f139584d);
    }

    /* renamed from: d */
    public static byte[] m155539d(byte[] data, byte[] key) throws Exception {
        return m155540e(data, key, f139584d);
    }

    /* renamed from: f */
    public static byte[] m155541f(byte[] data) throws Exception {
        return m155538c(data, m155546k(f139582b), f139584d);
    }

    /* renamed from: g */
    public static byte[] m155542g(byte[] data) throws Exception {
        return m155543h(data, m155546k(f139581a), f139584d);
    }

    /* renamed from: j */
    public static byte[] m155545j(byte[] data) throws Exception {
        return m155543h(data, m155546k(f139582b), f139584d);
    }

    /* renamed from: k */
    public static Key m155546k(byte[] key) {
        return new SecretKeySpec(key, f139583c);
    }

    /* renamed from: c */
    public static byte[] m155538c(byte[] data, Key key, String cipherAlgorithm) throws Exception {
        Cipher cipher = Cipher.getInstance(cipherAlgorithm);
        cipher.init(2, key);
        return cipher.doFinal(data);
    }

    /* renamed from: e */
    public static byte[] m155540e(byte[] data, byte[] key, String cipherAlgorithm) throws Exception {
        return m155538c(data, m155546k(key), cipherAlgorithm);
    }

    /* renamed from: h */
    public static byte[] m155543h(byte[] data, Key key, String cipherAlgorithm) throws Exception {
        Cipher cipher = Cipher.getInstance(cipherAlgorithm);
        cipher.init(1, key);
        return cipher.doFinal(data);
    }

    /* renamed from: i */
    public static byte[] m155544i(byte[] data, byte[] key, String cipherAlgorithm) throws Exception {
        return m155543h(data, m155546k(key), cipherAlgorithm);
    }
}
