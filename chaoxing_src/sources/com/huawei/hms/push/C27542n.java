package com.huawei.hms.push;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.chaoxing.android.media.audioplayer.p210ui.C6402c;
import com.chaoxing.mobile.common.C10887i;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.support.api.push.TransActivity;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.ResourceLoaderUtil;
import org.android.agoo.message.MessageService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.push.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27542n {

    /* renamed from: a */
    private static int f103549a;

    /* renamed from: a */
    public static synchronized void m110760a(Context context, C27543o c27543o) {
        int iHashCode;
        int iHashCode2;
        int i11;
        int iHashCode3;
        if (context != null) {
            try {
                if (!m110764a(c27543o)) {
                    HMSLog.m112531d("PushSelfShowLog", "showNotification, the msg id = " + c27543o.m110800o());
                    if (f103549a == 0) {
                        f103549a = (context.getPackageName() + System.currentTimeMillis()).hashCode();
                    }
                    if (TextUtils.isEmpty(c27543o.m110796k())) {
                        String strM110801p = c27543o.m110801p();
                        if (!TextUtils.isEmpty(strM110801p)) {
                            int iHashCode4 = strM110801p.hashCode();
                            c27543o.m110786a(iHashCode4);
                            HMSLog.m112531d("PushSelfShowLog", "notification msgTag = " + iHashCode4);
                        }
                        if (c27543o.m110802r() != -1) {
                            iHashCode = c27543o.m110802r();
                            iHashCode3 = (c27543o.m110795j() + System.currentTimeMillis()).hashCode();
                            i11 = iHashCode3 + 1;
                            iHashCode2 = (c27543o.m110802r() + c27543o.m110795j() + context.getPackageName()).hashCode();
                        } else {
                            int i12 = f103549a;
                            int i13 = i12 + 1;
                            int i14 = i12 + 2;
                            int i15 = i12 + 3;
                            int i16 = i12 + 4;
                            f103549a = i16;
                            iHashCode2 = i16;
                            iHashCode = i13;
                            iHashCode3 = i14;
                            i11 = i15;
                        }
                    } else {
                        iHashCode = (c27543o.m110796k() + c27543o.m110795j()).hashCode();
                        int i17 = f103549a;
                        int i18 = i17 + 1;
                        int i19 = i17 + 2;
                        f103549a = i19;
                        iHashCode2 = (c27543o.m110796k() + c27543o.m110795j() + context.getPackageName()).hashCode();
                        i11 = i19;
                        iHashCode3 = i18;
                    }
                    HMSLog.m112531d("PushSelfShowLog", "notifyId:" + iHashCode + ",openNotifyId:" + iHashCode3 + ",delNotifyId:" + i11 + ",alarmNotifyId:" + iHashCode2);
                    if (c27543o.m110790e() <= 0) {
                        iHashCode2 = 0;
                    }
                    Notification notificationM110756a = C27533e.m110743d() ? m110756a(context, c27543o, new int[]{iHashCode, iHashCode3, i11, iHashCode2}) : null;
                    NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                    if (notificationManager != null && notificationM110756a != null) {
                        if (Build.VERSION.SDK_INT >= 26) {
                            String string = context.getString(ResourceLoaderUtil.getStringId("hms_push_channel"));
                            C10887i.m41495a();
                            notificationManager.createNotificationChannel(C6402c.m23248a("HwPushChannelID", string, 3));
                        }
                        notificationManager.notify(iHashCode, notificationM110756a);
                        C27540l.m110755a(context, c27543o.m110800o(), c27543o.m110787b(), MessageService.MSG_DB_COMPLETE);
                    }
                }
            } finally {
            }
        }
    }

    /* renamed from: b */
    private static PendingIntent m110765b(Context context, C27543o c27543o, int[] iArr) {
        return PendingIntent.getBroadcast(context, iArr[2], m110757a(context, c27543o, iArr, "2", 268435456), C27533e.m110735a());
    }

    /* renamed from: c */
    private static PendingIntent m110768c(Context context, C27543o c27543o, int[] iArr) {
        Intent intentM110757a = m110757a(context, c27543o, iArr, "1", 268435456);
        if (!m110763a()) {
            return PendingIntent.getBroadcast(context, iArr[1], intentM110757a, C27533e.m110735a());
        }
        intentM110757a.setClass(context, TransActivity.class);
        intentM110757a.setFlags(268468224);
        return PendingIntent.getActivity(context, iArr[1], intentM110757a, C27533e.m110735a());
    }

    /* renamed from: d */
    private static void m110770d(C27543o c27543o, Notification.Builder builder) {
        String strM110804t = c27543o.m110804t();
        String strM110794i = c27543o.m110794i();
        if (TextUtils.isEmpty(strM110794i)) {
            builder.setContentText(strM110804t);
            return;
        }
        builder.setContentText(strM110794i);
        if (!TextUtils.isEmpty(strM110804t)) {
            builder.setContentTitle(strM110804t);
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: b */
    private static void m110766b(Context context, Notification.Builder builder, C27543o c27543o) {
        if ("com.huawei.android.pushagent".equals(context.getPackageName())) {
            Bundle bundle = new Bundle();
            String strM110795j = c27543o.m110795j();
            if (TextUtils.isEmpty(strM110795j)) {
                return;
            }
            bundle.putString("hw_origin_sender_package_name", strM110795j);
            builder.setExtras(bundle);
        }
    }

    /* renamed from: c */
    private static void m110769c(C27543o c27543o, Notification.Builder builder) {
        builder.setTicker(c27543o.m110806w());
    }

    /* renamed from: b */
    private static void m110767b(C27543o c27543o, Notification.Builder builder) {
        String strM110803s = c27543o.m110803s();
        if (TextUtils.isEmpty(strM110803s)) {
            return;
        }
        builder.setSubText(strM110803s);
    }

    /* renamed from: a */
    private static boolean m110763a() {
        return Build.VERSION.SDK_INT >= 30;
    }

    /* renamed from: a */
    private static Intent m110757a(Context context, C27543o c27543o, int[] iArr, String str, int i11) {
        Intent intent = new Intent("com.huawei.intent.action.PUSH_DELAY_NOTIFY");
        intent.putExtra("selfshow_info", c27543o.m110799n()).putExtra("selfshow_token", c27543o.m110807x()).putExtra("selfshow_event_id", str).putExtra("selfshow_notify_id", iArr[0]).putExtra("selfshow_auto_clear_id", iArr[3]).setPackage(context.getPackageName()).setFlags(i11);
        return intent;
    }

    /* renamed from: a */
    private static Notification m110756a(Context context, C27543o c27543o, int[] iArr) {
        Notification.Builder builder = new Notification.Builder(context);
        if (C27538j.m110751a(c27543o) == EnumC27539k.STYLE_BIGTEXT) {
            C27538j.m110752a(builder, c27543o.m110791f(), c27543o);
        }
        C27536h.m110747a(context, builder, c27543o);
        m110767b(c27543o, builder);
        m110770d(c27543o, builder);
        m110761a(context, c27543o, builder);
        m110758a(builder);
        m110762a(c27543o, builder);
        m110769c(c27543o, builder);
        builder.setContentIntent(m110768c(context, c27543o, iArr));
        builder.setDeleteIntent(m110765b(context, c27543o, iArr));
        if (Build.VERSION.SDK_INT >= 26) {
            builder.setChannelId("HwPushChannelID");
        }
        m110766b(context, builder, c27543o);
        m110759a(context, builder, c27543o);
        return builder.build();
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    private static void m110759a(Context context, Notification.Builder builder, C27543o c27543o) {
        if (HwBuildEx.VERSION.EMUI_SDK_INT < 11 || !C27533e.m110738a(context)) {
            return;
        }
        Bundle bundle = new Bundle();
        String strM110795j = c27543o.m110795j();
        HMSLog.m112536i("PushSelfShowLog", "the package name of notification is:" + strM110795j);
        if (!TextUtils.isEmpty(strM110795j)) {
            String strM110737a = C27533e.m110737a(context, strM110795j);
            HMSLog.m112536i("PushSelfShowLog", "the app name is:" + strM110737a);
            if (strM110737a != null) {
                bundle.putCharSequence("android.extraAppName", strM110737a);
            }
        }
        builder.setExtras(bundle);
    }

    /* renamed from: a */
    private static void m110761a(Context context, C27543o c27543o, Notification.Builder builder) {
        Bitmap bitmapM110746a = C27536h.m110746a(context, c27543o);
        if (bitmapM110746a != null) {
            builder.setLargeIcon(bitmapM110746a);
        }
    }

    /* renamed from: a */
    private static void m110758a(Notification.Builder builder) {
        builder.setShowWhen(true);
        builder.setWhen(System.currentTimeMillis());
    }

    /* renamed from: a */
    private static void m110762a(C27543o c27543o, Notification.Builder builder) {
        builder.setAutoCancel(c27543o.m110789d() == 1);
        builder.setOngoing(false);
    }

    /* renamed from: a */
    private static boolean m110764a(C27543o c27543o) {
        if (c27543o != null) {
            return TextUtils.isEmpty(c27543o.m110804t()) && TextUtils.isEmpty(c27543o.m110794i());
        }
        return true;
    }
}
