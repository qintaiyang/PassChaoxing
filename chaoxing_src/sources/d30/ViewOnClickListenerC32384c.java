package d30;

import a30.ApplicationC0064a;
import android.view.View;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.toofifi.mobile.p456ui.dialog.PullPlayMirrorDialogActivity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: d30.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ViewOnClickListenerC32384c implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ PullPlayMirrorDialogActivity f125381a;

    public ViewOnClickListenerC32384c(PullPlayMirrorDialogActivity pullPlayMirrorDialogActivity) {
        this.f125381a = pullPlayMirrorDialogActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        ApplicationC0064a.m247b().f216a.m123818v0();
        this.f125381a.f117329p.dismiss();
        this.f125381a.finish();
        NBSActionInstrumentation.onClickEventExit();
    }
}
