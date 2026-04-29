package com.umeng.message.proguard;

import android.util.Log;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.d9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31075d9 extends AbstractC31213q4 {

    /* renamed from: l */
    public final /* synthetic */ long f119857l;

    /* renamed from: m */
    public final /* synthetic */ C31089f1 f119858m;

    /* renamed from: n */
    public final /* synthetic */ C31119h9 f119859n;

    /* renamed from: o */
    public final /* synthetic */ C31151k8 f119860o;

    /* renamed from: p */
    public final /* synthetic */ C31085e8 f119861p;

    public C31075d9(long j11, C31089f1 c31089f1, C31119h9 c31119h9, C31151k8 c31151k8, C31085e8 c31085e8) {
        this.f119857l = j11;
        this.f119858m = c31089f1;
        this.f119859n = c31119h9;
        this.f119860o = c31151k8;
        this.f119861p = c31085e8;
    }

    @Override // com.umeng.message.proguard.AbstractC31213q4
    /* renamed from: b */
    public final void mo126704b() {
        this.f119858m.f119895c.post(new RunnableC31074d8(this));
    }

    @Override // com.umeng.message.proguard.AbstractC31213q4
    /* renamed from: c */
    public final void mo126705c() {
        C31063c8 c31063c8 = C31063c8.f119840g;
        c31063c8.m126696b().f119839a.remove(this.f119861p);
    }

    @Override // com.umeng.message.proguard.AbstractC31213q4
    /* renamed from: d */
    public final void mo126706d() {
        AbstractC31082e5.m126708a();
    }

    @Override // com.umeng.message.proguard.AbstractC31213q4
    /* renamed from: e */
    public final void mo126707e() {
        ScheduledFuture scheduledFutureSchedule;
        AbstractC31082e5.m126708a();
        long jM126796a = this.f119857l - m126796a();
        if (jM126796a < 0) {
            jM126796a = 0;
        }
        try {
            scheduledFutureSchedule = AbstractC31172m7.m126774a().schedule(AbstractC31082e5.f119879d, jM126796a, TimeUnit.MILLISECONDS);
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Executor"), AbstractC31242t0.m126822a(Log.getStackTraceString(th2)));
            scheduledFutureSchedule = null;
        }
        AbstractC31082e5.f119881f = scheduledFutureSchedule;
    }
}
