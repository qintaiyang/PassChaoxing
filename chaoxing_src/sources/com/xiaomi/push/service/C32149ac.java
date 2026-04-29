package com.xiaomi.push.service;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.chaoxing.android.media.audioplayer.p210ui.C6402c;
import com.chaoxing.mobile.common.C10887i;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31891aw;
import com.xiaomi.push.C32030g;
import com.xiaomi.push.C32049gs;
import com.xiaomi.push.C32097j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.ac */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32149ac {

    /* renamed from: a */
    private static final boolean f123918a = Log.isLoggable("NCHelper", 3);

    /* JADX WARN: Removed duplicated region for block: B:50:0x013b  */
    @TargetApi(26)
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m130718a(C32152af c32152af, NotificationChannel notificationChannel, String str) {
        int iM130710a;
        char c11;
        Context contextM130769a = c32152af.m130769a();
        String id2 = notificationChannel.getId();
        String strM130759a = C32152af.m130759a(id2, c32152af.m130770a());
        boolean z11 = f123918a;
        if (z11) {
            m130719a("appChannelId:" + id2 + " oldChannelId:" + strM130759a);
        }
        if (C32097j.m130562a(contextM130769a) && !TextUtils.equals(id2, strM130759a)) {
            NotificationManager notificationManager = (NotificationManager) contextM130769a.getSystemService("notification");
            NotificationChannel notificationChannel2 = notificationManager.getNotificationChannel(strM130759a);
            NotificationChannel notificationChannelM130768a = c32152af.m130768a(id2);
            if (z11) {
                m130719a("xmsfChannel:" + notificationChannel2);
                m130719a("appChannel:" + notificationChannelM130768a);
            }
            if (notificationChannel2 != null) {
                NotificationChannel notificationChannelM130711a = m130711a(id2, notificationChannel2);
                if (z11) {
                    m130719a("copyXmsf copyXmsfChannel:" + notificationChannelM130711a);
                }
                if (notificationChannelM130768a != null) {
                    iM130710a = m130710a(notificationChannelM130768a);
                    c32152af.m130776a(notificationChannelM130711a, iM130710a == 0);
                    c11 = 3;
                } else {
                    iM130710a = m130710a(notificationChannel2);
                    m130714a(contextM130769a, c32152af, notificationChannelM130711a, iM130710a, notificationChannel2.getId());
                    c11 = 4;
                }
                m130722b(contextM130769a, id2);
                notificationManager.deleteNotificationChannel(strM130759a);
            } else if (notificationChannelM130768a == null) {
                if (z11) {
                    m130719a("appHack createNotificationChannel:" + notificationChannel);
                }
                c32152af.m130775a(notificationChannel);
                iM130710a = 0;
                c11 = 1;
            } else if (!m130721a(contextM130769a, id2) && m130720a(notificationChannel, notificationChannelM130768a)) {
                if (z11) {
                    m130719a("appHack updateNotificationChannel:" + notificationChannel);
                }
                iM130710a = m130710a(notificationChannelM130768a);
                c32152af.m130776a(notificationChannel, iM130710a == 0);
                c11 = 2;
            }
            C32185f.m130972a(c32152af.m130769a(), c32152af.m130770a(), id2, notificationChannel.getImportance(), str, c11 != 1 || c11 == 4 || c11 == 3, iM130710a);
        }
        NotificationChannel notificationChannelM130768a2 = c32152af.m130768a(id2);
        if (z11) {
            m130719a("elseLogic getNotificationChannel:" + notificationChannelM130768a2);
        }
        if (notificationChannelM130768a2 == null) {
            c32152af.m130775a(notificationChannel);
        }
        iM130710a = 0;
        c11 = 0;
        C32185f.m130972a(c32152af.m130769a(), c32152af.m130770a(), id2, notificationChannel.getImportance(), str, c11 != 1 || c11 == 4 || c11 == 3, iM130710a);
    }

    /* renamed from: b */
    private static void m130722b(Context context, String str) {
        if (f123918a) {
            m130719a("recordCopiedChannel:" + str);
        }
        m130712a(context).edit().putBoolean(str, true).apply();
    }

    /* renamed from: c */
    private static void m130723c(Context context, String str) {
        try {
            C32152af c32152afM130756a = C32152af.m130756a(context, str);
            Set<String> setKeySet = m130712a(context).getAll().keySet();
            ArrayList arrayList = new ArrayList();
            for (String str2 : setKeySet) {
                if (c32152afM130756a.m130777a(str2)) {
                    arrayList.add(str2);
                    if (f123918a) {
                        m130719a("delete channel copy record:" + str2);
                    }
                }
            }
            m130716a(context, arrayList);
        } catch (Exception unused) {
        }
    }

    @TargetApi(26)
    /* renamed from: a */
    private static boolean m130720a(NotificationChannel notificationChannel, NotificationChannel notificationChannel2) {
        boolean z11;
        if (notificationChannel == null || notificationChannel2 == null) {
            return false;
        }
        boolean z12 = true;
        if (TextUtils.equals(notificationChannel.getName(), notificationChannel2.getName())) {
            z11 = false;
        } else {
            if (f123918a) {
                m130719a("appHack channelConfigLowerCompare:getName");
            }
            z11 = true;
        }
        if (!TextUtils.equals(notificationChannel.getDescription(), notificationChannel2.getDescription())) {
            if (f123918a) {
                m130719a("appHack channelConfigLowerCompare:getDescription");
            }
            z11 = true;
        }
        if (notificationChannel.getImportance() != notificationChannel2.getImportance()) {
            notificationChannel.setImportance(Math.min(notificationChannel.getImportance(), notificationChannel2.getImportance()));
            if (f123918a) {
                m130719a("appHack channelConfigLowerCompare:getImportance  " + notificationChannel.getImportance() + " " + notificationChannel2.getImportance());
            }
            z11 = true;
        }
        if (notificationChannel.shouldVibrate() != notificationChannel2.shouldVibrate()) {
            notificationChannel.enableVibration(false);
            if (f123918a) {
                m130719a("appHack channelConfigLowerCompare:enableVibration");
            }
            z11 = true;
        }
        if (notificationChannel.shouldShowLights() != notificationChannel2.shouldShowLights()) {
            notificationChannel.enableLights(false);
            if (f123918a) {
                m130719a("appHack channelConfigLowerCompare:enableLights");
            }
            z11 = true;
        }
        if ((notificationChannel.getSound() != null) != (notificationChannel2.getSound() != null)) {
            notificationChannel.setSound(null, null);
            if (f123918a) {
                m130719a("appHack channelConfigLowerCompare:setSound");
            }
        } else {
            z12 = z11;
        }
        if (f123918a) {
            m130719a("appHack channelConfigLowerCompare:isDifferent:" + z12);
        }
        return z12;
    }

    /* renamed from: a */
    private static int m130710a(NotificationChannel notificationChannel) {
        int iIntValue = 0;
        try {
            iIntValue = ((Integer) C31891aw.m128712b((Object) notificationChannel, "getUserLockedFields", new Object[0])).intValue();
            if (!f123918a) {
                return iIntValue;
            }
            m130719a("isUserLockedChannel:" + iIntValue + " " + notificationChannel);
            return iIntValue;
        } catch (Exception e11) {
            AbstractC31818b.m128228a("NCHelper", "is user locked error" + e11);
            return iIntValue;
        }
    }

    @TargetApi(26)
    /* renamed from: a */
    private static NotificationChannel m130711a(String str, NotificationChannel notificationChannel) {
        C10887i.m41495a();
        NotificationChannel notificationChannelM23248a = C6402c.m23248a(str, notificationChannel.getName(), notificationChannel.getImportance());
        notificationChannelM23248a.setDescription(notificationChannel.getDescription());
        notificationChannelM23248a.enableVibration(notificationChannel.shouldVibrate());
        notificationChannelM23248a.enableLights(notificationChannel.shouldShowLights());
        notificationChannelM23248a.setSound(notificationChannel.getSound(), notificationChannel.getAudioAttributes());
        notificationChannelM23248a.setLockscreenVisibility(notificationChannel.getLockscreenVisibility());
        return notificationChannelM23248a;
    }

    /* renamed from: a */
    private static boolean m130721a(Context context, String str) {
        if (f123918a) {
            m130719a("checkCopeidChannel:newFullChannelId:" + str + "  " + m130712a(context).getBoolean(str, false));
        }
        return m130712a(context).getBoolean(str, false);
    }

    /* renamed from: a */
    private static void m130716a(Context context, List<String> list) {
        if (f123918a) {
            m130719a("deleteCopiedChannelRecord:" + list);
        }
        if (list.isEmpty()) {
            return;
        }
        SharedPreferences.Editor editorEdit = m130712a(context).edit();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            editorEdit.remove(it.next());
        }
        editorEdit.apply();
    }

    /* renamed from: a */
    private static SharedPreferences m130712a(Context context) {
        return context.getSharedPreferences("mipush_channel_copy_sp", 0);
    }

    @TargetApi(26)
    /* renamed from: a */
    public static String m130713a(C32152af c32152af, String str, CharSequence charSequence, String str2, int i11, int i12, String str3, String str4) {
        String strM130771a = c32152af.m130771a(str);
        boolean z11 = f123918a;
        if (z11) {
            m130719a("createChannel: appChannelId:" + strM130771a + " serverChannelId:" + str + " serverChannelName:" + ((Object) charSequence) + " serverChannelDesc:" + str2 + " serverChannelNotifyType:" + i11 + " serverChannelName:" + ((Object) charSequence) + " serverChannelImportance:" + i12 + " channelSoundStr:" + str3 + " channelPermissions:" + str4);
        }
        NotificationChannel notificationChannelM23248a = C6402c.m23248a(strM130771a, charSequence, i12);
        notificationChannelM23248a.setDescription(str2);
        notificationChannelM23248a.enableVibration((i11 & 2) != 0);
        notificationChannelM23248a.enableLights((i11 & 4) != 0);
        if ((i11 & 1) == 0) {
            notificationChannelM23248a.setSound(null, null);
        } else if (!TextUtils.isEmpty(str3)) {
            if (str3.startsWith("android.resource://" + c32152af.m130770a())) {
                notificationChannelM23248a.setSound(Uri.parse(str3), Notification.AUDIO_ATTRIBUTES_DEFAULT);
            }
        }
        if (z11) {
            m130719a("create channel:" + notificationChannelM23248a);
        }
        m130718a(c32152af, notificationChannelM23248a, str4);
        return strM130771a;
    }

    /* renamed from: a */
    private static void m130719a(String str) {
        AbstractC31818b.m128228a("NCHelper", str);
    }

    /* renamed from: a */
    public static void m130715a(Context context, String str) {
        if (!C32097j.m130562a(context) || TextUtils.isEmpty(str)) {
            return;
        }
        m130723c(context, str);
        C32185f.m130971a(context, str);
    }

    /* renamed from: a */
    public static void m130717a(C32049gs c32049gs) {
        Map<String, String> map;
        if (c32049gs == null || (map = c32049gs.f123265a) == null || !map.containsKey("REMOVE_CHANNEL_MARK")) {
            return;
        }
        c32049gs.f123261a = 0;
        c32049gs.f123265a.remove("channel_id");
        c32049gs.f123265a.remove("channel_importance");
        c32049gs.f123265a.remove("channel_name");
        c32049gs.f123265a.remove("channel_description");
        c32049gs.f123265a.remove("channel_perm");
        AbstractC31818b.m128227a("delete channel info by:" + c32049gs.f123265a.get("REMOVE_CHANNEL_MARK"));
        c32049gs.f123265a.remove("REMOVE_CHANNEL_MARK");
    }

    @SuppressLint({"WrongConstant"})
    @TargetApi(26)
    /* renamed from: a */
    public static void m130714a(Context context, C32152af c32152af, NotificationChannel notificationChannel, int i11, String str) {
        if (i11 > 0) {
            int iM130967a = C32030g.m129805a(context) >= 2 ? C32185f.m130967a(context.getPackageName(), str) : 0;
            NotificationChannel notificationChannelM130711a = m130711a(notificationChannel.getId(), notificationChannel);
            if ((i11 & 32) != 0) {
                if (notificationChannel.getSound() != null) {
                    notificationChannelM130711a.setSound(null, null);
                } else {
                    notificationChannelM130711a.setSound(Settings.System.DEFAULT_NOTIFICATION_URI, Notification.AUDIO_ATTRIBUTES_DEFAULT);
                }
            }
            if ((i11 & 16) != 0) {
                if (notificationChannel.shouldVibrate()) {
                    notificationChannelM130711a.enableVibration(false);
                } else {
                    notificationChannelM130711a.enableVibration(true);
                }
            }
            if ((i11 & 8) != 0) {
                if (notificationChannel.shouldShowLights()) {
                    notificationChannelM130711a.enableLights(false);
                } else {
                    notificationChannelM130711a.enableLights(true);
                }
            }
            if ((i11 & 4) != 0) {
                int importance = notificationChannel.getImportance() - 1;
                if (importance <= 0) {
                    importance = 2;
                }
                notificationChannelM130711a.setImportance(importance);
            }
            if ((i11 & 2) != 0) {
                notificationChannelM130711a.setLockscreenVisibility(notificationChannel.getLockscreenVisibility() - 1);
            }
            c32152af.m130775a(notificationChannelM130711a);
            c32152af.m130776a(notificationChannel, true);
            C32185f.m130977a(c32152af.m130770a(), notificationChannel.getId(), iM130967a, 0);
            return;
        }
        c32152af.m130775a(notificationChannel);
    }
}
