package com.meizu.p339e;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.meizu.cloud.pushinternal.DebugLogger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"MissingPermission"})
/* renamed from: com.meizu.e.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28920a {

    /* renamed from: a */
    private AlarmManager f108812a;

    /* renamed from: b */
    private Context f108813b;

    /* renamed from: c */
    private Runnable f108814c;

    /* renamed from: d */
    private long f108815d;

    /* renamed from: e */
    private int f108816e;

    /* renamed from: f */
    private b f108817f;

    /* renamed from: g */
    private PendingIntent f108818g;

    /* renamed from: h */
    private String f108819h;

    /* renamed from: i */
    private boolean f108820i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.e.a$b */
    public class b extends BroadcastReceiver {
        private b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !intent.getAction().equals("alarm.util")) {
                return;
            }
            DebugLogger.m115485i("AlarmUtils", "on receive delayed task, keyword: " + C28920a.this.f108819h);
            C28920a.this.f108820i = true;
            C28920a.this.m115608b();
            C28920a.this.f108814c.run();
        }
    }

    public C28920a(Context context, Runnable runnable, long j11) {
        this(context, runnable, j11, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m115608b() {
        try {
            b bVar = this.f108817f;
            if (bVar != null) {
                this.f108813b.unregisterReceiver(bVar);
                this.f108817f = null;
            }
        } catch (Exception e11) {
            DebugLogger.m115483e("AlarmUtils", "clean error, " + e11.getMessage());
        }
    }

    public C28920a(Context context, Runnable runnable, long j11, boolean z11) {
        Context applicationContext = context.getApplicationContext();
        this.f108813b = applicationContext;
        this.f108814c = runnable;
        this.f108815d = j11;
        this.f108816e = !z11 ? 1 : 0;
        this.f108812a = (AlarmManager) applicationContext.getSystemService(NotificationCompat.CATEGORY_ALARM);
        this.f108820i = true;
    }

    /* renamed from: a */
    public void m115611a() {
        if (this.f108812a != null && this.f108818g != null && !this.f108820i) {
            DebugLogger.m115485i("AlarmUtils", "cancel  delayed task, keyword: " + this.f108819h);
            this.f108812a.cancel(this.f108818g);
        }
        m115608b();
    }

    /* renamed from: c */
    public boolean m115612c() {
        if (!this.f108820i) {
            DebugLogger.m115483e("AlarmUtils", "last task not completed");
            return false;
        }
        this.f108820i = false;
        b bVar = new b();
        this.f108817f = bVar;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 33) {
            this.f108813b.registerReceiver(bVar, new IntentFilter("alarm.util"), 4);
        } else {
            this.f108813b.registerReceiver(bVar, new IntentFilter("alarm.util"));
        }
        this.f108819h = String.valueOf(System.currentTimeMillis());
        this.f108818g = PendingIntent.getBroadcast(this.f108813b, 0, new Intent("alarm.util"), 1140850688);
        if (i11 >= 23) {
            this.f108812a.setExactAndAllowWhileIdle(this.f108816e, System.currentTimeMillis() + this.f108815d, this.f108818g);
        } else {
            this.f108812a.setExact(this.f108816e, System.currentTimeMillis() + this.f108815d, this.f108818g);
        }
        DebugLogger.m115485i("AlarmUtils", "start delayed task, keyword: " + this.f108819h);
        return true;
    }
}
