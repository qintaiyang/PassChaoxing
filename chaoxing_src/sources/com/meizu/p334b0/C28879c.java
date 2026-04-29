package com.meizu.p334b0;

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.notification.PushNotificationBuilder;
import com.meizu.cloud.pushsdk.util.MinSdkChecker;
import com.meizu.p338d0.C28917c;
import com.meizu.p373z.AbstractC29055a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.b0.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28879c extends AbstractC29055a {
    @Override // com.meizu.p373z.AbstractC29055a
    /* renamed from: a */
    public void mo115426a(Notification notification, MessageV3 messageV3) {
        if (MinSdkChecker.isSupportNotificationBuild()) {
            RemoteViews remoteViews = new RemoteViews(this.f109398a.getPackageName(), C28917c.m115592g(this.f109398a));
            remoteViews.setTextViewText(C28917c.m115591f(this.f109398a), messageV3.getTitle());
            remoteViews.setTextViewText(C28917c.m115588c(this.f109398a), messageV3.getContent());
            remoteViews.setLong(C28917c.m115589d(this.f109398a), "setTime", System.currentTimeMillis());
            m115447a(remoteViews, messageV3);
            remoteViews.setViewVisibility(C28917c.m115587b(this.f109398a), 8);
            remoteViews.setViewVisibility(C28917c.m115586a(this.f109398a), 8);
            notification.contentView = remoteViews;
        }
    }

    /* renamed from: a */
    public void m115447a(RemoteViews remoteViews, MessageV3 messageV3) {
        Bitmap bitmapM116513a;
        if (messageV3.getAppIconSetting() == null || m116515a() || messageV3.getAppIconSetting().isDefaultLargeIcon() || (bitmapM116513a = m116513a(messageV3.getAppIconSetting().getLargeIconUrl())) == null) {
            remoteViews.setImageViewBitmap(C28917c.m115590e(this.f109398a), m116512a(this.f109398a, messageV3.getUploadDataPackageName()));
        } else {
            remoteViews.setImageViewBitmap(C28917c.m115590e(this.f109398a), bitmapM116513a);
        }
    }

    public C28879c(Context context, PushNotificationBuilder pushNotificationBuilder) {
        super(context, pushNotificationBuilder);
    }
}
