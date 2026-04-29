package com.chaoxing.mobile.common.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.media.audioplayer.p210ui.C6402c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.NotificationChannelInfo;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CommonNotificationService extends Service {

    /* renamed from: d */
    public static final String f36902d = "title";

    /* renamed from: e */
    public static final String f36903e = "content";

    /* renamed from: f */
    public static final String f36904f = "PendingIntent";

    /* renamed from: g */
    public static final String f36905g = "CHANNEL_ID";

    /* renamed from: a */
    public NotificationManager f36906a;

    /* renamed from: b */
    public int f36907b = C8207R.string.notification_record_start;

    /* renamed from: c */
    public Bundle f36908c;

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return null;
    }

    /* renamed from: a */
    public final void m41509a() {
        String string;
        PendingIntent pendingIntent;
        String channelId;
        String string2 = getString(C8207R.string.app_name_study) + "正在运行";
        Bundle bundle = this.f36908c;
        Bitmap bitmap = null;
        if (bundle != null) {
            string2 = bundle.getString("title");
            string = this.f36908c.getString("content");
            pendingIntent = (PendingIntent) this.f36908c.getParcelable(f36904f);
            channelId = this.f36908c.getString(f36905g);
        } else {
            string = string2;
            pendingIntent = null;
            channelId = null;
        }
        if (channelId == null) {
            channelId = NotificationChannelInfo.CHANNEL_DEFAULT.getChannelId();
        }
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannelM23248a = C6402c.m23248a(channelId, string2, 4);
            notificationChannelM23248a.enableLights(true);
            notificationChannelM23248a.setShowBadge(true);
            notificationChannelM23248a.enableVibration(false);
            notificationChannelM23248a.setSound(null, null);
            notificationChannelM23248a.setLockscreenVisibility(1);
            ((NotificationManager) getSystemService("notification")).createNotificationChannel(notificationChannelM23248a);
        }
        try {
            Bitmap bitmapDecodeResource = NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C8207R.drawable.ic_launcher_study);
            if (!bitmapDecodeResource.isRecycled()) {
                bitmap = bitmapDecodeResource;
            }
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22955z("CommonNotificationService", e11);
        }
        Notification notificationBuild = new NotificationCompat.Builder(this, channelId).setLargeIcon(bitmap).setSmallIcon(C8207R.drawable.ic_launcher_study).setTicker(string).setContentTitle(string2).setContentText(string).setContentIntent(pendingIntent).setWhen(System.currentTimeMillis()).setOngoing(false).setAutoCancel(true).build();
        notificationBuild.flags = 32;
        this.f36906a.notify(this.f36907b, notificationBuild);
        startForeground(this.f36907b, notificationBuild);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent != null) {
            this.f36908c = intent.getExtras();
        }
        int iOnStartCommand = super.onStartCommand(intent, flags, startId);
        m41509a();
        return iOnStartCommand;
    }

    /* renamed from: b */
    public static void m41507b(Context context, String title, String content, String channelId, PendingIntent pendingIntent) {
        if (C26119y.m106919e0(context)) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) CommonNotificationService.class);
        intent.putExtra("title", title);
        intent.putExtra("content", content);
        intent.putExtra(f36905g, channelId);
        if (pendingIntent != null) {
            intent.putExtra(f36904f, pendingIntent);
        }
        context.startService(intent);
    }

    /* renamed from: c */
    public static void m41508c(Context context) {
        if (C26119y.m106919e0(context)) {
            return;
        }
        context.stopService(new Intent(context, (Class<?>) CommonNotificationService.class));
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f36906a = (NotificationManager) getSystemService("notification");
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        NotificationManager notificationManager = this.f36906a;
        if (notificationManager != null) {
            notificationManager.cancel(this.f36907b);
        }
    }
}
