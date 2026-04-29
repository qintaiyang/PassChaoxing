package com.chaoxing.mobile.webapp.jsprotocal.metting;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.course.screenRecorder.C11621e;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import ga.C33328b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_START_KETANGRECORDING")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.metting.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23100h extends AbstractC22898a {
    public C23100h(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        super.mo88545a(requestCode, resultCode, data);
        C11621e.m44782z().m44794L(m91910k().requireActivity(), requestCode, resultCode, data);
        if (requestCode == 2001 && resultCode == -1 && data != null && C33328b.m135101a(this.f84530a)) {
            this.f84530a.finish();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        C11621e.m44782z().m44793K(null);
        C11621e.m44782z().m44797O(this.f84533d);
        C11621e.m44782z().m44796N("");
        C11621e.m44782z().m44795M(1);
        C11621e.m44782z().m44792J(C10883e.f36872o0);
        C11621e.m44782z().m44803U((FragmentActivity) this.f84530a);
    }
}
