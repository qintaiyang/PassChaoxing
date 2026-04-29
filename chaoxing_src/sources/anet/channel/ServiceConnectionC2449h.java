package anet.channel;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import anet.channel.util.ALog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class ServiceConnectionC2449h implements ServiceConnection {

    /* renamed from: a */
    final /* synthetic */ Intent f1401a;

    /* renamed from: b */
    final /* synthetic */ Context f1402b;

    /* renamed from: c */
    final /* synthetic */ SessionRequest f1403c;

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        ALog.m1716d("awcn.SessionRequest", "onServiceDisconnected", null, new Object[0]);
        try {
            this.f1402b.unbindService(this);
        } catch (Throwable th) {
            ALog.m1717e("awcn.SessionRequest", "onServiceDisconnected unbindService error.", null, th, new Object[0]);
        }
    }

    public ServiceConnectionC2449h(SessionRequest sessionRequest, Intent intent, Context context) {
        this.f1403c = sessionRequest;
        this.f1401a = intent;
        this.f1402b = context;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ALog.m1716d("awcn.SessionRequest", "onServiceConnected", null, new Object[0]);
        try {
            Messenger messenger = new Messenger(iBinder);
            Message message = new Message();
            message.getData().putParcelable("intent", this.f1401a);
            messenger.send(message);
            try {
                this.f1402b.unbindService(this);
            } catch (Throwable th) {
                ALog.m1717e("awcn.SessionRequest", "onServiceConnected unbindService error.", null, th, new Object[0]);
            }
        } catch (Throwable th2) {
            try {
                ALog.m1717e("awcn.SessionRequest", "onServiceConnected sendMessage error.", null, th2, new Object[0]);
                try {
                    this.f1402b.unbindService(this);
                } catch (Throwable th3) {
                    ALog.m1717e("awcn.SessionRequest", "onServiceConnected unbindService error.", null, th3, new Object[0]);
                }
            } catch (Throwable th4) {
                try {
                    this.f1402b.unbindService(this);
                } catch (Throwable th5) {
                    ALog.m1717e("awcn.SessionRequest", "onServiceConnected unbindService error.", null, th5, new Object[0]);
                }
                throw th4;
            }
        }
    }
}
