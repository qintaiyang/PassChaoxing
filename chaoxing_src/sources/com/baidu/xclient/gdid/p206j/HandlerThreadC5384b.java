package com.baidu.xclient.gdid.p206j;

import android.os.Handler;
import android.os.HandlerThread;

/* renamed from: com.baidu.xclient.gdid.j.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class HandlerThreadC5384b extends HandlerThread {

    /* renamed from: a */
    public static HandlerThreadC5384b f15490a;

    /* renamed from: b */
    public static Handler f15491b;

    /* renamed from: a */
    public static HandlerThreadC5384b m17122a() {
        HandlerThreadC5384b handlerThreadC5384b;
        synchronized (HandlerThreadC5384b.class) {
            m17124c();
            handlerThreadC5384b = f15490a;
        }
        return handlerThreadC5384b;
    }

    public HandlerThreadC5384b() {
        super("BackgroundThread", 10);
    }

    /* renamed from: b */
    public static Handler m17123b() {
        Handler handler;
        synchronized (HandlerThreadC5384b.class) {
            m17124c();
            handler = f15491b;
        }
        return handler;
    }

    /* renamed from: c */
    public static void m17124c() {
        if (f15490a == null) {
            HandlerThreadC5384b handlerThreadC5384b = new HandlerThreadC5384b();
            f15490a = handlerThreadC5384b;
            handlerThreadC5384b.start();
            f15491b = new Handler(f15490a.getLooper());
        }
    }

    /* renamed from: a */
    public void m17125a(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        try {
            m17123b().post(runnable);
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
        }
    }
}
