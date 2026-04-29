package com.huawei.hms.common.internal;

import android.app.Activity;
import android.content.Intent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class DialogRedirectImpl extends DialogRedirect {

    /* renamed from: a */
    private final Activity f102825a;

    /* renamed from: b */
    private final int f102826b;

    /* renamed from: c */
    private final Intent f102827c;

    @Override // com.huawei.hms.common.internal.DialogRedirect
    public final void redirect() {
        Activity activity;
        Intent intent = this.f102827c;
        if (intent == null || (activity = this.f102825a) == null) {
            return;
        }
        activity.startActivityForResult(intent, this.f102826b);
    }

    public DialogRedirectImpl(Intent intent, Activity activity, int i11) {
        this.f102827c = intent;
        this.f102825a = activity;
        this.f102826b = i11;
    }
}
