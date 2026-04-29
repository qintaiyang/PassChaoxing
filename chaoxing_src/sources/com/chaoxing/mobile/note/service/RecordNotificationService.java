package com.chaoxing.mobile.note.service;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.NotificationChannelInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RecordNotificationService extends Service {

    /* renamed from: c */
    public static final String f62337c = "NotificationService";

    /* renamed from: a */
    public NotificationManager f62338a;

    /* renamed from: b */
    public int f62339b = C8207R.string.notification_record_start;

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return null;
    }

    /* renamed from: a */
    public final void m67707a() {
        Notification notificationBuild = new NotificationCompat.Builder(this, NotificationChannelInfo.CHANNEL_DEFAULT.getChannelId()).setSmallIcon(C8207R.drawable.ic_launcher_study).setTicker("正在录音").setContentTitle(getString(C8207R.string.app_name_study) + getString(C8207R.string.notification_record_start)).setContentText("正在运行").setContentIntent(PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) RecordNotificationService.class), 0)).build();
        this.f62338a.notify(this.f62339b, notificationBuild);
        startForeground(C8207R.string.notification_record_start, notificationBuild);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f62338a = (NotificationManager) getSystemService("notification");
        m67707a();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        NotificationManager notificationManager = this.f62338a;
        if (notificationManager != null) {
            notificationManager.cancel(this.f62339b);
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        return super.onStartCommand(intent, flags, startId);
    }
}
