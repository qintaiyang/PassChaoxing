package com.baidu.mshield.p136x0.p138d;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.baidu.geofence.GeoFence;
import com.baidu.mshield.p136x0.p141f.C4565a;
import com.baidu.mshield.p136x0.p147l.C4574a;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.d.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4553b {

    /* renamed from: a */
    public static boolean f12659a;

    /* renamed from: a */
    public static void m12291a(Context context, long j9) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
            Intent intent = new Intent("com.baidu.mshield.x0.alarm.action");
            intent.setPackage(context.getPackageName());
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 100, intent, Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728);
            try {
                alarmManager.cancel(broadcast);
            } catch (Throwable th) {
                C4555d.m12313a(th);
            }
            alarmManager.set(1, System.currentTimeMillis() + j9, broadcast);
        } catch (Throwable th2) {
            C4555d.m12313a(th2);
        }
    }

    /* renamed from: b */
    public static int m12295b(Context context) {
        try {
            String strM12434c = new C4574a(context).m12434c("plc33");
            if (!TextUtils.isEmpty(strM12434c)) {
                return new JSONObject(strM12434c).optJSONObject(GeoFence.BUNDLE_KEY_FENCE).optInt(DispatchConstants.TIMESTAMP, 60);
            }
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
        return 60;
    }

    /* renamed from: c */
    public static void m12296c(Context context) {
        int iM12428b = new C4574a(context).m12428b();
        if (iM12428b == 0) {
            iM12428b = 24;
        }
        m12293a(context, "com.baidu.mshield.x0.detect.app.fr", iM12428b * 3600000, 1);
    }

    /* renamed from: a */
    public static void m12290a(Context context) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
            Intent intent = new Intent("com.baidu.mshield.x0.alarm.action");
            intent.setPackage(context.getPackageName());
            alarmManager.cancel(PendingIntent.getBroadcast(context, 100, intent, Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728));
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
    }

    /* renamed from: a */
    public static void m12294a(Context context, boolean z9) {
        f12659a = z9;
        m12292a(context, new C4574a(context));
        m12296c(context);
        f12659a = false;
    }

    /* renamed from: a */
    public static void m12293a(Context context, String str, long j9, int i9) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() + j9;
            C4552a c4552a = new C4552a();
            c4552a.f12656a = str;
            c4552a.f12658c = jCurrentTimeMillis;
            c4552a.f12657b = i9;
            C4552a c4552aM12372a = C4565a.m12368a(context).m12372a(str);
            if (c4552aM12372a != null) {
                long j10 = c4552aM12372a.f12658c;
                long jM12459n = new C4574a(context).m12459n();
                if (!f12659a && j10 >= jM12459n) {
                    c4552a.f12658c = j10;
                }
            }
            C4565a.m12368a(context).m12371a(c4552a);
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
    }

    /* renamed from: a */
    public static void m12292a(Context context, C4574a c4574a) {
        if (c4574a == null) {
            c4574a = new C4574a(context);
        }
        m12293a(context, "com.baidu.mshield.x0.timer.pp.action", c4574a.m12458m() * 60000, 0);
    }
}
