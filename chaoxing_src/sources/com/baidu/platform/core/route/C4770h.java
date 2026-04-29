package com.baidu.platform.core.route;

import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.route.MassTransitRoutePlanOption;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.platform.base.AbstractC4613c;
import com.baidu.platform.domain.InterfaceC4791c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.route.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4770h extends AbstractC4613c {
    /* renamed from: a */
    private void m13428a(MassTransitRoutePlanOption massTransitRoutePlanOption) {
        LatLng location = massTransitRoutePlanOption.mFrom.getLocation();
        if (location != null) {
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                location = CoordTrans.gcjToBaidu(location);
            }
            this.f12857c.m13495a("origin", location.latitude + "," + location.longitude);
        } else {
            this.f12857c.m13495a("origin", massTransitRoutePlanOption.mFrom.getName());
        }
        if (massTransitRoutePlanOption.mFrom.getCity() != null) {
            this.f12857c.m13495a("origin_region", massTransitRoutePlanOption.mFrom.getCity());
        }
        if (!TextUtils.isEmpty(massTransitRoutePlanOption.mFrom.getPoiId())) {
            this.f12857c.m13495a("origin_uid", massTransitRoutePlanOption.mFrom.getPoiId());
        }
        LatLng location2 = massTransitRoutePlanOption.mTo.getLocation();
        if (location2 != null) {
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                location2 = CoordTrans.gcjToBaidu(location2);
            }
            this.f12857c.m13495a("destination", location2.latitude + "," + location2.longitude);
        } else {
            this.f12857c.m13495a("destination", massTransitRoutePlanOption.mTo.getName());
        }
        if (massTransitRoutePlanOption.mTo.getCity() != null) {
            this.f12857c.m13495a("destination_region", massTransitRoutePlanOption.mTo.getCity());
        }
        if (!TextUtils.isEmpty(massTransitRoutePlanOption.mTo.getPoiId())) {
            this.f12857c.m13495a("destination_uid", massTransitRoutePlanOption.mTo.getPoiId());
        }
        this.f12857c.m13495a("tactics_incity", massTransitRoutePlanOption.mTacticsIncity.getInt() + "");
        this.f12857c.m13495a("tactics_intercity", massTransitRoutePlanOption.mTacticsIntercity.getInt() + "");
        this.f12857c.m13495a("trans_type_intercity", massTransitRoutePlanOption.mTransTypeIntercity.getInt() + "");
        this.f12857c.m13495a("page_index", massTransitRoutePlanOption.mPageIndex + "");
        this.f12857c.m13495a("page_size", massTransitRoutePlanOption.mPageSize + "");
        this.f12857c.m13495a("coord_type", massTransitRoutePlanOption.mCoordType);
        this.f12857c.m13495a("output", "json");
        this.f12857c.m13495a(TypedValues.TransitionType.S_FROM, "android_map_sdk");
    }

    public C4770h(MassTransitRoutePlanOption massTransitRoutePlanOption) {
        m13428a(massTransitRoutePlanOption);
    }

    @Override // com.baidu.platform.base.AbstractC4613c
    /* renamed from: a */
    public String mo12746a(InterfaceC4791c interfaceC4791c) {
        return interfaceC4791c.mo13484n();
    }
}
