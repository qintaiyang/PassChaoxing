package com.baidu.xclient.gdid.p170d;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.baidu.xclient.gdid.C4848d;
import com.baidu.xclient.gdid.p173j.C4860d;

/* renamed from: com.baidu.xclient.gdid.d.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4849a {

    /* renamed from: a */
    public static long f13739a = 60000;

    /* renamed from: b */
    public static long f13740b = 3600000;

    /* renamed from: c */
    public static long f13741c = 86400000;

    /* renamed from: a */
    public static void m13733a(Context context, long j9) {
        if (j9 <= 0) {
            return;
        }
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
            Intent intent = new Intent(C4850b.f13742a);
            intent.setPackage(C4848d.m13707a().m13710a(context));
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 100, intent, Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728);
            alarmManager.cancel(broadcast);
            alarmManager.set(1, System.currentTimeMillis() + j9, broadcast);
        } catch (Throwable th) {
            C4860d.m13849a(th);
        }
    }
}
