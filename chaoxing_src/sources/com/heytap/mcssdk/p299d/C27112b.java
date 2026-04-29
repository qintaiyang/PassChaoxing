package com.heytap.mcssdk.p299d;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.heytap.mcssdk.PushService;
import com.heytap.mcssdk.constant.C27109c;
import com.heytap.mcssdk.constant.C27110d;
import com.heytap.mcssdk.p302g.C27120a;
import com.heytap.mcssdk.utils.C27124d;
import com.heytap.msp.push.HeytapPushManager;
import com.heytap.msp.push.constant.ConfigConstant;
import com.heytap.msp.push.mode.DataMessage;
import com.heytap.msp.push.mode.NotificationSortMessage;
import com.heytap.msp.push.notification.ISortListener;
import com.heytap.msp.push.notification.PushNotification;
import com.heytap.msp.push.statis.StatisticUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.heytap.mcssdk.d.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27112b {

    /* renamed from: c */
    private int f102138c;

    /* renamed from: d */
    private int f102139d;

    /* renamed from: f */
    private int f102141f;

    /* renamed from: g */
    private int f102142g;

    /* renamed from: h */
    private StatusBarNotification f102143h;

    /* renamed from: a */
    private int f102136a = 3;

    /* renamed from: b */
    private List<NotificationSortMessage> f102137b = new ArrayList();

    /* renamed from: e */
    private List<String> f102140e = new ArrayList();

    /* renamed from: com.heytap.mcssdk.d.b$a */
    public static class a {

        /* renamed from: a */
        private static final C27112b f102144a = new C27112b();

        private a() {
        }
    }

    /* renamed from: a */
    private int m109129a(List<NotificationSortMessage> list, int i11) {
        int size = list == null ? 0 : list.size();
        if (i11 <= 0 || size == 0) {
            return i11;
        }
        if (size < i11) {
            int i12 = i11 - size;
            list.clear();
            return i12;
        }
        for (int i13 = 0; i13 < i11; i13++) {
            list.remove((size - 1) - i13);
        }
        return 0;
    }

    /* renamed from: b */
    private void m109145b() {
        this.f102141f = 0;
        this.f102142g = 0;
        this.f102138c = 0;
        this.f102139d = 0;
        this.f102137b.clear();
        this.f102140e.clear();
        this.f102143h = null;
    }

    /* renamed from: a */
    public static C27112b m109130a() {
        return a.f102144a;
    }

    /* renamed from: b */
    private void m109146b(int i11) {
        if (i11 == -1) {
            this.f102142g++;
        } else if (i11 == 1) {
            this.f102141f++;
        }
    }

    /* renamed from: a */
    private DataMessage m109131a(Context context, NotificationSortMessage notificationSortMessage) {
        DataMessage dataMessage = new DataMessage(context.getPackageName(), notificationSortMessage.getMessageId());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C27110d.b.f102127a, "false");
            String statisticData = notificationSortMessage.getStatisticData();
            if (!TextUtils.isEmpty(statisticData)) {
                jSONObject.put(C27110d.b.f102128b, statisticData);
            }
            dataMessage.setStatisticsExtra(jSONObject.toString());
        } catch (JSONException unused) {
        }
        return dataMessage;
    }

    /* renamed from: a */
    private void m109132a(int i11) {
        if (i11 == 7) {
            this.f102138c++;
        } else if (i11 == 5) {
            this.f102139d++;
        }
    }

    /* renamed from: a */
    private void m109133a(NotificationManager notificationManager, Context context, int i11) {
        m109140a(C27111a.m109128a(notificationManager, context.getPackageName()), i11);
    }

    /* renamed from: a */
    private void m109134a(Context context, NotificationManager notificationManager, int i11) {
        m109129a(this.f102137b, i11);
        m109135a(context, notificationManager, this.f102137b);
    }

    /* renamed from: a */
    private void m109135a(Context context, NotificationManager notificationManager, List<NotificationSortMessage> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        ArrayList arrayList = new ArrayList();
        m109136a(context, notificationManager, jSONArray, list, arrayList);
        if (jSONArray.length() != 0) {
            try {
                jSONObject.put(C27110d.b.f102129c, jSONArray);
                HeytapPushManager.cancelNotification(jSONObject);
            } catch (JSONException unused) {
            }
        }
        if (arrayList.size() != 0) {
            HashMap map = new HashMap();
            map.put(C27109c.a.f102123d, arrayList);
            StatisticUtils.statisticEvent(context, map);
        }
    }

    /* renamed from: a */
    private void m109136a(Context context, NotificationManager notificationManager, JSONArray jSONArray, List<NotificationSortMessage> list, List<DataMessage> list2) {
        for (NotificationSortMessage notificationSortMessage : list) {
            if (notificationSortMessage.isMcs()) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(ConfigConstant.NotificationSort.EXTRA_MESSAGE_ID, notificationSortMessage.getMessageId());
                    jSONObject.put(ConfigConstant.NotificationSort.EXTRA_NOTIFY_ID, notificationSortMessage.getNotifyId());
                    jSONArray.put(jSONObject);
                } catch (JSONException unused) {
                }
            } else {
                list2.add(m109131a(context, notificationSortMessage));
                this.f102140e.add(notificationSortMessage.getMessageId());
            }
            notificationManager.cancel(notificationSortMessage.getNotifyId());
        }
    }

    /* renamed from: a */
    private void m109137a(NotificationSortMessage notificationSortMessage) {
        if (notificationSortMessage.getAutoDelete() != 1) {
            return;
        }
        if (this.f102137b.size() != 0) {
            for (int size = this.f102137b.size() - 1; size >= 0; size--) {
                NotificationSortMessage notificationSortMessage2 = this.f102137b.get(size);
                if (notificationSortMessage.getImportantLevel() >= notificationSortMessage2.getImportantLevel() && notificationSortMessage.getPostTime() >= notificationSortMessage2.getPostTime()) {
                    this.f102137b.add(size + 1, notificationSortMessage2);
                    return;
                }
            }
        }
        this.f102137b.add(0, notificationSortMessage);
    }

    /* renamed from: a */
    private void m109138a(ISortListener iSortListener, boolean z11, PushNotification.Builder builder) {
        if (iSortListener != null) {
            iSortListener.buildCompleted(z11, builder, this.f102140e);
        }
    }

    /* renamed from: a */
    private void m109139a(PushNotification.Builder builder, NotificationSortMessage notificationSortMessage) {
        Bundle bundle = new Bundle();
        bundle.putInt(ConfigConstant.NotificationSort.EXTRA_AUTO_DELETE, notificationSortMessage.getAutoDelete());
        bundle.putInt(ConfigConstant.NotificationSort.EXTRA_IMPORTANT_LEVEL, notificationSortMessage.getImportantLevel());
        bundle.putString(ConfigConstant.NotificationSort.EXTRA_MESSAGE_ID, notificationSortMessage.getMessageId());
        bundle.putLong(ConfigConstant.NotificationSort.EXTRA_POST_TIME, System.currentTimeMillis());
        bundle.putBoolean(ConfigConstant.NotificationSort.EXTRA_IS_MCS, false);
        bundle.putString(ConfigConstant.NotificationSort.EXTRA_STATISTIC_DATA, notificationSortMessage.getStatisticData());
        builder.addExtras(bundle);
        builder.setGroup(notificationSortMessage.getGroup());
    }

    /* renamed from: a */
    public void m109147a(PushNotification.Builder builder, ISortListener iSortListener) {
        if (builder == null) {
            return;
        }
        m109138a(iSortListener, m109144a(builder, builder.getAutoDelete(), builder.getImportantLevel(), builder.getMessageId(), builder.getStatisticData()), builder);
    }

    /* renamed from: a */
    private void m109140a(StatusBarNotification[] statusBarNotificationArr, int i11) {
        m109145b();
        if (statusBarNotificationArr != null && statusBarNotificationArr.length != 0) {
            for (StatusBarNotification statusBarNotification : statusBarNotificationArr) {
                Bundle bundle = statusBarNotification.getNotification().extras;
                boolean z11 = bundle.getBoolean(ConfigConstant.NotificationSort.EXTRA_IS_MCS, true);
                long j11 = bundle.getLong(ConfigConstant.NotificationSort.EXTRA_POST_TIME, statusBarNotification.getPostTime());
                String string = bundle.getString(ConfigConstant.NotificationSort.EXTRA_MESSAGE_ID, "");
                int i12 = bundle.getInt(ConfigConstant.NotificationSort.EXTRA_AUTO_DELETE, 1);
                int i13 = bundle.getInt(ConfigConstant.NotificationSort.EXTRA_IMPORTANT_LEVEL, 5);
                String string2 = bundle.getString(ConfigConstant.NotificationSort.EXTRA_STATISTIC_DATA);
                int id2 = statusBarNotification.getId();
                if (i11 == id2) {
                    this.f102143h = statusBarNotification;
                    return;
                }
                NotificationSortMessage notificationSortMessage = new NotificationSortMessage(string, i13, i12, z11, j11, id2, string2);
                m109146b(i12);
                m109132a(i13);
                m109137a(notificationSortMessage);
            }
        }
        if (C27124d.m109199g()) {
            C27124d.m109179b("initParams : notDelete:" + this.f102142g + " canDelete : " + this.f102141f + "\n highSize : " + this.f102138c + " normalSize :" + this.f102139d + '\n');
            StringBuilder sb2 = new StringBuilder();
            sb2.append("canDeleteList size : ");
            sb2.append(this.f102137b.size());
            C27124d.m109179b(sb2.toString());
            for (int i14 = 0; i14 < this.f102137b.size(); i14++) {
                NotificationSortMessage notificationSortMessage2 = this.f102137b.get(i14);
                C27124d.m109179b("第" + i14 + "条消息 messageId : " + notificationSortMessage2.getMessageId() + " importanceLevel : " + notificationSortMessage2.getImportantLevel() + " autoDelete : " + notificationSortMessage2.getAutoDelete() + " notifyId: " + notificationSortMessage2.getNotifyId() + " postTime:" + notificationSortMessage2.getPostTime());
            }
        }
    }

    /* renamed from: a */
    private boolean m109141a(NotificationManager notificationManager, Context context, PushNotification.Builder builder, NotificationSortMessage notificationSortMessage) {
        StringBuilder sb2;
        if (C27124d.m109199g()) {
            C27124d.m109179b("dealCurrentMessage : deleteNumber" + (this.f102141f + this.f102142g) + " keepNumber : " + this.f102136a);
        }
        boolean zM109142a = true;
        if (this.f102141f + this.f102142g < this.f102136a) {
            if (notificationSortMessage.getAutoDelete() == -1) {
                sb2 = new StringBuilder();
                sb2.append(C27110d.a.f102125b);
            } else {
                sb2 = new StringBuilder();
                sb2.append(C27110d.a.f102126c);
            }
            sb2.append(context.getPackageName());
            notificationSortMessage.setGroup(sb2.toString());
        } else if (notificationSortMessage.getAutoDelete() == -1) {
            notificationSortMessage.setGroup(C27110d.a.f102125b + context.getPackageName());
            int i11 = this.f102136a - this.f102142g;
            if (C27124d.m109199g()) {
                C27124d.m109179b("dealCurrentMessage : allowDelete :" + i11);
            }
            if (i11 > 0) {
                m109134a(context, notificationManager, i11 - 1);
            } else {
                Notification notificationM109124a = C27111a.m109124a(context, notificationSortMessage.getGroup(), builder);
                if (notificationM109124a != null) {
                    notificationManager.notify(4096, notificationM109124a);
                }
            }
        } else {
            zM109142a = m109142a(context, notificationManager, notificationSortMessage);
        }
        if (C27124d.m109199g()) {
            C27124d.m109179b("dealCurrentMessage : needPost :" + zM109142a);
        }
        if (zM109142a) {
            m109139a(builder, notificationSortMessage);
            return zM109142a;
        }
        C27120a.m109161a(context, C27109c.a.f102122c, m109131a(context, notificationSortMessage));
        return zM109142a;
    }

    /* renamed from: a */
    private boolean m109142a(Context context, NotificationManager notificationManager, NotificationSortMessage notificationSortMessage) {
        int i11 = this.f102142g;
        int i12 = this.f102136a;
        boolean z11 = false;
        if (i11 >= i12) {
            return false;
        }
        int i13 = i12 - i11;
        if (C27124d.m109199g()) {
            C27124d.m109179b("judgeShowCurrentMessage : allowDelete" + i13);
        }
        if (notificationSortMessage.getImportantLevel() == 7 || (notificationSortMessage.getImportantLevel() != 5 ? this.f102138c + this.f102139d < i13 : this.f102138c < i13)) {
            z11 = true;
        }
        if (z11) {
            m109134a(context, notificationManager, i13 - 1);
        }
        return z11;
    }

    /* renamed from: a */
    public boolean m109148a(Context context, NotificationManager notificationManager, NotificationSortMessage notificationSortMessage, PushNotification.Builder builder) {
        int i11;
        if (notificationSortMessage.getAutoDelete() == 0 || (i11 = Build.VERSION.SDK_INT) < 24 || i11 >= 30) {
            return false;
        }
        if (!C27111a.m109127a(notificationManager, context.getPackageName(), 4096)) {
            return true;
        }
        notificationSortMessage.setGroup(C27110d.a.f102125b + context.getPackageName());
        m109139a(builder, notificationSortMessage);
        return false;
    }

    /* renamed from: a */
    private boolean m109143a(Context context, PushNotification.Builder builder, NotificationSortMessage notificationSortMessage) {
        Notification notification;
        StringBuilder sb2;
        String str;
        int verifyNotifyId = builder.getVerifyNotifyId();
        StatusBarNotification statusBarNotification = this.f102143h;
        if (statusBarNotification == null || verifyNotifyId == -1 || (notification = statusBarNotification.getNotification()) == null) {
            return false;
        }
        if (notificationSortMessage.getAutoDelete() == 1) {
            sb2 = new StringBuilder();
            str = C27110d.a.f102126c;
        } else {
            sb2 = new StringBuilder();
            str = C27110d.a.f102125b;
        }
        sb2.append(str);
        sb2.append(context.getPackageName());
        notificationSortMessage.setGroup(sb2.toString());
        Bundle bundle = notification.extras;
        if (bundle == null) {
            return false;
        }
        String string = bundle.getString(ConfigConstant.NotificationSort.EXTRA_MESSAGE_ID, "");
        m109139a(builder, notificationSortMessage);
        this.f102140e.add(string);
        return true;
    }

    /* renamed from: a */
    private boolean m109144a(PushNotification.Builder builder, int i11, int i12, String str, String str2) {
        Context context = PushService.getInstance().getContext();
        if (builder == null || context == null) {
            return false;
        }
        NotificationManager notificationManagerM109125a = C27111a.m109125a(context);
        NotificationSortMessage notificationSortMessage = new NotificationSortMessage(str, i12, i11, false, System.currentTimeMillis(), str2);
        if (!m109148a(context, notificationManagerM109125a, notificationSortMessage, builder)) {
            return true;
        }
        m109133a(notificationManagerM109125a, context, builder.getVerifyNotifyId());
        if (m109143a(context, builder, notificationSortMessage)) {
            return true;
        }
        return m109141a(notificationManagerM109125a, context, builder, notificationSortMessage);
    }
}
