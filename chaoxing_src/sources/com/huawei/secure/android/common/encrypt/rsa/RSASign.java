package com.huawei.secure.android.common.encrypt.rsa;

import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.huawei.secure.android.common.encrypt.utils.C27868b;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class RSASign {

    /* renamed from: a */
    private static final String f105267a = "SHA256WithRSA";

    /* renamed from: b */
    private static final String f105268b = "SHA256WithRSA/PSS";

    /* renamed from: c */
    private static final String f105269c = "RSASign";

    /* renamed from: d */
    private static final String f105270d = "UTF-8";

    /* renamed from: e */
    private static final String f105271e = "";

    /* renamed from: a */
    private static String m112690a(String str, String str2, boolean z11) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C27868b.m112717b(f105269c, "sign content or key is null");
            return "";
        }
        PrivateKey privateKey = EncryptUtil.getPrivateKey(str2);
        return z11 ? newSign(str, privateKey) : sign(str, privateKey);
    }

    public static String newSign(String str, String str2) {
        if (isBuildVersionHigherThan23()) {
            return m112690a(str, str2, true);
        }
        C27868b.m112717b(f105269c, "sdk version is too low");
        return "";
    }

    public static boolean newVerifySign(String str, String str2, String str3) {
        if (isBuildVersionHigherThan23()) {
            return m112692a(str, str2, str3, true);
        }
        C27868b.m112717b(f105269c, "sdk version is too low");
        return false;
    }

    @Deprecated
    public static String sign(String str, String str2) {
        return m112690a(str, str2, false);
    }

    @Deprecated
    public static boolean verifySign(String str, String str2, String str3) {
        return m112692a(str, str2, str3, false);
    }

    public static boolean isBuildVersionHigherThan23() {
        return Build.VERSION.SDK_INT > 23;
    }

    @Deprecated
    public static String sign(String str, PrivateKey privateKey) {
        return m112691a(str, privateKey, false);
    }

    @Deprecated
    public static boolean verifySign(String str, String str2, PublicKey publicKey) {
        return m112693a(str, str2, publicKey, false);
    }

    public static byte[] sign(byte[] bArr, PrivateKey privateKey, boolean z11) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, InvalidAlgorithmParameterException {
        Signature signature;
        byte[] bArr2 = new byte[0];
        if (bArr != null && privateKey != null && RSAEncrypt.isPrivateKeyLengthRight((RSAPrivateKey) privateKey)) {
            try {
                if (z11) {
                    signature = Signature.getInstance(f105268b);
                    signature.setParameter(new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                } else {
                    signature = Signature.getInstance(f105267a);
                }
                signature.initSign(privateKey);
                signature.update(bArr);
                return signature.sign();
            } catch (InvalidAlgorithmParameterException e11) {
                C27868b.m112717b(f105269c, "sign InvalidAlgorithmParameterException: " + e11.getMessage());
                return bArr2;
            } catch (InvalidKeyException e12) {
                C27868b.m112717b(f105269c, "sign InvalidKeyException: " + e12.getMessage());
                return bArr2;
            } catch (NoSuchAlgorithmException e13) {
                C27868b.m112717b(f105269c, "sign NoSuchAlgorithmException: " + e13.getMessage());
                return bArr2;
            } catch (SignatureException e14) {
                C27868b.m112717b(f105269c, "sign SignatureException: " + e14.getMessage());
                return bArr2;
            } catch (Exception e15) {
                C27868b.m112717b(f105269c, "sign Exception: " + e15.getMessage());
                return bArr2;
            }
        }
        C27868b.m112717b(f105269c, "content or privateKey is null , or length is too short");
        return bArr2;
    }

    public static boolean verifySign(byte[] bArr, byte[] bArr2, PublicKey publicKey, boolean z11) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, InvalidAlgorithmParameterException {
        Signature signature;
        if (bArr != null && publicKey != null && bArr2 != null && RSAEncrypt.isPublicKeyLengthRight((RSAPublicKey) publicKey)) {
            try {
                if (z11) {
                    signature = Signature.getInstance(f105268b);
                    signature.setParameter(new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                } else {
                    signature = Signature.getInstance(f105267a);
                }
                signature.initVerify(publicKey);
                signature.update(bArr);
                return signature.verify(bArr2);
            } catch (GeneralSecurityException e11) {
                C27868b.m112717b(f105269c, "check sign exception: " + e11.getMessage());
                return false;
            } catch (Exception e12) {
                C27868b.m112717b(f105269c, "exception : " + e12.getMessage());
                return false;
            }
        }
        C27868b.m112717b(f105269c, "content or publicKey is null , or length is too short");
        return false;
    }

    public static String newSign(String str, PrivateKey privateKey) {
        if (!isBuildVersionHigherThan23()) {
            C27868b.m112717b(f105269c, "sdk version is too low");
            return "";
        }
        return m112691a(str, privateKey, true);
    }

    public static boolean newVerifySign(String str, String str2, PublicKey publicKey) {
        if (!isBuildVersionHigherThan23()) {
            C27868b.m112717b(f105269c, "sdk version is too low");
            return false;
        }
        return m112693a(str, str2, publicKey, true);
    }

    /* renamed from: a */
    private static String m112691a(String str, PrivateKey privateKey, boolean z11) {
        try {
            return Base64.encodeToString(sign(str.getBytes("UTF-8"), privateKey, z11), 0);
        } catch (UnsupportedEncodingException e11) {
            C27868b.m112717b(f105269c, "sign UnsupportedEncodingException: " + e11.getMessage());
            return "";
        }
    }

    /* renamed from: a */
    private static boolean m112692a(String str, String str2, String str3, boolean z11) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str2)) {
            RSAPublicKey publicKey = EncryptUtil.getPublicKey(str3);
            if (z11) {
                return newVerifySign(str, str2, publicKey);
            }
            return verifySign(str, str2, publicKey);
        }
        C27868b.m112717b(f105269c, "content or public key or sign value is null");
        return false;
    }

    /* renamed from: a */
    private static boolean m112693a(String str, String str2, PublicKey publicKey, boolean z11) {
        try {
            return verifySign(str.getBytes("UTF-8"), Base64.decode(str2, 0), publicKey, z11);
        } catch (UnsupportedEncodingException e11) {
            C27868b.m112717b(f105269c, "verifySign UnsupportedEncodingException: " + e11.getMessage());
            return false;
        } catch (Exception e12) {
            C27868b.m112717b(f105269c, "base64 decode Exception : " + e12.getMessage());
            return false;
        }
    }

    public static boolean verifySign(ByteBuffer byteBuffer, byte[] bArr, PublicKey publicKey, boolean z11) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, InvalidAlgorithmParameterException {
        Signature signature;
        if (byteBuffer != null && publicKey != null && bArr != null && RSAEncrypt.isPublicKeyLengthRight((RSAPublicKey) publicKey)) {
            try {
                if (z11) {
                    signature = Signature.getInstance(f105268b);
                    signature.setParameter(new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                } else {
                    signature = Signature.getInstance(f105267a);
                }
                signature.initVerify(publicKey);
                signature.update(byteBuffer);
                return signature.verify(bArr);
            } catch (GeneralSecurityException e11) {
                C27868b.m112717b(f105269c, "check sign exception: " + e11.getMessage());
                return false;
            } catch (Exception e12) {
                C27868b.m112717b(f105269c, "exception : " + e12.getMessage());
                return false;
            }
        }
        C27868b.m112717b(f105269c, "content or publicKey is null , or length is too short");
        return false;
    }

    public static byte[] sign(ByteBuffer byteBuffer, PrivateKey privateKey, boolean z11) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, InvalidAlgorithmParameterException {
        Signature signature;
        byte[] bArrSign = new byte[0];
        if (byteBuffer != null && privateKey != null && RSAEncrypt.isPrivateKeyLengthRight((RSAPrivateKey) privateKey)) {
            try {
                if (z11) {
                    signature = Signature.getInstance(f105268b);
                    signature.setParameter(new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                } else {
                    signature = Signature.getInstance(f105267a);
                }
                signature.initSign(privateKey);
                signature.update(byteBuffer);
                bArrSign = signature.sign();
                C27868b.m112718c(f105269c, "result is : " + Arrays.toString(bArrSign));
                return bArrSign;
            } catch (InvalidAlgorithmParameterException e11) {
                C27868b.m112717b(f105269c, "sign InvalidAlgorithmParameterException: " + e11.getMessage());
                return bArrSign;
            } catch (InvalidKeyException e12) {
                C27868b.m112717b(f105269c, "sign InvalidKeyException: " + e12.getMessage());
                return bArrSign;
            } catch (NoSuchAlgorithmException e13) {
                C27868b.m112717b(f105269c, "sign NoSuchAlgorithmException: " + e13.getMessage());
                return bArrSign;
            } catch (SignatureException e14) {
                C27868b.m112717b(f105269c, "sign SignatureException: " + e14.getMessage());
                return bArrSign;
            } catch (Exception e15) {
                C27868b.m112717b(f105269c, "sign Exception: " + e15.getMessage());
                return bArrSign;
            }
        }
        C27868b.m112717b(f105269c, "content or privateKey is null , or length is too short");
        return bArrSign;
    }
}
