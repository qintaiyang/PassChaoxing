package com.hyphenate.notification.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationManagerCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.hyphenate.util.EMLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.hyphenate.notification.core.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
class C28158a extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int intExtra;
        EMLog.m113210d("cancelReceiver", "onReceive");
        if (intent != null && (intExtra = intent.getIntExtra(RemoteMessageConst.Notification.NOTIFY_ID, -1)) > -1) {
            NotificationManagerCompat.from(context.getApplicationContext()).cancel(String.valueOf(intExtra), intExtra);
        }
    }
}
