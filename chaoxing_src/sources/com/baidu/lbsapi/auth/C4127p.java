package com.baidu.lbsapi.auth;

import android.os.Handler;
import android.os.Looper;

/* renamed from: com.baidu.lbsapi.auth.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4127p extends Thread {

    /* renamed from: a */
    Handler f8627a;

    /* renamed from: b */
    private Object f8628b;

    /* renamed from: c */
    private boolean f8629c;

    public C4127p() {
        this.f8627a = null;
        this.f8628b = new Object();
        this.f8629c = false;
    }

    public C4127p(String str) {
        super(str);
        this.f8627a = null;
        this.f8628b = new Object();
        this.f8629c = false;
    }

    /* renamed from: a */
    public void m9466a() {
        if (C4113b.f8587a) {
            C4113b.m9427a("Looper thread quit()");
        }
        Handler handler = this.f8627a;
        if (handler == null || handler.getLooper() == null) {
            return;
        }
        this.f8627a.getLooper().quit();
    }

    /* renamed from: b */
    public void m9467b() {
        synchronized (this.f8628b) {
            try {
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
            if (!this.f8629c) {
                this.f8628b.wait();
            }
        }
    }

    /* renamed from: c */
    public void m9468c() {
        synchronized (this.f8628b) {
            this.f8629c = true;
            this.f8628b.notifyAll();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Looper.prepare();
        this.f8627a = new Handler();
        if (C4113b.f8587a) {
            C4113b.m9427a("new Handler() finish!!");
        }
        Looper.loop();
        if (C4113b.f8587a) {
            C4113b.m9427a("LooperThread run() thread id:" + String.valueOf(Thread.currentThread().getId()));
        }
    }
}
