package com.umeng.message.proguard;

import android.app.Activity;
import android.os.SystemClock;
import com.baidu.mapapi.UIMsg;
import com.baidu.platform.comapi.UIMsg;
import com.chaoxing.mobile.office.calendarview.CalendarPunchView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.p1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31199p1 extends AbstractC31096f8 {

    /* renamed from: b */
    public boolean f120133b = false;

    /* renamed from: c */
    public final /* synthetic */ C31119h9 f120134c;

    /* renamed from: d */
    public final /* synthetic */ C31107g8 f120135d;

    /* renamed from: e */
    public final /* synthetic */ C31207p9 f120136e;

    public C31199p1(C31207p9 c31207p9, C31119h9 c31119h9, C31107g8 c31107g8) {
        this.f120136e = c31207p9;
        this.f120134c = c31119h9;
        this.f120135d = c31107g8;
    }

    @Override // com.umeng.message.proguard.AbstractC31096f8
    /* renamed from: a */
    public final void mo126728a() {
        Activity activityM126695a;
        if (this.f120133b) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Interstitial"), AbstractC31242t0.m126822a("already called show."));
            C31166m1 c31166m1 = this.f119907a;
            if (c31166m1 != null) {
                c31166m1.mo126699a(UIMsg.m_AppUI.V_WM_PERMCHECK, "already called show.");
                return;
            }
            return;
        }
        try {
            if (this.f120136e.f119914a.f119900c) {
                C31063c8 c31063c8 = C31063c8.f119840g;
                if (!c31063c8.f119842b) {
                    C31132j0 c31132j0M126755a = C31132j0.m126755a();
                    C31119h9 c31119h9 = this.f120134c;
                    c31132j0M126755a.getClass();
                    AbstractC31172m7.m126776b(new RunnableC31127i6(c31119h9, 2014));
                    return;
                }
                activityM126695a = c31063c8.m126695a();
                if (activityM126695a != null && !activityM126695a.isFinishing()) {
                    if (C31118h8.m126746b().m126748a(activityM126695a.getClass())) {
                        C31132j0 c31132j0M126755a2 = C31132j0.m126755a();
                        C31119h9 c31119h92 = this.f120134c;
                        c31132j0M126755a2.getClass();
                        AbstractC31172m7.m126776b(new RunnableC31127i6(c31119h92, CalendarPunchView.f73522u));
                        C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Interstitial"), AbstractC31242t0.m126822a("current activity not allow show ad:", activityM126695a.getClass().getName()));
                        return;
                    }
                }
                C31132j0 c31132j0M126755a3 = C31132j0.m126755a();
                C31119h9 c31119h93 = this.f120134c;
                c31132j0M126755a3.getClass();
                AbstractC31172m7.m126776b(new RunnableC31127i6(c31119h93, UIMsg.MsgDefine.MSG_ONLINE_DOWNLOAD));
                return;
            }
            activityM126695a = null;
            if (SystemClock.elapsedRealtime() - this.f120136e.f119918e > Math.max(5000, this.f120134c.f119945b.optInt("imp_jg", 5000))) {
                try {
                    this.f120134c.f119945b.put("exposed_timeout", true);
                } catch (Exception unused) {
                }
                C31132j0 c31132j0M126755a4 = C31132j0.m126755a();
                C31119h9 c31119h94 = this.f120134c;
                c31132j0M126755a4.getClass();
                AbstractC31172m7.m126776b(new RunnableC31127i6(c31119h94, UIMsg.MsgDefine.MSG_ONLINE_UPDATA));
                String str = "expose invalid! timeout config:" + Math.max(5000, this.f120134c.f119945b.optInt("imp_jg", 5000));
                C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Interstitial"), AbstractC31242t0.m126822a(str));
                C31166m1 c31166m12 = this.f119907a;
                if (c31166m12 != null) {
                    c31166m12.mo126699a(UIMsg.m_AppUI.V_WM_PERMCHECK, str);
                }
                return;
            }
            if (activityM126695a == null) {
                C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Interstitial"), AbstractC31242t0.m126822a("activity has finished skip."));
                C31132j0 c31132j0M126755a5 = C31132j0.m126755a();
                C31119h9 c31119h95 = this.f120134c;
                c31132j0M126755a5.getClass();
                AbstractC31172m7.m126776b(new RunnableC31127i6(c31119h95, UIMsg.MsgDefine.MSG_ONLINE_DOWNLOAD));
                return;
            }
            if (!activityM126695a.isFinishing()) {
                activityM126695a.getWindow().getDecorView().post(new RunnableC31196o9(this, activityM126695a, this));
                return;
            }
            C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Interstitial"), AbstractC31242t0.m126822a("activity has finished skip."));
            C31132j0 c31132j0M126755a6 = C31132j0.m126755a();
            C31119h9 c31119h96 = this.f120134c;
            c31132j0M126755a6.getClass();
            AbstractC31172m7.m126776b(new RunnableC31127i6(c31119h96, UIMsg.MsgDefine.MSG_ONLINE_DOWNLOAD));
        } catch (Throwable th2) {
            try {
                C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Interstitial"), AbstractC31242t0.m126822a("show error:", th2.getMessage()));
            } finally {
                this.f120133b = true;
            }
        }
    }
}
