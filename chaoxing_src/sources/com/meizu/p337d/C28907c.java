package com.meizu.p337d;

import android.content.Context;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.d.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28907c {

    /* renamed from: a */
    private static String f108771a;

    /* renamed from: b */
    private static String f108772b;

    /* renamed from: a */
    public static String m115553a(Context context) {
        if (!TextUtils.isEmpty(f108771a)) {
            return f108771a;
        }
        try {
            f108771a = (String) Class.forName("com.meizu.cloud.utils.AppDeviceUtils").getDeclaredMethod("getId", Context.class).invoke(null, context);
        } catch (Exception e11) {
            DebugLogger.m115483e("DeviceUtils", "getDeviceId error " + e11.getMessage());
            f108771a = "";
        }
        if (f108771a == null) {
            f108771a = "";
        }
        return f108771a;
    }

    /* renamed from: b */
    public static String m115554b(Context context) {
        if (!TextUtils.isEmpty(f108772b)) {
            return f108772b;
        }
        try {
            f108772b = (String) Class.forName("com.meizu.cloud.utils.AppDeviceUtils").getDeclaredMethod("getFdId", Context.class).invoke(null, context);
        } catch (Exception e11) {
            DebugLogger.m115483e("DeviceUtils", "getFdId error " + e11.getMessage());
            f108772b = "";
        }
        if (f108772b == null) {
            f108772b = "";
        }
        return f108772b;
    }
}
