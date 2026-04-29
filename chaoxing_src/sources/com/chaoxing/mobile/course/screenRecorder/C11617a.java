package com.chaoxing.mobile.course.screenRecorder;

import android.app.Activity;
import android.util.DisplayMetrics;
import android.view.Display;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.screenRecorder.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11617a {

    /* renamed from: a */
    public static int f39838a;

    /* renamed from: b */
    public static int f39839b;

    /* renamed from: c */
    public static int f39840c;

    /* renamed from: a */
    public static int m44756a() {
        return f39840c;
    }

    /* renamed from: b */
    public static int m44757b() {
        return f39839b;
    }

    /* renamed from: c */
    public static int m44758c() {
        return f39838a;
    }

    /* renamed from: d */
    public static void m44759d(Activity activity) {
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        f39838a = Math.min(displayMetrics.widthPixels, 1080);
        f39839b = Math.min(displayMetrics.heightPixels, 1920);
        f39840c = displayMetrics.densityDpi;
    }
}
