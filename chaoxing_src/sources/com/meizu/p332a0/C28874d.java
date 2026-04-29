package com.meizu.p332a0;

import android.app.Notification;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.handler.MessageV4;
import com.meizu.cloud.pushsdk.notification.PushNotificationBuilder;
import com.meizu.cloud.pushsdk.util.MinSdkChecker;
import com.meizu.cloud.pushsdk.util.MzSystemUtils;
import com.meizu.p338d0.C28915a;
import com.meizu.p338d0.C28919e;
import com.meizu.p352k0.C28967b;
import com.meizu.p363q.C29008a;
import com.meizu.p364q0.C29009a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.a0.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28874d extends C28873c {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.meizu.a0.d$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f108720a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(String str) {
            this.f108720a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            for (File file : C28915a.m115573b(this.f108720a, String.valueOf(System.currentTimeMillis() - 86400000))) {
                C28915a.m115571a(file.getPath());
                DebugLogger.m115485i("AbstractPushNotification", "Delete file directory " + file.getName() + "\n");
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public C28874d(Context context, PushNotificationBuilder pushNotificationBuilder) {
        super(context, pushNotificationBuilder);
    }

    @Override // com.meizu.p373z.AbstractC29055a
    /* renamed from: a */
    public void mo115426a(Notification notification, MessageV3 messageV3) {
        super.mo115426a(notification, messageV3);
        MessageV4 messageV4 = MessageV4.parse(messageV3);
        if (messageV4.getActVideoSetting() == null) {
            DebugLogger.m115483e("AbstractPushNotification", "only wifi can download act");
            return;
        }
        if (messageV4.getActVideoSetting().isWifiDisplay() && !C29009a.m116106b(this.f109398a)) {
            DebugLogger.m115483e("AbstractPushNotification", "only wifi can download act");
            return;
        }
        String str = MzSystemUtils.getDocumentsPath(this.f109398a) + "/pushSdkAct/" + messageV3.getUploadDataPackageName();
        String strValueOf = String.valueOf(System.currentTimeMillis());
        String actUrl = messageV4.getActVideoSetting().getActUrl();
        if (!TextUtils.isEmpty(actUrl) && C29008a.m116100a(actUrl, str, strValueOf).m116209a().m116182b().m116264c()) {
            DebugLogger.m115485i("AbstractPushNotification", "down load " + actUrl + " success");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            String str2 = File.separator;
            sb2.append(str2);
            sb2.append("ACT-");
            sb2.append(strValueOf);
            String string = sb2.toString();
            boolean zM115605b = new C28919e(str + str2 + strValueOf, string).m115605b();
            StringBuilder sb3 = new StringBuilder();
            sb3.append("zip file ");
            sb3.append(zM115605b);
            DebugLogger.m115485i("AbstractPushNotification", sb3.toString());
            if (zM115605b) {
                Bundle bundle = new Bundle();
                bundle.putString("path", string);
                Bundle bundle2 = new Bundle();
                bundle2.putBundle("big", bundle);
                if (MinSdkChecker.isSupportVideoNotification()) {
                    notification.extras.putBundle("flyme.active", bundle2);
                }
            }
        }
        C28967b.m115883a(new a(str));
    }

    @Override // com.meizu.p373z.AbstractC29055a
    /* renamed from: c */
    public void mo115424c(Notification.Builder builder, MessageV3 messageV3) {
        if (MinSdkChecker.isSupportNotificationBuild()) {
            Notification.BigTextStyle bigTextStyle = new Notification.BigTextStyle();
            bigTextStyle.setBigContentTitle(messageV3.getTitle());
            bigTextStyle.bigText(messageV3.getNotificationStyle().getExpandableText());
            builder.setStyle(bigTextStyle);
        }
    }
}
