package anetwork.channel.aidl;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import anet.channel.util.ALog;
import anetwork.channel.aidl.InterfaceC2734b;
import anetwork.channel.aidl.InterfaceC2740h;
import p845p.BinderC38851b;
import p868q.BinderC39156b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class NetworkService extends Service {

    /* renamed from: a */
    public Context f2467a;

    /* renamed from: b */
    public InterfaceC2740h.a f2468b = null;

    /* renamed from: c */
    public InterfaceC2740h.a f2469c = null;

    /* renamed from: d */
    public InterfaceC2734b.a f2470d = new BinderC2735c(this);

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i11, int i12) {
        return 2;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        this.f2467a = getApplicationContext();
        if (ALog.isPrintLog(2)) {
            ALog.m2655i("anet.NetworkService", "onBind:" + intent.getAction(), null, new Object[0]);
        }
        this.f2468b = new BinderC38851b(this.f2467a);
        this.f2469c = new BinderC39156b(this.f2467a);
        if (!InterfaceC2734b.class.getName().equals(intent.getAction())) {
            return null;
        }
        return this.f2470d;
    }

    @Override // android.app.Service
    public void onDestroy() {
    }
}
