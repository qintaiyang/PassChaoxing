package com.xiaomi.push.service.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31975dz;
import com.xiaomi.push.service.AbstractC32160an;
import com.xiaomi.push.service.ServiceClient;
import com.xiaomi.push.service.XMPushService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PingReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        AbstractC31818b.m128239c(intent.getPackage() + " is the package name");
        if (XMPushService.m130660e()) {
            return;
        }
        if (!AbstractC32160an.f124038q.equals(intent.getAction())) {
            AbstractC31818b.m128227a("cancel the old ping timer");
            C31975dz.m129459a();
        } else if (TextUtils.equals(context.getPackageName(), intent.getPackage())) {
            AbstractC31818b.m128239c("Ping XMChannelService on timer");
            try {
                Intent intent2 = new Intent(context, (Class<?>) XMPushService.class);
                intent2.putExtra("time_stamp", System.currentTimeMillis());
                intent2.setAction("com.xiaomi.push.timer");
                ServiceClient.getInstance(context).startServiceSafely(intent2);
            } catch (Exception e11) {
                AbstractC31818b.m128231a(e11);
            }
        }
    }
}
