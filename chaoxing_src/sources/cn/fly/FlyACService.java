package cn.fly;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import cn.fly.apc.p075a.C3291a;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class FlyACService extends Service {

    /* renamed from: a */
    private C3291a f4607a = new C3291a(this);

    /* renamed from: a */
    public boolean m6160a(Intent intent) {
        return super.onUnbind(intent);
    }

    /* renamed from: a */
    public int m6159a(Intent intent, int i11, int i12) {
        return super.onStartCommand(intent, i11, i12);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f4607a.m6168a(intent);
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f4607a.m6170b();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i11, int i12) {
        return this.f4607a.m6167a(intent, i11, i12);
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        return this.f4607a.m6171b(intent);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f4607a.m6169a();
    }
}
