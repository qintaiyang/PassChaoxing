package com.baidu.platform.core.building;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.building.BuildingSearchOption;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.platform.base.AbstractC4613c;
import com.baidu.platform.domain.InterfaceC4791c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.building.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4740c extends AbstractC4613c {
    /* renamed from: a */
    private void m13352a(BuildingSearchOption buildingSearchOption) {
        if (buildingSearchOption == null) {
            return;
        }
        LatLng latLng = buildingSearchOption.getLatLng();
        if (latLng != null) {
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                latLng = CoordTrans.gcjToBaidu(latLng);
            }
            this.f12857c.m13495a("latitude", latLng.latitude + "");
            this.f12857c.m13495a("longitude", latLng.longitude + "");
        }
        this.f12857c.m13495a("coord_type", "bd09ll");
        this.f12857c.m13495a(TypedValues.TransitionType.S_FROM, "android_map_sdk");
        this.f12857c.m13495a("output", "json");
        this.f12857c.m13495a("data_set", "building");
    }

    public C4740c(BuildingSearchOption buildingSearchOption) {
        m13352a(buildingSearchOption);
    }

    @Override // com.baidu.platform.base.AbstractC4613c
    /* renamed from: a */
    public String mo12746a(InterfaceC4791c interfaceC4791c) {
        return interfaceC4791c.mo13475e();
    }
}
