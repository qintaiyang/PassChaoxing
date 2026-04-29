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
import xcrash.TombstoneParser;

/* renamed from: org.repackage.com.meizu.flyme.openidsdk.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
class C6383b {

    /* renamed from: e */
    private static volatile C6383b f19590e;

    /* renamed from: f */
    private static boolean f19591f;

    /* renamed from: h */
    private BroadcastReceiver f19597h;

    /* renamed from: a */
    OpenId f19592a = new OpenId("udid");

    /* renamed from: b */
    OpenId f19593b = new OpenId("oaid");

    /* renamed from: d */
    OpenId f19595d = new OpenId("vaid");

    /* renamed from: c */
    OpenId f19594c = new OpenId("aaid");

    /* renamed from: g */
    private SupportInfo f19596g = new SupportInfo();

    /* renamed from: b */
    private String m21220b(Context context, OpenId openId) throws Throwable {
        Exception exc;
        String str;
        Throwable th;
        Cursor cursorQuery;
        String str2;
        String strValueOf;
        m21217a("queryId : " + openId.f19581c);
        Cursor cursor = null;
        str = null;
        str = null;
        String str3 = null;
        cursor = null;
        try {
            try {
                cursorQuery = context.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{openId.f19581c}, null);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e10) {
            exc = e10;
            str = null;
        }
        try {
            if (cursorQuery != null) {
                ValueData valueDataM21215a = m21215a(cursorQuery);
                str3 = valueDataM21215a.f19587a;
                openId.m21200a(str3);
                openId.m21199a(valueDataM21215a.f19589c);
                openId.m21198a(valueDataM21215a.f19588b);
                m21217a(openId.f19581c + " errorCode : " + openId.f19582d);
                if (valueDataM21215a.f19588b != 1000) {
                    m21222b(context);
                    if (!m21224a(context, false)) {
                        str2 = "not support, forceQuery isSupported: ";
                        strValueOf = String.valueOf(m21224a(context, true));
                        m21217a(str2.concat(strValueOf));
                    }
                }
            } else if (m21224a(context, false)) {
                str2 = "forceQuery isSupported : ";
                strValueOf = String.valueOf(m21224a(context, true));
                m21217a(str2.concat(strValueOf));
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return str3;
        } catch (Exception e11) {
            exc = e11;
            str = str3;
            cursor = cursorQuery;
            m21217a("queryId, Exception : " + exc.getMessage());
            if (cursor != null) {
                cursor.close();
            }
            return str;
        } catch (Throwable th3) {
            th = th3;
            cursor = cursorQuery;
            if (cursor == null) {
                throw th;
            }
            cursor.close();
            throw th;
        }
    }

    /* renamed from: a */
    public final String m21223a(Context context, OpenId openId) {
        String str;
        if (openId == null) {
            str = "getId, openId = null.";
        } else {
            if (openId.m21201a()) {
                return openId.f19580b;
            }
            if (m21224a(context, true)) {
                return m21220b(context, openId);
            }
            str = "getId, isSupported = false.";
        }
        m21217a(str);
        return null;
    }

    /* renamed from: a */
    private static String m21214a(PackageManager packageManager, String str) {
        ProviderInfo providerInfoResolveContentProvider;
        if (packageManager == null || (providerInfoResolveContentProvider = packageManager.resolveContentProvider(str, 0)) == null || (providerInfoResolveContentProvider.applicationInfo.flags & 1) == 0) {
            return null;
        }
        return providerInfoResolveContentProvider.packageName;
    }

    /* renamed from: b */
    private static String m21221b(PackageManager packageManager, String str) throws PackageManager.NameNotFoundException {
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 0);
            if (packageInfo != null) {
                return packageInfo.versionName;
            }
            return null;
        } catch (Exception e10) {
            e10.printStackTrace();
            m21217a("getAppVersion, Exception : " + e10.getMessage());
            return null;
        }
    }

    private C6383b() {
    }

    /* renamed from: a */
    private static ValueData m21215a(Cursor cursor) {
        ValueData valueData = new ValueData(null, 0);
        if (cursor == null) {
            m21217a("parseValue fail, cursor is null.");
            return valueData;
        }
        if (cursor.isClosed()) {
            m21217a("parseValue fail, cursor is closed.");
            return valueData;
        }
        cursor.moveToFirst();
        int columnIndex = cursor.getColumnIndex("value");
        if (columnIndex >= 0) {
            valueData.f19587a = cursor.getString(columnIndex);
        } else {
            m21217a("parseValue fail, index < 0.");
        }
        int columnIndex2 = cursor.getColumnIndex(TombstoneParser.f24050v);
        if (columnIndex2 >= 0) {
            valueData.f19588b = cursor.getInt(columnIndex2);
        } else {
            m21217a("parseCode fail, index < 0.");
        }
        int columnIndex3 = cursor.getColumnIndex("expired");
        if (columnIndex3 >= 0) {
            valueData.f19589c = cursor.getLong(columnIndex3);
            return valueData;
        }
        m21217a("parseExpired fail, index < 0.");
        return valueData;
    }

    /* renamed from: b */
    private synchronized void m21222b(Context context) {
        if (this.f19597h != null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.meizu.flyme.openid.ACTION_OPEN_ID_CHANGE");
        C6382a c6382a = new C6382a();
        this.f19597h = c6382a;
        context.registerReceiver(c6382a, intentFilter, "com.meizu.flyme.openid.permission.OPEN_ID_CHANGE", null);
    }

    /* renamed from: a */
    public static final C6383b m21216a() {
        if (f19590e == null) {
            synchronized (C6383b.class) {
                try {
                    if (f19590e == null) {
                        f19590e = new C6383b();
                    }
                } finally {
                }
            }
        }
        return f19590e;
    }

    /* renamed from: a */
    public static void m21217a(String str) {
        if (f19591f) {
            Log.d("OpenIdManager", str);
        }
    }

    /* renamed from: a */
    public static void m21218a(boolean z9) {
        f19591f = z9;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m21219a(Context context) {
        boolean z9;
        m21217a("querySupport version : 1.0.8");
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = context.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{"supported"}, null);
            } catch (Exception e10) {
                m21217a("querySupport, Exception : " + e10.getMessage());
                if (cursorQuery != null) {
                }
            }
            if (cursorQuery == null) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return false;
            }
            ValueData valueDataM21215a = m21215a(cursorQuery);
            if (1000 == valueDataM21215a.f19588b) {
                z9 = "0".equals(valueDataM21215a.f19587a);
            }
            cursorQuery.close();
            return z9;
        } finally {
        }
    }

    /* renamed from: a */
    public final boolean m21224a(Context context, boolean z9) throws PackageManager.NameNotFoundException {
        if (this.f19596g.m21210a() && !z9) {
            return this.f19596g.m21213b();
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            return false;
        }
        String strM21214a = m21214a(packageManager, "com.meizu.flyme.openidsdk");
        if (TextUtils.isEmpty(strM21214a)) {
            return false;
        }
        String strM21221b = m21221b(packageManager, strM21214a);
        if (this.f19596g.m21210a() && this.f19596g.m21211a(strM21221b)) {
            m21217a("use same version cache, safeVersion : ".concat(String.valueOf(strM21221b)));
            return this.f19596g.m21213b();
        }
        this.f19596g.m21212b(strM21221b);
        boolean zM21219a = m21219a(context);
        m21217a("query support, result : ".concat(String.valueOf(zM21219a)));
        this.f19596g.m21209a(zM21219a);
        return zM21219a;
    }
}
