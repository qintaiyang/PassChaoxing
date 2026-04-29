package com.baidu.lbsapi.auth;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.chaoxing.mobile.resource.C21097f;
import com.huawei.hms.feature.dynamic.p308f.C27341e;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Locale;

/* renamed from: com.baidu.lbsapi.auth.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4641d {

    /* renamed from: com.baidu.lbsapi.auth.d$a */
    public static class a {
        /* renamed from: a */
        public static String m12721a(byte[] bArr) {
            char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
            StringBuilder sb2 = new StringBuilder(bArr.length * 2);
            for (int i11 = 0; i11 < bArr.length; i11++) {
                sb2.append(cArr[(bArr[i11] & InterfaceC3877j.a.f7822b0) >> 4]);
                sb2.append(cArr[bArr[i11] & 15]);
            }
            return sb2.toString();
        }
    }

    /* renamed from: a */
    public static String m12714a() {
        return Locale.getDefault().getLanguage();
    }

    /* renamed from: b */
    public static String[] m12719b(Context context) {
        String packageName = context.getPackageName();
        String[] strArrM12720b = m12720b(context, packageName);
        if (strArrM12720b == null || strArrM12720b.length <= 0) {
            return null;
        }
        int length = strArrM12720b.length;
        String[] strArr = new String[length];
        for (int i11 = 0; i11 < length; i11++) {
            strArr[i11] = strArrM12720b[i11] + ";" + packageName;
            if (C4639b.f10314a) {
                C4639b.m12708a(C21097f.f77402m + strArr[i11]);
            }
        }
        return strArr;
    }

    /* renamed from: a */
    public static String m12715a(Context context) {
        String packageName = context.getPackageName();
        return m12716a(context, packageName) + ";" + packageName;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b8  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String[] m12720b(Context context, String str) {
        String[] strArr;
        StringBuilder sb2;
        int i11;
        Signature[] apkContentsSigners;
        SigningInfo signingInfo;
        String[] strArr2 = null;
        try {
        } catch (PackageManager.NameNotFoundException e11) {
            e = e11;
            strArr = null;
        } catch (CertificateException e12) {
            e = e12;
            strArr = null;
        }
        if (Build.VERSION.SDK_INT >= 28 && (signingInfo = context.getPackageManager().getPackageInfo(str, 134217728).signingInfo) != null) {
            apkContentsSigners = signingInfo.hasMultipleSigners() ? context.getPackageManager().getPackageInfo(str, 134217728).signingInfo.getApkContentsSigners() : context.getPackageManager().getPackageInfo(str, 134217728).signingInfo.getSigningCertificateHistory();
            if (apkContentsSigners != null) {
                strArr = null;
            }
            if (strArr != null) {
                strArr2 = new String[strArr.length];
                while (i11 < strArr.length) {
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
            for (int i12 = 0; i12 < apkContentsSigners.length; i12++) {
                try {
                    strArr[i12] = m12717a((X509Certificate) CertificateFactory.getInstance(C27341e.f103031b).generateCertificate(new ByteArrayInputStream(apkContentsSigners[i12].toByteArray())));
                } catch (PackageManager.NameNotFoundException e13) {
                    e = e13;
                    sb2 = new StringBuilder();
                    sb2.append("getFingerPrint：");
                    sb2.append(e.toString());
                    C4639b.m12708a(sb2.toString());
                    if (strArr != null) {
                    }
                    return strArr2;
                } catch (CertificateException e14) {
                    e = e14;
                    sb2 = new StringBuilder();
                    sb2.append("getFingerPrint：");
                    sb2.append(e.toString());
                    C4639b.m12708a(sb2.toString());
                    if (strArr != null) {
                    }
                    return strArr2;
                }
            }
        }
        if (strArr != null && strArr.length > 0) {
            strArr2 = new String[strArr.length];
            for (i11 = 0; i11 < strArr.length; i11++) {
                StringBuffer stringBuffer = new StringBuffer();
                for (int i13 = 0; i13 < strArr[i11].length(); i13++) {
                    stringBuffer.append(strArr[i11].charAt(i13));
                    if (i13 > 0 && i13 % 2 == 1 && i13 < strArr[i11].length() - 1) {
                        stringBuffer.append(Constants.COLON_SEPARATOR);
                    }
                }
                strArr2[i11] = stringBuffer.toString();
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
    private static String m12716a(Context context, String str) {
        StringBuilder sb2;
        String strM12717a;
        Signature[] apkContentsSigners;
        SigningInfo signingInfo;
        try {
        } catch (PackageManager.NameNotFoundException e11) {
            e = e11;
            sb2 = new StringBuilder();
            sb2.append("getFingerPrint：");
            sb2.append(e.toString());
            C4639b.m12708a(sb2.toString());
            strM12717a = "";
            StringBuffer stringBuffer = new StringBuffer();
            if (strM12717a != null) {
            }
            return stringBuffer.toString();
        } catch (CertificateException e12) {
            e = e12;
            sb2 = new StringBuilder();
            sb2.append("getFingerPrint：");
            sb2.append(e.toString());
            C4639b.m12708a(sb2.toString());
            strM12717a = "";
            StringBuffer stringBuffer2 = new StringBuffer();
            if (strM12717a != null) {
            }
            return stringBuffer2.toString();
        }
        if (Build.VERSION.SDK_INT >= 28 && (signingInfo = context.getPackageManager().getPackageInfo(str, 134217728).signingInfo) != null) {
            apkContentsSigners = signingInfo.hasMultipleSigners() ? context.getPackageManager().getPackageInfo(str, 134217728).signingInfo.getApkContentsSigners() : context.getPackageManager().getPackageInfo(str, 134217728).signingInfo.getSigningCertificateHistory();
            strM12717a = m12717a((X509Certificate) CertificateFactory.getInstance(C27341e.f103031b).generateCertificate(new ByteArrayInputStream(apkContentsSigners[0].toByteArray())));
            StringBuffer stringBuffer22 = new StringBuffer();
            if (strM12717a != null) {
            }
            return stringBuffer22.toString();
        }
        PackageManager packageManager = context.getPackageManager();
        apkContentsSigners = packageManager.getPackageInfo(str, 64).signatures;
        strM12717a = m12717a((X509Certificate) CertificateFactory.getInstance(C27341e.f103031b).generateCertificate(new ByteArrayInputStream(apkContentsSigners[0].toByteArray())));
        StringBuffer stringBuffer222 = new StringBuffer();
        if (strM12717a != null) {
            for (int i11 = 0; i11 < strM12717a.length(); i11++) {
                stringBuffer222.append(strM12717a.charAt(i11));
                if (i11 > 0 && i11 % 2 == 1 && i11 < strM12717a.length() - 1) {
                    stringBuffer222.append(Constants.COLON_SEPARATOR);
                }
            }
        }
        return stringBuffer222.toString();
    }

    /* renamed from: a */
    public static String m12717a(X509Certificate x509Certificate) {
        try {
            return a.m12721a(m12718a(x509Certificate.getEncoded()));
        } catch (CertificateEncodingException e11) {
            C4639b.m12708a("getFingerprintAs：" + e11.toString());
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m12718a(byte[] bArr) {
        try {
            return MessageDigest.getInstance("SHA1").digest(bArr);
        } catch (NoSuchAlgorithmException e11) {
            C4639b.m12708a("generateSHA1：" + e11.toString());
            return null;
        }
    }
}
