package com.umeng.message.proguard;

import android.text.TextUtils;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.q8 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31217q8 {
    /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object m126801a(String str, String str2, Class[] clsArr, Object[] objArr) {
        Method declaredMethod;
        Class<?> cls;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            if (contextClassLoader == null) {
                contextClassLoader = AbstractC31217q8.class.getClassLoader();
            }
            try {
                try {
                    cls = Class.forName(str, true, contextClassLoader);
                } catch (Throwable unused) {
                    cls = null;
                }
            } catch (Throwable unused2) {
                cls = Class.forName(str, true, AbstractC31217q8.class.getClassLoader());
            }
            if (cls != null) {
                try {
                    declaredMethod = cls.getDeclaredMethod(str2, clsArr);
                } catch (Throwable th2) {
                    C31295x9.f120368d.mo2399w(AbstractC31242t0.m126821a("Reflect"), AbstractC31242t0.m126822a("getMethod failed, cls:", str, " method:", str2, " msg:", th2.getMessage()));
                }
            }
        } else {
            declaredMethod = null;
        }
        if (declaredMethod == null) {
            return null;
        }
        try {
            if (!declaredMethod.isAccessible()) {
                declaredMethod.setAccessible(true);
            }
            return declaredMethod.invoke(null, objArr);
        } catch (Throwable th3) {
            C31295x9.f120368d.mo2399w(AbstractC31242t0.m126821a("Reflect"), AbstractC31242t0.m126822a("invoke failed:", th3.getMessage()));
            return null;
        }
    }
}
