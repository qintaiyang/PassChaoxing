package com.chaoxing.mobile.activity;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p540e9.SharedPreferencesC32779b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class PrivacyPolicyHelper {

    /* renamed from: a */
    public static final String f26884a = "https://homewh.chaoxing.com/agree/privacyPolicy?appId=1000";

    /* renamed from: b */
    public static final String f26885b = "https://homewh.chaoxing.com/agree/agreement?appId=1000&type=2";

    /* renamed from: c */
    public static final String f26886c = "https://homewh.chaoxing.com/agree/agreement?appId=1000&type=7";

    /* renamed from: d */
    public static final String f26887d = "https://homewh.chaoxing.com/agree/agreement?appId=1000&type=4";

    /* renamed from: e */
    public static final String f26888e = "https://fe.chaoxing.com/front/privacyInfo/infoList.html";

    /* renamed from: f */
    public static final String f26889f = "https://homewh.chaoxing.com/agree/agreement?appId=1000&type=6";

    /* renamed from: g */
    public static final String f26890g = "study_privacy_policy";

    /* renamed from: h */
    public static final String f26891h = "accepted";

    /* renamed from: i */
    public static final String f26892i = "privacy_policy_version";

    /* renamed from: j */
    public static List<InterfaceC8254e> f26893j = new ArrayList();

    /* renamed from: b */
    public static void m31545b(LifecycleOwner owner, final InterfaceC8254e listener) {
        f26893j.add(listener);
        if (owner != null) {
            owner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: com.chaoxing.mobile.activity.PrivacyPolicyHelper.1
                @Override // androidx.lifecycle.LifecycleEventObserver
                public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        PrivacyPolicyHelper.f26893j.remove(listener);
                    }
                }
            });
        }
    }

    /* renamed from: c */
    public static void m31546c(Context context) {
        SharedPreferencesC32779b.m133260k(context, f26890g).edit().putBoolean(f26891h, false).apply();
    }

    @Nullable
    /* renamed from: d */
    public static String m31547d(@NonNull Context context) {
        return SharedPreferencesC32779b.m133260k(context, f26890g).getString(f26892i, null);
    }

    /* renamed from: e */
    public static boolean m31548e(Context context) {
        return SharedPreferencesC32779b.m133260k(context, f26890g).getBoolean(f26891h, false);
    }

    /* renamed from: f */
    public static void m31549f() {
        Iterator<InterfaceC8254e> it = f26893j.iterator();
        while (it.hasNext()) {
            try {
                it.next().mo31482b();
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    /* renamed from: g */
    public static void m31550g() {
        Iterator<InterfaceC8254e> it = f26893j.iterator();
        while (it.hasNext()) {
            try {
                it.next().mo31483c();
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    /* renamed from: h */
    public static void m31551h() {
        Iterator<InterfaceC8254e> it = f26893j.iterator();
        while (it.hasNext()) {
            try {
                it.next().mo31481a();
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    /* renamed from: i */
    public static void m31552i(InterfaceC8254e listener) {
        f26893j.remove(listener);
    }

    /* renamed from: j */
    public static void m31553j(Context context) {
        SharedPreferencesC32779b.m133260k(context, f26890g).edit().putBoolean(f26891h, true).apply();
    }

    /* renamed from: k */
    public static void m31554k(@NonNull Context context, @Nullable String version) {
        SharedPreferencesC32779b.m133260k(context, f26890g).edit().putString(f26892i, version).apply();
    }
}
