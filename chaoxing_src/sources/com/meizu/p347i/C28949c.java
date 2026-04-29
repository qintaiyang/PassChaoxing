package com.meizu.p347i;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.NotificationService;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.handler.MzPushMessage;
import com.meizu.cloud.pushsdk.notification.PushNotificationBuilder;
import com.meizu.cloud.pushsdk.notification.model.styleenum.BaseStyleModel;
import com.meizu.cloud.pushsdk.notification.model.styleenum.InnerStyleLayout;
import com.meizu.cloud.pushsdk.util.MinSdkChecker;
import com.meizu.cloud.pushsdk.util.MzSystemUtils;
import com.meizu.p331a.C28870b;
import com.meizu.p332a0.C28871a;
import com.meizu.p332a0.C28872b;
import com.meizu.p332a0.C28873c;
import com.meizu.p332a0.C28874d;
import com.meizu.p334b0.C28877a;
import com.meizu.p334b0.C28878b;
import com.meizu.p334b0.C28879c;
import com.meizu.p345h.AbstractC28942a;
import com.meizu.p351k.C28964a;
import com.meizu.p361p.C29000a;
import com.meizu.p364q0.C29012d;
import com.meizu.p373z.C29056b;
import com.meizu.p373z.C29058d;
import com.meizu.p373z.InterfaceC29057c;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.i.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28949c extends AbstractC28947a<MessageV3> {
    /* renamed from: b */
    private boolean m115797b(Context context, MessageV3 messageV3) {
        if (!PushConstants.PUSH_PACKAGE_NAME.equalsIgnoreCase(context.getPackageName())) {
            return true;
        }
        boolean zM115856a = C28964a.m115844a().m115856a(context, messageV3.getUploadDataPackageName());
        DebugLogger.m115485i("AbstractMessageHandler", "check message effective result: " + zM115856a);
        if (zM115856a) {
            return true;
        }
        C29012d.m116165e(context, context.getPackageName(), messageV3.getDeviceId(), messageV3.getTaskId(), messageV3.getSeqId(), messageV3.getPushTimestamp());
        return false;
    }

    @Override // com.meizu.p345h.InterfaceC28944c
    /* renamed from: a */
    public int mo115748a() {
        return 4;
    }

    @Override // com.meizu.p347i.AbstractC28947a
    /* renamed from: d, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo115767a(MessageV3 messageV3) {
        Intent intent = new Intent(m115777c(), (Class<?>) NotificationService.class);
        intent.setPackage(messageV3.getPackageName());
        intent.addCategory(messageV3.getPackageName());
        intent.setData(Uri.parse("custom://" + System.currentTimeMillis()));
        intent.putExtra("command_type", "reflect_receiver");
        intent.setAction(PushConstants.MZ_PUSH_ON_MESSAGE_ACTION);
        intent.putExtra(PushConstants.EXTRA_APP_PUSH_BRIGHT_NOTIFICATION_MESSAGE, messageV3);
        intent.putExtra("method", PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_BRIGHT_NOTIFICATION_MESSAGE);
        C29000a c29000aM115408b = C28870b.m115401a(m115777c()).m115408b();
        if (c29000aM115408b != null) {
            c29000aM115408b.m116076a(intent, messageV3.getUploadDataPackageName());
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.meizu.p347i.AbstractC28947a
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void mo115779c(MessageV3 messageV3) {
        C29012d.m116168f(m115777c(), messageV3.getUploadDataPackageName(), messageV3.getDeviceId(), messageV3.getTaskId(), messageV3.getSeqId(), messageV3.getPushTimestamp(), messageV3.getDelayedReportMillis());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.meizu.p347i.AbstractC28947a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo115768a(MessageV3 messageV3, InterfaceC29057c interfaceC29057c) {
        if (interfaceC29057c != null) {
            interfaceC29057c.mo116514a(messageV3);
            m115778c(messageV3);
        }
    }

    @Override // com.meizu.p345h.InterfaceC28944c
    /* renamed from: b */
    public boolean mo115750b(Intent intent) {
        DebugLogger.m115485i("AbstractMessageHandler", "start MessageV3Handler match");
        if (!m115769a(0, m115787g(intent))) {
            return false;
        }
        if (PushConstants.MZ_PUSH_ON_MESSAGE_ACTION.equals(intent.getAction()) && PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_NOTIFICATION_SHOW_V3.equals(m115784e(intent))) {
            return true;
        }
        if (TextUtils.isEmpty(m115784e(intent))) {
            String stringExtra = intent.getStringExtra("message");
            if (!TextUtils.isEmpty(stringExtra) && m115775b(stringExtra)) {
                DebugLogger.m115483e("AbstractMessageHandler", "old cloud notification message");
                return true;
            }
        }
        return false;
    }

    @Override // com.meizu.p347i.AbstractC28947a
    /* renamed from: e, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo115774b(MessageV3 messageV3) {
        String uriPackageName = messageV3.getUriPackageName();
        if (!TextUtils.isEmpty(uriPackageName) && !MzSystemUtils.isPackageInstalled(m115777c(), uriPackageName)) {
            DebugLogger.m115485i("AbstractMessageHandler", "canSendMessage isPackageInstalled false");
            return false;
        }
        if (Build.VERSION.SDK_INT < 31 || messageV3.getClickType() != 3) {
            return true;
        }
        DebugLogger.m115485i("AbstractMessageHandler", "canSendMessage android 12 and clickType == 3 return false");
        C29012d.m116167f(m115777c(), messageV3.getUploadDataPackageName(), messageV3.getDeviceId(), messageV3.getTaskId(), messageV3.getSeqId(), messageV3.getPushTimestamp());
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0121  */
    @Override // com.meizu.p347i.AbstractC28947a
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC29057c mo115782e(MessageV3 messageV3) {
        InterfaceC29057c c28874d;
        PushNotificationBuilder pushNotificationBuilder = new PushNotificationBuilder(m115777c());
        pushNotificationBuilder.setClickPackageName(f2(messageV3));
        m115772b().mo115419a(pushNotificationBuilder);
        if (messageV3.getNotificationStyle() == null) {
            c28874d = null;
        } else {
            int baseStyle = messageV3.getNotificationStyle().getBaseStyle();
            if (BaseStyleModel.FLYME.getCode() == baseStyle) {
                int innerStyle = messageV3.getNotificationStyle().getInnerStyle();
                if (InnerStyleLayout.EXPANDABLE_STANDARD.getCode() == innerStyle) {
                    DebugLogger.m115485i("AbstractMessageHandler", "show Standard Notification with Expandable disable");
                    c28874d = new C28879c(m115777c(), pushNotificationBuilder);
                } else if (InnerStyleLayout.EXPANDABLE_TEXT.getCode() == innerStyle) {
                    DebugLogger.m115485i("AbstractMessageHandler", "show Standard Notification with Expandable Text");
                    c28874d = new C28878b(m115777c(), pushNotificationBuilder);
                } else if (InnerStyleLayout.EXPANDABLE_PIC.getCode() == innerStyle) {
                    DebugLogger.m115485i("AbstractMessageHandler", "show Standard Notification with Expandable Picture");
                    c28874d = new C28877a(m115777c(), pushNotificationBuilder);
                } else if (InnerStyleLayout.EXPANDABLE_VIDEO.getCode() == innerStyle) {
                    DebugLogger.m115485i("AbstractMessageHandler", "show Flyme Video notification");
                    c28874d = new C28874d(m115777c(), pushNotificationBuilder);
                }
            } else if (BaseStyleModel.PURE_PICTURE.getCode() == baseStyle) {
                c28874d = new C29056b(m115777c(), pushNotificationBuilder);
                DebugLogger.m115485i("AbstractMessageHandler", "show Pure Picture Notification");
            } else if (BaseStyleModel.ANDROID.getCode() == baseStyle) {
                int innerStyle2 = messageV3.getNotificationStyle().getInnerStyle();
                if (InnerStyleLayout.EXPANDABLE_STANDARD.getCode() == innerStyle2) {
                    DebugLogger.m115485i("AbstractMessageHandler", "show Android  Notification with Expandable disable");
                    c28874d = new C28873c(m115777c(), pushNotificationBuilder);
                } else if (InnerStyleLayout.EXPANDABLE_TEXT.getCode() == innerStyle2) {
                    DebugLogger.m115485i("AbstractMessageHandler", "show Android  Notification with Expandable Text");
                    c28874d = new C28872b(m115777c(), pushNotificationBuilder);
                } else if (InnerStyleLayout.EXPANDABLE_PIC.getCode() == innerStyle2) {
                    DebugLogger.m115485i("AbstractMessageHandler", "show Android  Notification with Expandable Picture");
                    c28874d = new C28871a(m115777c(), pushNotificationBuilder);
                } else if (InnerStyleLayout.EXPANDABLE_VIDEO.getCode() == innerStyle2) {
                    DebugLogger.m115485i("AbstractMessageHandler", "show Flyme Video notification");
                    c28874d = new C28874d(m115777c(), pushNotificationBuilder);
                }
            }
        }
        if (c28874d != null) {
            return c28874d;
        }
        DebugLogger.m115483e("AbstractMessageHandler", "use standard v2 notification");
        return new C29058d(m115777c(), pushNotificationBuilder);
    }

    public C28949c(Context context, AbstractC28942a abstractC28942a) {
        super(context, abstractC28942a);
    }

    /* renamed from: f, reason: avoid collision after fix types in other method */
    private String f2(MessageV3 messageV3) {
        String selfDefineContentString = MzPushMessage.fromMessageV3(messageV3).getSelfDefineContentString();
        if (TextUtils.isEmpty(selfDefineContentString)) {
            return null;
        }
        try {
            return new JSONObject(selfDefineContentString).getString("package_name");
        } catch (JSONException unused) {
            DebugLogger.m115483e("AbstractMessageHandler", "no quick json message");
            return null;
        }
    }

    @Override // com.meizu.p347i.AbstractC28947a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean mo115771a(MessageV3 messageV3, String str) {
        return messageV3 != null && m115770a(messageV3, str) && m115797b(m115777c(), messageV3);
    }

    @Override // com.meizu.p347i.AbstractC28947a
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void mo115781d(MessageV3 messageV3) {
        C29012d.m116164d(m115777c(), messageV3.getUploadDataPackageName(), messageV3.getDeviceId(), messageV3.getTaskId(), messageV3.getSeqId(), messageV3.getPushTimestamp(), messageV3.getDelayedReportMillis());
    }

    @Override // com.meizu.p347i.AbstractC28947a
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public int mo115785f(MessageV3 messageV3) {
        if (messageV3.getBrightRemindSetting() != null && messageV3.getBrightRemindSetting().getIsBrightRemind() && !MzSystemUtils.isInteractive(m115777c())) {
            return 4;
        }
        if (messageV3.getAdvertisementOption() != null && !TextUtils.isEmpty(messageV3.getAdvertisementOption().getAdInstallPackage())) {
            C29012d.m116151a(m115777c(), messageV3.getAdvertisementOption().getAdInstallPackage(), messageV3.getDeviceId(), messageV3.getTaskId(), messageV3.getSeqId(), messageV3.getPushTimestamp());
            return 5;
        }
        if (messageV3.getTimeDisplaySetting() == null || !messageV3.getTimeDisplaySetting().isTimeDisplay()) {
            return 0;
        }
        if (System.currentTimeMillis() > Long.valueOf(messageV3.getTimeDisplaySetting().getEndShowTime()).longValue()) {
            C29012d.m116150a(m115777c(), "schedule notification expire", PushConstants.EXPIRE_NOTIFICATION, messageV3.getTaskId(), messageV3.getDeviceId());
            return 1;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jLongValue = Long.valueOf(messageV3.getTimeDisplaySetting().getStartShowTime()).longValue();
        Context contextM115777c = m115777c();
        String taskId = messageV3.getTaskId();
        String deviceId = messageV3.getDeviceId();
        if (jCurrentTimeMillis > jLongValue) {
            C29012d.m116150a(contextM115777c, "schedule notification on time", 2201, taskId, deviceId);
            return 2;
        }
        C29012d.m116150a(contextM115777c, "schedule notification delay", 2202, taskId, deviceId);
        return 3;
    }

    @Override // com.meizu.p347i.AbstractC28947a
    @SuppressLint({"MissingPermission"})
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public void mo115788g(MessageV3 messageV3) {
        int i11;
        String str;
        AlarmManager alarmManager = (AlarmManager) m115777c().getSystemService(NotificationCompat.CATEGORY_ALARM);
        Intent intent = new Intent(m115777c(), (Class<?>) NotificationService.class);
        intent.setPackage(messageV3.getPackageName());
        intent.addCategory(messageV3.getPackageName());
        intent.setData(Uri.parse("custom://" + System.currentTimeMillis()));
        intent.putExtra("command_type", "reflect_receiver");
        intent.setAction(PushConstants.MZ_PUSH_ON_MESSAGE_ACTION);
        intent.putExtra(PushConstants.EXTRA_APP_PUSH_SCHEDULE_NOTIFICATION_MESSAGE, messageV3);
        intent.putExtra("method", PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_SCHEDULE_NOTIFICATION);
        if (MinSdkChecker.isSupportSetDrawableSmallIcon()) {
            i11 = 67108864;
        } else {
            i11 = 1140850688;
        }
        PendingIntent service = PendingIntent.getService(m115777c(), 0, intent, i11);
        String startShowTime = messageV3.getTimeDisplaySetting().getStartShowTime();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        if (!TextUtils.isEmpty(startShowTime)) {
            str = simpleDateFormat.format(new Date(Long.valueOf(startShowTime).longValue()));
        } else {
            str = null;
        }
        long jLongValue = Long.valueOf(startShowTime).longValue() - System.currentTimeMillis();
        DebugLogger.m115485i("AbstractMessageHandler", "after " + (jLongValue / 1000) + " seconds Notification AlarmManager execute At " + str);
        if (alarmManager != null) {
            DebugLogger.m115485i("AbstractMessageHandler", "setAlarmManager setExact ELAPSED_REALTIME_WAKEUP");
            alarmManager.setExact(2, SystemClock.elapsedRealtime() + jLongValue, service);
        } else if (alarmManager != null) {
            DebugLogger.m115485i("AbstractMessageHandler", "setAlarmManager set ELAPSED_REALTIME_WAKEUP");
            alarmManager.set(2, SystemClock.elapsedRealtime() + jLongValue, service);
        }
    }

    @Override // com.meizu.p347i.AbstractC28947a
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public MessageV3 mo115786f(Intent intent) {
        String str;
        if (PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_NOTIFICATION_SHOW_V3.equals(m115784e(intent))) {
            str = PushConstants.MZ_PUSH_PRIVATE_MESSAGE;
        } else {
            str = "message";
        }
        return MessageV3.parse(m115777c().getPackageName(), m115787g(intent), m115789h(intent), m115780d(intent), m115791j(intent), m115790i(intent), intent.getStringExtra(str), m115792k(intent), m115776c(intent));
    }
}
