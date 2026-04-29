package v20;

import android.view.View;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.toofifi.mobile.bean.DeviceInfo;
import v20.DialogC40622f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: v20.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ViewOnClickListenerC40623g implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ DeviceInfo f148191a;

    /* renamed from: b */
    public final /* synthetic */ DialogC40622f.b f148192b;

    public ViewOnClickListenerC40623g(DialogC40622f.b bVar, DeviceInfo deviceInfo) {
        this.f148192b = bVar;
        this.f148191a = deviceInfo;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        DialogC40622f.this.f148180m = this.f148191a.f116086ip;
        DialogC40622f.this.f148181n = this.f148191a;
        this.f148192b.notifyDataSetChanged();
        NBSActionInstrumentation.onClickEventExit();
    }
}
