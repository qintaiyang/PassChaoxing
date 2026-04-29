package c30;

import android.view.View;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.toofifi.mobile.p456ui.activity.PhotosListActivity;
import java.io.IOException;
import t20.C40139j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: c30.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class ViewOnClickListenerC3097h implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ C40139j f3647a;

    /* renamed from: b */
    public final /* synthetic */ C3098i f3648b;

    public ViewOnClickListenerC3097h(C3098i c3098i, C40139j c40139j) {
        this.f3648b = c3098i;
        this.f3647a = c40139j;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws IOException {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (this.f3648b.f3650e != null) {
            ((PhotosListActivity) this.f3648b.f3650e).m124278E5(this.f3647a.f146319e);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
