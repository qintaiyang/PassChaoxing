package com.meizu.p373z;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.notification.PushNotificationBuilder;
import com.meizu.cloud.pushsdk.notification.model.styleenum.InnerStyleLayout;
import com.meizu.cloud.pushsdk.util.MinSdkChecker;
import com.meizu.p334b0.C28879c;
import com.meizu.p338d0.C28917c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.z.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C29056b extends C28879c {
    public C29056b(Context context, PushNotificationBuilder pushNotificationBuilder) {
        super(context, pushNotificationBuilder);
    }

    @Override // com.meizu.p373z.AbstractC29055a
    /* renamed from: a */
    public void mo115446a(Notification notification, MessageV3 messageV3, PendingIntent pendingIntent) {
        if (MinSdkChecker.isSupportNotificationBuild()) {
            Bitmap bitmapM116513a = m116513a(messageV3.getNotificationStyle().getBannerImageUrl());
            if (!m116515a() && bitmapM116513a != null) {
                RemoteViews remoteViews = new RemoteViews(this.f109398a.getPackageName(), C28917c.m115597l(this.f109398a));
                remoteViews.setImageViewBitmap(C28917c.m115594i(this.f109398a), bitmapM116513a);
                remoteViews.setViewVisibility(C28917c.m115595j(this.f109398a), 8);
                remoteViews.setViewVisibility(C28917c.m115594i(this.f109398a), 0);
                notification.contentView = remoteViews;
                if (messageV3.getNotificationStyle().getInnerStyle() == InnerStyleLayout.EXPANDABLE_PIC.getCode()) {
                    Bitmap bitmapM116513a2 = m116513a(messageV3.getNotificationStyle().getExpandableImageUrl());
                    if (!m116515a() && bitmapM116513a2 != null) {
                        RemoteViews remoteViews2 = new RemoteViews(this.f109398a.getPackageName(), C28917c.m115597l(this.f109398a));
                        remoteViews2.setImageViewBitmap(C28917c.m115595j(this.f109398a), bitmapM116513a2);
                        remoteViews2.setViewVisibility(C28917c.m115595j(this.f109398a), 0);
                        remoteViews2.setViewVisibility(C28917c.m115594i(this.f109398a), 8);
                        notification.bigContentView = remoteViews2;
                        if (messageV3.getAdvertisementOption() != null && !TextUtils.isEmpty(messageV3.getAdvertisementOption().getAdInstallPackage())) {
                            remoteViews2.setViewVisibility(C28917c.m115596k(this.f109398a), 0);
                            remoteViews2.setOnClickPendingIntent(C28917c.m115596k(this.f109398a), pendingIntent);
                        }
                    }
                }
            }
        }
    }
}
