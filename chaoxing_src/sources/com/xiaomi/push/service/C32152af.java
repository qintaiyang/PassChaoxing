package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import androidx.core.app.C1083i;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31891aw;
import com.xiaomi.push.C32084i;
import com.xiaomi.push.C32097j;
import com.xiaomi.push.EnumC32041gk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.af */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32152af {

    /* renamed from: a */
    private static Context f123934a;

    /* renamed from: a */
    private static Object f123935a;

    /* renamed from: a */
    private static WeakHashMap<Integer, C32152af> f123936a = new WeakHashMap<>();

    /* renamed from: a */
    private static boolean f123937a;

    /* renamed from: a */
    private String f123938a;

    /* renamed from: b */
    private String f123939b;

    /* renamed from: b */
    public static String m130767b(String str, String str2) {
        return m130760a(m130763a() ? "mipush|%s|%s" : "mipush_%s_%s", str, str2);
    }

    /* renamed from: a */
    public Context m130769a() {
        return f123934a;
    }

    /* renamed from: a */
    public String m130770a() {
        return this.f123938a;
    }

    public String toString() {
        return "NotificationManagerHelper{" + this.f123938a + C37850f.f139769d;
    }

    private C32152af(String str) {
        this.f123938a = str;
    }

    /* renamed from: a */
    public static C32152af m130756a(Context context, String str) {
        m130761a(context);
        int iHashCode = str.hashCode();
        C32152af c32152af = f123936a.get(Integer.valueOf(iHashCode));
        if (c32152af != null) {
            return c32152af;
        }
        C32152af c32152af2 = new C32152af(str);
        f123936a.put(Integer.valueOf(iHashCode), c32152af2);
        return c32152af2;
    }

    /* renamed from: c */
    public String m130780c(String str, String str2) {
        if (m130763a()) {
            return str;
        }
        return str2;
    }

    /* renamed from: b */
    private String m130766b(String str) {
        return m130767b(this.f123938a, str);
    }

    /* renamed from: b */
    public String m130778b() {
        if (TextUtils.isEmpty(this.f123939b)) {
            this.f123939b = m130766b("default");
        }
        return this.f123939b;
    }

    /* renamed from: a */
    public static boolean m130764a(Context context) {
        m130761a(context);
        return m130763a();
    }

    /* renamed from: b */
    public List<StatusBarNotification> m130779b() {
        StatusBarNotification[] statusBarNotificationArrM130765a;
        String str = this.f123938a;
        NotificationManager notificationManagerM130755a = m130755a();
        ArrayList arrayList = null;
        try {
            if (m130763a()) {
                int iM130511a = C32084i.m130511a();
                if (iM130511a != -1) {
                    return (List) m130757a(C31891aw.m128703a(f123935a, "getAppActiveNotifications", str, Integer.valueOf(iM130511a)));
                }
            } else {
                if (Build.VERSION.SDK_INT >= 23) {
                    statusBarNotificationArrM130765a = notificationManagerM130755a.getActiveNotifications();
                } else {
                    statusBarNotificationArrM130765a = m130765a();
                }
                if (statusBarNotificationArrM130765a != null && statusBarNotificationArrM130765a.length > 0) {
                    ArrayList arrayList2 = new ArrayList();
                    try {
                        for (StatusBarNotification statusBarNotification : statusBarNotificationArrM130765a) {
                            if (str.equals(C32153ag.m130804c(statusBarNotification.getNotification()))) {
                                arrayList2.add(statusBarNotification);
                            }
                        }
                        return arrayList2;
                    } catch (Throwable th2) {
                        th = th2;
                        arrayList = arrayList2;
                        m130762a("getActiveNotifications error " + th);
                        return arrayList;
                    }
                }
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    public static String m130759a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strM130760a = m130760a("mipush|%s|%s", str2, "");
        return str.startsWith(strM130760a) ? m130760a("mipush_%s_%s", str2, str.replace(strM130760a, "")) : str;
    }

    /* renamed from: a */
    private static void m130761a(Context context) {
        if (f123934a == null) {
            f123934a = context.getApplicationContext();
            NotificationManager notificationManagerM130755a = m130755a();
            Boolean bool = (Boolean) C31891aw.m128703a((Object) notificationManagerM130755a, "isSystemConditionProviderEnabled", "xmsf_fake_condition_provider_path");
            m130762a("fwk is support.init:" + bool);
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            f123937a = zBooleanValue;
            if (zBooleanValue) {
                f123935a = C31891aw.m128703a((Object) notificationManagerM130755a, "getService", new Object[0]);
            }
        }
    }

    /* renamed from: a */
    private static NotificationManager m130755a() {
        return (NotificationManager) f123934a.getSystemService("notification");
    }

    /* renamed from: a */
    private static boolean m130763a() {
        if (C32097j.m130561a() && C32154ah.m130805a(f123934a).m130817a(EnumC32041gk.NotificationBelongToAppSwitch.m129895a(), true)) {
            return f123937a;
        }
        return false;
    }

    /* renamed from: a */
    private static int m130754a(String str) {
        if (Build.VERSION.SDK_INT < 24) {
            return -1;
        }
        try {
            return f123934a.getPackageManager().getPackageUid(str, 0);
        } catch (Exception unused) {
            return -1;
        }
    }

    /* renamed from: a */
    private static Object m130758a(List list) {
        return Class.forName("android.content.pm.ParceledListSlice").getConstructor(List.class).newInstance(list);
    }

    /* renamed from: a */
    private static <T> T m130757a(Object obj) {
        if (obj != null) {
            try {
                return (T) obj.getClass().getMethod("getList", null).invoke(obj, null);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: a */
    private static String m130760a(String str, String str2, String str3) {
        return TextUtils.isEmpty(str) ? "" : String.format(str, str2, str3);
    }

    /* renamed from: a */
    public boolean m130777a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(m130766b(""));
    }

    /* renamed from: a */
    public String m130771a(String str) {
        if (TextUtils.isEmpty(str)) {
            return m130778b();
        }
        return C32097j.m130562a(m130769a()) ? m130766b(str) : str;
    }

    @TargetApi(26)
    /* renamed from: a */
    public void m130775a(NotificationChannel notificationChannel) {
        String str = this.f123938a;
        try {
            if (!m130763a()) {
                m130755a().createNotificationChannel(notificationChannel);
                return;
            }
            int iM130754a = m130754a(str);
            if (iM130754a != -1) {
                C31891aw.m128712b(f123935a, "createNotificationChannelsForPackage", str, Integer.valueOf(iM130754a), m130758a(Arrays.asList(notificationChannel)));
            }
        } catch (Exception e11) {
            m130762a("createNotificationChannel error" + e11);
        }
    }

    @TargetApi(26)
    /* renamed from: a */
    public NotificationChannel m130768a(String str) {
        try {
            if (!m130763a()) {
                return m130755a().getNotificationChannel(str);
            }
            List<NotificationChannel> listM130772a = m130772a();
            if (listM130772a != null) {
                Iterator<NotificationChannel> it = listM130772a.iterator();
                while (it.hasNext()) {
                    NotificationChannel notificationChannelM1572a = C1083i.m1572a(it.next());
                    if (str.equals(notificationChannelM1572a.getId())) {
                        return notificationChannelM1572a;
                    }
                }
            }
            return null;
        } catch (Exception e11) {
            m130762a("getNotificationChannel error" + e11);
            return null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @TargetApi(26)
    /* renamed from: a */
    public List<NotificationChannel> m130772a() {
        String str;
        String str2 = this.f123938a;
        List<NotificationChannel> notificationChannels = null;
        try {
            if (!m130763a()) {
                notificationChannels = m130755a().getNotificationChannels();
                str = "mipush_%s_%s";
            } else {
                int iM130754a = m130754a(str2);
                if (iM130754a != -1) {
                    Object obj = f123935a;
                    Object[] objArr = {str2, Integer.valueOf(iM130754a), Boolean.FALSE};
                    str = "mipush|%s|%s";
                    notificationChannels = (List) m130757a(C31891aw.m128703a(obj, "getNotificationChannelsForPackage", objArr));
                } else {
                    str = null;
                }
            }
            if (!C32097j.m130561a() || notificationChannels == null) {
                return notificationChannels;
            }
            ArrayList arrayList = new ArrayList();
            String strM130760a = m130760a(str, str2, "");
            Iterator<NotificationChannel> it = notificationChannels.iterator();
            while (it.hasNext()) {
                NotificationChannel notificationChannelM1572a = C1083i.m1572a(it.next());
                if (notificationChannelM1572a.getId().startsWith(strM130760a)) {
                    arrayList.add(notificationChannelM1572a);
                }
            }
            return arrayList;
        } catch (Exception e11) {
            m130762a("getNotificationChannels error " + e11);
            return notificationChannels;
        }
    }

    /* renamed from: a */
    public void m130776a(NotificationChannel notificationChannel, boolean z11) {
        String str = this.f123938a;
        try {
            if (z11) {
                int iM130754a = m130754a(str);
                if (iM130754a != -1) {
                    C31891aw.m128712b(f123935a, "updateNotificationChannelForPackage", str, Integer.valueOf(iM130754a), notificationChannel);
                    return;
                }
                return;
            }
            m130775a(notificationChannel);
        } catch (Exception e11) {
            m130762a("updateNotificationChannel error " + e11);
        }
    }

    /* renamed from: a */
    public void m130774a(int i11, Notification notification) {
        String str = this.f123938a;
        NotificationManager notificationManagerM130755a = m130755a();
        try {
            int i12 = Build.VERSION.SDK_INT;
            if (m130763a()) {
                notification.extras.putString("xmsf_target_package", str);
                if (i12 >= 29) {
                    notificationManagerM130755a.notifyAsPackage(str, null, i11, notification);
                    return;
                } else {
                    notificationManagerM130755a.notify(i11, notification);
                    return;
                }
            }
            notificationManagerM130755a.notify(i11, notification);
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public void m130773a(int i11) {
        String str = this.f123938a;
        try {
            if (m130763a()) {
                int iM130511a = C32084i.m130511a();
                String packageName = m130769a().getPackageName();
                if (Build.VERSION.SDK_INT >= 30) {
                    C31891aw.m128712b(f123935a, "cancelNotificationWithTag", str, packageName, null, Integer.valueOf(i11), Integer.valueOf(iM130511a));
                } else {
                    C31891aw.m128712b(f123935a, "cancelNotificationWithTag", str, null, Integer.valueOf(i11), Integer.valueOf(iM130511a));
                }
                m130762a("cancel succ:" + i11);
                return;
            }
            m130755a().cancel(i11);
        } catch (Exception e11) {
            m130762a("cancel error" + e11);
        }
    }

    /* renamed from: a */
    private StatusBarNotification[] m130765a() {
        if (!C32097j.m130562a(m130769a())) {
            return null;
        }
        try {
            Object objM128703a = C31891aw.m128703a(f123935a, "getActiveNotifications", m130769a().getPackageName());
            if (objM128703a instanceof StatusBarNotification[]) {
                return (StatusBarNotification[]) objM128703a;
            }
            return null;
        } catch (Throwable th2) {
            m130762a("getAllNotifications error " + th2);
            return null;
        }
    }

    /* renamed from: a */
    public static void m130762a(String str) {
        AbstractC31818b.m128227a("NMHelper:" + str);
    }
}
