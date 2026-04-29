package com.meizu.p334b0;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.notification.PushNotificationBuilder;
import com.meizu.cloud.pushsdk.util.MinSdkChecker;
import com.meizu.p338d0.C28917c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.b0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28877a extends C28879c {
    public C28877a(Context context, PushNotificationBuilder pushNotificationBuilder) {
        super(context, pushNotificationBuilder);
    }

    /* renamed from: b */
    private void m115445b(RemoteViews remoteViews, MessageV3 messageV3) {
        Bitmap bitmapM116513a;
        if (messageV3.getNotificationStyle() != null && !m116515a()) {
            if (!TextUtils.isEmpty(messageV3.getNotificationStyle().getExpandableImageUrl()) && (bitmapM116513a = m116513a(messageV3.getNotificationStyle().getExpandableImageUrl())) != null) {
                remoteViews.setViewVisibility(C28917c.m115587b(this.f109398a), 0);
                remoteViews.setImageViewBitmap(C28917c.m115587b(this.f109398a), bitmapM116513a);
            } else {
                remoteViews.setViewVisibility(C28917c.m115587b(this.f109398a), 8);
            }
        }
    }

    @Override // com.meizu.p373z.AbstractC29055a
    /* renamed from: a */
    public void mo115446a(Notification notification, MessageV3 messageV3, PendingIntent pendingIntent) {
        if (MinSdkChecker.isSupportNotificationBuild()) {
            RemoteViews remoteViews = new RemoteViews(this.f109398a.getPackageName(), C28917c.m115592g(this.f109398a));
            remoteViews.setTextViewText(C28917c.m115591f(this.f109398a), messageV3.getTitle());
            remoteViews.setTextViewText(C28917c.m115588c(this.f109398a), messageV3.getContent());
            remoteViews.setLong(C28917c.m115589d(this.f109398a), "setTime", System.currentTimeMillis());
            m115447a(remoteViews, messageV3);
            m115445b(remoteViews, messageV3);
            notification.bigContentView = remoteViews;
        }
    }
}
