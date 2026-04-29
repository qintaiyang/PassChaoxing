package com.landicorp.android.band.services;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDNotificationMessageReceiver extends BroadcastReceiver {
    private String TAG = getClass().getSimpleName();
    private LDNotificationMessageListener mMessageListener;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface LDNotificationMessageListener {
        void notificationMessageIncoming(Context context, Intent intent);

        void notificationMessageRemove(Context context, Intent intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Log.e(this.TAG, "onReceive");
        if (intent.getAction() == null || !intent.getAction().equals(LDNotificationCenterMonitorService.LD_NOTIFICATION_REMOVE_BROADCAST)) {
            this.mMessageListener.notificationMessageIncoming(context, intent);
        } else {
            this.mMessageListener.notificationMessageRemove(context, intent);
        }
    }

    public LDNotificationMessageReceiver(LDNotificationMessageListener lDNotificationMessageListener) {
        this.mMessageListener = lDNotificationMessageListener;
    }
}
