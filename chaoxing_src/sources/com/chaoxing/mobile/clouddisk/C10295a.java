package com.chaoxing.mobile.clouddisk;

import java.io.InputStream;
import java.security.MessageDigest;
import okio.BufferedSource;
import okio.C38239s0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.clouddisk.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10295a {
    /* renamed from: a */
    public static byte[] m39292a(InputStream is2) throws Exception {
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        int iAvailable = is2.available();
        BufferedSource bufferedSourceM157770e = C38239s0.m157770e(C38239s0.m157786u(is2));
        try {
            if (iAvailable > 1048576) {
                messageDigest.update(bufferedSourceM157770e.mo157149a0(524288L));
                bufferedSourceM157770e.skip(iAvailable - 1048576);
                messageDigest.update(bufferedSourceM157770e.mo157149a0(524288L));
            } else {
                messageDigest.update(bufferedSourceM157770e.mo157136B());
            }
            if (bufferedSourceM157770e != null) {
                bufferedSourceM157770e.close();
            }
            messageDigest.update(Long.toHexString(iAvailable).getBytes());
            try {
                is2.close();
            } catch (Exception unused) {
            }
            return messageDigest.digest();
        } catch (Throwable th2) {
            if (bufferedSourceM157770e != null) {
                try {
                    bufferedSourceM157770e.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: b */
    public static String m39293b(InputStream fis) throws Exception {
        byte[] bArrM39292a = m39292a(fis);
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b11 : bArrM39292a) {
            stringBuffer.append(Integer.toString((b11 & 255) + 256, 16).substring(1));
        }
        return stringBuffer.toString();
    }
}
