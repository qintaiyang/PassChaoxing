package com.umeng.message.proguard;

import android.os.SystemClock;
import android.view.View;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.message.entity.UInAppMessage;
import com.umeng.message.inapp.UmengSplashMessageActivity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.bl */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class ViewOnClickListenerC31050bl implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ C31051bm f119815a;

    public ViewOnClickListenerC31050bl(C31051bm c31051bm) {
        this.f119815a = c31051bm;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        UmengSplashMessageActivity umengSplashMessageActivity = this.f119815a.f119816a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        UmengSplashMessageActivity umengSplashMessageActivity2 = this.f119815a.f119816a;
        umengSplashMessageActivity.f119663q += jElapsedRealtime - umengSplashMessageActivity2.f119662p;
        C31040bb c31040bbM126673a = C31040bb.m126673a(umengSplashMessageActivity2.f119647a);
        UmengSplashMessageActivity umengSplashMessageActivity3 = this.f119815a.f119816a;
        UInAppMessage uInAppMessage = umengSplashMessageActivity3.f119656j;
        String str = uInAppMessage.msg_id;
        int i11 = uInAppMessage.msg_type;
        boolean z11 = umengSplashMessageActivity3.f119658l;
        boolean z12 = umengSplashMessageActivity3.f119659m;
        boolean z13 = umengSplashMessageActivity3.f119660n;
        int i12 = (int) umengSplashMessageActivity3.f119663q;
        c31040bbM126673a.getClass();
        AbstractC31173m8.m126779a(new RunnableC31027az(c31040bbM126673a, str, i11, 1, z11 ? 1 : 0, z12 ? 1 : 0, z13 ? 1 : 0, 1, i12, 0));
        UmengSplashMessageActivity.m126639a(this.f119815a.f119816a);
        this.f119815a.f119816a.finish();
        NBSActionInstrumentation.onClickEventExit();
    }
}
