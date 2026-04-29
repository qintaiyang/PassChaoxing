package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.DisplayMetrics;
import com.chaoxing.android.media.audioplayer.p210ui.C6401b;
import com.chaoxing.android.media.audioplayer.p210ui.C6402c;
import com.chaoxing.android.media.audioplayer.p210ui.C6411l;
import com.chaoxing.mobile.common.C10887i;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31891aw;
import com.xiaomi.push.C32097j;
import com.xiaomi.push.EnumC32041gk;
import io.noties.markwon.ext.latex.C34207e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(24)
/* renamed from: com.xiaomi.push.service.ad */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class C32150ad {

    /* renamed from: a */
    private static C32150ad f123919a = new C32150ad();

    /* renamed from: a */
    private SpannableString f123920a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.ad$a */
    public class a {

        /* renamed from: a */
        List<b> f123922a;

        /* renamed from: b */
        List<b> f123923b;

        private a() {
            this.f123922a = new ArrayList();
            this.f123923b = new ArrayList();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.ad$b */
    public class b {

        /* renamed from: a */
        int f123924a;

        /* renamed from: a */
        Notification f123925a;

        public b(int i11, Notification notification) {
            this.f123924a = i11;
            this.f123925a = notification;
        }

        public String toString() {
            return "id:" + this.f123924a;
        }
    }

    /* renamed from: a */
    public static C32150ad m130727a() {
        return f123919a;
    }

    /* renamed from: b */
    private boolean m130740b(Context context) {
        return C32154ah.m130805a(context).m130817a(EnumC32041gk.NotificationAutoGroupSwitch.m129895a(), true);
    }

    /* renamed from: a */
    private boolean m130734a() {
        return Build.VERSION.SDK_INT >= 24;
    }

    private C32150ad() {
    }

    /* renamed from: a */
    private boolean m130736a(Context context) {
        if (m130740b(context) && C32152af.m130764a(context)) {
            return C32154ah.m130805a(context).m130817a(EnumC32041gk.LatestNotificationNotIntoGroupSwitch.m129895a(), false);
        }
        return false;
    }

    /* renamed from: b */
    private String m130737b(Notification notification) {
        if (notification == null) {
            return null;
        }
        return m130739b(notification) ? m130728a(notification) : notification.getGroup();
    }

    /* renamed from: b */
    private boolean m130739b(Notification notification) {
        Bundle bundle;
        if (notification == null || notification.getGroup() == null || (bundle = notification.extras) == null) {
            return false;
        }
        return notification.getGroup().equals(String.format("pushmask_%s_%s", Long.valueOf(bundle.getLong("push_src_group_time")), m130728a(notification)));
    }

    /* renamed from: a */
    private String m130728a(Notification notification) {
        Bundle bundle;
        if (notification == null || (bundle = notification.extras) == null) {
            return null;
        }
        return bundle.getString("push_src_group_name");
    }

    /* renamed from: a */
    private boolean m130735a(Notification notification) {
        if (notification == null) {
            return false;
        }
        Object objM128703a = C31891aw.m128703a((Object) notification, "isGroupSummary", (Object[]) null);
        if (objM128703a instanceof Boolean) {
            return ((Boolean) objM128703a).booleanValue();
        }
        return false;
    }

    /* renamed from: b */
    private void m130738b(Context context, int i11, Notification notification) {
        String strM130804c = C32153ag.m130804c(notification);
        if (TextUtils.isEmpty(strM130804c)) {
            AbstractC31818b.m128227a("group restore not extract pkg from notification:" + i11);
            return;
        }
        C32152af c32152afM130756a = C32152af.m130756a(context, strM130804c);
        List<StatusBarNotification> listM130729a = m130729a(c32152afM130756a);
        if (listM130729a == null) {
            AbstractC31818b.m128227a("group restore not get notifications");
            return;
        }
        for (StatusBarNotification statusBarNotification : listM130729a) {
            Notification notification2 = statusBarNotification.getNotification();
            if (notification2 != null && m130739b(notification2) && statusBarNotification.getId() != i11) {
                Notification.Builder builderRecoverBuilder = Notification.Builder.recoverBuilder(context, statusBarNotification.getNotification());
                builderRecoverBuilder.setGroup(m130728a(notification2));
                C32153ag.m130797a(builderRecoverBuilder, m130735a(notification2));
                c32152afM130756a.m130774a(statusBarNotification.getId(), builderRecoverBuilder.build());
                AbstractC31818b.m128236b("group restore notification:" + statusBarNotification.getId());
            }
        }
    }

    /* renamed from: a */
    public String m130741a(Context context, Notification.Builder builder, String str) {
        if (!m130734a() || !m130736a(context)) {
            return str;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Bundle extras = builder.getExtras();
        extras.putString("push_src_group_name", str);
        extras.putLong("push_src_group_time", jCurrentTimeMillis);
        return String.format("pushmask_%s_%s", Long.valueOf(jCurrentTimeMillis), str);
    }

    /* renamed from: a */
    public void m130742a(Context context, int i11, Notification notification) {
        if (m130734a()) {
            if (m130736a(context)) {
                try {
                    m130738b(context, i11, notification);
                } catch (Exception e11) {
                    AbstractC31818b.m128227a("group notify handle restore error " + e11);
                }
            }
            if (m130740b(context)) {
                try {
                    m130730a(context, i11, notification, true);
                } catch (Exception e12) {
                    AbstractC31818b.m128227a("group notify handle auto error " + e12);
                }
            }
        }
    }

    /* renamed from: a */
    private void m130730a(Context context, int i11, Notification notification, boolean z11) {
        Notification notification2;
        String strM130804c = C32153ag.m130804c(notification);
        if (TextUtils.isEmpty(strM130804c)) {
            AbstractC31818b.m128227a("group auto not extract pkg from notification:" + i11);
            return;
        }
        List<StatusBarNotification> listM130729a = m130729a(C32152af.m130756a(context, strM130804c));
        if (listM130729a == null) {
            AbstractC31818b.m128227a("group auto not get notifications");
            return;
        }
        String strM130737b = m130737b(notification);
        HashMap map = new HashMap();
        for (StatusBarNotification statusBarNotification : listM130729a) {
            if (statusBarNotification.getNotification() != null && statusBarNotification.getId() != i11) {
                m130733a(map, statusBarNotification);
            }
        }
        for (Map.Entry<String, a> entry : map.entrySet()) {
            String key = entry.getKey();
            if (!TextUtils.isEmpty(key)) {
                a value = entry.getValue();
                if (z11 && key.equals(strM130737b) && !m130739b(notification)) {
                    b bVar = new b(i11, notification);
                    if (m130735a(notification)) {
                        value.f123923b.add(bVar);
                    } else {
                        value.f123922a.add(bVar);
                    }
                }
                int size = value.f123922a.size();
                if (value.f123923b.size() <= 0) {
                    if (z11 && size >= 2) {
                        m130732a(context, strM130804c, key, value.f123922a.get(0).f123925a);
                    }
                } else if (size <= 0) {
                    m130731a(context, strM130804c, key);
                } else if (C32154ah.m130805a(context).m130817a(EnumC32041gk.NotificationGroupUpdateTimeSwitch.m129895a(), false) && (notification2 = value.f123923b.get(0).f123925a) != null) {
                    notification2.when = System.currentTimeMillis();
                    m130732a(context, strM130804c, key, notification2);
                }
            }
        }
    }

    /* renamed from: a */
    private void m130733a(Map<String, a> map, StatusBarNotification statusBarNotification) {
        String strM130737b = m130737b(statusBarNotification.getNotification());
        a aVar = map.get(strM130737b);
        if (aVar == null) {
            aVar = new a();
            map.put(strM130737b, aVar);
        }
        b bVar = new b(statusBarNotification.getId(), statusBarNotification.getNotification());
        if (m130735a(statusBarNotification.getNotification())) {
            aVar.f123923b.add(bVar);
        } else {
            aVar.f123922a.add(bVar);
        }
    }

    /* renamed from: a */
    private SpannableString m130726a(Context context, String str) {
        Resources resources;
        DisplayMetrics displayMetrics;
        int iMax;
        if (this.f123920a == null) {
            int i11 = (context == null || (resources = context.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null || (iMax = Math.max(displayMetrics.heightPixels, displayMetrics.widthPixels)) <= 0) ? 200 : iMax / 16;
            if (TextUtils.isEmpty(str)) {
                str = "新消息";
            }
            StringBuilder sb2 = new StringBuilder(str.length() + i11 + 12);
            sb2.append(str);
            for (int i12 = 0; i12 < i11; i12++) {
                sb2.append(C34207e.f129636e);
            }
            sb2.append("GroupSummary");
            SpannableString spannableString = new SpannableString(sb2.toString());
            spannableString.setSpan(new ForegroundColorSpan(0), str.length(), sb2.length(), 33);
            this.f123920a = spannableString;
        }
        return this.f123920a;
    }

    /* renamed from: a */
    private void m130732a(Context context, String str, String str2, Notification notification) {
        Notification.Builder defaults;
        try {
            if (TextUtils.isEmpty(str2)) {
                AbstractC31818b.m128227a("group show summary group is null");
                return;
            }
            int iM130782a = C32153ag.m130782a(context, str);
            if (iM130782a == 0) {
                AbstractC31818b.m128227a("group show summary not get icon from " + str);
                return;
            }
            C32152af c32152afM130756a = C32152af.m130756a(context, str);
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 26) {
                String strM130780c = c32152afM130756a.m130780c(notification.getChannelId(), "groupSummary");
                NotificationChannel notificationChannelM130768a = c32152afM130756a.m130768a(strM130780c);
                if ("groupSummary".equals(strM130780c) && notificationChannelM130768a == null) {
                    C10887i.m41495a();
                    c32152afM130756a.m130775a(C6402c.m23248a(strM130780c, "group_summary", 3));
                }
                C6401b.m23247a();
                defaults = C6411l.m23257a(context, strM130780c);
            } else {
                defaults = new Notification.Builder(context).setPriority(0).setDefaults(-1);
            }
            C32153ag.m130797a(defaults, true);
            Notification notificationBuild = defaults.setContentTitle(m130726a(context, "新消息")).setContentText("你有一条新消息").setSmallIcon(Icon.createWithResource(str, iM130782a)).setAutoCancel(true).setGroup(str2).setGroupSummary(true).build();
            if (i11 >= 31) {
                notificationBuild.contentIntent = m130725a(context, str);
            }
            if (!C32097j.m130570c() && "com.xiaomi.xmsf".equals(context.getPackageName())) {
                C32153ag.m130792a(notificationBuild, str);
            }
            int iM130724a = m130724a(str, str2);
            c32152afM130756a.m130774a(iM130724a, notificationBuild);
            AbstractC31818b.m128236b("group show summary notify:" + iM130724a);
        } catch (Exception e11) {
            AbstractC31818b.m128227a("group show summary error " + e11);
        }
    }

    /* renamed from: a */
    private PendingIntent m130725a(Context context, String str) {
        if (context == null && TextUtils.isEmpty(str)) {
            AbstractC31818b.m128227a("ctx or pkg must not be null in getting launch intent");
            return null;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                AbstractC31818b.m128227a("pm must not be null in getting launch intent");
                return null;
            }
            Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str);
            if (launchIntentForPackage == null) {
                AbstractC31818b.m128227a("targetIntent must not be null in getting launch intent");
                return null;
            }
            launchIntentForPackage.addFlags(268435456);
            if (Build.VERSION.SDK_INT >= 31) {
                return PendingIntent.getActivity(context, 0, launchIntentForPackage, 33554432);
            }
            return PendingIntent.getActivity(context, 0, launchIntentForPackage, 0);
        } catch (Throwable th2) {
            AbstractC31818b.m128241d("error occurred during getting launch pendingIntent. exception:" + th2);
            return null;
        }
    }

    /* renamed from: a */
    private void m130731a(Context context, String str, String str2) {
        AbstractC31818b.m128236b("group cancel summary:" + str2);
        C32152af.m130756a(context, str).m130773a(m130724a(str, str2));
    }

    /* renamed from: a */
    private int m130724a(String str, String str2) {
        return ("GroupSummary" + str + str2).hashCode();
    }

    /* renamed from: a */
    private List<StatusBarNotification> m130729a(C32152af c32152af) {
        List<StatusBarNotification> listM130779b = c32152af != null ? c32152af.m130779b() : null;
        if (listM130779b == null || listM130779b.size() == 0) {
            return null;
        }
        return listM130779b;
    }
}
