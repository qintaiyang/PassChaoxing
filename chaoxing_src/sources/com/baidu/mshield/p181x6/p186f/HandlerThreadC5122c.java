package com.baidu.mshield.p181x6.p186f;

import android.os.Handler;
import android.os.HandlerThread;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.f.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class HandlerThreadC5122c extends HandlerThread {

    /* renamed from: a */
    public static volatile HandlerThreadC5122c f14518a;

    /* renamed from: b */
    public static Handler f14519b;

    public HandlerThreadC5122c() {
        super("BackgroundThread", 10);
    }

    /* renamed from: a */
    public static void m15943a() {
        if (f14518a == null) {
            f14518a = new HandlerThreadC5122c();
            f14518a.start();
            f14519b = new Handler(f14518a.getLooper());
        }
    }

    /* renamed from: b */
    public static Handler m15944b() {
        Handler handler;
        try {
            synchronized (HandlerThreadC5122c.class) {
                m15943a();
                handler = f14519b;
            }
            return handler;
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
            return f14519b;
        }
    }
}
