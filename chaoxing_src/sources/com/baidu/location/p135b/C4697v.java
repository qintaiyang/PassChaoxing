package com.baidu.location.p135b;

import android.os.HandlerThread;

/* renamed from: com.baidu.location.b.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4697v {

    /* renamed from: a */
    private static HandlerThread f11092a;

    /* renamed from: a */
    public static synchronized HandlerThread m13168a() {
        try {
            if (f11092a == null) {
                try {
                    HandlerThread handlerThread = new HandlerThread("ServiceStartArguments", 10);
                    f11092a = handlerThread;
                    handlerThread.start();
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    f11092a = null;
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
        return f11092a;
    }
}
