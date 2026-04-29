package com.umeng.message.api;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.umeng.message.entity.UMessage;
import com.umeng.message.proguard.AbstractC31175n;
import com.umeng.message.proguard.C31087f;
import com.umeng.message.proguard.C31265v1;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UPushInAppMessageHandler {
    public boolean canShowMessage(Context context, UMessage uMessage) {
        return true;
    }

    public View getView(Context context, UMessage uMessage, FrameLayout.LayoutParams layoutParams) {
        return null;
    }

    public boolean isOnlyShowLatestMessage() {
        return false;
    }

    public final void dismiss() {
        C31087f c31087f = C31087f.f119887e;
        WeakReference weakReference = C31265v1.f120288h.f120289a;
        Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
        c31087f.getClass();
        AbstractC31175n.m126785a(activity);
    }

    public void onMessageIgnored(Context context, UMessage uMessage) {
    }
}
