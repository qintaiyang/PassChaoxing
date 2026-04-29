package com.networkbench.agent.impl.webview;

import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.webview.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29735k {
    /* renamed from: a */
    public static Object m120310a(Field field, Object obj) throws SecurityException {
        if (field == null) {
            return null;
        }
        field.setAccessible(true);
        try {
            return field.get(obj);
        } catch (ThreadDeath e11) {
            throw e11;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static Field m120311a(Class<?> cls, Class<?> cls2, boolean z11) throws SecurityException {
        Field[] declaredFields = cls.getDeclaredFields();
        Field field = null;
        for (int i11 = 0; i11 < declaredFields.length; i11++) {
            if (cls2.isAssignableFrom(declaredFields[i11].getType())) {
                field = declaredFields[i11];
            }
        }
        if (field == null) {
            return field;
        }
        field.setAccessible(true);
        return field;
    }
}
