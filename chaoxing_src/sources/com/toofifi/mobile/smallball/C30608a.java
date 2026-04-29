package com.toofifi.mobile.smallball;

import android.graphics.drawable.GradientDrawable;
import com.toofifi.mobile.C30454R;
import z20.InterfaceC41844a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.smallball.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30608a implements InterfaceC41844a {

    /* renamed from: a */
    public final /* synthetic */ FeituBoxMasterControlService f116860a;

    public C30608a(FeituBoxMasterControlService feituBoxMasterControlService) {
        this.f116860a = feituBoxMasterControlService;
    }

    @Override // z20.InterfaceC41844a
    /* renamed from: a */
    public void mo124200a() {
        this.f116860a.f116804b.getContentView().setBackground((GradientDrawable) this.f116860a.getResources().getDrawable(C30454R.drawable.floatview_bg_min).mutate());
        this.f116860a.f116808f.setVisibility(8);
        this.f116860a.f116810h.setVisibility(8);
        this.f116860a.f116811i.setVisibility(8);
        this.f116860a.f116812j.setVisibility(8);
        this.f116860a.f116815m.setVisibility(0);
        FeituBoxMasterControlService feituBoxMasterControlService = this.f116860a;
        FeituBoxMasterControlService.m124170n(feituBoxMasterControlService, feituBoxMasterControlService.f116804b.getParamX(), this.f116860a.f116804b.getParamY(), this.f116860a.f116788E, this.f116860a.f116788E);
        this.f116860a.m124187z();
    }
}
