package com.xiaomi.push.service;

import android.app.Notification;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31891aw;
import com.xiaomi.push.C32030g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.ag */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32153ag {

    /* renamed from: a */
    public static final a<String, String, String> f123940a;

    /* renamed from: a */
    static Boolean f123941a;

    /* renamed from: b */
    public static final a<String, String, String> f123944b;

    /* renamed from: c */
    public static final a<String, String, String> f123945c;

    /* renamed from: d */
    public static final a<String, String, String> f123946d;

    /* renamed from: e */
    public static final a<String, String, String> f123947e;

    /* renamed from: f */
    public static final a<String, String, String> f123948f;

    /* renamed from: g */
    public static final a<String, String, String> f123949g;

    /* renamed from: h */
    public static final a<String, String, String> f123950h;

    /* renamed from: a */
    private static final String[] f123943a = {"com.mi.globalbrowser", "com.android.browser"};

    /* renamed from: a */
    private static String f123942a = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.ag$a */
    public static class a<F, S, T> {

        /* renamed from: a */
        F f123951a;

        /* renamed from: b */
        S f123952b;

        /* renamed from: c */
        T f123953c;

        private a(F f11, S s11, T t11) {
            this.f123951a = f11;
            this.f123952b = s11;
            this.f123953c = t11;
        }
    }

    /* renamed from: a */
    public static boolean m130796a() {
        Bundle bundleM130970a;
        if (f123941a == null) {
            if (Build.VERSION.SDK_INT < 30 || (bundleM130970a = C32185f.m130970a("com.xiaomi.xmsf", (String) null)) == null || bundleM130970a.isEmpty()) {
                f123941a = Boolean.FALSE;
            } else {
                f123941a = Boolean.TRUE;
            }
        }
        return f123941a.booleanValue();
    }

    /* renamed from: b */
    public static String m130802b(Notification notification) {
        CharSequence charSequence;
        Bundle bundle = notification.extras;
        if (bundle != null) {
            charSequence = bundle.getCharSequence(NotificationCompat.EXTRA_TEXT);
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = notification.extras.getCharSequence(NotificationCompat.EXTRA_BIG_TEXT);
            }
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = notification.extras.getCharSequence("mipush.customContent");
            }
        } else {
            charSequence = null;
        }
        return charSequence != null ? charSequence.toString() : "";
    }

    /* renamed from: c */
    public static String m130804c(Notification notification) {
        Object objM128702a;
        try {
            Bundle bundle = notification.extras;
            string = bundle != null ? bundle.getString(HiAnalyticsConstant.BI_KEY_TARGET_PACKAGE) : null;
            if (TextUtils.isEmpty(string) && (objM128702a = C31891aw.m128702a(notification, "extraNotification")) != null) {
                return (String) C31891aw.m128703a(objM128702a, "getTargetPkg", new Object[0]);
            }
        } catch (Exception unused) {
        }
        return string;
    }

    static {
        String str = "getNotificationSettings";
        f123940a = new a<>(str, str, str);
        String str2 = "canSound";
        f123944b = new a<>("setSound", str2, str2);
        String str3 = "canVibrate";
        f123945c = new a<>("setVibrate", str3, str3);
        String str4 = "canLights";
        f123946d = new a<>("setLights", str4, str4);
        String str5 = "canShowOnKeyguard";
        f123947e = new a<>("setShowOnKeyguard", str5, str5);
        f123948f = new a<>("setFloat", "canFloat", "canShowFloat");
        String str6 = "canShowBadge";
        f123949g = new a<>("setShowBadge", str6, str6);
        String str7 = "canShowOngoing";
        f123950h = new a<>("setShowOngoing", str7, str7);
    }

    /* renamed from: b */
    public static void m130803b(Notification notification, boolean z11) {
        try {
            Bundle bundle = notification.extras;
            if (bundle != null) {
                bundle.putBoolean("miui.enableKeyguard", z11);
            }
            Object objM128702a = C31891aw.m128702a(notification, "extraNotification");
            if (objM128702a != null) {
                C31891aw.m128703a(objM128702a, "setEnableKeyguard", Boolean.valueOf(z11));
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public static String m130788a(Notification notification) {
        CharSequence charSequence;
        Bundle bundle = notification.extras;
        if (bundle != null) {
            charSequence = bundle.getCharSequence(NotificationCompat.EXTRA_TITLE);
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = notification.extras.getCharSequence(NotificationCompat.EXTRA_TITLE_BIG);
            }
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = notification.extras.getCharSequence("mipush.customTitle");
            }
        } else {
            charSequence = null;
        }
        return charSequence != null ? charSequence.toString() : "";
    }

    /* renamed from: a */
    public static Notification.Action[] m130801a(Notification notification) {
        Parcelable[] parcelableArray;
        Notification.Action[] actionArr = notification.actions;
        if (actionArr != null) {
            return actionArr;
        }
        Bundle bundle = notification.extras;
        if (bundle == null || (parcelableArray = bundle.getParcelableArray("mipush.customActions")) == null) {
            return null;
        }
        return (Notification.Action[]) Arrays.copyOf(parcelableArray, parcelableArray.length, Notification.Action[].class);
    }

    /* renamed from: a */
    public static <T> T m130786a(Notification notification, String str) {
        Bundle bundle = notification.extras;
        if (bundle == null) {
            return null;
        }
        try {
            return (T) bundle.get(str);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static void m130795a(Map<String, String> map, Bundle bundle, String str) {
        if (map != null && bundle != null && !TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(map.get(str))) {
                bundle.remove(str);
                return;
            } else {
                bundle.putString(str, map.get(str));
                return;
            }
        }
        AbstractC31818b.m128227a("cp map to b fail:" + str);
    }

    /* renamed from: a */
    public static void m130792a(Notification notification, String str) {
        try {
            Bundle bundle = notification.extras;
            if (bundle != null) {
                bundle.putString(HiAnalyticsConstant.BI_KEY_TARGET_PACKAGE, str);
            }
            Object objM128702a = C31891aw.m128702a(notification, "extraNotification");
            if (objM128702a != null) {
                C31891aw.m128703a(objM128702a, "setTargetPkg", str);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public static void m130793a(Notification notification, boolean z11) {
        try {
            Bundle bundle = notification.extras;
            if (bundle != null) {
                bundle.putBoolean("miui.enableFloat", z11);
            }
            Object objM128702a = C31891aw.m128702a(notification, "extraNotification");
            if (objM128702a != null) {
                C31891aw.m128703a(objM128702a, "setEnableFloat", Boolean.valueOf(z11));
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public static void m130790a(Notification notification, int i11) {
        try {
            Bundle bundle = notification.extras;
            if (bundle != null) {
                bundle.putInt("miui.messageCount", i11);
            }
            Object objM128702a = C31891aw.m128702a(notification, "extraNotification");
            if (objM128702a != null) {
                C31891aw.m128703a(objM128702a, "setMessageCount", Integer.valueOf(i11));
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public static void m130791a(Notification notification, int i11, int i12) {
        if (notification != null) {
            if (notification.extras == null) {
                notification.extras = new Bundle();
            }
            notification.extras.putInt("is_priority", i11);
            notification.extras.putInt("mipush_class", i12);
        }
    }

    /* renamed from: a */
    public static String m130789a(Object obj) {
        return (String) m130787a(obj, "msg_busi_type", "");
    }

    /* renamed from: a */
    public static <T> T m130787a(Object obj, String str, T t11) {
        Object objM130786a = null;
        try {
            if (obj instanceof Notification) {
                objM130786a = m130786a((Notification) obj, str);
            } else if (obj instanceof Map) {
                objM130786a = ((Map) obj).get(str);
            } else if (obj instanceof Bundle) {
                objM130786a = ((Bundle) obj).get(str);
            } else {
                AbstractC31818b.m128227a("not support get value from classType:" + obj);
            }
        } catch (Exception e11) {
            AbstractC31818b.m128227a("get value error " + e11);
        }
        return objM130786a == null ? t11 : (T) objM130786a;
    }

    /* renamed from: a */
    public static int m130782a(Context context, String str) {
        return C32030g.m129817b(context, str);
    }

    /* renamed from: a */
    public static void m130794a(Context context, String str, Intent intent) {
        if (intent == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            arrayList.add(str);
        }
        arrayList.addAll(Arrays.asList(f123943a));
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            String str2 = (String) arrayList.get(i11);
            if (!TextUtils.isEmpty(str2)) {
                Intent intent2 = new Intent(intent);
                intent2.setPackage(str2);
                try {
                    if (context.getPackageManager().resolveActivity(intent2, 65536) != null) {
                        intent.setPackage(str2);
                        break;
                    }
                    continue;
                } catch (Exception e11) {
                    AbstractC31818b.m128227a("can't match url intent. " + e11);
                }
            }
        }
        intent.setPackage(intent.getPackage());
    }

    /* renamed from: a */
    public static int m130781a(ContentResolver contentResolver) {
        try {
            return Settings.Global.getInt(contentResolver, "user_aggregate", 0);
        } catch (Exception e11) {
            AbstractC31818b.m128227a("get user aggregate failed, " + e11);
            return 0;
        }
    }

    /* renamed from: a */
    public static boolean m130798a(ContentResolver contentResolver) {
        int iM130781a = m130781a(contentResolver);
        return iM130781a == 1 || iM130781a == 2;
    }

    /* renamed from: a */
    public static boolean m130800a(Map<String, String> map) {
        return Boolean.parseBoolean((String) m130787a(map, "not_suppress", C40111a.f146200j));
    }

    /* renamed from: a */
    public static boolean m130797a(Notification.Builder builder, boolean z11) {
        if (Build.VERSION.SDK_INT >= 26) {
            builder.setGroupAlertBehavior(z11 ? 2 : 1);
            return true;
        }
        AbstractC31818b.m128236b("not support setGroupAlertBehavior");
        return false;
    }

    /* renamed from: a */
    public static int m130783a(Context context, String str, String str2, a<String, String, String> aVar) {
        if (aVar == null) {
            return -1;
        }
        try {
            Bundle bundleM130785a = m130785a(context, aVar.f123952b, str, str2, (Bundle) null);
            if (bundleM130785a == null || !bundleM130785a.containsKey(aVar.f123953c)) {
                return -1;
            }
            return bundleM130785a.getBoolean(aVar.f123953c) ? 1 : 0;
        } catch (Exception unused) {
            return -1;
        }
    }

    /* renamed from: a */
    public static Bundle m130784a(Context context, String str, String str2) {
        try {
            return m130785a(context, f123940a.f123952b, str, str2, (Bundle) null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m130799a(Context context, String str, String str2, a<String, String, String> aVar, boolean z11) {
        if (aVar == null) {
            return false;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putBoolean(aVar.f123953c, z11);
            m130785a(context, aVar.f123951a, str, str2, bundle);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    private static Bundle m130785a(Context context, String str, String str2, String str3, Bundle bundle) {
        if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("package", str2);
            if (!TextUtils.isEmpty(str3)) {
                bundle2.putString("channel_id", str3);
            }
            if (bundle != null) {
                bundle2.putAll(bundle);
            }
            return context.getContentResolver().call(Uri.parse("content://statusbar.notification"), str, (String) null, bundle2);
        }
        throw new IllegalArgumentException("call notification provider failed!");
    }
}
