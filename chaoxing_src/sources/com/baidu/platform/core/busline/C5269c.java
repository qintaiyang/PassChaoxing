package com.baidu.platform.core.busline;

import com.baidu.mapapi.search.busline.BusLineSearchOption;
import com.baidu.mapapi.search.busline.OnGetBusLineSearchResultListener;
import com.baidu.platform.base.AbstractC5137a;
import com.baidu.platform.base.SearchType;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.busline.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5269c extends AbstractC5137a implements IBusLineSearch {

    /* renamed from: g */
    OnGetBusLineSearchResultListener f15328g = null;

    @Override // com.baidu.platform.core.busline.IBusLineSearch
    /* renamed from: a */
    public boolean mo16635a(BusLineSearchOption busLineSearchOption) {
        C5267a c5267a = new C5267a();
        c5267a.m16021a(SearchType.BUS_LINE_DETAIL);
        return m16017a(new C5268b(busLineSearchOption), this.f15328g, c5267a);
    }

    @Override // com.baidu.platform.core.busline.IBusLineSearch
    public void destroy() {
        this.f14570c.lock();
        this.f15328g = null;
        this.f14570c.unlock();
    }

    @Override // com.baidu.platform.core.busline.IBusLineSearch
    /* renamed from: a */
    public void mo16634a(OnGetBusLineSearchResultListener onGetBusLineSearchResultListener) {
        this.f14570c.lock();
        this.f15328g = onGetBusLineSearchResultListener;
        this.f14570c.unlock();
    }
}
