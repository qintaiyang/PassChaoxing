package com.networkbench.agent.impl.p412j;

import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.j.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29469c {

    /* renamed from: a */
    private static final String f111260a = "AES";

    /* renamed from: b */
    private static final String f111261b = "AES/CBC/PKCS5Padding";

    /* renamed from: c */
    private static String f111262c;

    /* renamed from: d */
    private static byte[] f111263d;

    /* renamed from: e */
    private static InterfaceC29242e f111264e = C29705p.f112214B;

    /* renamed from: a */
    public static byte[] m118628a(byte[] bArr) throws Exception {
        if (bArr == null || bArr.length == 0 || f111263d == null) {
            return new byte[0];
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(f111263d, "AES");
        IvParameterSpec ivParameterSpec = new IvParameterSpec(f111262c.getBytes());
        Cipher cipher = Cipher.getInstance(f111261b);
        cipher.init(1, secretKeySpec, ivParameterSpec);
        return cipher.doFinal(bArr);
    }

    /* renamed from: b */
    public static byte[] m118630b(byte[] bArr) throws Exception {
        if (bArr == null || bArr.length == 0) {
            return new byte[0];
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(f111263d, "AES");
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(f111262c.getBytes());
            Cipher cipher = Cipher.getInstance(f111261b);
            cipher.init(2, secretKeySpec, ivParameterSpec);
            return cipher.doFinal(bArr);
        } catch (Throwable th2) {
            throw new RuntimeException("failed to decrypt ", th2);
        }
    }

    /* renamed from: c */
    public static byte[] m118631c(byte[] bArr) throws IOException {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
        } catch (IOException e11) {
            e11.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: d */
    public static byte[] m118632d(byte[] bArr) throws IOException {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
            byte[] bArr2 = new byte[256];
            while (true) {
                int i11 = gZIPInputStream.read(bArr2);
                if (i11 < 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr2, 0, i11);
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: a */
    public static void m118627a(String str) {
        if (str != null) {
            f111262c = str;
        }
    }

    /* renamed from: a */
    public static String m118626a() {
        return f111262c;
    }

    /* renamed from: b */
    public static void m118629b(String str) {
        if (str != null) {
            f111263d = C29682ag.m119643d(str);
        }
    }
}
