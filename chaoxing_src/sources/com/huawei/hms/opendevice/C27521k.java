package com.huawei.hms.opendevice;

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
/* renamed from: com.huawei.hms.opendevice.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27521k {

    /* renamed from: a */
    private ServiceConnection f103463a;

    /* renamed from: b */
    private Messenger f103464b = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.opendevice.k$a */
    public class a implements ServiceConnection {

        /* renamed from: a */
        final /* synthetic */ Bundle f103465a;

        /* renamed from: b */
        final /* synthetic */ Context f103466b;

        public a(Bundle bundle, Context context) {
            this.f103465a = bundle;
            this.f103466b = context;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) throws RemoteException {
            HMSLog.m112536i("RemoteService", "remote service onConnected");
            C27521k.this.f103464b = new Messenger(iBinder);
            Message messageObtain = Message.obtain();
            messageObtain.setData(this.f103465a);
            try {
                C27521k.this.f103464b.send(messageObtain);
            } catch (RemoteException unused) {
                HMSLog.m112536i("RemoteService", "remote service message send failed");
            }
            HMSLog.m112536i("RemoteService", "remote service unbindservice");
            this.f103466b.unbindService(C27521k.this.f103463a);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            HMSLog.m112536i("RemoteService", "remote service onDisconnected");
            C27521k.this.f103464b = null;
        }
    }

    /* renamed from: a */
    public boolean m110664a(Context context, Bundle bundle, Intent intent) {
        Context applicationContext = context.getApplicationContext();
        this.f103463a = new a(bundle, applicationContext);
        HMSLog.m112536i("RemoteService", "remote service bind service start");
        return applicationContext.bindService(intent, this.f103463a, 1);
    }
}
