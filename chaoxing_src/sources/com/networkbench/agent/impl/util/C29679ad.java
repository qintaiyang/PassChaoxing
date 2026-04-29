package com.networkbench.agent.impl.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p929rq.C39598f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.ad */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29679ad {

    /* renamed from: a */
    private static final String[] f112129a = {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "a", "b", "c", "d", "e", C39598f.f143720f};

    /* renamed from: a */
    public static String m119541a(String str) {
        if (str != null) {
            return m119542a(str, "SHA-1");
        }
        throw new IllegalArgumentException("UT SHA256 str is null");
    }

    /* renamed from: b */
    public static String m119544b(String str) {
        if (str != null) {
            return m119542a(str, "SHA-256");
        }
        throw new IllegalArgumentException("UT SHA256 str is null");
    }

    /* renamed from: c */
    public static String m119546c(String str) {
        if (str != null) {
            return m119542a(str, "SHA-512");
        }
        throw new IllegalArgumentException("UT SHA256 str is null");
    }

    /* renamed from: d */
    public static String m119547d(String str) {
        try {
            return m119545b(MessageDigest.getInstance("md5").digest(str.getBytes())).toUpperCase();
        } catch (NoSuchAlgorithmException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    private static String m119542a(String str, String str2) throws NoSuchAlgorithmException {
        if (str == null || str.length() <= 0) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str2);
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b11 : bArrDigest) {
                String hexString = Integer.toHexString(b11 & 255);
                if (hexString.length() == 1) {
                    stringBuffer.append('0');
                }
                stringBuffer.append(hexString);
            }
            return stringBuffer.toString();
        } catch (NoSuchAlgorithmException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    private static String m119545b(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b11 : bArr) {
            stringBuffer.append(m119540a(b11));
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static String m119543a(byte[] bArr) {
        try {
            return m119545b(MessageDigest.getInstance("md5").digest(bArr));
        } catch (NoSuchAlgorithmException e11) {
            e11.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    public static String m119540a(byte b11) {
        int i11 = b11;
        if (b11 < 0) {
            i11 = b11 + 256;
        }
        StringBuilder sb2 = new StringBuilder();
        String[] strArr = f112129a;
        sb2.append(strArr[i11 / 16]);
        sb2.append(strArr[i11 % 16]);
        return sb2.toString();
    }
}
