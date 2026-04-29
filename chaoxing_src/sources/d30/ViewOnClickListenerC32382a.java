package d30;

import a30.ApplicationC0064a;
import android.view.View;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.toofifi.mobile.p456ui.dialog.GiveupHostPermissionDialogActivity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: d30.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ViewOnClickListenerC32382a implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ int f125375a;

    /* renamed from: b */
    public final /* synthetic */ int f125376b;

    /* renamed from: c */
    public final /* synthetic */ int f125377c;

    /* renamed from: d */
    public final /* synthetic */ int f125378d;

    /* renamed from: e */
    public final /* synthetic */ GiveupHostPermissionDialogActivity f125379e;

    public ViewOnClickListenerC32382a(GiveupHostPermissionDialogActivity giveupHostPermissionDialogActivity, int i11, int i12, int i13, int i14) {
        this.f125379e = giveupHostPermissionDialogActivity;
        this.f125375a = i11;
        this.f125376b = i12;
        this.f125377c = i13;
        this.f125378d = i14;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        ApplicationC0064a.m247b().f216a.m123815u((byte) 3, this.f125375a, this.f125376b, this.f125377c, this.f125378d);
        this.f125379e.f117327p.dismiss();
        this.f125379e.finish();
        NBSActionInstrumentation.onClickEventExit();
    }
}
