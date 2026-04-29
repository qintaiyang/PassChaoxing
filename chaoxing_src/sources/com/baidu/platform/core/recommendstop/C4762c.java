package com.baidu.platform.core.recommendstop;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.recommendstop.RecommendStopSearchOption;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.platform.base.AbstractC4613c;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.domain.InterfaceC4791c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.recommendstop.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4762c extends AbstractC4613c {
    /* renamed from: a */
    private void m13396a(RecommendStopSearchOption recommendStopSearchOption) {
        if (recommendStopSearchOption != null && recommendStopSearchOption.mLocation != null) {
            LatLng latLng = new LatLng(recommendStopSearchOption.getLocation().latitude, recommendStopSearchOption.getLocation().longitude);
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                latLng = CoordTrans.gcjToBaidu(latLng);
            }
            this.f12857c.m13495a(MapController.LOCATION_LAYER_TAG, latLng.longitude + "," + latLng.latitude);
            this.f12857c.m13495a("station_info", recommendStopSearchOption.isNeedStationInfo() ? "1" : "0");
        }
        this.f12857c.m13495a("coordtype", "bd09ll");
        this.f12857c.m13495a(TypedValues.TransitionType.S_FROM, "android_map_sdk");
        this.f12857c.m13495a("output", "json");
    }

    public C4762c(RecommendStopSearchOption recommendStopSearchOption) {
        m13396a(recommendStopSearchOption);
    }

    @Override // com.baidu.platform.base.AbstractC4613c
    /* renamed from: a */
    public String mo12746a(InterfaceC4791c interfaceC4791c) {
        return interfaceC4791c.mo13474d();
    }
}
