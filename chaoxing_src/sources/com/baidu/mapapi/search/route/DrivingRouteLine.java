package com.baidu.mapapi.search.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.RouteLine;
import com.baidu.mapapi.search.core.RouteNode;
import com.baidu.mapapi.search.core.RouteStep;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class DrivingRouteLine extends RouteLine<DrivingStep> implements Parcelable {
    public static final Parcelable.Creator<DrivingRouteLine> CREATOR = new C4932a();

    /* renamed from: h */
    private boolean f13587h;

    /* renamed from: i */
    private List<RouteNode> f13588i;

    /* renamed from: j */
    private int f13589j;

    /* renamed from: k */
    private int f13590k;

    /* renamed from: l */
    private int f13591l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class DrivingStep extends RouteStep implements Parcelable {
        public static final Parcelable.Creator<DrivingStep> CREATOR = new C4931a();

        /* renamed from: d */
        private int f13592d;

        /* renamed from: e */
        private RouteNode f13593e;

        /* renamed from: f */
        private RouteNode f13594f;

        /* renamed from: g */
        private String f13595g;

        /* renamed from: h */
        private String f13596h;

        /* renamed from: i */
        private String f13597i;

        /* renamed from: j */
        private String f13598j;

        /* renamed from: k */
        private int f13599k;

        /* renamed from: l */
        List<LatLng> f13600l;

        /* renamed from: m */
        int[] f13601m;

        /* renamed from: n */
        private int f13602n;

        /* renamed from: o */
        private String f13603o;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.baidu.mapapi.search.route.DrivingRouteLine$DrivingStep$a */
        public static class C4931a implements Parcelable.Creator<DrivingStep> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public DrivingStep createFromParcel(Parcel parcel) {
                return new DrivingStep(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public DrivingStep[] newArray(int i11) {
                return new DrivingStep[i11];
            }
        }

        public DrivingStep() {
        }

        @Override // com.baidu.mapapi.search.core.RouteStep, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public DrivingStep(Parcel parcel) {
            super(parcel);
            this.f13592d = parcel.readInt();
            this.f13593e = (RouteNode) parcel.readParcelable(RouteNode.class.getClassLoader());
            this.f13594f = (RouteNode) parcel.readParcelable(RouteNode.class.getClassLoader());
            this.f13595g = parcel.readString();
            this.f13596h = parcel.readString();
            this.f13597i = parcel.readString();
            this.f13598j = parcel.readString();
            this.f13599k = parcel.readInt();
            this.f13600l = parcel.createTypedArrayList(LatLng.CREATOR);
            this.f13601m = parcel.createIntArray();
            this.f13602n = parcel.readInt();
            this.f13603o = parcel.readString();
        }

        public int getDirection() {
            return this.f13592d;
        }

        public RouteNode getEntrance() {
            return this.f13593e;
        }

        public String getEntranceInstructions() {
            return this.f13596h;
        }

        public RouteNode getExit() {
            return this.f13594f;
        }

        public String getExitInstructions() {
            return this.f13597i;
        }

        public String getInstructions() {
            return this.f13598j;
        }

        public int getNumTurns() {
            return this.f13599k;
        }

        public int getRoadLevel() {
            return this.f13602n;
        }

        public String getRoadName() {
            return this.f13603o;
        }

        public int[] getTrafficList() {
            return this.f13601m;
        }

        @Override // com.baidu.mapapi.search.core.RouteStep
        public List<LatLng> getWayPoints() {
            if (this.mWayPoints == null) {
                this.mWayPoints = CoordUtil.decodeLocationList(this.f13595g);
            }
            return this.f13600l;
        }

        public void setDirection(int i11) {
            this.f13592d = i11;
        }

        public void setEntrance(RouteNode routeNode) {
            this.f13593e = routeNode;
        }

        public void setEntranceInstructions(String str) {
            this.f13596h = str;
        }

        public void setExit(RouteNode routeNode) {
            this.f13594f = routeNode;
        }

        public void setExitInstructions(String str) {
            this.f13597i = str;
        }

        public void setInstructions(String str) {
            this.f13598j = str;
        }

        public void setNumTurns(int i11) {
            this.f13599k = i11;
        }

        public void setPathList(List<LatLng> list) {
            this.f13600l = list;
        }

        public void setPathString(String str) {
            this.f13595g = str;
        }

        public void setRoadLevel(int i11) {
            this.f13602n = i11;
        }

        public void setRoadName(String str) {
            this.f13603o = str;
        }

        public void setTrafficList(int[] iArr) {
            this.f13601m = iArr;
        }

        @Override // com.baidu.mapapi.search.core.RouteStep, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f13592d);
            parcel.writeParcelable(this.f13593e, 1);
            parcel.writeParcelable(this.f13594f, 1);
            parcel.writeString(this.f13595g);
            parcel.writeString(this.f13596h);
            parcel.writeString(this.f13597i);
            parcel.writeString(this.f13598j);
            parcel.writeInt(this.f13599k);
            parcel.writeTypedList(this.f13600l);
            parcel.writeIntArray(this.f13601m);
            parcel.writeInt(this.f13602n);
            parcel.writeString(this.f13603o);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.route.DrivingRouteLine$a */
    public static class C4932a implements Parcelable.Creator<DrivingRouteLine> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DrivingRouteLine createFromParcel(Parcel parcel) {
            return new DrivingRouteLine(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DrivingRouteLine[] newArray(int i11) {
            return new DrivingRouteLine[i11];
        }
    }

    public DrivingRouteLine() {
    }

    @Override // com.baidu.mapapi.search.core.RouteLine, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DrivingRouteLine(Parcel parcel) {
        super(parcel);
        this.f13587h = parcel.readByte() != 0;
        ArrayList arrayList = new ArrayList();
        this.f13588i = arrayList;
        parcel.readList(arrayList, RouteNode.class.getClassLoader());
        this.f13589j = parcel.readInt();
        this.f13590k = parcel.readInt();
        this.f13591l = parcel.readInt();
    }

    public int getCongestionDistance() {
        return this.f13589j;
    }

    public int getLightNum() {
        return this.f13590k;
    }

    public int getToll() {
        return this.f13591l;
    }

    public List<RouteNode> getWayPoints() {
        return this.f13588i;
    }

    @Deprecated
    public boolean isSupportTraffic() {
        return this.f13587h;
    }

    public void setCongestionDistance(int i11) {
        this.f13589j = i11;
    }

    public void setLightNum(int i11) {
        this.f13590k = i11;
    }

    public void setSupportTraffic(boolean z11) {
        this.f13587h = z11;
    }

    public void setToll(int i11) {
        this.f13591l = i11;
    }

    public void setWayPoints(List<RouteNode> list) {
        this.f13588i = list;
    }

    @Override // com.baidu.mapapi.search.core.RouteLine, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        super.setType(RouteLine.TYPE.DRIVESTEP);
        super.writeToParcel(parcel, i11);
        parcel.writeByte(this.f13587h ? (byte) 1 : (byte) 0);
        parcel.writeList(this.f13588i);
        parcel.writeInt(this.f13589j);
        parcel.writeInt(this.f13590k);
        parcel.writeInt(this.f13591l);
    }
}
