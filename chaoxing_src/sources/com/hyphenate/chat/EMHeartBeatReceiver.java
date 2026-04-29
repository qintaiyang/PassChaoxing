package com.hyphenate.chat;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.hyphenate.util.EMLog;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
class EMHeartBeatReceiver extends BroadcastReceiver {
    private static final String TAG = "EMHeartBeatReceiver";
    EMSmartHeartBeat smartHeartbeat;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        EMLog.m113210d(TAG, "onReceive EMHeartBeatReceiver");
        EMClient.getInstance().execute(new Runnable() { // from class: com.hyphenate.chat.EMHeartBeatReceiver.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                EMSmartHeartBeat eMSmartHeartBeat = EMHeartBeatReceiver.this.smartHeartbeat;
                if (eMSmartHeartBeat != null) {
                    eMSmartHeartBeat.start();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public EMHeartBeatReceiver(EMSmartHeartBeat eMSmartHeartBeat) {
        this.smartHeartbeat = eMSmartHeartBeat;
    }
}
