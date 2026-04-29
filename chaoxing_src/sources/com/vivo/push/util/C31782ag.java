package com.vivo.push.util;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.provider.C1286c;
import com.bumptech.glide.manager.C5552f;
import com.huawei.hms.push.AttributionReporter;
import com.vivo.push.C31810x;
import java.security.PublicKey;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.util.ag */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31782ag {

    /* renamed from: a */
    private static String[] f121639a = {"com.vivo.push.sdk.RegistrationReceiver", "com.vivo.push.sdk.service.PushService", "com.vivo.push.sdk.service.CommonJobService"};

    /* renamed from: b */
    private static String[] f121640b = {"android.permission.INTERNET", C5552f.f16373b, "android.permission.WRITE_SETTINGS", "android.permission.VIBRATE", "android.permission.ACCESS_WIFI_STATE", "android.permission.WAKE_LOCK", "com.bbk.account.permission.READ_ACCOUNTINFO", "android.permission.AUTHENTICATE_ACCOUNTS", "android.permission.MOUNT_UNMOUNT_FILESYSTEMS", "android.permission.GET_TASKS"};

    /* renamed from: c */
    private static String[] f121641c = {"com.vivo.push.sdk.service.CommandService", "com.vivo.push.sdk.service.CommonJobService"};

    /* renamed from: d */
    private static String[] f121642d = {"com.vivo.push.sdk.RegistrationReceiver"};

    /* renamed from: e */
    private static String[] f121643e = new String[0];

    /* renamed from: f */
    private static Map<String, Bundle> f121644f = new ConcurrentHashMap();

    /* renamed from: a */
    public static long m128048a(Context context) {
        String strM128022a = C31776aa.m128022a(context);
        if (!TextUtils.isEmpty(strM128022a)) {
            return m128049a(context, strM128022a);
        }
        C31802u.m128134a("Utility", "systemPushPkgName is null");
        return -1L;
    }

    /* renamed from: b */
    public static String m128059b(Context context, String str) throws PackageManager.NameNotFoundException {
        Object objM128051a = m128051a(context, str, "verification_status");
        return objM128051a != null ? objM128051a.toString() : "";
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00b2 A[Catch: Exception -> 0x00c5, PHI: r5
  0x00b2: PHI (r5v4 android.content.ContentProviderClient) = (r5v5 android.content.ContentProviderClient), (r5v7 android.content.ContentProviderClient) binds: [B:56:0x00c2, B:48:0x00b0] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #4 {Exception -> 0x00c5, blocks: (B:45:0x00a9, B:47:0x00ae, B:49:0x00b2, B:53:0x00bb, B:55:0x00c0), top: B:72:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bb A[Catch: Exception -> 0x00c5, TRY_ENTER, TryCatch #4 {Exception -> 0x00c5, blocks: (B:45:0x00a9, B:47:0x00ae, B:49:0x00b2, B:53:0x00bb, B:55:0x00c0), top: B:72:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static PublicKey m128063c(Context context) throws Throwable {
        Throwable th2;
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        Exception exc;
        Cursor cursorQuery;
        int i11;
        Cursor cursor = null;
        try {
            try {
                i11 = Build.VERSION.SDK_INT;
                if (i11 >= 24) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uri = C31810x.f121695a;
                    contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
                    if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                        try {
                            C31802u.m128134a("Utility", "client is null");
                            cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uri, null, null, null, null);
                        } catch (Exception e11) {
                            exc = e11;
                            cursorQuery = null;
                            exc.printStackTrace();
                            if (cursorQuery != null) {
                            }
                            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                                C1286c.m1759a(contentProviderClientAcquireUnstableContentProviderClient);
                            }
                            return null;
                        } catch (Throwable th3) {
                            th2 = th3;
                            if (cursor != null) {
                            }
                            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                                throw th2;
                            }
                            throw th2;
                        }
                    } else {
                        cursorQuery = null;
                    }
                } else {
                    cursorQuery = null;
                    contentProviderClientAcquireUnstableContentProviderClient = null;
                }
                if (cursorQuery == null) {
                    try {
                        try {
                            cursorQuery = context.getContentResolver().query(C31810x.f121695a, null, null, null, null);
                        } catch (Exception e12) {
                            exc = e12;
                            exc.printStackTrace();
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            if (contentProviderClientAcquireUnstableContentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
                            }
                            return null;
                        }
                    } catch (Throwable th4) {
                        th2 = th4;
                        cursor = cursorQuery;
                        if (cursor != null) {
                            try {
                                cursor.close();
                            } catch (Exception unused) {
                                throw th2;
                            }
                        }
                        if (contentProviderClientAcquireUnstableContentProviderClient != null || Build.VERSION.SDK_INT < 24) {
                            throw th2;
                        }
                        C1286c.m1759a(contentProviderClientAcquireUnstableContentProviderClient);
                        throw th2;
                    }
                }
            } catch (Exception unused2) {
            }
        } catch (Exception e13) {
            exc = e13;
            cursorQuery = null;
            contentProviderClientAcquireUnstableContentProviderClient = null;
        } catch (Throwable th5) {
            th2 = th5;
            contentProviderClientAcquireUnstableContentProviderClient = null;
        }
        if (cursorQuery == null) {
            if (cursorQuery != null) {
                try {
                    cursorQuery.close();
                } catch (Exception unused3) {
                }
            }
            if (contentProviderClientAcquireUnstableContentProviderClient != null && i11 >= 24) {
                C1286c.m1759a(contentProviderClientAcquireUnstableContentProviderClient);
            }
            return null;
        }
        while (cursorQuery.moveToNext()) {
            if ("pushkey".equals(cursorQuery.getString(cursorQuery.getColumnIndex("name")))) {
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                C31802u.m128151d("Utility", "result key : ".concat(String.valueOf(string)));
                PublicKey publicKeyM128035a = C31777ab.m128035a(string);
                try {
                    cursorQuery.close();
                    if (contentProviderClientAcquireUnstableContentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
                        C1286c.m1759a(contentProviderClientAcquireUnstableContentProviderClient);
                    }
                } catch (Exception unused4) {
                }
                return publicKeyM128035a;
            }
        }
        cursorQuery.close();
        if (contentProviderClientAcquireUnstableContentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
            C1286c.m1759a(contentProviderClientAcquireUnstableContentProviderClient);
        }
        return null;
    }

    /* renamed from: d */
    private static void m128064d(Context context, String str) throws VivoPushException {
        try {
            if (context.getPackageManager() == null) {
                throw new VivoPushException("localPackageManager is null");
            }
            ServiceInfo[] serviceInfoArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4).services;
            if (serviceInfoArr == null) {
                throw new VivoPushException("serviceInfos is null");
            }
            for (String str2 : f121641c) {
                m128056a(str2, serviceInfoArr, str);
            }
        } catch (Exception e11) {
            throw new VivoPushException("error " + e11.getMessage());
        }
    }

    /* renamed from: e */
    private static void m128066e(Context context, String str) throws VivoPushException {
        if (f121643e.length <= 0) {
            return;
        }
        try {
            if (context.getPackageManager() == null) {
                throw new VivoPushException("localPackageManager is null");
            }
            ActivityInfo[] activityInfoArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 1).activities;
            if (activityInfoArr == null) {
                throw new VivoPushException("activityInfos is null");
            }
            for (String str2 : f121643e) {
                m128056a(str2, activityInfoArr, str);
            }
        } catch (Exception e11) {
            throw new VivoPushException("error " + e11.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0034 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0035 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int m128068g(Context context, String str) throws PackageManager.NameNotFoundException {
        String string;
        int iIntValue;
        String str2;
        if (context == null || TextUtils.isEmpty(str)) {
            C31802u.m128134a("Utility", "getClientSdkVersion() error, context is null or pkgName is empty");
            return 0;
        }
        Object objM128051a = m128051a(context, str, "sdk_version_vivo");
        if (objM128051a instanceof String) {
            string = (String) objM128051a;
        } else {
            if (!(objM128051a instanceof Integer)) {
                if (objM128051a != null) {
                    string = objM128051a.toString();
                }
                return 0;
            }
            iIntValue = ((Integer) objM128051a).intValue();
            str2 = "";
            if (iIntValue <= 0) {
                return iIntValue;
            }
            try {
                return Integer.parseInt(str2);
            } catch (Exception e11) {
                C31802u.m128134a("Utility", "getClientSdkVersion: ".concat(String.valueOf(e11)));
            }
        }
        str2 = string;
        iIntValue = 0;
        if (iIntValue <= 0) {
        }
    }

    /* renamed from: f */
    private static void m128067f(Context context, String str) throws VivoPushException {
        try {
            if (context.getPackageManager() != null) {
                ActivityInfo[] activityInfoArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 2).receivers;
                if (activityInfoArr != null) {
                    for (String str2 : f121642d) {
                        m128056a(str2, activityInfoArr, str);
                    }
                    return;
                }
                throw new VivoPushException("receivers is null");
            }
            throw new VivoPushException("localPackageManager is null");
        } catch (Exception e11) {
            throw new VivoPushException(e11.getMessage());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0117, code lost:
    
        r12 = r12 + 1;
        r4 = r16;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m128061b(Context context) throws PackageManager.NameNotFoundException, VivoPushException {
        String string;
        C31802u.m128151d("Utility", "check PushService AndroidManifest declearation !");
        String strM128022a = C31776aa.m128022a(context);
        boolean zM128030d = C31776aa.m128030d(context, context.getPackageName());
        boolean zM128031e = C31776aa.m128031e(context, context.getPackageName());
        boolean zM128029c = C31776aa.m128029c(context, context.getPackageName());
        if (zM128031e) {
            f121639a = new String[]{"com.vivo.push.sdk.RegistrationReceiver", "com.vivo.push.sdk.service.PushService", "com.vivo.push.sdk.service.CommonJobService"};
            f121640b = new String[]{"android.permission.INTERNET", C5552f.f16373b, "android.permission.WRITE_SETTINGS", "android.permission.VIBRATE", "android.permission.ACCESS_WIFI_STATE", "android.permission.WAKE_LOCK", "com.bbk.account.permission.READ_ACCOUNTINFO", "android.permission.AUTHENTICATE_ACCOUNTS", "android.permission.MOUNT_UNMOUNT_FILESYSTEMS", "android.permission.GET_TASKS"};
            f121641c = new String[]{"com.vivo.push.sdk.service.CommandService", "com.vivo.push.sdk.service.CommonJobService"};
            f121642d = new String[]{"com.vivo.push.sdk.RegistrationReceiver"};
        } else {
            if (!zM128029c && !zM128030d) {
                throw new VivoPushException("AndroidManifest.xml中receiver配置项错误，详见接入文档");
            }
            if (zM128029c) {
                f121641c = new String[]{"com.vivo.push.sdk.service.CommandClientService"};
            } else {
                f121641c = new String[]{"com.vivo.push.sdk.service.CommandService"};
            }
            f121642d = new String[0];
            f121639a = new String[0];
            if (zM128030d) {
                f121640b = new String[]{"android.permission.INTERNET", "android.permission.WRITE_SETTINGS"};
            } else {
                f121640b = new String[]{"android.permission.INTERNET"};
            }
        }
        long j11 = -1;
        if (zM128030d) {
            long jM128049a = m128049a(context, context.getPackageName());
            long j12 = context.getPackageName().equals(strM128022a) ? 1341L : 341L;
            if (jM128049a == -1) {
                throw new VivoPushException("AndroidManifest.xml中未配置sdk_version");
            }
            if (jM128049a != j12) {
                throw new VivoPushException("AndroidManifest.xml中sdk_version配置项错误，请配置当前sdk_version版本为:".concat(String.valueOf(j12)));
            }
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                String[] strArr = packageManager.getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
                if (strArr != null) {
                    String[] strArr2 = f121640b;
                    int length = strArr2.length;
                    int i11 = 0;
                    while (i11 < length) {
                        String str = strArr2[i11];
                        int length2 = strArr.length;
                        int i12 = 0;
                        while (i12 < length2) {
                            long j13 = j11;
                            if (!str.equals(strArr[i12])) {
                                i12++;
                                j11 = j13;
                            }
                        }
                        throw new VivoPushException("permission : " + str + "  check fail : " + Arrays.toString(strArr));
                    }
                    long j14 = j11;
                    m128067f(context, strM128022a);
                    m128064d(context, strM128022a);
                    m128066e(context, strM128022a);
                    try {
                        if (m128051a(context, context.getPackageName(), "local_iv") != null) {
                            String packageName = context.getPackageName();
                            Object objM128051a = m128051a(context, packageName, "com.vivo.push.api_key");
                            String string2 = "";
                            if (objM128051a != null) {
                                string = objM128051a.toString();
                            } else {
                                Object objM128051a2 = m128051a(context, packageName, "api_key");
                                if (objM128051a2 == null) {
                                    string = "";
                                } else {
                                    string = objM128051a2.toString();
                                }
                            }
                            if (!TextUtils.isEmpty(string)) {
                                String packageName2 = context.getPackageName();
                                Object objM128051a3 = m128051a(context, packageName2, "com.vivo.push.app_id");
                                if (objM128051a3 != null) {
                                    string2 = objM128051a3.toString();
                                } else {
                                    Object objM128051a4 = m128051a(context, packageName2, "app_id");
                                    if (objM128051a4 != null) {
                                        string2 = objM128051a4.toString();
                                    }
                                }
                                if (TextUtils.isEmpty(string2)) {
                                    throw new VivoPushException("com.vivo.push.app_id is null");
                                }
                                if ((zM128030d || zM128031e) && m128049a(context, context.getPackageName()) == j14) {
                                    throw new VivoPushException("sdkversion is null");
                                }
                                if (zM128031e) {
                                    m128054a(context, "com.vivo.pushservice.action.METHOD", "com.vivo.push.sdk.RegistrationReceiver", true);
                                    m128054a(context, "com.vivo.pushservice.action.PUSH_SERVICE", "com.vivo.push.sdk.service.PushService", false);
                                    return;
                                }
                                return;
                            }
                            throw new VivoPushException("com.vivo.push.api_key is null");
                        }
                        throw new VivoPushException("AndroidManifest.xml中未配置".concat("local_iv"));
                    } catch (Exception e11) {
                        throw new VivoPushException("getMetaValue error " + e11.getMessage());
                    }
                }
                throw new VivoPushException("Permissions is null!");
            }
            throw new VivoPushException("localPackageManager is null");
        } catch (Exception e12) {
            throw new VivoPushException(e12.getMessage());
        }
    }

    /* renamed from: a */
    public static long m128049a(Context context, String str) throws PackageManager.NameNotFoundException {
        Object objM128051a = m128051a(context, str, "com.vivo.push.sdk_version");
        if (objM128051a == null) {
            objM128051a = m128051a(context, str, "sdk_version");
        }
        if (objM128051a == null) {
            C31802u.m128134a("Utility", "getSdkVersionCode sdk version is null");
            return -1L;
        }
        try {
            return Long.parseLong(objM128051a.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
            C31802u.m128135a("Utility", "getSdkVersionCode error ", e11);
            return -1L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00c0 A[Catch: Exception -> 0x00c4, PHI: r10
  0x00c0: PHI (r10v4 android.content.ContentProviderClient) = (r10v3 android.content.ContentProviderClient), (r10v6 android.content.ContentProviderClient) binds: [B:60:0x00d8, B:50:0x00be] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #5 {Exception -> 0x00c4, blocks: (B:48:0x00b9, B:51:0x00c0, B:57:0x00d1, B:59:0x00d6), top: B:74:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m128065d(Context context) throws Throwable {
        Throwable th2;
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        Cursor cursorQuery = null;
        try {
            try {
                try {
                } catch (Throwable th3) {
                    th2 = th3;
                    if (0 != 0) {
                        try {
                            cursorQuery.close();
                        } catch (Exception e11) {
                            C31802u.m128135a("Utility", "close", e11);
                            throw th2;
                        }
                    }
                    if (0 == 0 && Build.VERSION.SDK_INT >= 24) {
                        C1286c.m1759a(null);
                        throw th2;
                    }
                    throw th2;
                }
            } catch (Exception e12) {
                C31802u.m128135a("Utility", "close", e12);
            }
        } catch (Exception e13) {
            e = e13;
            contentProviderClientAcquireUnstableContentProviderClient = null;
        } catch (Throwable th4) {
            th2 = th4;
            if (0 != 0) {
            }
            if (0 == 0) {
                throw th2;
            }
            throw th2;
        }
        if (context == null) {
            C31802u.m128134a("Utility", "context is null");
            return false;
        }
        String packageName = context.getPackageName();
        int i11 = context.getPackageManager().getPackageInfo(packageName, 0).versionCode;
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 24) {
            ContentResolver contentResolver = context.getContentResolver();
            Uri uri = C31810x.f121696b;
            contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                try {
                    C31802u.m128134a("Utility", "client is null");
                    cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uri, null, "pushVersion = ? and appPkgName = ? and appCode = ? ", new String[]{"341", packageName, String.valueOf(i11)}, null);
                } catch (Exception e14) {
                    e = e14;
                    C31802u.m128135a("Utility", "isSupport", e);
                    if (0 != 0) {
                        cursorQuery.close();
                    }
                    if (contentProviderClientAcquireUnstableContentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
                    }
                    return false;
                }
            }
        } else {
            contentProviderClientAcquireUnstableContentProviderClient = null;
        }
        if (cursorQuery == null) {
            cursorQuery = context.getContentResolver().query(C31810x.f121696b, null, "pushVersion = ? and appPkgName = ? and appCode = ? ", new String[]{"341", packageName, String.valueOf(i11)}, null);
        }
        if (cursorQuery == null) {
            C31802u.m128134a("Utility", "cursor is null");
            if (cursorQuery != null) {
                try {
                    cursorQuery.close();
                } catch (Exception e15) {
                    C31802u.m128135a("Utility", "close", e15);
                }
            }
            if (contentProviderClientAcquireUnstableContentProviderClient != null && i12 >= 24) {
                C1286c.m1759a(contentProviderClientAcquireUnstableContentProviderClient);
            }
            return false;
        }
        if (cursorQuery.moveToFirst() && (cursorQuery.getInt(cursorQuery.getColumnIndex(AttributionReporter.SYSTEM_PERMISSION)) & 1) != 0) {
            try {
                cursorQuery.close();
                if (contentProviderClientAcquireUnstableContentProviderClient != null && i12 >= 24) {
                    C1286c.m1759a(contentProviderClientAcquireUnstableContentProviderClient);
                }
            } catch (Exception e16) {
                C31802u.m128135a("Utility", "close", e16);
            }
            return true;
        }
        cursorQuery.close();
        if (contentProviderClientAcquireUnstableContentProviderClient != null && i12 >= 24) {
            C1286c.m1759a(contentProviderClientAcquireUnstableContentProviderClient);
        }
        return false;
    }

    /* renamed from: a */
    public static Object m128051a(Context context, String str, String str2) throws PackageManager.NameNotFoundException {
        Object obj;
        Bundle bundle;
        if (context != null && str2 != null && !TextUtils.isEmpty(str)) {
            try {
                Map<String, Bundle> map = f121644f;
                Object obj2 = (map == null || map.size() <= 0 || (bundle = f121644f.get(str)) == null) ? null : bundle.get(str2);
                if (obj2 != null) {
                    return obj2;
                }
                try {
                    ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 128);
                    bundle = applicationInfo != null ? applicationInfo.metaData : null;
                    obj = bundle != null ? bundle.get(str2) : obj2;
                } catch (Exception e11) {
                    e = e11;
                    bundle = obj2;
                }
                try {
                    if (f121644f.size() > 300) {
                        return obj;
                    }
                    f121644f.put(str, bundle);
                    return obj;
                } catch (Exception e12) {
                    bundle = obj;
                    e = e12;
                    C31802u.m128134a("Utility", "getMetaValue::".concat(String.valueOf(e)));
                    return bundle;
                }
            } catch (Exception e13) {
                e = e13;
            }
        }
        return bundle;
    }

    /* renamed from: a */
    public static Object m128052a(String str, String str2) throws Exception {
        Class<?> cls = Class.forName(str);
        return cls.getField(str2).get(cls);
    }

    /* renamed from: a */
    private static void m128056a(String str, ComponentInfo[] componentInfoArr, String str2) throws VivoPushException {
        for (ComponentInfo componentInfo : componentInfoArr) {
            if (str.equals(componentInfo.name)) {
                if (componentInfo.enabled) {
                    m128055a(componentInfo, str2);
                    return;
                }
                throw new VivoPushException(componentInfo.name + " module Push-SDK need is illegitmacy !");
            }
        }
        throw new VivoPushException(str + " module Push-SDK need is not exist");
    }

    /* renamed from: c */
    public static int m128062c(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            int iM128049a = (int) m128049a(context, str);
            return iM128049a <= 0 ? m128068g(context, str) : iM128049a;
        }
        C31802u.m128134a("Utility", "getClientSdkVersionCode() error, context is null or pkgName is empty");
        return 0;
    }

    /* renamed from: a */
    private static void m128055a(ComponentInfo componentInfo, String str) throws VivoPushException {
        if (componentInfo.applicationInfo.packageName.equals(str)) {
            return;
        }
        for (String str2 : f121639a) {
            if (str2.equals(componentInfo.name) && !componentInfo.processName.contains(":pushservice")) {
                throw new VivoPushException("module : " + componentInfo.name + " process :" + componentInfo.processName + "  check process fail");
            }
        }
    }

    /* renamed from: a */
    private static void m128054a(Context context, String str, String str2, boolean z11) throws VivoPushException {
        Intent intent = new Intent(str);
        intent.setPackage(context.getPackageName());
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                throw new VivoPushException("localPackageManager is null");
            }
            if (z11) {
                List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 576);
                if (listQueryBroadcastReceivers == null || listQueryBroadcastReceivers.size() <= 0) {
                    throw new VivoPushException("checkModule " + intent + " has no receivers");
                }
                Iterator<ResolveInfo> it = listQueryBroadcastReceivers.iterator();
                while (it.hasNext()) {
                    if (str2.equals(it.next().activityInfo.name)) {
                        return;
                    }
                }
                throw new VivoPushException(str2 + " is missing");
            }
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 576);
            if (listQueryIntentServices == null || listQueryIntentServices.size() <= 0) {
                throw new VivoPushException("checkModule " + intent + " has no services");
            }
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                if (str2.equals(resolveInfo.serviceInfo.name)) {
                    if (resolveInfo.serviceInfo.exported) {
                        return;
                    }
                    throw new VivoPushException(resolveInfo.serviceInfo.name + " exported is false");
                }
            }
            throw new VivoPushException(str2 + " is missing");
        } catch (Exception e11) {
            C31802u.m128134a("Utility", "error  " + e11.getMessage());
            throw new VivoPushException("checkModule error" + e11.getMessage());
        }
    }

    /* renamed from: a */
    public static void m128053a(Context context, Intent intent) {
        String strM128022a = C31776aa.m128022a(context);
        String stringExtra = intent.getStringExtra("client_pkgname");
        if (TextUtils.isEmpty(strM128022a)) {
            C31802u.m128134a("Utility", "illegality abe adapter : push pkg is null");
            return;
        }
        if (TextUtils.isEmpty(stringExtra)) {
            C31802u.m128134a("Utility", "illegality abe adapter : src pkg is null");
            return;
        }
        if (strM128022a.equals(context.getPackageName())) {
            C31802u.m128134a("Utility", "illegality abe adapter : abe is not pushservice");
            return;
        }
        if (!strM128022a.equals(stringExtra)) {
            C31802u.m128151d("Utility", "proxy to core : intent pkg : " + intent.getPackage() + " ; src pkg : " + stringExtra + " ; push pkg : " + strM128022a);
            intent.setPackage(strM128022a);
            intent.setClassName(strM128022a, "com.vivo.push.sdk.service.PushService");
            context.startService(intent);
            return;
        }
        C31802u.m128134a("Utility", "illegality abe adapter : pushPkg = " + strM128022a + " ; srcPkg = " + stringExtra);
    }

    /* renamed from: b */
    public static String m128060b(String str, String str2) {
        String str3;
        try {
            str3 = (String) Class.forName("android.os.SystemProperties").getMethod(C40592d.f148095f, String.class).invoke(null, str);
        } catch (Exception e11) {
            e11.printStackTrace();
            str3 = str2;
        }
        return (str3 == null || str3.length() == 0) ? str2 : str3;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00b4 A[Catch: Exception -> 0x00b8, PHI: r9
  0x00b4: PHI (r9v4 android.content.ContentProviderClient) = (r9v3 android.content.ContentProviderClient), (r9v6 android.content.ContentProviderClient) binds: [B:59:0x00cc, B:49:0x00b2] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {Exception -> 0x00b8, blocks: (B:47:0x00ad, B:50:0x00b4, B:56:0x00c5, B:58:0x00ca), top: B:74:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m128057a(Context context, String str, String str2, long j11) throws Throwable {
        Throwable th2;
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        Cursor cursorQuery = null;
        try {
            try {
                try {
                } catch (Exception e11) {
                    C31802u.m128135a("Utility", "close", e11);
                }
            } catch (Throwable th3) {
                th2 = th3;
                if (0 != 0) {
                    try {
                        cursorQuery.close();
                    } catch (Exception e12) {
                        C31802u.m128135a("Utility", "close", e12);
                        throw th2;
                    }
                }
                if (0 == 0 && Build.VERSION.SDK_INT >= 24) {
                    C1286c.m1759a(null);
                    throw th2;
                }
                throw th2;
            }
        } catch (Exception e13) {
            e = e13;
            contentProviderClientAcquireUnstableContentProviderClient = null;
        } catch (Throwable th4) {
            th2 = th4;
            if (0 != 0) {
            }
            if (0 == 0) {
                throw th2;
            }
            throw th2;
        }
        if (context == null) {
            C31802u.m128134a("Utility", "context is null");
            return false;
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 24) {
            ContentResolver contentResolver = context.getContentResolver();
            Uri uri = C31810x.f121697c;
            contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                try {
                    C31802u.m128134a("Utility", "client is null");
                    cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uri, null, "appPkgName = ? and regId = ? sdkVersion = ? ", new String[]{str, str2, String.valueOf(j11)}, null);
                } catch (Exception e14) {
                    e = e14;
                    C31802u.m128135a("Utility", "isOverdue", e);
                    if (0 != 0) {
                        cursorQuery.close();
                    }
                    if (contentProviderClientAcquireUnstableContentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
                    }
                    return false;
                }
            }
        } else {
            contentProviderClientAcquireUnstableContentProviderClient = null;
        }
        if (cursorQuery == null) {
            cursorQuery = context.getContentResolver().query(C31810x.f121697c, null, "appPkgName = ? and regId = ? sdkVersion = ? ", new String[]{str, str2, String.valueOf(j11)}, null);
        }
        if (cursorQuery == null) {
            C31802u.m128134a("Utility", "cursor is null");
            if (cursorQuery != null) {
                try {
                    cursorQuery.close();
                } catch (Exception e15) {
                    C31802u.m128135a("Utility", "close", e15);
                }
            }
            if (contentProviderClientAcquireUnstableContentProviderClient != null && i11 >= 24) {
                C1286c.m1759a(contentProviderClientAcquireUnstableContentProviderClient);
            }
            return false;
        }
        if (cursorQuery.moveToFirst()) {
            boolean z11 = Boolean.parseBoolean(cursorQuery.getString(cursorQuery.getColumnIndex("clientState")));
            try {
                cursorQuery.close();
                if (contentProviderClientAcquireUnstableContentProviderClient == null || i11 < 24) {
                    return z11;
                }
                C1286c.m1759a(contentProviderClientAcquireUnstableContentProviderClient);
                return z11;
            } catch (Exception e16) {
                C31802u.m128135a("Utility", "close", e16);
                return z11;
            }
        }
        cursorQuery.close();
        if (contentProviderClientAcquireUnstableContentProviderClient != null && i11 >= 24) {
            C1286c.m1759a(contentProviderClientAcquireUnstableContentProviderClient);
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m128058a(Context context, String str, boolean z11) {
        Cursor cursorM128050a = null;
        try {
            try {
                cursorM128050a = m128050a(C31810x.f121699e, "appPkgName = ? and agreePrivacyStatement = ? ", new String[]{str, z11 ? "1" : "0"}, context);
            } catch (Throwable th2) {
                if (0 != 0) {
                    try {
                        cursorM128050a.close();
                    } catch (Exception e11) {
                        C31802u.m128135a("Utility", "close", e11);
                    }
                }
                throw th2;
            }
        } catch (Exception e12) {
            C31802u.m128135a("Utility", "syncAgreePrivacyStatement", e12);
            if (0 != 0) {
            }
        }
        if (cursorM128050a == null) {
            C31802u.m128134a("Utility", "cursor is null");
            if (cursorM128050a != null) {
                try {
                    cursorM128050a.close();
                } catch (Exception e13) {
                    C31802u.m128135a("Utility", "close", e13);
                }
            }
            return false;
        }
        if (cursorM128050a.moveToFirst()) {
            boolean z12 = Boolean.parseBoolean(cursorM128050a.getString(cursorM128050a.getColumnIndex("agreePrivacyStatement")));
            try {
                cursorM128050a.close();
                return z12;
            } catch (Exception e14) {
                C31802u.m128135a("Utility", "close", e14);
                return z12;
            }
        }
        try {
            cursorM128050a.close();
        } catch (Exception e15) {
            C31802u.m128135a("Utility", "close", e15);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x008f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Cursor m128050a(Uri uri, String str, String[] strArr, Context context) throws Throwable {
        Throwable th2;
        Exception exc;
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        Cursor cursorQuery;
        ContentProviderClient contentProviderClient = null;
        try {
            if (context == null) {
                C31802u.m128134a("Utility", "context is null");
                return null;
            }
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 24) {
                contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uri);
                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                    try {
                        try {
                            C31802u.m128134a("Utility", "client is null");
                            cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uri, null, str, strArr, null);
                        } catch (Exception e11) {
                            exc = e11;
                            C31802u.m128135a("Utility", "queryContentResolver", exc);
                            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                                try {
                                    if (Build.VERSION.SDK_INT >= 24) {
                                        C1286c.m1759a(contentProviderClientAcquireUnstableContentProviderClient);
                                    }
                                } catch (Exception e12) {
                                    C31802u.m128135a("Utility", "close", e12);
                                }
                            }
                            return null;
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                        contentProviderClient = contentProviderClientAcquireUnstableContentProviderClient;
                        if (contentProviderClient == null) {
                            try {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    C1286c.m1759a(contentProviderClient);
                                    throw th2;
                                }
                                throw th2;
                            } catch (Exception e13) {
                                C31802u.m128135a("Utility", "close", e13);
                                throw th2;
                            }
                        }
                        throw th2;
                    }
                } else {
                    cursorQuery = null;
                }
            } else {
                cursorQuery = null;
                contentProviderClientAcquireUnstableContentProviderClient = null;
            }
            if (cursorQuery == null) {
                cursorQuery = context.getContentResolver().query(uri, null, str, strArr, null);
            }
            if (cursorQuery == null) {
                C31802u.m128134a("Utility", "cursor is null");
                if (contentProviderClientAcquireUnstableContentProviderClient != null && i11 >= 24) {
                    try {
                        C1286c.m1759a(contentProviderClientAcquireUnstableContentProviderClient);
                    } catch (Exception e14) {
                        C31802u.m128135a("Utility", "close", e14);
                    }
                }
                return null;
            }
            if (contentProviderClientAcquireUnstableContentProviderClient != null && i11 >= 24) {
                try {
                    C1286c.m1759a(contentProviderClientAcquireUnstableContentProviderClient);
                    return cursorQuery;
                } catch (Exception e15) {
                    C31802u.m128135a("Utility", "close", e15);
                }
            }
            return cursorQuery;
        } catch (Exception e16) {
            exc = e16;
            contentProviderClientAcquireUnstableContentProviderClient = null;
        } catch (Throwable th4) {
            th2 = th4;
            if (contentProviderClient == null) {
            }
        }
    }
}
