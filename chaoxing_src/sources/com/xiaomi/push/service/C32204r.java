package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.push.C31897bb;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32204r {

    /* renamed from: a */
    private static C32204r f124185a;

    /* renamed from: a */
    private Context f124186a;

    /* renamed from: a */
    private List<String> f124187a = new ArrayList();

    /* renamed from: b */
    private final List<String> f124188b = new ArrayList();

    /* renamed from: c */
    private final List<String> f124189c = new ArrayList();

    /* renamed from: a */
    public static C32204r m131107a(Context context) {
        if (f124185a == null) {
            f124185a = new C32204r(context);
        }
        return f124185a;
    }

    /* renamed from: b */
    public boolean m131111b(String str) {
        boolean zContains;
        synchronized (this.f124188b) {
            zContains = this.f124188b.contains(str);
        }
        return zContains;
    }

    /* renamed from: c */
    public boolean m131113c(String str) {
        boolean zContains;
        synchronized (this.f124189c) {
            zContains = this.f124189c.contains(str);
        }
        return zContains;
    }

    /* renamed from: d */
    public void m131114d(String str) {
        synchronized (this.f124187a) {
            try {
                if (this.f124187a.contains(str)) {
                    this.f124187a.remove(str);
                    this.f124186a.getSharedPreferences("mipush_app_info", 0).edit().putString("unregistered_pkg_names", C31897bb.m128762a(this.f124187a, ",")).commit();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: e */
    public void m131115e(String str) {
        synchronized (this.f124188b) {
            try {
                if (this.f124188b.contains(str)) {
                    this.f124188b.remove(str);
                    this.f124186a.getSharedPreferences("mipush_app_info", 0).edit().putString("disable_push_pkg_names", C31897bb.m128762a(this.f124188b, ",")).commit();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: f */
    public void m131116f(String str) {
        synchronized (this.f124189c) {
            try {
                if (this.f124189c.contains(str)) {
                    this.f124189c.remove(str);
                    this.f124186a.getSharedPreferences("mipush_app_info", 0).edit().putString("disable_push_pkg_names_cache", C31897bb.m128762a(this.f124189c, ",")).commit();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private C32204r(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f124186a = applicationContext;
        if (applicationContext == null) {
            this.f124186a = context;
        }
        SharedPreferences sharedPreferences = this.f124186a.getSharedPreferences("mipush_app_info", 0);
        for (String str : sharedPreferences.getString("unregistered_pkg_names", "").split(",")) {
            if (TextUtils.isEmpty(str)) {
                this.f124187a.add(str);
            }
        }
        for (String str2 : sharedPreferences.getString("disable_push_pkg_names", "").split(",")) {
            if (!TextUtils.isEmpty(str2)) {
                this.f124188b.add(str2);
            }
        }
        for (String str3 : sharedPreferences.getString("disable_push_pkg_names_cache", "").split(",")) {
            if (!TextUtils.isEmpty(str3)) {
                this.f124189c.add(str3);
            }
        }
    }

    /* renamed from: a */
    public boolean m131109a(String str) {
        boolean zContains;
        synchronized (this.f124187a) {
            zContains = this.f124187a.contains(str);
        }
        return zContains;
    }

    /* renamed from: b */
    public void m131110b(String str) {
        synchronized (this.f124188b) {
            try {
                if (!this.f124188b.contains(str)) {
                    this.f124188b.add(str);
                    this.f124186a.getSharedPreferences("mipush_app_info", 0).edit().putString("disable_push_pkg_names", C31897bb.m128762a(this.f124188b, ",")).commit();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: c */
    public void m131112c(String str) {
        synchronized (this.f124189c) {
            try {
                if (!this.f124189c.contains(str)) {
                    this.f124189c.add(str);
                    this.f124186a.getSharedPreferences("mipush_app_info", 0).edit().putString("disable_push_pkg_names_cache", C31897bb.m128762a(this.f124189c, ",")).commit();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public void m131108a(String str) {
        synchronized (this.f124187a) {
            try {
                if (!this.f124187a.contains(str)) {
                    this.f124187a.add(str);
                    this.f124186a.getSharedPreferences("mipush_app_info", 0).edit().putString("unregistered_pkg_names", C31897bb.m128762a(this.f124187a, ",")).commit();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
