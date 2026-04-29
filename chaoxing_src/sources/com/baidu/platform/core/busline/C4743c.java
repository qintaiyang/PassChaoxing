package com.baidu.platform.core.busline;

import com.baidu.mapapi.search.busline.BusLineSearchOption;
import com.baidu.mapapi.search.busline.OnGetBusLineSearchResultListener;
import com.baidu.platform.base.AbstractC4611a;
import com.baidu.platform.base.SearchType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.busline.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4743c extends AbstractC4611a implements IBusLineSearch {

    /* renamed from: g */
    OnGetBusLineSearchResultListener f13601g = null;

    @Override // com.baidu.platform.core.busline.IBusLineSearch
    /* renamed from: a */
    public boolean mo13354a(BusLineSearchOption busLineSearchOption) {
        C4741a c4741a = new C4741a();
        c4741a.m12740a(SearchType.BUS_LINE_DETAIL);
        return m12736a(new C4742b(busLineSearchOption), this.f13601g, c4741a);
    }

    @Override // com.baidu.platform.core.busline.IBusLineSearch
    public void destroy() {
        this.f12843c.lock();
        this.f13601g = null;
        this.f12843c.unlock();
    }

    @Override // com.baidu.platform.core.busline.IBusLineSearch
    /* renamed from: a */
    public void mo13353a(OnGetBusLineSearchResultListener onGetBusLineSearchResultListener) {
        this.f12843c.lock();
        this.f13601g = onGetBusLineSearchResultListener;
        this.f12843c.unlock();
    }
}
