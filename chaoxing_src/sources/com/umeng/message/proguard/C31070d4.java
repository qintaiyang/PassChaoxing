package com.umeng.message.proguard;

import android.app.Activity;
import android.util.Log;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.d4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31070d4 extends AbstractC31062c7 {

    /* renamed from: b */
    public static final C31070d4 f119853b = new C31070d4();

    /* renamed from: a */
    public volatile ScheduledFuture f119854a;

    @Override // com.umeng.message.proguard.AbstractC31062c7
    /* renamed from: a */
    public final String mo126687a() {
        return "at";
    }

    @Override // com.umeng.message.proguard.AbstractC31062c7
    /* renamed from: c */
    public final void mo126691c(Activity activity) {
        try {
            m126701f(activity);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: f */
    public final void m126701f(Activity activity) throws NumberFormatException {
        boolean z11;
        ScheduledFuture scheduledFutureSchedule;
        C31118h8 c31118h8M126746b = C31118h8.m126746b();
        try {
            z11 = Boolean.parseBoolean(C31240s9.m126818a(c31118h8M126746b.f119942a.m126820a("auto"), String.valueOf(false)));
        } catch (Exception unused) {
            z11 = false;
        }
        if (!z11) {
            return;
        }
        ScheduledFuture scheduledFuture = this.f119854a;
        if (scheduledFuture != null && !scheduledFuture.isDone() && !scheduledFuture.isCancelled()) {
            scheduledFuture.cancel(false);
        }
        CallableC31069d3 callableC31069d3 = new CallableC31069d3(this, c31118h8M126746b, activity.getClass());
        long j11 = 7;
        try {
            j11 = Long.parseLong(C31240s9.m126818a(c31118h8M126746b.f119942a.m126820a("delay"), String.valueOf(7L)));
        } catch (Exception unused2) {
        }
        try {
            scheduledFutureSchedule = AbstractC31172m7.m126774a().schedule(callableC31069d3, Math.max(j11, 5L), TimeUnit.SECONDS);
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Executor"), AbstractC31242t0.m126822a(Log.getStackTraceString(th2)));
            scheduledFutureSchedule = null;
        }
        this.f119854a = scheduledFutureSchedule;
    }
}
