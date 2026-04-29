package com.baidu.mapsdkplatform.comapi.util;

import android.text.TextUtils;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import mt.C37811a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class AlgorithmUtil {
    /* renamed from: c */
    private static byte[] m15159c(String str, String str2, byte[] bArr) throws Exception {
        if (str2 == null) {
            return null;
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), C37811a.f139583c);
        Cipher cipher = Cipher.getInstance("AES/CBC/NoPadding");
        cipher.init(1, secretKeySpec, new IvParameterSpec(str.getBytes()));
        int length = bArr.length;
        while (length % 16 != 0) {
            length++;
        }
        byte[] bArr2 = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            if (i11 < bArr.length) {
                bArr2[i11] = bArr[i11];
            } else {
                bArr2[i11] = 0;
            }
        }
        return cipher.doFinal(bArr2);
    }

    private AlgorithmUtil() {
    }

    /* renamed from: a */
    private static byte[] m15157a(String str, String str2, byte[] bArr) throws Exception {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes("ASCII"), C37811a.f139583c);
            Cipher cipher = Cipher.getInstance("AES/CBC/NoPadding");
            cipher.init(2, secretKeySpec, new IvParameterSpec(str.getBytes()));
            return cipher.doFinal(bArr);
        }
        return null;
    }

    /* renamed from: b */
    private static byte[] m15158b(String str, String str2, byte[] bArr) throws Exception {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), C37811a.f139583c);
            Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
            cipher.init(2, secretKeySpec, new IvParameterSpec(str.getBytes()));
            return cipher.doFinal(bArr);
        }
        return null;
    }

    public static byte[] getDecryptInfo(String str, String str2, byte[] bArr) throws Exception {
        return m15158b(str, str2, bArr);
    }

    public static byte[] getUrlNeedInfo(String str, String str2, byte[] bArr) throws Exception {
        return m15157a(str, str2, bArr);
    }

    public static byte[] setUrlNeedInfo(String str, String str2, byte[] bArr) throws Exception {
        return m15159c(str, str2, bArr);
    }
}
