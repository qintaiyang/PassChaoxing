package com.baidu.mshield.p169x0.p171d;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.baidu.mshield.p169x0.p174f.C5091a;
import com.baidu.mshield.p169x0.p180l.C5100a;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.d.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5079b {

    /* renamed from: a */
    public static boolean f14386a;

    /* renamed from: a */
    public static void m15572a(Context context, long j11) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
            Intent intent = new Intent("com.baidu.mshield.x0.alarm.action");
            intent.setPackage(context.getPackageName());
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 100, intent, Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728);
            try {
                alarmManager.cancel(broadcast);
            } catch (Throwable th2) {
                C5081d.m15594a(th2);
            }
            alarmManager.set(1, System.currentTimeMillis() + j11, broadcast);
        } catch (Throwable th3) {
            C5081d.m15594a(th3);
        }
    }

    /* renamed from: b */
    public static int m15576b(Context context) {
        try {
            String strM15715c = new C5100a(context).m15715c("plc33");
            if (!TextUtils.isEmpty(strM15715c)) {
                return new JSONObject(strM15715c).optJSONObject("5").optInt("t", 60);
            }
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
        return 60;
    }

    /* renamed from: c */
    public static void m15577c(Context context) {
        int iM15709b = new C5100a(context).m15709b();
        if (iM15709b == 0) {
            iM15709b = 24;
        }
        m15574a(context, "com.baidu.mshield.x0.detect.app.fr", iM15709b * 3600000, 1);
    }

    /* renamed from: a */
    public static void m15571a(Context context) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
            Intent intent = new Intent("com.baidu.mshield.x0.alarm.action");
            intent.setPackage(context.getPackageName());
            alarmManager.cancel(PendingIntent.getBroadcast(context, 100, intent, Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728));
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
    }

    /* renamed from: a */
    public static void m15575a(Context context, boolean z11) {
        f14386a = z11;
        m15573a(context, new C5100a(context));
        m15577c(context);
        f14386a = false;
    }

    /* renamed from: a */
    public static void m15574a(Context context, String str, long j11, int i11) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() + j11;
            C5078a c5078a = new C5078a();
            c5078a.f14383a = str;
            c5078a.f14385c = jCurrentTimeMillis;
            c5078a.f14384b = i11;
            C5078a c5078aM15653a = C5091a.m15649a(context).m15653a(str);
            if (c5078aM15653a != null) {
                long j12 = c5078aM15653a.f14385c;
                long jM15740n = new C5100a(context).m15740n();
                if (!f14386a && j12 >= jM15740n) {
                    c5078a.f14385c = j12;
                }
            }
            C5091a.m15649a(context).m15652a(c5078a);
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
    }

    /* renamed from: a */
    public static void m15573a(Context context, C5100a c5100a) {
        if (c5100a == null) {
            c5100a = new C5100a(context);
        }
        m15574a(context, "com.baidu.mshield.x0.timer.pp.action", c5100a.m15739m() * 60000, 0);
    }
}
