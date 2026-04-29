package cn.com.chinatelecom.account.api.p035a;

import com.alibaba.fastjson2.InterfaceC3351j;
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
import p203f2.C5836d;

/* renamed from: cn.com.chinatelecom.account.api.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2714b {

    /* renamed from: a */
    private static String f2333a = "RSA/ECB/PKCS1Padding";

    /* renamed from: a */
    public static String m2392a(String str, RSAPublicKey rSAPublicKey) {
        try {
            return C2715c.m2395a(m2394a(rSAPublicKey, str.getBytes()));
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    public static PublicKey m2393a(String str) {
        return KeyFactory.getInstance(C5836d.f18331a).generatePublic(new X509EncodedKeySpec(C2713a.m2390a(str)));
    }

    /* renamed from: a */
    public static byte[] m2394a(RSAPublicKey rSAPublicKey, byte[] bArr) throws Exception {
        if (rSAPublicKey == null) {
            throw new Exception(C2716d.m2397a(new byte[]{InterfaceC3351j.a.f6087V, Byte.MIN_VALUE, InterfaceC3351j.a.f6120o, InterfaceC3351j.a.f6087V, InterfaceC3351j.a.f6110j, -116, InterfaceC3351j.a.f6087V, -113, InterfaceC3351j.a.f6112k, -29, -104, InterfaceC3351j.a.f6130t, -18, InterfaceC3351j.a.f6136w, InterfaceC3351j.a.f6132u, -19, InterfaceC3351j.a.f6106h, InterfaceC3351j.a.f6132u, 38, 42, -30, InterfaceC3351j.a.f6110j, InterfaceC3351j.a.f6073H, -30, InterfaceC3351j.a.f6108i, InterfaceC3351j.a.f6140y, -19, InterfaceC3351j.a.f6064B, InterfaceC3351j.a.f6108i}));
        }
        try {
            Cipher cipher = Cipher.getInstance(f2333a);
            cipher.init(1, rSAPublicKey);
            return cipher.doFinal(bArr);
        } catch (InvalidKeyException unused) {
            throw new Exception(C2716d.m2397a(new byte[]{InterfaceC3351j.a.f6087V, Byte.MIN_VALUE, InterfaceC3351j.a.f6120o, InterfaceC3351j.a.f6087V, InterfaceC3351j.a.f6110j, -116, InterfaceC3351j.a.f6087V, -113, InterfaceC3351j.a.f6112k, -29, -104, InterfaceC3351j.a.f6130t, -29, -105, -108, -20, InterfaceC3351j.a.f6068D, -97, 38, -30, InterfaceC3351j.a.f6110j, InterfaceC3351j.a.f6073H, -20, InterfaceC3351j.a.f6118n, -118, -20, -107, InterfaceC3351j.a.f6130t}));
        } catch (NoSuchAlgorithmException unused2) {
            throw new Exception(C2716d.m2397a(new byte[]{-20, -99, InterfaceC3351j.a.f6120o, -20, InterfaceC3351j.a.f6114l, InterfaceC3351j.a.f6128s, InterfaceC3351j.a.f6087V, Byte.MIN_VALUE, InterfaceC3351j.a.f6120o, InterfaceC3351j.a.f6087V, InterfaceC3351j.a.f6110j, -116, -19, InterfaceC3351j.a.f6108i, -99, -20, InterfaceC3351j.a.f6068D, -97}));
        } catch (BadPaddingException unused3) {
            throw new Exception(C2716d.m2397a(new byte[]{-20, InterfaceC3351j.a.f6096c, -124, -20, -100, -115, -20, -97, InterfaceC3351j.a.f6070E, -20, -121, InterfaceC3351j.a.f6108i, InterfaceC3351j.a.f6087V, InterfaceC3351j.a.f6073H, InterfaceC3351j.a.f6066C, -20, -121, -107, InterfaceC3351j.a.f6087V, -105, -123}));
        } catch (IllegalBlockSizeException unused4) {
            throw new Exception(C2716d.m2397a(new byte[]{-20, InterfaceC3351j.a.f6096c, -124, -20, -100, -115, -29, -97, InterfaceC3351j.a.f6142z, InterfaceC3351j.a.f6087V, InterfaceC3351j.a.f6132u, InterfaceC3351j.a.f6124q, -29, -105, -108, -20, InterfaceC3351j.a.f6068D, -97}));
        } catch (NoSuchPaddingException e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
