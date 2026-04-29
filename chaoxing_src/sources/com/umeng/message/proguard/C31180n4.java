package com.umeng.message.proguard;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.SystemClock;
import com.baidu.mapapi.UIMsg;
import com.rongkecloud.chat.RKCloudChatErrorCode;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.n4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31180n4 extends AbstractC31096f8 {

    /* renamed from: b */
    public boolean f120094b = false;

    /* renamed from: c */
    public final /* synthetic */ C31119h9 f120095c;

    /* renamed from: d */
    public final /* synthetic */ Bitmap f120096d;

    /* renamed from: e */
    public final /* synthetic */ AtomicReference f120097e;

    /* renamed from: f */
    public final /* synthetic */ C31187o0 f120098f;

    public C31180n4(C31187o0 c31187o0, C31119h9 c31119h9, Bitmap bitmap, AtomicReference atomicReference) {
        this.f120098f = c31187o0;
        this.f120095c = c31119h9;
        this.f120096d = bitmap;
        this.f120097e = atomicReference;
    }

    @Override // com.umeng.message.proguard.AbstractC31096f8
    /* renamed from: a */
    public final void mo126728a() {
        Activity activityM126695a;
        if (this.f120094b) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("FloatingIcon"), AbstractC31242t0.m126822a("already called show."));
            C31166m1 c31166m1 = this.f119907a;
            if (c31166m1 != null) {
                c31166m1.mo126699a(UIMsg.m_AppUI.V_WM_PERMCHECK, "already called show.");
                return;
            }
            return;
        }
        try {
            if (this.f120098f.f119914a.f119900c) {
                C31063c8 c31063c8 = C31063c8.f119840g;
                if (!c31063c8.f119842b) {
                    C31132j0 c31132j0M126755a = C31132j0.m126755a();
                    C31119h9 c31119h9 = this.f120095c;
                    c31132j0M126755a.getClass();
                    AbstractC31172m7.m126776b(new RunnableC31127i6(c31119h9, 2020));
                    return;
                }
                activityM126695a = c31063c8.m126695a();
                if (activityM126695a != null && !activityM126695a.isFinishing()) {
                    if (C31118h8.m126746b().m126748a(activityM126695a.getClass())) {
                        C31132j0 c31132j0M126755a2 = C31132j0.m126755a();
                        C31119h9 c31119h92 = this.f120095c;
                        c31132j0M126755a2.getClass();
                        AbstractC31172m7.m126776b(new RunnableC31127i6(c31119h92, RKCloudChatErrorCode.CHAT_GROUP_USER_NOT_EXIST));
                        C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("FloatingIcon"), AbstractC31242t0.m126822a("current activity not allow show ad:", activityM126695a.getClass().getName()));
                        return;
                    }
                }
                C31132j0 c31132j0M126755a3 = C31132j0.m126755a();
                C31119h9 c31119h93 = this.f120095c;
                c31132j0M126755a3.getClass();
                AbstractC31172m7.m126776b(new RunnableC31127i6(c31119h93, RKCloudChatErrorCode.CHAT_GROUP_NOT_EXIST));
                return;
            }
            activityM126695a = null;
            if (SystemClock.elapsedRealtime() - this.f120098f.f119918e > Math.max(5000, this.f120095c.f119945b.optInt("imp_jg", 5000))) {
                try {
                    this.f120095c.f119945b.put("exposed_timeout", true);
                } catch (Exception unused) {
                }
                C31132j0 c31132j0M126755a4 = C31132j0.m126755a();
                C31119h9 c31119h94 = this.f120095c;
                c31132j0M126755a4.getClass();
                AbstractC31172m7.m126776b(new RunnableC31127i6(c31119h94, RKCloudChatErrorCode.CHAT_GROUP_COUNT_EXCEED_LIMIT));
                String str = "expose invalid timeout config:" + Math.max(5000, this.f120095c.f119945b.optInt("imp_jg", 5000));
                C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("FloatingIcon"), AbstractC31242t0.m126822a(str));
                C31166m1 c31166m12 = this.f119907a;
                if (c31166m12 != null) {
                    c31166m12.mo126699a(UIMsg.m_AppUI.V_WM_PERMCHECK, str);
                }
                return;
            }
            if (activityM126695a == null) {
                C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("FloatingIcon"), AbstractC31242t0.m126822a("activity has finished skip."));
                C31132j0 c31132j0M126755a5 = C31132j0.m126755a();
                C31119h9 c31119h95 = this.f120095c;
                c31132j0M126755a5.getClass();
                AbstractC31172m7.m126776b(new RunnableC31127i6(c31119h95, RKCloudChatErrorCode.CHAT_GROUP_NOT_EXIST));
                return;
            }
            if (!activityM126695a.isFinishing()) {
                C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("FloatingIcon"), AbstractC31242t0.m126822a("current activity not match request activity."));
                activityM126695a.getWindow().getDecorView().post(new RunnableC31178n2(this, activityM126695a));
                return;
            }
            C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("FloatingIcon"), AbstractC31242t0.m126822a("activity has finished skip."));
            C31132j0 c31132j0M126755a6 = C31132j0.m126755a();
            C31119h9 c31119h96 = this.f120095c;
            c31132j0M126755a6.getClass();
            AbstractC31172m7.m126776b(new RunnableC31127i6(c31119h96, RKCloudChatErrorCode.CHAT_GROUP_NOT_EXIST));
        } catch (Throwable th2) {
            try {
                C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("FloatingIcon"), AbstractC31242t0.m126822a("ad show error:", th2.getMessage()));
            } finally {
                this.f120094b = true;
            }
        }
    }
}
