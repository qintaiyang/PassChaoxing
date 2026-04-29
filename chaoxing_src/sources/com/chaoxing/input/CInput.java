package com.chaoxing.input;

import ad.C0128f;
import android.app.ActivityManager;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.C1715c;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p682jd.C35136b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CInput {

    /* renamed from: b */
    public static CInput f24559b;

    /* renamed from: c */
    public static final Map<LifecycleOwner, InterfaceC7618g> f24560c = new HashMap();

    /* renamed from: a */
    public Context f24561a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.input.CInput$a */
    public class ComponentCallbacksC7609a implements ComponentCallbacks {
        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(@NonNull Configuration configuration) {
            C7636j.m28743l().m28758r(configuration);
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }
    }

    /* renamed from: b */
    public static void m28630b(LifecycleOwner lifecycleOwner, InterfaceC7618g interfaceC7618g) {
        if (lifecycleOwner == null || lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        lifecycleOwner.getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: com.chaoxing.input.CInput.2
            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner2) {
                C1715c.m2023a(this, lifecycleOwner2);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onDestroy(@NonNull LifecycleOwner lifecycleOwner2) {
                lifecycleOwner2.getLifecycle().removeObserver(this);
                CInput.f24560c.remove(lifecycleOwner2);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onPause(LifecycleOwner lifecycleOwner2) {
                C1715c.m2025c(this, lifecycleOwner2);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onResume(LifecycleOwner lifecycleOwner2) {
                C1715c.m2026d(this, lifecycleOwner2);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner2) {
                C1715c.m2027e(this, lifecycleOwner2);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner2) {
                C1715c.m2028f(this, lifecycleOwner2);
            }
        });
        f24560c.put(lifecycleOwner, interfaceC7618g);
    }

    /* renamed from: c */
    public static void m28631c(Context context, View view) {
        InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    /* renamed from: d */
    public static InterfaceC7613b m28632d(AppCompatActivity appCompatActivity, InterfaceC7614c interfaceC7614c) {
        return new C7620i(appCompatActivity, interfaceC7614c);
    }

    /* renamed from: f */
    public static CInput m28633f() {
        return f24559b;
    }

    /* renamed from: h */
    public static boolean m28635h() {
        Object objM139318e = C35136b.m139318e("enable_input", Boolean.TRUE);
        if (objM139318e != null) {
            return ((Boolean) objM139318e).booleanValue();
        }
        return false;
    }

    /* renamed from: l */
    public static void m28639l() {
        Iterator<LifecycleOwner> it = f24560c.keySet().iterator();
        while (it.hasNext()) {
            InterfaceC7618g interfaceC7618g = f24560c.get(it.next());
            if (interfaceC7618g != null) {
                interfaceC7618g.mo28655a();
            }
        }
    }

    /* renamed from: m */
    public static void m28640m() {
        Iterator<LifecycleOwner> it = f24560c.keySet().iterator();
        while (it.hasNext()) {
            InterfaceC7618g interfaceC7618g = f24560c.get(it.next());
            if (interfaceC7618g != null) {
                interfaceC7618g.onInitSuccess();
            }
        }
    }

    /* renamed from: n */
    public static void m28641n(boolean z11) {
        C35136b.m139322i("enable_input", Boolean.valueOf(z11));
    }

    /* renamed from: o */
    public static void m28642o(Context context, boolean z11) {
        f24559b = new CInput(context);
        C0128f.m630k(context, z11);
        context.getApplicationContext().registerComponentCallbacks(new ComponentCallbacksC7609a());
    }

    /* renamed from: e */
    public Context m28644e() {
        return this.f24561a;
    }

    public CInput(Context context) {
        this.f24561a = context.getApplicationContext();
    }

    /* renamed from: g */
    public static boolean m28634g() {
        return C0128f.m628i();
    }

    /* renamed from: i */
    public static boolean m28636i() {
        return C0128f.m629j();
    }

    /* renamed from: j */
    public static boolean m28637j(Context context) {
        int iMyPid = Process.myPid();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
            if (runningAppProcessInfo.pid == iMyPid) {
                return TextUtils.equals(context.getApplicationInfo().packageName, runningAppProcessInfo.processName);
            }
        }
        return false;
    }

    /* renamed from: k */
    public static boolean m28638k() {
        if (C0128f.m628i() && C0128f.m629j()) {
            return true;
        }
        return false;
    }

    /* renamed from: p */
    public static void m28643p() {
        C0128f.m631l();
    }
}
