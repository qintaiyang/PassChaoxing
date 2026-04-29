package com.chaoxing.mobile.common;

import android.app.Activity;
import android.content.Intent;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.content.ContextCompat;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.common.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10879a {
    /* renamed from: a */
    public static void m41480a(Activity activity, Intent intent) {
        if (!activity.isFinishing()) {
            ContextCompat.startActivity(activity, intent, ActivityOptionsCompat.makeCustomAnimation(activity, C8207R.anim.slide_in_right, C8207R.anim.fake_anim).toBundle());
        }
    }
}
