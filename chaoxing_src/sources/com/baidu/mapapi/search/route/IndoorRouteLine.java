package com.baidu.mapapi.search.route;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.RouteLine;
import com.baidu.mapapi.search.core.RouteNode;
import com.baidu.mapapi.search.core.RouteStep;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"ParcelCreator"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class IndoorRouteLine extends RouteLine<IndoorRouteStep> {
    public static final Parcelable.Creator<IndoorRouteLine> CREATOR = new C4934a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class IndoorRouteStep extends RouteStep {

        /* renamed from: d */
        private RouteNode f13614d;

        /* renamed from: e */
        private RouteNode f13615e;

        /* renamed from: f */
        private String f13616f;

        /* renamed from: g */
        private String f13617g;

        /* renamed from: h */
        private String f13618h;

        /* renamed from: i */
        private List<IndoorStepNode> f13619i;

        /* renamed from: j */
        private List<Double> f13620j;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static class IndoorStepNode {

            /* renamed from: a */
            private String f13621a;

            /* renamed from: b */
            private int f13622b;

            /* renamed from: c */
            private LatLng f13623c;

            /* renamed from: d */
            private String f13624d;

            public String getDetail() {
                return this.f13624d;
            }

            public LatLng getLocation() {
                return this.f13623c;
            }

            public String getName() {
                return this.f13621a;
            }

            public int getType() {
                return this.f13622b;
            }

            public void setDetail(String str) {
                this.f13624d = str;
            }

            public void setLocation(LatLng latLng) {
                this.f13623c = latLng;
            }

            public void setName(String str) {
                this.f13621a = str;
            }

            public void setType(int i11) {
                this.f13622b = i11;
            }
        }

        /* renamed from: a */
        private List<LatLng> m14661a(List<Double> list) {
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < list.size(); i11 += 2) {
                arrayList.add(new LatLng(list.get(i11).doubleValue(), list.get(i11 + 1).doubleValue()));
            }
            return arrayList;
        }

        public String getBuildingId() {
            return this.f13618h;
        }

        public RouteNode getEntrace() {
            return this.f13614d;
        }

        public RouteNode getExit() {
            return this.f13615e;
        }

        public String getFloorId() {
            return this.f13617g;
        }

        public String getInstructions() {
            return this.f13616f;
        }

        public List<IndoorStepNode> getStepNodes() {
            return this.f13619i;
        }

        @Override // com.baidu.mapapi.search.core.RouteStep
        public List<LatLng> getWayPoints() {
            if (this.mWayPoints == null) {
                this.mWayPoints = m14661a(this.f13620j);
            }
            return this.mWayPoints;
        }

        public void setBuildingId(String str) {
            this.f13618h = str;
        }

        public void setEntrace(RouteNode routeNode) {
            this.f13614d = routeNode;
        }

        public void setExit(RouteNode routeNode) {
            this.f13615e = routeNode;
        }

        public void setFloorId(String str) {
            this.f13617g = str;
        }

        public void setInstructions(String str) {
            this.f13616f = str;
        }

        public void setPath(List<Double> list) {
            this.f13620j = list;
        }

        public void setStepNodes(List<IndoorStepNode> list) {
            this.f13619i = list;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.route.IndoorRouteLine$a */
    public static class C4934a implements Parcelable.Creator<IndoorRouteLine> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public IndoorRouteLine createFromParcel(Parcel parcel) {
            return new IndoorRouteLine(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public IndoorRouteLine[] newArray(int i11) {
            return new IndoorRouteLine[i11];
        }
    }

    public IndoorRouteLine() {
        setType(RouteLine.TYPE.WALKSTEP);
    }

    @Override // com.baidu.mapapi.search.core.RouteLine, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public IndoorRouteLine(Parcel parcel) {
        super(parcel);
    }

    @Override // com.baidu.mapapi.search.core.RouteLine
    public List<IndoorRouteStep> getAllStep() {
        return super.getAllStep();
    }

    @Override // com.baidu.mapapi.search.core.RouteLine, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
    }
}
