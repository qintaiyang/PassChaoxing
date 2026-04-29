package com.baidu.mshield.p122b.p128f;

import android.text.TextUtils;
import cn.bingoogolapple.swipebacklayout.C2706d;
import com.baidu.geofence.GeoFence;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.b.f.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4522e {

    /* renamed from: a */
    public static final String[] f12567a = {"0", "1", "2", "3", GeoFence.BUNDLE_KEY_LOCERRORCODE, GeoFence.BUNDLE_KEY_FENCE, AiChannelData.channel_writing, "7", "8", AiChannelData.channel_translation, "a", "b", "c", C2706d.f2295l, "e", "f"};

    /* renamed from: a */
    public static String m12057a(byte b2) {
        int i9 = b2;
        if (b2 < 0) {
            i9 = b2 + 256;
        }
        StringBuilder sb = new StringBuilder();
        String[] strArr = f12567a;
        sb.append(strArr[i9 / 16]);
        sb.append(strArr[i9 % 16]);
        return sb.toString();
    }

    /* renamed from: c */
    public static String m12062c(byte[] bArr) {
        if (bArr != null && bArr.length > 0) {
            try {
                return m12060a(MessageDigest.getInstance("MD5").digest(bArr));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: b */
    public static String m12061b(byte[] bArr) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        char[] cArr2 = new char[bArr.length * 2];
        for (int i9 = 0; i9 < bArr.length; i9++) {
            byte b2 = bArr[i9];
            int i10 = i9 * 2;
            cArr2[i10] = cArr[(b2 >>> 4) & 15];
            cArr2[i10 + 1] = cArr[b2 & 15];
        }
        return new String(cArr2);
    }

    /* renamed from: a */
    public static String m12060a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b2 : bArr) {
            try {
                stringBuffer.append(m12057a(b2));
            } catch (Throwable th) {
                C4510a.m12009a(th);
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static String m12059a(String str) {
        String str2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String str3 = new String(str);
            try {
                return m12060a(MessageDigest.getInstance("MD5").digest(str3.getBytes()));
            } catch (Throwable th) {
                th = th;
                str2 = str3;
                th.printStackTrace();
                return str2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: a */
    public static String m12058a(File file) throws IOException {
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
                    int i9 = fileInputStream.read(bArr);
                    if (i9 != -1) {
                        messageDigest.update(bArr, 0, i9);
                    } else {
                        String strM12061b = m12061b(messageDigest.digest());
                        try {
                            fileInputStream.close();
                            return strM12061b;
                        } catch (IOException e10) {
                            e10.printStackTrace();
                            return strM12061b;
                        }
                    }
                }
            } catch (Throwable th) {
                th = th;
                try {
                    th.printStackTrace();
                    return null;
                } finally {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e11) {
                            e11.printStackTrace();
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
    }
}
