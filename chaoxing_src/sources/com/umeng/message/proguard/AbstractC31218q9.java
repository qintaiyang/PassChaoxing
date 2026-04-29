package com.umeng.message.proguard;

import android.text.TextUtils;
import com.umeng.message.common.UPLog;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.q9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31218q9 {
    /* renamed from: a */
    public static Object m126803a(String str, String str2, Class[] clsArr, Object obj, Object[] objArr) {
        Method declaredMethod;
        Class clsM126802a;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (clsM126802a = m126802a(str)) == null) {
            declaredMethod = null;
        } else {
            try {
                declaredMethod = clsM126802a.getDeclaredMethod(str2, clsArr);
            } catch (Throwable th2) {
                UPLog.m126629w("Reflect", "getMethod failed, cls:", str, "method:", str2, "msg:", th2.getMessage());
            }
        }
        if (declaredMethod == null) {
            return null;
        }
        try {
            if (!declaredMethod.isAccessible()) {
                declaredMethod.setAccessible(true);
            }
            return declaredMethod.invoke(obj, objArr);
        } catch (Throwable th3) {
            UPLog.m126629w("Reflect", "invoke failed:", th3.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static Field m126805a(String str, String str2) {
        Class clsM126802a;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (clsM126802a = m126802a(str)) == null) {
            return null;
        }
        try {
            return clsM126802a.getField(str2);
        } catch (Throwable th2) {
            UPLog.m126629w("Reflect", "getField failed, cls:", str, "field:", str2, "msg:", th2.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static Object m126804a(Field field, Object obj) {
        if (field == null) {
            return null;
        }
        try {
            if (!field.isAccessible()) {
                field.setAccessible(true);
            }
            return field.get(obj);
        } catch (Throwable th2) {
            UPLog.m126626e("Reflect", "getFieldValue failed:", th2.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static Class m126802a(String str) {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        if (contextClassLoader == null) {
            contextClassLoader = AbstractC31218q9.class.getClassLoader();
        }
        try {
            try {
                return Class.forName(str, true, contextClassLoader);
            } catch (Throwable unused) {
                return Class.forName(str, true, AbstractC31218q9.class.getClassLoader());
            }
        } catch (Throwable unused2) {
            return null;
        }
    }
}
