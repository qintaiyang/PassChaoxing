package c30;

import android.view.View;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.toofifi.mobile.p456ui.activity.VideoAudioListActivity;
import java.io.IOException;
import t20.C40142m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: c30.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class ViewOnClickListenerC3100k implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ C40142m f3653a;

    /* renamed from: b */
    public final /* synthetic */ C3102m f3654b;

    public ViewOnClickListenerC3100k(C3102m c3102m, C40142m c40142m) {
        this.f3654b = c3102m;
        this.f3653a = c40142m;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws IOException {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (this.f3654b.f3658e != null) {
            ((VideoAudioListActivity) this.f3654b.f3658e).m124387H5(this.f3653a.f146342d);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
