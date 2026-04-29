package com.hyphenate.notification;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.IdRes;
import androidx.core.app.NotificationCompat;
import com.chaoxing.android.media.audioplayer.p210ui.C6402c;
import com.chaoxing.mobile.chat.p217ui.search.ChatSearchBean;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.lang.ref.SoftReference;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMNotificationBuilder {
    private Context appContext;
    private int badgeNum;
    private String channelId;
    private int channelLevel;
    private String channelName;
    private String content;
    private PendingIntent fullScreenIntent;
    private SoftReference<Bitmap> iconBitmapRef;
    private PendingIntent pendingIntent;
    private boolean sound;
    private String ticker;
    private String title;
    private boolean vibrate;
    private boolean autoCancel = true;
    private EMNotificationDefaultStyle style = new EMNotificationDefaultStyle();
    private int smallIcon = R.drawable.sym_def_app_icon;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class EMNotificationBigPicStyle extends EMNotificationDefaultStyle {
        private SoftReference<Bitmap> bitmapRef;

        public Bitmap getBigPic() {
            SoftReference<Bitmap> softReference = this.bitmapRef;
            if (softReference == null || softReference.get() == null) {
                return null;
            }
            return this.bitmapRef.get();
        }

        public EMNotificationBigPicStyle setBigPic(Bitmap bitmap) {
            if (bitmap != null) {
                this.bitmapRef = new SoftReference<>(bitmap);
            }
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class EMNotificationBigTextStyle extends EMNotificationDefaultStyle {
        private String bigTxt;

        public String getBigTxt() {
            return this.bigTxt;
        }

        public EMNotificationBigTextStyle setBigTxt(String str) {
            this.bigTxt = str;
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class EMNotificationDefaultStyle {
    }

    public EMNotificationBuilder setIcon(@IdRes int i11) {
        Bitmap bitmapDecodeResource = NBSBitmapFactoryInstrumentation.decodeResource(this.appContext.getResources(), i11);
        if (bitmapDecodeResource != null) {
            this.iconBitmapRef = new SoftReference<>(bitmapDecodeResource);
        }
        return this;
    }

    private void createNotificationChannel(Context context, boolean z11, String str, String str2, int i11) {
        if (Build.VERSION.SDK_INT >= 26) {
            if (i11 < 0 || i11 > 5) {
                i11 = 3;
            }
            NotificationChannel notificationChannelM23248a = C6402c.m23248a(str, str2, i11);
            if (!this.sound) {
                notificationChannelM23248a.setSound(null, null);
            }
            if (z11) {
                notificationChannelM23248a.enableVibration(true);
                notificationChannelM23248a.setVibrationPattern(new long[]{100, 200, 300, 400, 500});
            } else {
                notificationChannelM23248a.enableVibration(false);
            }
            ((NotificationManager) context.getSystemService("notification")).createNotificationChannel(notificationChannelM23248a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.core.app.NotificationCompat$Builder, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.lang.reflect.AccessibleObject, java.lang.reflect.Method] */
    public Notification build() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (this.channelId == null) {
            this.channelId = "chat";
        }
        if (this.channelName == null) {
            this.channelName = ChatSearchBean.SOURCE_NAME_MESSAGE;
        }
        createNotificationChannel(this.appContext, this.vibrate, this.channelId, this.channelName, this.channelLevel);
        boolean z11 = this.sound;
        boolean z12 = this.vibrate;
        ?? r32 = z12 ? 2 : z11;
        if (z11 && z12) {
            r32 = -1;
        }
        ?? builder = new NotificationCompat.Builder(this.appContext);
        try {
            ?? declaredMethod = NotificationCompat.Builder.class.getDeclaredMethod("setChannelId", String.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(builder, this.channelId);
        } catch (Exception unused) {
        }
        builder.setSmallIcon(this.smallIcon);
        if (!this.sound) {
            builder.setSound(null);
        }
        if (r32 != 0) {
            builder.setDefaults(r32);
        }
        SoftReference<Bitmap> softReference = this.iconBitmapRef;
        if (softReference != null && softReference.get() != null) {
            builder.setLargeIcon(this.iconBitmapRef.get());
        }
        int i11 = this.badgeNum;
        if (i11 > 0) {
            builder.setNumber(i11);
        }
        builder.setTicker(this.ticker).setPriority(this.channelLevel - 3).setVisibility(1).setAutoCancel(this.autoCancel).setContentTitle(this.title).setContentText(this.content).setContentIntent(this.pendingIntent).setWhen(System.currentTimeMillis());
        EMNotificationDefaultStyle eMNotificationDefaultStyle = this.style;
        if (eMNotificationDefaultStyle instanceof EMNotificationBigTextStyle) {
            builder.setStyle(new NotificationCompat.BigTextStyle().bigText(((EMNotificationBigTextStyle) eMNotificationDefaultStyle).getBigTxt()));
        } else if (eMNotificationDefaultStyle instanceof EMNotificationBigPicStyle) {
            builder.setStyle(new NotificationCompat.BigPictureStyle().bigPicture(((EMNotificationBigPicStyle) eMNotificationDefaultStyle).getBigPic()));
        }
        PendingIntent pendingIntent = this.fullScreenIntent;
        if (pendingIntent != null) {
            builder.setFullScreenIntent(pendingIntent, true);
        }
        if (this.vibrate) {
            builder.setVibrate(new long[]{100, 200, 300, 400, 500});
        } else {
            builder.setVibrate(null);
        }
        Notification notificationBuild = builder.build();
        builder.setPublicVersion(notificationBuild);
        return notificationBuild;
    }

    public EMNotificationBuilder setAutoCancel(boolean z11) {
        this.autoCancel = z11;
        return this;
    }

    public EMNotificationBuilder setBadgeNum(int i11) {
        this.badgeNum = i11;
        return this;
    }

    public EMNotificationBuilder setContent(String str) {
        this.content = str;
        return this;
    }

    public EMNotificationBuilder setFullScreenIntent(PendingIntent pendingIntent) {
        this.fullScreenIntent = pendingIntent;
        return this;
    }

    public EMNotificationBuilder setLevel(int i11) {
        this.channelLevel = i11;
        return this;
    }

    public EMNotificationBuilder setPendingIntent(PendingIntent pendingIntent) {
        this.pendingIntent = pendingIntent;
        return this;
    }

    public EMNotificationBuilder setSmallIcon(@IdRes int i11) {
        this.smallIcon = i11;
        return this;
    }

    public EMNotificationBuilder setSound(boolean z11) {
        this.sound = z11;
        return this;
    }

    public EMNotificationBuilder setStyle(EMNotificationDefaultStyle eMNotificationDefaultStyle) {
        this.style = eMNotificationDefaultStyle;
        return this;
    }

    public EMNotificationBuilder setTicker(String str) {
        this.ticker = str;
        return this;
    }

    public EMNotificationBuilder setTitle(String str) {
        this.title = str;
        return this;
    }

    public EMNotificationBuilder setVibrate(boolean z11) {
        this.vibrate = z11;
        return this;
    }

    public EMNotificationBuilder(Context context) {
        if (context != null) {
            this.appContext = context.getApplicationContext();
            return;
        }
        throw new IllegalArgumentException("context cannot is null");
    }

    public EMNotificationBuilder setChannelId(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.channelId = str;
        }
        return this;
    }

    public EMNotificationBuilder setChannelName(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.channelName = str;
        }
        return this;
    }

    public EMNotificationBuilder setIcon(Bitmap bitmap) {
        if (bitmap != null) {
            this.iconBitmapRef = new SoftReference<>(bitmap);
        }
        return this;
    }
}
