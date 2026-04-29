package com.umeng.analytics.pro;

import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.cm */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30797cm {
    /* renamed from: a */
    public static InterfaceC30796cl m125478a(Class<? extends InterfaceC30796cl> cls, int i11) {
        try {
            return (InterfaceC30796cl) cls.getMethod("findByValue", Integer.TYPE).invoke(null, Integer.valueOf(i11));
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }
}
