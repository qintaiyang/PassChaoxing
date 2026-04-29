package com.umeng.pagesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* renamed from: com.umeng.pagesdk.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31321b {

    /* renamed from: a */
    private static boolean f120425a;

    /* renamed from: b */
    private static Context f120426b;

    /* renamed from: c */
    private b f120427c;

    /* renamed from: d */
    private BroadcastReceiver f120428d;

    /* renamed from: com.umeng.pagesdk.b$a */
    public static class a {

        /* renamed from: a */
        private static final C31321b f120430a = new C31321b(0);
    }

    /* renamed from: com.umeng.pagesdk.b$b */
    public interface b {
        /* renamed from: a */
        void mo126932a(C31320a c31320a);
    }

    private C31321b() {
        this.f120428d = new BroadcastReceiver() { // from class: com.umeng.pagesdk.b.1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                try {
                    if (intent.getAction().equals("android.intent.action.BATTERY_CHANGED")) {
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
                        C31320a c31320a = new C31320a();
                        c31320a.f120419a = intExtra;
                        c31320a.f120420b = intExtra2;
                        c31320a.f120422d = i12;
                        c31320a.f120421c = intExtra3;
                        c31320a.f120423e = i11;
                        c31320a.f120424f = System.currentTimeMillis();
                        if (C31321b.this.f120427c != null) {
                            C31321b.this.f120427c.mo126932a(c31320a);
                        }
                        C31321b.this.m126927b();
                    }
                } catch (Throwable unused) {
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public synchronized void m126927b() {
        try {
            f120426b.unregisterReceiver(this.f120428d);
            f120425a = false;
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public final synchronized C31320a m126929a() {
        C31320a c31320a;
        C31320a c31320a2 = null;
        try {
            Intent intentRegisterReceiver = f120426b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int i11 = 0;
            int intExtra = intentRegisterReceiver.getIntExtra("level", 0);
            int intExtra2 = intentRegisterReceiver.getIntExtra("voltage", 0);
            int intExtra3 = intentRegisterReceiver.getIntExtra("temperature", 0);
            int intExtra4 = intentRegisterReceiver.getIntExtra("status", 0);
            int i12 = -1;
            if (intExtra4 != 1) {
                if (intExtra4 == 2) {
                    i12 = 1;
                } else if (intExtra4 == 4) {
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
            c31320a = new C31320a();
            try {
                c31320a.f120419a = intExtra;
                c31320a.f120420b = intExtra2;
                c31320a.f120422d = i12;
                c31320a.f120421c = intExtra3;
                c31320a.f120423e = i11;
                c31320a.f120424f = System.currentTimeMillis();
            } catch (Throwable unused) {
                c31320a2 = c31320a;
                c31320a = c31320a2;
                return c31320a;
            }
        } catch (Throwable unused2) {
        }
        return c31320a;
    }

    public /* synthetic */ C31321b(byte b11) {
        this();
    }

    /* renamed from: a */
    public static C31321b m126926a(Context context) {
        if (f120426b == null && context != null) {
            f120426b = context.getApplicationContext();
        }
        return a.f120430a;
    }

    /* renamed from: a */
    public final synchronized void m126930a(b bVar) {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
            f120426b.registerReceiver(this.f120428d, intentFilter);
            f120425a = true;
            this.f120427c = bVar;
        } catch (Throwable unused) {
        }
    }
}
