package com.chaoxing.monitor.service;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import com.chaoxing.monitor.api.C23423a;
import java.util.Timer;
import java.util.TimerTask;
import p050bq.C3011a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MonitorService extends Service {

    /* renamed from: a */
    public Timer f86703a = new Timer();

    /* renamed from: b */
    public final IBinder f86704b = new BinderC23432b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.monitor.service.MonitorService$a */
    public class C23431a extends TimerTask {
        public C23431a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C23423a.m94032b();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.monitor.service.MonitorService$b */
    public class BinderC23432b extends Binder {
        public BinderC23432b() {
        }

        /* renamed from: a */
        public MonitorService m94052a() {
            return MonitorService.this;
        }
    }

    /* renamed from: a */
    public final void m94051a() {
        if (this.f86703a == null) {
            this.f86703a = new Timer();
        }
        this.f86703a.schedule(new C23431a(), 5000L, C3011a.f3256c);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        Log.i("ChaoxingMonitor", "服务绑定");
        m94051a();
        return this.f86704b;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        Timer timer = this.f86703a;
        if (timer != null) {
            timer.cancel();
            this.f86703a = null;
        }
        return super.onUnbind(intent);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        Timer timer = this.f86703a;
        if (timer != null) {
            timer.cancel();
            this.f86703a = null;
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        return super.onStartCommand(intent, flags, startId);
    }
}
