package fr;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;
import androidx.core.app.NotificationCompat;
import com.chaoxing.reader.pdz.online.OnlineReadReceiver;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: fr.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33131a {

    /* renamed from: d */
    public static volatile C33131a f127371d;

    /* renamed from: a */
    public PendingIntent f127372a;

    /* renamed from: b */
    public long f127373b;

    /* renamed from: c */
    public a f127374c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: fr.a$a */
    public interface a {
        /* renamed from: a */
        void mo96413a();
    }

    /* renamed from: b */
    public static C33131a m134520b() {
        if (f127371d == null) {
            synchronized (C33131a.class) {
                try {
                    if (f127371d == null) {
                        f127371d = new C33131a();
                    }
                } finally {
                }
            }
        }
        return f127371d;
    }

    /* renamed from: e */
    public static void m134521e(Context context) {
        if (f127371d != null) {
            f127371d.m134522a(context);
            f127371d.f127374c = null;
        }
        f127371d = null;
    }

    /* renamed from: a */
    public void m134522a(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        PendingIntent pendingIntent = this.f127372a;
        if (pendingIntent != null) {
            alarmManager.cancel(pendingIntent);
            this.f127372a = null;
        }
    }

    /* renamed from: c */
    public long m134523c() {
        return this.f127373b;
    }

    /* renamed from: d */
    public void m134524d() {
        a aVar = this.f127374c;
        if (aVar != null) {
            aVar.mo96413a();
        }
    }

    /* renamed from: f */
    public void m134525f(a callback) {
        this.f127374c = callback;
    }

    /* renamed from: g */
    public void m134526g(long time) {
        this.f127373b = Math.min(Math.max(0L, time), 600000L);
    }

    /* renamed from: h */
    public void m134527h(Context context) {
        m134528i(context, this.f127373b);
    }

    /* renamed from: i */
    public void m134528i(Context context, long time) {
        if (time <= 0) {
            return;
        }
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        PendingIntent pendingIntent = this.f127372a;
        if (pendingIntent != null) {
            alarmManager.cancel(pendingIntent);
            this.f127372a = null;
        }
        this.f127372a = PendingIntent.getBroadcast(context, 0, new Intent(context, (Class<?>) OnlineReadReceiver.class), 0);
        if (Build.VERSION.SDK_INT >= 23) {
            alarmManager.setExactAndAllowWhileIdle(3, SystemClock.elapsedRealtime() + time, this.f127372a);
        } else {
            alarmManager.setExact(3, SystemClock.elapsedRealtime() + time, this.f127372a);
        }
    }
}
