package com.baidu.mshield.p148x6.p153f;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p148x6.p149b.C4580b;
import com.baidu.mshield.p148x6.p152e.C4586a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.f.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4594a {
    /* renamed from: a */
    public static void m12647a(Context context) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
            Intent intent = new Intent("com.baidu.mshield.x6.alarm.work.finger");
            intent.setPackage(context.getPackageName());
            int i9 = Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728;
            alarmManager.cancel(PendingIntent.getBroadcast(context, 100, intent, i9));
            Intent intent2 = new Intent("com.baidu.mshield.x6.alarm.work.zid");
            intent2.setPackage(context.getPackageName());
            alarmManager.cancel(PendingIntent.getBroadcast(context, 101, intent2, i9));
        } catch (Throwable th) {
            C4510a.m12009a(th);
        }
    }

    /* renamed from: b */
    public static void m12648b(Context context) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
            Intent intent = new Intent("com.baidu.mshield.x6.alarm.work.finger");
            intent.setPackage(context.getPackageName());
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 100, intent, Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728);
            try {
                alarmManager.cancel(broadcast);
            } catch (Throwable th) {
                C4599f.m12685b(th);
            }
            int iM12504b = new C4580b(context).m12504b();
            C4510a.m12010b("finger alarm interval=" + iM12504b + " Min");
            alarmManager.set(1, System.currentTimeMillis() + (((long) iM12504b) * 60000), broadcast);
        } catch (Throwable th2) {
            C4599f.m12685b(th2);
        }
    }

    /* renamed from: c */
    public static void m12649c(Context context) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
            Intent intent = new Intent("com.baidu.mshield.x6.alarm.work.zid");
            intent.setPackage(context.getPackageName());
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 101, intent, Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728);
            try {
                alarmManager.cancel(broadcast);
            } catch (Throwable th) {
                C4599f.m12685b(th);
            }
            C4510a.m12010b("zid alarm interval=" + C4586a.m12617a(context) + " HOUR");
            alarmManager.set(1, System.currentTimeMillis() + (((long) C4586a.m12617a(context)) * 3600000), broadcast);
        } catch (Throwable th2) {
            C4599f.m12685b(th2);
        }
    }
}
