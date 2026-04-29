package com.meizu.p334b0;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.notification.PushNotificationBuilder;
import com.meizu.cloud.pushsdk.util.MinSdkChecker;
import com.meizu.p338d0.C28917c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.b0.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28878b extends C28879c {
    public C28878b(Context context, PushNotificationBuilder pushNotificationBuilder) {
        super(context, pushNotificationBuilder);
    }

    @Override // com.meizu.p373z.AbstractC29055a
    /* renamed from: a */
    public void mo115446a(Notification notification, MessageV3 messageV3, PendingIntent pendingIntent) {
        if (MinSdkChecker.isSupportNotificationBuild()) {
            RemoteViews remoteViews = new RemoteViews(this.f109398a.getPackageName(), C28917c.m115593h(this.f109398a));
            remoteViews.setTextViewText(C28917c.m115591f(this.f109398a), messageV3.getTitle());
            remoteViews.setLong(C28917c.m115589d(this.f109398a), "setTime", System.currentTimeMillis());
            m115447a(remoteViews, messageV3);
            if (messageV3.getNotificationStyle() != null && !TextUtils.isEmpty(messageV3.getNotificationStyle().getExpandableText())) {
                remoteViews.setViewVisibility(C28917c.m115586a(this.f109398a), 0);
                remoteViews.setTextViewText(C28917c.m115586a(this.f109398a), messageV3.getNotificationStyle().getExpandableText());
            }
            notification.bigContentView = remoteViews;
        }
    }
}
