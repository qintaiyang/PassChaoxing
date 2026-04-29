package com.tencent.open.utils;

import android.app.Activity;
import android.content.pm.ActivityInfo;
import android.content.res.TypedArray;
import android.os.Build;
import com.tencent.open.log.SLog;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.open.utils.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30414b {
    /* renamed from: c */
    private static boolean m123188c(Activity activity) {
        Throwable th2;
        boolean zBooleanValue;
        Method method;
        try {
            TypedArray typedArrayObtainStyledAttributes = activity.obtainStyledAttributes((int[]) Class.forName("com.android.internal.R$styleable").getField("Window").get(null));
            method = ActivityInfo.class.getMethod("isTranslucentOrFloating", TypedArray.class);
            method.setAccessible(true);
            zBooleanValue = ((Boolean) method.invoke(null, typedArrayObtainStyledAttributes)).booleanValue();
        } catch (Throwable th3) {
            th2 = th3;
            zBooleanValue = false;
        }
        try {
            method.setAccessible(false);
            return zBooleanValue;
        } catch (Throwable th4) {
            th2 = th4;
            SLog.m123117e("ActivityFixUtils", "isTranslucentOrFloating exception", th2);
            return zBooleanValue;
        }
    }

    /* renamed from: d */
    private static boolean m123189d(Activity activity) {
        try {
            Field declaredField = Activity.class.getDeclaredField("mActivityInfo");
            declaredField.setAccessible(true);
            ((ActivityInfo) declaredField.get(activity)).screenOrientation = -1;
            declaredField.setAccessible(false);
            return true;
        } catch (Throwable th2) {
            SLog.m123117e("ActivityFixUtils", "fixOrientation exception", th2);
            return false;
        }
    }

    /* renamed from: a */
    public static void m123186a(Activity activity) {
        if (Build.VERSION.SDK_INT == 26 && m123188c(activity)) {
            SLog.m123118i("ActivityFixUtils", "onCreate fixOrientation when Oreo, result = " + m123189d(activity));
        }
    }

    /* renamed from: b */
    public static boolean m123187b(Activity activity) {
        if (Build.VERSION.SDK_INT != 26 || !m123188c(activity)) {
            return false;
        }
        SLog.m123118i("ActivityFixUtils", "avoid calling setRequestedOrientation when Oreo.");
        return true;
    }
}
