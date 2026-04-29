package cn.fly.p032id;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import cn.fly.FlySDK;
import cn.fly.mgs.p036a.C2824e;
import cn.fly.mgs.p036a.C2826g;
import cn.fly.tools.proguard.ClassKeeper;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class FlyIDService extends Service implements ClassKeeper {
    /* renamed from: a */
    private void m3453a(Intent intent) {
        C2826g.m3776a(this, intent, false);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i2, int i3) {
        if (intent != null) {
            m3453a(intent);
        }
        return super.onStartCommand(intent, i2, i3);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        m3453a(intent);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            FlySDK.init(getApplicationContext());
            C2824e.m3761a().m3762a("FlyIDService onCreate");
        } catch (Throwable unused) {
        }
    }
}
