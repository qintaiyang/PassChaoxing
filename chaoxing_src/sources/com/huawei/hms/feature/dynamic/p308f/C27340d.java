package com.huawei.hms.feature.dynamic.p308f;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.common.util.Logger;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;
import java.util.List;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.feature.dynamic.f.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27340d {

    /* renamed from: a */
    public static final String f103027a = "SignVerifier";

    /* renamed from: b */
    public static final String f103028b = "com.huawei.hms.fingerprint_signature";

    /* renamed from: c */
    public static final String f103029c = "com.huawei.hms.sign_certchain";

    /* renamed from: a */
    public static String m109846a(PackageInfo packageInfo) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr == null || signatureArr.length == 0) {
            Logger.m109752e(f103027a, "Failed to get application signature certificate fingerprint.");
            return null;
        }
        byte[] byteArray = signatureArr[0].toByteArray();
        if (byteArray == null || byteArray.length == 0) {
            return null;
        }
        return C27338b.m109841b(m109850a(byteArray), true);
    }

    /* renamed from: b */
    public static boolean m109851b(Context context, String str) {
        String str2;
        if (context == null || TextUtils.isEmpty(str)) {
            str2 = "The context is null or module path is invalid.";
        } else if (!m109848a(str)) {
            str2 = "The module file is in wrong format.";
        } else {
            if (m109847a(context, str)) {
                return true;
            }
            str2 = "check signature failed.";
        }
        Logger.m109752e(f103027a, str2);
        return false;
    }

    /* renamed from: a */
    public static boolean m109847a(Context context, String str) {
        String string;
        ApplicationInfo applicationInfo;
        StringBuilder sb2;
        String str2;
        PackageInfo packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(str, 192);
        if (packageArchiveInfo == null || (applicationInfo = packageArchiveInfo.applicationInfo) == null) {
            string = "PackageArchiveInfo is null.";
        } else {
            String str3 = packageArchiveInfo.packageName;
            Bundle bundle = applicationInfo.metaData;
            if (bundle == null) {
                sb2 = new StringBuilder();
                sb2.append("Verify package ");
                sb2.append(str3);
                str2 = " failed for metadata is null.";
            } else if (!bundle.containsKey(f103028b)) {
                sb2 = new StringBuilder();
                sb2.append("Verify package ");
                sb2.append(str3);
                str2 = " failed for no signer.";
            } else if (bundle.containsKey(f103029c)) {
                String strM109846a = m109846a(packageArchiveInfo);
                if (TextUtils.isEmpty(strM109846a)) {
                    string = "Get PackageSignature failed: null.";
                } else {
                    if (m109849a(bundle.getString(f103028b), bundle.getString(f103029c), str3 + "&" + strM109846a)) {
                        Logger.m109755i(f103027a, "verify signature with cert chain success.");
                        return true;
                    }
                    string = "Check CertChain failed.";
                }
            } else {
                sb2 = new StringBuilder();
                sb2.append("Verify package ");
                sb2.append(str3);
                str2 = " failed for no cert chain.";
            }
            sb2.append(str2);
            string = sb2.toString();
        }
        Logger.m109752e(f103027a, string);
        return false;
    }

    /* renamed from: a */
    public static boolean m109848a(String str) throws IOException {
        String str2;
        try {
            new ZipFile(str).close();
            return true;
        } catch (ZipException unused) {
            str2 = "Check module file ZipException: not a valid zip.";
            Logger.m109759w(f103027a, str2);
            return false;
        } catch (IOException unused2) {
            str2 = "Check module file IOException";
            Logger.m109759w(f103027a, str2);
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m109849a(String str, String str2, String str3) throws UnsupportedEncodingException {
        String str4;
        byte[] bytes;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            str4 = "Args is invalid.";
        } else {
            List<X509Certificate> listM109862b = C27341e.m109862b(str2);
            if (listM109862b.size() == 0) {
                str4 = "CertChain is empty.";
            } else if (C27341e.m109859a(C27341e.m109853a(), listM109862b)) {
                X509Certificate x509Certificate = listM109862b.get(0);
                if (!C27341e.m109857a(x509Certificate, "Huawei CBG HMS Kit")) {
                    str4 = "CN is invalid";
                } else if (C27341e.m109864b(x509Certificate, "Huawei CBG Cloud Security Signer")) {
                    try {
                        bytes = str3.getBytes("UTF-8");
                    } catch (UnsupportedEncodingException e11) {
                        Logger.m109753e(f103027a, "checkCertChain UnsupportedEncodingException:", e11);
                        bytes = null;
                    }
                    if (C27341e.m109860a(x509Certificate, bytes, AbstractC27337a.m109837a(str))) {
                        return true;
                    }
                    str4 = "signature is invalid: ";
                } else {
                    str4 = "OU is invalid";
                }
            } else {
                str4 = "failed to verify cert chain";
            }
        }
        Logger.m109752e(f103027a, str4);
        return false;
    }

    /* renamed from: a */
    public static byte[] m109850a(byte[] bArr) {
        try {
            return MessageDigest.getInstance("SHA-256").digest(bArr);
        } catch (NoSuchAlgorithmException e11) {
            Logger.m109752e(f103027a, "NoSuchAlgorithmException" + e11.getMessage());
            return new byte[0];
        }
    }
}
