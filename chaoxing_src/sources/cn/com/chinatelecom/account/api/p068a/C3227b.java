package cn.com.chinatelecom.account.api.p068a;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.FileViewProvider;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import p563f2.C32950d;

/* renamed from: cn.com.chinatelecom.account.api.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3227b {

    /* renamed from: a */
    private static String f4034a = "RSA/ECB/PKCS1Padding";

    /* renamed from: a */
    public static String m5683a(String str, RSAPublicKey rSAPublicKey) {
        try {
            return C3228c.m5686a(m5685a(rSAPublicKey, str.getBytes()));
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    public static PublicKey m5684a(String str) {
        return KeyFactory.getInstance(C32950d.f126955a).generatePublic(new X509EncodedKeySpec(C3226a.m5681a(str)));
    }

    /* renamed from: a */
    public static byte[] m5685a(RSAPublicKey rSAPublicKey, byte[] bArr) throws Exception {
        if (rSAPublicKey == null) {
            throw new Exception(C3229d.m5688a(new byte[]{InterfaceC3877j.a.f7814V, Byte.MIN_VALUE, -86, InterfaceC3877j.a.f7814V, -91, -116, InterfaceC3877j.a.f7814V, -113, InterfaceC3877j.a.f7839k, -29, -104, InterfaceC3877j.a.f7857t, -18, -78, -80, -19, InterfaceC3877j.a.f7833h, -80, ISO7816.INS_DISABLE_VERIF_REQ, 42, ISO7816.INS_APPEND_RECORD, -91, InterfaceC3877j.a.f7800H, ISO7816.INS_APPEND_RECORD, -92, InterfaceC3877j.a.f7867y, -19, InterfaceC3877j.a.f7791B, -92}));
        }
        try {
            Cipher cipher = Cipher.getInstance(f4034a);
            cipher.init(1, rSAPublicKey);
            return cipher.doFinal(bArr);
        } catch (InvalidKeyException unused) {
            throw new Exception(C3229d.m5688a(new byte[]{InterfaceC3877j.a.f7814V, Byte.MIN_VALUE, -86, InterfaceC3877j.a.f7814V, -91, -116, InterfaceC3877j.a.f7814V, -113, InterfaceC3877j.a.f7839k, -29, -104, InterfaceC3877j.a.f7857t, -29, -105, -108, -20, InterfaceC3877j.a.f7795D, -97, ISO7816.INS_DISABLE_VERIF_REQ, ISO7816.INS_APPEND_RECORD, -91, InterfaceC3877j.a.f7800H, -20, InterfaceC3877j.a.f7845n, FileViewProvider.FCP.FCPTAG_LCS, -20, -107, InterfaceC3877j.a.f7857t}));
        } catch (NoSuchAlgorithmException unused2) {
            throw new Exception(C3229d.m5688a(new byte[]{-20, -99, -86, -20, InterfaceC3877j.a.f7841l, InterfaceC3877j.a.f7855s, InterfaceC3877j.a.f7814V, Byte.MIN_VALUE, -86, InterfaceC3877j.a.f7814V, -91, -116, -19, -92, -99, -20, InterfaceC3877j.a.f7795D, -97}));
        } catch (BadPaddingException unused3) {
            throw new Exception(C3229d.m5688a(new byte[]{-20, InterfaceC3877j.a.f7823c, ISO7816.INS_GET_CHALLENGE, -20, -100, -115, -20, -97, InterfaceC3877j.a.f7797E, -20, ISO7816.INS_GENERAL_AUTHENTICATE_87, -92, InterfaceC3877j.a.f7814V, InterfaceC3877j.a.f7800H, InterfaceC3877j.a.f7793C, -20, ISO7816.INS_GENERAL_AUTHENTICATE_87, -107, InterfaceC3877j.a.f7814V, -105, -123}));
        } catch (IllegalBlockSizeException unused4) {
            throw new Exception(C3229d.m5688a(new byte[]{-20, InterfaceC3877j.a.f7823c, ISO7816.INS_GET_CHALLENGE, -20, -100, -115, -29, -97, InterfaceC3877j.a.f7869z, InterfaceC3877j.a.f7814V, -80, InterfaceC3877j.a.f7851q, -29, -105, -108, -20, InterfaceC3877j.a.f7795D, -97}));
        } catch (NoSuchPaddingException e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
