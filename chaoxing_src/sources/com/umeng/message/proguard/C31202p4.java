package com.umeng.message.proguard;

import android.content.res.Configuration;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.p4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31202p4 extends AbstractC31213q4 {

    /* renamed from: l */
    public final /* synthetic */ DialogC31211q2 f120139l;

    /* renamed from: m */
    public final /* synthetic */ C31119h9 f120140m;

    /* renamed from: n */
    public final /* synthetic */ C31199p1 f120141n;

    public C31202p4(DialogC31211q2 dialogC31211q2, C31119h9 c31119h9, C31199p1 c31199p1) {
        this.f120139l = dialogC31211q2;
        this.f120140m = c31119h9;
        this.f120141n = c31199p1;
    }

    @Override // com.umeng.message.proguard.AbstractC31213q4
    /* renamed from: a */
    public final void mo126794a(Configuration configuration) {
        int i11;
        DialogC31211q2 dialogC31211q2 = this.f120139l;
        int i12 = dialogC31211q2.f120165e;
        if (i12 == -1 || (i11 = configuration.orientation) == i12) {
            return;
        }
        dialogC31211q2.f120165e = i11;
        try {
            AbstractC31110h0 abstractC31110h0 = dialogC31211q2.f120163c.f119926b;
            if (abstractC31110h0 != null) {
                abstractC31110h0.mo126740f();
            }
            AbstractC31110h0 abstractC31110h02 = dialogC31211q2.f120163c.f119926b;
            dialogC31211q2.f120164d.getLayoutParams().width = (abstractC31110h02 != null ? abstractC31110h02.mo126737b() : null).getLayoutParams().width;
            dialogC31211q2.f120164d.requestLayout();
            dialogC31211q2.f120164d.invalidate();
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Interstitial"), AbstractC31242t0.m126822a("onConfigurationChanged:", th2.getMessage()));
        }
    }

    @Override // com.umeng.message.proguard.AbstractC31213q4
    /* renamed from: b */
    public final void mo126704b() {
        C31214q5 c31214q5 = this.f120139l.f120161a;
        if (c31214q5 != null) {
            c31214q5.post(new RunnableC31201p3(this));
        }
    }

    @Override // com.umeng.message.proguard.AbstractC31213q4
    /* renamed from: c */
    public final void mo126705c() {
    }
}
