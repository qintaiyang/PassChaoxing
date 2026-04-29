package com.hyphenate.notification.core;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.huawei.hms.android.SystemUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.hyphenate.EMCallBack;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMCmdMessageBody;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMPushManager;
import com.hyphenate.cloud.EMCloudOperationCallback;
import com.hyphenate.cloud.EMHttpClient;
import com.hyphenate.notification.EMNotificationBuilder;
import com.hyphenate.notification.EMNotificationMessage;
import com.hyphenate.push.common.C28163a;
import com.hyphenate.util.EMLog;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.pro.C30836f;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.hyphenate.notification.core.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C28159b {

    /* renamed from: A */
    private static final String f105726A = "event_type";

    /* renamed from: B */
    private static final String f105727B = "badge";

    /* renamed from: C */
    private static final String f105728C = "add_num";

    /* renamed from: D */
    private static final String f105729D = "set_num";

    /* renamed from: E */
    private static final String f105730E = "activity";

    /* renamed from: F */
    private static final String f105731F = "need_notification";

    /* renamed from: G */
    private static final String f105732G = "com.hyphenate.notification.intent.RECEIVE_MESSAGE";

    /* renamed from: H */
    private static final String f105733H = "com.hyphenate.notification.cancel.";

    /* renamed from: I */
    private static C28159b f105734I = null;

    /* renamed from: a */
    private static final String f105735a = "em_custom_notification";

    /* renamed from: b */
    private static final String f105736b = "em_notification";

    /* renamed from: c */
    private static final String f105737c = "title";

    /* renamed from: d */
    private static final String f105738d = "content";

    /* renamed from: e */
    private static final String f105739e = "icon_url";

    /* renamed from: f */
    private static final String f105740f = "operation";

    /* renamed from: g */
    private static final String f105741g = "type";

    /* renamed from: h */
    private static final String f105742h = "open_url";

    /* renamed from: i */
    private static final String f105743i = "open_action";

    /* renamed from: j */
    private static final String f105744j = "open_activity";

    /* renamed from: k */
    private static final String f105745k = "channel_id";

    /* renamed from: l */
    private static final String f105746l = "channel_name";

    /* renamed from: m */
    private static final String f105747m = "channel_level";

    /* renamed from: n */
    private static final String f105748n = "id";

    /* renamed from: o */
    private static final String f105749o = "expires_time";

    /* renamed from: p */
    private static final String f105750p = "cancel_time";

    /* renamed from: q */
    private static final String f105751q = "auto_cancel";

    /* renamed from: r */
    private static final String f105752r = "sound";

    /* renamed from: s */
    private static final String f105753s = "vibrate";

    /* renamed from: t */
    private static final String f105754t = "style";

    /* renamed from: u */
    private static final String f105755u = "big_picture";

    /* renamed from: v */
    private static final String f105756v = "big_txt";

    /* renamed from: w */
    private static final String f105757w = "report";

    /* renamed from: x */
    private static final String f105758x = "task_id";

    /* renamed from: y */
    private static final String f105759y = "ext";

    /* renamed from: z */
    private static final String f105760z = "message";

    /* renamed from: J */
    private Context f105761J;

    /* renamed from: K */
    private Handler f105762K;

    /* renamed from: L */
    private BroadcastReceiver f105763L;

    /* renamed from: O */
    private AlarmManager f105766O;

    /* renamed from: P */
    private BroadcastReceiver f105767P;

    /* renamed from: M */
    private int f105764M = 1;

    /* renamed from: N */
    int f105765N = 85;

    /* renamed from: Q */
    private int f105768Q = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.hyphenate.notification.core.b$a */
    public class a implements EMCallBack {
        public a() {
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(int i11, String str) {
            C28159b.this.m113149a("report failed: " + i11 + " : " + str);
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() {
            C28159b.this.m113149a("report success");
        }

        @Override // com.hyphenate.EMCallBack
        public void onProgress(int i11, String str) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.hyphenate.notification.core.b$b */
    public class b implements EMCallBack {

        /* renamed from: a */
        final /* synthetic */ int f105770a;

        /* renamed from: b */
        final /* synthetic */ EMNotificationMessage f105771b;

        /* renamed from: c */
        final /* synthetic */ String f105772c;

        /* renamed from: d */
        final /* synthetic */ String f105773d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.hyphenate.notification.core.b$b$a */
        public class a implements EMCallBack {

            /* renamed from: a */
            final /* synthetic */ File f105775a;

            public a(File file) {
                this.f105775a = file;
            }

            @Override // com.hyphenate.EMCallBack
            public void onError(int i11, String str) {
                b bVar = b.this;
                C28159b c28159b = C28159b.this;
                EMNotificationMessage eMNotificationMessage = bVar.f105771b;
                EMNotificationBuilder.EMNotificationDefaultStyle eMNotificationDefaultStyle = new EMNotificationBuilder.EMNotificationDefaultStyle();
                b bVar2 = b.this;
                c28159b.m113144a(eMNotificationMessage, eMNotificationDefaultStyle, bVar2.f105772c, bVar2.f105773d);
            }

            @Override // com.hyphenate.EMCallBack
            public void onSuccess() {
                Bitmap bitmapDecodeFile = NBSBitmapFactoryInstrumentation.decodeFile(this.f105775a.getPath());
                b bVar = b.this;
                C28159b c28159b = C28159b.this;
                EMNotificationMessage eMNotificationMessage = bVar.f105771b;
                EMNotificationBuilder.EMNotificationBigPicStyle bigPic = new EMNotificationBuilder.EMNotificationBigPicStyle().setBigPic(bitmapDecodeFile);
                b bVar2 = b.this;
                c28159b.m113144a(eMNotificationMessage, bigPic, bVar2.f105772c, bVar2.f105773d);
            }

            @Override // com.hyphenate.EMCallBack
            public void onProgress(int i11, String str) {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.hyphenate.notification.core.b$b$b, reason: collision with other inner class name */
        public class C42212b implements EMCallBack {

            /* renamed from: a */
            final /* synthetic */ File f105777a;

            public C42212b(File file) {
                this.f105777a = file;
            }

            @Override // com.hyphenate.EMCallBack
            public void onError(int i11, String str) {
                b bVar = b.this;
                C28159b.this.m113144a(bVar.f105771b, new EMNotificationBuilder.EMNotificationDefaultStyle(), "", b.this.f105773d);
            }

            @Override // com.hyphenate.EMCallBack
            public void onSuccess() {
                Bitmap bitmapDecodeFile = NBSBitmapFactoryInstrumentation.decodeFile(this.f105777a.getPath());
                b bVar = b.this;
                C28159b.this.m113144a(bVar.f105771b, new EMNotificationBuilder.EMNotificationBigPicStyle().setBigPic(bitmapDecodeFile), "", b.this.f105773d);
            }

            @Override // com.hyphenate.EMCallBack
            public void onProgress(int i11, String str) {
            }
        }

        public b(int i11, EMNotificationMessage eMNotificationMessage, String str, String str2) {
            this.f105770a = i11;
            this.f105771b = eMNotificationMessage;
            this.f105772c = str;
            this.f105773d = str2;
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(int i11, String str) {
            int i12 = this.f105770a;
            if (i12 == 0) {
                C28159b.this.m113144a(this.f105771b, new EMNotificationBuilder.EMNotificationDefaultStyle(), "", this.f105773d);
                return;
            }
            if (i12 == 1) {
                C28159b.this.m113144a(this.f105771b, new EMNotificationBuilder.EMNotificationBigTextStyle().setBigTxt(this.f105771b.getNotificationBigText()), "", this.f105773d);
                return;
            }
            if (i12 == 2) {
                String notificationBigPicPath = this.f105771b.getNotificationBigPicPath();
                if (TextUtils.isEmpty(notificationBigPicPath)) {
                    return;
                }
                File file = new File(C28159b.this.f105761J.getCacheDir(), UUID.randomUUID().toString() + ".png");
                C28159b.this.m113150a(notificationBigPicPath, file.getPath(), new C42212b(file));
            }
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() {
            int i11 = this.f105770a;
            if (i11 == 0) {
                C28159b.this.m113144a(this.f105771b, new EMNotificationBuilder.EMNotificationDefaultStyle(), this.f105772c, this.f105773d);
                return;
            }
            if (i11 == 1) {
                C28159b.this.m113144a(this.f105771b, new EMNotificationBuilder.EMNotificationBigTextStyle().setBigTxt(this.f105771b.getNotificationBigText()), this.f105772c, this.f105773d);
                return;
            }
            if (i11 == 2) {
                String notificationBigPicPath = this.f105771b.getNotificationBigPicPath();
                if (TextUtils.isEmpty(notificationBigPicPath)) {
                    return;
                }
                File file = new File(C28159b.this.f105761J.getCacheDir(), UUID.randomUUID().toString() + ".png");
                C28159b.this.m113150a(notificationBigPicPath, file.getPath(), new a(file));
            }
        }

        @Override // com.hyphenate.EMCallBack
        public void onProgress(int i11, String str) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.hyphenate.notification.core.b$c */
    public class c implements EMCallBack {

        /* renamed from: a */
        final /* synthetic */ File f105779a;

        /* renamed from: b */
        final /* synthetic */ EMNotificationMessage f105780b;

        /* renamed from: c */
        final /* synthetic */ String f105781c;

        public c(File file, EMNotificationMessage eMNotificationMessage, String str) {
            this.f105779a = file;
            this.f105780b = eMNotificationMessage;
            this.f105781c = str;
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(int i11, String str) {
            C28159b.this.m113144a(this.f105780b, new EMNotificationBuilder.EMNotificationDefaultStyle(), "", this.f105781c);
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() {
            C28159b.this.m113144a(this.f105780b, new EMNotificationBuilder.EMNotificationBigPicStyle().setBigPic(NBSBitmapFactoryInstrumentation.decodeFile(this.f105779a.getPath())), "", this.f105781c);
        }

        @Override // com.hyphenate.EMCallBack
        public void onProgress(int i11, String str) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.hyphenate.notification.core.b$d */
    public class d implements EMCloudOperationCallback {

        /* renamed from: a */
        final /* synthetic */ EMCallBack f105783a;

        public d(EMCallBack eMCallBack) {
            this.f105783a = eMCallBack;
        }

        @Override // com.hyphenate.cloud.CloudOperationCallback
        public void onError(String str) {
            EMCallBack eMCallBack = this.f105783a;
            if (eMCallBack != null) {
                eMCallBack.onError(403, str);
            }
        }

        @Override // com.hyphenate.cloud.CloudOperationCallback
        public void onSuccess(String str) {
            EMCallBack eMCallBack = this.f105783a;
            if (eMCallBack != null) {
                eMCallBack.onSuccess();
            }
        }

        @Override // com.hyphenate.cloud.CloudOperationCallback
        public void onProgress(int i11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.hyphenate.notification.core.b$e */
    public class e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ EMNotificationMessage f105785a;

        /* renamed from: b */
        final /* synthetic */ EMNotificationBuilder.EMNotificationDefaultStyle f105786b;

        /* renamed from: c */
        final /* synthetic */ String f105787c;

        /* renamed from: d */
        final /* synthetic */ String f105788d;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public e(EMNotificationMessage eMNotificationMessage, EMNotificationBuilder.EMNotificationDefaultStyle eMNotificationDefaultStyle, String str, String str2) {
            this.f105785a = eMNotificationMessage;
            this.f105786b = eMNotificationDefaultStyle;
            this.f105787c = str;
            this.f105788d = str2;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            C28159b.this.m113152b(this.f105785a, this.f105786b, this.f105787c, this.f105788d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: b */
    public void m113155b(Context context) {
        this.f105761J = context.getApplicationContext();
        this.f105766O = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
    }

    private C28159b() {
        HandlerThread handlerThread = new HandlerThread("notification-thread");
        handlerThread.start();
        this.f105762K = new Handler(handlerThread.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m113152b(EMNotificationMessage eMNotificationMessage, EMNotificationBuilder.EMNotificationDefaultStyle eMNotificationDefaultStyle, String str, String str2) throws Throwable {
        PendingIntent broadcast;
        String packageName = this.f105761J.getPackageName();
        Intent intent = new Intent(f105732G);
        intent.setPackage(packageName);
        intent.addCategory(packageName);
        List<ResolveInfo> listQueryBroadcastReceivers = this.f105761J.getPackageManager().queryBroadcastReceivers(intent, 0);
        if (listQueryBroadcastReceivers.size() > 0) {
            intent.setComponent(new ComponentName(this.f105761J, listQueryBroadcastReceivers.get(0).activityInfo.name));
        } else {
            intent = new Intent(f105732G);
            intent.setPackage(packageName);
            if (this.f105763L == null) {
                this.f105763L = new EMNotificationIntentReceiver();
                IntentFilter intentFilter = new IntentFilter(f105732G);
                if (Build.VERSION.SDK_INT >= 33) {
                    this.f105761J.registerReceiver(this.f105763L, intentFilter, 2);
                } else {
                    this.f105761J.registerReceiver(this.f105763L, intentFilter);
                }
            }
        }
        intent.putExtra("message", eMNotificationMessage);
        intent.putExtra("event_type", 0);
        this.f105761J.sendBroadcast(intent);
        if (eMNotificationMessage.isNeedNotification()) {
            Intent intent2 = new Intent(f105732G);
            intent2.setPackage(packageName);
            intent2.addCategory(packageName);
            if (listQueryBroadcastReceivers.size() > 0) {
                intent2.setComponent(new ComponentName(this.f105761J, listQueryBroadcastReceivers.get(0).activityInfo.name));
            } else {
                intent2 = new Intent(f105732G);
                intent2.setPackage(packageName);
            }
            intent2.putExtra("task_id", str2);
            intent2.putExtra("message", eMNotificationMessage);
            intent2.putExtra("event_type", 1);
            if (Build.VERSION.SDK_INT >= 23) {
                Context context = this.f105761J;
                int i11 = this.f105764M;
                this.f105764M = i11 + 1;
                broadcast = PendingIntent.getBroadcast(context, i11, intent2, 335544320);
            } else {
                Context context2 = this.f105761J;
                int i12 = this.f105764M;
                this.f105764M = i12 + 1;
                broadcast = PendingIntent.getBroadcast(context2, i12, intent2, 268435456);
            }
            int identifier = this.f105761J.getResources().getIdentifier("em_push_small_icon", "drawable", packageName);
            if (identifier <= 0) {
                identifier = this.f105761J.getResources().getIdentifier("em_push_small_icon", "mipmap", packageName);
            }
            if (identifier <= 0) {
                identifier = this.f105761J.getApplicationInfo().icon;
            }
            String notificationTitle = eMNotificationMessage.getNotificationTitle();
            String notificationContent = eMNotificationMessage.getNotificationContent();
            String notificationChannelId = eMNotificationMessage.getNotificationChannelId();
            String notificationChannelName = eMNotificationMessage.getNotificationChannelName();
            int notificationChannelLevel = eMNotificationMessage.getNotificationChannelLevel();
            boolean zIsNotificationAutoClear = eMNotificationMessage.isNotificationAutoClear();
            boolean zIsNotificationSound = eMNotificationMessage.isNotificationSound();
            boolean zIsNotificationVibrate = eMNotificationMessage.isNotificationVibrate();
            int notificationNotifyId = eMNotificationMessage.getNotificationNotifyId();
            int badgeAdd = eMNotificationMessage.getBadgeAdd();
            int badgeSet = eMNotificationMessage.getBadgeSet();
            String badgeClass = eMNotificationMessage.getBadgeClass();
            NotificationManager notificationManager = (NotificationManager) this.f105761J.getSystemService("notification");
            EMNotificationBuilder eMNotificationBuilder = new EMNotificationBuilder(this.f105761J);
            eMNotificationBuilder.setSmallIcon(identifier).setAutoCancel(zIsNotificationAutoClear).setSound(zIsNotificationSound).setVibrate(zIsNotificationVibrate).setTitle(notificationTitle).setContent(notificationContent).setChannelId(notificationChannelId).setChannelName(notificationChannelName).setLevel(notificationChannelLevel).setStyle(eMNotificationDefaultStyle).setPendingIntent(broadcast);
            if (!str.isEmpty()) {
                eMNotificationBuilder.setIcon(NBSBitmapFactoryInstrumentation.decodeFile(str));
            }
            if (badgeAdd > 0) {
                eMNotificationBuilder.setBadgeNum(badgeAdd);
            }
            Notification notificationBuild = eMNotificationBuilder.build();
            if (notificationBuild == null) {
                return;
            }
            String strM113196a = C28163a.m113196a();
            if (badgeAdd > 0 && strM113196a.contains("XIAOMI")) {
                try {
                    Object obj = notificationBuild.getClass().getDeclaredField("extraNotification").get(notificationBuild);
                    obj.getClass().getDeclaredMethod("setMessageCount", Integer.TYPE).invoke(obj, Integer.valueOf(badgeAdd));
                } catch (Exception e11) {
                    m113149a("Failed to set badge for Xiaomi:" + e11.getMessage());
                }
            }
            if (badgeSet > 0 && (strM113196a.contains("HUAWEI") || strM113196a.contains(SystemUtils.PRODUCT_HONOR))) {
                try {
                    Bundle bundle = new Bundle();
                    bundle.putString("package", packageName);
                    bundle.putString("class", badgeClass);
                    bundle.putInt("badgenumber", badgeSet);
                    this.f105761J.getContentResolver().call(Uri.parse("content://com.huawei.android.launcher.settings/badge/"), "change_badge", (String) null, bundle);
                } catch (Exception e12) {
                    m113149a("Failed to set badge for Huawei:" + e12.getMessage());
                }
            }
            if (notificationNotifyId > 0) {
                this.f105765N = notificationNotifyId;
            } else {
                this.f105765N++;
            }
            long notificationCancelTime = eMNotificationMessage.getNotificationCancelTime();
            if (notificationCancelTime > 0) {
                m113143a(this.f105765N, notificationCancelTime);
            }
            notificationManager.notify(String.valueOf(this.f105765N), this.f105765N, notificationBuild);
        }
    }

    /* renamed from: a */
    public static C28159b m113142a() {
        if (f105734I == null) {
            f105734I = new C28159b();
        }
        return f105734I;
    }

    /* renamed from: a */
    public void m113154a(EMMessage eMMessage) {
        if (eMMessage.getType() == EMMessage.Type.CMD && f105735a.equalsIgnoreCase(((EMCmdMessageBody) eMMessage.getBody()).action())) {
            try {
                Map<String, Object> mapExt = eMMessage.ext();
                String strOptString = mapExt.containsKey("report") ? new JSONObject(mapExt.get("report").toString()).optString("task_id") : "";
                if (!mapExt.containsKey(f105736b)) {
                    m113149a("em_notification is not found");
                    return;
                }
                JSONObject jSONObjectAttribute = eMMessage.getJSONObjectAttribute(f105736b);
                EMNotificationMessage eMNotificationMessage = new EMNotificationMessage();
                eMNotificationMessage.setNotificationTitle(jSONObjectAttribute.optString("title"));
                eMNotificationMessage.setNotificationContent(jSONObjectAttribute.optString("content"));
                eMNotificationMessage.setNotificationStyle(jSONObjectAttribute.optInt(f105754t));
                eMNotificationMessage.setNotificationIconUrl(jSONObjectAttribute.optString(f105739e));
                eMNotificationMessage.setNotificationBigPicPath(jSONObjectAttribute.optString(f105755u));
                eMNotificationMessage.setNotificationBigText(jSONObjectAttribute.optString(f105756v));
                eMNotificationMessage.setNotificationChannelName(jSONObjectAttribute.optString(f105746l));
                eMNotificationMessage.setNotificationChannelId(jSONObjectAttribute.optString(f105745k));
                eMNotificationMessage.setNotificationChannelLevel(jSONObjectAttribute.optInt(f105747m, 3));
                eMNotificationMessage.setNotificationNotifyId(jSONObjectAttribute.optInt("id"));
                eMNotificationMessage.setNotificationAutoClear(jSONObjectAttribute.optInt(f105751q, 1) == 1);
                eMNotificationMessage.setNotificationSound(jSONObjectAttribute.optInt("sound") == 1);
                eMNotificationMessage.setNotificationVibrate(jSONObjectAttribute.optInt(f105753s) == 1);
                eMNotificationMessage.setNotificationExpiresTime(jSONObjectAttribute.optLong("expires_time"));
                eMNotificationMessage.setNotificationCancelTime(jSONObjectAttribute.optLong(f105750p));
                JSONObject jSONObjectOptJSONObject = jSONObjectAttribute.optJSONObject("operation");
                if (jSONObjectOptJSONObject != null) {
                    eMNotificationMessage.setOpenType(jSONObjectOptJSONObject.optInt("type"));
                    eMNotificationMessage.setOpenUrl(jSONObjectOptJSONObject.optString(f105742h));
                    eMNotificationMessage.setOpenAction(jSONObjectOptJSONObject.optString(f105743i));
                    eMNotificationMessage.setOpenActivity(jSONObjectOptJSONObject.optString(f105744j));
                }
                eMNotificationMessage.setExtras(jSONObjectAttribute.optString("ext"));
                JSONObject jSONObjectOptJSONObject2 = jSONObjectAttribute.optJSONObject(f105727B);
                if (jSONObjectOptJSONObject2 != null) {
                    eMNotificationMessage.setBadgeAdd(jSONObjectOptJSONObject2.optInt(f105728C));
                    eMNotificationMessage.setBadgeSet(jSONObjectOptJSONObject2.optInt(f105729D));
                    eMNotificationMessage.setBadgeClass(jSONObjectOptJSONObject2.optString("activity"));
                }
                eMNotificationMessage.setNeedNotification(jSONObjectAttribute.optBoolean(f105731F, true));
                if (eMNotificationMessage.isNeedNotification()) {
                    m113145a(eMNotificationMessage, strOptString);
                } else {
                    m113144a(eMNotificationMessage, new EMNotificationBuilder.EMNotificationDefaultStyle(), "", strOptString);
                }
                JSONObject jSONObject = new JSONObject();
                if (!strOptString.isEmpty()) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("task_id", strOptString);
                    jSONObject.put("report", jSONObject2);
                }
                jSONObject.put(C30836f.f118320M, "EASEMOB");
                EMClient.getInstance().pushManager().reportPushAction(jSONObject, EMPushManager.EMPushAction.ARRIVE, new a());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    private void m113145a(EMNotificationMessage eMNotificationMessage, String str) {
        long notificationExpiresTime = eMNotificationMessage.getNotificationExpiresTime();
        if (notificationExpiresTime > 0 && System.currentTimeMillis() - notificationExpiresTime > 0) {
            m113149a("out of range time: task_id:" + str);
            return;
        }
        int notificationStyle = eMNotificationMessage.getNotificationStyle();
        String notificationIconUrl = eMNotificationMessage.getNotificationIconUrl();
        if (!TextUtils.isEmpty(notificationIconUrl)) {
            String path = new File(this.f105761J.getCacheDir(), UUID.randomUUID().toString() + ".png").getPath();
            m113150a(notificationIconUrl, path, new b(notificationStyle, eMNotificationMessage, path, str));
            return;
        }
        if (notificationStyle == 0) {
            m113144a(eMNotificationMessage, new EMNotificationBuilder.EMNotificationDefaultStyle(), "", str);
            return;
        }
        if (notificationStyle == 1) {
            m113144a(eMNotificationMessage, new EMNotificationBuilder.EMNotificationBigTextStyle().setBigTxt(eMNotificationMessage.getNotificationBigText()), "", str);
            return;
        }
        if (notificationStyle == 2) {
            String notificationBigPicPath = eMNotificationMessage.getNotificationBigPicPath();
            if (TextUtils.isEmpty(notificationBigPicPath)) {
                return;
            }
            File file = new File(this.f105761J.getCacheDir(), UUID.randomUUID().toString() + ".png");
            m113150a(notificationBigPicPath, file.getPath(), new c(file, eMNotificationMessage, str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m113150a(String str, String str2, EMCallBack eMCallBack) {
        EMHttpClient.getInstance().downloadFile(str, str2, new HashMap(), new d(eMCallBack));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m113144a(EMNotificationMessage eMNotificationMessage, EMNotificationBuilder.EMNotificationDefaultStyle eMNotificationDefaultStyle, String str, String str2) {
        this.f105762K.post(new e(eMNotificationMessage, eMNotificationDefaultStyle, str, str2));
    }

    /* renamed from: a */
    private boolean m113151a(Context context) {
        return NotificationManagerCompat.from(context).areNotificationsEnabled();
    }

    /* renamed from: a */
    private void m113143a(int i11, long j11) {
        PendingIntent broadcast;
        Intent intent = new Intent(f105733H + EMClient.getInstance().getChatConfigPrivate().m112970b());
        intent.setPackage(this.f105761J.getPackageName());
        intent.putExtra(RemoteMessageConst.Notification.NOTIFY_ID, i11);
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 23) {
            Context context = this.f105761J;
            int i13 = this.f105768Q;
            this.f105768Q = i13 + 1;
            broadcast = PendingIntent.getBroadcast(context, i13, intent, 335544320);
        } else {
            Context context2 = this.f105761J;
            int i14 = this.f105768Q;
            this.f105768Q = i14 + 1;
            broadcast = PendingIntent.getBroadcast(context2, i14, intent, 268435456);
        }
        if (this.f105767P == null) {
            this.f105767P = new C28158a();
            IntentFilter intentFilter = new IntentFilter(f105733H + EMClient.getInstance().getChatConfigPrivate().m112970b());
            try {
                if (i12 >= 33) {
                    this.f105761J.registerReceiver(this.f105767P, intentFilter, 2);
                } else {
                    this.f105761J.registerReceiver(this.f105767P, intentFilter);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                m113149a(e11.getMessage());
            }
        }
        int i15 = Build.VERSION.SDK_INT;
        if (i15 >= 31) {
            if (this.f105766O.canScheduleExactAlarms()) {
                this.f105766O.setExactAndAllowWhileIdle(0, j11, broadcast);
                return;
            } else {
                this.f105766O.setAndAllowWhileIdle(0, j11, broadcast);
                return;
            }
        }
        if (i15 >= 23) {
            this.f105766O.setExactAndAllowWhileIdle(0, j11, broadcast);
        } else {
            this.f105766O.setExact(0, j11, broadcast);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m113149a(String str) {
        EMLog.m113210d(f105736b, str);
    }
}
