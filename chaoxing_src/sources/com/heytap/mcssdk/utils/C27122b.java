package com.heytap.mcssdk.utils;

import android.text.TextUtils;
import com.chaoxing.mobile.chat.util.C10021j;
import com.heytap.mcssdk.p296a.C27100a;
import com.heytap.msp.push.encrypt.AESEncrypt;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import mt.C37811a;

/* renamed from: com.heytap.mcssdk.utils.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27122b {

    /* renamed from: a */
    public static String f102155a = null;

    /* renamed from: b */
    public static final String f102156b = "Y29tLm5lYXJtZS5tY3M=";

    /* renamed from: c */
    public static String f102157c = "";

    /* renamed from: a */
    private static String m109165a() {
        if (TextUtils.isEmpty(f102157c)) {
            f102157c = new String(C27100a.m109069b(f102156b));
        }
        byte[] bArrM109167a = m109167a(m109166a(f102157c));
        return bArrM109167a != null ? new String(bArrM109167a, Charset.forName("UTF-8")) : "";
    }

    /* renamed from: a */
    public static byte[] m109166a(String str) {
        if (str == null) {
            return new byte[0];
        }
        try {
            return str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return new byte[0];
        }
    }

    /* renamed from: d */
    public static String m109170d(String str) {
        C27124d.m109179b("sdkDecrypt start data " + str);
        if (TextUtils.isEmpty(f102155a)) {
            f102155a = C27125e.m109202c().m109207b();
        }
        if (C10021j.f33519d.equals(f102155a)) {
            C27124d.m109179b("sdkDecrypt start DES");
            return m109168b(str);
        }
        C27124d.m109179b("sdkDecrypt start AES");
        return m109169c(str);
    }

    /* renamed from: a */
    public static byte[] m109167a(byte[] bArr) {
        int length = bArr.length % 2 == 0 ? bArr.length : bArr.length - 1;
        for (int i11 = 0; i11 < length; i11 += 2) {
            byte b11 = bArr[i11];
            int i12 = i11 + 1;
            bArr[i11] = bArr[i12];
            bArr[i12] = b11;
        }
        return bArr;
    }

    /* renamed from: b */
    public static String m109168b(String str) {
        boolean z11;
        String strDecrypt = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        boolean z12 = false;
        try {
            strDecrypt = AbstractC27123c.m109171a(str, m109165a());
            C27124d.m109179b("sdkDecrypt desDecrypt des data " + strDecrypt);
            z11 = true;
        } catch (Exception e11) {
            C27124d.m109179b("sdkDecrypt DES excepiton " + e11.toString());
            z11 = false;
        }
        if (!TextUtils.isEmpty(strDecrypt)) {
            z12 = z11;
        }
        if (!z12) {
            try {
                strDecrypt = AESEncrypt.decrypt(AESEncrypt.SDK_APP_SECRET, str);
                f102155a = C37811a.f139583c;
                C27125e.m109202c().m109204a(f102155a);
                C27124d.m109179b("sdkDecrypt desDecrypt aes data " + strDecrypt);
                return strDecrypt;
            } catch (Exception e12) {
                C27124d.m109179b("sdkDecrypt AES excepiton " + e12.toString());
                return strDecrypt;
            }
        }
        return strDecrypt;
    }

    /* renamed from: c */
    public static String m109169c(String str) {
        boolean z11;
        String strM109171a = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        boolean z12 = false;
        try {
            strM109171a = AESEncrypt.decrypt(AESEncrypt.SDK_APP_SECRET, str);
            C27124d.m109179b("sdkDecrypt aesDecrypt aes data " + strM109171a);
            z11 = true;
        } catch (Exception e11) {
            C27124d.m109179b("sdkDecrypt AES excepiton " + e11.toString());
            z11 = false;
        }
        if (!TextUtils.isEmpty(strM109171a)) {
            z12 = z11;
        }
        if (!z12) {
            try {
                strM109171a = AbstractC27123c.m109171a(str, m109165a());
                f102155a = C10021j.f33519d;
                C27125e.m109202c().m109204a(f102155a);
                C27124d.m109179b("sdkDecrypt aesDecrypt des data " + strM109171a);
                return strM109171a;
            } catch (Exception e12) {
                C27124d.m109179b("sdkDecrypt DES excepiton " + e12.toString());
                return strM109171a;
            }
        }
        return strM109171a;
    }
}
