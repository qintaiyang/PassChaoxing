package com.networkbench.agent.impl.util.p427a;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.engines.SM4Engine;
import org.bouncycastle.crypto.macs.CBCBlockCipherMac;
import org.bouncycastle.crypto.macs.GMac;
import org.bouncycastle.crypto.modes.GCMBlockCipher;
import org.bouncycastle.crypto.paddings.BlockCipherPadding;
import org.bouncycastle.crypto.paddings.PKCS7Padding;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.a.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29674h extends C29668b {

    /* renamed from: a */
    public static final String f112112a = "SM4";

    /* renamed from: b */
    public static final String f112113b = "SM4/ECB/PKCS5Padding";

    /* renamed from: c */
    public static final String f112114c = "SM4/ECB/NoPadding";

    /* renamed from: d */
    public static final String f112115d = "SM4/CBC/PKCS5Padding";

    /* renamed from: e */
    public static final String f112116e = "SM4/CBC/NoPadding";

    /* renamed from: f */
    public static final int f112117f = 128;

    /* renamed from: a */
    public static byte[] m119417a() throws NoSuchAlgorithmException, NoSuchProviderException {
        return m119418a(128);
    }

    /* renamed from: b */
    public static byte[] m119425b(byte[] bArr, byte[] bArr2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException {
        return m119415a("SM4/ECB/PKCS5Padding", 2, bArr).doFinal(bArr2);
    }

    /* renamed from: c */
    public static byte[] m119427c(byte[] bArr, byte[] bArr2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException {
        return m119415a(f112114c, 1, bArr).doFinal(bArr2);
    }

    /* renamed from: d */
    public static byte[] m119429d(byte[] bArr, byte[] bArr2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException {
        return m119415a(f112114c, 2, bArr).doFinal(bArr2);
    }

    /* renamed from: e */
    public static byte[] m119431e(byte[] bArr, byte[] bArr2) throws NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException {
        return m119419a("SM4-CMAC", new SecretKeySpec(bArr, "SM4"), bArr2);
    }

    /* renamed from: a */
    public static byte[] m119418a(int i11) throws NoSuchAlgorithmException, NoSuchProviderException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("SM4", (Provider) new BouncyCastleProvider());
        keyGenerator.init(i11, new SecureRandom());
        return keyGenerator.generateKey().getEncoded();
    }

    /* renamed from: b */
    public static byte[] m119426b(byte[] bArr, byte[] bArr2, byte[] bArr3) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, InvalidAlgorithmParameterException {
        return m119416a(f112115d, 2, bArr, bArr2).doFinal(bArr3);
    }

    /* renamed from: c */
    public static byte[] m119428c(byte[] bArr, byte[] bArr2, byte[] bArr3) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, InvalidAlgorithmParameterException {
        return m119416a(f112116e, 1, bArr, bArr2).doFinal(bArr3);
    }

    /* renamed from: d */
    public static byte[] m119430d(byte[] bArr, byte[] bArr2, byte[] bArr3) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, InvalidAlgorithmParameterException {
        return m119416a(f112116e, 2, bArr, bArr2).doFinal(bArr3);
    }

    /* renamed from: e */
    public static byte[] m119432e(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        SM4Engine sM4Engine = new SM4Engine();
        return m119420a((Mac) new CBCBlockCipherMac(sM4Engine, sM4Engine.getBlockSize() * 8, new PKCS7Padding()), bArr, bArr2, bArr3);
    }

    /* renamed from: a */
    public static byte[] m119421a(byte[] bArr, byte[] bArr2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException {
        return m119415a("SM4/ECB/PKCS5Padding", 1, bArr).doFinal(bArr2);
    }

    /* renamed from: a */
    public static byte[] m119424a(byte[] bArr, byte[] bArr2, byte[] bArr3) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, InvalidAlgorithmParameterException {
        return m119416a(f112115d, 1, bArr, bArr2).doFinal(bArr3);
    }

    /* renamed from: a */
    public static byte[] m119422a(byte[] bArr, byte[] bArr2, int i11, byte[] bArr3) {
        return m119420a((Mac) new GMac(new GCMBlockCipher(new SM4Engine()), i11 * 8), bArr, bArr2, bArr3);
    }

    /* renamed from: a */
    public static byte[] m119423a(byte[] bArr, byte[] bArr2, BlockCipherPadding blockCipherPadding, byte[] bArr3) throws Exception {
        SM4Engine sM4Engine = new SM4Engine();
        if (blockCipherPadding == null && bArr3.length % sM4Engine.getBlockSize() != 0) {
            throw new Exception("if no padding, data length must be multiple of SM4 BlockSize");
        }
        return m119420a((Mac) new CBCBlockCipherMac(sM4Engine, sM4Engine.getBlockSize() * 8, blockCipherPadding), bArr, bArr2, bArr3);
    }

    /* renamed from: a */
    private static byte[] m119420a(Mac mac, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        mac.init(new ParametersWithIV(new KeyParameter(bArr), bArr2));
        mac.update(bArr3, 0, bArr3.length);
        byte[] bArr4 = new byte[mac.getMacSize()];
        mac.doFinal(bArr4, 0);
        return bArr4;
    }

    /* renamed from: a */
    private static byte[] m119419a(String str, Key key, byte[] bArr) throws IllegalStateException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException {
        javax.crypto.Mac mac = javax.crypto.Mac.getInstance(str, (Provider) new BouncyCastleProvider());
        mac.init(key);
        mac.update(bArr);
        return mac.doFinal();
    }

    /* renamed from: a */
    private static Cipher m119415a(String str, int i11, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException {
        Cipher cipher = Cipher.getInstance(str, (Provider) new BouncyCastleProvider());
        cipher.init(i11, new SecretKeySpec(bArr, "SM4"));
        return cipher;
    }

    /* renamed from: a */
    private static Cipher m119416a(String str, int i11, byte[] bArr, byte[] bArr2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, InvalidAlgorithmParameterException {
        Cipher cipher = Cipher.getInstance(str, (Provider) new BouncyCastleProvider());
        cipher.init(i11, new SecretKeySpec(bArr, "SM4"), new IvParameterSpec(bArr2));
        return cipher;
    }
}
