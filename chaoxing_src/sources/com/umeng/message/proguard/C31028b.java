package com.umeng.message.proguard;

import com.umeng.message.MessageSharedPrefs;
import com.umeng.message.common.UPLog;
import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31028b {

    /* renamed from: a */
    public final /* synthetic */ MessageSharedPrefs f119769a;

    /* renamed from: b */
    public final /* synthetic */ RunnableC31054c f119770b;

    /* renamed from: a */
    public final void m126665a(C31252u c31252u, boolean z11) {
        if (!z11) {
            UPLog.m126627i("Pop", "trigger not show msgId:", c31252u.f120253a.getMsgId());
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f119769a.f119613b.m126874a("ia_last", 0L);
            C31087f c31087f = this.f119770b.f119825a;
            C31153l c31153l = c31087f.f119891d;
            long j11 = c31153l.f120041a;
            c31087f.m126717a(Math.max(c31153l.f120044d, j11) - (jCurrentTimeMillis < j11 ? jCurrentTimeMillis : 0L));
            return;
        }
        this.f119770b.f119825a.f119890c.m126753b(c31252u);
        C31286x0.m126872b(this.f119769a.f119613b.m126875a("ia_latest_ts"), String.valueOf(c31252u.f120253a.getMsgTime()));
        C31286x0.m126872b(this.f119769a.f119613b.m126875a("ia_last"), String.valueOf(System.currentTimeMillis()));
        int iM126617b = this.f119769a.m126617b() + 1;
        MessageSharedPrefs messageSharedPrefs = this.f119769a;
        Calendar calendar = Calendar.getInstance();
        C31286x0.m126872b(messageSharedPrefs.f119613b.m126875a("ia_times"), String.format(Locale.getDefault(), "%d.%d.%d", Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(6)), Integer.valueOf(iM126617b)));
        C31087f c31087f2 = this.f119770b.f119825a;
        if (c31087f2.f119890c.f119986b) {
            return;
        }
        C31153l c31153l2 = c31087f2.f119891d;
        c31087f2.m126717a(Math.max(c31153l2.f120044d, c31153l2.f120041a));
    }

    public C31028b(RunnableC31054c runnableC31054c, MessageSharedPrefs messageSharedPrefs) {
        this.f119770b = runnableC31054c;
        this.f119769a = messageSharedPrefs;
    }
}
