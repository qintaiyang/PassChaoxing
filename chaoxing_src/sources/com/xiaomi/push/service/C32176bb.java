package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.Notification;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31873ae;
import com.xiaomi.push.C31891aw;
import com.xiaomi.push.C32097j;
import com.xiaomi.push.C32107s;
import com.xiaomi.push.NotificationBuilderC31971dv;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.bb */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32176bb {
    /* renamed from: a */
    public static void m130945a(Context context, Map<String, String> map, NotificationBuilderC31971dv notificationBuilderC31971dv, long j11) {
        if (map == null || notificationBuilderC31971dv == null || !C32097j.m130562a(context) || !m130946a(map)) {
            return;
        }
        int iM130940a = m130940a(map);
        int iM130947b = m130947b(map);
        if (iM130940a <= 0 || iM130947b > iM130940a) {
            AbstractC31818b.m128241d("set top notification failed - period:" + iM130940a + " frequency:" + iM130947b);
            return;
        }
        notificationBuilderC31971dv.setPriority(2);
        Bundle bundle = new Bundle();
        bundle.putLong("mipush_org_when", j11);
        bundle.putBoolean("mipush_n_top_flag", true);
        if (iM130947b > 0) {
            bundle.putInt("mipush_n_top_fre", iM130947b);
        }
        bundle.putInt("mipush_n_top_prd", iM130940a);
        notificationBuilderC31971dv.addExtras(bundle);
    }

    /* renamed from: b */
    private static int m130947b(Map<String, String> map) {
        return Math.max(0, C32107s.m130606a(map.get("notification_top_frequency"), 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(19)
    /* renamed from: c */
    public static void m130950c(Context context, String str, int i11, String str2, Notification notification) {
        C32152af c32152afM130756a;
        Notification notificationM130941a;
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || Build.VERSION.SDK_INT < 26 || (notificationM130941a = m130941a(notification, i11, str2, (c32152afM130756a = C32152af.m130756a(context, str)))) == null) {
            return;
        }
        boolean z11 = notification != null;
        if (notificationM130941a.getGroupAlertBehavior() != 1) {
            C31891aw.m128708a((Object) notificationM130941a, "mGroupAlertBehavior", (Object) 1);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j11 = notificationM130941a.extras.getLong("mipush_org_when", 0L);
        int i12 = notificationM130941a.extras.getInt("mipush_n_top_fre", 0);
        int iMin = notificationM130941a.extras.getInt("mipush_n_top_prd", 0);
        if (iMin <= 0 || iMin < i12) {
            return;
        }
        long j12 = j11 + (iMin * 1000);
        if (j11 >= jCurrentTimeMillis || jCurrentTimeMillis >= j12) {
            iMin = 0;
        } else if (i12 > 0) {
            iMin = (int) Math.min((j12 - jCurrentTimeMillis) / 1000, i12);
        }
        if (!z11) {
            if (iMin > 0) {
                notificationM130941a.when = jCurrentTimeMillis;
                AbstractC31818b.m128227a("update top notification: " + str2);
                c32152afM130756a.m130774a(i11, notificationM130941a);
            } else {
                Notification.Builder builderRecoverBuilder = Notification.Builder.recoverBuilder(context, notificationM130941a);
                builderRecoverBuilder.setPriority(0);
                builderRecoverBuilder.setWhen(jCurrentTimeMillis);
                Bundle extras = builderRecoverBuilder.getExtras();
                if (extras != null) {
                    extras.remove("mipush_n_top_flag");
                    extras.remove("mipush_org_when");
                    extras.remove("mipush_n_top_fre");
                    extras.remove("mipush_n_top_prd");
                    builderRecoverBuilder.setExtras(extras);
                }
                AbstractC31818b.m128227a("update top notification to common: " + str2);
                c32152afM130756a.m130774a(i11, builderRecoverBuilder.build());
            }
        }
        if (iMin > 0) {
            AbstractC31818b.m128227a("schedule top notification next update delay: " + iMin);
            C31873ae.m128579a(context).m128590a(m130948b(i11, str2));
            C31873ae.m128579a(context).m128591b(m130942a(context, str, i11, str2, (Notification) null), iMin);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static String m130948b(int i11, String str) {
        return "n_top_update_" + i11 + "_" + str;
    }

    @TargetApi(19)
    /* renamed from: a */
    public static void m130944a(Context context, String str, int i11, String str2, Notification notification) {
        if (C32097j.m130562a(context) && notification != null && notification.extras.getBoolean("mipush_n_top_flag", false)) {
            m130950c(context, str, i11, str2, notification);
        }
    }

    /* renamed from: a */
    private static boolean m130946a(Map<String, String> map) {
        String str = map.get("notification_top_repeat");
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        boolean z11 = Boolean.parseBoolean(str);
        AbstractC31818b.m128239c("top notification' repeat is " + z11);
        return z11;
    }

    /* renamed from: a */
    private static int m130940a(Map<String, String> map) {
        return Math.max(0, C32107s.m130606a(map.get("notification_top_period"), 0));
    }

    @TargetApi(19)
    /* renamed from: a */
    private static Notification m130941a(Notification notification, int i11, String str, C32152af c32152af) {
        if (notification != null) {
            if (str.equals(notification.extras.getString("message_id"))) {
                return notification;
            }
            return null;
        }
        List<StatusBarNotification> listM130779b = c32152af.m130779b();
        if (listM130779b == null) {
            return null;
        }
        for (StatusBarNotification statusBarNotification : listM130779b) {
            Notification notification2 = statusBarNotification.getNotification();
            String string = notification2.extras.getString("message_id");
            if (i11 == statusBarNotification.getId() && str.equals(string)) {
                return notification2;
            }
        }
        return null;
    }

    /* renamed from: a */
    private static C31873ae.a m130942a(final Context context, final String str, final int i11, final String str2, final Notification notification) {
        return new C31873ae.a() { // from class: com.xiaomi.push.service.bb.1
            @Override // com.xiaomi.push.C31873ae.a
            /* renamed from: a */
            public String mo128271a() {
                return C32176bb.m130948b(i11, str2);
            }

            @Override // java.lang.Runnable
            @TargetApi(19)
            public void run() {
                C32176bb.m130950c(context, str, i11, str2, notification);
            }
        };
    }
}
