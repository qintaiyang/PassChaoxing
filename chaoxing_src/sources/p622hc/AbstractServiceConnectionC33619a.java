package p622hc;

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
/* renamed from: hc.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractServiceConnectionC33619a implements ServiceConnection {

    /* renamed from: f */
    public static final String f128437f = "AbsServiceProvider";

    /* renamed from: a */
    public volatile boolean f128438a;

    /* renamed from: b */
    public Context f128439b;

    /* renamed from: c */
    public final Lock f128440c;

    /* renamed from: d */
    public final Condition f128441d;

    /* renamed from: e */
    public final long f128442e;

    /* renamed from: h */
    public abstract String mo135940h();

    /* renamed from: f */
    public void m135938f(Context context) {
        if (this.f128438a) {
            return;
        }
        this.f128439b = context.getApplicationContext();
        C6335d.m22919d().mo22910v("AbsServiceProvider", "bridge " + this.f128439b);
        Intent intent = new Intent();
        intent.setAction(mo135940h());
        intent.setPackage(context.getPackageName());
        C6335d.m22919d().mo22910v("AbsServiceProvider", "bridge " + mo135940h());
        this.f128439b.bindService(intent, this, 1);
    }

    public boolean isReady() {
        return this.f128438a;
    }

    public AbstractServiceConnectionC33619a() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f128440c = reentrantLock;
        this.f128441d = reentrantLock.newCondition();
        this.f128442e = 5000L;
    }

    /* renamed from: d */
    public boolean m135936d() {
        C6335d.m22919d().mo22910v("AbsServiceProvider", "awaitForReady");
        return m135937e(5000L);
    }

    /* renamed from: e */
    public boolean m135937e(long timeoutMillis) {
        C6335d.m22919d().mo22910v("AbsServiceProvider", "awaitForReady");
        long nanos = TimeUnit.MILLISECONDS.toNanos(timeoutMillis);
        if (!this.f128438a) {
            C6335d.m22919d().mo22910v("AbsServiceProvider", "awaitForReady !bound");
            try {
                this.f128440c.lock();
                while (!this.f128438a) {
                    if (nanos > 0) {
                        try {
                            nanos = this.f128441d.awaitNanos(nanos);
                        } catch (InterruptedException unused) {
                        }
                    }
                    return false;
                }
                return true;
            } finally {
                this.f128440c.unlock();
            }
        }
        return true;
    }

    /* renamed from: g */
    public void m135939g() {
        C6335d.m22919d().mo22910v("AbsServiceProvider", "destroy ");
        if (this.f128438a) {
            C6335d.m22919d().mo22910v("AbsServiceProvider", "destroy bound");
            this.f128439b.unbindService(this);
            this.f128438a = false;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName className, IBinder service) {
        C6335d.m22919d().mo22910v("AbsServiceProvider", "onServiceConnected");
        this.f128438a = true;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName arg0) {
        C6335d.m22919d().mo22910v("AbsServiceProvider", "onServiceDisconnected");
        this.f128438a = false;
    }
}
