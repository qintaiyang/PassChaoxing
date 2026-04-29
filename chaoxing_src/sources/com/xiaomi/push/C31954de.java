package com.xiaomi.push;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.de */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31954de implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private Context f122305a;

    /* renamed from: a */
    private String f122306a;

    /* renamed from: b */
    private String f122307b;

    /* renamed from: a */
    private void m129161a(String str) {
        C32044gn c32044gn = new C32044gn();
        c32044gn.m129902a(str);
        c32044gn.m129900a(System.currentTimeMillis());
        c32044gn.m129901a(EnumC32038gh.ActivityActiveTimeStamp);
        AbstractC31961dl.m129178a(this.f122305a, c32044gn);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (TextUtils.isEmpty(this.f122307b)) {
            this.f122307b = activity.getLocalClassName();
        }
        this.f122306a = String.valueOf(System.currentTimeMillis() / 1000);
    }

    public C31954de(Context context, String str) {
        this.f122305a = context;
        this.f122306a = str;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        String localClassName = activity.getLocalClassName();
        if (!TextUtils.isEmpty(this.f122306a) && !TextUtils.isEmpty(localClassName)) {
            this.f122307b = "";
            if (!TextUtils.isEmpty("") && !TextUtils.equals(this.f122307b, localClassName)) {
                this.f122306a = "";
                return;
            }
            m129161a(this.f122305a.getPackageName() + "|" + localClassName + Constants.COLON_SEPARATOR + this.f122306a + "," + String.valueOf(System.currentTimeMillis() / 1000));
            this.f122306a = "";
            this.f122307b = "";
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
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
