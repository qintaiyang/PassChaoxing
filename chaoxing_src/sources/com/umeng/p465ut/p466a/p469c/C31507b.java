package com.umeng.p465ut.p466a.p469c;

import com.alibaba.fastjson2.InterfaceC3877j;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.ut.a.c.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31507b {

    /* renamed from: a */
    private static final char[] f120937a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a */
    private static String m127252a(String str, String str2) {
        try {
            byte[] bArrM127254a = m127254a(str.getBytes(), str2.getBytes());
            return bArrM127254a != null ? toHexString(bArrM127254a) : "0000000000000000";
        } catch (Exception e11) {
            C31510e.m127265a("", e11);
            return "0000000000000000";
        }
    }

    /* renamed from: c */
    public static String m127256c(String str) {
        return m127252a(m127255c(), str);
    }

    /* renamed from: c */
    private static String m127255c() {
        byte[] bytes = "QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn".getBytes();
        for (byte b11 = 0; b11 < 32; b11 = (byte) (b11 + 1)) {
            try {
                bytes[b11] = (byte) (bytes[b11] + b11);
            } catch (Exception unused) {
                return null;
            }
        }
        return toHexString(bytes);
    }

    private static String toHexString(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (int i11 = 0; i11 < bArr.length; i11++) {
            char[] cArr = f120937a;
            sb2.append(cArr[(bArr[i11] & InterfaceC3877j.a.f7822b0) >>> 4]);
            sb2.append(cArr[bArr[i11] & 15]);
        }
        return sb2.toString();
    }

    /* renamed from: a */
    private static byte[] m127253a(byte[] bArr) throws NoSuchAlgorithmException {
        if (bArr == null) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (Exception e11) {
            C31510e.m127264a("", e11, new Object[0]);
            return null;
        }
    }

    /* renamed from: a */
    private static byte[] m127254a(byte[] bArr, byte[] bArr2) throws NoSuchAlgorithmException {
        byte[] bArr3 = new byte[64];
        byte[] bArr4 = new byte[64];
        for (int i11 = 0; i11 < 64; i11++) {
            bArr3[i11] = 54;
            bArr4[i11] = 92;
        }
        byte[] bArr5 = new byte[64];
        if (bArr.length > 64) {
            bArr = m127253a(bArr);
        }
        for (int i12 = 0; i12 < bArr.length; i12++) {
            bArr5[i12] = bArr[i12];
        }
        if (bArr.length < 64) {
            for (int length = bArr.length; length < 64; length++) {
                bArr5[length] = 0;
            }
        }
        byte[] bArr6 = new byte[64];
        for (int i13 = 0; i13 < 64; i13++) {
            bArr6[i13] = (byte) (bArr5[i13] ^ bArr3[i13]);
        }
        byte[] bArr7 = new byte[bArr2.length + 64];
        for (int i14 = 0; i14 < 64; i14++) {
            bArr7[i14] = bArr6[i14];
        }
        for (int i15 = 0; i15 < bArr2.length; i15++) {
            bArr7[i15 + 64] = bArr2[i15];
        }
        byte[] bArrM127253a = m127253a(bArr7);
        byte[] bArr8 = new byte[64];
        for (int i16 = 0; i16 < 64; i16++) {
            bArr8[i16] = (byte) (bArr5[i16] ^ bArr4[i16]);
        }
        byte[] bArr9 = new byte[bArrM127253a.length + 64];
        for (int i17 = 0; i17 < 64; i17++) {
            bArr9[i17] = bArr8[i17];
        }
        for (int i18 = 0; i18 < bArrM127253a.length; i18++) {
            bArr9[i18 + 64] = bArrM127253a[i18];
        }
        return m127253a(bArr9);
    }
}
