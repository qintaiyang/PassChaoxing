package com.meizu.p338d0;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.media.RingtoneManager;
import android.net.Uri;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.p364q0.C29010b;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.d0.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28916b {

    /* renamed from: a */
    private static Field f108801a;

    /* renamed from: b */
    private static Field f108802b;

    /* renamed from: c */
    private static Field f108803c;

    /* renamed from: d */
    private static final Object f108804d = new Object();

    /* renamed from: e */
    private static final Map<String, Set<String>> f108805e = new ConcurrentHashMap();

    /* renamed from: f */
    private static Map<String, Uri> f108806f;

    /* renamed from: a */
    public static void m115576a(Notification notification, PendingIntent pendingIntent) throws IllegalAccessException, IllegalArgumentException {
        Field field = f108803c;
        if (field != null) {
            try {
                field.set(notification, pendingIntent);
            } catch (IllegalAccessException e11) {
                DebugLogger.m115483e("NotificationUtils", "setReplyIntent error " + e11.getMessage());
            }
        }
    }

    /* renamed from: b */
    public static Uri m115582b(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str) || RingtoneManager.getActualDefaultRingtoneUri(context, 2) == null) {
            return null;
        }
        if (f108806f == null) {
            m115583b(context);
        }
        Map<String, Uri> map = f108806f;
        if (map != null && map.size() != 0) {
            return f108806f.get(str.toLowerCase());
        }
        return null;
    }

    static {
        try {
            f108801a = Notification.class.getDeclaredField("mFlymeNotification");
            Field declaredField = Class.forName("android.app.NotificationExt").getDeclaredField("internalApp");
            f108802b = declaredField;
            declaredField.setAccessible(true);
        } catch (Exception e11) {
            DebugLogger.m115483e("NotificationUtils", "init NotificationUtils error " + e11.getMessage());
        }
        try {
            Field declaredField2 = Notification.class.getDeclaredField("replyIntent");
            f108803c = declaredField2;
            declaredField2.setAccessible(true);
        } catch (Exception e12) {
            DebugLogger.m115483e("NotificationUtils", "init NotificationUtils error " + e12.getMessage());
        }
    }

    /* renamed from: a */
    public static void m115577a(Notification notification, boolean z11) throws IllegalAccessException, IllegalArgumentException {
        Field field = f108801a;
        if (field == null || f108802b == null) {
            return;
        }
        try {
            f108802b.set(field.get(notification), Integer.valueOf(z11 ? 1 : 0));
        } catch (IllegalAccessException e11) {
            DebugLogger.m115483e("NotificationUtils", "setInternalApp error " + e11.getMessage());
        }
    }

    /* renamed from: b */
    private static synchronized void m115583b(Context context) {
        if (f108806f != null) {
            return;
        }
        Cursor cursor = null;
        try {
            try {
                RingtoneManager ringtoneManager = new RingtoneManager(context);
                ringtoneManager.setType(2);
                cursor = ringtoneManager.getCursor();
            } catch (Exception e11) {
                DebugLogger.m115483e("NotificationUtils", "get ringtone info error, " + e11.getMessage());
                if (0 != 0) {
                }
            }
            if (cursor == null) {
                if (cursor != null) {
                    cursor.close();
                }
                return;
            }
            f108806f = new HashMap(cursor.getCount());
            for (boolean zMoveToFirst = cursor.moveToFirst(); zMoveToFirst; zMoveToFirst = cursor.moveToNext()) {
                String string = cursor.getString(1);
                Uri uriWithAppendedId = ContentUris.withAppendedId(Uri.parse(cursor.getString(2)), cursor.getLong(0));
                if (!TextUtils.isEmpty(string) && uriWithAppendedId != null) {
                    f108806f.put(string.toLowerCase(), uriWithAppendedId);
                }
            }
            cursor.close();
        } catch (Throwable th2) {
            if (0 != 0) {
                cursor.close();
            }
            throw th2;
        }
    }

    /* renamed from: c */
    public static void m115585c(Context context, String str, int i11) {
        Map<String, Set<String>> map = f108805e;
        Set<String> set = map.get(str);
        DebugLogger.m115485i("NotificationUtils", "store notifyId " + i11);
        if (set != null) {
            set.add(String.valueOf(i11));
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(String.valueOf(i11));
        map.put(str, hashSet);
    }

    /* renamed from: a */
    public static void m115578a(Context context) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager != null) {
            notificationManager.cancelAll();
        }
    }

    /* renamed from: b */
    public static void m115584b(Context context, String str, int i11) {
        Set<String> set = f108805e.get(str);
        if (set != null) {
            set.remove(String.valueOf(i11));
            DebugLogger.m115485i("NotificationUtils", "remove notifyId " + i11);
        }
    }

    /* renamed from: a */
    public static void m115579a(Context context, String str) {
        Set<String> set;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager == null || TextUtils.isEmpty(str) || (set = f108805e.get(str)) == null) {
            return;
        }
        for (String str2 : set) {
            DebugLogger.m115485i("NotificationUtils", "clear notifyId " + str2 + " notification");
            notificationManager.cancel(Integer.parseInt(str2));
        }
        set.clear();
    }

    /* renamed from: a */
    public static void m115580a(Context context, String str, int i11) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager != null) {
            DebugLogger.m115485i("NotificationUtils", "clear clearNotification notifyId " + i11);
            notificationManager.cancel(i11);
            Set<String> set = f108805e.get(str);
            if (set != null) {
                set.remove(String.valueOf(i11));
            }
        }
    }

    /* renamed from: a */
    public static boolean m115581a(Context context, String str, String str2) {
        synchronized (f108804d) {
            try {
                if (TextUtils.isEmpty(str2)) {
                    return false;
                }
                int iM116123c = C29010b.m116123c(context, str, str2);
                DebugLogger.m115483e("NotificationUtils", "removeNotifyKey " + str2 + " notifyId " + iM116123c);
                m115584b(context, str, iM116123c);
                return C29010b.m116136i(context, str, str2);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
