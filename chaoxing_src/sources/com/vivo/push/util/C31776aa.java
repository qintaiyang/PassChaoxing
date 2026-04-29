package com.vivo.push.util;

import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.provider.C1286c;
import com.vivo.push.C31810x;
import com.vivo.push.cache.C31649b;
import com.vivo.push.cache.InterfaceC31651d;
import com.vivo.push.model.C31717b;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.util.aa */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31776aa {

    /* renamed from: a */
    private static Boolean f121624a;

    /* renamed from: b */
    private static String f121625b;

    /* renamed from: a */
    public static C31717b m128021a(Context context, InterfaceC31796o interfaceC31796o) throws PackageManager.NameNotFoundException {
        C31717b c31717bM128032f;
        C31717b c31717bM128032f2;
        Context applicationContext = ContextDelegate.getContext(context).getApplicationContext();
        C31717b c31717bM128028c = m128028c(applicationContext);
        if (c31717bM128028c != null) {
            C31802u.m128151d("PushPackageUtils", "get system push info :".concat(String.valueOf(c31717bM128028c)));
            return c31717bM128028c;
        }
        List<String> listMo127977a = interfaceC31796o.mo127977a(applicationContext);
        C31717b c31717bM128032f3 = m128032f(applicationContext, applicationContext.getPackageName());
        if (listMo127977a == null || listMo127977a.size() <= 0) {
            if (c31717bM128032f3 != null && c31717bM128032f3.m127909d()) {
                c31717bM128028c = c31717bM128032f3;
            }
            C31802u.m128134a("PushPackageUtils", "findAllPushPackages error: find no package!");
            c31717bM128032f3 = c31717bM128028c;
        } else {
            C31717b c31717b = null;
            String strMo128037a = C31781af.m128046b(applicationContext).mo128037a("com.vivo.push.cur_pkg", null);
            if (TextUtils.isEmpty(strMo128037a) || !m128025a(applicationContext, strMo128037a, "com.vivo.pushservice.action.METHOD") || (c31717bM128032f = m128032f(applicationContext, strMo128037a)) == null || !c31717bM128032f.m127909d()) {
                c31717bM128032f = null;
            }
            if (c31717bM128032f3 == null || !c31717bM128032f3.m127909d()) {
                c31717bM128032f3 = null;
            }
            if (c31717bM128032f == null) {
                c31717bM128032f = null;
            }
            if (c31717bM128032f3 == null || (c31717bM128032f != null && (!c31717bM128032f3.m127908c() ? !(c31717bM128032f.m127908c() || c31717bM128032f3.m127906b() > c31717bM128032f.m127906b()) : !(c31717bM128032f.m127908c() && c31717bM128032f3.m127906b() > c31717bM128032f.m127906b())))) {
                c31717bM128032f3 = c31717bM128032f;
            }
            HashMap map = new HashMap();
            if (c31717bM128032f3 == null) {
                c31717bM128032f3 = null;
            } else if (c31717bM128032f3.m127908c()) {
                c31717b = c31717bM128032f3;
                c31717bM128032f3 = null;
            }
            int size = listMo127977a.size();
            for (int i11 = 0; i11 < size; i11++) {
                String str = listMo127977a.get(i11);
                if (!TextUtils.isEmpty(str) && (c31717bM128032f2 = m128032f(applicationContext, str)) != null) {
                    map.put(str, c31717bM128032f2);
                    if (c31717bM128032f2.m127909d()) {
                        if (c31717bM128032f2.m127908c()) {
                            if (c31717b == null || c31717bM128032f2.m127906b() > c31717b.m127906b()) {
                                c31717b = c31717bM128032f2;
                            }
                        } else if (c31717bM128032f3 == null || c31717bM128032f2.m127906b() > c31717bM128032f3.m127906b()) {
                            c31717bM128032f3 = c31717bM128032f2;
                        }
                    }
                }
            }
            if (c31717bM128032f3 == null) {
                C31802u.m128151d("PushPackageUtils", "findSuitablePushPackage, all push app in balck list.");
                c31717bM128032f3 = c31717b;
            }
        }
        if (c31717bM128032f3 == null) {
            C31802u.m128145b(applicationContext, "查找最优包为空!");
            C31802u.m128151d("PushPackageUtils", "finSuitablePushPackage is null");
            return c31717bM128032f3;
        }
        if (c31717bM128032f3.m127908c()) {
            C31802u.m128139a(applicationContext, "查找最优包为:" + c31717bM128032f3.m127901a() + "(" + c31717bM128032f3.m127906b() + ", Black)");
            C31802u.m128151d("PushPackageUtils", "finSuitablePushPackage" + c31717bM128032f3.m127901a() + "(" + c31717bM128032f3.m127906b() + ", Black)");
            return c31717bM128032f3;
        }
        C31802u.m128139a(applicationContext, "查找最优包为:" + c31717bM128032f3.m127901a() + "(" + c31717bM128032f3.m127906b() + ")");
        C31802u.m128151d("PushPackageUtils", "finSuitablePushPackage" + c31717bM128032f3.m127901a() + "(" + c31717bM128032f3.m127906b() + ")");
        return c31717bM128032f3;
    }

    /* renamed from: b */
    public static boolean m128027b(Context context) {
        ProviderInfo providerInfoResolveContentProvider;
        Boolean bool = f121624a;
        if (bool != null) {
            return bool.booleanValue();
        }
        String str = null;
        if (context != null && !TextUtils.isEmpty("com.vivo.push.sdk.service.SystemPushConfig") && (providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.vivo.push.sdk.service.SystemPushConfig", 128)) != null) {
            str = providerInfoResolveContentProvider.packageName;
        }
        boolean zEquals = "BCC35D4D3606F154F0402AB7634E8490C0B244C2675C3C6238986987024F0C02".equals(m128033g(context, str));
        f121624a = Boolean.valueOf(zEquals);
        return zEquals;
    }

    /* renamed from: c */
    private static C31717b m128028c(Context context) throws PackageManager.NameNotFoundException {
        String strM128022a = m128022a(context);
        ApplicationInfo applicationInfo = null;
        if (TextUtils.isEmpty(strM128022a)) {
            return null;
        }
        C31717b c31717b = new C31717b(strM128022a);
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(strM128022a, 128);
            if (packageInfo != null) {
                c31717b.m127902a(packageInfo.versionCode);
                c31717b.m127904a(packageInfo.versionName);
                applicationInfo = packageInfo.applicationInfo;
            }
            if (applicationInfo != null) {
                c31717b.m127903a(C31782ag.m128049a(context, strM128022a));
            }
            c31717b.m127905a(m128023a(context, c31717b.m127906b()));
            c31717b.m127907b(m128024a(context, strM128022a));
            return c31717b;
        } catch (Exception e11) {
            e11.printStackTrace();
            C31802u.m128144b("PushPackageUtils", "PackageManager NameNotFoundException is null", e11);
            return null;
        }
    }

    /* renamed from: d */
    public static boolean m128030d(Context context, String str) {
        return m128025a(context, str, "com.vivo.pushservice.action.RECEIVE");
    }

    /* renamed from: e */
    public static boolean m128031e(Context context, String str) {
        return m128025a(context, str, "com.vivo.pushservice.action.METHOD");
    }

    /* renamed from: f */
    private static C31717b m128032f(Context context, String str) throws PackageManager.NameNotFoundException {
        ApplicationInfo applicationInfo;
        if (!TextUtils.isEmpty(str) && (m128025a(context, str, "com.vivo.pushservice.action.METHOD") || m128025a(context, str, "com.vivo.pushservice.action.RECEIVE"))) {
            C31717b c31717b = new C31717b(str);
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 128);
                if (packageInfo != null) {
                    c31717b.m127902a(packageInfo.versionCode);
                    c31717b.m127904a(packageInfo.versionName);
                    applicationInfo = packageInfo.applicationInfo;
                } else {
                    applicationInfo = null;
                }
                if (applicationInfo != null) {
                    c31717b.m127903a(C31782ag.m128049a(context, str));
                }
                c31717b.m127907b(m128024a(context, str));
                c31717b.m127905a(m128023a(context, c31717b.m127906b()));
                return c31717b;
            } catch (Exception e11) {
                C31802u.m128135a("PushPackageUtils", "getPushPackageInfo exception: ", e11);
            }
        }
        return null;
    }

    /* renamed from: g */
    private static String m128033g(Context context, String str) {
        if (!TextUtils.isEmpty(str) && context != null) {
            try {
                Signature[] signatureArr = context.getPackageManager().getPackageInfo(str, 64).signatures;
                byte[] bArrDigest = MessageDigest.getInstance("SHA256").digest(signatureArr[0].toByteArray());
                StringBuffer stringBuffer = new StringBuffer();
                for (byte b11 : bArrDigest) {
                    String upperCase = Integer.toHexString(b11 & 255).toUpperCase(Locale.US);
                    if (upperCase.length() == 1) {
                        stringBuffer.append("0");
                    }
                    stringBuffer.append(upperCase);
                }
                return stringBuffer.toString();
            } catch (Exception e11) {
                C31802u.m128134a("PushPackageUtils", " getSignatureSHA exception ".concat(String.valueOf(e11)));
            }
        }
        return null;
    }

    /* renamed from: b */
    public static int m128026b(Context context, String str) {
        int i11 = m128025a(context, str, "com.vivo.pushservice.action.RECEIVE") ? 0 : -1;
        if (m128025a(context, str, "com.vivo.pushclient.action.RECEIVE")) {
            return 1;
        }
        return i11;
    }

    /* renamed from: c */
    public static boolean m128029c(Context context, String str) {
        return m128025a(context, str, "com.vivo.pushclient.action.RECEIVE");
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0125 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0106 A[Catch: Exception -> 0x010a, PHI: r5 r7
  0x0106: PHI (r5v3 java.lang.String) = (r5v4 java.lang.String), (r5v9 java.lang.String) binds: [B:88:0x011f, B:78:0x0104] A[DONT_GENERATE, DONT_INLINE]
  0x0106: PHI (r7v4 android.content.ContentProviderClient) = (r7v5 android.content.ContentProviderClient), (r7v7 android.content.ContentProviderClient) binds: [B:88:0x011f, B:78:0x0104] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #2 {Exception -> 0x010a, blocks: (B:75:0x00fd, B:77:0x0102, B:79:0x0106, B:85:0x0118, B:87:0x011d), top: B:104:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0118 A[Catch: Exception -> 0x010a, TRY_ENTER, TryCatch #2 {Exception -> 0x010a, blocks: (B:75:0x00fd, B:77:0x0102, B:79:0x0106, B:85:0x0118, B:87:0x011d), top: B:104:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x011d A[Catch: Exception -> 0x010a, TRY_LEAVE, TryCatch #2 {Exception -> 0x010a, blocks: (B:75:0x00fd, B:77:0x0102, B:79:0x0106, B:85:0x0118, B:87:0x011d), top: B:104:0x0017 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m128022a(Context context) {
        Throwable th2;
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        Exception exc;
        String string;
        int i11;
        Cursor cursorQuery;
        if (!TextUtils.isEmpty(f121625b)) {
            return f121625b;
        }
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
                            try {
                                C31802u.m128134a("PushPackageUtils", "client is null");
                                cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uri, null, null, null, null);
                            } catch (Exception e11) {
                                exc = e11;
                                string = null;
                                C31802u.m128135a("PushPackageUtils", "getSystemPush", exc);
                                if (cursor != null) {
                                }
                                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                                    C1286c.m1759a(contentProviderClientAcquireUnstableContentProviderClient);
                                }
                                return string;
                            }
                        } catch (Throwable th3) {
                            th2 = th3;
                            if (cursor != null) {
                                try {
                                    cursor.close();
                                } catch (Exception e12) {
                                    C31802u.m128135a("PushPackageUtils", "close", e12);
                                    throw th2;
                                }
                            }
                            if (contentProviderClientAcquireUnstableContentProviderClient == null && Build.VERSION.SDK_INT >= 24) {
                                C1286c.m1759a(contentProviderClientAcquireUnstableContentProviderClient);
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
                        } catch (Exception e13) {
                            exc = e13;
                            string = null;
                            cursor = cursorQuery;
                            C31802u.m128135a("PushPackageUtils", "getSystemPush", exc);
                            if (cursor != null) {
                            }
                            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                            }
                            return string;
                        }
                    } catch (Throwable th4) {
                        th2 = th4;
                        cursor = cursorQuery;
                        if (cursor != null) {
                        }
                        if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                            throw th2;
                        }
                        throw th2;
                    }
                }
            } catch (Exception e14) {
                C31802u.m128135a("PushPackageUtils", "close", e14);
            }
        } catch (Exception e15) {
            exc = e15;
            string = null;
            contentProviderClientAcquireUnstableContentProviderClient = null;
        } catch (Throwable th5) {
            th2 = th5;
            contentProviderClientAcquireUnstableContentProviderClient = null;
        }
        if (cursorQuery == null) {
            C31802u.m128134a("PushPackageUtils", "cursor is null");
            if (cursorQuery != null) {
                try {
                    cursorQuery.close();
                } catch (Exception e16) {
                    C31802u.m128135a("PushPackageUtils", "close", e16);
                }
            }
            if (contentProviderClientAcquireUnstableContentProviderClient != null && i11 >= 24) {
                C1286c.m1759a(contentProviderClientAcquireUnstableContentProviderClient);
            }
            return null;
        }
        boolean z11 = false;
        string = null;
        while (cursorQuery.moveToNext()) {
            try {
                if ("pushPkgName".equals(cursorQuery.getString(cursorQuery.getColumnIndex("name")))) {
                    string = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                } else if ("pushEnable".equals(cursorQuery.getString(cursorQuery.getColumnIndex("name")))) {
                    z11 = Boolean.parseBoolean(cursorQuery.getString(cursorQuery.getColumnIndex("value")));
                }
            } catch (Exception e17) {
                exc = e17;
                cursor = cursorQuery;
                C31802u.m128135a("PushPackageUtils", "getSystemPush", exc);
                if (cursor != null) {
                    cursor.close();
                }
                if (contentProviderClientAcquireUnstableContentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
                }
                return string;
            }
        }
        f121625b = string;
        if (TextUtils.isEmpty(string)) {
            try {
                cursorQuery.close();
                if (contentProviderClientAcquireUnstableContentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
                    C1286c.m1759a(contentProviderClientAcquireUnstableContentProviderClient);
                }
            } catch (Exception e18) {
                C31802u.m128135a("PushPackageUtils", "close", e18);
            }
            return null;
        }
        if (!z11) {
            try {
                cursorQuery.close();
                if (contentProviderClientAcquireUnstableContentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
                    C1286c.m1759a(contentProviderClientAcquireUnstableContentProviderClient);
                }
            } catch (Exception e19) {
                C31802u.m128135a("PushPackageUtils", "close", e19);
            }
            return null;
        }
        cursorQuery.close();
        if (contentProviderClientAcquireUnstableContentProviderClient != null && Build.VERSION.SDK_INT >= 24) {
            C1286c.m1759a(contentProviderClientAcquireUnstableContentProviderClient);
        }
        return string;
    }

    /* renamed from: a */
    public static boolean m128024a(Context context, String str) {
        ServiceInfo serviceInfo;
        if (!TextUtils.isEmpty(str) && context != null) {
            Intent intent = new Intent("com.vivo.pushservice.action.PUSH_SERVICE");
            intent.setPackage(str);
            PackageManager packageManager = context.getPackageManager();
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 576);
            if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                int size = listQueryIntentServices.size();
                boolean z11 = false;
                for (int i11 = 0; i11 < size; i11++) {
                    ResolveInfo resolveInfo = listQueryIntentServices.get(i11);
                    if (resolveInfo != null && (serviceInfo = resolveInfo.serviceInfo) != null) {
                        String str2 = serviceInfo.name;
                        boolean z12 = serviceInfo.exported;
                        if ("com.vivo.push.sdk.service.PushService".equals(str2) && z12) {
                            boolean z13 = resolveInfo.serviceInfo.enabled;
                            int componentEnabledSetting = packageManager.getComponentEnabledSetting(new ComponentName(str, "com.vivo.push.sdk.service.PushService"));
                            z11 = componentEnabledSetting == 1 || (componentEnabledSetting == 0 && z13);
                        }
                    }
                }
                return z11;
            }
            C31802u.m128134a("PushPackageUtils", "isEnablePush error: can not find push service.");
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m128023a(Context context, long j11) {
        InterfaceC31651d interfaceC31651dM127743a = C31649b.m127742a().m127743a(context);
        if (interfaceC31651dM127743a != null) {
            return interfaceC31651dM127743a.isInBlackList(j11);
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m128025a(Context context, String str, String str2) {
        List<ResolveInfo> listQueryBroadcastReceivers;
        Intent intent = new Intent(str2);
        intent.setPackage(str);
        try {
            listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 576);
        } catch (Exception unused) {
            listQueryBroadcastReceivers = null;
        }
        return listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0;
    }
}
