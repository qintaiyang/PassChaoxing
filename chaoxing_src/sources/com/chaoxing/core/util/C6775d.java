package com.chaoxing.core.util;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.core.util.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6775d {

    /* renamed from: e */
    public static boolean f21000e;

    /* renamed from: f */
    public static boolean f21001f;

    /* renamed from: g */
    public static C6775d f21002g;

    /* renamed from: a */
    public boolean f21003a = false;

    /* renamed from: b */
    public ActivityManager f21004b;

    /* renamed from: c */
    public KeyguardManager f21005c;

    /* renamed from: d */
    public Context f21006d;

    /* renamed from: a */
    public static C6775d m24675a(Context context) {
        C6775d c6775d;
        synchronized (C6775d.class) {
            try {
                if (f21002g == null) {
                    f21002g = new C6775d(context);
                }
                c6775d = f21002g;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c6775d;
    }

    /* renamed from: b */
    public final boolean m24676b() throws SecurityException {
        boolean zM24677c;
        int i11;
        if (f21001f) {
            zM24677c = m24677c();
        } else {
            String packageName = this.f21006d.getPackageName();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = this.f21004b.getRunningAppProcesses();
            if (runningAppProcesses == null) {
                return false;
            }
            boolean z11 = true;
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.processName.equals(packageName) && ((i11 = runningAppProcessInfo.importance) == 100 || i11 == 200 || this.f21005c.inKeyguardRestrictedInputMode())) {
                    return true;
                }
                if (z11 && runningAppProcessInfo.importance == 100) {
                    z11 = false;
                }
            }
            if (!z11) {
                return false;
            }
            f21001f = true;
            zM24677c = m24677c();
        }
        return !zM24677c;
    }

    /* renamed from: c */
    public boolean m24677c() throws SecurityException {
        List<ActivityManager.RunningTaskInfo> runningTasks = this.f21004b.getRunningTasks(1);
        return (runningTasks.isEmpty() || runningTasks.get(0).topActivity.getPackageName().equals(this.f21006d.getPackageName())) ? false : true;
    }

    /* renamed from: d */
    public void m24678d() {
        if (this.f21003a) {
            return;
        }
        this.f21004b = (ActivityManager) this.f21006d.getSystemService("activity");
        this.f21005c = (KeyguardManager) this.f21006d.getSystemService("keyguard");
        this.f21003a = true;
    }

    /* renamed from: e */
    public void m24679e() {
        if (!f21000e || f21002g == null) {
            return;
        }
        f21000e = false;
        Intent intent = new Intent(C6774c.f20998c);
        if (!Activity.class.isInstance(this.f21006d)) {
            intent.addFlags(268435456);
        }
        this.f21006d.sendBroadcast(intent);
    }

    /* renamed from: f */
    public void m24680f() {
        if (f21002g == null || m24676b()) {
            return;
        }
        f21000e = true;
        this.f21006d.sendBroadcast(new Intent(C6774c.f20999d));
    }

    public C6775d(Context context) {
        this.f21006d = context;
    }
}
