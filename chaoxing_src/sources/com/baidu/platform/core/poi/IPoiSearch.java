package com.baidu.platform.core.poi;

import com.baidu.mapapi.search.poi.OnGetPoiSearchResultListener;
import com.baidu.mapapi.search.poi.PoiBoundSearchOption;
import com.baidu.mapapi.search.poi.PoiCitySearchOption;
import com.baidu.mapapi.search.poi.PoiDetailSearchOption;
import com.baidu.mapapi.search.poi.PoiIndoorOption;
import com.baidu.mapapi.search.poi.PoiNearbySearchOption;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface IPoiSearch {
    void destroy();

    boolean searchInBound(PoiBoundSearchOption poiBoundSearchOption);

    boolean searchInCity(PoiCitySearchOption poiCitySearchOption);

    boolean searchNearby(PoiNearbySearchOption poiNearbySearchOption);

    boolean searchPoiDetail(PoiDetailSearchOption poiDetailSearchOption);

    boolean searchPoiIndoor(PoiIndoorOption poiIndoorOption);

    void setOnPoiSearchListener(OnGetPoiSearchResultListener onGetPoiSearchResultListener);
}
