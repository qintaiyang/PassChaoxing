package com.baidu.platform.core.route;

import android.text.TextUtils;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.route.MassTransitRoutePlanOption;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.platform.base.AbstractC5139c;
import com.baidu.platform.domain.InterfaceC5317c;
import p1133ys.C41761b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.route.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5296h extends AbstractC5139c {
    /* renamed from: a */
    private void m16709a(MassTransitRoutePlanOption massTransitRoutePlanOption) {
        LatLng location = massTransitRoutePlanOption.mFrom.getLocation();
        if (location != null) {
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                location = CoordTrans.gcjToBaidu(location);
            }
            this.f14584c.m16776a("origin", location.latitude + "," + location.longitude);
        } else {
            this.f14584c.m16776a("origin", massTransitRoutePlanOption.mFrom.getName());
        }
        if (massTransitRoutePlanOption.mFrom.getCity() != null) {
            this.f14584c.m16776a("origin_region", massTransitRoutePlanOption.mFrom.getCity());
        }
        if (!TextUtils.isEmpty(massTransitRoutePlanOption.mFrom.getPoiId())) {
            this.f14584c.m16776a("origin_uid", massTransitRoutePlanOption.mFrom.getPoiId());
        }
        LatLng location2 = massTransitRoutePlanOption.mTo.getLocation();
        if (location2 != null) {
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                location2 = CoordTrans.gcjToBaidu(location2);
            }
            this.f14584c.m16776a(C41761b.f151458f, location2.latitude + "," + location2.longitude);
        } else {
            this.f14584c.m16776a(C41761b.f151458f, massTransitRoutePlanOption.mTo.getName());
        }
        if (massTransitRoutePlanOption.mTo.getCity() != null) {
            this.f14584c.m16776a("destination_region", massTransitRoutePlanOption.mTo.getCity());
        }
        if (!TextUtils.isEmpty(massTransitRoutePlanOption.mTo.getPoiId())) {
            this.f14584c.m16776a("destination_uid", massTransitRoutePlanOption.mTo.getPoiId());
        }
        this.f14584c.m16776a("tactics_incity", massTransitRoutePlanOption.mTacticsIncity.getInt() + "");
        this.f14584c.m16776a("tactics_intercity", massTransitRoutePlanOption.mTacticsIntercity.getInt() + "");
        this.f14584c.m16776a("trans_type_intercity", massTransitRoutePlanOption.mTransTypeIntercity.getInt() + "");
        this.f14584c.m16776a("page_index", massTransitRoutePlanOption.mPageIndex + "");
        this.f14584c.m16776a("page_size", massTransitRoutePlanOption.mPageSize + "");
        this.f14584c.m16776a("coord_type", massTransitRoutePlanOption.mCoordType);
        this.f14584c.m16776a("output", "json");
        this.f14584c.m16776a("from", "android_map_sdk");
    }

    public C5296h(MassTransitRoutePlanOption massTransitRoutePlanOption) {
        m16709a(massTransitRoutePlanOption);
    }

    @Override // com.baidu.platform.base.AbstractC5139c
    /* renamed from: a */
    public String mo16027a(InterfaceC5317c interfaceC5317c) {
        return interfaceC5317c.mo16765n();
    }
}
