package com.tencent.open.p451b;

import android.content.Context;
import android.text.TextUtils;
import android.view.WindowManager;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.open.b.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30392d {

    /* renamed from: a */
    private static String f115686a;

    /* renamed from: b */
    private static String f115687b;

    /* renamed from: a */
    public static String m123073a(Context context) {
        if (!TextUtils.isEmpty(f115686a)) {
            return f115686a;
        }
        if (context == null) {
            return "";
        }
        f115686a = "";
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            f115686a = windowManager.getDefaultDisplay().getWidth() + "x" + windowManager.getDefaultDisplay().getHeight();
        }
        return f115686a;
    }

    /* renamed from: a */
    public static String m123072a() {
        return Locale.getDefault().getLanguage();
    }
}
