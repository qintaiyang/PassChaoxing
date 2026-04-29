package com.hihonor.ads.identifier;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: com.hihonor.ads.identifier.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ServiceConnectionC27131b implements ServiceConnection {

    /* renamed from: c */
    public static final ThreadPoolExecutor f102215c = new ThreadPoolExecutor(0, 3, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(2048), new ThreadPoolExecutor.DiscardPolicy());

    /* renamed from: a */
    public boolean f102216a = false;

    /* renamed from: b */
    public final LinkedBlockingQueue<IBinder> f102217b = new LinkedBlockingQueue<>(1);

    /* renamed from: a */
    public IBinder m109253a() {
        if (this.f102216a) {
            throw new IllegalStateException();
        }
        this.f102216a = true;
        return this.f102217b.take();
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        Log.d("OaidSerivceConnection", "onServiceConnected");
        f102215c.execute(new Runnable() { // from class: com.hihonor.ads.identifier.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f102218a.m109251a(iBinder);
            }
        });
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        Log.d("OaidSerivceConnection", "onServiceDisconnected " + System.currentTimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m109251a(IBinder iBinder) {
        try {
            Log.d("OaidSerivceConnection", "onServiceConnected " + System.currentTimeMillis());
            this.f102217b.offer(iBinder);
        } catch (Throwable th2) {
            Log.e("OaidSerivceConnection", "onServiceConnected  " + th2.getMessage());
        }
    }
}
