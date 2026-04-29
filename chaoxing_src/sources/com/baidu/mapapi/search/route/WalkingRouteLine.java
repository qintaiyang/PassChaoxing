package com.baidu.mapapi.search.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.RouteLine;
import com.baidu.mapapi.search.core.RouteNode;
import com.baidu.mapapi.search.core.RouteStep;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class WalkingRouteLine extends RouteLine<WalkingStep> implements Parcelable {
    public static final Parcelable.Creator<WalkingRouteLine> CREATOR = new C4946a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class WalkingStep extends RouteStep implements Parcelable {
        public static final Parcelable.Creator<WalkingStep> CREATOR = new C4945a();

        /* renamed from: d */
        private int f13681d;

        /* renamed from: e */
        private RouteNode f13682e;

        /* renamed from: f */
        private RouteNode f13683f;

        /* renamed from: g */
        private String f13684g;

        /* renamed from: h */
        private String f13685h;

        /* renamed from: i */
        private String f13686i;

        /* renamed from: j */
        private String f13687j;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.baidu.mapapi.search.route.WalkingRouteLine$WalkingStep$a */
        public static class C4945a implements Parcelable.Creator<WalkingStep> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public WalkingStep createFromParcel(Parcel parcel) {
                return new WalkingStep(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public WalkingStep[] newArray(int i11) {
                return new WalkingStep[i11];
            }
        }

        public WalkingStep() {
        }

        @Override // com.baidu.mapapi.search.core.RouteStep, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.baidu.mapapi.search.core.RouteStep, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, 1);
            parcel.writeInt(this.f13681d);
            parcel.writeParcelable(this.f13682e, 1);
            parcel.writeParcelable(this.f13683f, 1);
            parcel.writeString(this.f13684g);
            parcel.writeString(this.f13685h);
            parcel.writeString(this.f13686i);
            parcel.writeString(this.f13687j);
        }

        public WalkingStep(Parcel parcel) {
            super(parcel);
            this.f13681d = parcel.readInt();
            this.f13682e = (RouteNode) parcel.readParcelable(RouteNode.class.getClassLoader());
            this.f13683f = (RouteNode) parcel.readParcelable(RouteNode.class.getClassLoader());
            this.f13684g = parcel.readString();
            this.f13685h = parcel.readString();
            this.f13686i = parcel.readString();
            this.f13687j = parcel.readString();
        }

        public int getDirection() {
            return this.f13681d;
        }

        public RouteNode getEntrance() {
            return this.f13682e;
        }

        public String getEntranceInstructions() {
            return this.f13685h;
        }

        public RouteNode getExit() {
            return this.f13683f;
        }

        public String getExitInstructions() {
            return this.f13686i;
        }

        public String getInstructions() {
            return this.f13687j;
        }

        @Override // com.baidu.mapapi.search.core.RouteStep
        public List<LatLng> getWayPoints() {
            if (this.mWayPoints == null) {
                this.mWayPoints = CoordUtil.decodeLocationList(this.f13684g);
            }
            return this.mWayPoints;
        }

        public void setDirection(int i11) {
            this.f13681d = i11;
        }

        public void setEntrance(RouteNode routeNode) {
            this.f13682e = routeNode;
        }

        public void setEntranceInstructions(String str) {
            this.f13685h = str;
        }

        public void setExit(RouteNode routeNode) {
            this.f13683f = routeNode;
        }

        public void setExitInstructions(String str) {
            this.f13686i = str;
        }

        public void setInstructions(String str) {
            this.f13687j = str;
        }

        public void setPathString(String str) {
            this.f13684g = str;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.route.WalkingRouteLine$a */
    public static class C4946a implements Parcelable.Creator<WalkingRouteLine> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WalkingRouteLine createFromParcel(Parcel parcel) {
            return new WalkingRouteLine(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WalkingRouteLine[] newArray(int i11) {
            return new WalkingRouteLine[i11];
        }
    }

    public WalkingRouteLine() {
    }

    @Override // com.baidu.mapapi.search.core.RouteLine, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public WalkingRouteLine(Parcel parcel) {
        super(parcel);
    }

    @Override // com.baidu.mapapi.search.core.RouteLine, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        super.setType(RouteLine.TYPE.WALKSTEP);
        super.writeToParcel(parcel, 1);
    }

    @Override // com.baidu.mapapi.search.core.RouteLine
    public List<WalkingStep> getAllStep() {
        return super.getAllStep();
    }
}
