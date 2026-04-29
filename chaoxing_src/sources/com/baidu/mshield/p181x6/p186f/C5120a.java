package com.baidu.mshield.p181x6.p186f;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p181x6.p182b.C5106b;
import com.baidu.mshield.p181x6.p185e.C5112a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.f.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5120a {
    /* renamed from: a */
    public static void m15928a(Context context) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
            Intent intent = new Intent("com.baidu.mshield.x6.alarm.work.finger");
            intent.setPackage(context.getPackageName());
            int i11 = Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728;
            alarmManager.cancel(PendingIntent.getBroadcast(context, 100, intent, i11));
            Intent intent2 = new Intent("com.baidu.mshield.x6.alarm.work.zid");
            intent2.setPackage(context.getPackageName());
            alarmManager.cancel(PendingIntent.getBroadcast(context, 101, intent2, i11));
        } catch (Throwable th2) {
            C5036a.m15290a(th2);
        }
    }

    /* renamed from: b */
    public static void m15929b(Context context) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
            Intent intent = new Intent("com.baidu.mshield.x6.alarm.work.finger");
            intent.setPackage(context.getPackageName());
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 100, intent, Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728);
            try {
                alarmManager.cancel(broadcast);
            } catch (Throwable th2) {
                C5125f.m15966b(th2);
            }
            int iM15785b = new C5106b(context).m15785b();
            C5036a.m15291b("finger alarm interval=" + iM15785b + " Min");
            alarmManager.set(1, System.currentTimeMillis() + (((long) iM15785b) * 60000), broadcast);
        } catch (Throwable th3) {
            C5125f.m15966b(th3);
        }
    }

    /* renamed from: c */
    public static void m15930c(Context context) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
            Intent intent = new Intent("com.baidu.mshield.x6.alarm.work.zid");
            intent.setPackage(context.getPackageName());
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 101, intent, Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728);
            try {
                alarmManager.cancel(broadcast);
            } catch (Throwable th2) {
                C5125f.m15966b(th2);
            }
            C5036a.m15291b("zid alarm interval=" + C5112a.m15898a(context) + " HOUR");
            alarmManager.set(1, System.currentTimeMillis() + (((long) C5112a.m15898a(context)) * 3600000), broadcast);
        } catch (Throwable th3) {
            C5125f.m15966b(th3);
        }
    }
}
