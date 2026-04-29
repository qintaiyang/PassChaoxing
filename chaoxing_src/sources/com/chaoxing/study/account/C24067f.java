package com.chaoxing.study.account;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;
import androidx.core.app.NotificationCompat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.account.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24067f {

    /* renamed from: a */
    public static final int f90654a = 44224;

    /* renamed from: b */
    public static final long f90655b = 50000;

    /* renamed from: c */
    public static PendingIntent m98096c(Context context) {
        return PendingIntent.getBroadcast(context, f90654a, new Intent(context, (Class<?>) CheckAccountStatusReceive.class), 0);
    }

    /* renamed from: a */
    public static void m98094a(Context context) {
        try {
            ((AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM)).cancel(m98096c(context));
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: b */
    public static void m98095b(Context context) {
        try {
            if (!AccountManager.m97946E().m98012c0()) {
                PendingIntent pendingIntentM98096c = m98096c(context);
                AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
                if (Build.VERSION.SDK_INT >= 23) {
                    alarmManager.setExactAndAllowWhileIdle(2, SystemClock.elapsedRealtime() + f90655b, pendingIntentM98096c);
                } else {
                    alarmManager.setWindow(2, SystemClock.elapsedRealtime(), f90655b, pendingIntentM98096c);
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
