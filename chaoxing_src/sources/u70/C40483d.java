package u70;

import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import me.leolin.shortcutbadger.ShortcutBadgeException;
import me.leolin.shortcutbadger.impl.AdwHomeBadger;
import me.leolin.shortcutbadger.impl.ApexHomeBadger;
import me.leolin.shortcutbadger.impl.AsusHomeBadger;
import me.leolin.shortcutbadger.impl.DefaultBadger;
import me.leolin.shortcutbadger.impl.EverythingMeHomeBadger;
import me.leolin.shortcutbadger.impl.HuaweiHomeBadger;
import me.leolin.shortcutbadger.impl.NewHtcHomeBadger;
import me.leolin.shortcutbadger.impl.NovaHomeBadger;
import me.leolin.shortcutbadger.impl.OPPOHomeBader;
import me.leolin.shortcutbadger.impl.SamsungHomeBadger;
import me.leolin.shortcutbadger.impl.SonyHomeBadger;
import me.leolin.shortcutbadger.impl.VivoHomeBadger;
import me.leolin.shortcutbadger.impl.YandexLauncherBadger;
import me.leolin.shortcutbadger.impl.ZTEHomeBadger;
import me.leolin.shortcutbadger.impl.ZukHomeBadger;
import org.android.agoo.xiaomi.MiPushRegistar;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u70.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C40483d {

    /* renamed from: a */
    public static final String f147772a = "ShortcutBadger";

    /* renamed from: b */
    public static final int f147773b = 3;

    /* renamed from: c */
    public static final List<Class<? extends InterfaceC40480a>> f147774c;

    /* renamed from: d */
    public static volatile Boolean f147775d;

    /* renamed from: e */
    public static final Object f147776e;

    /* renamed from: f */
    public static InterfaceC40480a f147777f;

    /* renamed from: g */
    public static ComponentName f147778g;

    /* renamed from: d */
    public static boolean m164578d(ResolveInfo resolveInfo) {
        ActivityInfo activityInfo;
        return (resolveInfo == null || (activityInfo = resolveInfo.activityInfo) == null || activityInfo.packageName == null) ? false : true;
    }

    /* renamed from: h */
    public static boolean m164582h(Context context) {
        return m164575a(context, 0);
    }

    /* renamed from: i */
    public static void m164583i(Context context) throws ShortcutBadgeException {
        m164576b(context, 0);
    }

    static {
        LinkedList linkedList = new LinkedList();
        f147774c = linkedList;
        f147776e = new Object();
        linkedList.add(AdwHomeBadger.class);
        linkedList.add(ApexHomeBadger.class);
        linkedList.add(DefaultBadger.class);
        linkedList.add(NewHtcHomeBadger.class);
        linkedList.add(NovaHomeBadger.class);
        linkedList.add(SonyHomeBadger.class);
        linkedList.add(AsusHomeBadger.class);
        linkedList.add(HuaweiHomeBadger.class);
        linkedList.add(OPPOHomeBader.class);
        linkedList.add(SamsungHomeBadger.class);
        linkedList.add(ZukHomeBadger.class);
        linkedList.add(VivoHomeBadger.class);
        linkedList.add(ZTEHomeBadger.class);
        linkedList.add(EverythingMeHomeBadger.class);
        linkedList.add(YandexLauncherBadger.class);
    }

    /* renamed from: b */
    public static void m164576b(Context context, int i11) throws ShortcutBadgeException {
        if (f147777f == null && !m164579e(context)) {
            throw new ShortcutBadgeException("No default launcher available");
        }
        try {
            f147777f.mo155258b(context, f147778g, i11);
        } catch (Exception e11) {
            throw new ShortcutBadgeException("Unable to execute badge", e11);
        }
    }

    /* renamed from: c */
    public static void m164577c(Context context, Notification notification, int i11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (Build.MANUFACTURER.equalsIgnoreCase(MiPushRegistar.XIAOMI)) {
            try {
                Object obj = notification.getClass().getDeclaredField("extraNotification").get(notification);
                obj.getClass().getDeclaredMethod("setMessageCount", Integer.TYPE).invoke(obj, Integer.valueOf(i11));
            } catch (Exception e11) {
                if (Log.isLoggable(f147772a, 3)) {
                    Log.d(f147772a, "Unable to execute badge", e11);
                }
            }
        }
    }

    /* renamed from: f */
    public static boolean m164580f(Context context) {
        String message;
        if (f147775d == null) {
            synchronized (f147776e) {
                try {
                } catch (Exception e11) {
                    message = e11.getMessage();
                } finally {
                }
                if (f147775d == null) {
                    message = null;
                    for (int i11 = 0; i11 < 3; i11++) {
                        Log.i(f147772a, "Checking if platform supports badge counters, attempt " + String.format("%d/%d.", Integer.valueOf(i11 + 1), 3));
                        if (m164579e(context)) {
                            f147777f.mo155258b(context, f147778g, 0);
                            f147775d = Boolean.TRUE;
                            Log.i(f147772a, "Badge counter is supported in this platform.");
                            break;
                        }
                        message = "Failed to initialize the badge counter.";
                    }
                    if (f147775d == null) {
                        Log.w(f147772a, "Badge counter seems not supported for this platform: " + message);
                        f147775d = Boolean.FALSE;
                    }
                }
            }
        }
        return f147775d.booleanValue();
    }

    /* renamed from: g */
    public static boolean m164581g(Context context, String str) {
        if (YandexLauncherBadger.f139298a.equals(str)) {
            return YandexLauncherBadger.m155276c(context);
        }
        return true;
    }

    /* renamed from: j */
    public static void m164584j(ResolveInfo resolveInfo, List<ResolveInfo> list) {
        if (list == null || list.isEmpty() || !m164578d(resolveInfo)) {
            return;
        }
        int size = list.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            ResolveInfo resolveInfo2 = list.get(i12);
            if (m164578d(resolveInfo2) && resolveInfo2.activityInfo.packageName.equals(resolveInfo.activityInfo.packageName)) {
                i11 = i12;
            }
        }
        Collections.swap(list, 0, i11);
    }

    /* renamed from: a */
    public static boolean m164575a(Context context, int i11) {
        try {
            m164576b(context, i11);
            return true;
        } catch (ShortcutBadgeException e11) {
            if (Log.isLoggable(f147772a, 3)) {
                Log.d(f147772a, "Unable to execute badge", e11);
                return false;
            }
            return false;
        }
    }

    /* renamed from: e */
    public static boolean m164579e(Context context) throws IllegalAccessException, InstantiationException {
        InterfaceC40480a interfaceC40480aNewInstance;
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
        if (launchIntentForPackage == null) {
            Log.e(f147772a, "Unable to find launch intent for package " + context.getPackageName());
            return false;
        }
        f147778g = launchIntentForPackage.getComponent();
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.HOME");
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 65536);
        m164584j(context.getPackageManager().resolveActivity(intent, 65536), listQueryIntentActivities);
        Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
        while (it.hasNext()) {
            String str = it.next().activityInfo.packageName;
            Iterator<Class<? extends InterfaceC40480a>> it2 = f147774c.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                try {
                    interfaceC40480aNewInstance = it2.next().newInstance();
                } catch (Exception unused) {
                    interfaceC40480aNewInstance = null;
                }
                if (interfaceC40480aNewInstance != null && interfaceC40480aNewInstance.mo155257a().contains(str)) {
                    if (m164581g(context, str)) {
                        f147777f = interfaceC40480aNewInstance;
                    }
                }
            }
            if (f147777f != null) {
                break;
            }
        }
        if (f147777f == null) {
            String str2 = Build.MANUFACTURER;
            if (str2.equalsIgnoreCase("ZUK")) {
                f147777f = new ZukHomeBadger();
                return true;
            }
            if (str2.equalsIgnoreCase("OPPO")) {
                f147777f = new OPPOHomeBader();
                return true;
            }
            if (str2.equalsIgnoreCase("VIVO")) {
                f147777f = new VivoHomeBadger();
                return true;
            }
            if (str2.equalsIgnoreCase("ZTE")) {
                f147777f = new ZTEHomeBadger();
                return true;
            }
            f147777f = new DefaultBadger();
            return true;
        }
        return true;
    }
}
