package com.baidu.platform.core.share;

import com.baidu.mapapi.search.share.LocationShareURLOption;
import com.baidu.mapapi.search.share.OnGetShareUrlResultListener;
import com.baidu.mapapi.search.share.PoiDetailShareURLOption;
import com.baidu.mapapi.search.share.RouteShareURLOption;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface IShareUrlSearch {
    void destroy();

    boolean requestLocationShareUrl(LocationShareURLOption locationShareURLOption);

    boolean requestPoiDetailShareUrl(PoiDetailShareURLOption poiDetailShareURLOption);

    boolean requestRouteShareUrl(RouteShareURLOption routeShareURLOption);

    void setOnGetShareUrlResultListener(OnGetShareUrlResultListener onGetShareUrlResultListener);
}
