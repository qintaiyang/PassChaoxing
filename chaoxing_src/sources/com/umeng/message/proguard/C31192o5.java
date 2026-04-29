package com.umeng.message.proguard;

import android.R;
import android.app.Activity;
import android.view.ViewGroup;
import android.view.Window;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.o5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31192o5 extends AbstractC31062c7 {

    /* renamed from: a */
    public final C31190o3 f120121a;

    @Override // com.umeng.message.proguard.AbstractC31062c7
    /* renamed from: a */
    public final String mo126687a() {
        return "fi";
    }

    @Override // com.umeng.message.proguard.AbstractC31062c7
    /* renamed from: d */
    public final void mo126692d(Activity activity) {
        try {
            if (this.f120121a.f120116a != null) {
                activity.getWindow().getDecorView().post(new RunnableC31191o4(this, activity));
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.umeng.message.proguard.AbstractC31062c7
    /* renamed from: e */
    public final void mo126693e(Activity activity) {
        Window window;
        ViewGroup viewGroup;
        try {
            C31193o6 c31193o6 = this.f120121a.f120116a;
            if (c31193o6 == null || c31193o6 == null) {
                return;
            }
            if (activity != null) {
                try {
                    window = activity.getWindow();
                } catch (Throwable unused) {
                }
                viewGroup = window == null ? null : (ViewGroup) window.getDecorView().findViewById(R.id.content);
            }
            if (viewGroup != null && c31193o6.getParent() == viewGroup) {
                ((ViewGroup) c31193o6.getParent()).removeView(c31193o6);
                C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("FloatingIcon"), AbstractC31242t0.m126822a("onHidden"));
            }
        } catch (Throwable unused2) {
        }
    }

    public C31192o5(C31190o3 c31190o3) {
        this.f120121a = c31190o3;
    }
}
