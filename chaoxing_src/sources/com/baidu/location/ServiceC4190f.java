package com.baidu.location;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Process;
import android.util.Log;
import com.baidu.location.p109g.ServiceC4266a;

/* renamed from: com.baidu.location.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ServiceC4190f extends Service {
    public static boolean isServing = false;
    public static boolean isStartedServing = false;

    /* renamed from: mC */
    public static Context f9662mC = null;
    public static String replaceFileName = "repll.jar";

    /* renamed from: a */
    LLSInterface f9663a = null;

    /* renamed from: b */
    LLSInterface f9664b = null;

    /* renamed from: c */
    LLSInterface f9665c = null;

    @Override // android.app.Service
    public void onDestroy() {
        isServing = false;
        LLSInterface lLSInterface = this.f9665c;
        if (lLSInterface != null) {
            lLSInterface.onDestroy();
        }
        if (isStartedServing) {
            stopForeground(true);
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i9, int i10) {
        if (intent != null) {
            try {
                int intExtra = intent.getIntExtra("command", 0);
                if (intExtra == 1) {
                    startForeground(intent.getIntExtra("id", 0), (Notification) intent.getParcelableExtra("notification"));
                    isStartedServing = true;
                } else if (intExtra == 2) {
                    stopForeground(intent.getBooleanExtra("removenotify", true));
                    isStartedServing = false;
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        LLSInterface lLSInterface = this.f9665c;
        if (lLSInterface == null) {
            return 2;
        }
        return lLSInterface.onStartCommand(intent, i9, i10);
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        return false;
    }

    public static String getJarFileName() {
        return "app.jar";
    }

    public static Context getServiceContext() {
        return f9662mC;
    }

    public static void setServiceContext(Context context) {
        f9662mC = context;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        LLSInterface lLSInterface = this.f9665c;
        if (lLSInterface != null) {
            return lLSInterface.onBind(intent);
        }
        return null;
    }

    @Override // android.app.Service
    @SuppressLint({"NewApi"})
    public void onCreate() {
        if (isServing) {
            Log.d("baidu_location_service", "baidu location service can not start again ...20190306..." + Process.myPid());
            return;
        }
        f9662mC = getApplicationContext();
        System.currentTimeMillis();
        this.f9664b = new ServiceC4266a();
        LLSInterface lLSInterface = this.f9663a;
        if (lLSInterface == null || lLSInterface.getVersion() < this.f9664b.getVersion()) {
            this.f9665c = this.f9664b;
            this.f9663a = null;
        } else {
            this.f9665c = this.f9663a;
            this.f9664b = null;
        }
        isServing = true;
        this.f9665c.onCreate(this);
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        LLSInterface lLSInterface = this.f9665c;
        if (lLSInterface != null) {
            lLSInterface.onTaskRemoved(intent);
        }
    }

    public static float getFrameVersion() {
        return 9.571f;
    }
}
