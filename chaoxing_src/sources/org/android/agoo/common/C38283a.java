package org.android.agoo.common;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.landicorp.robert.comm.link.CommPackage;
import e80.C32752f0;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: org.android.agoo.common.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38283a {

    /* renamed from: a */
    private static byte[] f141220a = {82, 22, 50, ISO7816.INS_RESET_RETRY_CTR, InterfaceC3877j.a.f7822b0, InterfaceC3877j.a.f7790A0, InterfaceC3877j.a.f7813U, -114, InterfaceC3877j.a.f7845n, InterfaceC3877j.a.f7813U, 37, CommPackage.ETB, InterfaceC3877j.a.f7810R, CommPackage.ETB, -33, 75};

    /* renamed from: b */
    private static ThreadLocal<Cipher> f141221b = new ThreadLocal<>();

    /* renamed from: c */
    private static final AlgorithmParameterSpec f141222c = new IvParameterSpec(f141220a);

    /* renamed from: a */
    public static final byte[] m158037a(byte[] bArr, SecretKeySpec secretKeySpec, byte[] bArr2) throws IllegalArgumentException {
        try {
            return m158035a(secretKeySpec, bArr2, 2).doFinal(bArr);
        } catch (BadPaddingException e11) {
            throw new IllegalArgumentException("AES decrypt error:" + e11.getMessage(), e11);
        } catch (IllegalBlockSizeException e12) {
            throw new IllegalArgumentException("AES decrypt error:" + e12.getMessage(), e12);
        }
    }

    /* renamed from: a */
    private static final Cipher m158035a(SecretKeySpec secretKeySpec, byte[] bArr, int i11) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipherM158034a = m158034a();
        try {
            cipherM158034a.init(i11, secretKeySpec, new IvParameterSpec(bArr));
            return cipherM158034a;
        } catch (IllegalArgumentException e11) {
            throw new RuntimeException("init Chipher error:" + e11.getMessage(), e11);
        } catch (InvalidAlgorithmParameterException e12) {
            throw new RuntimeException("init Chipher error:" + e12.getMessage(), e12);
        } catch (InvalidKeyException e13) {
            throw new RuntimeException("init Chipher error:" + e13.getMessage(), e13);
        }
    }

    /* renamed from: a */
    private static final Cipher m158034a() throws NoSuchPaddingException, NoSuchAlgorithmException {
        Cipher cipher = f141221b.get();
        if (cipher != null) {
            return cipher;
        }
        try {
            Cipher cipher2 = Cipher.getInstance("AES/CBC/PKCS5Padding");
            f141221b.set(cipher2);
            return cipher2;
        } catch (NoSuchAlgorithmException e11) {
            throw new RuntimeException("get Chipher error:" + e11.getMessage(), e11);
        } catch (NoSuchPaddingException e12) {
            throw new RuntimeException("get Chipher error:" + e12.getMessage(), e12);
        }
    }

    /* renamed from: a */
    public static final byte[] m158036a(byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (Throwable th2) {
            throw new RuntimeException("md5 value Throwable", th2);
        }
    }

    /* renamed from: a */
    public static byte[] m158038a(byte[] bArr, byte[] bArr2) {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, C32752f0.f126343g);
        try {
            Mac mac = Mac.getInstance(C32752f0.f126343g);
            mac.init(secretKeySpec);
            return mac.doFinal(bArr2);
        } catch (Throwable th2) {
            throw new RuntimeException("HmacSHA1 Throwable", th2);
        }
    }
}
