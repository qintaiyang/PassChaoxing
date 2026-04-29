package com.chaoxing.core;

import android.app.Activity;
import android.app.ActivityGroup;
import android.view.View;
import com.chaoxing.core.util.C6774c;
import com.chaoxing.core.util.C6780i;
import com.chaoxing.core.util.C6783l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.core.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ActivityGroupC6757a extends ActivityGroup {
    /* renamed from: a */
    public boolean m24564a() {
        return true;
    }

    /* renamed from: b */
    public <T extends View> T m24565b(int i11) {
        return (T) C6783l.m24760j(this, i11);
    }

    @Override // android.app.Activity
    public void finishFromChild(Activity child) {
        if (m24564a()) {
            super.finishFromChild(child);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        Activity currentActivity = getLocalActivityManager().getCurrentActivity();
        if (currentActivity != null) {
            currentActivity.onBackPressed();
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        float fM24673a = C6774c.m24673a(this);
        if (fM24673a >= 0.0f) {
            C6780i.m24698c(this, fM24673a);
        }
    }
}
