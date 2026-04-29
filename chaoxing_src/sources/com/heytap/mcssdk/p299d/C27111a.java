package com.heytap.mcssdk.p299d;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import com.heytap.mcssdk.p297b.C27103a;
import com.heytap.msp.push.notification.PushNotification;

/* renamed from: com.heytap.mcssdk.d.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27111a {
    /* renamed from: a */
    public static Notification m109124a(Context context, String str, PushNotification.Builder builder) {
        Notification.Builder builder2 = new Notification.Builder(context);
        if (Build.VERSION.SDK_INT >= 26) {
            builder2.setChannelId(C27103a.f102033a);
        }
        builder2.setGroup(str);
        builder2.setGroupSummary(true);
        if (m109126a(builder2, builder)) {
            return builder2.build();
        }
        return null;
    }

    /* renamed from: a */
    public static NotificationManager m109125a(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return (NotificationManager) context.getSystemService("notification");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static boolean m109126a(Notification.Builder builder, PushNotification.Builder builder2) {
        int iconRes = builder2.getIconRes();
        int iconLevel = builder2.getIconLevel();
        Icon icon = builder2.getIcon();
        if (icon != null && Build.VERSION.SDK_INT >= 23) {
            builder.setSmallIcon(icon);
            return true;
        }
        if (iconRes != 0 && iconLevel != 0) {
            builder.setSmallIcon(iconRes, iconLevel);
            return true;
        }
        if (iconRes == 0) {
            return false;
        }
        builder.setSmallIcon(iconRes);
        return true;
    }

    /* renamed from: a */
    public static boolean m109127a(NotificationManager notificationManager, String str, int i11) {
        StatusBarNotification[] statusBarNotificationArrM109128a = m109128a(notificationManager, str);
        if (statusBarNotificationArrM109128a != null && statusBarNotificationArrM109128a.length != 0) {
            for (StatusBarNotification statusBarNotification : statusBarNotificationArrM109128a) {
                if (statusBarNotification.getId() == i11) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public static StatusBarNotification[] m109128a(NotificationManager notificationManager, String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return notificationManager.getActiveNotifications();
        }
        return null;
    }
}
