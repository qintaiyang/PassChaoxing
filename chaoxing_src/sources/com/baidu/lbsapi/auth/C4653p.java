package com.baidu.lbsapi.auth;

import android.os.Handler;
import android.os.Looper;

/* renamed from: com.baidu.lbsapi.auth.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4653p extends Thread {

    /* renamed from: a */
    Handler f10354a;

    /* renamed from: b */
    private Object f10355b;

    /* renamed from: c */
    private boolean f10356c;

    public C4653p() {
        this.f10354a = null;
        this.f10355b = new Object();
        this.f10356c = false;
    }

    public C4653p(String str) {
        super(str);
        this.f10354a = null;
        this.f10355b = new Object();
        this.f10356c = false;
    }

    /* renamed from: a */
    public void m12747a() {
        if (C4639b.f10314a) {
            C4639b.m12708a("Looper thread quit()");
        }
        Handler handler = this.f10354a;
        if (handler == null || handler.getLooper() == null) {
            return;
        }
        this.f10354a.getLooper().quit();
    }

    /* renamed from: b */
    public void m12748b() {
        synchronized (this.f10355b) {
            try {
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
            if (!this.f10356c) {
                this.f10355b.wait();
            }
        }
    }

    /* renamed from: c */
    public void m12749c() {
        synchronized (this.f10355b) {
            this.f10356c = true;
            this.f10355b.notifyAll();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Looper.prepare();
        this.f10354a = new Handler();
        if (C4639b.f10314a) {
            C4639b.m12708a("new Handler() finish!!");
        }
        Looper.loop();
        if (C4639b.f10314a) {
            C4639b.m12708a("LooperThread run() thread id:" + String.valueOf(Thread.currentThread().getId()));
        }
    }
}
