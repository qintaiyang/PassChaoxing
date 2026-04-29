package com.heytap.mcssdk.p297b;

import android.annotation.TargetApi;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.chaoxing.android.media.audioplayer.p210ui.C6402c;
import com.heytap.mcssdk.C27098R;
import com.heytap.mcssdk.utils.C27125e;
import com.heytap.mcssdk.utils.C27126f;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* renamed from: com.heytap.mcssdk.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27103a {

    /* renamed from: a */
    public static final String f102033a = "Heytap PUSH";

    /* renamed from: b */
    private static final String f102034b = "System Default Channel";

    /* renamed from: c */
    private static final int f102035c = 3;

    /* renamed from: a */
    public void m109099a(final Context context) {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        C27126f.m109208a(new Runnable() { // from class: com.heytap.mcssdk.b.a.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C27125e.m109202c().m109206a()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                String string = context.getString(C27098R.string.system_default_channel);
                if (TextUtils.isEmpty(string)) {
                    string = C27103a.f102034b;
                }
                C27125e.m109202c().m109205a(C27103a.this.m109097a(context, C27103a.f102033a, string, 3));
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(26)
    /* renamed from: a */
    public boolean m109097a(Context context, String str, String str2, int i11) {
        NotificationManager notificationManager;
        if (context == null || (notificationManager = (NotificationManager) context.getSystemService("notification")) == null) {
            return false;
        }
        notificationManager.createNotificationChannel(C6402c.m23248a(str, str2, i11));
        return true;
    }
}
