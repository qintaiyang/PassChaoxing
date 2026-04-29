package com.baidu.xclient.gdid.p173j;

import android.os.Handler;
import android.os.HandlerThread;

/* renamed from: com.baidu.xclient.gdid.j.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class HandlerThreadC4858b extends HandlerThread {

    /* renamed from: a */
    public static HandlerThreadC4858b f13763a;

    /* renamed from: b */
    public static Handler f13764b;

    /* renamed from: a */
    public static HandlerThreadC4858b m13841a() {
        HandlerThreadC4858b handlerThreadC4858b;
        synchronized (HandlerThreadC4858b.class) {
            m13843c();
            handlerThreadC4858b = f13763a;
        }
        return handlerThreadC4858b;
    }

    public HandlerThreadC4858b() {
        super("BackgroundThread", 10);
    }

    /* renamed from: b */
    public static Handler m13842b() {
        Handler handler;
        synchronized (HandlerThreadC4858b.class) {
            m13843c();
            handler = f13764b;
        }
        return handler;
    }

    /* renamed from: c */
    public static void m13843c() {
        if (f13763a == null) {
            HandlerThreadC4858b handlerThreadC4858b = new HandlerThreadC4858b();
            f13763a = handlerThreadC4858b;
            handlerThreadC4858b.start();
            f13764b = new Handler(f13763a.getLooper());
        }
    }

    /* renamed from: a */
    public void m13844a(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        try {
            m13842b().post(runnable);
        } catch (Throwable th) {
            C4860d.m13849a(th);
        }
    }
}
