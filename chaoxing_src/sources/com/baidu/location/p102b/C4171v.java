package com.baidu.location.p102b;

import android.os.HandlerThread;

/* renamed from: com.baidu.location.b.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4171v {

    /* renamed from: a */
    private static HandlerThread f9365a;

    /* renamed from: a */
    public static synchronized HandlerThread m9887a() {
        try {
            if (f9365a == null) {
                try {
                    HandlerThread handlerThread = new HandlerThread("ServiceStartArguments", 10);
                    f9365a = handlerThread;
                    handlerThread.start();
                } catch (Throwable th) {
                    th.printStackTrace();
                    f9365a = null;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f9365a;
    }
}
