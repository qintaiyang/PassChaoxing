package com.chaoxing.mobile.common;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.RequiresApi;
import androidx.core.app.C1083i;
import com.chaoxing.android.media.audioplayer.p210ui.C6402c;
import com.vivo.push.util.NotifyAdapterUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.common.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10888j {

    /* renamed from: a */
    public static Handler f36897a = new Handler(Looper.getMainLooper());

    @RequiresApi(api = 26)
    /* renamed from: b */
    public static void m41497b(Context context) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        List<NotificationChannel> listM41498c = m41498c();
        boolean z11 = false;
        for (int i11 = 0; i11 < listM41498c.size(); i11++) {
            notificationManager.createNotificationChannel(C1083i.m1572a(listM41498c.get(i11)));
        }
        Iterator<NotificationChannel> it = listM41498c.iterator();
        while (it.hasNext()) {
            if (m41499d(C1083i.m1572a(it.next()))) {
                z11 = true;
            }
        }
        if (z11 || !m41500e()) {
            return;
        }
        notificationManager.createNotificationChannel(m41496a(NotificationChannelInfo.CHANNEL_VPUSH));
    }

    @RequiresApi(api = 26)
    /* renamed from: c */
    public static List<NotificationChannel> m41498c() {
        ArrayList arrayList = new ArrayList();
        NotificationChannel notificationChannelM41496a = m41496a(NotificationChannelInfo.CHANNEL_MESSAGE);
        notificationChannelM41496a.setSound(null, null);
        arrayList.add(notificationChannelM41496a);
        arrayList.add(m41496a(NotificationChannelInfo.CHANNEL_VOICE_CALL));
        arrayList.add(m41496a(NotificationChannelInfo.CHANNEL_TODO));
        arrayList.add(m41496a(NotificationChannelInfo.CHANNEL_DEFAULT));
        return arrayList;
    }

    /* renamed from: e */
    public static boolean m41500e() {
        String str = Build.MANUFACTURER;
        return str != null && str.toLowerCase().contains("vivo");
    }

    @RequiresApi(api = 26)
    /* renamed from: a */
    public static NotificationChannel m41496a(NotificationChannelInfo channelInfo) {
        C10887i.m41495a();
        NotificationChannel notificationChannelM23248a = C6402c.m23248a(channelInfo.getChannelId(), channelInfo.getChannelName(), 3);
        notificationChannelM23248a.setDescription(channelInfo.getChannelDescription());
        return notificationChannelM23248a;
    }

    @RequiresApi(api = 26)
    /* renamed from: d */
    public static boolean m41499d(NotificationChannel channel) {
        if (m41500e() && channel != null && NotifyAdapterUtil.PRIMARY_CHANNEL.equals(channel.getId())) {
            return true;
        }
        return false;
    }
}
