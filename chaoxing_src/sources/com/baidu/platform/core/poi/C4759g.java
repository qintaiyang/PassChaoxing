package com.baidu.platform.core.poi;

import android.text.TextUtils;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.mapapi.search.base.LanguageType;
import com.baidu.mapapi.search.poi.PoiBoundSearchOption;
import com.baidu.mapapi.search.poi.PoiCitySearchOption;
import com.baidu.mapapi.search.poi.PoiFilter;
import com.baidu.mapapi.search.poi.PoiNearbySearchOption;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.platform.base.AbstractC4613c;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.domain.InterfaceC4791c;
import p347t.C7227a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.poi.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4759g extends AbstractC4613c {
    public C4759g(PoiNearbySearchOption poiNearbySearchOption) {
        m13391a(poiNearbySearchOption);
    }

    /* renamed from: a */
    private void m13391a(PoiNearbySearchOption poiNearbySearchOption) {
        PoiFilter poiFilter;
        if (poiNearbySearchOption == null) {
            return;
        }
        this.f12857c.m13495a("query", poiNearbySearchOption.mKeyword);
        if (poiNearbySearchOption.mLanguageType == LanguageType.LanguageTypeEnglish) {
            this.f12857c.m13495a("language", "en");
        }
        LatLng latLng = poiNearbySearchOption.mLocation;
        if (latLng != null) {
            LatLng latLng2 = new LatLng(latLng.latitude, latLng.longitude);
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                latLng2 = CoordTrans.gcjToBaidu(latLng2);
            }
            if (latLng2 != null) {
                this.f12857c.m13495a(MapController.LOCATION_LAYER_TAG, latLng2.latitude + "," + latLng2.longitude);
            }
        }
        this.f12857c.m13495a("radius", poiNearbySearchOption.mRadius + "");
        this.f12857c.m13495a("output", "json");
        this.f12857c.m13495a("extensions_adcode", poiNearbySearchOption.isExtendAdcode() ? C7227a.f22670j : C7227a.f22671k);
        this.f12857c.m13495a("page_num", poiNearbySearchOption.mPageNum + "");
        this.f12857c.m13495a("page_size", poiNearbySearchOption.mPageCapacity + "");
        this.f12857c.m13495a("scope", poiNearbySearchOption.mScope + "");
        this.f12857c.m13495a("tag", poiNearbySearchOption.mTag);
        if (poiNearbySearchOption.mRadiusLimit) {
            this.f12857c.m13495a("radius_limit", C7227a.f22670j);
        } else {
            this.f12857c.m13495a("radius_limit", C7227a.f22671k);
        }
        if (poiNearbySearchOption.mScope != 2 || (poiFilter = poiNearbySearchOption.mPoiFilter) == null || TextUtils.isEmpty(poiFilter.toString())) {
            return;
        }
        this.f12857c.m13495a("filter", poiNearbySearchOption.mPoiFilter.toString());
    }

    public C4759g(PoiCitySearchOption poiCitySearchOption) {
        m13390a(poiCitySearchOption);
    }

    public C4759g(PoiBoundSearchOption poiBoundSearchOption) {
        m13389a(poiBoundSearchOption);
    }

    /* renamed from: a */
    private void m13390a(PoiCitySearchOption poiCitySearchOption) {
        PoiFilter poiFilter;
        if (poiCitySearchOption == null) {
            return;
        }
        this.f12857c.m13495a("query", poiCitySearchOption.mKeyword);
        if (poiCitySearchOption.mLanguageType == LanguageType.LanguageTypeEnglish) {
            this.f12857c.m13495a("language", "en");
        }
        this.f12857c.m13495a("region", poiCitySearchOption.mCity);
        this.f12857c.m13495a("output", "json");
        this.f12857c.m13495a("extensions_adcode", poiCitySearchOption.isExtendAdcode() ? C7227a.f22670j : C7227a.f22671k);
        this.f12857c.m13495a("page_num", poiCitySearchOption.mPageNum + "");
        this.f12857c.m13495a("page_size", poiCitySearchOption.mPageCapacity + "");
        this.f12857c.m13495a("scope", poiCitySearchOption.mScope + "");
        this.f12857c.m13495a("tag", poiCitySearchOption.mTag);
        if (poiCitySearchOption.mIsCityLimit) {
            this.f12857c.m13495a("city_limit", C7227a.f22670j);
        } else {
            this.f12857c.m13495a("city_limit", C7227a.f22671k);
        }
        if (poiCitySearchOption.mScope != 2 || (poiFilter = poiCitySearchOption.mPoiFilter) == null || TextUtils.isEmpty(poiFilter.toString())) {
            return;
        }
        this.f12857c.m13495a("filter", poiCitySearchOption.mPoiFilter.toString());
    }

    /* renamed from: a */
    private void m13389a(PoiBoundSearchOption poiBoundSearchOption) {
        PoiFilter poiFilter;
        LatLng latLng;
        if (poiBoundSearchOption == null) {
            return;
        }
        this.f12857c.m13495a("query", poiBoundSearchOption.mKeyword);
        if (poiBoundSearchOption.mLanguageType == LanguageType.LanguageTypeEnglish) {
            this.f12857c.m13495a("language", "en");
        }
        this.f12857c.m13495a("tag", poiBoundSearchOption.mTag);
        LatLngBounds latLngBounds = poiBoundSearchOption.mBound;
        if (latLngBounds != null && (latLng = latLngBounds.southwest) != null && latLngBounds.northeast != null) {
            LatLng latLng2 = new LatLng(latLng.latitude, latLng.longitude);
            LatLng latLng3 = poiBoundSearchOption.mBound.northeast;
            LatLng latLng4 = new LatLng(latLng3.latitude, latLng3.longitude);
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                latLng2 = CoordTrans.gcjToBaidu(latLng2);
                latLng4 = CoordTrans.gcjToBaidu(latLng4);
            }
            if (latLng2 != null && latLng4 != null) {
                this.f12857c.m13495a("bounds", latLng2.latitude + "," + latLng2.longitude + "," + latLng4.latitude + "," + latLng4.longitude);
            }
        }
        this.f12857c.m13495a("output", "json");
        this.f12857c.m13495a("extensions_adcode", poiBoundSearchOption.isExtendAdcode() ? C7227a.f22670j : C7227a.f22671k);
        this.f12857c.m13495a("scope", poiBoundSearchOption.mScope + "");
        this.f12857c.m13495a("page_num", poiBoundSearchOption.mPageNum + "");
        this.f12857c.m13495a("page_size", poiBoundSearchOption.mPageCapacity + "");
        if (poiBoundSearchOption.mScope != 2 || (poiFilter = poiBoundSearchOption.mPoiFilter) == null || TextUtils.isEmpty(poiFilter.toString())) {
            return;
        }
        this.f12857c.m13495a("filter", poiBoundSearchOption.mPoiFilter.toString());
    }

    @Override // com.baidu.platform.base.AbstractC4613c
    /* renamed from: a */
    public String mo12746a(InterfaceC4791c interfaceC4791c) {
        return interfaceC4791c.mo13491u();
    }
}
