package com.umeng.message.proguard;

import android.app.Activity;
import android.os.SystemClock;
import android.text.TextUtils;
import com.umeng.message.common.UPLog;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31087f extends AbstractC31098g {

    /* renamed from: e */
    public static final C31087f f119887e = new C31087f();

    /* renamed from: a */
    public ScheduledFuture f119888a;

    /* renamed from: b */
    public ScheduledFuture f119889b;

    /* renamed from: d */
    public final C31153l f119891d = new C31153l();

    /* renamed from: c */
    public final C31131j f119890c = new C31131j();

    /* renamed from: a */
    public final void m126716a() {
        if (this.f119891d.f120049i && !this.f119890c.f119986b) {
            ScheduledFuture scheduledFuture = this.f119888a;
            if (scheduledFuture == null || scheduledFuture.isDone() || scheduledFuture.isCancelled()) {
                C31265v1 c31265v1 = C31265v1.f120288h;
                long jElapsedRealtime = c31265v1.f120290b ? SystemClock.elapsedRealtime() - c31265v1.f120293e : 0L;
                long j11 = this.f119891d.f120043c;
                long j12 = 500;
                if (jElapsedRealtime < j11) {
                    long j13 = j11 - jElapsedRealtime;
                    if (j13 >= 500) {
                        j12 = j13;
                    }
                }
                this.f119888a = AbstractC31173m8.m126782b(new RunnableC31054c(this), j12, TimeUnit.MILLISECONDS);
                UPLog.m126627i("Pop", "trigger msg task delay:", Long.valueOf(j12));
            }
        }
    }

    /* renamed from: a */
    public final void m126718a(String str) {
        C31252u c31252u;
        Activity activity;
        WeakReference weakReference = AbstractC31175n.f120088b;
        if (weakReference != null && (activity = (Activity) weakReference.get()) != null && !activity.isFinishing()) {
            C30996a4 c30996a4 = AbstractC31175n.f120087a.f120225a;
            if ((c30996a4 != null && TextUtils.equals(str, c30996a4.f119684a.f120253a.getMsgId())) ? c30996a4.f119685b.isShown() : false) {
                AbstractC31175n.m126785a(activity);
            }
        }
        C31131j c31131j = this.f119890c;
        synchronized (c31131j.f119985a) {
            try {
                Iterator it = c31131j.f119985a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        c31252u = null;
                        break;
                    } else {
                        c31252u = (C31252u) it.next();
                        if (TextUtils.equals(str, c31252u.f120253a.getMsgId())) {
                        }
                    }
                }
            } finally {
            }
        }
        UPLog.m126627i("Pop", "recall", str, c31252u != null ? c31131j.m126753b(c31252u) : false ? "success" : "not exist");
    }

    /* renamed from: a */
    public final void m126717a(long j11) {
        if (j11 < 500) {
            j11 = 500;
        }
        ScheduledFuture scheduledFuture = this.f119889b;
        if (scheduledFuture != null && !scheduledFuture.isDone() && !scheduledFuture.isCancelled()) {
            scheduledFuture.cancel(false);
        }
        RunnableC31065d runnableC31065d = new RunnableC31065d(this);
        UPLog.m126627i("Pop", "check delay:", Long.valueOf(j11));
        this.f119889b = AbstractC31173m8.m126782b(runnableC31065d, j11, TimeUnit.MILLISECONDS);
    }
}
