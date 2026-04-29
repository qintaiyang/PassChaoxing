package com.baidu.mapsdkplatform.comapi.util;

import android.content.Context;
import android.content.pm.Signature;
import android.os.Build;
import com.alibaba.fastjson2.InterfaceC3351j;
import java.io.ByteArrayInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import p284n2.C6273f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.util.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4490a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.util.a$a */
    public static class a {
        /* renamed from: a */
        public static String m11889a(byte[] bArr) {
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
    public static String m11885a(Context context) {
        String packageName = context.getPackageName();
        return m11886a(context, packageName) + C6273f.f19308b + packageName;
    }

    /* renamed from: a */
    private static String m11886a(Context context, String str) {
        String strM11887a;
        Signature[] apkContentsSigners;
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                apkContentsSigners = context.getPackageManager().getPackageInfo(str, 134217728).signingInfo.hasMultipleSigners() ? context.getPackageManager().getPackageInfo(str, 134217728).signingInfo.getApkContentsSigners() : context.getPackageManager().getPackageInfo(str, 134217728).signingInfo.getSigningCertificateHistory();
            } else {
                apkContentsSigners = context.getPackageManager().getPackageInfo(str, 64).signatures;
            }
            strM11887a = m11887a((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(apkContentsSigners[0].toByteArray())));
        } catch (Exception e10) {
            e10.printStackTrace();
            strM11887a = "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i9 = 0; i9 < strM11887a.length(); i9++) {
            stringBuffer.append(strM11887a.charAt(i9));
            if (i9 > 0 && i9 % 2 == 1 && i9 < strM11887a.length() - 1) {
                stringBuffer.append(":");
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static String m11887a(X509Certificate x509Certificate) {
        try {
            return a.m11889a(m11888a(x509Certificate.getEncoded()));
        } catch (CertificateEncodingException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m11888a(byte[] bArr) {
        try {
            return MessageDigest.getInstance("SHA1").digest(bArr);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }
}
