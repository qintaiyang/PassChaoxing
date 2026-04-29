package com.xiaomi.push.service;

import android.app.NotificationChannel;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.core.app.C1083i;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.C31891aw;
import com.xiaomi.push.C32097j;
import com.xiaomi.push.C32106r;
import com.xiaomi.push.C32107s;
import com.xiaomi.push.service.C32153ag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32185f {

    /* renamed from: a */
    private static final SparseArray<C32153ag.a<String, String, String>> f124125a;

    /* renamed from: a */
    private static final int[] f124126a = {1, 2, 4, 8, 16};

    /* renamed from: b */
    private static final SparseArray<Integer> f124127b;

    /* renamed from: a */
    private static boolean m130979a(int i11, int i12) {
        return i11 >= 4 || (i12 & 2) > 0 || (i12 & 1) > 0 || (i12 & 8) > 0 || (i12 & 16) > 0;
    }

    static {
        int i11 = 5;
        f124125a = new SparseArray<C32153ag.a<String, String, String>>(i11) { // from class: com.xiaomi.push.service.f.1
            {
                put(1, C32153ag.f123944b);
                put(2, C32153ag.f123945c);
                put(4, C32153ag.f123946d);
                put(8, C32153ag.f123948f);
                put(16, C32153ag.f123947e);
            }
        };
        f124127b = new SparseArray<Integer>(i11) { // from class: com.xiaomi.push.service.f.2
            {
                put(1, 32);
                put(2, 16);
                put(4, 8);
                put(8, 4);
                put(16, 2);
            }
        };
    }

    /* renamed from: a */
    public static int m130967a(String str, String str2) {
        int i11 = m130980a(str, str2, 8) ? 8 : 0;
        if (m130980a(str, str2, 16)) {
            i11 |= 16;
        }
        if (m130980a(str, str2, 1)) {
            i11 |= 1;
        }
        if (m130980a(str, str2, 2)) {
            i11 |= 2;
        }
        return m130980a(str, str2, 4) ? i11 | 4 : i11;
    }

    /* renamed from: a */
    public static void m130972a(Context context, String str, String str2, int i11, String str3, boolean z11, int i12) {
        if (C32097j.m130562a(context) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            int iM130606a = C32107s.m130606a(str3, 0);
            boolean zM130979a = m130979a(i11, iM130606a);
            if (z11) {
                m130977a(str, str2, iM130606a, i12);
                if (zM130979a) {
                    synchronized (C32185f.class) {
                        m130973a(m130969a(context), iM130606a, str2);
                    }
                    return;
                }
                return;
            }
            synchronized (C32185f.class) {
                try {
                    SharedPreferences sharedPreferencesM130969a = m130969a(context);
                    if (zM130979a || sharedPreferencesM130969a.contains(str2)) {
                        m130974a(sharedPreferencesM130969a, iM130606a, str, str2, i12);
                        if (zM130979a) {
                            m130973a(sharedPreferencesM130969a, iM130606a, str2);
                        } else {
                            m130975a(sharedPreferencesM130969a, str2);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return;
        }
        if (C32097j.m130562a(context)) {
            AbstractC31818b.m128227a("ChannelPC: can`t setup permission with permissionCode:" + String.valueOf(str3) + " channelId:" + String.valueOf(str2) + " targetPkg:" + str);
        }
    }

    /* renamed from: a */
    public static void m130971a(Context context, String str) {
        List<NotificationChannel> listM130772a;
        if (!C32097j.m130562a(context) || TextUtils.isEmpty(str) || (listM130772a = C32152af.m130756a(context, str).m130772a()) == null) {
            return;
        }
        synchronized (C32185f.class) {
            try {
                SharedPreferences sharedPreferencesM130969a = m130969a(context);
                ArrayList arrayList = new ArrayList();
                Iterator<NotificationChannel> it = listM130772a.iterator();
                while (it.hasNext()) {
                    String str2 = (String) C31891aw.m128702a(C1083i.m1572a(it.next()), "mId");
                    if (!TextUtils.isEmpty(str2) && sharedPreferencesM130969a.contains(str2)) {
                        arrayList.add(str2);
                    }
                }
                if (arrayList.size() > 0) {
                    m130976a(sharedPreferencesM130969a, arrayList);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public static void m130977a(String str, String str2, int i11, int i12) {
        for (int i13 : f124126a) {
            if ((f124127b.get(i13).intValue() & i12) == 0) {
                m130978a(str, str2, i13, (i11 & i13) > 0);
            } else {
                AbstractC31818b.m128227a("ChannelPermissions.grantPermission:" + str + Constants.COLON_SEPARATOR + str2 + ": <" + i13 + "> :stoped by userLock");
            }
        }
    }

    /* renamed from: a */
    private static void m130978a(String str, String str2, int i11, boolean z11) {
        AbstractC31818b.m128227a("ChannelPermissions.grantPermission:" + str + Constants.COLON_SEPARATOR + str2 + ": <" + i11 + "=" + z11 + "> :" + C32153ag.m130799a(C32106r.m130596a(), str, str2, f124125a.get(i11), z11));
    }

    /* renamed from: a */
    public static int m130968a(String str, String str2, int i11) {
        return C32153ag.m130783a(C32106r.m130596a(), str, str2, f124125a.get(i11));
    }

    /* renamed from: a */
    public static Bundle m130970a(String str, String str2) {
        return C32153ag.m130784a(C32106r.m130596a(), str, str2);
    }

    /* renamed from: a */
    private static boolean m130980a(String str, String str2, int i11) {
        boolean z11 = C32153ag.m130783a(C32106r.m130596a(), str, str2, f124125a.get(i11)) == 1;
        AbstractC31818b.m128227a("ChannelPermissions.checkPermission:" + str + Constants.COLON_SEPARATOR + str2 + ": <" + i11 + "=" + z11 + ">");
        return z11;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008c  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m130965a(Context context, String str, NotificationChannel notificationChannel) {
        int iM130968a;
        if (Build.VERSION.SDK_INT >= 26 && context != null && !TextUtils.isEmpty(str) && notificationChannel != null) {
            int i11 = notificationChannel.getImportance() != 0 ? 1 : 2;
            int i12 = 8;
            if (C32153ag.m130796a()) {
                Bundle bundleM130970a = m130970a(str, notificationChannel.getId());
                C32153ag.a<String, String, String> aVar = C32153ag.f123948f;
                if (bundleM130970a.containsKey(aVar.f123953c)) {
                    if (bundleM130970a.getBoolean(aVar.f123953c) && notificationChannel.getImportance() >= 4) {
                        i12 = 4;
                    }
                    i11 |= i12;
                }
                C32153ag.a<String, String, String> aVar2 = C32153ag.f123947e;
                if (bundleM130970a.containsKey(aVar2.f123953c)) {
                    i11 |= bundleM130970a.getBoolean(aVar2.f123953c) ? 16 : 32;
                }
            } else {
                int iM130968a2 = m130968a(str, notificationChannel.getId(), 8);
                if (iM130968a2 == 1) {
                    i11 = notificationChannel.getImportance() >= 4 ? i11 | 4 : i11 | 8;
                    iM130968a = m130968a(str, notificationChannel.getId(), 16);
                    if (iM130968a != 1) {
                        i11 |= 16;
                    } else if (iM130968a == 0) {
                        i11 |= 32;
                    }
                } else {
                    if (iM130968a2 == 0) {
                    }
                    iM130968a = m130968a(str, notificationChannel.getId(), 16);
                    if (iM130968a != 1) {
                    }
                }
            }
            return (notificationChannel.getSound() != null ? i11 | 64 : i11 | 128) | (notificationChannel.shouldVibrate() ? 256 : 512);
        }
        AbstractC31818b.m128227a("context|packageName|channel must not be null ");
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m130966a(Context context, String str, String str2) {
        if (Build.VERSION.SDK_INT >= 26 && context != null && !TextUtils.isEmpty(str)) {
            C32152af c32152afM130756a = C32152af.m130756a(context, str);
            if (c32152afM130756a != null) {
                NotificationChannel notificationChannelM130768a = c32152afM130756a.m130768a(c32152afM130756a.m130771a(str2));
                if (notificationChannelM130768a != null) {
                    int i11 = notificationChannelM130768a.getImportance() != 0 ? 1 : 2;
                    int iM130968a = m130968a(str, notificationChannelM130768a.getId(), 8);
                    if (iM130968a == 1) {
                        i11 = notificationChannelM130768a.getImportance() >= 4 ? i11 | 4 : i11 | 8;
                    } else if (iM130968a == 0) {
                    }
                    int iM130968a2 = m130968a(str, notificationChannelM130768a.getId(), 16);
                    return iM130968a2 == 1 ? i11 | 16 : iM130968a2 == 0 ? i11 | 32 : i11;
                }
                AbstractC31818b.m128227a("Channel must not be null");
                return 0;
            }
            AbstractC31818b.m128227a("create NMHelper error");
            return 0;
        }
        AbstractC31818b.m128227a("Must greater than or equal android O and context|packageName not be null");
        return 0;
    }

    /* renamed from: a */
    private static void m130974a(SharedPreferences sharedPreferences, int i11, String str, String str2, int i12) {
        if (sharedPreferences.getInt(str2, 0) != i11) {
            m130977a(str, str2, i11, i12);
        }
    }

    /* renamed from: a */
    private static void m130973a(SharedPreferences sharedPreferences, int i11, String str) {
        sharedPreferences.edit().putInt(str, i11).commit();
    }

    /* renamed from: a */
    private static void m130975a(SharedPreferences sharedPreferences, String str) {
        m130976a(sharedPreferences, new ArrayList<String>(str) { // from class: com.xiaomi.push.service.f.3

            /* renamed from: a */
            final /* synthetic */ String f124128a;

            {
                this.f124128a = str;
                add(str);
            }
        });
    }

    /* renamed from: a */
    private static void m130976a(SharedPreferences sharedPreferences, List<String> list) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            editorEdit.remove(it.next());
        }
        editorEdit.commit();
    }

    /* renamed from: a */
    private static SharedPreferences m130969a(Context context) {
        return context.getSharedPreferences("ch_permission_cache_file", 0);
    }
}
