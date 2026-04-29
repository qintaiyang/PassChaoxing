package com.xiaomi.push.service;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.RemoteViews;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31873ae;
import com.xiaomi.push.C31891aw;
import com.xiaomi.push.C31969dt;
import com.xiaomi.push.C32030g;
import com.xiaomi.push.C32049gs;
import com.xiaomi.push.C32059hb;
import com.xiaomi.push.C32097j;
import com.xiaomi.push.C32107s;
import com.xiaomi.push.EnumC32036gf;
import com.xiaomi.push.NotificationBuilderC31970du;
import com.xiaomi.push.NotificationBuilderC31971dv;
import com.xiaomi.push.NotificationBuilderC31972dw;
import com.xiaomi.push.service.C32151ae;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32211x {

    /* renamed from: a */
    public static long f124224a;

    /* renamed from: a */
    private static volatile AbstractC32148ab f124225a;

    /* renamed from: a */
    private static final LinkedList<Pair<Integer, C32059hb>> f124226a = new LinkedList<>();

    /* renamed from: a */
    private static ExecutorService f124227a = Executors.newCachedThreadPool();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.xiaomi.push.service.x$a */
    public static class a implements Callable<Bitmap> {

        /* renamed from: a */
        private Context f124231a;

        /* renamed from: a */
        private String f124232a;

        /* renamed from: a */
        private boolean f124233a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(String str, Context context, boolean z11) {
            this.f124231a = context;
            this.f124232a = str;
            this.f124233a = z11;
        }

        /* renamed from: a */
        public Bitmap m131234a() {
            if (TextUtils.isEmpty(this.f124232a)) {
                AbstractC31818b.m128227a("Failed get online picture/icon resource cause picUrl is empty");
                return null;
            }
            if (!this.f124232a.startsWith("http")) {
                Bitmap bitmapM130744a = C32151ae.m130744a(this.f124231a, this.f124232a);
                if (bitmapM130744a == null) {
                    AbstractC31818b.m128227a("Failed get online picture/icon resource");
                }
                return bitmapM130744a;
            }
            C32151ae.b bVarM130746a = C32151ae.m130746a(this.f124231a, this.f124232a, this.f124233a);
            if (bVarM130746a != null) {
                return bVarM130746a.f123933a;
            }
            AbstractC31818b.m128227a("Failed get online picture/icon resource");
            return null;
        }

        @Override // java.util.concurrent.Callable
        public /* synthetic */ Bitmap call() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Bitmap bitmapM131234a = m131234a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bitmapM131234a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.x$b */
    public static class b {

        /* renamed from: a */
        long f124234a = 0;

        /* renamed from: a */
        Notification f124235a;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.x$c */
    public static class c {

        /* renamed from: a */
        public String f124237a;

        /* renamed from: a */
        public long f124236a = 0;

        /* renamed from: a */
        public boolean f124238a = false;
    }

    /* renamed from: a */
    public static boolean m131212a(Context context, String str) {
        return C32030g.m129819b(context, str);
    }

    /* renamed from: b */
    private static boolean m131228b(Map<String, String> map) {
        if (map != null) {
            return "6".equals(map.get("notification_style_type"));
        }
        AbstractC31818b.m128227a("meta extra is null");
        return false;
    }

    /* renamed from: c */
    public static void m131230c(Context context, String str) {
        context.getSharedPreferences("pref_notify_type", 0).edit().remove(str).commit();
    }

    /* renamed from: a */
    public static boolean m131213a(Context context, String str, boolean z11) {
        return C32097j.m130561a() && !z11 && m131212a(context, str);
    }

    /* renamed from: c */
    public static boolean m131231c(C32059hb c32059hb) {
        C32049gs c32049gsM130145a = c32059hb.m130145a();
        return m131214a(c32049gsM130145a) && c32049gsM130145a.f123267b == 0 && !m131215a(c32059hb);
    }

    /* renamed from: d */
    public static boolean m131232d(C32059hb c32059hb) {
        if (c32059hb.m130144a() == EnumC32036gf.Registration) {
            return true;
        }
        return false;
    }

    /* renamed from: e */
    public static boolean m131233e(C32059hb c32059hb) {
        if (!m131215a(c32059hb) && !m131231c(c32059hb) && !m131227b(c32059hb)) {
            return false;
        }
        return true;
    }

    /* renamed from: a */
    public static c m131197a(Context context, C32059hb c32059hb, byte[] bArr) throws PackageManager.NameNotFoundException, NumberFormatException {
        int iM129992c;
        Map<String, String> mapM129978a;
        int i11;
        c cVar = new c();
        C32030g.b bVarM129810a = C32030g.m129810a(context, m131199a(c32059hb), true);
        C32049gs c32049gsM130145a = c32059hb.m130145a();
        if (c32049gsM130145a != null) {
            iM129992c = c32049gsM130145a.m129992c();
            mapM129978a = c32049gsM130145a.m129978a();
        } else {
            iM129992c = 0;
            mapM129978a = null;
        }
        final int iM130610b = C32107s.m130610b(m131199a(c32059hb), iM129992c);
        if (C32097j.m130562a(context) && bVarM129810a == C32030g.b.NOT_ALLOWED) {
            if (c32049gsM130145a != null) {
                C31969dt.m129410a(context.getApplicationContext()).m129417a(c32059hb.m130160b(), m131222b(c32059hb), c32049gsM130145a.m129977a(), "10:" + m131199a(c32059hb));
            }
            AbstractC31818b.m128227a("Do not notify because user block " + m131199a(c32059hb) + "‘s notification");
            return cVar;
        }
        if (C32097j.m130562a(context) && f124225a != null && f124225a.m130708a(context, iM130610b, m131199a(c32059hb), mapM129978a)) {
            if (c32049gsM130145a != null) {
                C31969dt.m129410a(context.getApplicationContext()).m129417a(c32059hb.m130160b(), m131222b(c32059hb), c32049gsM130145a.m129977a(), "14:" + m131199a(c32059hb));
            }
            AbstractC31818b.m128227a("Do not notify because card notification is canceled or sequence incorrect");
            return cVar;
        }
        RemoteViews remoteViewsM131194a = m131194a(context, c32059hb, bArr);
        PendingIntent pendingIntentM131185a = m131185a(context, c32059hb, c32059hb.m130160b(), bArr, iM130610b);
        if (pendingIntentM131185a == null) {
            if (c32049gsM130145a != null) {
                C31969dt.m129410a(context.getApplicationContext()).m129417a(c32059hb.m130160b(), m131222b(c32059hb), c32049gsM130145a.m129977a(), "11");
            }
            AbstractC31818b.m128227a("The click PendingIntent is null. ");
            return cVar;
        }
        b bVarM131196a = m131196a(context, c32059hb, bArr, remoteViewsM131194a, pendingIntentM131185a, iM130610b);
        cVar.f124236a = bVarM131196a.f124234a;
        cVar.f124237a = m131199a(c32059hb);
        Notification notification = bVarM131196a.f124235a;
        if (C32097j.m130561a()) {
            if (!TextUtils.isEmpty(c32049gsM130145a.m129977a())) {
                notification.extras.putString("message_id", c32049gsM130145a.m129977a());
            }
            notification.extras.putString("local_paid", c32059hb.m130152a());
            C32153ag.m130795a(mapM129978a, notification.extras, "msg_busi_type");
            C32153ag.m130795a(mapM129978a, notification.extras, "disable_notification_flags");
            String str = c32049gsM130145a.m129988b() == null ? null : c32049gsM130145a.m129988b().get("score_info");
            if (!TextUtils.isEmpty(str)) {
                notification.extras.putString("score_info", str);
            }
            notification.extras.putString("pushUid", m131201a(c32049gsM130145a.f123265a, "n_stats_expose"));
            if (m131231c(c32059hb)) {
                i11 = 1000;
            } else {
                i11 = m131215a(c32059hb) ? 3000 : -1;
            }
            notification.extras.putString("eventMessageType", String.valueOf(i11));
            notification.extras.putString(HiAnalyticsConstant.BI_KEY_TARGET_PACKAGE, m131199a(c32059hb));
        }
        String str2 = c32049gsM130145a.m129978a() != null ? c32049gsM130145a.m129978a().get("message_count") : null;
        if (C32097j.m130561a() && str2 != null) {
            try {
                C32153ag.m130790a(notification, Integer.parseInt(str2));
            } catch (NumberFormatException e11) {
                C31969dt.m129410a(context.getApplicationContext()).m129418b(c32059hb.m130160b(), m131222b(c32059hb), c32049gsM130145a.m129977a(), "8");
                AbstractC31818b.m128241d("fail to set message count. " + e11);
            }
        }
        String strM131199a = m131199a(c32059hb);
        C32153ag.m130792a(notification, strM131199a);
        final C32152af c32152afM130756a = C32152af.m130756a(context, strM131199a);
        if (C32097j.m130562a(context) && f124225a != null) {
            f124225a.m130706a(c32059hb, c32049gsM130145a.m129978a(), iM130610b, notification);
        }
        if (C32097j.m130562a(context) && f124225a != null && f124225a.m130709a(c32049gsM130145a.m129978a(), iM130610b, notification)) {
            AbstractC31818b.m128236b("consume this notificaiton by agent");
        } else {
            c32152afM130756a.m130774a(iM130610b, notification);
            cVar.f124238a = true;
            AbstractC31818b.m128227a("notification: " + c32049gsM130145a.m129977a() + " is notifyied");
        }
        if (C32097j.m130561a() && C32097j.m130562a(context)) {
            C32150ad.m130727a().m130742a(context, iM130610b, notification);
            C32176bb.m130944a(context, strM131199a, iM130610b, c32049gsM130145a.m129977a(), notification);
        }
        if (m131215a(c32059hb)) {
            C31969dt.m129410a(context.getApplicationContext()).m129416a(c32059hb.m130160b(), m131222b(c32059hb), c32049gsM130145a.m129977a(), 3002, null);
        }
        if (m131231c(c32059hb)) {
            C31969dt.m129410a(context.getApplicationContext()).m129416a(c32059hb.m130160b(), m131222b(c32059hb), c32049gsM130145a.m129977a(), 1002, null);
        }
        if (Build.VERSION.SDK_INT < 26) {
            String strM129977a = c32049gsM130145a.m129977a();
            C31873ae c31873aeM128579a = C31873ae.m128579a(context);
            int iM131183a = m131183a(c32049gsM130145a.m129978a());
            if (iM131183a > 0 && !TextUtils.isEmpty(strM129977a)) {
                final String str3 = "n_timeout_" + strM129977a;
                c31873aeM128579a.m128590a(str3);
                c31873aeM128579a.m128591b(new C31873ae.a() { // from class: com.xiaomi.push.service.x.1
                    @Override // com.xiaomi.push.C31873ae.a
                    /* renamed from: a */
                    public String mo128271a() {
                        return str3;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        c32152afM130756a.m130773a(iM130610b);
                    }
                }, iM131183a);
            }
        }
        Pair<Integer, C32059hb> pair = new Pair<>(Integer.valueOf(iM130610b), c32059hb);
        LinkedList<Pair<Integer, C32059hb>> linkedList = f124226a;
        synchronized (linkedList) {
            try {
                linkedList.add(pair);
                if (linkedList.size() > 100) {
                    linkedList.remove();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return cVar;
    }

    /* renamed from: b */
    private static int m131219b(Context context, String str) {
        int iM131181a = m131181a(context, str, "mipush_notification");
        int iM131181a2 = m131181a(context, str, "mipush_small_notification");
        if (iM131181a <= 0) {
            iM131181a = iM131181a2 > 0 ? iM131181a2 : context.getApplicationInfo().icon;
        }
        return iM131181a == 0 ? context.getApplicationInfo().logo : iM131181a;
    }

    /* renamed from: c */
    private static int m131229c(Map<String, String> map) {
        if (map != null) {
            String str = map.get("notification_priority");
            if (!TextUtils.isEmpty(str)) {
                try {
                    AbstractC31818b.m128239c("priority=" + str);
                    return Integer.parseInt(str);
                } catch (Exception e11) {
                    AbstractC31818b.m128241d("parsing notification priority error: " + e11);
                }
            }
        }
        return 0;
    }

    /* renamed from: b */
    public static void m131223b(Context context, String str) {
        if (!C32097j.m130562a(context) || f124225a == null || TextUtils.isEmpty(str)) {
            return;
        }
        f124225a.m130707a(str);
    }

    /* renamed from: b */
    public static boolean m131226b(Context context, String str) {
        return context.getSharedPreferences("pref_notify_type", 0).contains(str);
    }

    /* renamed from: b */
    public static void m131224b(Context context, String str, int i11) {
        context.getSharedPreferences("pref_notify_type", 0).edit().putInt(str, i11).commit();
    }

    /* renamed from: b */
    public static boolean m131227b(C32059hb c32059hb) {
        C32049gs c32049gsM130145a = c32059hb.m130145a();
        return m131214a(c32049gsM130145a) && c32049gsM130145a.f123267b == 1 && !m131215a(c32059hb);
    }

    /* renamed from: b */
    public static String m131222b(C32059hb c32059hb) {
        if (m131215a(c32059hb)) {
            return "E100002";
        }
        if (m131231c(c32059hb)) {
            return "E100000";
        }
        if (m131227b(c32059hb)) {
            return "E100001";
        }
        if (m131232d(c32059hb)) {
            return "E100003";
        }
        return "";
    }

    /* renamed from: b */
    private static int m131220b(Map<String, String> map) {
        if (map != null) {
            String str = map.get("channel_importance");
            if (!TextUtils.isEmpty(str)) {
                try {
                    AbstractC31818b.m128239c("importance=" + str);
                    return Integer.parseInt(str);
                } catch (Exception e11) {
                    AbstractC31818b.m128241d("parsing channel importance error: " + e11);
                }
            }
        }
        return 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x015c  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Intent m131221b(Context context, String str, Map<String, String> map, int i11) throws URISyntaxException, NumberFormatException {
        Intent launchIntentForPackage;
        String str2;
        Intent intent;
        Intent uri;
        if (map == null) {
            return null;
        }
        if (i11 != 0) {
            return m131189a(context, str, map, i11);
        }
        if (!map.containsKey("notify_effect")) {
            return null;
        }
        String str3 = map.get("notify_effect");
        String str4 = map.get("intent_flag");
        int i12 = -1;
        try {
            if (!TextUtils.isEmpty(str4)) {
                i12 = Integer.parseInt(str4);
            }
        } catch (NumberFormatException e11) {
            AbstractC31818b.m128241d("Cause by intent_flag: " + e11.getMessage());
        }
        if (AbstractC32160an.f124022a.equals(str3)) {
            try {
                launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
            } catch (Exception e12) {
                AbstractC31818b.m128241d("Cause: " + e12.getMessage());
            }
        } else if (AbstractC32160an.f124023b.equals(str3)) {
            if (map.containsKey("intent_uri")) {
                String str5 = map.get("intent_uri");
                if (str5 != null) {
                    try {
                        uri = Intent.parseUri(str5, 1);
                        try {
                            uri.setPackage(str);
                        } catch (URISyntaxException e13) {
                            e = e13;
                            AbstractC31818b.m128241d("Cause: " + e.getMessage());
                            launchIntentForPackage = uri;
                            if (launchIntentForPackage != null) {
                            }
                            return null;
                        }
                    } catch (URISyntaxException e14) {
                        e = e14;
                        uri = null;
                    }
                    launchIntentForPackage = uri;
                }
            } else if (map.containsKey("class_name")) {
                String str6 = map.get("class_name");
                intent = new Intent();
                intent.setComponent(new ComponentName(str, str6));
                launchIntentForPackage = intent;
            }
            launchIntentForPackage = null;
        } else {
            if (AbstractC32160an.f124024c.equals(str3) && (str2 = map.get("web_uri")) != null) {
                String strTrim = str2.trim();
                if (!strTrim.startsWith("http://") && !strTrim.startsWith("https://")) {
                    strTrim = "http://" + strTrim;
                }
                try {
                    String protocol = new URL(strTrim).getProtocol();
                    if (!"http".equals(protocol)) {
                        if ("https".equals(protocol)) {
                        }
                    }
                    intent = new Intent("android.intent.action.VIEW");
                } catch (MalformedURLException e15) {
                    e = e15;
                    intent = null;
                }
                try {
                    intent.setData(Uri.parse(strTrim));
                    C32153ag.m130794a(context, str, intent);
                } catch (MalformedURLException e16) {
                    e = e16;
                    AbstractC31818b.m128241d("Cause: " + e.getMessage());
                    launchIntentForPackage = intent;
                    if (launchIntentForPackage != null) {
                    }
                    return null;
                }
                launchIntentForPackage = intent;
            }
            launchIntentForPackage = null;
        }
        if (launchIntentForPackage != null) {
            if (i12 >= 0) {
                launchIntentForPackage.setFlags(i12);
            }
            m131209a(launchIntentForPackage);
            launchIntentForPackage.addFlags(268435456);
            try {
                if (context.getPackageManager().resolveActivity(launchIntentForPackage, 65536) == null && (Build.VERSION.SDK_INT < 30 || C32097j.m130562a(context) || !AbstractC32160an.f124024c.equals(str3))) {
                    AbstractC31818b.m128227a("not resolve activity:" + launchIntentForPackage);
                }
                return launchIntentForPackage;
            } catch (Exception e17) {
                AbstractC31818b.m128241d("Cause: " + e17.getMessage());
            }
        }
        return null;
    }

    /* renamed from: b */
    private static void m131225b(Context context, String str, NotificationBuilderC31971dv notificationBuilderC31971dv, Map<String, String> map) {
        int iM131181a;
        if (!C32097j.m130562a(context)) {
            String strM131201a = m131201a(map, "fcm_icon_uri");
            String strM131201a2 = m131201a(map, "fcm_icon_color");
            if (!TextUtils.isEmpty(strM131201a) && !TextUtils.isEmpty(strM131201a2) && (iM131181a = m131181a(context, str, strM131201a)) > 0) {
                notificationBuilderC31971dv.setSmallIcon(iM131181a);
                notificationBuilderC31971dv.mo129421a(strM131201a2);
                return;
            }
        }
        if (Build.VERSION.SDK_INT >= 23) {
            notificationBuilderC31971dv.setSmallIcon(Icon.createWithResource(str, C32153ag.m130782a(context, str)));
        } else {
            notificationBuilderC31971dv.setSmallIcon(m131219b(context, str));
        }
    }

    /* renamed from: a */
    private static PendingIntent m131185a(Context context, C32059hb c32059hb, String str, byte[] bArr, int i11) {
        return m131186a(context, c32059hb, str, bArr, i11, 0, m131211a(context, c32059hb, str));
    }

    /* renamed from: a */
    private static PendingIntent m131186a(Context context, C32059hb c32059hb, String str, byte[] bArr, int i11, int i12, boolean z11) {
        int i13;
        String strM129977a;
        Intent intent;
        if (m131231c(c32059hb)) {
            i13 = 1000;
        } else {
            i13 = m131215a(c32059hb) ? 3000 : -1;
        }
        C32049gs c32049gsM130145a = c32059hb.m130145a();
        if (c32049gsM130145a != null) {
            strM129977a = c32049gsM130145a.m129977a();
        } else {
            strM129977a = "";
        }
        boolean zM131215a = m131215a(c32059hb);
        if (c32049gsM130145a != null && !TextUtils.isEmpty(c32049gsM130145a.f123274e)) {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setData(Uri.parse(c32049gsM130145a.f123274e));
            try {
                String protocol = new URL(c32049gsM130145a.f123274e).getProtocol();
                if (!"http".equals(protocol) && !"https".equals(protocol)) {
                    intent2.setPackage(str);
                } else {
                    C32153ag.m130794a(context, str, intent2);
                }
            } catch (MalformedURLException unused) {
                AbstractC31818b.m128227a("meet URL exception : " + c32049gsM130145a.f123274e);
                intent2.setPackage(str);
            }
            intent2.addFlags(268435456);
            intent2.putExtra("messageId", strM129977a);
            intent2.putExtra("eventMessageType", i13);
            if (Build.VERSION.SDK_INT >= 31) {
                return PendingIntent.getActivity(context, 0, intent2, 167772160);
            }
            return PendingIntent.getActivity(context, 0, intent2, 134217728);
        }
        if (zM131215a) {
            intent = new Intent();
            intent.setComponent(new ComponentName("com.xiaomi.xmsf", "com.xiaomi.mipush.sdk.PushMessageHandler"));
            intent.putExtra("mipush_payload", bArr);
            intent.putExtra("mipush_notified", true);
            intent.addCategory(String.valueOf(i11));
            intent.addCategory(String.valueOf(strM129977a));
        } else {
            intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
            intent.setComponent(new ComponentName(str, "com.xiaomi.mipush.sdk.PushMessageHandler"));
            intent.putExtra("mipush_payload", bArr);
            intent.putExtra("mipush_notified", true);
            intent.addCategory(String.valueOf(i11));
            intent.addCategory(String.valueOf(strM129977a));
        }
        intent.putExtra("notification_click_button", i12);
        intent.putExtra("messageId", strM129977a);
        intent.putExtra("eventMessageType", i13);
        if (!zM131215a && z11) {
            Intent intent3 = new Intent();
            intent3.setComponent(m131188a(str));
            intent3.addFlags(276824064);
            intent3.putExtra("mipush_serviceIntent", intent);
            intent3.addCategory(String.valueOf(i11));
            intent3.addCategory(String.valueOf(strM129977a));
            intent3.addCategory(String.valueOf(i12));
            m131202a(context, intent3, c32059hb, c32049gsM130145a, strM129977a, i12);
            if (Build.VERSION.SDK_INT >= 31) {
                return PendingIntent.getActivity(context, 0, intent3, 167772160);
            }
            return PendingIntent.getActivity(context, 0, intent3, 134217728);
        }
        Intent intent4 = intent;
        m131202a(context, intent4, c32059hb, c32049gsM130145a, strM129977a, i12);
        if (Build.VERSION.SDK_INT >= 31) {
            return PendingIntent.getService(context, 0, intent4, 167772160);
        }
        return PendingIntent.getService(context, 0, intent4, 134217728);
    }

    /* renamed from: a */
    private static void m131202a(Context context, Intent intent, C32059hb c32059hb, C32049gs c32049gs, String str, int i11) {
        if (c32059hb == null || c32049gs == null || TextUtils.isEmpty(str)) {
            return;
        }
        String strM131200a = m131200a(c32049gs.m129978a(), i11);
        if (TextUtils.isEmpty(strM131200a)) {
            return;
        }
        if (AbstractC32160an.f124022a.equals(strM131200a) || AbstractC32160an.f124023b.equals(strM131200a) || AbstractC32160an.f124024c.equals(strM131200a)) {
            intent.putExtra("messageId", str);
            intent.putExtra("local_paid", c32059hb.f123424a);
            if (!TextUtils.isEmpty(c32059hb.f123428b)) {
                intent.putExtra(HiAnalyticsConstant.BI_KEY_TARGET_PACKAGE, c32059hb.f123428b);
            }
            intent.putExtra("job_key", m131201a(c32049gs.m129978a(), "jobkey"));
            intent.putExtra(i11 + "_target_component", m131182a(context, c32059hb.f123428b, c32049gs.m129978a(), i11));
        }
    }

    /* renamed from: a */
    private static boolean m131211a(Context context, C32059hb c32059hb, String str) {
        if (c32059hb != null && c32059hb.m130145a() != null && c32059hb.m130145a().m129978a() != null && !TextUtils.isEmpty(str)) {
            return Boolean.parseBoolean(c32059hb.m130145a().m129978a().get("use_clicked_activity")) && C32193j.m131002a(context, m131188a(str));
        }
        AbstractC31818b.m128227a("should clicked activity params are null.");
        return false;
    }

    /* renamed from: a */
    public static ComponentName m131188a(String str) {
        return new ComponentName(str, "com.xiaomi.mipush.sdk.NotificationClickedActivity");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0076 A[PHI: r0 r3
  0x0076: PHI (r0v4 java.lang.String) = (r0v2 java.lang.String), (r0v5 java.lang.String) binds: [B:18:0x0074, B:10:0x0050] A[DONT_GENERATE, DONT_INLINE]
  0x0076: PHI (r3v14 java.lang.String) = (r3v13 java.lang.String), (r3v20 java.lang.String) binds: [B:18:0x0074, B:10:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String[] m131218a(Context context, C32049gs c32049gs) {
        String str;
        String strM129995c = c32049gs.m129995c();
        String strM129999d = c32049gs.m129999d();
        Map<String, String> mapM129978a = c32049gs.m129978a();
        if (mapM129978a != null) {
            int iIntValue = Float.valueOf((context.getResources().getDisplayMetrics().widthPixels / context.getResources().getDisplayMetrics().density) + 0.5f).intValue();
            if (iIntValue <= 320) {
                String str2 = mapM129978a.get("title_short");
                if (!TextUtils.isEmpty(str2)) {
                    strM129995c = str2;
                }
                str = mapM129978a.get("description_short");
                if (!TextUtils.isEmpty(str)) {
                    strM129999d = str;
                }
            } else if (iIntValue > 360) {
                String str3 = mapM129978a.get("title_long");
                if (!TextUtils.isEmpty(str3)) {
                    strM129995c = str3;
                }
                str = mapM129978a.get("description_long");
                if (!TextUtils.isEmpty(str)) {
                }
            }
        }
        return new String[]{strM129995c, strM129999d};
    }

    /* renamed from: a */
    private static String m131201a(Map<String, String> map, String str) {
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    /* renamed from: a */
    private static int m131182a(Context context, String str, Map<String, String> map, int i11) throws URISyntaxException, NumberFormatException {
        ComponentName componentNameM131001a;
        Intent intentM131221b = m131221b(context, str, map, i11);
        if (intentM131221b == null || (componentNameM131001a = C32193j.m131001a(context, intentM131221b)) == null) {
            return 0;
        }
        return componentNameM131001a.hashCode();
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x027d  */
    @SuppressLint({"NewApi"})
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static b m131196a(Context context, C32059hb c32059hb, byte[] bArr, RemoteViews remoteViews, PendingIntent pendingIntent, int i11) throws NumberFormatException {
        C32059hb c32059hb2;
        byte[] bArr2;
        int i12;
        NotificationBuilderC31971dv notificationBuilderC31971dv;
        char c11;
        boolean z11;
        boolean z12;
        boolean z13;
        String strM130741a;
        boolean z14;
        boolean z15;
        int i13;
        boolean z16;
        boolean z17;
        int i14;
        Bitmap bitmapM130744a;
        b bVar = new b();
        C32049gs c32049gsM130145a = c32059hb.m130145a();
        String strM131199a = m131199a(c32059hb);
        Map<String, String> mapM129978a = c32049gsM130145a.m129978a();
        String[] strArrM131218a = m131218a(context, c32049gsM130145a);
        if (remoteViews != null) {
            notificationBuilderC31971dv = new NotificationBuilderC31971dv(context);
            notificationBuilderC31971dv.setCustomContentView(remoteViews);
            c32059hb2 = c32059hb;
            bArr2 = bArr;
            i12 = i11;
        } else if (mapM129978a != null && mapM129978a.containsKey("notification_style_type")) {
            c32059hb2 = c32059hb;
            bArr2 = bArr;
            i12 = i11;
            notificationBuilderC31971dv = m131195a(context, c32059hb2, bArr2, strArrM131218a[1], i12);
        } else {
            c32059hb2 = c32059hb;
            bArr2 = bArr;
            i12 = i11;
            notificationBuilderC31971dv = new NotificationBuilderC31971dv(context);
        }
        m131210a(notificationBuilderC31971dv, context, c32059hb2.m130160b(), c32059hb2, bArr2, i12);
        notificationBuilderC31971dv.setContentTitle(strArrM131218a[0]);
        notificationBuilderC31971dv.setContentText(strArrM131218a[1]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        notificationBuilderC31971dv.setWhen(jCurrentTimeMillis);
        String strM131201a = m131201a(mapM129978a, "notification_show_when");
        if (TextUtils.isEmpty(strM131201a)) {
            if (Build.VERSION.SDK_INT >= 24) {
                notificationBuilderC31971dv.setShowWhen(true);
            }
        } else {
            notificationBuilderC31971dv.setShowWhen(Boolean.parseBoolean(strM131201a));
        }
        notificationBuilderC31971dv.setContentIntent(pendingIntent);
        m131206a(context, strM131199a, notificationBuilderC31971dv, mapM129978a);
        int i15 = Build.VERSION.SDK_INT;
        if (i15 >= 23) {
            Bitmap bitmapM131192a = mapM129978a == null ? null : m131192a(context, mapM129978a.get("notification_small_icon_uri"), true);
            if (bitmapM131192a != null) {
                c11 = 0;
                Object objM128705a = C31891aw.m128705a("android.graphics.drawable.Icon", "createWithBitmap", bitmapM131192a);
                if (objM128705a != null) {
                    C31891aw.m128703a((Object) notificationBuilderC31971dv, "setSmallIcon", objM128705a);
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("miui.isGrayscaleIcon", true);
                    notificationBuilderC31971dv.addExtras(bundle);
                } else {
                    AbstractC31818b.m128227a("failed te get small icon with url:" + mapM129978a.get("notification_small_icon_uri"));
                }
            } else {
                c11 = 0;
                AbstractC31818b.m128227a("failed to get small icon url:" + m131201a(mapM129978a, "notification_small_icon_uri"));
            }
            notificationBuilderC31971dv.mo129421a(m131201a(mapM129978a, "notification_small_icon_color"));
        } else {
            c11 = 0;
        }
        String strM131201a2 = m131201a(mapM129978a, "__dynamic_icon_uri");
        boolean z18 = Boolean.parseBoolean(m131201a(mapM129978a, "__adiom")) || !C32097j.m130561a();
        if (TextUtils.isEmpty(strM131201a2) || !z18) {
            z11 = false;
        } else {
            if (strM131201a2.startsWith("http")) {
                C32151ae.b bVarM130746a = C32151ae.m130746a(context, strM131201a2, true);
                if (bVarM130746a != null) {
                    bitmapM130744a = bVarM130746a.f123933a;
                    bVar.f124234a = bVarM130746a.f123932a;
                } else {
                    bitmapM130744a = null;
                }
            } else {
                bitmapM130744a = C32151ae.m130744a(context, strM131201a2);
            }
            if (bitmapM130744a != null) {
                notificationBuilderC31971dv.setLargeIcon(bitmapM130744a);
                z11 = true;
            }
        }
        Bitmap bitmapM131192a2 = mapM129978a == null ? null : m131192a(context, mapM129978a.get("notification_large_icon_uri"), true);
        if (bitmapM131192a2 != null) {
            notificationBuilderC31971dv.setLargeIcon(bitmapM131192a2);
        }
        if (mapM129978a == null || i15 < 24) {
            z12 = z11;
            z13 = false;
            strM130741a = null;
            z14 = false;
        } else {
            strM130741a = mapM129978a.get("notification_group");
            z14 = Boolean.parseBoolean(mapM129978a.get("notification_is_summary"));
            boolean z19 = Boolean.parseBoolean(mapM129978a.get("notification_group_disable_default"));
            if (TextUtils.isEmpty(strM130741a) && (C32097j.m130561a() || !z19)) {
                strM130741a = m131199a(c32059hb);
            }
            z12 = z11;
            Object[] objArr = new Object[1];
            objArr[c11] = Boolean.valueOf(z14);
            C31891aw.m128703a((Object) notificationBuilderC31971dv, "setGroupSummary", objArr);
            String str = mapM129978a.get("notification_style_type");
            if ("com.xiaomi.xmsf".equals(context.getPackageName()) && ("4".equals(str) || "3".equals(str))) {
                strM130741a = m131199a(c32059hb) + "_custom_" + jCurrentTimeMillis;
                z13 = true;
            } else {
                z13 = false;
            }
        }
        notificationBuilderC31971dv.setAutoCancel(true);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (mapM129978a != null && mapM129978a.containsKey(RemoteMessageConst.Notification.TICKER)) {
            notificationBuilderC31971dv.setTicker(mapM129978a.get(RemoteMessageConst.Notification.TICKER));
        }
        if (jCurrentTimeMillis2 - f124224a > 10000) {
            f124224a = jCurrentTimeMillis2;
            int iM131180a = c32049gsM130145a.f123261a;
            if (m131226b(context, strM131199a)) {
                iM131180a = m131180a(context, strM131199a);
            }
            notificationBuilderC31971dv.setDefaults(iM131180a);
            if (mapM129978a == null || (iM131180a & 1) == 0) {
                z15 = z13;
                i14 = iM131180a;
                i13 = i14;
            } else {
                String str2 = mapM129978a.get("sound_uri");
                if (!TextUtils.isEmpty(str2)) {
                    z15 = z13;
                    StringBuilder sb2 = new StringBuilder();
                    i14 = iM131180a;
                    sb2.append("android.resource://");
                    sb2.append(strM131199a);
                    if (str2.startsWith(sb2.toString())) {
                        notificationBuilderC31971dv.setDefaults(i14 ^ 1);
                        notificationBuilderC31971dv.setSound(Uri.parse(str2));
                    }
                }
                i13 = i14;
            }
        } else {
            z15 = z13;
            i13 = -100;
        }
        if (mapM129978a != null && i15 >= 26) {
            C32152af c32152afM130756a = C32152af.m130756a(context, strM131199a);
            if (m131183a(mapM129978a) > 0) {
                z16 = z14;
                Object[] objArr2 = new Object[1];
                objArr2[c11] = Long.valueOf(r0 * 1000);
                C31891aw.m128703a((Object) notificationBuilderC31971dv, "setTimeoutAfter", objArr2);
            } else {
                z16 = z14;
            }
            C32149ac.m130717a(c32049gsM130145a);
            String str3 = mapM129978a.get("channel_id");
            if (!TextUtils.isEmpty(str3) || context.getApplicationInfo().targetSdkVersion >= 26) {
                String strM131198a = m131198a(context, strM131199a, mapM129978a);
                int iM131220b = m131220b(mapM129978a);
                int i16 = c32049gsM130145a.f123261a;
                String str4 = mapM129978a.get("channel_description");
                String str5 = mapM129978a.get("sound_uri");
                String str6 = mapM129978a.get("channel_perm");
                C32176bb.m130945a(context, mapM129978a, notificationBuilderC31971dv, jCurrentTimeMillis);
                Object[] objArr3 = new Object[1];
                objArr3[c11] = C32149ac.m130713a(c32152afM130756a, str3, strM131198a, str4, i16, iM131220b, str5, str6);
                C31891aw.m128703a((Object) notificationBuilderC31971dv, "setChannelId", objArr3);
                if (i13 == -100 && C32153ag.m130800a(mapM129978a)) {
                    z17 = z16;
                    C32153ag.m130797a(notificationBuilderC31971dv, z17);
                } else {
                    z17 = z16;
                }
                if ("pulldown".equals(C32153ag.m130789a((Object) mapM129978a)) && C32153ag.m130800a(mapM129978a) && Objects.equals(mapM129978a.get("pull_down_pop_type"), "0")) {
                    C32153ag.m130797a(notificationBuilderC31971dv, z17);
                }
                if ("tts".equals(C32153ag.m130789a((Object) mapM129978a)) && C32153ag.m130800a(mapM129978a)) {
                    C32153ag.m130797a(notificationBuilderC31971dv, z17);
                }
            }
            String str7 = mapM129978a.get("background_color");
            if (!TextUtils.isEmpty(str7)) {
                try {
                    int i17 = Integer.parseInt(str7);
                    notificationBuilderC31971dv.setOngoing(true);
                    notificationBuilderC31971dv.setColor(i17);
                    Object[] objArr4 = new Object[1];
                    objArr4[c11] = Boolean.TRUE;
                    C31891aw.m128703a((Object) notificationBuilderC31971dv, "setColorized", objArr4);
                } catch (Exception e11) {
                    AbstractC31818b.m128231a(e11);
                }
            }
        } else if (mapM129978a != null && i15 < 26) {
            Object[] objArr5 = new Object[1];
            objArr5[c11] = Integer.valueOf(m131229c(mapM129978a));
            C31891aw.m128703a((Object) notificationBuilderC31971dv, "setPriority", objArr5);
        }
        if (strM130741a != null) {
            if (!z15) {
                strM130741a = C32150ad.m130727a().m130741a(context, notificationBuilderC31971dv, strM130741a);
            }
            Object[] objArr6 = new Object[1];
            objArr6[c11] = strM130741a;
            C31891aw.m128703a((Object) notificationBuilderC31971dv, "setGroup", objArr6);
        }
        if (C32097j.m130570c() && "com.xiaomi.xmsf".equals(context.getPackageName())) {
            String strM131199a2 = m131199a(c32059hb);
            Object[] objArr7 = new Object[3];
            objArr7[c11] = context;
            objArr7[1] = notificationBuilderC31971dv;
            objArr7[2] = strM131199a2;
            C31891aw.m128705a("miui.util.NotificationHelper", "setTargetPkg", objArr7);
        }
        Notification notification = notificationBuilderC31971dv.getNotification();
        if (z12 && C32097j.m130561a()) {
            m131184a(notification);
        }
        if (mapM129978a != null) {
            if (notification.extras == null) {
                notification.extras = new Bundle();
            }
            if (!TextUtils.isEmpty(mapM129978a.get("enable_keyguard"))) {
                C32153ag.m130803b(notification, Boolean.parseBoolean(mapM129978a.get("enable_keyguard")));
            }
            if (!TextUtils.isEmpty(mapM129978a.get("enable_float"))) {
                C32153ag.m130793a(notification, Boolean.parseBoolean(mapM129978a.get("enable_float")));
            }
            if (!TextUtils.isEmpty(mapM129978a.get("float_small_win")) && "0".equals(mapM129978a.get("float_small_win")) && C32030g.m129821d(context, strM131199a)) {
                C32153ag.m130793a(notification, false);
            }
            int iM130606a = C32107s.m130606a(mapM129978a.get("section_is_prr"), -1);
            int iM130606a2 = C32107s.m130606a(mapM129978a.get("section_prr_cl"), -1);
            if (iM130606a >= 0 && iM130606a2 >= 0) {
                C32153ag.m130791a(notification, iM130606a, iM130606a2);
            }
        }
        bVar.f124235a = notification;
        return bVar;
    }

    @TargetApi(16)
    /* renamed from: a */
    private static void m131210a(NotificationBuilderC31971dv notificationBuilderC31971dv, Context context, String str, C32059hb c32059hb, byte[] bArr, int i11) {
        PendingIntent pendingIntentM131187a;
        PendingIntent pendingIntentM131187a2;
        PendingIntent pendingIntentM131187a3;
        PendingIntent pendingIntentM131187a4;
        Map<String, String> mapM129978a = c32059hb.m130145a().m129978a();
        if (TextUtils.equals("3", mapM129978a.get("notification_style_type")) || TextUtils.equals("4", mapM129978a.get("notification_style_type"))) {
            return;
        }
        if (m131228b(mapM129978a)) {
            for (int i12 = 1; i12 <= 3; i12++) {
                String str2 = mapM129978a.get(String.format("cust_btn_%s_n", Integer.valueOf(i12)));
                if (!TextUtils.isEmpty(str2) && (pendingIntentM131187a4 = m131187a(context, str, c32059hb, bArr, i11, i12)) != null) {
                    notificationBuilderC31971dv.addAction(0, str2, pendingIntentM131187a4);
                }
            }
            return;
        }
        if (!TextUtils.isEmpty(mapM129978a.get("notification_style_button_left_name")) && (pendingIntentM131187a3 = m131187a(context, str, c32059hb, bArr, i11, 1)) != null) {
            notificationBuilderC31971dv.addAction(0, mapM129978a.get("notification_style_button_left_name"), pendingIntentM131187a3);
        }
        if (!TextUtils.isEmpty(mapM129978a.get("notification_style_button_mid_name")) && (pendingIntentM131187a2 = m131187a(context, str, c32059hb, bArr, i11, 2)) != null) {
            notificationBuilderC31971dv.addAction(0, mapM129978a.get("notification_style_button_mid_name"), pendingIntentM131187a2);
        }
        if (TextUtils.isEmpty(mapM129978a.get("notification_style_button_right_name")) || (pendingIntentM131187a = m131187a(context, str, c32059hb, bArr, i11, 3)) == null) {
            return;
        }
        notificationBuilderC31971dv.addAction(0, mapM129978a.get("notification_style_button_right_name"), pendingIntentM131187a);
    }

    /* renamed from: a */
    private static PendingIntent m131187a(Context context, String str, C32059hb c32059hb, byte[] bArr, int i11, int i12) {
        Map<String, String> mapM129978a = c32059hb.m130145a().m129978a();
        if (mapM129978a == null) {
            return null;
        }
        boolean zM131211a = m131211a(context, c32059hb, str);
        if (zM131211a) {
            return m131186a(context, c32059hb, str, bArr, i11, i12, zM131211a);
        }
        Intent intentM131189a = m131189a(context, str, mapM129978a, i12);
        if (intentM131189a == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return PendingIntent.getActivity(context, 0, intentM131189a, 167772160);
        }
        return PendingIntent.getActivity(context, 0, intentM131189a, 134217728);
    }

    /* renamed from: a */
    public static String m131200a(Map<String, String> map, int i11) {
        String str;
        if (i11 == 0) {
            str = "notify_effect";
        } else if (m131228b(map)) {
            str = String.format("cust_btn_%s_ne", Integer.valueOf(i11));
        } else if (i11 == 1) {
            str = "notification_style_button_left_notify_effect";
        } else if (i11 == 2) {
            str = "notification_style_button_mid_notify_effect";
        } else if (i11 == 3) {
            str = "notification_style_button_right_notify_effect";
        } else {
            str = i11 == 4 ? "notification_colorful_button_notify_effect" : null;
        }
        if (map == null || str == null) {
            return null;
        }
        return map.get(str);
    }

    /* renamed from: a */
    public static Intent m131189a(Context context, String str, Map<String, String> map, int i11) {
        if (m131228b(map)) {
            return m131190a(context, str, map, String.format("cust_btn_%s_ne", Integer.valueOf(i11)), String.format("cust_btn_%s_iu", Integer.valueOf(i11)), String.format("cust_btn_%s_ic", Integer.valueOf(i11)), String.format("cust_btn_%s_wu", Integer.valueOf(i11)));
        }
        if (i11 == 1) {
            return m131190a(context, str, map, "notification_style_button_left_notify_effect", "notification_style_button_left_intent_uri", "notification_style_button_left_intent_class", "notification_style_button_left_web_uri");
        }
        if (i11 == 2) {
            return m131190a(context, str, map, "notification_style_button_mid_notify_effect", "notification_style_button_mid_intent_uri", "notification_style_button_mid_intent_class", "notification_style_button_mid_web_uri");
        }
        if (i11 == 3) {
            return m131190a(context, str, map, "notification_style_button_right_notify_effect", "notification_style_button_right_intent_uri", "notification_style_button_right_intent_class", "notification_style_button_right_web_uri");
        }
        if (i11 != 4) {
            return null;
        }
        return m131190a(context, str, map, "notification_colorful_button_notify_effect", "notification_colorful_button_intent_uri", "notification_colorful_button_intent_class", "notification_colorful_button_web_uri");
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x011b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Intent m131190a(Context context, String str, Map<String, String> map, String str2, String str3, String str4, String str5) throws URISyntaxException {
        Intent launchIntentForPackage;
        Intent intent;
        Intent uri;
        String str6 = map.get(str2);
        if (TextUtils.isEmpty(str6)) {
            return null;
        }
        if (AbstractC32160an.f124022a.equals(str6)) {
            try {
                launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
            } catch (Exception e11) {
                AbstractC31818b.m128241d("Cause: " + e11.getMessage());
            }
        } else if (AbstractC32160an.f124023b.equals(str6)) {
            if (map.containsKey(str3)) {
                String str7 = map.get(str3);
                if (str7 != null) {
                    try {
                        uri = Intent.parseUri(str7, 1);
                    } catch (URISyntaxException e12) {
                        e = e12;
                        uri = null;
                    }
                    try {
                        uri.setPackage(str);
                    } catch (URISyntaxException e13) {
                        e = e13;
                        AbstractC31818b.m128241d("Cause: " + e.getMessage());
                        launchIntentForPackage = uri;
                        if (launchIntentForPackage != null) {
                        }
                        return null;
                    }
                    launchIntentForPackage = uri;
                }
            } else if (map.containsKey(str4)) {
                String str8 = map.get(str4);
                intent = new Intent();
                intent.setComponent(new ComponentName(str, str8));
                launchIntentForPackage = intent;
            }
            launchIntentForPackage = null;
        } else {
            if (AbstractC32160an.f124024c.equals(str6)) {
                String str9 = map.get(str5);
                if (!TextUtils.isEmpty(str9)) {
                    String strTrim = str9.trim();
                    if (!strTrim.startsWith("http://") && !strTrim.startsWith("https://")) {
                        strTrim = "http://" + strTrim;
                    }
                    try {
                        String protocol = new URL(strTrim).getProtocol();
                        if (!"http".equals(protocol)) {
                            if ("https".equals(protocol)) {
                            }
                        }
                        intent = new Intent("android.intent.action.VIEW");
                    } catch (MalformedURLException e14) {
                        e = e14;
                        intent = null;
                    }
                    try {
                        intent.setData(Uri.parse(strTrim));
                        C32153ag.m130794a(context, str, intent);
                    } catch (MalformedURLException e15) {
                        e = e15;
                        AbstractC31818b.m128241d("Cause: " + e.getMessage());
                        launchIntentForPackage = intent;
                        if (launchIntentForPackage != null) {
                        }
                        return null;
                    }
                    launchIntentForPackage = intent;
                }
            }
            launchIntentForPackage = null;
        }
        if (launchIntentForPackage != null) {
            launchIntentForPackage.addFlags(268435456);
            try {
                if (context.getPackageManager().resolveActivity(launchIntentForPackage, 65536) == null && (Build.VERSION.SDK_INT < 30 || C32097j.m130562a(context) || !AbstractC32160an.f124024c.equals(str6))) {
                    AbstractC31818b.m128227a("not resolve activity:" + launchIntentForPackage + "for buttons");
                }
                return launchIntentForPackage;
            } catch (Exception e16) {
                AbstractC31818b.m128241d("Cause: " + e16.getMessage());
            }
        }
        return null;
    }

    @TargetApi(16)
    /* renamed from: a */
    private static NotificationBuilderC31971dv m131195a(Context context, C32059hb c32059hb, byte[] bArr, String str, int i11) {
        Context context2;
        String strM131199a = m131199a(c32059hb);
        Map<String, String> mapM129978a = c32059hb.m130145a().m129978a();
        String str2 = mapM129978a.get("notification_style_type");
        NotificationBuilderC31971dv notificationBuilderC31971dvM130705a = (!C32097j.m130562a(context) || f124225a == null) ? null : f124225a.m130705a(context, i11, strM131199a, mapM129978a);
        if (notificationBuilderC31971dvM130705a != null) {
            notificationBuilderC31971dvM130705a.mo129432a(mapM129978a);
            return notificationBuilderC31971dvM130705a;
        }
        if ("2".equals(str2)) {
            NotificationBuilderC31971dv notificationBuilderC31971dv = new NotificationBuilderC31971dv(context);
            Bitmap bitmapM131192a = TextUtils.isEmpty(mapM129978a.get("notification_bigPic_uri")) ? null : m131192a(context, mapM129978a.get("notification_bigPic_uri"), false);
            if (bitmapM131192a == null) {
                AbstractC31818b.m128227a("can not get big picture.");
                return notificationBuilderC31971dv;
            }
            Notification.BigPictureStyle bigPictureStyle = new Notification.BigPictureStyle(notificationBuilderC31971dv);
            bigPictureStyle.bigPicture(bitmapM131192a);
            bigPictureStyle.setSummaryText(str);
            bigPictureStyle.bigLargeIcon((Bitmap) null);
            notificationBuilderC31971dv.setStyle(bigPictureStyle);
            return notificationBuilderC31971dv;
        }
        if ("1".equals(str2)) {
            NotificationBuilderC31971dv notificationBuilderC31971dv2 = new NotificationBuilderC31971dv(context);
            notificationBuilderC31971dv2.setStyle(new Notification.BigTextStyle().bigText(str));
            return notificationBuilderC31971dv2;
        }
        if ("4".equals(str2) && C32097j.m130561a()) {
            NotificationBuilderC31970du notificationBuilderC31970du = new NotificationBuilderC31970du(context, strM131199a);
            if (!TextUtils.isEmpty(mapM129978a.get("notification_banner_image_uri"))) {
                notificationBuilderC31970du.setLargeIcon(m131192a(context, mapM129978a.get("notification_banner_image_uri"), false));
            }
            if (!TextUtils.isEmpty(mapM129978a.get("notification_banner_icon_uri"))) {
                notificationBuilderC31970du.m129425b(m131192a(context, mapM129978a.get("notification_banner_icon_uri"), false));
            }
            notificationBuilderC31970du.mo129432a(mapM129978a);
            return notificationBuilderC31970du;
        }
        if ("3".equals(str2) && C32097j.m130561a()) {
            NotificationBuilderC31972dw notificationBuilderC31972dw = new NotificationBuilderC31972dw(context, i11, strM131199a);
            if (TextUtils.isEmpty(mapM129978a.get("notification_colorful_button_text"))) {
                context2 = context;
            } else {
                context2 = context;
                PendingIntent pendingIntentM131187a = m131187a(context2, strM131199a, c32059hb, bArr, i11, 4);
                if (pendingIntentM131187a != null) {
                    notificationBuilderC31972dw.m129435a(mapM129978a.get("notification_colorful_button_text"), pendingIntentM131187a).mo129421a(mapM129978a.get("notification_colorful_button_bg_color"));
                }
            }
            if (!TextUtils.isEmpty(mapM129978a.get("notification_colorful_bg_color"))) {
                notificationBuilderC31972dw.m129436b(mapM129978a.get("notification_colorful_bg_color"));
            } else if (!TextUtils.isEmpty(mapM129978a.get("notification_colorful_bg_image_uri"))) {
                notificationBuilderC31972dw.setLargeIcon(m131192a(context2, mapM129978a.get("notification_colorful_bg_image_uri"), false));
            }
            notificationBuilderC31972dw.mo129432a(mapM129978a);
            return notificationBuilderC31972dw;
        }
        return new NotificationBuilderC31971dv(context);
    }

    /* renamed from: a */
    private static int m131183a(Map<String, String> map) {
        String str = map == null ? null : map.get("timeout");
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.parseInt(str);
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    /* renamed from: a */
    private static RemoteViews m131194a(Context context, C32059hb c32059hb, byte[] bArr) throws PackageManager.NameNotFoundException {
        C32049gs c32049gsM130145a = c32059hb.m130145a();
        String strM131199a = m131199a(c32059hb);
        if (c32049gsM130145a != null && c32049gsM130145a.m129978a() != null) {
            Map<String, String> mapM129978a = c32049gsM130145a.m129978a();
            String str = mapM129978a.get("layout_name");
            String str2 = mapM129978a.get("layout_value");
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                try {
                    Resources resourcesForApplication = context.getPackageManager().getResourcesForApplication(strM131199a);
                    int identifier = resourcesForApplication.getIdentifier(str, "layout", strM131199a);
                    if (identifier == 0) {
                        return null;
                    }
                    RemoteViews remoteViews = new RemoteViews(strM131199a, identifier);
                    try {
                        JSONObject jSONObject = new JSONObject(str2);
                        if (jSONObject.has("text")) {
                            JSONObject jSONObject2 = jSONObject.getJSONObject("text");
                            Iterator itKeys = jSONObject2.keys();
                            while (itKeys.hasNext()) {
                                String str3 = (String) itKeys.next();
                                String string = jSONObject2.getString(str3);
                                int identifier2 = resourcesForApplication.getIdentifier(str3, "id", strM131199a);
                                if (identifier2 > 0) {
                                    remoteViews.setTextViewText(identifier2, string);
                                }
                            }
                        }
                        if (jSONObject.has("image")) {
                            JSONObject jSONObject3 = jSONObject.getJSONObject("image");
                            Iterator itKeys2 = jSONObject3.keys();
                            while (itKeys2.hasNext()) {
                                String str4 = (String) itKeys2.next();
                                String string2 = jSONObject3.getString(str4);
                                int identifier3 = resourcesForApplication.getIdentifier(str4, "id", strM131199a);
                                int identifier4 = resourcesForApplication.getIdentifier(string2, "drawable", strM131199a);
                                if (identifier3 > 0) {
                                    remoteViews.setImageViewResource(identifier3, identifier4);
                                }
                            }
                        }
                        if (jSONObject.has("time")) {
                            JSONObject jSONObject4 = jSONObject.getJSONObject("time");
                            Iterator itKeys3 = jSONObject4.keys();
                            while (itKeys3.hasNext()) {
                                String str5 = (String) itKeys3.next();
                                String string3 = jSONObject4.getString(str5);
                                if (string3.length() == 0) {
                                    string3 = "yy-MM-dd hh:mm";
                                }
                                int identifier5 = resourcesForApplication.getIdentifier(str5, "id", strM131199a);
                                if (identifier5 > 0) {
                                    remoteViews.setTextViewText(identifier5, new SimpleDateFormat(string3).format(new Date(System.currentTimeMillis())));
                                }
                            }
                        }
                        return remoteViews;
                    } catch (JSONException e11) {
                        AbstractC31818b.m128231a(e11);
                        return null;
                    }
                } catch (PackageManager.NameNotFoundException e12) {
                    AbstractC31818b.m128231a(e12);
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    private static Bitmap m131191a(Context context, int i11) {
        return m131193a(context.getResources().getDrawable(i11));
    }

    /* renamed from: a */
    private static int m131181a(Context context, String str, String str2) {
        if (str.equals(context.getPackageName())) {
            return context.getResources().getIdentifier(str2, "drawable", str);
        }
        return 0;
    }

    /* renamed from: a */
    public static Bitmap m131193a(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (intrinsicWidth <= 0) {
            intrinsicWidth = 1;
        }
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight > 0 ? intrinsicHeight : 1, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    /* renamed from: a */
    private static Notification m131184a(Notification notification) {
        Object objM128702a = C31891aw.m128702a(notification, "extraNotification");
        if (objM128702a != null) {
            C31891aw.m128703a(objM128702a, "setCustomizedIcon", Boolean.TRUE);
        }
        return notification;
    }

    /* renamed from: a */
    public static String m131199a(C32059hb c32059hb) {
        C32049gs c32049gsM130145a;
        if ("com.xiaomi.xmsf".equals(c32059hb.f123428b) && (c32049gsM130145a = c32059hb.m130145a()) != null && c32049gsM130145a.m129978a() != null) {
            String str = c32049gsM130145a.m129978a().get("miui_package_name");
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return c32059hb.f123428b;
    }

    /* renamed from: a */
    public static void m131203a(Context context, String str) {
        m131204a(context, str, -1);
    }

    /* renamed from: a */
    public static void m131204a(Context context, String str, int i11) {
        m131205a(context, str, i11, -1);
    }

    /* renamed from: a */
    public static void m131205a(Context context, String str, int i11, int i12) {
        int iHashCode;
        if (context == null || TextUtils.isEmpty(str) || i11 < -1) {
            return;
        }
        C32152af c32152afM130756a = C32152af.m130756a(context, str);
        List<StatusBarNotification> listM130779b = c32152afM130756a.m130779b();
        if (C32107s.m130609a(listM130779b)) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        boolean z11 = false;
        if (i11 == -1) {
            iHashCode = 0;
            z11 = true;
        } else {
            iHashCode = ((str.hashCode() / 10) * 10) + i11;
        }
        Iterator<StatusBarNotification> it = listM130779b.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            StatusBarNotification next = it.next();
            if (!TextUtils.isEmpty(String.valueOf(next.getId()))) {
                int id2 = next.getId();
                if (z11) {
                    linkedList.add(next);
                    c32152afM130756a.m130773a(id2);
                } else if (iHashCode == id2) {
                    C32181d.m130959a(context, next, i12);
                    linkedList.add(next);
                    c32152afM130756a.m130773a(id2);
                    break;
                }
            }
        }
        m131208a(context, (LinkedList<? extends Object>) linkedList);
    }

    /* renamed from: a */
    public static void m131207a(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        C32152af c32152afM130756a = C32152af.m130756a(context, str);
        List<StatusBarNotification> listM130779b = c32152afM130756a.m130779b();
        if (C32107s.m130609a(listM130779b)) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        for (StatusBarNotification statusBarNotification : listM130779b) {
            Notification notification = statusBarNotification.getNotification();
            if (notification != null && !TextUtils.isEmpty(String.valueOf(statusBarNotification.getId()))) {
                int id2 = statusBarNotification.getId();
                String strM130788a = C32153ag.m130788a(notification);
                String strM130802b = C32153ag.m130802b(notification);
                if (!TextUtils.isEmpty(strM130788a) && !TextUtils.isEmpty(strM130802b) && m131216a(strM130788a, str2) && m131216a(strM130802b, str3)) {
                    linkedList.add(statusBarNotification);
                    c32152afM130756a.m130773a(id2);
                }
            }
        }
        m131208a(context, (LinkedList<? extends Object>) linkedList);
    }

    /* renamed from: a */
    private static boolean m131216a(String str, String str2) {
        return TextUtils.isEmpty(str) || str2.contains(str);
    }

    /* renamed from: a */
    public static void m131208a(Context context, LinkedList<? extends Object> linkedList) {
        if (linkedList == null || linkedList.size() <= 0) {
            return;
        }
        C32172az.m130924a(context, "category_clear_notification", "clear_notification", linkedList.size(), "");
    }

    /* renamed from: a */
    public static int m131180a(Context context, String str) {
        return context.getSharedPreferences("pref_notify_type", 0).getInt(str, Integer.MAX_VALUE);
    }

    /* renamed from: a */
    public static boolean m131217a(Map<String, String> map) {
        if (map == null || !map.containsKey("notify_foreground")) {
            return true;
        }
        return "1".equals(map.get("notify_foreground"));
    }

    /* renamed from: a */
    private static boolean m131214a(C32049gs c32049gs) {
        if (c32049gs != null) {
            String strM129977a = c32049gs.m129977a();
            if (!TextUtils.isEmpty(strM129977a) && strM129977a.length() == 22 && "satuigmo".indexOf(strM129977a.charAt(0)) >= 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m131215a(C32059hb c32059hb) {
        C32049gs c32049gsM130145a = c32059hb.m130145a();
        return m131214a(c32049gsM130145a) && c32049gsM130145a.m130010l();
    }

    /* renamed from: a */
    private static Bitmap m131192a(Context context, String str, boolean z11) {
        Future futureSubmit = f124227a.submit(new a(str, context, z11));
        try {
            try {
                try {
                    Bitmap bitmap = (Bitmap) futureSubmit.get(180L, TimeUnit.SECONDS);
                    if (bitmap == null) {
                    }
                    return bitmap;
                } catch (ExecutionException e11) {
                    AbstractC31818b.m128231a(e11);
                    return null;
                }
            } catch (InterruptedException e12) {
                AbstractC31818b.m128231a(e12);
                return null;
            } catch (TimeoutException e13) {
                AbstractC31818b.m128231a(e13);
                return null;
            }
        } finally {
            futureSubmit.cancel(true);
        }
    }

    /* renamed from: a */
    private static String m131198a(Context context, String str, Map<String, String> map) {
        if (map != null && !TextUtils.isEmpty(map.get("channel_name"))) {
            return map.get("channel_name");
        }
        return C32030g.m129818b(context, str);
    }

    /* renamed from: a */
    private static void m131209a(Intent intent) {
        if (intent == null) {
            return;
        }
        intent.setFlags(intent.getFlags() & (-196));
    }

    /* renamed from: a */
    private static void m131206a(Context context, String str, NotificationBuilderC31971dv notificationBuilderC31971dv, Map<String, String> map) {
        int iM131181a = m131181a(context, str, "mipush_small_notification");
        int iM131181a2 = m131181a(context, str, "mipush_notification");
        if (C32097j.m130562a(context)) {
            if (iM131181a > 0 && iM131181a2 > 0) {
                notificationBuilderC31971dv.setSmallIcon(iM131181a);
                notificationBuilderC31971dv.setLargeIcon(m131191a(context, iM131181a2));
                return;
            } else {
                m131225b(context, str, notificationBuilderC31971dv, map);
                return;
            }
        }
        if (iM131181a > 0) {
            notificationBuilderC31971dv.setSmallIcon(iM131181a);
        } else {
            m131225b(context, str, notificationBuilderC31971dv, map);
        }
        if (iM131181a2 > 0) {
            notificationBuilderC31971dv.setLargeIcon(m131191a(context, iM131181a2));
        }
    }
}
