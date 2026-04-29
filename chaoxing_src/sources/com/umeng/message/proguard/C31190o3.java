package com.umeng.message.proguard;

import android.R;
import android.app.Activity;
import android.view.ViewGroup;
import android.view.Window;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.o3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31190o3 {

    /* renamed from: a */
    public C31193o6 f120116a;

    /* renamed from: b */
    public C31185n9 f120117b;

    /* renamed from: c */
    public C31192o5 f120118c;

    /* renamed from: a */
    public final void m126792a(Activity activity) {
        Window window;
        ViewGroup viewGroup;
        C31193o6 c31193o6 = this.f120116a;
        if (c31193o6 == null) {
            return;
        }
        if (activity != null) {
            try {
                window = activity.getWindow();
            } catch (Throwable unused) {
            }
            viewGroup = window == null ? null : (ViewGroup) window.getDecorView().findViewById(R.id.content);
        }
        if (viewGroup == null || c31193o6.getParent() == viewGroup) {
            return;
        }
        if (c31193o6.getParent() != null) {
            ((ViewGroup) c31193o6.getParent()).removeView(c31193o6);
        }
        if (activity.isFinishing()) {
            C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("FloatingIcon"), AbstractC31242t0.m126822a("activity has finished skip."));
            return;
        }
        if (AbstractC31231s0.m126815a(activity)) {
            C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("FloatingIcon"), AbstractC31242t0.m126822a("activity window not match skipped."));
        } else {
            if (C31118h8.m126746b().m126748a(activity.getClass())) {
                return;
            }
            viewGroup.addView(c31193o6);
            C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("FloatingIcon"), AbstractC31242t0.m126822a("onShow"));
        }
    }
}
