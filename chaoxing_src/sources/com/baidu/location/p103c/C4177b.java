package com.baidu.location.p103c;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.baidu.location.ServiceC4190f;
import com.baidu.location.p102b.C4164o;
import com.baidu.location.p106f.C4238d;
import com.baidu.location.p110h.C4280i;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* renamed from: com.baidu.location.c.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4177b {

    /* renamed from: a */
    private static C4177b f9438a;

    /* renamed from: b */
    private boolean f9439b = false;

    /* renamed from: c */
    private Handler f9440c = null;

    /* renamed from: d */
    private AlarmManager f9441d = null;

    /* renamed from: e */
    private a f9442e = null;

    /* renamed from: f */
    private PendingIntent f9443f = null;

    /* renamed from: g */
    private long f9444g = 0;

    /* renamed from: com.baidu.location.c.b$a */
    public class a extends BroadcastReceiver {
        private a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (C4177b.this.f9439b && intent.getAction().equals("com.baidu.location.autonotifyloc_9.5.7.1") && C4177b.this.f9440c != null) {
                C4177b.this.f9443f = null;
                C4177b.this.f9440c.sendEmptyMessage(1);
            }
        }
    }

    /* renamed from: b */
    public void m9948b() {
        if (!this.f9439b && C4280i.f10094W >= 10000) {
            if (this.f9440c == null) {
                this.f9440c = new Handler() { // from class: com.baidu.location.c.b.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // android.os.Handler
                    public void handleMessage(Message message) {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        int i9 = message.what;
                        if (i9 == 1) {
                            C4177b.this.m9946f();
                        } else {
                            if (i9 == 2) {
                                C4177b.this.m9947g();
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                };
            }
            this.f9441d = (AlarmManager) ServiceC4190f.getServiceContext().getSystemService(NotificationCompat.CATEGORY_ALARM);
            this.f9442e = new a();
            ServiceC4190f.getServiceContext().registerReceiver(this.f9442e, new IntentFilter("com.baidu.location.autonotifyloc_9.5.7.1"), "android.permission.ACCESS_FINE_LOCATION", null);
            this.f9443f = PendingIntent.getBroadcast(ServiceC4190f.getServiceContext(), 0, new Intent("com.baidu.location.autonotifyloc_9.5.7.1"), 201326592);
            this.f9441d.set(0, System.currentTimeMillis() + C4280i.f10094W, this.f9443f);
            this.f9439b = true;
            this.f9444g = System.currentTimeMillis();
        }
    }

    /* renamed from: c */
    public void m9949c() {
        Handler handler;
        if (this.f9439b && (handler = this.f9440c) != null) {
            handler.sendEmptyMessage(2);
        }
    }

    /* renamed from: a */
    public static synchronized C4177b m9941a() {
        try {
            if (f9438a == null) {
                f9438a = new C4177b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f9438a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m9947g() {
        if (this.f9439b) {
            try {
                PendingIntent pendingIntent = this.f9443f;
                if (pendingIntent != null) {
                    this.f9441d.cancel(pendingIntent);
                    this.f9443f = null;
                }
                ServiceC4190f.getServiceContext().unregisterReceiver(this.f9442e);
            } catch (Exception unused) {
            }
            this.f9441d = null;
            this.f9442e = null;
            this.f9440c = null;
            this.f9439b = false;
        }
    }

    /* renamed from: d */
    public void m9950d() {
        Handler handler;
        if (this.f9439b && (handler = this.f9440c) != null) {
            handler.sendEmptyMessage(1);
        }
    }

    /* renamed from: e */
    public void m9951e() {
        Handler handler;
        if (this.f9439b && (handler = this.f9440c) != null) {
            handler.sendEmptyMessage(1);
        }
    }

    private C4177b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m9946f() {
        if (System.currentTimeMillis() - this.f9444g >= 1000) {
            PendingIntent pendingIntent = this.f9443f;
            if (pendingIntent != null) {
                this.f9441d.cancel(pendingIntent);
                this.f9443f = null;
            }
            if (this.f9443f == null) {
                this.f9443f = PendingIntent.getBroadcast(ServiceC4190f.getServiceContext(), 0, new Intent("com.baidu.location.autonotifyloc_9.5.7.1"), 201326592);
                this.f9441d.set(0, System.currentTimeMillis() + C4280i.f10094W, this.f9443f);
            }
            Message message = new Message();
            message.what = 22;
            if (System.currentTimeMillis() - this.f9444g >= C4280i.f10095X) {
                this.f9444g = System.currentTimeMillis();
                if (!C4238d.m10331a().m10403k()) {
                    C4164o.m9793c().m9812b(message);
                }
            }
        }
    }
}
