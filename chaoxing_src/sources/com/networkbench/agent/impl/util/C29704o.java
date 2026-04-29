package com.networkbench.agent.impl.util;

import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29704o {

    /* renamed from: a */
    private static final String f112209a = "AES";

    /* renamed from: b */
    private static final String f112210b = "AES/CBC/PKCS5Padding";

    /* renamed from: c */
    private static String f112211c;

    /* renamed from: d */
    private static byte[] f112212d;

    /* renamed from: e */
    private static byte[] f112213e;

    /* renamed from: a */
    public static void m119812a(String str) {
        if (str == null) {
            return;
        }
        f112211c = str;
        try {
            f112212d = str.getBytes();
        } catch (Throwable th2) {
            C29705p.f112214B.mo117455a("setAccessKey error", th2);
        }
    }

    /* renamed from: b */
    public static void m119814b(String str) {
        try {
            f112213e = C29682ag.m119650e(str);
        } catch (Throwable th2) {
            C29705p.f112214B.mo117455a("setSecretKey error", th2);
        }
    }

    /* renamed from: b */
    public static byte[] m119815b() {
        return f112213e;
    }

    /* renamed from: a */
    public static String m119811a() {
        return f112211c;
    }

    /* renamed from: a */
    public static byte[] m119813a(byte[] bArr) throws Exception {
        if (bArr == null) {
            return null;
        }
        if (f112213e != null && f112212d != null) {
            SecretKeySpec secretKeySpec = new SecretKeySpec(f112213e, "AES");
            new SecureRandom().nextBytes(bArr);
            IvParameterSpec ivParameterSpec = new IvParameterSpec(f112212d);
            Cipher cipher = Cipher.getInstance(f112210b);
            cipher.init(1, secretKeySpec, ivParameterSpec);
            return cipher.doFinal(bArr);
        }
        throw new IllegalArgumentException("key is required.");
    }
}
