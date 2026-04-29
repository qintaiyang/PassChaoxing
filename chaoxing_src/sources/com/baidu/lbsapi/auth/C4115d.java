package com.baidu.lbsapi.auth;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import com.alibaba.fastjson2.InterfaceC3351j;
import java.io.ByteArrayInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Locale;
import p284n2.C6273f;

/* renamed from: com.baidu.lbsapi.auth.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4115d {

    /* renamed from: com.baidu.lbsapi.auth.d$a */
    public static class a {
        /* renamed from: a */
        public static String m9440a(byte[] bArr) {
            char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
            StringBuilder sb = new StringBuilder(bArr.length * 2);
            for (int i9 = 0; i9 < bArr.length; i9++) {
                sb.append(cArr[(bArr[i9] & InterfaceC3351j.a.f6095b0) >> 4]);
                sb.append(cArr[bArr[i9] & 15]);
            }
            return sb.toString();
        }
    }

    /* renamed from: a */
    public static String m9433a() {
        return Locale.getDefault().getLanguage();
    }

    /* renamed from: b */
    public static String[] m9438b(Context context) {
        String packageName = context.getPackageName();
        String[] strArrM9439b = m9439b(context, packageName);
        if (strArrM9439b == null || strArrM9439b.length <= 0) {
            return null;
        }
        int length = strArrM9439b.length;
        String[] strArr = new String[length];
        for (int i9 = 0; i9 < length; i9++) {
            strArr[i9] = strArrM9439b[i9] + C6273f.f19308b + packageName;
            if (C4113b.f8587a) {
                C4113b.m9427a("mcode" + strArr[i9]);
            }
        }
        return strArr;
    }

    /* renamed from: a */
    public static String m9434a(Context context) {
        String packageName = context.getPackageName();
        return m9435a(context, packageName) + C6273f.f19308b + packageName;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b8  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String[] m9439b(Context context, String str) {
        String[] strArr;
        StringBuilder sb;
        int i9;
        Signature[] apkContentsSigners;
        SigningInfo signingInfo;
        String[] strArr2 = null;
        try {
        } catch (PackageManager.NameNotFoundException e10) {
            e = e10;
            strArr = null;
        } catch (CertificateException e11) {
            e = e11;
            strArr = null;
        }
        if (Build.VERSION.SDK_INT >= 28 && (signingInfo = context.getPackageManager().getPackageInfo(str, 134217728).signingInfo) != null) {
            apkContentsSigners = signingInfo.hasMultipleSigners() ? context.getPackageManager().getPackageInfo(str, 134217728).signingInfo.getApkContentsSigners() : context.getPackageManager().getPackageInfo(str, 134217728).signingInfo.getSigningCertificateHistory();
            if (apkContentsSigners != null) {
                strArr = null;
            }
            if (strArr != null) {
                strArr2 = new String[strArr.length];
                while (i9 < strArr.length) {
                }
            }
            return strArr2;
        }
        PackageManager packageManager = context.getPackageManager();
        apkContentsSigners = packageManager.getPackageInfo(str, 64).signatures;
        if (apkContentsSigners != null || apkContentsSigners.length <= 0) {
            strArr = null;
        } else {
            strArr = new String[apkContentsSigners.length];
            for (int i10 = 0; i10 < apkContentsSigners.length; i10++) {
                try {
                    strArr[i10] = m9436a((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(apkContentsSigners[i10].toByteArray())));
                } catch (PackageManager.NameNotFoundException e12) {
                    e = e12;
                    sb = new StringBuilder();
                    sb.append("getFingerPrint：");
                    sb.append(e.toString());
                    C4113b.m9427a(sb.toString());
                    if (strArr != null) {
                    }
                    return strArr2;
                } catch (CertificateException e13) {
                    e = e13;
                    sb = new StringBuilder();
                    sb.append("getFingerPrint：");
                    sb.append(e.toString());
                    C4113b.m9427a(sb.toString());
                    if (strArr != null) {
                    }
                    return strArr2;
                }
            }
        }
        if (strArr != null && strArr.length > 0) {
            strArr2 = new String[strArr.length];
            for (i9 = 0; i9 < strArr.length; i9++) {
                StringBuffer stringBuffer = new StringBuffer();
                for (int i11 = 0; i11 < strArr[i9].length(); i11++) {
                    stringBuffer.append(strArr[i9].charAt(i11));
                    if (i11 > 0 && i11 % 2 == 1 && i11 < strArr[i9].length() - 1) {
                        stringBuffer.append(":");
                    }
                }
                strArr2[i9] = stringBuffer.toString();
            }
        }
        return strArr2;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x009c A[LOOP:0: B:26:0x009c->B:35:0x00bd, LOOP_START, PHI: r1
  0x009c: PHI (r1v1 int) = (r1v0 int), (r1v2 int) binds: [B:25:0x009a, B:35:0x00bd] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String m9435a(Context context, String str) {
        StringBuilder sb;
        String strM9436a;
        Signature[] apkContentsSigners;
        SigningInfo signingInfo;
        try {
        } catch (PackageManager.NameNotFoundException e10) {
            e = e10;
            sb = new StringBuilder();
            sb.append("getFingerPrint：");
            sb.append(e.toString());
            C4113b.m9427a(sb.toString());
            strM9436a = "";
            StringBuffer stringBuffer = new StringBuffer();
            if (strM9436a != null) {
            }
            return stringBuffer.toString();
        } catch (CertificateException e11) {
            e = e11;
            sb = new StringBuilder();
            sb.append("getFingerPrint：");
            sb.append(e.toString());
            C4113b.m9427a(sb.toString());
            strM9436a = "";
            StringBuffer stringBuffer2 = new StringBuffer();
            if (strM9436a != null) {
            }
            return stringBuffer2.toString();
        }
        if (Build.VERSION.SDK_INT >= 28 && (signingInfo = context.getPackageManager().getPackageInfo(str, 134217728).signingInfo) != null) {
            apkContentsSigners = signingInfo.hasMultipleSigners() ? context.getPackageManager().getPackageInfo(str, 134217728).signingInfo.getApkContentsSigners() : context.getPackageManager().getPackageInfo(str, 134217728).signingInfo.getSigningCertificateHistory();
            strM9436a = m9436a((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(apkContentsSigners[0].toByteArray())));
            StringBuffer stringBuffer22 = new StringBuffer();
            if (strM9436a != null) {
            }
            return stringBuffer22.toString();
        }
        PackageManager packageManager = context.getPackageManager();
        apkContentsSigners = packageManager.getPackageInfo(str, 64).signatures;
        strM9436a = m9436a((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(apkContentsSigners[0].toByteArray())));
        StringBuffer stringBuffer222 = new StringBuffer();
        if (strM9436a != null) {
            for (int i9 = 0; i9 < strM9436a.length(); i9++) {
                stringBuffer222.append(strM9436a.charAt(i9));
                if (i9 > 0 && i9 % 2 == 1 && i9 < strM9436a.length() - 1) {
                    stringBuffer222.append(":");
                }
            }
        }
        return stringBuffer222.toString();
    }

    /* renamed from: a */
    public static String m9436a(X509Certificate x509Certificate) {
        try {
            return a.m9440a(m9437a(x509Certificate.getEncoded()));
        } catch (CertificateEncodingException e10) {
            C4113b.m9427a("getFingerprintAs：" + e10.toString());
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m9437a(byte[] bArr) {
        try {
            return MessageDigest.getInstance("SHA1").digest(bArr);
        } catch (NoSuchAlgorithmException e10) {
            C4113b.m9427a("generateSHA1：" + e10.toString());
            return null;
        }
    }
}
