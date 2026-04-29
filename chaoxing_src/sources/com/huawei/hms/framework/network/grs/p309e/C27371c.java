package com.huawei.hms.framework.network.grs.p309e;

import android.content.Context;
import android.content.pm.PackageManager;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.PLSharedPreferences;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.framework.network.grs.e.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27371c {

    /* renamed from: b */
    private static final String f103078b = "c";

    /* renamed from: c */
    private static final Map<String, PLSharedPreferences> f103079c = new ConcurrentHashMap(16);

    /* renamed from: a */
    private final PLSharedPreferences f103080a;

    /* renamed from: a */
    public String m109946a(String str, String str2) {
        String string;
        PLSharedPreferences pLSharedPreferences = this.f103080a;
        if (pLSharedPreferences == null) {
            return str2;
        }
        synchronized (pLSharedPreferences) {
            string = this.f103080a.getString(str, str2);
        }
        return string;
    }

    /* renamed from: b */
    public void m109949b() {
        PLSharedPreferences pLSharedPreferences = this.f103080a;
        if (pLSharedPreferences == null) {
            return;
        }
        synchronized (pLSharedPreferences) {
            this.f103080a.clear();
        }
    }

    /* renamed from: a */
    public Map<String, ?> m109947a() {
        Map<String, ?> all;
        PLSharedPreferences pLSharedPreferences = this.f103080a;
        if (pLSharedPreferences == null) {
            return new HashMap();
        }
        synchronized (pLSharedPreferences) {
            all = this.f103080a.getAll();
        }
        return all;
    }

    /* renamed from: b */
    public void m109950b(String str, String str2) {
        PLSharedPreferences pLSharedPreferences = this.f103080a;
        if (pLSharedPreferences == null) {
            return;
        }
        synchronized (pLSharedPreferences) {
            this.f103080a.putString(str, str2);
        }
    }

    public C27371c(Context context, String str) {
        String packageName = context.getPackageName();
        Logger.m109874d(f103078b, "get pkgname from context is{%s}", packageName);
        Map<String, PLSharedPreferences> map = f103079c;
        if (map.containsKey(str + packageName)) {
            this.f103080a = map.get(str + packageName);
        } else {
            PLSharedPreferences pLSharedPreferences = new PLSharedPreferences(context, str + packageName);
            this.f103080a = pLSharedPreferences;
            map.put(str + packageName, pLSharedPreferences);
        }
        m109945a(context);
    }

    /* renamed from: a */
    private void m109945a(Context context) {
        String str = f103078b;
        Logger.m109878i(str, "ContextHolder.getAppContext() from GRS is:" + ContextHolder.getAppContext());
        if (ContextHolder.getAppContext() != null) {
            context = ContextHolder.getAppContext();
        }
        try {
            String string = Long.toString(context.getPackageManager().getPackageInfo(context.getPackageName(), 16384).versionCode);
            String strM109946a = m109946a("version", "");
            if (string.equals(strM109946a)) {
                return;
            }
            Logger.m109879i(str, "app version changed! old version{%s} and new version{%s}", strM109946a, string);
            m109949b();
            m109950b("version", string);
        } catch (PackageManager.NameNotFoundException unused) {
            Logger.m109882w(f103078b, "get app version failed and catch NameNotFoundException");
        }
    }

    /* renamed from: a */
    public void m109948a(String str) {
        PLSharedPreferences pLSharedPreferences = this.f103080a;
        if (pLSharedPreferences == null) {
            return;
        }
        synchronized (pLSharedPreferences) {
            this.f103080a.remove(str);
        }
    }
}
