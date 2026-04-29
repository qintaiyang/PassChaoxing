package com.baidu.location.p103c;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.baidu.geofence.GeoFence;
import com.baidu.location.ServiceC4190f;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.chaoxing.aicore.persistent.guide.AiChannelData;

/* renamed from: com.baidu.location.c.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4178c {

    /* renamed from: d */
    private static C4178c f9447d;

    /* renamed from: a */
    private boolean f9448a = false;

    /* renamed from: b */
    private String f9449b = null;

    /* renamed from: c */
    private b f9450c = null;

    /* renamed from: e */
    private int f9451e = -1;

    /* renamed from: f */
    private a f9452f;

    /* renamed from: com.baidu.location.c.c$a */
    public interface a {
        /* renamed from: a */
        void m9963a(boolean z9);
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
            C4178c c4178c;
            String str;
            try {
                if (intent.getAction().equals("android.intent.action.BATTERY_CHANGED")) {
                    C4178c.this.f9448a = false;
                    int intExtra = intent.getIntExtra("status", 0);
                    int intExtra2 = intent.getIntExtra("plugged", 0);
                    int intExtra3 = intent.getIntExtra(MapBundleKey.MapObjKey.OBJ_LEVEL, -1);
                    int intExtra4 = intent.getIntExtra("scale", -1);
                    if (intExtra3 <= 0 || intExtra4 <= 0) {
                        C4178c.this.f9451e = -1;
                    } else {
                        C4178c.this.f9451e = (intExtra3 * 100) / intExtra4;
                    }
                    if (intExtra != 2) {
                        if (intExtra != 3 && intExtra != 4) {
                            C4178c.this.f9449b = null;
                            if (intExtra2 != 1) {
                                C4178c.this.f9449b = AiChannelData.channel_writing;
                            } else if (intExtra2 == 2) {
                                C4178c.this.f9449b = GeoFence.BUNDLE_KEY_FENCE;
                            } else {
                                if (C4178c.this.f9452f != null) {
                                    C4178c.this.f9452f.m9963a(C4178c.this.f9448a);
                                    return;
                                }
                                return;
                            }
                            C4178c.this.f9448a = true;
                            if (C4178c.this.f9452f != null) {
                            }
                        } else {
                            c4178c = C4178c.this;
                            str = "3";
                        }
                    } else {
                        c4178c = C4178c.this;
                        str = GeoFence.BUNDLE_KEY_LOCERRORCODE;
                    }
                    c4178c.f9449b = str;
                    if (intExtra2 != 1) {
                    }
                    C4178c.this.f9448a = true;
                    if (C4178c.this.f9452f != null) {
                    }
                }
            } catch (Exception unused) {
                C4178c.this.f9449b = null;
            }
        }
    }

    /* renamed from: b */
    public void m9958b() {
        this.f9450c = new b();
        try {
            ServiceC4190f.getServiceContext().registerReceiver(this.f9450c, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    public void m9959c() {
        if (this.f9450c != null) {
            try {
                ServiceC4190f.getServiceContext().unregisterReceiver(this.f9450c);
            } catch (Exception unused) {
            }
        }
        this.f9450c = null;
        this.f9452f = null;
    }

    /* renamed from: d */
    public String m9960d() {
        return this.f9449b;
    }

    /* renamed from: e */
    public boolean m9961e() {
        return this.f9448a;
    }

    /* renamed from: f */
    public int m9962f() {
        return this.f9451e;
    }

    private C4178c() {
    }

    /* renamed from: a */
    public static synchronized C4178c m9954a() {
        try {
            if (f9447d == null) {
                f9447d = new C4178c();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f9447d;
    }
}
