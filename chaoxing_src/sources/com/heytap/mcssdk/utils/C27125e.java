package com.heytap.mcssdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.chaoxing.mobile.chat.util.C10021j;
import com.heytap.mcssdk.PushService;

/* renamed from: com.heytap.mcssdk.utils.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27125e {

    /* renamed from: a */
    private static final String f102167a = "shared_msg_sdk";

    /* renamed from: b */
    private static final String f102168b = "hasDefaultChannelCreated";

    /* renamed from: c */
    private static final String f102169c = "decryptTag";

    /* renamed from: d */
    private Context f102170d;

    /* renamed from: e */
    private SharedPreferences f102171e;

    /* renamed from: f */
    private Object f102172f;

    private C27125e() {
        this.f102172f = new Object();
        Context context = PushService.getInstance().getContext();
        if (context != null) {
            this.f102170d = m109201a(context);
        }
        Context context2 = this.f102170d;
        if (context2 != null) {
            this.f102171e = context2.getSharedPreferences(f102167a, 0);
        }
    }

    /* renamed from: a */
    private Context m109201a(Context context) {
        boolean zM109164a = C27121a.m109164a();
        C27124d.m109179b("fbeVersion is " + zM109164a);
        return (!zM109164a || Build.VERSION.SDK_INT < 24) ? context.getApplicationContext() : context.createDeviceProtectedStorageContext();
    }

    /* renamed from: com.heytap.mcssdk.utils.e$a */
    public static class a {

        /* renamed from: a */
        static C27125e f102173a = new C27125e();

        private a() {
        }
    }

    /* renamed from: c */
    public static C27125e m109202c() {
        return a.f102173a;
    }

    /* renamed from: d */
    private SharedPreferences m109203d() {
        SharedPreferences sharedPreferences;
        Context context;
        SharedPreferences sharedPreferences2 = this.f102171e;
        if (sharedPreferences2 != null) {
            return sharedPreferences2;
        }
        synchronized (this.f102172f) {
            sharedPreferences = this.f102171e;
            if (sharedPreferences == null && (context = this.f102170d) != null) {
                sharedPreferences = context.getSharedPreferences(f102167a, 0);
                this.f102171e = sharedPreferences;
            }
        }
        return sharedPreferences;
    }

    /* renamed from: a */
    public void m109204a(String str) {
        SharedPreferences sharedPreferencesM109203d = m109203d();
        if (sharedPreferencesM109203d != null) {
            sharedPreferencesM109203d.edit().putString(f102169c, str).commit();
        }
    }

    /* renamed from: a */
    public void m109205a(boolean z11) {
        SharedPreferences sharedPreferencesM109203d = m109203d();
        if (sharedPreferencesM109203d != null) {
            sharedPreferencesM109203d.edit().putBoolean(f102168b, z11).commit();
        }
    }

    /* renamed from: b */
    public String m109207b() {
        SharedPreferences sharedPreferencesM109203d = m109203d();
        if (sharedPreferencesM109203d == null) {
            return C10021j.f33519d;
        }
        return sharedPreferencesM109203d.getString(f102169c, C10021j.f33519d);
    }

    /* renamed from: a */
    public boolean m109206a() {
        SharedPreferences sharedPreferencesM109203d = m109203d();
        if (sharedPreferencesM109203d != null) {
            return sharedPreferencesM109203d.getBoolean(f102168b, false);
        }
        return false;
    }
}
