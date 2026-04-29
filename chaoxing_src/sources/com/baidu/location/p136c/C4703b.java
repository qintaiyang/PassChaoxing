package com.baidu.location.p136c;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.baidu.location.ServiceC4716f;
import com.baidu.location.p135b.C4690o;
import com.baidu.location.p139f.C4764d;
import com.baidu.location.p143h.C4806i;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* renamed from: com.baidu.location.c.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4703b {

    /* renamed from: a */
    private static C4703b f11165a;

    /* renamed from: b */
    private boolean f11166b = false;

    /* renamed from: c */
    private Handler f11167c = null;

    /* renamed from: d */
    private AlarmManager f11168d = null;

    /* renamed from: e */
    private a f11169e = null;

    /* renamed from: f */
    private PendingIntent f11170f = null;

    /* renamed from: g */
    private long f11171g = 0;

    /* renamed from: com.baidu.location.c.b$a */
    public class a extends BroadcastReceiver {
        private a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (C4703b.this.f11166b && intent.getAction().equals("com.baidu.location.autonotifyloc_9.5.7.1") && C4703b.this.f11167c != null) {
                C4703b.this.f11170f = null;
                C4703b.this.f11167c.sendEmptyMessage(1);
            }
        }
    }

    /* renamed from: b */
    public void m13229b() {
        if (!this.f11166b && C4806i.f11821W >= 10000) {
            if (this.f11167c == null) {
                this.f11167c = new Handler() { // from class: com.baidu.location.c.b.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // android.os.Handler
                    public void handleMessage(Message message) {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        int i11 = message.what;
                        if (i11 == 1) {
                            C4703b.this.m13227f();
                        } else {
                            if (i11 == 2) {
                                C4703b.this.m13228g();
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                };
            }
            this.f11168d = (AlarmManager) ServiceC4716f.getServiceContext().getSystemService(NotificationCompat.CATEGORY_ALARM);
            this.f11169e = new a();
            ServiceC4716f.getServiceContext().registerReceiver(this.f11169e, new IntentFilter("com.baidu.location.autonotifyloc_9.5.7.1"), "android.permission.ACCESS_FINE_LOCATION", null);
            this.f11170f = PendingIntent.getBroadcast(ServiceC4716f.getServiceContext(), 0, new Intent("com.baidu.location.autonotifyloc_9.5.7.1"), 201326592);
            this.f11168d.set(0, System.currentTimeMillis() + C4806i.f11821W, this.f11170f);
            this.f11166b = true;
            this.f11171g = System.currentTimeMillis();
        }
    }

    /* renamed from: c */
    public void m13230c() {
        Handler handler;
        if (this.f11166b && (handler = this.f11167c) != null) {
            handler.sendEmptyMessage(2);
        }
    }

    /* renamed from: a */
    public static synchronized C4703b m13222a() {
        try {
            if (f11165a == null) {
                f11165a = new C4703b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f11165a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m13228g() {
        if (this.f11166b) {
            try {
                PendingIntent pendingIntent = this.f11170f;
                if (pendingIntent != null) {
                    this.f11168d.cancel(pendingIntent);
                    this.f11170f = null;
                }
                ServiceC4716f.getServiceContext().unregisterReceiver(this.f11169e);
            } catch (Exception unused) {
            }
            this.f11168d = null;
            this.f11169e = null;
            this.f11167c = null;
            this.f11166b = false;
        }
    }

    /* renamed from: d */
    public void m13231d() {
        Handler handler;
        if (this.f11166b && (handler = this.f11167c) != null) {
            handler.sendEmptyMessage(1);
        }
    }

    /* renamed from: e */
    public void m13232e() {
        Handler handler;
        if (this.f11166b && (handler = this.f11167c) != null) {
            handler.sendEmptyMessage(1);
        }
    }

    private C4703b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m13227f() {
        if (System.currentTimeMillis() - this.f11171g >= 1000) {
            PendingIntent pendingIntent = this.f11170f;
            if (pendingIntent != null) {
                this.f11168d.cancel(pendingIntent);
                this.f11170f = null;
            }
            if (this.f11170f == null) {
                this.f11170f = PendingIntent.getBroadcast(ServiceC4716f.getServiceContext(), 0, new Intent("com.baidu.location.autonotifyloc_9.5.7.1"), 201326592);
                this.f11168d.set(0, System.currentTimeMillis() + C4806i.f11821W, this.f11170f);
            }
            Message message = new Message();
            message.what = 22;
            if (System.currentTimeMillis() - this.f11171g >= C4806i.f11822X) {
                this.f11171g = System.currentTimeMillis();
                if (!C4764d.m13612a().m13684k()) {
                    C4690o.m13074c().m13093b(message);
                }
            }
        }
    }
}
