package com.umeng.message.common;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import com.chaoxing.android.media.audioplayer.p210ui.C6402c;
import com.chaoxing.mobile.common.C10887i;
import com.umeng.message.PushAgent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UPushNotificationChannel {
    public static final String DEFAULT_NOTIFICATION_CHANNEL_NAME = "Default";
    public static final String DEFAULT_NOTIFICATION_SILENCE_CHANNEL_NAME = "Silence";
    public static final String PRIMARY_CHANNEL = "upush_default";
    public static final String PRIMARY_SILENCE_CHANNEL = "upush_silence";

    public static NotificationChannel getDefaultMode(Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel(PRIMARY_CHANNEL);
                if (notificationChannel != null) {
                    return notificationChannel;
                }
                C10887i.m41495a();
                NotificationChannel notificationChannelM23248a = C6402c.m23248a(PRIMARY_CHANNEL, PushAgent.getInstance(context).getNotificationChannelName(), 3);
                notificationManager.createNotificationChannel(notificationChannelM23248a);
                return notificationChannelM23248a;
            } catch (Throwable th2) {
                UPLog.m126625e("NotificationChannel", th2);
                return null;
            }
        }
        return null;
    }

    public static NotificationChannel getSilenceMode(Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel(PRIMARY_SILENCE_CHANNEL);
                if (notificationChannel != null) {
                    return notificationChannel;
                }
                C10887i.m41495a();
                NotificationChannel notificationChannelM23248a = C6402c.m23248a(PRIMARY_SILENCE_CHANNEL, PushAgent.getInstance(context).getNotificationSilenceChannelName(), 1);
                notificationManager.createNotificationChannel(notificationChannelM23248a);
                return notificationChannelM23248a;
            } catch (Throwable th2) {
                UPLog.m126625e("NotificationChannel", th2);
                return null;
            }
        }
        return null;
    }
}
