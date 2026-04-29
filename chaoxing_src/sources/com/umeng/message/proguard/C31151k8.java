package com.umeng.message.proguard;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.SystemClock;
import com.baidu.mapapi.UIMsg;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.k8 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31151k8 extends AbstractC31096f8 {

    /* renamed from: b */
    public boolean f120034b = false;

    /* renamed from: c */
    public final /* synthetic */ C31152k9 f120035c;

    /* renamed from: d */
    public final /* synthetic */ C31119h9 f120036d;

    /* renamed from: e */
    public final /* synthetic */ boolean f120037e;

    /* renamed from: f */
    public final /* synthetic */ Bitmap f120038f;

    /* renamed from: g */
    public final /* synthetic */ long f120039g;

    /* renamed from: h */
    public final /* synthetic */ WeakReference f120040h;

    public C31151k8(C31152k9 c31152k9, C31119h9 c31119h9, boolean z11, Bitmap bitmap, long j11, WeakReference weakReference) {
        this.f120035c = c31152k9;
        this.f120036d = c31119h9;
        this.f120037e = z11;
        this.f120038f = bitmap;
        this.f120039g = j11;
        this.f120040h = weakReference;
    }

    @Override // com.umeng.message.proguard.AbstractC31096f8
    /* renamed from: a */
    public final void mo126728a() {
        if (this.f120034b) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Banner"), AbstractC31242t0.m126822a("already called show."));
            C31166m1 c31166m1 = this.f119907a;
            if (c31166m1 != null) {
                c31166m1.mo126699a(UIMsg.m_AppUI.V_WM_PERMCHECK, "already called show.");
                return;
            }
            return;
        }
        try {
            if (this.f120037e) {
                AbstractC31082e5.m126712a(new C31086e9(this.f120036d, this.f120038f), this.f120039g, this);
                return;
            }
            if (SystemClock.elapsedRealtime() - this.f120035c.f119918e <= Math.max(5000, this.f120036d.f119945b.optInt("imp_jg", 5000))) {
                WeakReference weakReference = this.f120040h;
                Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
                if (activity != null && !activity.isFinishing()) {
                    AbstractC31082e5.m126713b(activity, new C31086e9(this.f120036d, this.f120038f), this.f120039g, this);
                    return;
                }
                C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Banner"), AbstractC31242t0.m126822a("activity has finished skip."));
                C31132j0 c31132j0M126755a = C31132j0.m126755a();
                C31119h9 c31119h9 = this.f120036d;
                c31132j0M126755a.getClass();
                AbstractC31172m7.m126776b(new RunnableC31127i6(c31119h9, 2005));
                return;
            }
            try {
                this.f120036d.f119945b.put("exposed_timeout", true);
            } catch (Exception unused) {
            }
            C31132j0 c31132j0M126755a2 = C31132j0.m126755a();
            C31119h9 c31119h92 = this.f120036d;
            c31132j0M126755a2.getClass();
            AbstractC31172m7.m126776b(new RunnableC31127i6(c31119h92, UIMsg.m_AppUI.MSG_APP_VERSION_COMMEND_NAV_MODULE));
            String str = "expose invalid! timeout config:" + Math.max(5000, this.f120036d.f119945b.optInt("imp_jg", 5000));
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Banner"), AbstractC31242t0.m126822a(str));
            C31166m1 c31166m12 = this.f119907a;
            if (c31166m12 != null) {
                c31166m12.mo126699a(UIMsg.m_AppUI.V_WM_PERMCHECK, str);
            }
        } catch (Throwable th2) {
            try {
                C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Banner"), AbstractC31242t0.m126822a("ad show error:", th2.getMessage()));
            } finally {
                this.f120034b = true;
            }
        }
    }
}
