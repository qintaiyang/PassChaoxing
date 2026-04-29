package com.bun.miitmdid;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;

/* renamed from: com.bun.miitmdid.q0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5613q0 {
    /* renamed from: a */
    public static boolean m18462a(Activity activity, @NonNull String str) {
        return ActivityCompat.shouldShowRequestPermissionRationale(activity, str);
    }

    /* renamed from: a */
    public static native boolean m18463a(Context context, String... strArr);

    /* renamed from: a */
    public static native boolean m18464a(int[] iArr);
}
