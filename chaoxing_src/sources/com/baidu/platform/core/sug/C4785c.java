package com.baidu.platform.core.sug;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.sug.SuggestionSearchOption;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.platform.base.AbstractC4613c;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.domain.InterfaceC4791c;
import com.baidu.platform.util.C4793a;
import p347t.C7227a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.sug.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4785c extends AbstractC4613c {
    /* renamed from: a */
    private void m13457a(SuggestionSearchOption suggestionSearchOption) {
        this.f12857c.m13495a("query", suggestionSearchOption.mKeyword);
        this.f12857c.m13495a("region", suggestionSearchOption.mCity);
        LatLng latLng = suggestionSearchOption.mLocation;
        if (latLng != null) {
            LatLng latLng2 = new LatLng(latLng.latitude, latLng.longitude);
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                latLng2 = CoordTrans.gcjToBaidu(latLng2);
            }
            this.f12857c.m13495a(MapController.LOCATION_LAYER_TAG, latLng2.latitude + "," + latLng2.longitude);
        }
        boolean zBooleanValue = suggestionSearchOption.mCityLimit.booleanValue();
        String str = C7227a.f22671k;
        if (zBooleanValue) {
            this.f12857c.m13495a("city_limit", C7227a.f22670j);
        } else {
            this.f12857c.m13495a("city_limit", C7227a.f22671k);
        }
        this.f12857c.m13495a(TypedValues.TransitionType.S_FROM, "android_map_sdk");
        this.f12857c.m13495a("output", "json");
        C4793a c4793a = this.f12857c;
        if (suggestionSearchOption.isExtendAdcode()) {
            str = C7227a.f22670j;
        }
        c4793a.m13495a("extensions_adcode", str);
    }

    public C4785c(SuggestionSearchOption suggestionSearchOption) {
        m13457a(suggestionSearchOption);
    }

    @Override // com.baidu.platform.base.AbstractC4613c
    /* renamed from: a */
    public String mo12746a(InterfaceC4791c interfaceC4791c) {
        return interfaceC4791c.mo13482l();
    }
}
