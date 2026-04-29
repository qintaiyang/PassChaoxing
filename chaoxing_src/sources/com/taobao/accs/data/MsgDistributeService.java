package com.taobao.accs.data;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Messenger;
import android.text.TextUtils;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.C30265t;
import com.taobao.accs.utl.C30267v;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MsgDistributeService extends Service {

    /* renamed from: a */
    private static boolean f114876a;

    /* renamed from: b */
    private Messenger f114877b = new Messenger(new HandlerC30205j(this));

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i11, int i12) {
        try {
            ALog.m122468i("MsgDistributeService", "onStartCommand", "action", intent.getAction());
            if (TextUtils.isEmpty(intent.getAction()) || !TextUtils.equals(intent.getAction(), Constants.ACTION_SEND)) {
                ALog.m122468i("MsgDistributeService", "onStartCommand distribute message", new Object[0]);
                intent.setFlags(0);
                C30202g.m122327a(getApplicationContext(), intent);
            } else {
                ThreadPoolExecutorFactory.getScheduledExecutor().execute(new RunnableC30207l(this, intent));
            }
        } catch (Throwable th2) {
            ALog.m122466e("MsgDistributeService", "onStartCommand", th2, new Object[0]);
        }
        return 2;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        if (C30265t.m122564b() && C30267v.m122571a(this) && !f114876a) {
            f114876a = true;
            try {
                getApplicationContext().bindService(new Intent(this, getClass()), new ServiceConnectionC30206k(this), 1);
            } catch (Throwable th2) {
                ALog.m122466e("MsgDistributeService", "bindService", th2, new Object[0]);
                f114876a = false;
            }
        }
        return this.f114877b.getBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }
}
