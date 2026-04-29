package c30;

import android.view.View;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.toofifi.mobile.p456ui.activity.VideoAudioListActivity;
import java.io.IOException;
import t20.C40131b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: c30.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class ViewOnClickListenerC3090a implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ C40131b f3629a;

    /* renamed from: b */
    public final /* synthetic */ C3091b f3630b;

    public ViewOnClickListenerC3090a(C3091b c3091b, C40131b c40131b) {
        this.f3630b = c3091b;
        this.f3629a = c40131b;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws IOException {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (this.f3630b.f3633f != null) {
            ((VideoAudioListActivity) this.f3630b.f3633f).m124386G5(this.f3629a.f146243c);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
