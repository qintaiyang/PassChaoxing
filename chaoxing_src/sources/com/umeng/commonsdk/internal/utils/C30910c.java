package com.umeng.commonsdk.internal.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.C30901a;
import com.umeng.commonsdk.internal.C30902b;
import com.umeng.commonsdk.internal.crash.UMCrashManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.internal.utils.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30910c {

    /* renamed from: a */
    private static final String f119090a = "BatteryUtils";

    /* renamed from: b */
    private static boolean f119091b;

    /* renamed from: c */
    private static Context f119092c;

    /* renamed from: d */
    private BroadcastReceiver f119093d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.commonsdk.internal.utils.c$a */
    public static class a {

        /* renamed from: a */
        private static final C30910c f119095a = new C30910c();

        private a() {
        }
    }

    /* renamed from: a */
    public static C30910c m126043a(Context context) {
        if (f119092c == null && context != null) {
            f119092c = context.getApplicationContext();
        }
        return a.f119095a;
    }

    /* renamed from: b */
    public synchronized void m126046b() {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
            f119092c.registerReceiver(this.f119093d, intentFilter);
            f119091b = true;
        } finally {
        }
    }

    /* renamed from: c */
    public synchronized void m126047c() {
        try {
            f119092c.unregisterReceiver(this.f119093d);
            f119091b = false;
        } finally {
        }
    }

    private C30910c() {
        this.f119093d = new BroadcastReceiver() { // from class: com.umeng.commonsdk.internal.utils.c.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                try {
                    if (intent.getAction().equals("android.intent.action.BATTERY_CHANGED")) {
                        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "ACTION_BATTERY_CHANGED：battery info cc.");
                        int i11 = 0;
                        int intExtra = intent.getIntExtra("level", 0);
                        int intExtra2 = intent.getIntExtra("voltage", 0);
                        int intExtra3 = intent.getIntExtra("temperature", 0);
                        int intExtra4 = intent.getIntExtra("status", 0);
                        int i12 = -1;
                        if (intExtra4 != 1) {
                            if (intExtra4 != 2) {
                                if (intExtra4 != 4) {
                                    if (intExtra4 == 5) {
                                        i12 = 2;
                                    }
                                } else {
                                    i12 = 0;
                                }
                            } else {
                                i12 = 1;
                            }
                        }
                        int intExtra5 = intent.getIntExtra("plugged", 0);
                        if (intExtra5 != 1) {
                            if (intExtra5 == 2) {
                                i11 = 2;
                            }
                        } else {
                            i11 = 1;
                        }
                        C30909b c30909b = new C30909b();
                        c30909b.f119084a = intExtra;
                        c30909b.f119085b = intExtra2;
                        c30909b.f119087d = i12;
                        c30909b.f119086c = intExtra3;
                        c30909b.f119088e = i11;
                        c30909b.f119089f = System.currentTimeMillis();
                        UMWorkDispatch.sendEvent(context, C30901a.f119039h, C30902b.m125986a(C30910c.f119092c).m125987a(), c30909b);
                        C30910c.this.m126047c();
                    }
                } catch (Throwable th2) {
                    UMCrashManager.reportCrash(C30910c.f119092c, th2);
                }
            }
        };
    }

    /* renamed from: a */
    public synchronized boolean m126045a() {
        return f119091b;
    }
}
