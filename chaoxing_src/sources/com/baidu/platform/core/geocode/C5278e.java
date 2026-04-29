package com.baidu.platform.core.geocode;

import android.text.TextUtils;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.base.LanguageType;
import com.baidu.mapapi.search.geocode.ReverseGeoCodeOption;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.platform.base.AbstractC5139c;
import com.baidu.platform.domain.InterfaceC5317c;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.geocode.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5278e extends AbstractC5139c {
    /* renamed from: a */
    private void m16656a(ReverseGeoCodeOption reverseGeoCodeOption) {
        if (reverseGeoCodeOption.getLocation() != null) {
            LatLng latLng = new LatLng(reverseGeoCodeOption.getLocation().latitude, reverseGeoCodeOption.getLocation().longitude);
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                latLng = CoordTrans.gcjToBaidu(latLng);
            }
            this.f14584c.m16776a("location", latLng.latitude + "," + latLng.longitude);
        }
        if (reverseGeoCodeOption.getLanguage() == LanguageType.LanguageTypeEnglish) {
            this.f14584c.m16776a("language", SocializeProtocolConstants.PROTOCOL_KEY_EN);
        }
        this.f14584c.m16776a("coordtype", "bd09ll");
        this.f14584c.m16776a("page_index", String.valueOf(reverseGeoCodeOption.getPageNum()));
        this.f14584c.m16776a("page_size", String.valueOf(reverseGeoCodeOption.getPageSize()));
        this.f14584c.m16776a("pois", "1");
        this.f14584c.m16776a("extensions_poi", "1");
        this.f14584c.m16776a("extensions_town", C40111a.f146200j);
        if (reverseGeoCodeOption.getExtensionsRoad()) {
            this.f14584c.m16776a("extensions_road", C40111a.f146200j);
        } else {
            this.f14584c.m16776a("extensions_road", "false");
        }
        String poiType = reverseGeoCodeOption.getPoiType();
        if (!TextUtils.isEmpty(poiType)) {
            this.f14584c.m16776a("poi_types", poiType);
        }
        this.f14584c.m16776a("output", "jsonaes");
        this.f14584c.m16776a("from", "android_map_sdk");
        this.f14584c.m16776a("latest_admin", String.valueOf(reverseGeoCodeOption.getLatestAdmin()));
        this.f14584c.m16776a("radius", String.valueOf(reverseGeoCodeOption.getRadius()));
    }

    public C5278e(ReverseGeoCodeOption reverseGeoCodeOption) {
        m16656a(reverseGeoCodeOption);
    }

    @Override // com.baidu.platform.base.AbstractC5139c
    /* renamed from: a */
    public String mo16027a(InterfaceC5317c interfaceC5317c) {
        return interfaceC5317c.mo16770s();
    }
}
