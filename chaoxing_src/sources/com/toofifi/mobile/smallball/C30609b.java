package com.toofifi.mobile.smallball;

import u20.C40427g;
import z20.InterfaceC41844a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.smallball.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30609b implements InterfaceC41844a {

    /* renamed from: a */
    public final /* synthetic */ FeituBoxMasterControlService f116861a;

    public C30609b(FeituBoxMasterControlService feituBoxMasterControlService) {
        this.f116861a = feituBoxMasterControlService;
    }

    @Override // z20.InterfaceC41844a
    /* renamed from: a */
    public void mo124200a() {
        this.f116861a.f116804b.getContentView().setBackground(null);
        this.f116861a.f116808f.setVisibility(0);
        this.f116861a.f116810h.setVisibility(0);
        if (C40427g.f147550n == 0) {
            this.f116861a.f116811i.setVisibility(0);
            this.f116861a.f116812j.setVisibility(8);
        } else {
            this.f116861a.f116811i.setVisibility(8);
            this.f116861a.f116812j.setVisibility(0);
        }
        this.f116861a.f116815m.setVisibility(8);
        FeituBoxMasterControlService feituBoxMasterControlService = this.f116861a;
        FeituBoxMasterControlService.m124170n(feituBoxMasterControlService, feituBoxMasterControlService.f116804b.getParamX(), this.f116861a.f116804b.getParamY(), this.f116861a.f116793J, this.f116861a.f116794K);
        this.f116861a.m124187z();
    }
}
