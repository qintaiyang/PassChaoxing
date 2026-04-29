package com.baidu.mshield.p155b.p157b;

import android.content.Context;
import com.baidu.mshield.p154ac.C5026F;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.utility.C5066c;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.b.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5035a {
    /* renamed from: a */
    public static synchronized String m15285a(Context context) {
        Object objInvoke;
        Method declaredMethod;
        try {
            Method declaredMethod2 = C5026F.class.getDeclaredMethod("getInstance", null);
            declaredMethod2.setAccessible(true);
            objInvoke = declaredMethod2.invoke(null, null);
            declaredMethod = C5026F.class.getDeclaredMethod("gzd", Context.class);
            declaredMethod.setAccessible(true);
        } catch (Throwable th2) {
            C5036a.m15290a(th2);
            return "";
        }
        return (String) declaredMethod.invoke(objInvoke, context);
    }

    /* renamed from: b */
    public static String m15286b(Context context) {
        try {
            Method declaredMethod = C5066c.class.getDeclaredMethod("loadExternalDeviceId", Context.class);
            declaredMethod.setAccessible(true);
            return (String) declaredMethod.invoke(null, context);
        } catch (Throwable th2) {
            C5036a.m15290a(th2);
            return "";
        }
    }

    /* renamed from: c */
    public static String m15287c(Context context) {
        try {
            Method declaredMethod = C5066c.class.getDeclaredMethod("loadSettingDeviceId", Context.class);
            declaredMethod.setAccessible(true);
            return (String) declaredMethod.invoke(null, context);
        } catch (Throwable th2) {
            C5036a.m15290a(th2);
            return "";
        }
    }
}
