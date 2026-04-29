package c30;

import android.view.View;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.toofifi.mobile.p456ui.activity.PhotosListActivity;
import com.toofifi.mobile.p456ui.adapter.utils.C30683c;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: c30.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class ViewOnClickListenerC3095f implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ C30683c f3643a;

    /* renamed from: b */
    public final /* synthetic */ C3098i f3644b;

    public ViewOnClickListenerC3095f(C3098i c3098i, C30683c c30683c) {
        this.f3644b = c3098i;
        this.f3643a = c30683c;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws IOException {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (this.f3644b.f3650e != null) {
            ((PhotosListActivity) this.f3644b.f3650e).m124278E5(this.f3643a.m124412a());
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
