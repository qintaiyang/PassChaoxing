package com.chaoxing.download.book;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.chaoxing.android.log.C6335d;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.download.book.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractServiceConnectionC6847a implements ServiceConnection {

    /* renamed from: f */
    public static final String f21442f = "AbsServiceProvider";

    /* renamed from: a */
    public volatile boolean f21443a;

    /* renamed from: b */
    public Context f21444b;

    /* renamed from: c */
    public final Lock f21445c;

    /* renamed from: d */
    public final Condition f21446d;

    /* renamed from: e */
    public final long f21447e;

    /* renamed from: e */
    public abstract String mo25043e();

    /* renamed from: c */
    public void m25063c(Context context) {
        if (this.f21443a) {
            return;
        }
        this.f21444b = context.getApplicationContext();
        C6335d.m22919d().mo22910v("AbsServiceProvider", "bridge " + this.f21444b);
        Intent intent = new Intent();
        intent.setAction(mo25043e());
        intent.setPackage(context.getPackageName());
        C6335d.m22919d().mo22910v("AbsServiceProvider", "bridge " + mo25043e());
        this.f21444b.bindService(intent, this, 1);
    }

    /* renamed from: f */
    public boolean m25064f() {
        return this.f21443a;
    }

    public AbstractServiceConnectionC6847a() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f21445c = reentrantLock;
        this.f21446d = reentrantLock.newCondition();
        this.f21447e = 5000L;
    }

    /* renamed from: a */
    public boolean m25061a() {
        C6335d.m22919d().mo22910v("AbsServiceProvider", "awaitForReady");
        return m25062b(5000L);
    }

    /* renamed from: b */
    public boolean m25062b(long timeoutMillis) {
        C6335d.m22919d().mo22910v("AbsServiceProvider", "awaitForReady");
        long nanos = TimeUnit.MILLISECONDS.toNanos(timeoutMillis);
        if (!this.f21443a) {
            C6335d.m22919d().mo22910v("AbsServiceProvider", "awaitForReady !bound");
            try {
                this.f21445c.lock();
                while (!this.f21443a) {
                    if (nanos > 0) {
                        try {
                            nanos = this.f21446d.awaitNanos(nanos);
                        } catch (InterruptedException unused) {
                        }
                    }
                    return false;
                }
                return true;
            } finally {
                this.f21445c.unlock();
            }
        }
        return true;
    }

    /* renamed from: d */
    public void mo25042d() {
        C6335d.m22919d().mo22910v("AbsServiceProvider", "destroy ");
        if (this.f21443a) {
            C6335d.m22919d().mo22910v("AbsServiceProvider", "destroy bound");
            this.f21444b.unbindService(this);
            this.f21443a = false;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName className, IBinder service) {
        C6335d.m22919d().mo22910v("AbsServiceProvider", "onServiceConnected");
        this.f21443a = true;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName arg0) {
        C6335d.m22919d().mo22910v("AbsServiceProvider", "onServiceDisconnected");
        this.f21443a = false;
    }
}
