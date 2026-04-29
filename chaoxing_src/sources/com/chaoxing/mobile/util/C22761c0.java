package com.chaoxing.mobile.util;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationManagerCompat;
import org.greenrobot.eventbus.EventBus;
import p578fh.C33063a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.util.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22761c0 {

    /* renamed from: a */
    public a f84122a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.c0$a */
    public interface a {
        /* renamed from: p */
        void m91315p();
    }

    /* renamed from: a */
    public static void m91311a(Activity activity) {
        try {
            NotificationManager notificationManager = (NotificationManager) activity.getSystemService("notification");
            if (Build.VERSION.SDK_INT >= 23) {
                for (StatusBarNotification statusBarNotification : notificationManager.getActiveNotifications()) {
                    if ((statusBarNotification.getNotification().flags & 32) != 32) {
                        notificationManager.cancel(statusBarNotification.getTag(), statusBarNotification.getId());
                    }
                }
            } else {
                notificationManager.cancelAll();
            }
            EventBus.getDefault().post(new C33063a());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: b */
    public static void m91312b(Context context) {
        Intent intent = new Intent();
        intent.addFlags(268435456);
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        context.startActivity(intent);
    }

    /* renamed from: d */
    public void m91314d(a mOnNextLitener) {
        this.f84122a = mOnNextLitener;
    }

    @RequiresApi(api = 19)
    /* renamed from: c */
    public static boolean m91313c(Context context) {
        return NotificationManagerCompat.from(context).areNotificationsEnabled();
    }
}
