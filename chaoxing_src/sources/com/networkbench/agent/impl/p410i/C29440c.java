package com.networkbench.agent.impl.p410i;

import com.alibaba.fastjson2.InterfaceC3877j;
import java.security.Provider;
import java.security.SecureRandom;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.pqc.math.linearalgebra.ByteUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.i.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29440c {

    /* renamed from: a */
    public static final String f111216a = "SM4";

    /* renamed from: b */
    public static final String f111217b = "SM4/ECB/PKCS5Padding";

    /* renamed from: c */
    public static final int f111218c = 128;

    /* renamed from: d */
    private static final String f111219d = "UTF-8";

    /* renamed from: e */
    private static final char[] f111220e = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a */
    public static String m118514a() throws Exception {
        return new String(m118520a(m118518a(128)));
    }

    /* renamed from: b */
    public static byte[] m118522b(byte[] bArr, byte[] bArr2) throws Exception {
        return m118516a("SM4/ECB/PKCS5Padding", 1, bArr).doFinal(bArr2);
    }

    /* renamed from: a */
    public static char[] m118520a(byte[] bArr) {
        char[] cArr = new char[bArr.length << 1];
        int i11 = 0;
        for (byte b11 : bArr) {
            int i12 = i11 + 1;
            char[] cArr2 = f111220e;
            cArr[i11] = cArr2[(b11 & InterfaceC3877j.a.f7822b0) >>> 4];
            i11 += 2;
            cArr[i12] = cArr2[b11 & 15];
        }
        return cArr;
    }

    /* renamed from: d */
    public static byte[] m118524d(byte[] bArr, byte[] bArr2) throws Exception {
        return m118516a("SM4/ECB/PKCS5Padding", 2, bArr).doFinal(bArr2);
    }

    /* renamed from: b */
    public static String m118521b(String str, String str2) {
        try {
            return new String(m118524d(ByteUtils.fromHexString(str), ByteUtils.fromHexString(str2)), "UTF-8");
        } catch (Throwable th2) {
            th2.printStackTrace();
            return "";
        }
    }

    /* renamed from: c */
    public static String m118523c(byte[] bArr, byte[] bArr2) {
        try {
            return new String(m118524d(bArr, bArr2), "UTF-8");
        } catch (Throwable th2) {
            th2.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    public static byte[] m118518a(int i11) throws Exception {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("SM4", (Provider) new BouncyCastleProvider());
        keyGenerator.init(i11, new SecureRandom());
        return keyGenerator.generateKey().getEncoded();
    }

    /* renamed from: a */
    private static Cipher m118516a(String str, int i11, byte[] bArr) throws Exception {
        Cipher cipher = Cipher.getInstance(str, (Provider) new BouncyCastleProvider());
        cipher.init(i11, new SecretKeySpec(bArr, "SM4"));
        return cipher;
    }

    /* renamed from: a */
    public static byte[] m118519a(byte[] bArr, byte[] bArr2) {
        try {
            return m118522b(bArr, bArr2);
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static String m118515a(String str, String str2) {
        try {
            return ByteUtils.toHexString(m118522b(ByteUtils.fromHexString(str), str2.getBytes("UTF-8")));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m118517a(String str, String str2, String str3) throws Exception {
        return Arrays.equals(m118524d(ByteUtils.fromHexString(str), ByteUtils.fromHexString(str2)), str3.getBytes("UTF-8"));
    }
}
