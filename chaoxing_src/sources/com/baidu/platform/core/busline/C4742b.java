package com.baidu.platform.core.busline;

import anet.channel.strategy.dispatch.DispatchConstants;
import com.baidu.mapapi.search.busline.BusLineSearchOption;
import com.baidu.platform.base.AbstractC4613c;
import com.baidu.platform.domain.InterfaceC4791c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.busline.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4742b extends AbstractC4613c {
    /* renamed from: a */
    private void m13356a(BusLineSearchOption busLineSearchOption) {
        this.f12857c.m13495a("qt", "bsl");
        this.f12857c.m13495a("rt_info", "1");
        this.f12857c.m13495a("ie", "utf-8");
        this.f12857c.m13495a("oue", "0");
        this.f12857c.m13495a("c", busLineSearchOption.mCity);
        this.f12857c.m13495a("uid", busLineSearchOption.mUid);
        this.f12857c.m13495a(DispatchConstants.TIMESTAMP, System.currentTimeMillis() + "");
    }

    public C4742b(BusLineSearchOption busLineSearchOption) {
        m13356a(busLineSearchOption);
    }

    @Override // com.baidu.platform.base.AbstractC4613c
    /* renamed from: a */
    public String mo12746a(InterfaceC4791c interfaceC4791c) {
        return interfaceC4791c.mo13476f();
    }
}
