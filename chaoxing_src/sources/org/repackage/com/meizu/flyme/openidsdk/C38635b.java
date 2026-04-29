package org.repackage.com.meizu.flyme.openidsdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import p1096xr.C41468i;

/* renamed from: org.repackage.com.meizu.flyme.openidsdk.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
class C38635b {

    /* renamed from: e */
    private static volatile C38635b f141377e;

    /* renamed from: f */
    private static boolean f141378f;

    /* renamed from: h */
    private BroadcastReceiver f141384h;

    /* renamed from: a */
    OpenId f141379a = new OpenId("udid");

    /* renamed from: b */
    OpenId f141380b = new OpenId(C41468i.f150785a);

    /* renamed from: d */
    OpenId f141382d = new OpenId("vaid");

    /* renamed from: c */
    OpenId f141381c = new OpenId("aaid");

    /* renamed from: g */
    private SupportInfo f141383g = new SupportInfo();

    /* renamed from: b */
    private String m158208b(Context context, OpenId openId) throws Throwable {
        Exception exc;
        String str;
        Throwable th2;
        Cursor cursorQuery;
        String str2;
        String strValueOf;
        m158205a("queryId : " + openId.f141368c);
        Cursor cursor = null;
        str = null;
        str = null;
        String str3 = null;
        cursor = null;
        try {
            try {
                cursorQuery = context.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{openId.f141368c}, null);
            } catch (Throwable th3) {
                th2 = th3;
            }
        } catch (Exception e11) {
            exc = e11;
            str = null;
        }
        try {
            if (cursorQuery != null) {
                ValueData valueDataM158203a = m158203a(cursorQuery);
                str3 = valueDataM158203a.f141374a;
                openId.m158188a(str3);
                openId.m158187a(valueDataM158203a.f141376c);
                openId.m158186a(valueDataM158203a.f141375b);
                m158205a(openId.f141368c + " errorCode : " + openId.f141369d);
                if (valueDataM158203a.f141375b != 1000) {
                    m158210b(context);
                    if (!m158212a(context, false)) {
                        str2 = "not support, forceQuery isSupported: ";
                        strValueOf = String.valueOf(m158212a(context, true));
                        m158205a(str2.concat(strValueOf));
                    }
                }
            } else if (m158212a(context, false)) {
                str2 = "forceQuery isSupported : ";
                strValueOf = String.valueOf(m158212a(context, true));
                m158205a(str2.concat(strValueOf));
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return str3;
        } catch (Exception e12) {
            exc = e12;
            str = str3;
            cursor = cursorQuery;
            m158205a("queryId, Exception : " + exc.getMessage());
            if (cursor != null) {
                cursor.close();
            }
            return str;
        } catch (Throwable th4) {
            th2 = th4;
            cursor = cursorQuery;
            if (cursor == null) {
                throw th2;
            }
            cursor.close();
            throw th2;
        }
    }

    /* renamed from: a */
    public final String m158211a(Context context, OpenId openId) {
        String str;
        if (openId == null) {
            str = "getId, openId = null.";
        } else {
            if (openId.m158189a()) {
                return openId.f141367b;
            }
            if (m158212a(context, true)) {
                return m158208b(context, openId);
            }
            str = "getId, isSupported = false.";
        }
        m158205a(str);
        return null;
    }

    /* renamed from: a */
    private static String m158202a(PackageManager packageManager, String str) {
        ProviderInfo providerInfoResolveContentProvider;
        if (packageManager == null || (providerInfoResolveContentProvider = packageManager.resolveContentProvider(str, 0)) == null || (providerInfoResolveContentProvider.applicationInfo.flags & 1) == 0) {
            return null;
        }
        return providerInfoResolveContentProvider.packageName;
    }

    /* renamed from: b */
    private static String m158209b(PackageManager packageManager, String str) throws PackageManager.NameNotFoundException {
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
            if (packageInfo != null) {
                return packageInfo.versionName;
            }
            return null;
        } catch (Exception e11) {
            e11.printStackTrace();
            m158205a("getAppVersion, Exception : " + e11.getMessage());
            return null;
        }
    }

    private C38635b() {
    }

    /* renamed from: a */
    private static ValueData m158203a(Cursor cursor) {
        ValueData valueData = new ValueData(null, 0);
        if (cursor == null) {
            m158205a("parseValue fail, cursor is null.");
            return valueData;
        }
        if (cursor.isClosed()) {
            m158205a("parseValue fail, cursor is closed.");
            return valueData;
        }
        cursor.moveToFirst();
        int columnIndex = cursor.getColumnIndex("value");
        if (columnIndex >= 0) {
            valueData.f141374a = cursor.getString(columnIndex);
        } else {
            m158205a("parseValue fail, index < 0.");
        }
        int columnIndex2 = cursor.getColumnIndex("code");
        if (columnIndex2 >= 0) {
            valueData.f141375b = cursor.getInt(columnIndex2);
        } else {
            m158205a("parseCode fail, index < 0.");
        }
        int columnIndex3 = cursor.getColumnIndex("expired");
        if (columnIndex3 >= 0) {
            valueData.f141376c = cursor.getLong(columnIndex3);
            return valueData;
        }
        m158205a("parseExpired fail, index < 0.");
        return valueData;
    }

    /* renamed from: b */
    private synchronized void m158210b(Context context) {
        if (this.f141384h != null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.meizu.flyme.openid.ACTION_OPEN_ID_CHANGE");
        C38634a c38634a = new C38634a();
        this.f141384h = c38634a;
        context.registerReceiver(c38634a, intentFilter, "com.meizu.flyme.openid.permission.OPEN_ID_CHANGE", null);
    }

    /* renamed from: a */
    public static final C38635b m158204a() {
        if (f141377e == null) {
            synchronized (C38635b.class) {
                try {
                    if (f141377e == null) {
                        f141377e = new C38635b();
                    }
                } finally {
                }
            }
        }
        return f141377e;
    }

    /* renamed from: a */
    public static void m158205a(String str) {
        if (f141378f) {
            Log.d("OpenIdManager", str);
        }
    }

    /* renamed from: a */
    public static void m158206a(boolean z11) {
        f141378f = z11;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m158207a(Context context) {
        boolean z11;
        m158205a("querySupport version : 1.0.8");
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = context.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{"supported"}, null);
            } catch (Exception e11) {
                m158205a("querySupport, Exception : " + e11.getMessage());
                if (cursorQuery != null) {
                }
            }
            if (cursorQuery == null) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return false;
            }
            ValueData valueDataM158203a = m158203a(cursorQuery);
            if (1000 == valueDataM158203a.f141375b) {
                z11 = "0".equals(valueDataM158203a.f141374a);
            }
            cursorQuery.close();
            return z11;
        } finally {
        }
    }

    /* renamed from: a */
    public final boolean m158212a(Context context, boolean z11) throws PackageManager.NameNotFoundException {
        if (this.f141383g.m158198a() && !z11) {
            return this.f141383g.m158201b();
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            return false;
        }
        String strM158202a = m158202a(packageManager, "com.meizu.flyme.openidsdk");
        if (TextUtils.isEmpty(strM158202a)) {
            return false;
        }
        String strM158209b = m158209b(packageManager, strM158202a);
        if (this.f141383g.m158198a() && this.f141383g.m158199a(strM158209b)) {
            m158205a("use same version cache, safeVersion : ".concat(String.valueOf(strM158209b)));
            return this.f141383g.m158201b();
        }
        this.f141383g.m158200b(strM158209b);
        boolean zM158207a = m158207a(context);
        m158205a("query support, result : ".concat(String.valueOf(zM158207a)));
        this.f141383g.m158197a(zM158207a);
        return zM158207a;
    }
}
