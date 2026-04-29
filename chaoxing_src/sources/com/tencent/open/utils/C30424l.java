package com.tencent.open.utils;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Environment;
import com.tencent.connect.common.Constants;
import com.tencent.connect.common.PackageInfoWrapper;
import com.tencent.open.log.SLog;
import com.tencent.open.p451b.C30390b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.open.utils.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30424l {

    /* renamed from: a */
    private static ConcurrentHashMap<String, PackageInfoWrapper> f115819a = new ConcurrentHashMap<>();

    /* renamed from: a */
    public static void m123244a() {
        f115819a.clear();
    }

    /* renamed from: b */
    public static String m123250b(Context context, String str) throws NoSuchAlgorithmException {
        SLog.m123122v("openSDK_LOG.SystemUtils", "OpenUi, getSignValidString");
        String strM123283a = "";
        try {
            String packageName = context.getPackageName();
            Signature[] signatureArr = context.getPackageManager().getPackageInfo(packageName, 64).signatures;
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(signatureArr[0].toByteArray());
            String strM123283a2 = C30426n.m123283a(messageDigest.digest());
            messageDigest.reset();
            SLog.m123122v("openSDK_LOG.SystemUtils", "-->sign: " + strM123283a2);
            messageDigest.update(C30426n.m123319j(packageName + "_" + strM123283a2 + "_" + str + ""));
            strM123283a = C30426n.m123283a(messageDigest.digest());
            messageDigest.reset();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("-->signEncryped: ");
            sb2.append(strM123283a);
            SLog.m123122v("openSDK_LOG.SystemUtils", sb2.toString());
            return strM123283a;
        } catch (Exception e11) {
            SLog.m123117e("openSDK_LOG.SystemUtils", "OpenUi, getSignValidString error", e11);
            return strM123283a;
        }
    }

    /* renamed from: c */
    public static int m123254c(Context context, String str) {
        return m123237a(m123243a(context, "com.tencent.mobileqq"), str);
    }

    /* renamed from: d */
    public static int m123257d(Context context, String str) {
        return m123237a(m123243a(context, Constants.PACKAGE_TIM), str);
    }

    /* renamed from: e */
    private static PackageInfo m123259e(Context context, String str) {
        if (context == null || str == null) {
            return null;
        }
        synchronized (C30424l.class) {
            try {
                if (!f115819a.containsKey(str)) {
                    PackageInfo packageInfoM123260f = m123260f(context, str);
                    f115819a.put(str, new PackageInfoWrapper(str, packageInfoM123260f));
                    return packageInfoM123260f;
                }
                PackageInfoWrapper packageInfoWrapper = f115819a.get(str);
                if (packageInfoWrapper == null) {
                    SLog.m123116e("openSDK_LOG.SystemUtils", "getTargetPackageInfo wrapper is null");
                    return null;
                }
                PackageInfo packageInfo = packageInfoWrapper.packageInfo;
                if (packageInfo == null) {
                    SLog.m123116e("openSDK_LOG.SystemUtils", "getTargetPackageInfo wrapper packageInfo is null");
                }
                return packageInfo;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public static void m123245a(String str) {
        if (str == null) {
            return;
        }
        f115819a.remove(str);
    }

    /* renamed from: f */
    private static PackageInfo m123260f(Context context, String str) throws PackageManager.NameNotFoundException {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
            if (packageInfo != null) {
                return packageInfo;
            }
            SLog.m123116e("openSDK_LOG.SystemUtils", "realGetPackageInfo null. packageName= " + str);
            return packageInfo;
        } catch (Exception e11) {
            SLog.m123117e("openSDK_LOG.SystemUtils", "realGetPackageInfo exception", e11);
            return null;
        }
    }

    /* renamed from: a */
    public static String m123243a(Context context, String str) {
        String strM123219a = C30421i.m123219a(context, m123255c(), str);
        if (strM123219a != null && !"UNKNOWN".equals(strM123219a)) {
            return strM123219a;
        }
        PackageInfo packageInfoM123259e = m123259e(context, str);
        if (packageInfoM123259e == null) {
            SLog.m123116e("openSDK_LOG.SystemUtils", "getAppVersionName return null. package= " + str);
            return null;
        }
        return packageInfoM123259e.versionName;
    }

    /* renamed from: c */
    public static boolean m123256c(Context context) {
        if (m123261g(context, "com.tencent.mobileqq")) {
            SLog.m123118i("openSDK_LOG.SystemUtils", "isQQBranchInstalled: qq");
            return true;
        }
        if (m123261g(context, Constants.PACKAGE_TIM)) {
            SLog.m123118i("openSDK_LOG.SystemUtils", "isQQBranchInstalled: tim");
            return true;
        }
        if (m123261g(context, Constants.PACKAGE_QQ_PAD)) {
            SLog.m123118i("openSDK_LOG.SystemUtils", "isQQBranchInstalled: pad");
            return true;
        }
        SLog.m123118i("openSDK_LOG.SystemUtils", "isQQBranchInstalled: disable speed");
        return false;
    }

    /* renamed from: d */
    public static boolean m123258d(Context context) {
        return context != null && context.getApplicationInfo().targetSdkVersion >= 29 && Build.VERSION.SDK_INT >= 29 && !m123251b();
    }

    /* renamed from: g */
    private static boolean m123261g(Context context, String str) {
        if (C30421i.m123219a(context, m123255c(), str) != null || m123259e(context, str) != null) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public static int m123237a(String str, String str2) throws NumberFormatException {
        if (str == null && str2 == null) {
            return 0;
        }
        if (str != null && str2 == null) {
            return 1;
        }
        if (str == null && str2 != null) {
            return -1;
        }
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        int i11 = 0;
        while (i11 < strArrSplit.length && i11 < strArrSplit2.length) {
            try {
                int i12 = Integer.parseInt(strArrSplit[i11]);
                int i13 = Integer.parseInt(strArrSplit2[i11]);
                if (i12 < i13) {
                    return -1;
                }
                if (i12 > i13) {
                    return 1;
                }
                i11++;
            } catch (NumberFormatException unused) {
                return str.compareTo(str2);
            }
        }
        if (strArrSplit.length > i11) {
            return 1;
        }
        return strArrSplit2.length > i11 ? -1 : 0;
    }

    /* renamed from: c */
    private static String m123255c() {
        String strM123061b = C30390b.m123061b();
        if (strM123061b != null && !strM123061b.isEmpty()) {
            return strM123061b;
        }
        SLog.m123116e("openSDK_LOG.SystemUtils", "getAppId error: " + strM123061b);
        return strM123061b;
    }

    /* renamed from: a */
    public static boolean m123247a(Context context, String str, String str2) {
        SLog.m123122v("openSDK_LOG.SystemUtils", "OpenUi, validateAppSignatureForPackage");
        try {
            for (Signature signature : context.getPackageManager().getPackageInfo(str, 64).signatures) {
                if (C30426n.m123312g(signature.toCharsString()).equals(str2)) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    /* renamed from: b */
    public static boolean m123253b(Context context, Intent intent) {
        boolean z11 = false;
        if (context != null && intent != null) {
            ComponentName component = intent.getComponent();
            if (component == null) {
                SLog.m123118i("openSDK_LOG.SystemUtils", "isAgentActivityExist? component null");
                return false;
            }
            String packageName = component.getPackageName();
            String strM123243a = m123243a(context, packageName);
            if (strM123243a != null && !strM123243a.isEmpty()) {
                z11 = true;
            }
            SLog.m123118i("openSDK_LOG.SystemUtils", "isAgentActivityExist? packageName = " + packageName + ", appVersionName= " + strM123243a);
        }
        return z11;
    }

    /* renamed from: a */
    public static String m123241a(Activity activity, String str) {
        if (activity == null) {
            SLog.m123116e("openSDK_LOG.SystemUtils", "getEncryptPkgName activity==null !!!!!!");
            return "";
        }
        try {
            byte[] bArrM123205a = C30418f.m123205a(str);
            if (bArrM123205a == null) {
                SLog.m123116e("openSDK_LOG.SystemUtils", "getEncryptPkgName shaBytes==null !!!!!!");
                return "";
            }
            byte[] bArr = new byte[8];
            System.arraycopy(bArrM123205a, 5, bArr, 0, 8);
            byte[] bArr2 = new byte[16];
            System.arraycopy(bArrM123205a, 8, bArr2, 0, 16);
            return C30418f.m123203a(activity.getPackageName(), C30418f.m123204a(bArr2), bArr);
        } catch (Exception e11) {
            SLog.m123117e("openSDK_LOG.SystemUtils", "getEncryptPkgName", e11);
            return "";
        }
    }

    /* renamed from: b */
    public static int m123249b(String str) {
        if ("shareToQQ".equals(str)) {
            return 10103;
        }
        if ("shareToQzone".equals(str)) {
            return 10104;
        }
        if ("addToQQFavorites".equals(str)) {
            return 10105;
        }
        if ("sendToMyComputer".equals(str)) {
            return 10106;
        }
        if ("shareToTroopBar".equals(str)) {
            return 10107;
        }
        if ("action_login".equals(str)) {
            return 11101;
        }
        return "action_request".equals(str) ? 10100 : -1;
    }

    /* renamed from: a */
    public static boolean m123246a(Context context, Intent intent) {
        if (context != null && intent != null) {
            List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
            boolean z11 = listQueryIntentActivities != null && listQueryIntentActivities.size() > 0;
            if (!z11) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("isActivityExist false. result=");
                sb2.append(listQueryIntentActivities == null ? "null" : Integer.valueOf(listQueryIntentActivities.size()));
                sb2.append(" Intent= ");
                sb2.append(intent);
                SLog.m123116e("openSDK_LOG.SystemUtils", sb2.toString());
            }
            return z11;
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append("isActivityExist params error! [");
        sb3.append(context == null);
        sb3.append(",");
        sb3.append(intent == null);
        sb3.append("]");
        SLog.m123116e("openSDK_LOG.SystemUtils", sb3.toString());
        return false;
    }

    /* renamed from: b */
    public static boolean m123252b(Context context) {
        boolean zM123261g = m123261g(context, "com.tencent.mobileqq");
        SLog.m123118i("openSDK_LOG.SystemUtils", "isQQInstalled " + zM123261g);
        return zM123261g;
    }

    /* renamed from: b */
    private static boolean m123251b() {
        try {
            return ((Boolean) Environment.class.getMethod("isExternalStorageLegacy", null).invoke(Environment.class, null)).booleanValue();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static String m123242a(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        try {
            return applicationInfo.loadLabel(context.getPackageManager()).toString();
        } catch (Throwable th2) {
            SLog.m123117e("openSDK_LOG.SystemUtils", "getAppName exception", th2);
            try {
                int i11 = applicationInfo.labelRes;
                return i11 <= 0 ? applicationInfo.nonLocalizedLabel.toString() : context.getString(i11);
            } catch (Throwable th3) {
                SLog.m123117e("openSDK_LOG.SystemUtils", "getAppName getLabel exception", th3);
                return "";
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[SYNTHETIC] */
    @SuppressLint({"SdCardPath"})
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m123248a(String str, String str2, int i11) throws Throwable {
        FileOutputStream fileOutputStream;
        SLog.m123118i("openSDK_LOG.SystemUtils", "-->extractSecureLib, libName: " + str);
        Context contextM123213a = C30420h.m123213a();
        if (contextM123213a == null) {
            SLog.m123118i("openSDK_LOG.SystemUtils", "-->extractSecureLib, global context is null. ");
            return false;
        }
        SharedPreferences sharedPreferences = contextM123213a.getSharedPreferences("secure_lib", 0);
        File file = new File(contextM123213a.getFilesDir(), str2);
        if (!file.exists()) {
            File parentFile = file.getParentFile();
            if (parentFile != null && parentFile.mkdirs()) {
                try {
                    file.createNewFile();
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
            }
        } else {
            int i12 = sharedPreferences.getInt("version", 0);
            SLog.m123118i("openSDK_LOG.SystemUtils", "-->extractSecureLib, libVersion: " + i11 + " | oldVersion: " + i12);
            if (i11 == i12) {
                return true;
            }
        }
        InputStream inputStream = null;
        fileOutputStreamOpenFileOutput = null;
        FileOutputStream fileOutputStreamOpenFileOutput = null;
        inputStream = null;
        try {
            InputStream inputStreamOpen = contextM123213a.getAssets().open(str);
            try {
                fileOutputStreamOpenFileOutput = contextM123213a.openFileOutput(str2, 0);
                m123238a(inputStreamOpen, fileOutputStreamOpenFileOutput);
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putInt("version", i11);
                editorEdit.commit();
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (IOException unused) {
                    }
                }
                if (fileOutputStreamOpenFileOutput != null) {
                    try {
                        fileOutputStreamOpenFileOutput.close();
                    } catch (IOException unused2) {
                    }
                }
                return true;
            } catch (Exception e12) {
                e = e12;
                FileOutputStream fileOutputStream2 = fileOutputStreamOpenFileOutput;
                inputStream = inputStreamOpen;
                fileOutputStream = fileOutputStream2;
                try {
                    SLog.m123117e("openSDK_LOG.SystemUtils", "-->extractSecureLib, when copy lib execption.", e);
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused4) {
                        }
                    }
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused5) {
                        }
                    }
                    if (fileOutputStream == null) {
                        try {
                            fileOutputStream.close();
                            throw th;
                        } catch (IOException unused6) {
                            throw th;
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                FileOutputStream fileOutputStream3 = fileOutputStreamOpenFileOutput;
                inputStream = inputStreamOpen;
                fileOutputStream = fileOutputStream3;
                if (inputStream != null) {
                }
                if (fileOutputStream == null) {
                }
            }
        } catch (Exception e13) {
            e = e13;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    /* renamed from: a */
    private static long m123238a(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        long j11 = 0;
        while (true) {
            int i11 = inputStream.read(bArr, 0, 8192);
            if (i11 != -1) {
                outputStream.write(bArr, 0, i11);
                j11 += i11;
            } else {
                SLog.m123118i("openSDK_LOG.SystemUtils", "-->copy, copyed size is: " + j11);
                return j11;
            }
        }
    }

    /* renamed from: a */
    public static String m123239a(int i11) {
        if (i11 == 10103) {
            return "shareToQQ";
        }
        if (i11 == 10104) {
            return "shareToQzone";
        }
        if (i11 == 10105) {
            return "addToQQFavorites";
        }
        if (i11 == 10106) {
            return "sendToMyComputer";
        }
        if (i11 == 10107) {
            return "shareToTroopBar";
        }
        if (i11 == 11101) {
            return "action_login";
        }
        if (i11 == 10100) {
            return "action_request";
        }
        if (i11 != 10114) {
            return null;
        }
        return "action_common_channel";
    }

    /* renamed from: a */
    public static String m123240a(Activity activity) throws PackageManager.NameNotFoundException {
        try {
            ApplicationInfo applicationInfo = activity.getPackageManager().getApplicationInfo(activity.getApplicationContext().getPackageName(), 128);
            SLog.m123118i("openSDK_LOG.SystemUtils", "apkPath=" + applicationInfo.sourceDir);
            return applicationInfo.sourceDir;
        } catch (PackageManager.NameNotFoundException e11) {
            SLog.m123117e("openSDK_LOG.SystemUtils", "NameNotFoundException", e11);
            return null;
        } catch (Exception e12) {
            SLog.m123117e("openSDK_LOG.SystemUtils", "Exception", e12);
            return null;
        }
    }
}
