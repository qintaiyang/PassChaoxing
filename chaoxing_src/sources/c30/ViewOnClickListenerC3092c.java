package c30;

import android.view.View;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.toofifi.mobile.p456ui.activity.MainActivityNew;
import t20.C40136g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: c30.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class ViewOnClickListenerC3092c implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ C40136g f3634a;

    /* renamed from: b */
    public final /* synthetic */ C3093d f3635b;

    public ViewOnClickListenerC3092c(C3093d c3093d, C40136g c40136g) {
        this.f3635b = c3093d;
        this.f3634a = c40136g;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (this.f3635b.f3637e != null) {
            ((MainActivityNew) this.f3635b.f3637e).m124256P5(this.f3634a);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
