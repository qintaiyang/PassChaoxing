package com.baidu.xclient.gdid.p203d;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.baidu.xclient.gdid.C5374d;
import com.baidu.xclient.gdid.p206j.C5386d;

/* renamed from: com.baidu.xclient.gdid.d.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5375a {

    /* renamed from: a */
    public static long f15466a = 60000;

    /* renamed from: b */
    public static long f15467b = 3600000;

    /* renamed from: c */
    public static long f15468c = 86400000;

    /* renamed from: a */
    public static void m17014a(Context context, long j11) {
        if (j11 <= 0) {
            return;
        }
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
            Intent intent = new Intent(C5376b.f15469a);
            intent.setPackage(C5374d.m16988a().m16991a(context));
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 100, intent, Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728);
            alarmManager.cancel(broadcast);
            alarmManager.set(1, System.currentTimeMillis() + j11, broadcast);
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
        }
    }
}
