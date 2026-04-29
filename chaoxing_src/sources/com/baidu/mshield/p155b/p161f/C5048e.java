package com.baidu.mshield.p155b.p161f;

import android.text.TextUtils;
import com.baidu.mshield.p155b.p158c.C5036a;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import p929rq.C39598f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.b.f.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5048e {

    /* renamed from: a */
    public static final String[] f14294a = {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "a", "b", "c", "d", "e", C39598f.f143720f};

    /* renamed from: a */
    public static String m15338a(byte b11) {
        int i11 = b11;
        if (b11 < 0) {
            i11 = b11 + 256;
        }
        StringBuilder sb2 = new StringBuilder();
        String[] strArr = f14294a;
        sb2.append(strArr[i11 / 16]);
        sb2.append(strArr[i11 % 16]);
        return sb2.toString();
    }

    /* renamed from: c */
    public static String m15343c(byte[] bArr) {
        if (bArr != null && bArr.length > 0) {
            try {
                return m15341a(MessageDigest.getInstance("MD5").digest(bArr));
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: b */
    public static String m15342b(byte[] bArr) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        char[] cArr2 = new char[bArr.length * 2];
        for (int i11 = 0; i11 < bArr.length; i11++) {
            byte b11 = bArr[i11];
            int i12 = i11 * 2;
            cArr2[i12] = cArr[(b11 >>> 4) & 15];
            cArr2[i12 + 1] = cArr[b11 & 15];
        }
        return new String(cArr2);
    }

    /* renamed from: a */
    public static String m15341a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b11 : bArr) {
            try {
                stringBuffer.append(m15338a(b11));
            } catch (Throwable th2) {
                C5036a.m15290a(th2);
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static String m15340a(String str) {
        String str2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String str3 = new String(str);
            try {
                return m15341a(MessageDigest.getInstance("MD5").digest(str3.getBytes()));
            } catch (Throwable th2) {
                th = th2;
                str2 = str3;
                th.printStackTrace();
                return str2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    public static String m15339a(File file) throws IOException {
        FileInputStream fileInputStream;
        if (file == null || !file.exists()) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i11 = fileInputStream.read(bArr);
                    if (i11 != -1) {
                        messageDigest.update(bArr, 0, i11);
                    } else {
                        String strM15342b = m15342b(messageDigest.digest());
                        try {
                            fileInputStream.close();
                            return strM15342b;
                        } catch (IOException e11) {
                            e11.printStackTrace();
                            return strM15342b;
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    th.printStackTrace();
                    return null;
                } finally {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
    }
}
