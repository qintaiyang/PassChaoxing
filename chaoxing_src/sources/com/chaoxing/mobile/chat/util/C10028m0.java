package com.chaoxing.mobile.chat.util;

import android.content.Context;
import android.os.Binder;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.util.m0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10028m0 {
    /* renamed from: a */
    public static boolean m38289a(Context context) throws NoSuchMethodException, SecurityException {
        Object systemService;
        try {
            systemService = context.getSystemService("appops");
        } catch (Exception unused) {
        }
        if (systemService == null) {
            return false;
        }
        Class<?> cls = systemService.getClass();
        Class<?> cls2 = Integer.TYPE;
        Method method = cls.getMethod("checkOp", cls2, cls2, String.class);
        if (method == null) {
            return false;
        }
        return ((Integer) method.invoke(systemService, 24, Integer.valueOf(Binder.getCallingUid()), context.getPackageName())).intValue() == 0;
    }
}
