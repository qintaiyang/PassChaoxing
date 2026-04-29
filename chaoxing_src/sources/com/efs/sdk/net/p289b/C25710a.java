package com.efs.sdk.net.p289b;

import android.util.Base64;
import com.efs.sdk.base.core.util.Log;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.Map;
import java.util.Random;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.net.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25710a {
    /* renamed from: a */
    public static long m105117a(Map<String, Long> map, String str, String str2) {
        if (!map.containsKey(str) || !map.containsKey(str2)) {
            return 0L;
        }
        return map.get(str2).longValue() - map.get(str).longValue();
    }

    /* renamed from: a */
    public static boolean m105120a(int i11) {
        if (i11 == 0) {
            return false;
        }
        return i11 == 100 || new Random().nextInt(100) <= i11;
    }

    /* renamed from: a */
    public static byte[] m105121a(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length == 0 || bArr2 == null || bArr2.length == 0) {
            return null;
        }
        byte[] bArr3 = new byte[bArr.length];
        for (int i11 = 0; i11 < bArr.length; i11++) {
            bArr3[i11] = (byte) ((bArr[i11] ^ bArr2[i11 % bArr2.length]) ^ (i11 & 255));
        }
        return bArr3;
    }

    /* renamed from: a */
    public static String m105119a(byte[] bArr) {
        return new String(Base64.encode(bArr, 11));
    }

    /* renamed from: a */
    public static String m105118a(String str) {
        if (str != null && str.length() > 0) {
            try {
                return String.format(Locale.CHINA, "%032x", new BigInteger(1, MessageDigest.getInstance("MD5").digest(str.getBytes())));
            } catch (NoSuchAlgorithmException e11) {
                Log.m104356e("efs.base", "md5 error", e11);
            }
        }
        return "";
    }
}
