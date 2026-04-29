package com.baidu.platform.core.recommendstop;

import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.recommendstop.RecommendStopSearchOption;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.platform.base.AbstractC5139c;
import com.baidu.platform.domain.InterfaceC5317c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.recommendstop.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5288c extends AbstractC5139c {
    /* renamed from: a */
    private void m16677a(RecommendStopSearchOption recommendStopSearchOption) {
        if (recommendStopSearchOption != null && recommendStopSearchOption.mLocation != null) {
            LatLng latLng = new LatLng(recommendStopSearchOption.getLocation().latitude, recommendStopSearchOption.getLocation().longitude);
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                latLng = CoordTrans.gcjToBaidu(latLng);
            }
            this.f14584c.m16776a("location", latLng.longitude + "," + latLng.latitude);
            this.f14584c.m16776a("station_info", recommendStopSearchOption.isNeedStationInfo() ? "1" : "0");
        }
        this.f14584c.m16776a("coordtype", "bd09ll");
        this.f14584c.m16776a("from", "android_map_sdk");
        this.f14584c.m16776a("output", "json");
    }

    public C5288c(RecommendStopSearchOption recommendStopSearchOption) {
        m16677a(recommendStopSearchOption);
    }

    @Override // com.baidu.platform.base.AbstractC5139c
    /* renamed from: a */
    public String mo16027a(InterfaceC5317c interfaceC5317c) {
        return interfaceC5317c.mo16755d();
    }
}
