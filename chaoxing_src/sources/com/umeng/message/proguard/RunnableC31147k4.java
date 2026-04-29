package com.umeng.message.proguard;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.message.common.UPLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.k4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31147k4 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Context f120027a;

    /* renamed from: b */
    public final /* synthetic */ int f120028b;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31147k4(int i11, Context context) {
        this.f120027a = context;
        this.f120028b = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String type;
        ComponentName component;
        NBSRunnableInstrumentation.preRunMethod(this);
        Boolean bool = AbstractC31150k7.f120031a;
        if (bool == null || bool.booleanValue()) {
            try {
                Uri uri = Uri.parse("content://com.huawei.android.launcher.settings/badge/");
                try {
                    type = this.f120027a.getContentResolver().getType(uri);
                } catch (Throwable unused) {
                    type = null;
                }
                if (TextUtils.isEmpty(type)) {
                    uri = Uri.parse("content://com.hihonor.android.launcher.settings/badge/");
                    type = this.f120027a.getContentResolver().getType(uri);
                }
                if (type == null) {
                    AbstractC31150k7.f120031a = Boolean.FALSE;
                } else {
                    Context context = this.f120027a;
                    Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
                    if (launchIntentForPackage != null) {
                        component = launchIntentForPackage.getComponent();
                    } else {
                        component = null;
                    }
                    if (component == null) {
                        AbstractC31150k7.f120031a = Boolean.FALSE;
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putString("package", component.getPackageName());
                        bundle.putString("class", component.getClassName());
                        bundle.putInt("badgenumber", this.f120028b);
                        this.f120027a.getContentResolver().call(uri, "change_badge", (String) null, bundle);
                        UPLog.m126627i("Badge", "hw setBadgeNum:", Integer.valueOf(this.f120028b));
                        AbstractC31150k7.f120031a = Boolean.TRUE;
                    }
                }
            } catch (Throwable unused2) {
                AbstractC31150k7.f120031a = Boolean.FALSE;
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
