package com.huawei.hms.framework.network.grs.p314h;

import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.framework.network.grs.h.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27391b {

    /* renamed from: a */
    private static final String f103158a = "b";

    /* renamed from: b */
    private static final Pattern f103159b = Pattern.compile("[0-9]*[a-z|A-Z]*[一-龥]*");

    /* renamed from: a */
    public static String m110065a(String str) {
        return m110066a(str, "SHA-256");
    }

    /* renamed from: a */
    private static String m110066a(String str, String str2) throws UnsupportedEncodingException {
        String str3;
        String str4;
        try {
            try {
                return m110067a(MessageDigest.getInstance(str2).digest(str.getBytes("UTF-8")));
            } catch (NoSuchAlgorithmException unused) {
                str3 = f103158a;
                str4 = "encrypt NoSuchAlgorithmException";
                Logger.m109882w(str3, str4);
                return null;
            }
        } catch (UnsupportedEncodingException unused2) {
            str3 = f103158a;
            str4 = "encrypt UnsupportedEncodingException";
        }
    }

    /* renamed from: a */
    private static String m110067a(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b11 : bArr) {
            String hexString = Integer.toHexString(b11 & 255);
            if (hexString.length() == 1) {
                sb2.append("0");
            }
            sb2.append(hexString);
        }
        return sb2.toString();
    }

    /* renamed from: b */
    public static String m110068b(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int i11 = 1;
        if (str.length() == 1) {
            return "*";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i12 = 0; i12 < str.length(); i12++) {
            String str2 = str.charAt(i12) + "";
            if (f103159b.matcher(str2).matches()) {
                if (i11 % 2 == 0) {
                    str2 = "*";
                }
                i11++;
            }
            stringBuffer.append(str2);
        }
        return stringBuffer.toString();
    }
}
