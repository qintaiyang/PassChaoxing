package com.umeng.message.proguard;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.o1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ViewOnClickListenerC31188o1 implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ C31190o3 f120114a;

    public ViewOnClickListenerC31188o1(C31190o3 c31190o3) {
        this.f120114a = c31190o3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewGroup viewGroup;
        NBSActionInstrumentation.onClickEventEnter(view);
        C31185n9 c31185n9 = this.f120114a.f120117b;
        if (c31185n9 != null) {
            try {
                c31185n9.f120107b.f119945b.put("clicked", true);
                c31185n9.f120107b.f119945b.put("exposed_duration", c31185n9.f120108c.m126796a());
                C31119h9 c31119h9 = c31185n9.f120107b;
                C31183n7 c31183n7 = c31185n9.f120108c;
                c31119h9.f119956m = c31183n7.f120173d;
                c31119h9.f119957n = c31183n7.f120175f;
                c31119h9.f119958o = c31183n7.f120174e;
                c31119h9.f119959p = c31183n7.f120176g;
                c31119h9.f119960q = c31183n7.f120177h;
                c31119h9.f119961r = c31183n7.f120178i;
                c31119h9.f119962s = c31183n7.f120179j;
                c31119h9.f119963t = c31183n7.f120180k;
                AbstractC31091f3.m126721a(AbstractC31236s5.m126817a(), c31185n9.f120107b, new C31184n8(c31185n9, view));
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
