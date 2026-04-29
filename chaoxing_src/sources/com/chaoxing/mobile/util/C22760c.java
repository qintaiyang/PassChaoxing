package com.chaoxing.mobile.util;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.kshark.AndroidReferenceMatchers;
import java.lang.reflect.InvocationTargetException;
import me.leolin.shortcutbadger.impl.NewHtcHomeBadger;
import me.leolin.shortcutbadger.impl.NovaHomeBadger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.util.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C22760c {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.util.c$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ int val$num;

        public a(final Context val$appContext, final int val$num) {
            this.val$appContext = val$appContext;
            this.val$num = val$num;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                Bundle bundle = new Bundle();
                bundle.putString("package", this.val$appContext.getPackageName());
                bundle.putString("class", "com.chaoxing.mobile.activity.SplashActivity");
                bundle.putInt("badgenumber", this.val$num);
                this.val$appContext.getContentResolver().call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", (String) null, bundle);
            } catch (Throwable unused) {
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.util.c$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ int val$num;

        public b(final Context val$appContext, final int val$num) {
            this.val$appContext = val$appContext;
            this.val$num = val$num;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                Bundle bundle = new Bundle();
                bundle.putString("package", this.val$appContext.getPackageName());
                bundle.putString("class", "com.chaoxing.mobile.activity.SplashActivity");
                bundle.putInt("badgenumber", this.val$num);
                this.val$appContext.getContentResolver().call(Uri.parse("content://com.hihonor.android.launcher.settings/badge/"), "change_badge", (String) null, bundle);
            } catch (Throwable unused) {
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: b */
    public static void m91301b(Context context) {
        m91302c(context, 0);
    }

    /* renamed from: c */
    public static void m91302c(Context context, int count) {
        int iMax = count > 0 ? Math.max(0, Math.min(count, 99)) : 0;
        String str = Build.MANUFACTURER;
        if (str.equalsIgnoreCase("xiaomi")) {
            return;
        }
        if (str.equalsIgnoreCase("sony")) {
            m91309j(context, iMax);
            return;
        }
        if (str.toLowerCase().contains(AndroidReferenceMatchers.SAMSUNG) || str.toLowerCase().contains("lg")) {
            m91310k(context, iMax);
            return;
        }
        if (str.toLowerCase().contains("htc")) {
            m91303d(context, iMax);
            return;
        }
        if (str.toLowerCase().contains("nova")) {
            m91308i(context, iMax);
        } else if (str.toLowerCase().contains("huawei")) {
            m91305f(context, iMax);
        } else if (str.toLowerCase().contains("honor")) {
            m91304e(context, iMax);
        }
    }

    /* renamed from: d */
    public static void m91303d(Context context, int count) {
        Intent intent = new Intent(NewHtcHomeBadger.f139264b);
        intent.putExtra(NewHtcHomeBadger.f139267e, new ComponentName(context.getPackageName(), m91300a(context)).flattenToShortString());
        intent.putExtra(NewHtcHomeBadger.f139268f, count);
        context.sendBroadcast(intent);
        Intent intent2 = new Intent(NewHtcHomeBadger.f139263a);
        intent2.putExtra(NewHtcHomeBadger.f139265c, context.getPackageName());
        intent2.putExtra("count", count);
        context.sendBroadcast(intent2);
    }

    /* renamed from: g */
    public static void m91306g(Context context, int count, int iconResId) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context);
        builder.setContentTitle("标题").setContentText("消息正文").setSmallIcon(iconResId);
        Notification notificationBuild = builder.build();
        try {
            Object obj = notificationBuild.getClass().getDeclaredField("extraNotification").get(notificationBuild);
            obj.getClass().getDeclaredMethod("setMessageCount", Integer.TYPE).invoke(obj, Integer.valueOf(count));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        notificationManager.notify(0, notificationBuild);
    }

    /* renamed from: h */
    public static void m91307h(Context context, int count, String packageName, String className) {
        Intent intent = new Intent("android.intent.action.BADGE_COUNT_UPDATE");
        intent.putExtra("badge_count", count);
        intent.putExtra("badge_count_package_name", packageName);
        intent.putExtra("badge_count_class_name", className);
        context.sendBroadcast(intent);
    }

    /* renamed from: i */
    public static void m91308i(Context context, int count) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("tag", context.getPackageName() + "/" + m91300a(context));
        contentValues.put("count", Integer.valueOf(count));
        context.getContentResolver().insert(Uri.parse(NovaHomeBadger.f139269a), contentValues);
    }

    public C22760c() throws InstantiationException {
        throw new InstantiationException("This class is not for instantiation");
    }

    /* renamed from: a */
    public static String m91300a(Context context) {
        ActivityInfo activityInfo;
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.setPackage(context.getPackageName());
        intent.addCategory("android.intent.category.LAUNCHER");
        ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 65536);
        if (resolveInfoResolveActivity == null) {
            resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
        }
        if (resolveInfoResolveActivity != null && (activityInfo = resolveInfoResolveActivity.activityInfo) != null) {
            return activityInfo.name;
        }
        return null;
    }

    /* renamed from: e */
    public static void m91304e(Context context, int num) {
        new Thread(new b(context.getApplicationContext(), num)).start();
    }

    /* renamed from: f */
    public static void m91305f(Context context, int num) {
        new Thread(new a(context.getApplicationContext(), num)).start();
    }

    /* renamed from: j */
    public static void m91309j(Context context, int count) {
        boolean z11;
        String strM91300a = m91300a(context);
        if (strM91300a == null) {
            return;
        }
        if (count == 0) {
            z11 = false;
        } else {
            z11 = true;
        }
        Intent intent = new Intent();
        intent.setAction("com.sonyericsson.home.action.UPDATE_BADGE");
        intent.putExtra("com.sonyericsson.home.intent.extra.badge.SHOW_MESSAGE", z11);
        intent.putExtra("com.sonyericsson.home.intent.extra.badge.ACTIVITY_NAME", strM91300a);
        intent.putExtra("com.sonyericsson.home.intent.extra.badge.MESSAGE", String.valueOf(count));
        intent.putExtra("com.sonyericsson.home.intent.extra.badge.PACKAGE_NAME", context.getPackageName());
        context.sendBroadcast(intent);
    }

    /* renamed from: k */
    public static void m91310k(Context context, int count) {
        String strM91300a = m91300a(context);
        if (strM91300a == null) {
            return;
        }
        Intent intent = new Intent("android.intent.action.BADGE_COUNT_UPDATE");
        intent.putExtra("badge_count", count);
        intent.putExtra("badge_count_package_name", context.getPackageName());
        intent.putExtra("badge_count_class_name", strM91300a);
        context.sendBroadcast(intent);
    }
}
