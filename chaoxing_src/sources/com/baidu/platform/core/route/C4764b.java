package com.baidu.platform.core.route;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.route.BikingRoutePlanOption;
import com.baidu.mapapi.search.route.PlanNode;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.platform.base.AbstractC4613c;
import com.baidu.platform.domain.InterfaceC4791c;
import com.baidu.platform.util.C4793a;
import java.util.List;
import p284n2.C6273f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.core.route.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4764b extends AbstractC4613c {
    /* renamed from: a */
    private void m13405a(BikingRoutePlanOption bikingRoutePlanOption) {
        this.f12857c.m13495a("mode", "riding");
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
                this.f12857c.m13495a("origin", location.latitude + "," + location.longitude);
            }
        } else {
            this.f12857c.m13495a("origin", planNode.getName());
            this.f12857c.m13495a("origin_region", planNode.getCity());
        }
        if (planNode.getPoiId() != null && planNode.getPoiId().length() > 0) {
            this.f12857c.m13495a("origin_uid", planNode.getPoiId());
        }
        LatLng location2 = planNode2.getLocation();
        if (location2 != null) {
            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                location2 = CoordTrans.gcjToBaidu(location2);
            }
            if (location2 != null) {
                this.f12857c.m13495a("destination", location2.latitude + "," + location2.longitude);
            }
        } else {
            this.f12857c.m13495a("destination", planNode2.getName());
            this.f12857c.m13495a("destination_region", planNode2.getCity());
        }
        if (planNode2.getPoiId() != null && planNode2.getPoiId().length() > 0) {
            this.f12857c.m13495a("destination_uid", planNode2.getPoiId());
        }
        int i9 = bikingRoutePlanOption.mRidingType;
        if (i9 == 1) {
            this.f12857c.m13495a("riding_type", String.valueOf(i9));
        }
        List<PlanNode> wayPoints = bikingRoutePlanOption.getWayPoints();
        if (wayPoints != null) {
            StringBuilder sb = new StringBuilder();
            for (int i10 = 0; i10 < wayPoints.size(); i10++) {
                PlanNode planNode3 = wayPoints.get(i10);
                if (i10 == 0) {
                    sb.append(m13404a(planNode3, this.f12857c));
                } else {
                    sb.append("|");
                    sb.append(m13404a(planNode3, this.f12857c));
                }
            }
            this.f12857c.m13495a("waypoints", sb.toString());
        }
        this.f12857c.m13495a("output", "json");
        this.f12857c.m13495a(TypedValues.TransitionType.S_FROM, "android_map_sdk");
    }

    public C4764b(BikingRoutePlanOption bikingRoutePlanOption) {
        m13405a(bikingRoutePlanOption);
    }

    /* renamed from: a */
    private String m13404a(PlanNode planNode, C4793a c4793a) {
        if (planNode != null && c4793a != null) {
            LatLng location = planNode.getLocation();
            String poiId = planNode.getPoiId() != null ? planNode.getPoiId() : "";
            if (location != null) {
                if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                    location = CoordTrans.gcjToBaidu(location);
                }
                if (location != null) {
                    return location.latitude + "," + location.longitude + C6273f.f19308b + poiId;
                }
            } else {
                String cityCode = planNode.getCityCode() != null ? planNode.getCityCode() : "";
                String cityName = planNode.getCityName() != null ? planNode.getCityName() : "";
                if (planNode.getName() != null && planNode.getName().length() > 0) {
                    return planNode.getName() + C6273f.f19308b + poiId + C6273f.f19308b + cityName + C6273f.f19308b + cityCode;
                }
            }
        }
        return "";
    }

    @Override // com.baidu.platform.base.AbstractC4613c
    /* renamed from: a */
    public String mo12746a(InterfaceC4791c interfaceC4791c) {
        return interfaceC4791c.mo13472b();
    }
}
