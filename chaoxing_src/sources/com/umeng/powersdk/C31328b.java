package com.umeng.powersdk;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* renamed from: com.umeng.powersdk.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31328b {

    /* renamed from: a */
    private static Context f120465a;

    /* renamed from: com.umeng.powersdk.b$a */
    public static class a {

        /* renamed from: a */
        private static final C31328b f120466a = new C31328b(0);
    }

    private C31328b() {
    }

    /* renamed from: a */
    public final synchronized C31327a m126944a() {
        C31327a c31327a;
        C31327a c31327a2 = null;
        try {
            Intent intentRegisterReceiver = f120465a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int i11 = 0;
            int intExtra = intentRegisterReceiver.getIntExtra("level", 0);
            int intExtra2 = intentRegisterReceiver.getIntExtra("voltage", 0);
            int intExtra3 = intentRegisterReceiver.getIntExtra("temperature", 0);
            int intExtra4 = intentRegisterReceiver.getIntExtra("status", 0);
            int i12 = -1;
            if (intExtra4 != 1) {
                if (intExtra4 == 2) {
                    i12 = 1;
                } else if (intExtra4 == 3 || intExtra4 == 4) {
                    i12 = 0;
                } else if (intExtra4 == 5) {
                    i12 = 2;
                }
            }
            int intExtra5 = intentRegisterReceiver.getIntExtra("plugged", 0);
            if (intExtra5 == 1) {
                i11 = 1;
            } else if (intExtra5 == 2) {
                i11 = 2;
            }
            c31327a = new C31327a();
            try {
                c31327a.f120459a = intExtra;
                c31327a.f120460b = intExtra2;
                c31327a.f120462d = i12;
                c31327a.f120461c = intExtra3;
                c31327a.f120463e = i11;
                c31327a.f120464f = System.currentTimeMillis();
            } catch (Throwable unused) {
                c31327a2 = c31327a;
                c31327a = c31327a2;
                return c31327a;
            }
        } catch (Throwable unused2) {
        }
        return c31327a;
    }

    public /* synthetic */ C31328b(byte b11) {
        this();
    }

    /* renamed from: a */
    public static C31328b m126943a(Context context) {
        if (f120465a == null && context != null) {
            f120465a = context.getApplicationContext();
        }
        return a.f120466a;
    }
}
