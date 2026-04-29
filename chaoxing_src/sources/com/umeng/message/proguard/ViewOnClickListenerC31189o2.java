package com.umeng.message.proguard;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.o2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ViewOnClickListenerC31189o2 implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ C31190o3 f120115a;

    public ViewOnClickListenerC31189o2(C31190o3 c31190o3) {
        this.f120115a = c31190o3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewGroup viewGroup;
        NBSActionInstrumentation.onClickEventEnter(view);
        C31185n9 c31185n9 = this.f120115a.f120117b;
        if (c31185n9 != null) {
            try {
                C31190o3 c31190o3 = c31185n9.f120106a;
                C31063c8 c31063c8 = C31063c8.f119840g;
                C31192o5 c31192o5 = c31190o3.f120118c;
                C31061c6 c31061c6M126696b = c31063c8.m126696b();
                if (c31192o5 == null) {
                    c31061c6M126696b.getClass();
                } else {
                    c31061c6M126696b.f119839a.remove(c31192o5);
                }
                C31193o6 c31193o6 = c31190o3.f120116a;
                if (c31193o6 != null && (viewGroup = (ViewGroup) c31193o6.getParent()) != null) {
                    viewGroup.removeView(c31190o3.f120116a);
                }
                c31190o3.f120118c = null;
                c31190o3.f120116a = null;
                c31190o3.f120117b = null;
                c31185n9.f120107b.f119945b.put("exposed_duration", c31185n9.f120108c.m126796a());
                C31132j0 c31132j0M126755a = C31132j0.m126755a();
                C31119h9 c31119h9 = c31185n9.f120107b;
                c31132j0M126755a.getClass();
                AbstractC31172m7.m126776b(new RunnableC31126i5(c31119h9, 2220));
                C31166m1 c31166m1 = c31185n9.f120109d.f119907a;
                if (c31166m1 != null) {
                    c31166m1.mo126700b();
                }
                if (!c31185n9.f120110e.isRecycled()) {
                    c31185n9.f120110e.recycle();
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
            } catch (Throwable th2) {
                C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("FloatingIcon"), AbstractC31242t0.m126822a(Log.getStackTraceString(th2)));
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
