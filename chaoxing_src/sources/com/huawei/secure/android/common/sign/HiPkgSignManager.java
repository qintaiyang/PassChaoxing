package com.huawei.secure.android.common.sign;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.secure.android.common.util.LogsUtil;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class HiPkgSignManager {

    /* renamed from: a */
    private static final String f105290a = "HiPkgSignManager";

    /* renamed from: a */
    private static PackageInfo m112721a(Context context, String str) {
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                return packageManager.getPackageArchiveInfo(str, 64);
            }
            return null;
        } catch (Exception e11) {
            LogsUtil.m112845e(f105290a, "Exception : " + e11.getMessage(), true);
            return null;
        }
    }

    public static List<String> getInstalledAppHashV2V3(Context context, String str) {
        PackageManager packageManager;
        Signature[] signatureArr;
        try {
            packageManager = context.getPackageManager();
        } catch (Throwable unused) {
        }
        if (Build.VERSION.SDK_INT >= 28) {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 134217728);
            if (packageInfo != null && packageInfo.signingInfo != null) {
                return packageInfo.signingInfo.hasMultipleSigners() ? m112723a(packageInfo.signingInfo.getApkContentsSigners()) : m112723a(packageInfo.signingInfo.getSigningCertificateHistory());
            }
            return null;
        }
        PackageInfo packageInfo2 = packageManager.getPackageInfo(str, 64);
        if (packageInfo2 != null && (signatureArr = packageInfo2.signatures) != null && signatureArr.length != 0 && signatureArr[0] != null) {
            return m112723a(signatureArr);
        }
        return null;
    }

    /* renamed from: b */
    private static String m112724b(byte[] bArr) {
        try {
            return m112722a(MessageDigest.getInstance("SHA-256").digest(bArr));
        } catch (NoSuchAlgorithmException e11) {
            LogsUtil.m112840e(f105290a, "NoSuchAlgorithmException" + e11.getMessage());
            return "";
        }
    }

    public static byte[] getInstalledAPPSignature(Context context, String str) {
        PackageInfo packageInfo;
        if (context == null || TextUtils.isEmpty(str)) {
            LogsUtil.m112840e(f105290a, "packageName is null or context is null");
            return new byte[0];
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (packageInfo = packageManager.getPackageInfo(str, 64)) != null) {
                return packageInfo.signatures[0].toByteArray();
            }
        } catch (PackageManager.NameNotFoundException e11) {
            LogsUtil.m112845e(f105290a, "PackageManager.NameNotFoundException : " + e11.getMessage(), true);
        } catch (Exception e12) {
            LogsUtil.m112845e(f105290a, "Exception : " + e12.getMessage(), true);
        }
        return new byte[0];
    }

    public static String getUnInstalledAPPPackageName(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            LogsUtil.m112840e(f105290a, "archiveFilePath is null or context is null");
            return "";
        }
        PackageInfo packageInfoM112721a = m112721a(context, str);
        return packageInfoM112721a != null ? packageInfoM112721a.packageName : "";
    }

    public static byte[] getUnInstalledAPPSignature(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            LogsUtil.m112840e(f105290a, "archiveFilePath is null or context is null");
            return new byte[0];
        }
        PackageInfo packageInfoM112721a = m112721a(context, str);
        if (packageInfoM112721a != null) {
            Signature signature = packageInfoM112721a.signatures[0];
            if (signature != null) {
                return signature.toByteArray();
            }
        } else {
            LogsUtil.m112840e(f105290a, "PackageInfo is null ");
        }
        return new byte[0];
    }

    public static boolean doCheckArchiveApk(Context context, String str, String str2, String str3) {
        PackageInfo packageInfoM112721a;
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str) && context != null && !TextUtils.isEmpty(str3) && (packageInfoM112721a = m112721a(context, str2)) != null) {
            String strM112724b = m112724b(packageInfoM112721a.signatures[0].toByteArray());
            String str4 = packageInfoM112721a.packageName;
            if (str.equalsIgnoreCase(strM112724b) && str3.equals(str4)) {
                return true;
            }
        }
        return false;
    }

    public static boolean doCheckInstalled(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str) && context != null) {
            return str.equalsIgnoreCase(getInstalledAppHash(context, str2));
        }
        return false;
    }

    public static boolean doCheckInstalledV2V3(Context context, List<String> list, String str) {
        List<String> installedAppHashV2V3;
        if (TextUtils.isEmpty(str) || list == null || context == null || (installedAppHashV2V3 = getInstalledAppHashV2V3(context, str)) == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().toUpperCase(Locale.ENGLISH));
        }
        Iterator<String> it2 = installedAppHashV2V3.iterator();
        while (it2.hasNext()) {
            if (!arrayList.contains(it2.next())) {
                return false;
            }
        }
        return true;
    }

    public static String getInstalledAppHash(Context context, String str) {
        byte[] installedAPPSignature = getInstalledAPPSignature(context, str);
        if (installedAPPSignature != null && installedAPPSignature.length > 0) {
            return m112724b(installedAPPSignature);
        }
        return "";
    }

    public static String getUnInstalledAppHash(Context context, String str) {
        byte[] unInstalledAPPSignature = getUnInstalledAPPSignature(context, str);
        if (unInstalledAPPSignature != null && unInstalledAPPSignature.length > 0) {
            return m112724b(unInstalledAPPSignature);
        }
        return "";
    }

    /* renamed from: a */
    private static String m112722a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 < length; i11++) {
            byte b11 = bArr[i11];
            if ((b11 & 255) < 16) {
                stringBuffer.append("0" + Integer.toHexString(bArr[i11] & 255));
            } else {
                stringBuffer.append(Integer.toHexString(b11 & 255));
            }
        }
        return stringBuffer.toString().toUpperCase(Locale.ENGLISH);
    }

    /* renamed from: a */
    private static List<String> m112723a(Signature[] signatureArr) {
        ArrayList arrayList = new ArrayList();
        if (signatureArr != null && signatureArr.length != 0) {
            for (Signature signature : signatureArr) {
                arrayList.add(m112724b(signature.toByteArray()));
            }
        }
        return arrayList;
    }
}
