package com.umeng.message;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.widget.RemoteViews;
import com.android.common.utils.DateUtils;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.message.api.UPushMessageHandler;
import com.umeng.message.common.UPLog;
import com.umeng.message.common.UPushNotificationChannel;
import com.umeng.message.component.UmengNotificationClickActivity;
import com.umeng.message.component.UmengNotificationReceiver;
import com.umeng.message.entity.UMessage;
import com.umeng.message.proguard.AbstractC31150k7;
import com.umeng.message.proguard.AbstractC31222r2;
import com.umeng.message.proguard.AbstractC31268v4;
import com.umeng.message.proguard.AbstractC31273v9;
import com.umeng.message.proguard.AbstractC31308z0;
import com.umeng.message.proguard.C31008ag;
import com.umeng.message.proguard.C31034b5;
import com.umeng.message.proguard.C31087f;
import com.umeng.message.proguard.C31252u;
import com.umeng.message.proguard.C31259u6;
import com.umeng.message.proguard.C31265v1;
import com.umeng.message.proguard.C31286x0;
import com.umeng.message.proguard.C31299y2;
import com.umeng.message.push.C31318R;
import e30.C32711f;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UmengMessageHandler implements UPushMessageHandler {

    /* renamed from: a */
    public static Date f119615a;

    public Bitmap getBackgroundImage(Context context, UMessage uMessage) {
        try {
            String backgroundImageUrl = uMessage.getBackgroundImageUrl();
            if (TextUtils.isEmpty(backgroundImageUrl)) {
                return null;
            }
            return AbstractC31273v9.m126861a(new File(AbstractC31273v9.m126862a(context), UMUtils.MD5(backgroundImageUrl)), Resources.getSystem().getDisplayMetrics().widthPixels, AbstractC31222r2.m126806a(64.0f));
        } catch (Throwable th2) {
            UPLog.m126625e("MsgHandler", th2);
            return null;
        }
    }

    public Bitmap getBarImage(Context context, UMessage uMessage) {
        try {
            String barImageUrl = uMessage.getBarImageUrl();
            if (TextUtils.isEmpty(barImageUrl)) {
                return null;
            }
            return AbstractC31273v9.m126861a(new File(AbstractC31273v9.m126862a(context), UMUtils.MD5(barImageUrl)), Resources.getSystem().getDisplayMetrics().widthPixels, AbstractC31222r2.m126806a(64.0f));
        } catch (Throwable th2) {
            UPLog.m126625e("MsgHandler", th2);
            return null;
        }
    }

    public Bitmap getExpandImage(Context context, UMessage uMessage) {
        try {
            String bigImage = uMessage.getBigImage();
            if (TextUtils.isEmpty(bigImage)) {
                return null;
            }
            return AbstractC31273v9.m126861a(new File(AbstractC31273v9.m126862a(context), UMUtils.MD5(bigImage)), Resources.getSystem().getDisplayMetrics().widthPixels, AbstractC31222r2.m126806a(256.0f));
        } catch (Throwable th2) {
            UPLog.m126625e("MsgHandler", th2);
            return null;
        }
    }

    public Notification getNotification(Context context, UMessage uMessage) {
        return null;
    }

    public NotificationChannel getNotificationChannel() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b2 A[Catch: all -> 0x0083, TryCatch #1 {all -> 0x0083, blocks: (B:16:0x0074, B:18:0x007a, B:20:0x007e, B:33:0x00ad, B:31:0x00a6, B:34:0x00b2, B:36:0x00b8, B:37:0x00bd), top: B:223:0x0074 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0191  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void dealWithNotificationMessage(Context context, UMessage uMessage) {
        boolean z11;
        int i11;
        char c11;
        int i12;
        NotificationManager notificationManager;
        int size;
        int smallIconId;
        String str;
        int i13;
        Bitmap bitmap;
        String str2;
        boolean zBooleanValue;
        int i14;
        int color;
        SpannableString spannableString;
        boolean zBooleanValue2;
        UPLog.m126627i("MsgHandler", "notification:", uMessage.getRaw());
        MessageSharedPrefs messageSharedPrefs = MessageSharedPrefs.getInstance(context);
        boolean z12 = uMessage.getMsgTime() >= messageSharedPrefs.f119613b.m126874a("last_msg_time", 0L);
        C31286x0.m126872b(messageSharedPrefs.f119613b.m126875a("last_msg_time"), String.valueOf(uMessage.getMsgTime()));
        Notification notification = getNotification(context, uMessage);
        int notificationDefaults = getNotificationDefaults(context, uMessage);
        if (notification == null) {
            Notification.Builder builder = new Notification.Builder(context);
            String category = uMessage.getCategory();
            int i15 = Build.VERSION.SDK_INT;
            if (!TextUtils.isEmpty(category)) {
                builder.setCategory(category);
            }
            if (i15 < 26) {
                smallIconId = getSmallIconId(context, uMessage);
                if (smallIconId >= 0) {
                    UPLog.m126626e("MsgHandler", "notification small icon error!");
                    z11 = z12;
                    i11 = notificationDefaults;
                    notification = null;
                } else {
                    Bitmap largeIcon = getLargeIcon(context, uMessage);
                    Bitmap expandImage = getExpandImage(context, uMessage);
                    String title = uMessage.getTitle();
                    String content = uMessage.getContent();
                    String titleColor = uMessage.getTitleColor();
                    if (TextUtils.isEmpty(titleColor) || TextUtils.isEmpty(title)) {
                        c11 = 2;
                    } else {
                        c11 = 2;
                        try {
                            int color2 = Color.parseColor(titleColor);
                            SpannableString spannableString2 = new SpannableString(title);
                            spannableString2.setSpan(new ForegroundColorSpan(color2), 0, title.length(), 34);
                            title = spannableString2;
                        } catch (Exception unused) {
                        }
                    }
                    String textColor = uMessage.getTextColor();
                    if (TextUtils.isEmpty(textColor) || TextUtils.isEmpty(content)) {
                        str = textColor;
                    } else {
                        try {
                            color = Color.parseColor(textColor);
                            spannableString = new SpannableString(content);
                            str = textColor;
                        } catch (Exception unused2) {
                            str = textColor;
                        }
                        try {
                            spannableString.setSpan(new ForegroundColorSpan(color), 0, content.length(), 34);
                            content = spannableString;
                        } catch (Exception unused3) {
                            builder.setTicker(uMessage.getTicker());
                            builder.setSmallIcon(smallIconId);
                            builder.setContentTitle(title);
                            builder.setContentText(content);
                            builder.setAutoCancel(true);
                            i13 = Build.VERSION.SDK_INT;
                            if (i13 >= 26) {
                                if (i13 >= 26) {
                                    z11 = z12;
                                    i11 = notificationDefaults;
                                    bitmap = expandImage;
                                    str2 = titleColor;
                                    if (TextUtils.isEmpty(uMessage.getBarImageUrl())) {
                                    }
                                    if (bitmap == null) {
                                    }
                                    notification = builder.getNotification();
                                }
                            }
                            if (notification == null) {
                            }
                        }
                    }
                    builder.setTicker(uMessage.getTicker());
                    builder.setSmallIcon(smallIconId);
                    builder.setContentTitle(title);
                    builder.setContentText(content);
                    builder.setAutoCancel(true);
                    i13 = Build.VERSION.SDK_INT;
                    Bitmap backgroundImage = (i13 >= 26 || !uMessage.hasBackgroundImage()) ? null : getBackgroundImage(context, uMessage);
                    if (i13 >= 26 || backgroundImage == null) {
                        z11 = z12;
                        i11 = notificationDefaults;
                        bitmap = expandImage;
                        str2 = titleColor;
                        if (TextUtils.isEmpty(uMessage.getBarImageUrl())) {
                            RemoteViews remoteViews = new RemoteViews(context.getPackageName(), C31318R.layout.upush_notification_banner_layout);
                            remoteViews.setImageViewBitmap(C31318R.id.upush_notification_banner, getBarImage(context, uMessage));
                            if (i13 >= 24) {
                                builder.setCustomContentView(remoteViews);
                                if (context.getApplicationInfo().targetSdkVersion >= 31) {
                                    builder.setCustomBigContentView(remoteViews);
                                }
                            } else {
                                builder.setContent(remoteViews);
                            }
                        } else if (largeIcon != null) {
                            builder.setLargeIcon(largeIcon);
                        }
                    } else {
                        Boolean bool = AbstractC31268v4.f120304f;
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            if ("vivo".equalsIgnoreCase(AbstractC31268v4.m126847a())) {
                                AbstractC31268v4.f120304f = Boolean.TRUE;
                            } else {
                                String strM126851b = AbstractC31268v4.m126851b();
                                if (TextUtils.isEmpty(strM126851b)) {
                                    AbstractC31268v4.f120304f = Boolean.FALSE;
                                    zBooleanValue = false;
                                } else {
                                    if (strM126851b.startsWith("OriginOS") || strM126851b.startsWith("Funtouch")) {
                                        AbstractC31268v4.f120304f = Boolean.TRUE;
                                    }
                                    AbstractC31268v4.f120304f = Boolean.FALSE;
                                    zBooleanValue = false;
                                }
                            }
                            zBooleanValue = true;
                        }
                        builder.setGroupSummary(zBooleanValue);
                        builder.setGroup(uMessage.msg_id);
                        int i16 = C31318R.layout.upush_notification_shade_layout;
                        int i17 = C31318R.id.upush_notification_small_icon;
                        int i18 = C31318R.id.upush_notification_app_name;
                        int i19 = C31318R.id.upush_notification_date;
                        z11 = z12;
                        int i21 = C31318R.id.upush_notification_title;
                        i11 = notificationDefaults;
                        int i22 = C31318R.id.upush_notification_content;
                        str2 = titleColor;
                        int i23 = C31318R.id.upush_notification_shade_iv;
                        int i24 = C31318R.id.upush_notification_large_iv;
                        bitmap = expandImage;
                        RemoteViews remoteViews2 = new RemoteViews(context.getPackageName(), i16);
                        remoteViews2.setImageViewResource(i17, smallIconId);
                        remoteViews2.setTextViewText(i18, UMUtils.getAppName(context));
                        long msgTime = uMessage.getMsgTime();
                        remoteViews2.setTextViewText(i19, (AbstractC31273v9.m126866a(msgTime) ? new SimpleDateFormat(DateUtils.dateFormat_HHmm, Locale.getDefault()) : new SimpleDateFormat("yyyy/MM/dd", Locale.getDefault())).format(Long.valueOf(msgTime)));
                        remoteViews2.setTextViewText(i21, title);
                        if (TextUtils.isEmpty(content)) {
                            remoteViews2.setViewVisibility(i22, 8);
                            i14 = 0;
                        } else {
                            i14 = 0;
                            remoteViews2.setViewVisibility(i22, 0);
                            remoteViews2.setTextViewText(i22, content);
                        }
                        if (largeIcon != null) {
                            remoteViews2.setViewVisibility(i24, i14);
                            remoteViews2.setImageViewBitmap(i24, largeIcon);
                        } else {
                            remoteViews2.setViewVisibility(i24, 8);
                        }
                        remoteViews2.setViewVisibility(i23, i14);
                        remoteViews2.setImageViewBitmap(i23, backgroundImage);
                        builder.setCustomContentView(remoteViews2);
                        if (context.getApplicationInfo().targetSdkVersion >= 31) {
                            builder.setCustomBigContentView(remoteViews2);
                        }
                        builder.setStyle(C32711f.m133089a());
                    }
                    if (bitmap == null) {
                        Notification.BigPictureStyle bigPictureStyle = new Notification.BigPictureStyle();
                        bigPictureStyle.bigPicture(bitmap);
                        bigPictureStyle.bigLargeIcon(largeIcon);
                        builder.setStyle(bigPictureStyle);
                    } else if (!TextUtils.isEmpty(uMessage.getBigBody())) {
                        String bigTitle = uMessage.getBigTitle();
                        if (bigTitle != null && bigTitle.length() != 0) {
                            title = bigTitle;
                        }
                        String bigBody = uMessage.getBigBody();
                        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(title)) {
                            try {
                                int color3 = Color.parseColor(str2);
                                SpannableString spannableString3 = new SpannableString(title);
                                spannableString3.setSpan(new ForegroundColorSpan(color3), 0, title.length(), 34);
                                title = spannableString3;
                            } catch (Exception unused4) {
                            }
                        }
                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(bigBody)) {
                            try {
                                int color4 = Color.parseColor(str);
                                SpannableString spannableString4 = new SpannableString(bigBody);
                                spannableString4.setSpan(new ForegroundColorSpan(color4), 0, bigBody.length(), 34);
                                bigBody = spannableString4;
                            } catch (Exception unused5) {
                            }
                        }
                        Notification.BigTextStyle bigTextStyle = new Notification.BigTextStyle();
                        bigTextStyle.setBigContentTitle(title);
                        bigTextStyle.bigText(bigBody);
                        builder.setStyle(bigTextStyle);
                    }
                    notification = builder.getNotification();
                }
            } else {
                NotificationChannel notificationChannel = getNotificationChannel(context, uMessage);
                if (notificationChannel == null) {
                    if (i15 < 26) {
                        notificationChannel = null;
                    } else {
                        try {
                            if (uMessage.getImportance() != 1) {
                                notificationChannel = isInNoDisturbTime(context) ? UPushNotificationChannel.getSilenceMode(context) : UPushNotificationChannel.getDefaultMode(context);
                            } else {
                                Boolean bool2 = AbstractC31268v4.f120303e;
                                if (bool2 != null) {
                                    zBooleanValue2 = bool2.booleanValue();
                                } else {
                                    try {
                                        String strM126847a = AbstractC31268v4.m126847a();
                                        if ("huawei".equalsIgnoreCase(strM126847a) || "honor".equalsIgnoreCase(strM126847a)) {
                                            AbstractC31268v4.f120303e = Boolean.TRUE;
                                            zBooleanValue2 = true;
                                        }
                                    } catch (Throwable unused6) {
                                    }
                                    AbstractC31268v4.f120303e = Boolean.FALSE;
                                    zBooleanValue2 = false;
                                }
                                if (zBooleanValue2) {
                                    notificationChannel = UPushNotificationChannel.getSilenceMode(context);
                                }
                            }
                        } catch (Throwable th2) {
                            UPLog.m126625e("MsgHandler", th2);
                        }
                    }
                }
                if (notificationChannel == null) {
                    UPLog.m126626e("MsgHandler", "notification channel null!");
                    z11 = z12;
                    i11 = notificationDefaults;
                    notification = null;
                } else {
                    builder.setChannelId(notificationChannel.getId());
                    smallIconId = getSmallIconId(context, uMessage);
                    if (smallIconId >= 0) {
                    }
                }
            }
            if (notification == null) {
                UPLog.m126626e("MsgHandler", "notification null");
                return;
            }
            notification.deleteIntent = getDismissPendingIntent(context, uMessage);
            notification.contentIntent = getClickPendingIntent(context, uMessage);
            if ((i11 & 1) == 0) {
                i12 = i11;
            } else {
                Uri sound = getSound(context, uMessage);
                if (sound != null) {
                    notification.sound = getSound(context, uMessage);
                }
                if (sound != null) {
                    i12 = i11 ^ 1;
                }
            }
            notification.defaults = i12;
            try {
                notificationManager = (NotificationManager) context.getSystemService("notification");
            } catch (Exception e11) {
                e = e11;
            }
            try {
                C31252u c31252u = new C31252u(uMessage);
                int iM126846a = AbstractC31268v4.m126846a(context);
                if (Build.VERSION.SDK_INT < 26 || iM126846a <= 0 || notificationManager == null) {
                    UPLog.m126629w("MsgHandler", "notification switch:", Boolean.valueOf(iM126846a == 1));
                } else {
                    iM126846a = notificationManager.getNotificationChannel(notification.getChannelId()).getImportance();
                    String channelId = notification.getChannelId();
                    Integer numValueOf = Integer.valueOf(iM126846a);
                    Object[] objArr = new Object[4];
                    objArr[0] = "notification channelId:";
                    objArr[1] = channelId;
                    objArr[c11] = "importance:";
                    objArr[3] = numValueOf;
                    UPLog.m126627i("MsgHandler", objArr);
                }
                if (c31252u.m126829a(iM126846a)) {
                    C31087f c31087f = C31087f.f119887e;
                    c31087f.getClass();
                    try {
                        if (c31087f.f119891d.f120049i) {
                            c31087f.f119890c.m126751a(c31252u);
                            c31087f.m126717a(500L);
                        } else {
                            c31087f.f119890c.m126751a(c31252u);
                            UPLog.m126627i("Pop", "config empty. cached");
                        }
                    } catch (Throwable unused7) {
                    }
                } else if (PushAgent.getInstance(context).getNotificationOnForeground() || !C31265v1.f120288h.f120290b) {
                    int iM126873a = MessageSharedPrefs.getInstance(context).f119613b.m126873a(5, "notification_number");
                    if (iM126873a <= 0) {
                        iM126873a = 500;
                    }
                    if (iM126873a != 1 || z11) {
                        C31299y2 c31299y2M126898a = C31299y2.m126898a();
                        while (true) {
                            synchronized (c31299y2M126898a.f120377a) {
                                size = c31299y2M126898a.f120377a.size();
                            }
                            if (size < iM126873a) {
                                break;
                            }
                            C31259u6 c31259u6M126901b = c31299y2M126898a.m126901b();
                            if (c31259u6M126901b != null) {
                                if (notificationManager != null) {
                                    notificationManager.cancel(c31259u6M126901b.f120273a.getNotifyTag(), c31259u6M126901b.f120273a.getNotifyId());
                                }
                                UTrack.getInstance().trackMsgDismissed(c31259u6M126901b.f120273a);
                                AbstractC31308z0.m126908a(c31259u6M126901b);
                            }
                        }
                        if (notificationManager != null) {
                            notificationManager.notify(uMessage.getNotifyTag(), uMessage.getNotifyId(), notification);
                            UPLog.m126627i("MsgHandler", "notification show. tag:", uMessage.getNotifyTag(), ", id:", Integer.valueOf(uMessage.getNotifyId()));
                            C31259u6 c31259u6 = new C31259u6(uMessage);
                            c31299y2M126898a.m126900a(c31259u6);
                            UTrack.getInstance().trackMsgShow(uMessage, notification);
                            AbstractC31308z0.m126909b(c31259u6);
                        }
                    } else {
                        UTrack.getInstance().trackMsgDismissed(uMessage);
                    }
                } else {
                    UPLog.m126627i("MsgHandler", "foreground notification dismiss. msgId:", uMessage.getMsgId());
                    UTrack.getInstance().trackMsgDismissed(uMessage);
                }
            } catch (Exception e12) {
                e = e12;
                UPLog.m126625e("MsgHandler", e);
                setBadgeNum(context, uMessage);
                return;
            }
            setBadgeNum(context, uMessage);
            return;
        }
        z11 = z12;
        i11 = notificationDefaults;
        c11 = 2;
        if (notification == null) {
        }
    }

    public PendingIntent getClickPendingIntent(Context context, UMessage uMessage) {
        Intent intent = new Intent();
        intent.setFlags(335544320);
        intent.setClass(context, UmengNotificationClickActivity.class);
        intent.putExtra("MSG", uMessage.getRaw().toString());
        return PendingIntent.getActivity(context, (int) System.currentTimeMillis(), intent, Build.VERSION.SDK_INT < 23 ? 268435456 : 335544320);
    }

    public PendingIntent getDismissPendingIntent(Context context, UMessage uMessage) {
        Intent intent = new Intent();
        intent.setClass(context, UmengNotificationReceiver.class);
        intent.putExtra("MSG", uMessage.getRaw().toString());
        intent.putExtra("ACTION", 11);
        return PendingIntent.getBroadcast(context, (int) (System.currentTimeMillis() + 1), intent, Build.VERSION.SDK_INT >= 23 ? 335544320 : 268435456);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0059 A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:3:0x0004, B:5:0x000a, B:8:0x0015, B:13:0x0036, B:15:0x0040, B:26:0x0059, B:20:0x004a, B:18:0x0046, B:23:0x0053), top: B:30:0x0004, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bitmap getLargeIcon(Context context, UMessage uMessage) {
        Bitmap bitmapM126861a;
        int iM126667a;
        try {
            if (uMessage.isLargeIconFromInternet()) {
                String largeIconUrl = uMessage.getLargeIconUrl();
                if (TextUtils.isEmpty(largeIconUrl)) {
                    return null;
                }
                bitmapM126861a = AbstractC31273v9.m126861a(new File(AbstractC31273v9.m126862a(context), UMUtils.MD5(largeIconUrl)), AbstractC31222r2.m126806a(48.0f), AbstractC31222r2.m126806a(48.0f));
            } else {
                bitmapM126861a = null;
            }
            if (bitmapM126861a != null) {
                return bitmapM126861a;
            }
            String largeIconDrawableName = uMessage.getLargeIconDrawableName();
            if (TextUtils.isEmpty(largeIconDrawableName)) {
                try {
                    iM126667a = C31034b5.m126667a("umeng_push_notification_default_large_icon");
                } catch (Exception e11) {
                    UPLog.m126628w("MsgHandler", e11);
                    iM126667a = -1;
                    if (iM126667a > 0) {
                    }
                }
            } else {
                try {
                    iM126667a = C31034b5.m126667a(largeIconDrawableName);
                } catch (Exception e12) {
                    UPLog.m126628w("MsgHandler", e12);
                    iM126667a = -1;
                    if (iM126667a > 0) {
                    }
                }
            }
            return iM126667a > 0 ? NBSBitmapFactoryInstrumentation.decodeResource(context.getResources(), iM126667a) : bitmapM126861a;
        } catch (Throwable th2) {
            UPLog.m126625e("MsgHandler", th2);
            return null;
        }
    }

    public NotificationChannel getNotificationChannel(Context context, UMessage uMessage) {
        return getNotificationChannel();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002b A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:3:0x0004, B:5:0x000e, B:18:0x002b, B:20:0x003e, B:12:0x001b, B:10:0x0017, B:15:0x0024), top: B:24:0x0004, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003e A[Catch: all -> 0x0014, TRY_LEAVE, TryCatch #0 {all -> 0x0014, blocks: (B:3:0x0004, B:5:0x000e, B:18:0x002b, B:20:0x003e, B:12:0x001b, B:10:0x0017, B:15:0x0024), top: B:24:0x0004, inners: #1, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int getSmallIconId(Context context, UMessage uMessage) {
        int iM126667a;
        int i11 = -1;
        try {
            String smallIconDrawableName = uMessage.getSmallIconDrawableName();
            if (TextUtils.isEmpty(smallIconDrawableName)) {
                try {
                    iM126667a = C31034b5.m126667a("umeng_push_notification_default_small_icon");
                    i11 = iM126667a;
                } catch (Exception e11) {
                    UPLog.m126628w("MsgHandler", e11);
                }
                if (i11 < 0) {
                }
                if (i11 < 0) {
                }
            } else {
                try {
                    iM126667a = C31034b5.m126667a(smallIconDrawableName);
                    i11 = iM126667a;
                } catch (Exception e12) {
                    UPLog.m126628w("MsgHandler", e12);
                }
                if (i11 < 0) {
                    UPLog.m126627i("MsgHandler", "no custom notification small icon! change to use app icon");
                    i11 = context.getApplicationInfo().icon;
                }
                if (i11 < 0) {
                    UPLog.m126626e("MsgHandler", "can't find notification small icon");
                }
            }
        } catch (Throwable th2) {
            UPLog.m126625e("MsgHandler", th2);
        }
        return i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Uri getSound(Context context, UMessage uMessage) {
        try {
            if (uMessage.isSoundFromInternet()) {
                File file = new File(AbstractC31273v9.m126862a(context), UMUtils.MD5(uMessage.getSoundUri()));
                String path = file.getPath();
                if (!file.exists()) {
                    path = null;
                }
                if (path == null) {
                    int iM126669c = !TextUtils.isEmpty(uMessage.getSoundUri()) ? C31034b5.m126669c(uMessage.getSoundUri()) : -1;
                    if (iM126669c < 0) {
                        iM126669c = C31034b5.m126669c("umeng_push_notification_default_sound");
                    }
                    if (iM126669c > 0) {
                        path = "android.resource://" + context.getPackageName() + "/" + iM126669c;
                    }
                }
                if (path != null) {
                    return Uri.parse(path);
                }
            }
        } catch (Throwable th2) {
            UPLog.m126628w("MsgHandler", th2);
        }
        return null;
    }

    public int getNotificationDefaults(Context context, UMessage uMessage) {
        int i11;
        Calendar calendar = Calendar.getInstance();
        if (isInNoDisturbTime(context)) {
            return 0;
        }
        MessageSharedPrefs messageSharedPrefs = MessageSharedPrefs.getInstance(context);
        long jM126873a = messageSharedPrefs.f119613b.m126873a(60, "mute_duration") * 1000;
        if (f119615a != null && calendar.getTimeInMillis() - f119615a.getTime() < jM126873a) {
            return 0;
        }
        int iM126873a = messageSharedPrefs.f119613b.m126873a(0, "notification_vibrate");
        UPLog.m126627i("MsgHandler", "vibrate:", Integer.valueOf(iM126873a));
        if (iM126873a == 1 || (iM126873a != 2 && uMessage.isVibrate())) {
            i11 = 2;
        } else {
            i11 = 0;
        }
        int iM126873a2 = messageSharedPrefs.f119613b.m126873a(0, "notification_light");
        UPLog.m126627i("MsgHandler", "lights:", Integer.valueOf(iM126873a2));
        if (iM126873a2 == 1 || (iM126873a2 != 2 && uMessage.isLights())) {
            i11 |= 4;
        }
        int iM126873a3 = messageSharedPrefs.f119613b.m126873a(0, "notification_sound");
        UPLog.m126627i("MsgHandler", "sound:", Integer.valueOf(iM126873a3));
        if (iM126873a3 == 1 || (iM126873a3 != 2 && uMessage.isSound())) {
            i11 |= 1;
        }
        f119615a = calendar.getTime();
        return i11;
    }

    @Override // com.umeng.message.api.UPushMessageHandler
    public void handleMessage(Context context, UMessage uMessage) {
        if ("notification".equals(uMessage.getDisplayType())) {
            dealWithNotificationMessage(context, uMessage);
            return;
        }
        if ("custom".equals(uMessage.getDisplayType())) {
            if (!TextUtils.isEmpty(uMessage.getRecallMsgId())) {
                try {
                    C31299y2 c31299y2M126898a = C31299y2.m126898a();
                    C31259u6 c31259u6M126899a = c31299y2M126898a.m126899a(uMessage.getRecallMsgId());
                    if (c31259u6M126899a != null) {
                        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                        if (notificationManager != null) {
                            notificationManager.cancel(c31259u6M126899a.f120273a.getNotifyTag(), c31259u6M126899a.f120273a.getNotifyId());
                        }
                        c31299y2M126898a.m126902b(c31259u6M126899a);
                        AbstractC31308z0.m126908a(c31259u6M126899a);
                        C31008ag c31008ag = C31008ag.f119731c;
                        c31008ag.getClass();
                        c31008ag.m126653a(4, uMessage.getRecallMsgId());
                    } else {
                        C31008ag c31008ag2 = C31008ag.f119731c;
                        c31008ag2.getClass();
                        c31008ag2.m126653a(5, uMessage.getRecallMsgId());
                    }
                    C31087f.f119887e.m126718a(uMessage.getRecallMsgId());
                    return;
                } catch (Throwable th2) {
                    UPLog.m126625e("MsgHandler", th2);
                    return;
                }
            }
            dealWithCustomMessage(context, uMessage);
        }
    }

    public boolean isInNoDisturbTime(Context context) {
        boolean z11;
        boolean z12;
        Calendar calendar = Calendar.getInstance();
        int i11 = (calendar.get(11) * 60) + calendar.get(12);
        if (i11 >= PushAgent.getInstance(context).getNoDisturbStartMinute() + (PushAgent.getInstance(context).getNoDisturbStartHour() * 60)) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (i11 <= PushAgent.getInstance(context).getNoDisturbEndMinute() + (PushAgent.getInstance(context).getNoDisturbEndHour() * 60)) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (PushAgent.getInstance(context).getNoDisturbEndMinute() + (PushAgent.getInstance(context).getNoDisturbEndHour() * 60) >= PushAgent.getInstance(context).getNoDisturbStartMinute() + (PushAgent.getInstance(context).getNoDisturbStartHour() * 60)) {
            if (!z11 || !z12) {
                return false;
            }
            return true;
        }
        if (!z11 && !z12) {
            return false;
        }
        return true;
    }

    public void setBadgeNum(Context context, UMessage uMessage) {
        if (uMessage.getBadgeSet() > -1) {
            AbstractC31150k7.m126766b(uMessage.getBadgeSet(), context);
            UPLog.m126627i("MsgHandler", "setBadgeNum:", Integer.valueOf(uMessage.getBadgeSet()));
        } else if (uMessage.getBadgeAdd() != 0) {
            AbstractC31150k7.m126765a(uMessage.getBadgeAdd(), context);
            UPLog.m126627i("MsgHandler", "changeBadgeNum:", Integer.valueOf(uMessage.getBadgeAdd()));
        }
    }

    public void dealWithCustomMessage(Context context, UMessage uMessage) {
    }
}
