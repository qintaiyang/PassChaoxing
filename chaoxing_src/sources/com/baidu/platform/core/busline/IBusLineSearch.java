package com.baidu.platform.core.busline;

import com.baidu.mapapi.search.busline.BusLineSearchOption;
import com.baidu.mapapi.search.busline.OnGetBusLineSearchResultListener;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface IBusLineSearch {
    /* renamed from: a */
    void mo16634a(OnGetBusLineSearchResultListener onGetBusLineSearchResultListener);

    /* renamed from: a */
    boolean mo16635a(BusLineSearchOption busLineSearchOption);

    void destroy();
}
