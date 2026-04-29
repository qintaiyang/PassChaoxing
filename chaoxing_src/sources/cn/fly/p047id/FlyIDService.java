package cn.fly.p047id;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import cn.fly.FlySDK;
import cn.fly.mgs.p051a.C2907e;
import cn.fly.mgs.p051a.C2909g;
import cn.fly.tools.proguard.ClassKeeper;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class FlyIDService extends Service implements ClassKeeper {
    /* renamed from: a */
    private void m3721a(Intent intent) {
        C2909g.m3964a(this, intent, false);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i9, int i10) {
        if (intent != null) {
            m3721a(intent);
        }
        return super.onStartCommand(intent, i9, i10);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        m3721a(intent);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            FlySDK.init(getApplicationContext());
            C2907e.m3950a().m3951a("FlyIDService onCreate");
        } catch (Throwable unused) {
        }
    }
}
