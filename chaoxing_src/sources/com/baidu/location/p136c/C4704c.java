package com.baidu.location.p136c;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.baidu.location.ServiceC4716f;

/* renamed from: com.baidu.location.c.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4704c {

    /* renamed from: d */
    private static C4704c f11174d;

    /* renamed from: a */
    private boolean f11175a = false;

    /* renamed from: b */
    private String f11176b = null;

    /* renamed from: c */
    private b f11177c = null;

    /* renamed from: e */
    private int f11178e = -1;

    /* renamed from: f */
    private a f11179f;

    /* renamed from: com.baidu.location.c.c$a */
    public interface a {
        /* renamed from: a */
        void m13244a(boolean z11);
    }

    /* renamed from: com.baidu.location.c.c$b */
    public class b extends BroadcastReceiver {
        public b() {
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0075 A[Catch: Exception -> 0x0096, TryCatch #0 {Exception -> 0x0096, blocks: (B:3:0x0005, B:5:0x000e, B:8:0x0035, B:16:0x004c, B:27:0x007e, B:29:0x0086, B:24:0x0067, B:25:0x006f, B:26:0x0075, B:17:0x0052, B:18:0x0057, B:19:0x005b, B:9:0x003e), top: B:33:0x0005 }] */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0086 A[Catch: Exception -> 0x0096, TRY_LEAVE, TryCatch #0 {Exception -> 0x0096, blocks: (B:3:0x0005, B:5:0x000e, B:8:0x0035, B:16:0x004c, B:27:0x007e, B:29:0x0086, B:24:0x0067, B:25:0x006f, B:26:0x0075, B:17:0x0052, B:18:0x0057, B:19:0x005b, B:9:0x003e), top: B:33:0x0005 }] */
        /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
        @Override // android.content.BroadcastReceiver
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onReceive(Context context, Intent intent) {
            C4704c c4704c;
            String str;
            try {
                if (intent.getAction().equals("android.intent.action.BATTERY_CHANGED")) {
                    C4704c.this.f11175a = false;
                    int intExtra = intent.getIntExtra("status", 0);
                    int intExtra2 = intent.getIntExtra("plugged", 0);
                    int intExtra3 = intent.getIntExtra("level", -1);
                    int intExtra4 = intent.getIntExtra("scale", -1);
                    if (intExtra3 <= 0 || intExtra4 <= 0) {
                        C4704c.this.f11178e = -1;
                    } else {
                        C4704c.this.f11178e = (intExtra3 * 100) / intExtra4;
                    }
                    if (intExtra != 2) {
                        if (intExtra != 3 && intExtra != 4) {
                            C4704c.this.f11176b = null;
                            if (intExtra2 != 1) {
                                C4704c.this.f11176b = "6";
                            } else if (intExtra2 == 2) {
                                C4704c.this.f11176b = "5";
                            } else {
                                if (C4704c.this.f11179f != null) {
                                    C4704c.this.f11179f.m13244a(C4704c.this.f11175a);
                                    return;
                                }
                                return;
                            }
                            C4704c.this.f11175a = true;
                            if (C4704c.this.f11179f != null) {
                            }
                        } else {
                            c4704c = C4704c.this;
                            str = "3";
                        }
                    } else {
                        c4704c = C4704c.this;
                        str = "4";
                    }
                    c4704c.f11176b = str;
                    if (intExtra2 != 1) {
                    }
                    C4704c.this.f11175a = true;
                    if (C4704c.this.f11179f != null) {
                    }
                }
            } catch (Exception unused) {
                C4704c.this.f11176b = null;
            }
        }
    }

    /* renamed from: b */
    public void m13239b() {
        this.f11177c = new b();
        try {
            ServiceC4716f.getServiceContext().registerReceiver(this.f11177c, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    public void m13240c() {
        if (this.f11177c != null) {
            try {
                ServiceC4716f.getServiceContext().unregisterReceiver(this.f11177c);
            } catch (Exception unused) {
            }
        }
        this.f11177c = null;
        this.f11179f = null;
    }

    /* renamed from: d */
    public String m13241d() {
        return this.f11176b;
    }

    /* renamed from: e */
    public boolean m13242e() {
        return this.f11175a;
    }

    /* renamed from: f */
    public int m13243f() {
        return this.f11178e;
    }

    private C4704c() {
    }

    /* renamed from: a */
    public static synchronized C4704c m13235a() {
        try {
            if (f11174d == null) {
                f11174d = new C4704c();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f11174d;
    }
}
