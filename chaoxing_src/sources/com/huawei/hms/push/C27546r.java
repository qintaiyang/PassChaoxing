package com.huawei.hms.push;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.huawei.hms.support.log.HMSLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.push.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27546r {

    /* renamed from: a */
    private ServiceConnection f103588a;

    /* renamed from: b */
    private Messenger f103589b = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.push.r$a */
    public class a implements ServiceConnection {

        /* renamed from: a */
        final /* synthetic */ Bundle f103590a;

        /* renamed from: b */
        final /* synthetic */ Context f103591b;

        public a(Bundle bundle, Context context) {
            this.f103590a = bundle;
            this.f103591b = context;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) throws RemoteException {
            HMSLog.m112536i("RemoteService", "remote service onConnected");
            C27546r.this.f103589b = new Messenger(iBinder);
            Message messageObtain = Message.obtain();
            messageObtain.setData(this.f103590a);
            try {
                C27546r.this.f103589b.send(messageObtain);
            } catch (RemoteException unused) {
                HMSLog.m112536i("RemoteService", "remote service message send failed");
            }
            HMSLog.m112536i("RemoteService", "remote service unbindservice");
            this.f103591b.unbindService(C27546r.this.f103588a);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            HMSLog.m112536i("RemoteService", "remote service onDisconnected");
            C27546r.this.f103589b = null;
        }
    }

    /* renamed from: a */
    public boolean m110817a(Context context, Bundle bundle, Intent intent) {
        Context applicationContext = context.getApplicationContext();
        this.f103588a = new a(bundle, applicationContext);
        HMSLog.m112536i("RemoteService", "remote service bind service start");
        return applicationContext.bindService(intent, this.f103588a, 1);
    }
}
