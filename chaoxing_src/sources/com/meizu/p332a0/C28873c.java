package com.meizu.p332a0;

import android.app.Notification;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.notification.PushNotificationBuilder;
import com.meizu.cloud.pushsdk.notification.model.AppIconSetting;
import com.meizu.cloud.pushsdk.util.MzSystemUtils;
import com.meizu.p373z.AbstractC29055a;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.meizu.a0.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28873c extends AbstractC29055a {
    public C28873c(Context context, PushNotificationBuilder pushNotificationBuilder) {
        super(context, pushNotificationBuilder);
    }

    @Override // com.meizu.p373z.AbstractC29055a
    /* renamed from: b */
    public void mo115425b(Notification.Builder builder, MessageV3 messageV3) throws PackageManager.NameNotFoundException {
        AppIconSetting appIconSetting;
        Bitmap bitmapM116512a;
        String str;
        if ((!MzSystemUtils.isInternational() || MzSystemUtils.isMeizuAndFlyme()) && (appIconSetting = messageV3.getAppIconSetting()) != null) {
            if (appIconSetting.isDefaultLargeIcon()) {
                PushNotificationBuilder pushNotificationBuilder = this.f109399b;
                if (pushNotificationBuilder != null && pushNotificationBuilder.getLargeIcon() != 0) {
                    bitmapM116512a = NBSBitmapFactoryInstrumentation.decodeResource(this.f109398a.getResources(), this.f109399b.getLargeIcon());
                    str = "set largeIcon by resource id";
                } else {
                    PushNotificationBuilder pushNotificationBuilder2 = this.f109399b;
                    if (pushNotificationBuilder2 != null && pushNotificationBuilder2.getAppLargeIcon() != null) {
                        bitmapM116512a = this.f109399b.getAppLargeIcon();
                        str = "set largeIcon by bitmap provided by user setting";
                    } else {
                        bitmapM116512a = m116512a(this.f109398a, messageV3.getUploadDataPackageName());
                        str = "set largeIcon by package default large icon";
                    }
                }
                DebugLogger.m115485i("AbstractPushNotification", str);
                builder.setLargeIcon(bitmapM116512a);
                return;
            }
            if (Thread.currentThread() != this.f109398a.getMainLooper().getThread()) {
                Bitmap bitmapM116513a = m116513a(appIconSetting.getLargeIconUrl());
                if (bitmapM116513a != null) {
                    DebugLogger.m115485i("AbstractPushNotification", "On other Thread down load largeIcon image success");
                    builder.setLargeIcon(bitmapM116513a);
                } else {
                    builder.setLargeIcon(m116512a(this.f109398a, messageV3.getUploadDataPackageName()));
                }
            }
        }
    }
}
