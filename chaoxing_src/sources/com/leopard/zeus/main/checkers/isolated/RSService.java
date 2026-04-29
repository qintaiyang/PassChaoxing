package com.leopard.zeus.main.checkers.isolated;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.coralline.sea01.C25291a;
import com.coralline.sea01.C25360v;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class RSService extends Service {

    /* renamed from: a */
    public final Messenger f108359a = new Messenger(new HandlerC28802b(null));

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.leopard.zeus.main.checkers.isolated.RSService$b */
    public static class HandlerC28802b extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public /* synthetic */ HandlerC28802b(C28801a c28801a) {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) throws RemoteException {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (message.what == 1000) {
                try {
                    int iM103659a = C25360v.m103659a(message.arg1);
                    Message messageObtain = Message.obtain((Handler) null, 1000);
                    messageObtain.arg2 = iM103659a;
                    message.replyTo.send(messageObtain);
                } catch (Exception e11) {
                    C25291a.m103473a("checkMountInfoInIsolatedProcess Exception: ").append(e11.getMessage());
                }
            } else {
                super.handleMessage(message);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f108359a.getBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i11, int i12) {
        return super.onStartCommand(intent, i11, i12);
    }
}
