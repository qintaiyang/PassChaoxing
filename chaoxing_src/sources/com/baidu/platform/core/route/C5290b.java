package com.baidu.platform.core.route;

import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.route.BikingRoutePlanOption;
import com.baidu.mapapi.search.route.PlanNode;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.platform.base.AbstractC5139c;
import com.baidu.platform.domain.InterfaceC5317c;
import com.baidu.platform.util.C5319a;
import java.util.List;
import p1133ys.C41761b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.route.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5290b extends AbstractC5139c {
    /* renamed from: a */
    private void m16686a(BikingRoutePlanOption bikingRoutePlanOption) {
        this.f14584c.m16776a("mode", "riding");
        PlanNode planNode = bikingRoutePlanOption.mFrom;
        PlanNode planNode2 = bikingRoutePlanOption.mTo;
        if (planNode == null || planNode2 == null) {
            return;
        }
        LatLng location = planNode.getLocation();
        if (location != null) {
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                location = CoordTrans.gcjToBaidu(location);
            }
            if (location != null) {
                this.f14584c.m16776a("origin", location.latitude + "," + location.longitude);
            }
        } else {
            this.f14584c.m16776a("origin", planNode.getName());
            this.f14584c.m16776a("origin_region", planNode.getCity());
        }
        if (planNode.getPoiId() != null && planNode.getPoiId().length() > 0) {
            this.f14584c.m16776a("origin_uid", planNode.getPoiId());
        }
        LatLng location2 = planNode2.getLocation();
        if (location2 != null) {
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                location2 = CoordTrans.gcjToBaidu(location2);
            }
            if (location2 != null) {
                this.f14584c.m16776a(C41761b.f151458f, location2.latitude + "," + location2.longitude);
            }
        } else {
            this.f14584c.m16776a(C41761b.f151458f, planNode2.getName());
            this.f14584c.m16776a("destination_region", planNode2.getCity());
        }
        if (planNode2.getPoiId() != null && planNode2.getPoiId().length() > 0) {
            this.f14584c.m16776a("destination_uid", planNode2.getPoiId());
        }
        int i11 = bikingRoutePlanOption.mRidingType;
        if (i11 == 1) {
            this.f14584c.m16776a("riding_type", String.valueOf(i11));
        }
        List<PlanNode> wayPoints = bikingRoutePlanOption.getWayPoints();
        if (wayPoints != null) {
            StringBuilder sb2 = new StringBuilder();
            for (int i12 = 0; i12 < wayPoints.size(); i12++) {
                PlanNode planNode3 = wayPoints.get(i12);
                if (i12 == 0) {
                    sb2.append(m16685a(planNode3, this.f14584c));
                } else {
                    sb2.append("|");
                    sb2.append(m16685a(planNode3, this.f14584c));
                }
            }
            this.f14584c.m16776a("waypoints", sb2.toString());
        }
        this.f14584c.m16776a("output", "json");
        this.f14584c.m16776a("from", "android_map_sdk");
    }

    public C5290b(BikingRoutePlanOption bikingRoutePlanOption) {
        m16686a(bikingRoutePlanOption);
    }

    /* renamed from: a */
    private String m16685a(PlanNode planNode, C5319a c5319a) {
        if (planNode != null && c5319a != null) {
            LatLng location = planNode.getLocation();
            String poiId = planNode.getPoiId() != null ? planNode.getPoiId() : "";
            if (location != null) {
                if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                    location = CoordTrans.gcjToBaidu(location);
                }
                if (location != null) {
                    return location.latitude + "," + location.longitude + ";" + poiId;
                }
            } else {
                String cityCode = planNode.getCityCode() != null ? planNode.getCityCode() : "";
                String cityName = planNode.getCityName() != null ? planNode.getCityName() : "";
                if (planNode.getName() != null && planNode.getName().length() > 0) {
                    return planNode.getName() + ";" + poiId + ";" + cityName + ";" + cityCode;
                }
            }
        }
        return "";
    }

    @Override // com.baidu.platform.base.AbstractC5139c
    /* renamed from: a */
    public String mo16027a(InterfaceC5317c interfaceC5317c) {
        return interfaceC5317c.mo16753b();
    }
}
