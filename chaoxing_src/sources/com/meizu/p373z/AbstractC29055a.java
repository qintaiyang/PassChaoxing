package com.meizu.p373z;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import com.chaoxing.android.media.audioplayer.p210ui.C6402c;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.notification.PushNotificationBuilder;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSettingEx;
import com.meizu.cloud.pushsdk.util.MinSdkChecker;
import com.meizu.cloud.pushsdk.util.MzSystemUtils;
import com.meizu.p331a.C28870b;
import com.meizu.p336c0.C28883a;
import com.meizu.p338d0.C28916b;
import com.meizu.p338d0.C28917c;
import com.meizu.p345h.C28945d;
import com.meizu.p349j.C28956a;
import com.meizu.p363q.C29008a;
import com.meizu.p364q0.C29010b;
import com.meizu.p365r.C29015c;
import java.util.Objects;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.z.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC29055a implements InterfaceC29057c {

    /* renamed from: a */
    protected final Context f109398a;

    /* renamed from: b */
    protected final PushNotificationBuilder f109399b;

    /* renamed from: c */
    private final NotificationManager f109400c;

    /* renamed from: d */
    private final Handler f109401d;

    /* renamed from: a */
    private Notification m116497a(MessageV3 messageV3, PendingIntent pendingIntent, PendingIntent pendingIntent2, PendingIntent pendingIntent3) throws IllegalAccessException, PackageManager.NameNotFoundException, IllegalArgumentException {
        Notification.Builder builder = new Notification.Builder(this.f109398a);
        m116501a(builder, messageV3, pendingIntent, pendingIntent2);
        m116500a(builder, messageV3);
        mo115425b(builder, messageV3);
        mo115424c(builder, messageV3);
        m116508d(builder, messageV3);
        Notification notificationBuild = MinSdkChecker.isSupportNotificationBuild() ? builder.build() : builder.getNotification();
        m116505b(notificationBuild, messageV3);
        mo115426a(notificationBuild, messageV3);
        mo115446a(notificationBuild, messageV3, pendingIntent3);
        return notificationBuild;
    }

    @TargetApi(23)
    /* renamed from: b */
    private Icon m116502b(String str) {
        try {
            int identifier = this.f109398a.getPackageManager().getResourcesForApplication(str).getIdentifier(PushConstants.MZ_PUSH_NOTIFICATION_SMALL_ICON, "drawable", str);
            if (identifier == 0) {
                return null;
            }
            DebugLogger.m115485i("AbstractPushNotification", "get " + str + " smallIcon success resId " + identifier);
            return Icon.createWithResource(str, identifier);
        } catch (Exception e11) {
            DebugLogger.m115483e("AbstractPushNotification", "cannot load smallIcon form package " + str + " Error message " + e11.getMessage());
            return null;
        }
    }

    /* renamed from: d */
    private PendingIntent m116507d(MessageV3 messageV3) {
        return m116498a(messageV3, m116506c(messageV3) ? messageV3.getPackageName() : messageV3.getUploadDataPackageName());
    }

    /* renamed from: c */
    public void mo115424c(Notification.Builder builder, MessageV3 messageV3) {
    }

    /* renamed from: a */
    private PendingIntent m116498a(MessageV3 messageV3, String str) {
        Intent intent = new Intent();
        intent.setData(Uri.parse("custom://" + System.currentTimeMillis()));
        if (MinSdkChecker.isSupportTransmitMessageValue(this.f109398a, str)) {
            intent.putExtra(PushConstants.MZ_MESSAGE_VALUE, C28945d.m115752a(messageV3));
        } else {
            intent.putExtra(PushConstants.MZ_PUSH_PRIVATE_MESSAGE, messageV3);
        }
        intent.putExtra("method", PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_PRIVATE);
        intent.putExtra("package_name", str);
        String strFindReceiver = MzSystemUtils.findReceiver(this.f109398a, PushConstants.MZ_PUSH_ON_MESSAGE_ACTION, str);
        Objects.requireNonNull(strFindReceiver);
        intent.setClassName(str, strFindReceiver);
        intent.setAction(PushConstants.MZ_PUSH_ON_MESSAGE_ACTION);
        intent.setFlags(32);
        return PendingIntent.getBroadcast(this.f109398a, 0, intent, 1140850688);
    }

    /* renamed from: b */
    private String m116503b(Context context, String str) throws PackageManager.NameNotFoundException {
        CharSequence applicationLabel;
        try {
            PackageManager packageManager = context.getPackageManager();
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
            if (applicationInfo == null || (applicationLabel = packageManager.getApplicationLabel(applicationInfo)) == null) {
                return null;
            }
            return (String) applicationLabel;
        } catch (PackageManager.NameNotFoundException unused) {
            DebugLogger.m115483e("AbstractPushNotification", "can not find " + str + " application info");
            return null;
        }
    }

    /* renamed from: c */
    private boolean m116506c(MessageV3 messageV3) {
        if (messageV3.getAdvertisementOption() == null || TextUtils.isEmpty(messageV3.getAdvertisementOption().getAdPackage())) {
            return messageV3.getWhiteList() && !MzSystemUtils.isExistReceiver(this.f109398a, messageV3.getUploadDataPackageName(), PushConstants.MZ_PUSH_ON_MESSAGE_ACTION);
        }
        return true;
    }

    /* renamed from: d */
    private void m116508d(Notification.Builder builder, MessageV3 messageV3) {
        String str;
        String str2;
        int i11;
        if (MinSdkChecker.isSupportNotificationChannel()) {
            AdvanceSetting advanceSetting = messageV3.getAdvanceSetting();
            AdvanceSettingEx advanceSettingEx = messageV3.getAdvanceSettingEx();
            int priorityDisplay = advanceSettingEx != null ? advanceSettingEx.getPriorityDisplay() : 0;
            if (Build.VERSION.SDK_INT >= 29 && advanceSetting.isHeadUpNotification() && advanceSettingEx.getPriorityDisplay() < 1) {
                priorityDisplay = 1;
            }
            if (priorityDisplay != -2) {
                i11 = 2;
                if (priorityDisplay == -1) {
                    str = "mz_push_notification_channel_low";
                    str2 = "MEIZUPUSHLOW";
                } else if (priorityDisplay == 1) {
                    str = "mz_push_notification_channel_high";
                    str2 = "MEIZUPUSHHIGH";
                    i11 = 4;
                } else if (priorityDisplay != 2) {
                    str = "mz_push_notification_channel";
                    str2 = "MEIZUPUSH";
                    i11 = 3;
                } else {
                    str = "mz_push_notification_channel_max";
                    str2 = "MEIZUPUSHMAX";
                    i11 = 5;
                }
            } else {
                str = "mz_push_notification_channel_min";
                str2 = "MEIZUPUSHMIN";
                i11 = 1;
            }
            Uri uriM115582b = advanceSettingEx.getSoundTitle() != null ? C28916b.m115582b(this.f109398a, advanceSettingEx.getSoundTitle()) : null;
            if (!advanceSetting.getNotifyType().isSound() && advanceSettingEx.getSoundTitle() == null) {
                str = str + "_mute";
                str2 = str2 + "_MUTE";
            } else if (uriM115582b != null) {
                String str3 = str + "_" + advanceSettingEx.getSoundTitle().toLowerCase();
                str2 = str2 + "_" + advanceSettingEx.getSoundTitle().toUpperCase();
                str = str3;
            }
            DebugLogger.m115483e("AbstractPushNotification", "notification channel builder, channelId: " + str + ", channelName: " + str2 + ", importance:" + i11 + ", sound: " + uriM115582b);
            NotificationChannel notificationChannelM23248a = C6402c.m23248a(str, str2, i11);
            notificationChannelM23248a.enableLights(true);
            notificationChannelM23248a.setLightColor(-16711936);
            notificationChannelM23248a.setShowBadge(true);
            notificationChannelM23248a.enableVibration(true);
            if (!advanceSetting.getNotifyType().isSound() && advanceSettingEx.getSoundTitle() == null) {
                notificationChannelM23248a.setSound(null, Notification.AUDIO_ATTRIBUTES_DEFAULT);
            } else if (uriM115582b != null) {
                notificationChannelM23248a.setSound(uriM115582b, Notification.AUDIO_ATTRIBUTES_DEFAULT);
            }
            this.f109400c.createNotificationChannel(notificationChannelM23248a);
            builder.setChannelId(str);
        }
    }

    /* renamed from: e */
    private PendingIntent m116509e(MessageV3 messageV3) {
        Intent intent = new Intent();
        intent.setData(Uri.parse("custom://" + System.currentTimeMillis()));
        intent.putExtra(PushConstants.MZ_PUSH_PRIVATE_MESSAGE, messageV3);
        intent.putExtra("method", PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_NOTIFICATION_CLOSE);
        intent.setClassName(messageV3.getPackageName(), MzSystemUtils.findReceiver(this.f109398a, PushConstants.MZ_PUSH_ON_MESSAGE_ACTION, messageV3.getPackageName()));
        intent.setAction(PushConstants.MZ_PUSH_ON_MESSAGE_ACTION);
        return PendingIntent.getBroadcast(this.f109398a, 0, intent, 1140850688);
    }

    /* renamed from: f */
    private PendingIntent m116510f(MessageV3 messageV3) {
        Intent intent = new Intent();
        intent.setData(Uri.parse("custom://" + System.currentTimeMillis()));
        intent.putExtra(PushConstants.MZ_PUSH_PRIVATE_MESSAGE, messageV3);
        intent.putExtra("method", PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_NOTIFICATION_DELETE);
        intent.setClassName(messageV3.getPackageName(), MzSystemUtils.findReceiver(this.f109398a, PushConstants.MZ_PUSH_ON_MESSAGE_ACTION, messageV3.getPackageName()));
        intent.setAction(PushConstants.MZ_PUSH_ON_MESSAGE_ACTION);
        return PendingIntent.getBroadcast(this.f109398a, 0, intent, 1140850688);
    }

    /* renamed from: g */
    private PendingIntent m116511g(MessageV3 messageV3) {
        Intent intent = new Intent();
        intent.setData(Uri.parse("custom://" + System.currentTimeMillis()));
        intent.putExtra(PushConstants.MZ_PUSH_NOTIFICATION_STATE_MESSAGE, messageV3.getNotificationMessage());
        intent.putExtra(PushConstants.NOTIFICATION_EXTRA_TASK_ID, messageV3.getTaskId());
        intent.putExtra(PushConstants.NOTIFICATION_EXTRA_SEQ_ID, messageV3.getSeqId());
        intent.putExtra(PushConstants.NOTIFICATION_EXTRA_DEVICE_ID, messageV3.getDeviceId());
        intent.putExtra(PushConstants.NOTIFICATION_EXTRA_PUSH_TIMESTAMP, messageV3.getPushTimestamp());
        intent.putExtra(PushConstants.NOTIFICATION_EXTRA_SHOW_PACKAGE_NAME, messageV3.getUploadDataPackageName());
        intent.putExtra(PushConstants.MZ_PUSH_WHITE_LIST, messageV3.getWhiteList());
        intent.putExtra(PushConstants.MZ_PUSH_DELAYED_REPORT_MILLIS, messageV3.getDelayedReportMillis());
        intent.putExtra("method", "notification_state");
        intent.setClassName(messageV3.getPackageName(), MzSystemUtils.findReceiver(this.f109398a, PushConstants.MZ_PUSH_ON_MESSAGE_ACTION, messageV3.getPackageName()));
        intent.setAction(PushConstants.MZ_PUSH_ON_MESSAGE_ACTION);
        return PendingIntent.getBroadcast(this.f109398a, 0, intent, 1107296256);
    }

    /* renamed from: h */
    public String m116516h(MessageV3 messageV3) {
        try {
        } catch (Exception e11) {
            DebugLogger.m115483e("AbstractPushNotification", "parse flyme notification setting error " + e11.getMessage());
        }
        String string = !TextUtils.isEmpty(messageV3.getNotificationMessage()) ? new JSONObject(messageV3.getNotificationMessage()).getJSONObject("data").getJSONObject(PushConstants.EXTRA).getString("fns") : null;
        DebugLogger.m115485i("AbstractPushNotification", "current FlymeGreen notification setting is " + string);
        return string;
    }

    public AbstractC29055a(Context context, PushNotificationBuilder pushNotificationBuilder) {
        this.f109399b = pushNotificationBuilder;
        this.f109398a = context;
        this.f109401d = new Handler(context.getMainLooper());
        this.f109400c = (NotificationManager) context.getSystemService("notification");
    }

    /* renamed from: b */
    private String m116504b(MessageV3 messageV3) {
        if (messageV3 == null || messageV3.getAdvertisementOption() == null || TextUtils.isEmpty(messageV3.getAdvertisementOption().getAdPackage())) {
            return null;
        }
        String uploadDataPackageName = messageV3.getUploadDataPackageName();
        String adPackage = messageV3.getAdvertisementOption().getAdPackage();
        DebugLogger.m115483e("AbstractPushNotification", "again show old ad and replace package, uploadDataPackageName:" + uploadDataPackageName + ", adPackageName:" + adPackage);
        C28956a c28956aM115406a = C28870b.m115401a(this.f109398a).m115406a();
        if (c28956aM115406a != null) {
            c28956aM115406a.m115815a();
        }
        messageV3.setUploadDataPackageName(adPackage);
        return uploadDataPackageName;
    }

    /* renamed from: a */
    public Bitmap m116512a(Context context, String str) throws PackageManager.NameNotFoundException {
        BitmapDrawable bitmapDrawable;
        try {
            Drawable applicationIcon = context.getPackageManager().getApplicationIcon(str);
            Bitmap bitmap = null;
            if (Build.VERSION.SDK_INT < 26 || (applicationIcon instanceof BitmapDrawable)) {
                bitmapDrawable = (BitmapDrawable) applicationIcon;
            } else if (C29060f.m116518a(applicationIcon)) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(applicationIcon.getIntrinsicWidth(), applicationIcon.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                applicationIcon.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                applicationIcon.draw(canvas);
                bitmapDrawable = null;
                bitmap = bitmapCreateBitmap;
            } else {
                bitmapDrawable = null;
            }
            return bitmap == null ? bitmapDrawable.getBitmap() : bitmap;
        } catch (Exception e11) {
            DebugLogger.m115485i("AbstractPushNotification", "get app icon error " + e11.getMessage());
            return ((BitmapDrawable) context.getApplicationInfo().loadIcon(context.getPackageManager())).getBitmap();
        }
    }

    /* renamed from: a */
    public Bitmap m116513a(String str) {
        C29015c c29015cM116177a = C29008a.m116101a(str).m116224a().m116177a();
        if (!c29015cM116177a.m116264c() || c29015cM116177a.m116263b() == null) {
            DebugLogger.m115485i("AbstractPushNotification", "ANRequest On other Thread down load largeIcon " + str + "image fail");
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ANRequest On other Thread down load largeIcon ");
        sb2.append(str);
        sb2.append("image ");
        sb2.append(c29015cM116177a.m116263b() != null ? "success" : "fail");
        DebugLogger.m115485i("AbstractPushNotification", sb2.toString());
        return (Bitmap) c29015cM116177a.m116263b();
    }

    /* renamed from: b */
    public void mo115425b(Notification.Builder builder, MessageV3 messageV3) {
    }

    /* renamed from: a */
    private void m116499a(int i11, String str, MessageV3 messageV3) {
        if (messageV3 == null || messageV3.getAdvertisementOption() == null || TextUtils.isEmpty(messageV3.getAdvertisementOption().getAdPackage())) {
            return;
        }
        DebugLogger.m115483e("AbstractPushNotification", "save ad and recovery package, uploadDataPackageName:" + str);
        C28956a c28956aM115406a = C28870b.m115401a(this.f109398a).m115406a();
        if (c28956aM115406a != null) {
            int priorityValidTime = messageV3.getAdvertisementOption().getPriorityValidTime();
            c28956aM115406a.m115818a(messageV3);
            c28956aM115406a.m115817a(i11, m116497a(messageV3, m116507d(messageV3), m116510f(messageV3), m116509e(messageV3)), priorityValidTime);
        }
        messageV3.setUploadDataPackageName(str);
    }

    @SuppressLint({"NewApi"})
    /* renamed from: b */
    private void m116505b(Notification notification, MessageV3 messageV3) throws IllegalAccessException, PackageManager.NameNotFoundException, IllegalArgumentException {
        C28916b.m115577a(notification, true);
        C28916b.m115576a(notification, m116511g(messageV3));
        notification.extras.putString(PushConstants.EXTRA_ORIGINAL_NOTIFICATION_PACKAGE_NAME, messageV3.getUploadDataPackageName());
        notification.extras.putString(PushConstants.EXTRA_FLYME_GREEN_NOTIFICATION_SETTING, m116516h(messageV3));
        notification.extras.putString(PushConstants.NOTIFICATION_EXTRA_TASK_ID, messageV3.getTaskId());
        notification.extras.putString(PushConstants.NOTIFICATION_EXTRA_SEQ_ID, messageV3.getSeqId());
        notification.extras.putString(PushConstants.NOTIFICATION_EXTRA_DEVICE_ID, messageV3.getDeviceId());
        notification.extras.putString(PushConstants.NOTIFICATION_EXTRA_PUSH_TIMESTAMP, messageV3.getPushTimestamp());
        if (!TextUtils.isEmpty(this.f109399b.getAppLabel())) {
            DebugLogger.m115483e("AbstractPushNotification", "set app label " + this.f109399b.getAppLabel());
            notification.extras.putString(PushConstants.EXTRA_SUBSTITUTE_APP_NAME, this.f109399b.getAppLabel());
            return;
        }
        String strM116503b = m116503b(this.f109398a, messageV3.getUploadDataPackageName());
        DebugLogger.m115483e("AbstractPushNotification", "current package " + messageV3.getUploadDataPackageName() + " label is " + strM116503b);
        if (TextUtils.isEmpty(strM116503b)) {
            return;
        }
        notification.extras.putString(PushConstants.EXTRA_SUBSTITUTE_APP_NAME, strM116503b);
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: a */
    private void m116500a(Notification.Builder builder, MessageV3 messageV3) {
        boolean zIsSound;
        AdvanceSetting advanceSetting = messageV3.getAdvanceSetting();
        AdvanceSettingEx advanceSettingEx = messageV3.getAdvanceSettingEx();
        if (advanceSetting == null) {
            return;
        }
        if (advanceSettingEx == null || TextUtils.isEmpty(advanceSettingEx.getSoundTitle())) {
            zIsSound = advanceSetting.getNotifyType().isSound();
        } else {
            Uri uriM115582b = C28916b.m115582b(this.f109398a, advanceSettingEx.getSoundTitle());
            if (uriM115582b != null) {
                DebugLogger.m115483e("AbstractPushNotification", "advance setting builder, sound:" + uriM115582b);
                builder.setSound(uriM115582b);
                zIsSound = false;
            } else {
                zIsSound = true;
            }
        }
        if (advanceSetting.getNotifyType() != null) {
            boolean zIsVibrate = advanceSetting.getNotifyType().isVibrate();
            boolean zIsLights = advanceSetting.getNotifyType().isLights();
            if (zIsVibrate || zIsLights || zIsSound) {
                int i11 = zIsVibrate ? 2 : 0;
                if (zIsLights) {
                    i11 |= 4;
                }
                if (zIsSound) {
                    i11 |= 1;
                }
                DebugLogger.m115483e("AbstractPushNotification", "advance setting builder, defaults:" + i11);
                builder.setDefaults(i11);
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("advance setting builder, ongoing:");
        sb2.append(!advanceSetting.isClearNotification());
        DebugLogger.m115483e("AbstractPushNotification", sb2.toString());
        builder.setOngoing(!advanceSetting.isClearNotification());
        if (advanceSettingEx == null || !MinSdkChecker.isSupportNotificationBuild()) {
            return;
        }
        DebugLogger.m115483e("AbstractPushNotification", "advance setting builder, priority:" + advanceSettingEx.getPriorityDisplay());
        builder.setPriority(advanceSettingEx.getPriorityDisplay());
    }

    /* renamed from: a */
    private void m116501a(Notification.Builder builder, MessageV3 messageV3, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
        int statusBarIcon;
        builder.setContentTitle(messageV3.getTitle());
        builder.setContentText(messageV3.getContent());
        builder.setTicker(messageV3.getTitle());
        builder.setAutoCancel(true);
        if (MinSdkChecker.isSupportSendNotification()) {
            builder.setVisibility(1);
        }
        if (!MinSdkChecker.isSupportSetDrawableSmallIcon()) {
            PushNotificationBuilder pushNotificationBuilder = this.f109399b;
            if (pushNotificationBuilder != null && pushNotificationBuilder.getStatusBarIcon() != 0) {
                statusBarIcon = this.f109399b.getStatusBarIcon();
            }
            builder.setSmallIcon(statusBarIcon);
            builder.setContentIntent(pendingIntent);
            builder.setDeleteIntent(pendingIntent2);
        }
        Icon iconM116502b = m116502b(messageV3.getUploadDataPackageName());
        if (iconM116502b != null) {
            builder.setSmallIcon(iconM116502b);
            builder.setContentIntent(pendingIntent);
            builder.setDeleteIntent(pendingIntent2);
        } else {
            DebugLogger.m115483e("AbstractPushNotification", "cannot get " + messageV3.getUploadDataPackageName() + " smallIcon");
        }
        statusBarIcon = C28917c.m115598m(this.f109398a);
        builder.setSmallIcon(statusBarIcon);
        builder.setContentIntent(pendingIntent);
        builder.setDeleteIntent(pendingIntent2);
    }

    /* renamed from: a */
    public void mo115426a(Notification notification, MessageV3 messageV3) {
    }

    /* renamed from: a */
    public void mo115446a(Notification notification, MessageV3 messageV3, PendingIntent pendingIntent) {
    }

    @Override // com.meizu.p373z.InterfaceC29057c
    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public void mo116514a(MessageV3 messageV3) throws IllegalAccessException, PackageManager.NameNotFoundException, IllegalArgumentException {
        String strM116504b = (messageV3.getAdvertisementOption() == null || TextUtils.isEmpty(messageV3.getAdvertisementOption().getAdPackage())) ? null : m116504b(messageV3);
        Notification notificationM116497a = m116497a(messageV3, m116507d(messageV3), m116510f(messageV3), m116509e(messageV3));
        int iAbs = Math.abs((int) System.currentTimeMillis());
        C28883a c28883aM115474b = C28883a.m115474b(messageV3);
        if (c28883aM115474b != null && c28883aM115474b.m115476a() != 0) {
            iAbs = c28883aM115474b.m115476a();
            DebugLogger.m115483e("AbstractPushNotification", "server notify id " + iAbs);
            if (!TextUtils.isEmpty(c28883aM115474b.m115478b())) {
                int iM116123c = C29010b.m116123c(this.f109398a, messageV3.getUploadDataPackageName(), c28883aM115474b.m115478b());
                DebugLogger.m115483e("AbstractPushNotification", "notifyKey " + c28883aM115474b.m115478b() + " preference notifyId is " + iM116123c);
                if (iM116123c != 0) {
                    DebugLogger.m115483e("AbstractPushNotification", "use preference notifyId " + iM116123c + " and cancel it");
                    this.f109400c.cancel(iM116123c);
                }
                DebugLogger.m115483e("AbstractPushNotification", "store new notifyId " + iAbs + " by notifyKey " + c28883aM115474b.m115478b());
                C29010b.m116120b(this.f109398a, messageV3.getUploadDataPackageName(), c28883aM115474b.m115478b(), iAbs);
            }
        }
        DebugLogger.m115483e("AbstractPushNotification", "current notify id " + iAbs);
        if (messageV3.isDiscard()) {
            if (C29010b.m116117b(this.f109398a, messageV3.getPackageName()) == 0) {
                C29010b.m116109a(this.f109398a, messageV3.getPackageName(), iAbs);
                DebugLogger.m115485i("AbstractPushNotification", "no notification show so put notification id " + iAbs);
            }
            if (!TextUtils.isEmpty(messageV3.getTaskId())) {
                if (C29010b.m116122c(this.f109398a, messageV3.getPackageName()) == 0) {
                    C29010b.m116119b(this.f109398a, messageV3.getPackageName(), Integer.valueOf(messageV3.getTaskId()).intValue());
                } else {
                    if (Integer.valueOf(messageV3.getTaskId()).intValue() < C29010b.m116122c(this.f109398a, messageV3.getPackageName())) {
                        DebugLogger.m115485i("AbstractPushNotification", "current package " + messageV3.getPackageName() + " task id " + messageV3.getTaskId() + " don't show notification");
                        return;
                    }
                    C29010b.m116119b(this.f109398a, messageV3.getPackageName(), Integer.valueOf(messageV3.getTaskId()).intValue());
                    iAbs = C29010b.m116117b(this.f109398a, messageV3.getPackageName());
                }
            }
            DebugLogger.m115485i("AbstractPushNotification", "current package " + messageV3.getPackageName() + " notificationId=" + iAbs + " taskId=" + messageV3.getTaskId());
        }
        if (messageV3.getAdvertisementOption() != null && !TextUtils.isEmpty(messageV3.getAdvertisementOption().getAdPackage())) {
            m116499a(iAbs, strM116504b, messageV3);
        }
        this.f109400c.notify(iAbs, notificationM116497a);
    }

    /* renamed from: a */
    public boolean m116515a() {
        return Thread.currentThread() == this.f109398a.getMainLooper().getThread();
    }
}
