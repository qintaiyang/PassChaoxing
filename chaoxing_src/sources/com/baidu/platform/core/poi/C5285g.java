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
import com.baidu.platform.base.AbstractC5139c;
import com.baidu.platform.domain.InterfaceC5317c;
import com.huawei.hms.actions.SearchIntents;
import com.huawei.hms.mlsdk.common.AgConnectInfo;
import com.tencent.connect.common.Constants;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.poi.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5285g extends AbstractC5139c {
    public C5285g(PoiNearbySearchOption poiNearbySearchOption) {
        m16672a(poiNearbySearchOption);
    }

    /* renamed from: a */
    private void m16672a(PoiNearbySearchOption poiNearbySearchOption) {
        PoiFilter poiFilter;
        if (poiNearbySearchOption == null) {
            return;
        }
        this.f14584c.m16776a(SearchIntents.EXTRA_QUERY, poiNearbySearchOption.mKeyword);
        if (poiNearbySearchOption.mLanguageType == LanguageType.LanguageTypeEnglish) {
            this.f14584c.m16776a("language", SocializeProtocolConstants.PROTOCOL_KEY_EN);
        }
        LatLng latLng = poiNearbySearchOption.mLocation;
        if (latLng != null) {
            LatLng latLng2 = new LatLng(latLng.latitude, latLng.longitude);
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                latLng2 = CoordTrans.gcjToBaidu(latLng2);
            }
            if (latLng2 != null) {
                this.f14584c.m16776a("location", latLng2.latitude + "," + latLng2.longitude);
            }
        }
        this.f14584c.m16776a("radius", poiNearbySearchOption.mRadius + "");
        this.f14584c.m16776a("output", "json");
        this.f14584c.m16776a("extensions_adcode", poiNearbySearchOption.isExtendAdcode() ? C40111a.f146200j : "false");
        this.f14584c.m16776a("page_num", poiNearbySearchOption.mPageNum + "");
        this.f14584c.m16776a("page_size", poiNearbySearchOption.mPageCapacity + "");
        this.f14584c.m16776a(Constants.PARAM_SCOPE, poiNearbySearchOption.mScope + "");
        this.f14584c.m16776a("tag", poiNearbySearchOption.mTag);
        if (poiNearbySearchOption.mRadiusLimit) {
            this.f14584c.m16776a("radius_limit", C40111a.f146200j);
        } else {
            this.f14584c.m16776a("radius_limit", "false");
        }
        if (poiNearbySearchOption.mScope != 2 || (poiFilter = poiNearbySearchOption.mPoiFilter) == null || TextUtils.isEmpty(poiFilter.toString())) {
            return;
        }
        this.f14584c.m16776a("filter", poiNearbySearchOption.mPoiFilter.toString());
    }

    public C5285g(PoiCitySearchOption poiCitySearchOption) {
        m16671a(poiCitySearchOption);
    }

    public C5285g(PoiBoundSearchOption poiBoundSearchOption) {
        m16670a(poiBoundSearchOption);
    }

    /* renamed from: a */
    private void m16671a(PoiCitySearchOption poiCitySearchOption) {
        PoiFilter poiFilter;
        if (poiCitySearchOption == null) {
            return;
        }
        this.f14584c.m16776a(SearchIntents.EXTRA_QUERY, poiCitySearchOption.mKeyword);
        if (poiCitySearchOption.mLanguageType == LanguageType.LanguageTypeEnglish) {
            this.f14584c.m16776a("language", SocializeProtocolConstants.PROTOCOL_KEY_EN);
        }
        this.f14584c.m16776a(AgConnectInfo.AgConnectKey.REGION, poiCitySearchOption.mCity);
        this.f14584c.m16776a("output", "json");
        this.f14584c.m16776a("extensions_adcode", poiCitySearchOption.isExtendAdcode() ? C40111a.f146200j : "false");
        this.f14584c.m16776a("page_num", poiCitySearchOption.mPageNum + "");
        this.f14584c.m16776a("page_size", poiCitySearchOption.mPageCapacity + "");
        this.f14584c.m16776a(Constants.PARAM_SCOPE, poiCitySearchOption.mScope + "");
        this.f14584c.m16776a("tag", poiCitySearchOption.mTag);
        if (poiCitySearchOption.mIsCityLimit) {
            this.f14584c.m16776a("city_limit", C40111a.f146200j);
        } else {
            this.f14584c.m16776a("city_limit", "false");
        }
        if (poiCitySearchOption.mScope != 2 || (poiFilter = poiCitySearchOption.mPoiFilter) == null || TextUtils.isEmpty(poiFilter.toString())) {
            return;
        }
        this.f14584c.m16776a("filter", poiCitySearchOption.mPoiFilter.toString());
    }

    /* renamed from: a */
    private void m16670a(PoiBoundSearchOption poiBoundSearchOption) {
        PoiFilter poiFilter;
        LatLng latLng;
        if (poiBoundSearchOption == null) {
            return;
        }
        this.f14584c.m16776a(SearchIntents.EXTRA_QUERY, poiBoundSearchOption.mKeyword);
        if (poiBoundSearchOption.mLanguageType == LanguageType.LanguageTypeEnglish) {
            this.f14584c.m16776a("language", SocializeProtocolConstants.PROTOCOL_KEY_EN);
        }
        this.f14584c.m16776a("tag", poiBoundSearchOption.mTag);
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
                this.f14584c.m16776a("bounds", latLng2.latitude + "," + latLng2.longitude + "," + latLng4.latitude + "," + latLng4.longitude);
            }
        }
        this.f14584c.m16776a("output", "json");
        this.f14584c.m16776a("extensions_adcode", poiBoundSearchOption.isExtendAdcode() ? C40111a.f146200j : "false");
        this.f14584c.m16776a(Constants.PARAM_SCOPE, poiBoundSearchOption.mScope + "");
        this.f14584c.m16776a("page_num", poiBoundSearchOption.mPageNum + "");
        this.f14584c.m16776a("page_size", poiBoundSearchOption.mPageCapacity + "");
        if (poiBoundSearchOption.mScope != 2 || (poiFilter = poiBoundSearchOption.mPoiFilter) == null || TextUtils.isEmpty(poiFilter.toString())) {
            return;
        }
        this.f14584c.m16776a("filter", poiBoundSearchOption.mPoiFilter.toString());
    }

    @Override // com.baidu.platform.base.AbstractC5139c
    /* renamed from: a */
    public String mo16027a(InterfaceC5317c interfaceC5317c) {
        return interfaceC5317c.mo16772u();
    }
}
