package com.landicorp.android.band.openmobileapi.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SmartcardServiceBootCompletedBroadcastReceiver extends BroadcastReceiver {
    public static final String _TAG = "SmartcardService";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean zEquals = intent.getAction().equals("android.intent.action.BOOT_COMPLETED");
        Log.v("SmartcardService", String.valueOf(Thread.currentThread().getName()) + " Received broadcast");
        if (zEquals) {
            Log.v("SmartcardService", "Starting smartcard service after boot completed");
            context.startService(new Intent(context, (Class<?>) SmartcardService.class));
        }
    }
}
