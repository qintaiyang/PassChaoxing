package com.vivo.push.util;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.android.common.utils.DateUtils;
import com.chaoxing.android.media.audioplayer.p210ui.C6402c;
import com.chaoxing.android.media.audioplayer.p210ui.C6411l;
import com.chaoxing.mobile.common.C10887i;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.vivo.push.C31715m;
import com.vivo.push.model.InsideNotificationItem;
import com.vivo.push.model.NotifyArriveCallbackByUser;
import com.vivo.push.p481b.C31635p;
import com.vivo.push.p486f.C31702u;
import com.vivo.push.restructure.C31723a;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NotifyAdapterUtil {
    private static final String EXTRA_VPUSH_TYPE = "extra_vpush_type";
    private static final int HIDE_TITLE = 1;
    public static final int NOTIFY_MULTITERM_STYLE = 1;
    public static final int NOTIFY_SINGLE_STYLE = 0;
    public static final String PRIMARY_CHANNEL = "vivo_push_channel";
    private static final String PUSH_EN = "PUSH";
    private static final String PUSH_ID = "pushId";
    private static final String PUSH_ZH = "推送通知";
    private static final String TAG = "NotifyManager";
    private static final String USER_ID = "sysUserId";
    private static NotificationManager sNotificationManager = null;
    private static int sNotifyId = 20000000;

    private static boolean cancelNotify(Context context, int i11) {
        initAdapter(context);
        NotificationManager notificationManager = sNotificationManager;
        if (notificationManager == null) {
            return false;
        }
        notificationManager.cancel(i11);
        return true;
    }

    private static synchronized void initAdapter(Context context) {
        NotificationManager notificationManager;
        try {
            if (sNotificationManager == null) {
                sNotificationManager = (NotificationManager) context.getSystemService("notification");
            }
            if (Build.VERSION.SDK_INT >= 26 && (notificationManager = sNotificationManager) != null) {
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel("default");
                if (notificationChannel != null) {
                    CharSequence name = notificationChannel.getName();
                    if (PUSH_ZH.equals(name) || PUSH_EN.equals(name)) {
                        sNotificationManager.deleteNotificationChannel("default");
                    }
                }
                String str = isZh(context) ? PUSH_ZH : PUSH_EN;
                C10887i.m41495a();
                NotificationChannel notificationChannelM23248a = C6402c.m23248a(PRIMARY_CHANNEL, str, 4);
                notificationChannelM23248a.setLightColor(-16711936);
                notificationChannelM23248a.enableVibration(true);
                notificationChannelM23248a.setLockscreenVisibility(1);
                sNotificationManager.createNotificationChannel(notificationChannelM23248a);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static boolean isPullService() {
        return C31795n.f121670a ? Build.VERSION.SDK_INT < 31 : Build.VERSION.SDK_INT < 28;
    }

    public static void pushNotification(Context context, List<Bitmap> list, InsideNotificationItem insideNotificationItem, long j11, int i11, NotifyArriveCallbackByUser notifyArriveCallbackByUser, C31702u.a aVar) {
        C31802u.m128151d(TAG, "pushNotification");
        initAdapter(context);
        int notifyMode = NotifyUtil.getNotifyDataAdapter(context).getNotifyMode(insideNotificationItem);
        if (!TextUtils.isEmpty(insideNotificationItem.getPurePicUrl()) && list != null && list.size() > 1 && list.get(1) != null) {
            notifyMode = 1;
        }
        if (notifyMode == 2) {
            pushNotificationBySystem(context, list, insideNotificationItem, j11, i11, notifyArriveCallbackByUser, aVar);
        } else if (notifyMode == 1) {
            pushNotificationByCustom(context, list, insideNotificationItem, j11, notifyArriveCallbackByUser, aVar);
        }
    }

    private static void pushNotificationByCustom(Context context, List<Bitmap> list, InsideNotificationItem insideNotificationItem, long j11, NotifyArriveCallbackByUser notifyArriveCallbackByUser, C31702u.a aVar) {
        Notification notificationBuild;
        long j12;
        Bitmap bitmap;
        Resources resources = context.getResources();
        String packageName = context.getPackageName();
        String title = insideNotificationItem.getTitle();
        int defaultNotifyIcon = NotifyUtil.getNotifyDataAdapter(context).getDefaultNotifyIcon();
        int i11 = context.getApplicationInfo().icon;
        Bundle bundle = new Bundle();
        bundle.putLong("pushId", j11);
        if (C31723a.m127910a().m127915e().mo127971l().isOpenMultiUser()) {
            bundle.putInt(USER_ID, C31804w.m128156a());
        }
        bundle.putInt(EXTRA_VPUSH_TYPE, 1);
        if (Build.VERSION.SDK_INT >= 26) {
            Notification.Builder builderM23257a = C6411l.m23257a(context, PRIMARY_CHANNEL);
            if (defaultNotifyIcon > 0) {
                bundle.putInt("vivo.summaryIconRes", defaultNotifyIcon);
            }
            builderM23257a.setExtras(bundle);
            notificationBuild = builderM23257a.build();
        } else {
            Notification.Builder builder = new Notification.Builder(context);
            builder.setExtras(bundle);
            notificationBuild = builder.build();
        }
        notificationBuild.priority = 2;
        notificationBuild.flags = 16;
        notificationBuild.tickerText = title;
        int defaultSmallIconId = NotifyUtil.getNotifyDataAdapter(context).getDefaultSmallIconId();
        if (defaultSmallIconId <= 0) {
            defaultSmallIconId = i11;
        }
        notificationBuild.icon = defaultSmallIconId;
        RemoteViews remoteViews = new RemoteViews(packageName, NotifyUtil.getNotifyLayoutAdapter(context).getNotificationLayout());
        remoteViews.setTextViewText(resources.getIdentifier("notify_title", "id", packageName), title);
        remoteViews.setTextColor(resources.getIdentifier("notify_title", "id", packageName), NotifyUtil.getNotifyLayoutAdapter(context).getTitleColor());
        remoteViews.setTextViewText(resources.getIdentifier("notify_msg", "id", packageName), insideNotificationItem.getContent());
        if (insideNotificationItem.isShowTime()) {
            remoteViews.setTextViewText(resources.getIdentifier("notify_when", "id", packageName), new SimpleDateFormat(DateUtils.dateFormat_HHmm, Locale.CHINA).format(new Date()));
            remoteViews.setViewVisibility(resources.getIdentifier("notify_when", "id", packageName), 0);
        } else {
            remoteViews.setViewVisibility(resources.getIdentifier("notify_when", "id", packageName), 8);
        }
        int suitIconId = NotifyUtil.getNotifyLayoutAdapter(context).getSuitIconId();
        remoteViews.setViewVisibility(suitIconId, 0);
        if (list == null || list.isEmpty() || (bitmap = list.get(0)) == null) {
            if (defaultNotifyIcon <= 0) {
                defaultNotifyIcon = i11;
            }
            remoteViews.setImageViewResource(suitIconId, defaultNotifyIcon);
        } else {
            remoteViews.setImageViewBitmap(suitIconId, bitmap);
        }
        Bitmap bitmap2 = (list == null || list.size() <= 1) ? null : list.get(1);
        if (bitmap2 == null) {
            remoteViews.setViewVisibility(resources.getIdentifier("notify_cover", "id", packageName), 8);
        } else if (TextUtils.isEmpty(insideNotificationItem.getPurePicUrl())) {
            remoteViews.setViewVisibility(resources.getIdentifier("notify_cover", "id", packageName), 0);
            remoteViews.setImageViewBitmap(resources.getIdentifier("notify_cover", "id", packageName), bitmap2);
        } else {
            remoteViews.setViewVisibility(resources.getIdentifier("notify_content", "id", packageName), 8);
            remoteViews.setViewVisibility(resources.getIdentifier("notify_cover", "id", packageName), 8);
            remoteViews.setViewVisibility(resources.getIdentifier("notify_pure_cover", "id", packageName), 0);
            remoteViews.setImageViewBitmap(resources.getIdentifier("notify_pure_cover", "id", packageName), bitmap2);
        }
        notificationBuild.contentView = remoteViews;
        if (TextUtils.isEmpty(insideNotificationItem.getPurePicUrl())) {
            notificationBuild.bigContentView = remoteViews;
        }
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        int ringerMode = audioManager.getRingerMode();
        int vibrateSetting = audioManager.getVibrateSetting(0);
        C31802u.m128151d(TAG, "ringMode=" + ringerMode + " callVibrateSetting=" + vibrateSetting);
        int notifyType = insideNotificationItem.getNotifyType();
        if (notifyType != 2) {
            if (notifyType != 3) {
                if (notifyType == 4) {
                    if (ringerMode == 2) {
                        notificationBuild.defaults = 1;
                    }
                    if (vibrateSetting == 1) {
                        notificationBuild.defaults |= 2;
                        notificationBuild.vibrate = new long[]{0, 100, 200, 300};
                    }
                }
            } else if (vibrateSetting == 1) {
                notificationBuild.defaults = 2;
                notificationBuild.vibrate = new long[]{0, 100, 200, 300};
            }
        } else if (ringerMode == 2) {
            notificationBuild.defaults = 1;
        }
        C31790i c31790i = new C31790i();
        Intent intentM128074a = c31790i.m128074a(context, packageName, j11, insideNotificationItem, notifyArriveCallbackByUser);
        if (intentM128074a == null) {
            C31802u.m128134a(TAG, "make notify intent error  ");
            return;
        }
        if (isPullService()) {
            j12 = j11;
            notificationBuild.contentIntent = PendingIntent.getService(context, (int) SystemClock.uptimeMillis(), AbstractC31783b.m128069a(context, packageName, j12, intentM128074a, insideNotificationItem), 201326592);
        } else {
            j12 = j11;
            new C31635p(packageName, j12, insideNotificationItem).m128168b(intentM128074a);
            notificationBuild.contentIntent = c31790i.mo128072a(context, intentM128074a);
        }
        if (sNotificationManager != null) {
            int iM127892j = C31715m.m127857a().m127892j();
            try {
                if (iM127892j == 0) {
                    sNotificationManager.notify(sNotifyId, notificationBuild);
                    if (aVar != null) {
                        aVar.mo127828a();
                        return;
                    }
                    return;
                }
                if (iM127892j != 1) {
                    C31802u.m128134a(TAG, "unknow notify style ".concat(String.valueOf(iM127892j)));
                    return;
                }
                sNotificationManager.notify((int) j12, notificationBuild);
                if (aVar != null) {
                    aVar.mo127828a();
                }
            } catch (Exception e11) {
                C31802u.m128136a(TAG, e11);
                if (aVar != null) {
                    aVar.mo127829b();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0206  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void pushNotificationBySystem(Context context, List<Bitmap> list, InsideNotificationItem insideNotificationItem, long j11, int i11, NotifyArriveCallbackByUser notifyArriveCallbackByUser, C31702u.a aVar) {
        Bitmap bitmapM128089a;
        Notification.Builder builderM23257a;
        int i12;
        Bitmap bitmap;
        Intent intentM128074a;
        long j12;
        Bitmap bitmapDecodeResource;
        String packageName = context.getPackageName();
        String title = insideNotificationItem.getTitle();
        String content = insideNotificationItem.getContent();
        int i13 = context.getApplicationInfo().icon;
        boolean zIsShowTime = insideNotificationItem.isShowTime();
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        int defaultNotifyIcon = NotifyUtil.getNotifyDataAdapter(context).getDefaultNotifyIcon();
        if (list == null || list.isEmpty()) {
            bitmapM128089a = null;
        } else {
            bitmapM128089a = list.get(0);
            if (bitmapM128089a != null && defaultNotifyIcon > 0 && (bitmapDecodeResource = NBSBitmapFactoryInstrumentation.decodeResource(context.getResources(), defaultNotifyIcon)) != null) {
                int width = bitmapDecodeResource.getWidth();
                int height = bitmapDecodeResource.getHeight();
                bitmapDecodeResource.recycle();
                bitmapM128089a = C31785d.m128089a(bitmapM128089a, width, height);
            }
        }
        Bundle bundle = new Bundle();
        int i14 = Build.VERSION.SDK_INT;
        if (i14 >= 26) {
            builderM23257a = C6411l.m23257a(context, PRIMARY_CHANNEL);
            if (defaultNotifyIcon > 0) {
                bundle.putInt("vivo.summaryIconRes", defaultNotifyIcon);
            }
            if (bitmapM128089a != null) {
                builderM23257a.setLargeIcon(bitmapM128089a);
            }
        } else {
            Notification.Builder builder = new Notification.Builder(context);
            if (bitmapM128089a != null) {
                builder.setLargeIcon(bitmapM128089a);
            } else if (i14 <= 22) {
                builder.setLargeIcon(NBSBitmapFactoryInstrumentation.decodeResource(context.getResources(), i13));
            }
            builderM23257a = builder;
        }
        if (C31723a.m127910a().m127915e().mo127971l().isOpenMultiUser()) {
            bundle.putInt(USER_ID, C31804w.m128156a());
        }
        bundle.putInt(EXTRA_VPUSH_TYPE, 1);
        bundle.putLong("pushId", j11);
        builderM23257a.setExtras(bundle);
        int defaultSmallIconId = NotifyUtil.getNotifyDataAdapter(context).getDefaultSmallIconId();
        if (defaultSmallIconId > 0) {
            i13 = defaultSmallIconId;
        }
        builderM23257a.setSmallIcon(i13);
        if (insideNotificationItem.getCompatibleType() != 1) {
            builderM23257a.setContentTitle(title);
        }
        builderM23257a.setPriority(2);
        builderM23257a.setContentText(content);
        builderM23257a.setWhen(zIsShowTime ? System.currentTimeMillis() : 0L);
        builderM23257a.setShowWhen(zIsShowTime);
        builderM23257a.setTicker(title);
        int ringerMode = audioManager.getRingerMode();
        int notifyType = insideNotificationItem.getNotifyType();
        if (notifyType == 2) {
            if (ringerMode == 2) {
                i12 = 1;
                builderM23257a.setDefaults(1);
            }
            bitmap = (list != null || list.size() <= i12) ? null : list.get(i12);
            if (i11 != i12) {
                Notification.BigTextStyle bigTextStyle = new Notification.BigTextStyle();
                bigTextStyle.setBigContentTitle(title);
                bigTextStyle.bigText(content);
                builderM23257a.setStyle(bigTextStyle);
            }
            if (bitmap != null) {
                Notification.BigPictureStyle bigPictureStyle = new Notification.BigPictureStyle();
                bigPictureStyle.setBigContentTitle(title);
                bigPictureStyle.setSummaryText(content);
                bigPictureStyle.bigPicture(bitmap);
                builderM23257a.setStyle(bigPictureStyle);
            }
            builderM23257a.setAutoCancel(true);
            C31790i c31790i = new C31790i();
            intentM128074a = c31790i.m128074a(context, packageName, j11, insideNotificationItem, notifyArriveCallbackByUser);
            if (intentM128074a != null) {
                C31802u.m128134a(TAG, "make notify intent error  ");
                return;
            }
            if (isPullService()) {
                j12 = j11;
                builderM23257a.setContentIntent(PendingIntent.getService(context, (int) SystemClock.uptimeMillis(), AbstractC31783b.m128069a(context, packageName, j12, intentM128074a, insideNotificationItem), 201326592));
            } else {
                j12 = j11;
                new C31635p(packageName, j12, insideNotificationItem).m128168b(intentM128074a);
                builderM23257a.setContentIntent(c31790i.mo128072a(context, intentM128074a));
            }
            Notification notificationBuild = builderM23257a.build();
            int iM127892j = C31715m.m127857a().m127892j();
            NotificationManager notificationManager = sNotificationManager;
            if (notificationManager != null) {
                try {
                    if (iM127892j == 0) {
                        notificationManager.notify(sNotifyId, notificationBuild);
                        if (aVar != null) {
                            aVar.mo127828a();
                            return;
                        }
                        return;
                    }
                    if (iM127892j != 1) {
                        C31802u.m128134a(TAG, "unknow notify style ".concat(String.valueOf(iM127892j)));
                        return;
                    }
                    notificationManager.notify((int) j12, notificationBuild);
                    if (aVar != null) {
                        aVar.mo127828a();
                        return;
                    }
                    return;
                } catch (Exception e11) {
                    C31802u.m128136a(TAG, e11);
                    if (aVar != null) {
                        aVar.mo127829b();
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (notifyType != 3) {
            if (notifyType == 4) {
                if (ringerMode == 2) {
                    builderM23257a.setDefaults(3);
                    builderM23257a.setVibrate(new long[]{0, 100, 200, 300});
                } else if (ringerMode == 1) {
                    builderM23257a.setDefaults(2);
                    builderM23257a.setVibrate(new long[]{0, 100, 200, 300});
                }
            }
        } else if (ringerMode == 2) {
            builderM23257a.setDefaults(2);
            builderM23257a.setVibrate(new long[]{0, 100, 200, 300});
        }
        i12 = 1;
        if (list != null) {
        }
        if (i11 != i12) {
        }
        if (bitmap != null) {
        }
        builderM23257a.setAutoCancel(true);
        C31790i c31790i2 = new C31790i();
        intentM128074a = c31790i2.m128074a(context, packageName, j11, insideNotificationItem, notifyArriveCallbackByUser);
        if (intentM128074a != null) {
        }
    }

    public static void setNotifyId(int i11) {
        sNotifyId = i11;
    }

    private static boolean isZh(Context context) {
        return context.getResources().getConfiguration().locale.getLanguage().endsWith("zh");
    }

    public static boolean repealNotifyById(Context context, long j11) {
        int iM127892j = C31715m.m127857a().m127892j();
        if (iM127892j == 0) {
            long jM128087b = C31779ad.m128040b().m128087b("com.vivo.push.notify_key", -1L);
            if (jM128087b == j11) {
                C31802u.m128151d(TAG, "undo showed message ".concat(String.valueOf(j11)));
                C31802u.m128139a(context, "回收已展示的通知： ".concat(String.valueOf(j11)));
                return cancelNotify(context, sNotifyId);
            }
            C31802u.m128151d(TAG, "current showing message id " + jM128087b + " not match " + j11);
            C31802u.m128139a(context, "与已展示的通知" + jM128087b + "与待回收的通知" + j11 + "不匹配");
            return false;
        }
        if (iM127892j == 1) {
            return cancelNotify(context, (int) j11);
        }
        C31802u.m128134a(TAG, "unknow cancle notify style ".concat(String.valueOf(iM127892j)));
        return false;
    }

    public static void cancelNotify(Context context) {
        cancelNotify(context, sNotifyId);
    }
}
