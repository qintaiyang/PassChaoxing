package com.baidu.mapsdkplatform.comapi.util;

import android.content.Context;
import android.content.pm.Signature;
import android.os.Build;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.huawei.hms.feature.dynamic.p308f.C27341e;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.util.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5016a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.util.a$a */
    public static class a {
        /* renamed from: a */
        public static String m15170a(byte[] bArr) {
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
    public static String m15166a(Context context) {
        String packageName = context.getPackageName();
        return m15167a(context, packageName) + ";" + packageName;
    }

    /* renamed from: a */
    private static String m15167a(Context context, String str) {
        String strM15168a;
        Signature[] apkContentsSigners;
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                apkContentsSigners = context.getPackageManager().getPackageInfo(str, 134217728).signingInfo.hasMultipleSigners() ? context.getPackageManager().getPackageInfo(str, 134217728).signingInfo.getApkContentsSigners() : context.getPackageManager().getPackageInfo(str, 134217728).signingInfo.getSigningCertificateHistory();
            } else {
                apkContentsSigners = context.getPackageManager().getPackageInfo(str, 64).signatures;
            }
            strM15168a = m15168a((X509Certificate) CertificateFactory.getInstance(C27341e.f103031b).generateCertificate(new ByteArrayInputStream(apkContentsSigners[0].toByteArray())));
        } catch (Exception e11) {
            e11.printStackTrace();
            strM15168a = "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 < strM15168a.length(); i11++) {
            stringBuffer.append(strM15168a.charAt(i11));
            if (i11 > 0 && i11 % 2 == 1 && i11 < strM15168a.length() - 1) {
                stringBuffer.append(Constants.COLON_SEPARATOR);
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static String m15168a(X509Certificate x509Certificate) {
        try {
            return a.m15170a(m15169a(x509Certificate.getEncoded()));
        } catch (CertificateEncodingException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m15169a(byte[] bArr) {
        try {
            return MessageDigest.getInstance("SHA1").digest(bArr);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }
}
