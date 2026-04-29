package com.baidu.platform.core.sug;

import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.sug.SuggestionSearchOption;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.platform.base.AbstractC5139c;
import com.baidu.platform.domain.InterfaceC5317c;
import com.huawei.hms.actions.SearchIntents;
import com.huawei.hms.mlsdk.common.AgConnectInfo;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.sug.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5311c extends AbstractC5139c {
    /* renamed from: a */
    private void m16738a(SuggestionSearchOption suggestionSearchOption) {
        this.f14584c.m16776a(SearchIntents.EXTRA_QUERY, suggestionSearchOption.mKeyword);
        this.f14584c.m16776a(AgConnectInfo.AgConnectKey.REGION, suggestionSearchOption.mCity);
        LatLng latLng = suggestionSearchOption.mLocation;
        if (latLng != null) {
            LatLng latLng2 = new LatLng(latLng.latitude, latLng.longitude);
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                latLng2 = CoordTrans.gcjToBaidu(latLng2);
            }
            this.f14584c.m16776a("location", latLng2.latitude + "," + latLng2.longitude);
        }
        if (suggestionSearchOption.mCityLimit.booleanValue()) {
            this.f14584c.m16776a("city_limit", C40111a.f146200j);
        } else {
            this.f14584c.m16776a("city_limit", "false");
        }
        this.f14584c.m16776a("from", "android_map_sdk");
        this.f14584c.m16776a("output", "json");
        this.f14584c.m16776a("extensions_adcode", suggestionSearchOption.isExtendAdcode() ? C40111a.f146200j : "false");
    }

    public C5311c(SuggestionSearchOption suggestionSearchOption) {
        m16738a(suggestionSearchOption);
    }

    @Override // com.baidu.platform.base.AbstractC5139c
    /* renamed from: a */
    public String mo16027a(InterfaceC5317c interfaceC5317c) {
        return interfaceC5317c.mo16763l();
    }
}
