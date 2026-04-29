package com.chaoxing.mobile.conferencesw.system;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.IBinder;
import androidx.annotation.Nullable;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.media.audioplayer.p210ui.C6402c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DesktopShareService extends Service {

    /* renamed from: b */
    public static final int f38530b = 111;

    /* renamed from: c */
    public static final String f38531c = "RKCLOUD_DESK_SHARE";

    /* renamed from: a */
    public NotificationManager f38532a;

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        stopForeground(true);
        stopSelf();
        super.onDestroy();
        NotificationManager notificationManager = this.f38532a;
        if (notificationManager != null) {
            notificationManager.cancel(111);
        }
    }

    /* renamed from: a */
    public void m43628a() {
        Bitmap bitmapDecodeResource;
        Intent intent = new Intent(this, (Class<?>) LesssonOnlineActivitySw.class);
        intent.putExtra("fromPop", true);
        intent.addFlags(131072);
        intent.addFlags(268435456);
        PendingIntent activity = PendingIntent.getActivity(this, 0, intent, 0);
        try {
            bitmapDecodeResource = NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C8207R.drawable.ic_launcher_study);
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22955z("DesktopShareService", e11);
        }
        if (bitmapDecodeResource.isRecycled()) {
            bitmapDecodeResource = null;
        }
        Notification.Builder when = new Notification.Builder(getApplicationContext()).setLargeIcon(bitmapDecodeResource).setSmallIcon(C8207R.drawable.ic_launcher_study).setContentTitle(getString(C8207R.string.app_name)).setContentIntent(activity).setContentText("桌面共享中......").setWhen(System.currentTimeMillis());
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 26) {
            when.setChannelId(f38531c);
        }
        if (i11 >= 26) {
            NotificationChannel notificationChannelM23248a = C6402c.m23248a(f38531c, f38531c, 4);
            notificationChannelM23248a.enableVibration(false);
            notificationChannelM23248a.setSound(null, null);
            this.f38532a.createNotificationChannel(notificationChannelM23248a);
        }
        Notification notificationBuild = when.build();
        if (i11 >= 29) {
            startForeground(111, notificationBuild, 32);
        } else {
            startForeground(111, notificationBuild);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        this.f38532a = (NotificationManager) getSystemService("notification");
        m43628a();
        super.onCreate();
    }
}
