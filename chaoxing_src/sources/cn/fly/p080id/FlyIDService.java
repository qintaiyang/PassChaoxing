package cn.fly.p080id;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import cn.fly.FlySDK;
import cn.fly.mgs.p084a.C3423e;
import cn.fly.mgs.p084a.C3425g;
import cn.fly.tools.proguard.ClassKeeper;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class FlyIDService extends Service implements ClassKeeper {
    /* renamed from: a */
    private void m7012a(Intent intent) {
        C3425g.m7255a(this, intent, false);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i11, int i12) {
        if (intent != null) {
            m7012a(intent);
        }
        return super.onStartCommand(intent, i11, i12);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        m7012a(intent);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            FlySDK.init(getApplicationContext());
            C3423e.m7241a().m7242a("FlyIDService onCreate");
        } catch (Throwable unused) {
        }
    }
}
