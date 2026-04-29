package com.xiaomi.push;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;
import androidx.core.app.NotificationCompat;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31975dz;
import com.xiaomi.push.service.AbstractC32160an;
import com.xiaomi.push.service.C32199m;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ea */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C31977ea implements C31975dz.a {

    /* renamed from: a */
    protected Context f122489a;

    /* renamed from: a */
    private PendingIntent f122488a = null;

    /* renamed from: a */
    private volatile long f122487a = 0;

    /* renamed from: a */
    public void m129473a(Intent intent, long j11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AlarmManager alarmManager = (AlarmManager) this.f122489a.getSystemService(NotificationCompat.CATEGORY_ALARM);
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            this.f122488a = PendingIntent.getBroadcast(this.f122489a, 0, intent, 33554432);
        } else {
            this.f122488a = PendingIntent.getBroadcast(this.f122489a, 0, intent, 0);
        }
        if (i11 >= 31 && !C32097j.m130562a(this.f122489a)) {
            alarmManager.set(2, j11, this.f122488a);
        } else if (i11 >= 23) {
            C31891aw.m128703a((Object) alarmManager, "setExactAndAllowWhileIdle", 2, Long.valueOf(j11), this.f122488a);
        } else {
            m129472a(alarmManager, j11, this.f122488a);
        }
        AbstractC31818b.m128239c("[Alarm] register timer " + j11);
    }

    public C31977ea(Context context) {
        this.f122489a = null;
        this.f122489a = context;
    }

    /* renamed from: a */
    private void m129472a(AlarmManager alarmManager, long j11, PendingIntent pendingIntent) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            AlarmManager.class.getMethod("setExact", Integer.TYPE, Long.TYPE, PendingIntent.class).invoke(alarmManager, 2, Long.valueOf(j11), pendingIntent);
        } catch (Exception e11) {
            AbstractC31818b.m128241d("[Alarm] invoke setExact method meet error. " + e11);
        }
    }

    @Override // com.xiaomi.push.C31975dz.a
    /* renamed from: a */
    public void mo129465a(boolean z11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        long jM131033a = C32199m.m131014a(this.f122489a).m131033a();
        if (z11 || this.f122487a != 0) {
            if (z11) {
                mo129464a();
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (z11 || this.f122487a == 0) {
                this.f122487a = jElapsedRealtime + (jM131033a - (jElapsedRealtime % jM131033a));
            } else if (this.f122487a <= jElapsedRealtime) {
                this.f122487a += jM131033a;
                if (this.f122487a < jElapsedRealtime) {
                    this.f122487a = jElapsedRealtime + jM131033a;
                }
            }
            Intent intent = new Intent(AbstractC32160an.f124038q);
            intent.setPackage(this.f122489a.getPackageName());
            m129473a(intent, this.f122487a);
        }
    }

    @Override // com.xiaomi.push.C31975dz.a
    /* renamed from: a */
    public void mo129464a() {
        if (this.f122488a != null) {
            try {
                ((AlarmManager) this.f122489a.getSystemService(NotificationCompat.CATEGORY_ALARM)).cancel(this.f122488a);
            } catch (Exception unused) {
            } catch (Throwable th2) {
                this.f122488a = null;
                AbstractC31818b.m128239c("[Alarm] unregister timer");
                this.f122487a = 0L;
                throw th2;
            }
            this.f122488a = null;
            AbstractC31818b.m128239c("[Alarm] unregister timer");
            this.f122487a = 0L;
        }
        this.f122487a = 0L;
    }

    @Override // com.xiaomi.push.C31975dz.a
    /* renamed from: a */
    public boolean mo129466a() {
        return this.f122487a != 0;
    }
}
