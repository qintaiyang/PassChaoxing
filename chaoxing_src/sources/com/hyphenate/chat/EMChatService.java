package com.hyphenate.chat;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import com.hyphenate.push.EMPushHelper;
import com.hyphenate.push.EMPushType;
import com.hyphenate.util.EMLog;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"Registered"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMChatService extends Service {
    private static final String TAG = "chatservice";
    private final IBinder mBinder = new LocalBinder();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class LocalBinder extends Binder {
        public LocalBinder() {
        }

        public EMChatService getService() {
            return EMChatService.this;
        }
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        return true;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        EMLog.m113210d(TAG, "onBind");
        return this.mBinder;
    }

    @Override // android.app.Service
    public void onDestroy() {
        EMLog.m113210d(TAG, "onDestroy");
        if (EMPushHelper.getInstance().getPushType() == EMPushType.NORMAL && EMClient.getInstance().isLoggedInBefore()) {
            new Thread(new Runnable() { // from class: com.hyphenate.chat.EMChatService.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    try {
                        EMChatService.this.startService(new Intent(EMChatService.this, (Class<?>) EMChatService.class));
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }).start();
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        EMLog.m113212i(TAG, "chat service created");
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i11, int i12) {
        if (EMPushHelper.getInstance().getPushType() == EMPushType.FCM) {
            EMLog.m113210d(TAG, "start not sticky!");
            return 2;
        }
        EMLog.m113210d(TAG, "start sticky!");
        return 1;
    }
}
