package com.hyphenate.push.platform;

import android.content.Context;
import com.hyphenate.push.EMPushConfig;
import com.hyphenate.push.EMPushType;
import com.hyphenate.push.PushListener;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.hyphenate.push.platform.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC28164a {

    /* renamed from: b */
    private static final String f105839b = "IPush";

    /* renamed from: a */
    private String f105840a;

    /* renamed from: a */
    public String m113199a() {
        return this.f105840a;
    }

    /* renamed from: a */
    public abstract String mo113200a(EMPushConfig eMPushConfig);

    /* renamed from: a */
    public abstract void mo113201a(Context context);

    /* renamed from: a */
    public abstract void mo113202a(Context context, EMPushConfig eMPushConfig, PushListener pushListener);

    /* renamed from: b */
    public abstract EMPushType mo113203b();

    /* renamed from: b */
    public void m113205b(Context context, EMPushConfig eMPushConfig, PushListener pushListener) {
        this.f105840a = mo113200a(eMPushConfig);
        mo113202a(context, eMPushConfig, pushListener);
    }

    /* renamed from: b */
    public void m113204b(Context context) {
        mo113201a(context);
    }
}
