package com.baidu.mapapi.navi;

import android.text.TextUtils;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class NaviParaOption {

    /* renamed from: a */
    LatLng f13375a;

    /* renamed from: b */
    String f13376b;

    /* renamed from: c */
    String f13377c;

    /* renamed from: d */
    LatLng f13378d;

    /* renamed from: e */
    String f13379e;

    /* renamed from: f */
    String f13380f;

    /* renamed from: g */
    WayPoint f13381g;

    /* renamed from: h */
    NaviRoutePolicy f13382h = NaviRoutePolicy.DEFAULT;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum NaviRoutePolicy {
        BLK,
        TIME,
        DIS,
        FEE,
        HIGHWAY,
        DEFAULT
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.navi.NaviParaOption$a */
    public static /* synthetic */ class C4891a {

        /* renamed from: a */
        static final /* synthetic */ int[] f13384a;

        static {
            int[] iArr = new int[NaviRoutePolicy.values().length];
            f13384a = iArr;
            try {
                iArr[NaviRoutePolicy.BLK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13384a[NaviRoutePolicy.TIME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13384a[NaviRoutePolicy.DIS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13384a[NaviRoutePolicy.FEE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13384a[NaviRoutePolicy.HIGHWAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13384a[NaviRoutePolicy.DEFAULT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public NaviParaOption endName(String str) {
        this.f13379e = str;
        return this;
    }

    public NaviParaOption endPoint(LatLng latLng) {
        this.f13378d = latLng;
        return this;
    }

    public NaviParaOption endUid(String str) {
        this.f13380f = str;
        return this;
    }

    public String getEndName() {
        return this.f13379e;
    }

    public LatLng getEndPoint() {
        return this.f13378d;
    }

    public String getEndUid() {
        return this.f13380f;
    }

    public String getNaviRoutePolicy() {
        int i11 = C4891a.f13384a[this.f13382h.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? "DEFAULT" : "HIGHWAY" : "FEE" : "DIS" : "TIME" : "BLK";
    }

    public String getStartName() {
        return this.f13376b;
    }

    public LatLng getStartPoint() {
        return this.f13375a;
    }

    public String getStartUid() {
        return this.f13377c;
    }

    public JSONArray getWayPoint() {
        WayPoint wayPoint = this.f13381g;
        JSONArray jSONArray = null;
        if (wayPoint == null) {
            return null;
        }
        List<WayPointInfo> viaPoints = wayPoint.getViaPoints();
        if (viaPoints != null && viaPoints.size() != 0) {
            jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            for (int i11 = 0; i11 < viaPoints.size(); i11++) {
                WayPointInfo wayPointInfo = viaPoints.get(i11);
                if (wayPointInfo != null) {
                    try {
                        if (!TextUtils.isEmpty(wayPointInfo.getWayPointName())) {
                            jSONObject.put("name", wayPointInfo.getWayPointName());
                        }
                        LatLng latLng = wayPointInfo.getLatLng();
                        if (latLng != null) {
                            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                                latLng = CoordTrans.gcjToBaidu(latLng);
                            }
                            jSONObject.put("lng", latLng.longitude);
                            jSONObject.put("lat", latLng.latitude);
                            jSONArray.put(jSONObject);
                        }
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                }
            }
        }
        return jSONArray;
    }

    public NaviParaOption setNaviRoutePolicy(NaviRoutePolicy naviRoutePolicy) {
        this.f13382h = naviRoutePolicy;
        return this;
    }

    public NaviParaOption setWayPoint(WayPoint wayPoint) {
        if (wayPoint == null) {
            return null;
        }
        this.f13381g = wayPoint;
        return this;
    }

    public NaviParaOption startName(String str) {
        this.f13376b = str;
        return this;
    }

    public NaviParaOption startPoint(LatLng latLng) {
        this.f13375a = latLng;
        return this;
    }

    public NaviParaOption startUid(String str) {
        this.f13377c = str;
        return this;
    }
}
