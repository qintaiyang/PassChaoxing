package anet.channel;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import anet.channel.util.ALog;
import com.huawei.hms.support.api.entity.core.CommonCode;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class ServiceConnectionC2645h implements ServiceConnection {

    /* renamed from: a */
    final /* synthetic */ Intent f2131a;

    /* renamed from: b */
    final /* synthetic */ Context f2132b;

    /* renamed from: c */
    final /* synthetic */ SessionRequest f2133c;

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        ALog.m2652d("awcn.SessionRequest", "onServiceDisconnected", null, new Object[0]);
        try {
            this.f2132b.unbindService(this);
        } catch (Throwable th2) {
            ALog.m2653e("awcn.SessionRequest", "onServiceDisconnected unbindService error.", null, th2, new Object[0]);
        }
    }

    public ServiceConnectionC2645h(SessionRequest sessionRequest, Intent intent, Context context) {
        this.f2133c = sessionRequest;
        this.f2131a = intent;
        this.f2132b = context;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ALog.m2652d("awcn.SessionRequest", "onServiceConnected", null, new Object[0]);
        try {
            Messenger messenger = new Messenger(iBinder);
            Message message = new Message();
            message.getData().putParcelable(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, this.f2131a);
            messenger.send(message);
            try {
                this.f2132b.unbindService(this);
            } catch (Throwable th2) {
                ALog.m2653e("awcn.SessionRequest", "onServiceConnected unbindService error.", null, th2, new Object[0]);
            }
        } catch (Throwable th3) {
            try {
                ALog.m2653e("awcn.SessionRequest", "onServiceConnected sendMessage error.", null, th3, new Object[0]);
                try {
                    this.f2132b.unbindService(this);
                } catch (Throwable th4) {
                    ALog.m2653e("awcn.SessionRequest", "onServiceConnected unbindService error.", null, th4, new Object[0]);
                }
            } catch (Throwable th5) {
                try {
                    this.f2132b.unbindService(this);
                } catch (Throwable th6) {
                    ALog.m2653e("awcn.SessionRequest", "onServiceConnected unbindService error.", null, th6, new Object[0]);
                }
                throw th5;
            }
        }
    }
}
