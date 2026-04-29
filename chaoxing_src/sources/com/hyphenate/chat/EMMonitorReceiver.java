package com.hyphenate.chat;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.hyphenate.util.EMLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMMonitorReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("android.intent.action.PACKAGE_REMOVED".equals(intent.getAction())) {
            intent.getBooleanExtra("android.intent.extra.REPLACING", false);
            return;
        }
        try {
            context.startService(new Intent(context, (Class<?>) EMChatService.class));
        } catch (Exception e11) {
            EMLog.m113210d("EMMonitorReceiver", "exception in start service, e: " + e11.getMessage());
        }
    }
}
