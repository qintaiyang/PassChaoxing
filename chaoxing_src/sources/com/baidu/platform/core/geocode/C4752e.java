package com.baidu.platform.core.geocode;

import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.base.LanguageType;
import com.baidu.mapapi.search.geocode.ReverseGeoCodeOption;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.platform.base.AbstractC4613c;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.domain.InterfaceC4791c;
import p347t.C7227a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.geocode.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4752e extends AbstractC4613c {
    /* renamed from: a */
    private void m13375a(ReverseGeoCodeOption reverseGeoCodeOption) {
        if (reverseGeoCodeOption.getLocation() != null) {
            LatLng latLng = new LatLng(reverseGeoCodeOption.getLocation().latitude, reverseGeoCodeOption.getLocation().longitude);
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                latLng = CoordTrans.gcjToBaidu(latLng);
            }
            this.f12857c.m13495a(MapController.LOCATION_LAYER_TAG, latLng.latitude + "," + latLng.longitude);
        }
        if (reverseGeoCodeOption.getLanguage() == LanguageType.LanguageTypeEnglish) {
            this.f12857c.m13495a("language", "en");
        }
        this.f12857c.m13495a("coordtype", "bd09ll");
        this.f12857c.m13495a("page_index", String.valueOf(reverseGeoCodeOption.getPageNum()));
        this.f12857c.m13495a("page_size", String.valueOf(reverseGeoCodeOption.getPageSize()));
        this.f12857c.m13495a("pois", "1");
        this.f12857c.m13495a("extensions_poi", "1");
        this.f12857c.m13495a("extensions_town", C7227a.f22670j);
        if (reverseGeoCodeOption.getExtensionsRoad()) {
            this.f12857c.m13495a("extensions_road", C7227a.f22670j);
        } else {
            this.f12857c.m13495a("extensions_road", C7227a.f22671k);
        }
        String poiType = reverseGeoCodeOption.getPoiType();
        if (!TextUtils.isEmpty(poiType)) {
            this.f12857c.m13495a("poi_types", poiType);
        }
        this.f12857c.m13495a("output", "jsonaes");
        this.f12857c.m13495a(TypedValues.TransitionType.S_FROM, "android_map_sdk");
        this.f12857c.m13495a("latest_admin", String.valueOf(reverseGeoCodeOption.getLatestAdmin()));
        this.f12857c.m13495a("radius", String.valueOf(reverseGeoCodeOption.getRadius()));
    }

    public C4752e(ReverseGeoCodeOption reverseGeoCodeOption) {
        m13375a(reverseGeoCodeOption);
    }

    @Override // com.baidu.platform.base.AbstractC4613c
    /* renamed from: a */
    public String mo12746a(InterfaceC4791c interfaceC4791c) {
        return interfaceC4791c.mo13489s();
    }
}
