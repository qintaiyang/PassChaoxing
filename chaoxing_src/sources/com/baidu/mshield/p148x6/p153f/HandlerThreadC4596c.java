package com.baidu.mshield.p148x6.p153f;

import android.os.Handler;
import android.os.HandlerThread;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.f.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class HandlerThreadC4596c extends HandlerThread {

    /* renamed from: a */
    public static volatile HandlerThreadC4596c f12791a;

    /* renamed from: b */
    public static Handler f12792b;

    public HandlerThreadC4596c() {
        super("BackgroundThread", 10);
    }

    /* renamed from: a */
    public static void m12662a() {
        if (f12791a == null) {
            f12791a = new HandlerThreadC4596c();
            f12791a.start();
            f12792b = new Handler(f12791a.getLooper());
        }
    }

    /* renamed from: b */
    public static Handler m12663b() {
        Handler handler;
        try {
            synchronized (HandlerThreadC4596c.class) {
                m12662a();
                handler = f12792b;
            }
            return handler;
        } catch (Throwable th) {
            C4599f.m12685b(th);
            return f12792b;
        }
    }
}
