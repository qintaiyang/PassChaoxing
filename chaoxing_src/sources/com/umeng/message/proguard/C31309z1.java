package com.umeng.message.proguard;

import android.app.Application;
import android.app.Notification;
import android.app.NotificationManager;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.umeng.message.MessageSharedPrefs;
import com.umeng.message.UTrack;
import com.umeng.message.common.UPLog;
import com.umeng.message.entity.UMessage;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.z1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31309z1 extends AbstractRunnableC31266v2 {

    /* renamed from: d */
    public static final Object f120390d = new Object();

    /* renamed from: b */
    public final C31259u6 f120391b;

    /* renamed from: c */
    public long f120392c;

    /* renamed from: a */
    public final Future m126911a() {
        boolean z11;
        Future future = this.f120296a;
        if (future != null && !future.isDone()) {
            return this.f120296a;
        }
        C31259u6 c31259u6 = this.f120391b;
        if (c31259u6 == null) {
            return this.f120296a;
        }
        UMessage uMessage = c31259u6.f120273a;
        if (uMessage == null) {
            return this.f120296a;
        }
        long j11 = this.f120392c;
        if (j11 == 0) {
            this.f120392c = System.currentTimeMillis();
            z11 = true;
        } else {
            boolean zM126866a = AbstractC31273v9.m126866a(j11);
            UPLog.m126627i("Repost", "is today:", Boolean.valueOf(zM126866a));
            if (!zM126866a) {
                return this.f120296a;
            }
            z11 = false;
        }
        Application applicationM126914a = AbstractC31313z5.m126914a();
        int iM126619c = MessageSharedPrefs.getInstance(applicationM126914a).m126619c();
        int iM126873a = MessageSharedPrefs.getInstance(applicationM126914a).f119613b.m126873a(0, "re_pop_cfg");
        UPLog.m126627i("Repost", "total times:", Integer.valueOf(iM126619c), "config:", Integer.valueOf(iM126873a));
        if (iM126619c >= iM126873a) {
            return this.f120296a;
        }
        long repostStart = z11 ? uMessage.getRepostStart() : uMessage.getRepostInterval();
        this.f120296a = AbstractC31173m8.m126782b(this, repostStart, TimeUnit.MINUTES);
        UPLog.m126627i("Repost", "delay:", Long.valueOf(repostStart), "msgId:", uMessage.getMsgId());
        return this.f120296a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            synchronized (f120390d) {
                try {
                    boolean zM126866a = AbstractC31273v9.m126866a(this.f120392c);
                    UPLog.m126627i("Repost", "is today:", Boolean.valueOf(zM126866a));
                    if (!zM126866a) {
                        this.f120296a = null;
                        return;
                    }
                    Application applicationM126914a = AbstractC31313z5.m126914a();
                    NotificationManager notificationManager = (NotificationManager) applicationM126914a.getSystemService("notification");
                    if (notificationManager == null) {
                        this.f120296a = null;
                        UPLog.m126627i("Repost", "mgr null!");
                        return;
                    }
                    StatusBarNotification statusBarNotificationM126910a = m126910a(notificationManager);
                    if (statusBarNotificationM126910a == null) {
                        this.f120296a = null;
                        UPLog.m126627i("Repost", "sbn null! msgId:", this.f120391b.f120273a.getMsgId());
                        return;
                    }
                    int iM126873a = MessageSharedPrefs.getInstance(applicationM126914a).f119613b.m126873a(0, "re_pop_cfg");
                    int iM126619c = MessageSharedPrefs.getInstance(applicationM126914a).m126619c();
                    UPLog.m126627i("Repost", "task total times:", Integer.valueOf(iM126619c), "config:", Integer.valueOf(iM126873a));
                    if (iM126619c >= iM126873a) {
                        return;
                    }
                    Notification notification = statusBarNotificationM126910a.getNotification();
                    if (notification != null) {
                        notificationManager.cancel(this.f120391b.f120273a.getNotifyTag(), this.f120391b.f120273a.getNotifyId());
                        notification.when = System.currentTimeMillis();
                        notificationManager.notify(this.f120391b.f120273a.getNotifyTag(), this.f120391b.f120273a.getNotifyId(), notification);
                        this.f120296a = null;
                        this.f120391b.f120275c++;
                        MessageSharedPrefs.getInstance(applicationM126914a).m126611a(iM126619c + 1);
                        UTrack.getInstance().trackMsgRepost(this.f120391b.f120273a, notification);
                        UPLog.m126627i("Repost", "show msgId:", this.f120391b.f120273a.getMsgId(), "count:", Integer.valueOf(this.f120391b.f120275c));
                        this.f120296a = m126911a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            UPLog.m126625e("Repost", th3);
        }
    }

    public C31309z1(C31259u6 c31259u6) {
        this.f120391b = c31259u6;
    }

    /* renamed from: a */
    public final StatusBarNotification m126910a(NotificationManager notificationManager) {
        StatusBarNotification statusBarNotification;
        boolean z11;
        UMessage uMessage = this.f120391b.f120273a;
        if (Build.VERSION.SDK_INT < 23) {
            return null;
        }
        try {
            StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
            if (activeNotifications != null && activeNotifications.length != 0) {
                int length = activeNotifications.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        statusBarNotification = null;
                        z11 = false;
                        break;
                    }
                    statusBarNotification = activeNotifications[i11];
                    if (TextUtils.equals(statusBarNotification.getTag(), this.f120391b.f120273a.getNotifyTag()) && statusBarNotification.getId() == this.f120391b.f120273a.getNotifyId()) {
                        z11 = true;
                        break;
                    }
                    i11++;
                }
                UPLog.m126627i("Repost", "showing:", Boolean.valueOf(z11), "msgId:", uMessage.getMsgId());
                return statusBarNotification;
            }
            UPLog.m126627i("Repost", "notification list null");
            return null;
        } catch (Throwable th2) {
            UPLog.m126625e("Repost", th2);
            return null;
        }
    }
}
