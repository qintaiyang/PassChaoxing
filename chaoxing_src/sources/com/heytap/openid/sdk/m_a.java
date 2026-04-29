package com.heytap.openid.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.ChapterDetailActivity;
import com.chaoxing.mobile.office.utils.C20074a;
import com.huawei.hms.feature.dynamic.p308f.C27341e;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class m_a {
    public static final ThreadPoolExecutor m_a = new ThreadPoolExecutor(0, 3, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(2048), new ThreadPoolExecutor.DiscardPolicy());
    public static String m_b = "phone";

    public static int m_a(int i11) {
        return (i11 > m_e.m_a || i11 <= 0) ? 10001 : 10000;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009c A[Catch: all -> 0x0072, TryCatch #2 {all -> 0x0072, blocks: (B:24:0x004a, B:25:0x005b, B:27:0x005e, B:29:0x006e, B:32:0x0074, B:33:0x007e, B:35:0x0085, B:46:0x00b7, B:48:0x00bd, B:45:0x009c, B:39:0x008e), top: B:69:0x004a }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bd A[Catch: all -> 0x0072, TRY_LEAVE, TryCatch #2 {all -> 0x0072, blocks: (B:24:0x004a, B:25:0x005b, B:27:0x005e, B:29:0x006e, B:32:0x0074, B:33:0x007e, B:35:0x0085, B:46:0x00b7, B:48:0x00bd, B:45:0x009c, B:39:0x008e), top: B:69:0x004a }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00c0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m_a(Context context, String str) throws PackageManager.NameNotFoundException, IOException, CertificateException {
        Signature[] signatureArr;
        String str2;
        MessageDigest messageDigest;
        String str3;
        ArrayList arrayList = new ArrayList();
        if (str == null || context == null || str.length() == 0) {
            signatureArr = null;
        } else {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 64);
                if (packageInfo != null) {
                    signatureArr = packageInfo.signatures;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            } catch (Exception e11) {
                m_h.m_a("1059", e11);
            }
        }
        if (signatureArr == null) {
            return "";
        }
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance(C27341e.f103031b);
            for (Signature signature : signatureArr) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(signature.toByteArray());
                try {
                    byte[] encoded = ((X509Certificate) certificateFactory.generateCertificate(byteArrayInputStream)).getEncoded();
                    StringBuffer stringBuffer = new StringBuffer(encoded.length);
                    for (byte b11 : encoded) {
                        String hexString = Integer.toHexString(((char) b11) & 255);
                        if (hexString.length() < 2) {
                            stringBuffer.append(0);
                        }
                        stringBuffer.append(hexString.toUpperCase());
                    }
                    String string = stringBuffer.toString();
                    try {
                        messageDigest = MessageDigest.getInstance("MD5");
                    } catch (NoSuchAlgorithmException e12) {
                        e = e12;
                        str2 = "1060";
                        m_h.m_a(str2, e);
                        messageDigest = null;
                        if (messageDigest == null) {
                        }
                        if (!arrayList.contains(str3)) {
                        }
                        byteArrayInputStream.close();
                    } catch (Exception e13) {
                        e = e13;
                        str2 = "1061";
                        m_h.m_a(str2, e);
                        messageDigest = null;
                        if (messageDigest == null) {
                        }
                        if (!arrayList.contains(str3)) {
                        }
                        byteArrayInputStream.close();
                    }
                    if (messageDigest == null) {
                        str3 = "";
                    } else {
                        messageDigest.update(string.getBytes());
                        str3 = String.format("%032x", new BigInteger(1, messageDigest.digest()));
                    }
                    if (!arrayList.contains(str3)) {
                        arrayList.add(str3);
                    }
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    byteArrayInputStream.close();
                    throw th2;
                }
            }
            if (arrayList.isEmpty()) {
                return "";
            }
            Collections.sort(arrayList);
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            StringBuilder sb2 = new StringBuilder();
            for (String str4 : strArr) {
                sb2.append(str4);
                sb2.append(",");
            }
            String strSubstring = sb2.toString().substring(0, sb2.toString().length() - 1);
            return TextUtils.isEmpty(strSubstring) ? "" : strSubstring.length() > 32 ? strSubstring.substring(0, 32) : strSubstring;
        } catch (IOException | CertificateException | Exception unused2) {
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0073 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m_a(Context context, String str, String str2) throws NoSuchAlgorithmException {
        String str3;
        Signature[] signatureArr;
        String str4;
        try {
            signatureArr = context.getPackageManager().getPackageInfo(str, 64).signatures;
        } catch (PackageManager.NameNotFoundException e11) {
            e = e11;
            str3 = "1011";
            m_h.m_a(str3, e);
            signatureArr = null;
            if (signatureArr != null) {
            }
        } catch (Exception e12) {
            e = e12;
            str3 = "1082";
            m_h.m_a(str3, e);
            signatureArr = null;
            if (signatureArr != null) {
            }
        }
        if (signatureArr != null) {
            for (Signature signature : signatureArr) {
                if ("SHA1".equals(str2)) {
                    byte[] byteArray = signature.toByteArray();
                    try {
                        MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
                        if (messageDigest == null) {
                            return null;
                        }
                        byte[] bArrDigest = messageDigest.digest(byteArray);
                        StringBuilder sb2 = new StringBuilder();
                        for (byte b11 : bArrDigest) {
                            sb2.append(Integer.toHexString((b11 & 255) | 256).substring(1, 3));
                        }
                        return sb2.toString();
                    } catch (NoSuchAlgorithmException e13) {
                        e = e13;
                        str4 = "1012";
                        m_h.m_a(str4, e);
                        return null;
                    } catch (Exception e14) {
                        e = e14;
                        str4 = "1083";
                        m_h.m_a(str4, e);
                        return null;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static long m_b(String str) {
        str.getClass();
        switch (str) {
            case "APID":
            case "GUID":
                return 259200000L;
            case "AUID":
                return C20074a.f73703d;
            case "DUID":
                return 86400000L;
            case "OUID":
            case "OUID_STATUS":
                return 7200000L;
            default:
                return 0L;
        }
    }

    public static String m_a(String str) {
        try {
            String str2 = new String(Base64.decode(str, 0));
            m_h.m_a("4025: " + str2);
            return str2;
        } catch (Exception e11) {
            m_h.m_a("4025: " + e11.toString());
            return null;
        }
    }

    public static void m_a(Context context) {
        String str;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager.hasSystemFeature("android.hardware.type.watch")) {
            str = ChapterDetailActivity.f21981R;
        } else if (!packageManager.hasSystemFeature("android.software.leanback")) {
            return;
        } else {
            str = "tv";
        }
        m_b = str;
    }

    public static void m_a(Context context, Map<String, m_f> map) {
        String str;
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("cache", 0);
            m_a(sharedPreferences, map, "GUID", "GUID_TIME", "GUID_IV");
            m_a(sharedPreferences, map, "APID", "APID_TIME", "APID_IV");
            m_a(sharedPreferences, map, "DUID", "DUID_TIME");
            m_a(sharedPreferences, map, "AUID", "AUID_TIME");
        } catch (IllegalStateException e11) {
            e = e11;
            str = "1020";
            m_h.m_a(str, e);
        } catch (Exception e12) {
            e = e12;
            str = "1064";
            m_h.m_a(str, e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m_a(SharedPreferences.Editor editor, m_f m_fVar, String str, String str2, String str3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        Pair pair;
        Cipher cipher;
        SecretKey secretKeyM_b;
        String strM_a = m_a("U3RkSWRBcHBLZXk=");
        byte[] bytes = m_fVar.m_a.getBytes();
        try {
            cipher = Cipher.getInstance("AES/GCM/NoPadding");
            secretKeyM_b = m_g.m_b(strM_a);
        } catch (Exception e11) {
            m_h.m_a("1018", e11);
        } catch (InstantiationError unused) {
            Log.e("IDHelper", "1092");
        }
        if (secretKeyM_b == null) {
            pair = null;
            if (pair == null) {
                editor.putString(str, (String) pair.first);
                editor.putLong(str2, m_fVar.m_b);
                editor.putString(str3, (String) pair.second);
                return;
            }
            return;
        }
        cipher.init(1, secretKeyM_b);
        pair = new Pair(Base64.encodeToString(cipher.doFinal(bytes), 2), Base64.encodeToString(cipher.getIV(), 2));
        if (pair == null) {
        }
    }

    public static void m_a(SharedPreferences sharedPreferences, Map<String, m_f> map, String str, String str2) {
        if (map.containsKey(str)) {
            return;
        }
        String string = sharedPreferences.getString(str, null);
        long j11 = sharedPreferences.getLong(str2, 0L);
        if (string == null || j11 == 0) {
            return;
        }
        map.put(str, new m_f(string, j11));
    }

    public static void m_a(SharedPreferences sharedPreferences, Map<String, m_f> map, String str, String str2, String str3) {
        String str4;
        if (map.containsKey(str)) {
            return;
        }
        String string = sharedPreferences.getString(str, null);
        long j11 = sharedPreferences.getLong(str2, 0L);
        String string2 = sharedPreferences.getString(str3, null);
        if (string == null || j11 == 0 || string2 == null) {
            return;
        }
        try {
            byte[] bArrM_a = m_g.m_a(m_a("U3RkSWRBcHBLZXk="), string, string2);
            if (bArrM_a != null) {
                map.put(str, new m_f(new String(bArrM_a, "ISO-8859-1"), j11));
            }
        } catch (UnsupportedEncodingException e11) {
            e = e11;
            str4 = "1065";
            m_h.m_a(str4, e);
        } catch (Exception e12) {
            e = e12;
            str4 = "1066";
            m_h.m_a(str4, e);
        }
    }
}
