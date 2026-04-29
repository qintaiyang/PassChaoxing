package com.tencent.connect.p446b;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.connect.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30338a {
    /* renamed from: a */
    public static boolean m122919a(Activity activity) {
        ComponentName callingActivity;
        String packageName;
        if (activity == null || (callingActivity = activity.getCallingActivity()) == null || (packageName = callingActivity.getPackageName()) == null) {
            return true;
        }
        return !packageName.equals(activity.getPackageName());
    }

    /* renamed from: a */
    public static void m122918a(Intent intent) {
        if (intent != null) {
            intent.setFlags((~(67 | 128)) & intent.getFlags());
        }
    }
}
