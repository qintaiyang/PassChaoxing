package com.landicorp.android.band.services;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.landicorp.android.band.services.bean.NotificationMessage;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class LDNotificationCenterMonitorService extends NotificationListenerService {
    private static final String CALL = "com.android.incallui";
    public static final String LD_NOTIFICATION_BROADCAST = "com.landicorp.ios.LD_NOTIFICATION_BROADCAST";
    public static final String LD_NOTIFICATION_BROADCAST_STATUS_BAR_NOTIFICATION = "LD_NOTIFICATION_BROADCAST_STATUS_BAR_NOTIFICATION";
    public static final String LD_NOTIFICATION_REMOVE_BROADCAST = "com.landicorp.ios.LD_REMOVE_NOTIFICATION_BROADCAST";
    private static final String LSPHONE = "com.android.dialer";
    private static final String MMS = "com.android.mms";
    private static final String PHONE = "com.android.phone";

    /* renamed from: QQ */
    private static final String f108341QQ = "com.tencent.mobileqq";
    private static final String QQEIM = "com.tencent.eim";
    private static final String QQHD = "com.tencent.minihd.qq";
    private static final String QQINT = "com.tencent.mobileqqi";
    private static final String QQLITE = "com.tencent.qqlite";
    private static final String TIM = "com.tencent.tim";

    /* renamed from: WB */
    private static final String f108342WB = "com.sina.weibo";
    private static final String WB4G = "com.sina.weibog3";
    private static final String WBI = "com.weico.international";
    private static final String WBLITE = "com.sina.weibolite";

    /* renamed from: WX */
    private static final String f108343WX = "com.tencent.mm";
    private final String TAG = LDNotificationCenterMonitorService.class.getSimpleName();

    @Override // android.service.notification.NotificationListenerService
    public void onNotificationPosted(StatusBarNotification statusBarNotification) {
        startService(new Intent(this, (Class<?>) LDDeviceOperatorServices.class));
        if (statusBarNotification == null) {
            return;
        }
        if (statusBarNotification.getPackageName().equalsIgnoreCase("com.tencent.mobileqq") || statusBarNotification.getPackageName().equalsIgnoreCase("com.tencent.mm") || statusBarNotification.getPackageName().equalsIgnoreCase(f108342WB) || statusBarNotification.getPackageName().equalsIgnoreCase(MMS) || statusBarNotification.getPackageName().equalsIgnoreCase(CALL) || statusBarNotification.getPackageName().equalsIgnoreCase(PHONE) || statusBarNotification.getPackageName().equalsIgnoreCase(LSPHONE) || statusBarNotification.getPackageName().equalsIgnoreCase("com.tencent.qqlite") || statusBarNotification.getPackageName().equalsIgnoreCase(QQINT) || statusBarNotification.getPackageName().equalsIgnoreCase("com.tencent.tim") || statusBarNotification.getPackageName().equalsIgnoreCase(QQEIM) || statusBarNotification.getPackageName().equalsIgnoreCase("com.tencent.minihd.qq") || statusBarNotification.getPackageName().equalsIgnoreCase(WB4G) || statusBarNotification.getPackageName().equalsIgnoreCase(WBI) || statusBarNotification.getPackageName().equalsIgnoreCase(WBLITE)) {
            Intent intent = new Intent();
            intent.setAction(LD_NOTIFICATION_BROADCAST);
            NotificationMessage notificationMessage = new NotificationMessage();
            notificationMessage.setPkgName(statusBarNotification.getPackageName());
            String string = statusBarNotification.getNotification().extras.getString(NotificationCompat.EXTRA_TITLE);
            String string2 = statusBarNotification.getNotification().extras.getString(NotificationCompat.EXTRA_TEXT);
            if (string2 == null || string2.contains("触摸即可了解详情或停止应用")) {
                return;
            }
            notificationMessage.setContent(string2);
            notificationMessage.setTitle(string);
            intent.putExtra(LD_NOTIFICATION_BROADCAST_STATUS_BAR_NOTIFICATION, notificationMessage);
            sendBroadcast(intent);
        }
    }

    @Override // android.service.notification.NotificationListenerService
    public void onNotificationRemoved(StatusBarNotification statusBarNotification) {
        if (statusBarNotification == null || statusBarNotification.getPackageName().equalsIgnoreCase("com.tencent.mobileqq") || statusBarNotification.getPackageName().equalsIgnoreCase("com.tencent.mm") || statusBarNotification.getPackageName().equalsIgnoreCase(f108342WB) || statusBarNotification.getPackageName().equalsIgnoreCase(MMS) || statusBarNotification.getPackageName().equalsIgnoreCase(CALL) || statusBarNotification.getPackageName().equalsIgnoreCase(PHONE)) {
            return;
        }
        statusBarNotification.getPackageName().equalsIgnoreCase(LSPHONE);
    }

    public boolean isServiceWork(Context context, String str) throws SecurityException {
        List<ActivityManager.RunningServiceInfo> runningServices = ((ActivityManager) context.getSystemService("activity")).getRunningServices(40);
        if (runningServices.size() <= 0) {
            return false;
        }
        for (int i11 = 0; i11 < runningServices.size(); i11++) {
            if (runningServices.get(i11).service.getClassName().toString().equals(str)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.app.Service
    public void onCreate() {
        Log.e(this.TAG, "onCreate");
        startService(new Intent(this, (Class<?>) LDDeviceOperatorServices.class));
        super.onCreate();
    }

    @Override // android.service.notification.NotificationListenerService, android.app.Service
    public void onDestroy() {
        Log.e(this.TAG, "onDestroy");
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i11, int i12) {
        Log.e(this.TAG, "onStartCommand");
        return super.onStartCommand(intent, i11, i12);
    }

    @Override // android.service.notification.NotificationListenerService
    public void onNotificationRemoved(StatusBarNotification statusBarNotification, NotificationListenerService.RankingMap rankingMap) {
        if (statusBarNotification == null || statusBarNotification.getPackageName().equalsIgnoreCase("com.tencent.mobileqq") || statusBarNotification.getPackageName().equalsIgnoreCase("com.tencent.mm") || statusBarNotification.getPackageName().equalsIgnoreCase(f108342WB) || statusBarNotification.getPackageName().equalsIgnoreCase(MMS) || statusBarNotification.getPackageName().equalsIgnoreCase(CALL) || statusBarNotification.getPackageName().equalsIgnoreCase(PHONE)) {
            return;
        }
        statusBarNotification.getPackageName().equalsIgnoreCase(LSPHONE);
    }

    @Override // android.service.notification.NotificationListenerService
    public void onNotificationPosted(StatusBarNotification statusBarNotification, NotificationListenerService.RankingMap rankingMap) {
        if (statusBarNotification == null) {
            return;
        }
        if (statusBarNotification.getPackageName().equalsIgnoreCase("com.tencent.mobileqq") || statusBarNotification.getPackageName().equalsIgnoreCase("com.tencent.mm") || statusBarNotification.getPackageName().equalsIgnoreCase(f108342WB) || statusBarNotification.getPackageName().equalsIgnoreCase(MMS) || statusBarNotification.getPackageName().equalsIgnoreCase(CALL) || statusBarNotification.getPackageName().equalsIgnoreCase(PHONE) || statusBarNotification.getPackageName().equalsIgnoreCase(LSPHONE)) {
            Intent intent = new Intent();
            intent.setAction(LD_NOTIFICATION_BROADCAST);
            NotificationMessage notificationMessage = new NotificationMessage();
            notificationMessage.setPkgName(statusBarNotification.getPackageName());
            String string = statusBarNotification.getNotification().extras.getString(NotificationCompat.EXTRA_TITLE);
            String string2 = statusBarNotification.getNotification().extras.getString(NotificationCompat.EXTRA_TEXT);
            notificationMessage.setContent(string2);
            notificationMessage.setTitle(string);
            if (string2 == null || string2.contains("触摸即可了解详情或停止应用")) {
                return;
            }
            Log.e("notification", "title:" + string + "text:" + string2);
            intent.putExtra(LD_NOTIFICATION_BROADCAST_STATUS_BAR_NOTIFICATION, notificationMessage);
            sendBroadcast(intent);
        }
    }
}
