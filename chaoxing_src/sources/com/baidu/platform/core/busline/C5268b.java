package com.baidu.platform.core.busline;

import com.baidu.mapapi.search.busline.BusLineSearchOption;
import com.baidu.platform.base.AbstractC5139c;
import com.baidu.platform.domain.InterfaceC5317c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.busline.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5268b extends AbstractC5139c {
    /* renamed from: a */
    private void m16637a(BusLineSearchOption busLineSearchOption) {
        this.f14584c.m16776a("qt", "bsl");
        this.f14584c.m16776a("rt_info", "1");
        this.f14584c.m16776a("ie", "utf-8");
        this.f14584c.m16776a("oue", "0");
        this.f14584c.m16776a("c", busLineSearchOption.mCity);
        this.f14584c.m16776a("uid", busLineSearchOption.mUid);
        this.f14584c.m16776a("t", System.currentTimeMillis() + "");
    }

    public C5268b(BusLineSearchOption busLineSearchOption) {
        m16637a(busLineSearchOption);
    }

    @Override // com.baidu.platform.base.AbstractC5139c
    /* renamed from: a */
    public String mo16027a(InterfaceC5317c interfaceC5317c) {
        return interfaceC5317c.mo16757f();
    }
}
