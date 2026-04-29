package com.ksyun.media.streamer.util;

import android.content.Context;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.streamer.util.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C28420a {

    /* renamed from: a */
    private static Context f108093a;

    /* renamed from: a */
    public static Context m114520a() {
        if (f108093a == null) {
            synchronized (C28420a.class) {
                if (f108093a == null) {
                    try {
                        Class<?> cls = Class.forName("android.app.ActivityThread");
                        Object objInvoke = cls.getMethod("currentActivityThread", null).invoke(cls, null);
                        f108093a = (Context) objInvoke.getClass().getMethod("getApplication", null).invoke(objInvoke, null);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
            }
        }
        return f108093a;
    }
}
