package com.xiaomi.mipush.sdk;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31968ds;
import com.xiaomi.push.C31969dt;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@TargetApi(14)
/* renamed from: com.xiaomi.mipush.sdk.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31843a implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private Set<String> f121797a = new HashSet();

    /* renamed from: a */
    public static void m128354a(Context context) {
        m128353a((Application) context.getApplicationContext());
    }

    /* renamed from: a */
    private static void m128353a(Application application) {
        application.registerActivityLifecycleCallbacks(new C31843a());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        try {
            Intent intent = activity.getIntent();
            if (intent != null) {
                String stringExtra = intent.getStringExtra("messageId");
                int intExtra = intent.getIntExtra("eventMessageType", -1);
                if (!TextUtils.isEmpty(stringExtra) && intExtra > 0 && !this.f121797a.contains(stringExtra)) {
                    this.f121797a.add(stringExtra);
                    if (intExtra == 3000) {
                        C31969dt.m129410a(activity.getApplicationContext()).m129416a(activity.getPackageName(), C31968ds.m129403a(intExtra), stringExtra, 3008, null);
                    } else if (intExtra == 1000) {
                        C31969dt.m129410a(activity.getApplicationContext()).m129416a(activity.getPackageName(), C31968ds.m129403a(intExtra), stringExtra, 1008, null);
                    }
                }
            }
        } catch (Throwable th2) {
            AbstractC31818b.m128241d("An error occurred in onActivityResumed method: " + th2);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
