package com.baidu.mshield.p122b.p124b;

import android.content.Context;
import com.baidu.mshield.p121ac.C4500F;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.utility.C4540c;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.b.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4509a {
    /* renamed from: a */
    public static synchronized String m12004a(Context context) {
        Object objInvoke;
        Method declaredMethod;
        try {
            Method declaredMethod2 = C4500F.class.getDeclaredMethod("getInstance", null);
            declaredMethod2.setAccessible(true);
            objInvoke = declaredMethod2.invoke(null, null);
            declaredMethod = C4500F.class.getDeclaredMethod("gzd", Context.class);
            declaredMethod.setAccessible(true);
        } catch (Throwable th) {
            C4510a.m12009a(th);
            return "";
        }
        return (String) declaredMethod.invoke(objInvoke, context);
    }

    /* renamed from: b */
    public static String m12005b(Context context) {
        try {
            Method declaredMethod = C4540c.class.getDeclaredMethod("loadExternalDeviceId", Context.class);
            declaredMethod.setAccessible(true);
            return (String) declaredMethod.invoke(null, context);
        } catch (Throwable th) {
            C4510a.m12009a(th);
            return "";
        }
    }

    /* renamed from: c */
    public static String m12006c(Context context) {
        try {
            Method declaredMethod = C4540c.class.getDeclaredMethod("loadSettingDeviceId", Context.class);
            declaredMethod.setAccessible(true);
            return (String) declaredMethod.invoke(null, context);
        } catch (Throwable th) {
            C4510a.m12009a(th);
            return "";
        }
    }
}
