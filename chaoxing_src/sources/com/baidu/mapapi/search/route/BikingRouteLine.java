package com.baidu.mapapi.search.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.RouteLine;
import com.baidu.mapapi.search.core.RouteNode;
import com.baidu.mapapi.search.core.RouteStep;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BikingRouteLine extends RouteLine<BikingStep> implements Parcelable {
    public static final Parcelable.Creator<BikingRouteLine> CREATOR = new C4929a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class BikingStep extends RouteStep implements Parcelable {
        public static final Parcelable.Creator<BikingStep> CREATOR = new C4928a();

        /* renamed from: d */
        private int f13573d;

        /* renamed from: e */
        private RouteNode f13574e;

        /* renamed from: f */
        private RouteNode f13575f;

        /* renamed from: g */
        private String f13576g;

        /* renamed from: h */
        private String f13577h;

        /* renamed from: i */
        private String f13578i;

        /* renamed from: j */
        private String f13579j;

        /* renamed from: k */
        private String f13580k;

        /* renamed from: l */
        private String f13581l;

        /* renamed from: m */
        private int f13582m;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.baidu.mapapi.search.route.BikingRouteLine$BikingStep$a */
        public static class C4928a implements Parcelable.Creator<BikingStep> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public BikingStep createFromParcel(Parcel parcel) {
                return new BikingStep(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public BikingStep[] newArray(int i11) {
                return new BikingStep[i11];
            }
        }

        public BikingStep() {
        }

        /* renamed from: a */
        private List<LatLng> m14646a(String str) {
            if (str != null && str.length() != 0) {
                ArrayList arrayList = new ArrayList();
                String[] strArrSplit = str.split(";");
                if (strArrSplit != null && strArrSplit.length != 0) {
                    for (String str2 : strArrSplit) {
                        String[] strArrSplit2 = str2.split(",");
                        if (strArrSplit2 != null && strArrSplit2.length >= 2) {
                            LatLng latLng = new LatLng(Double.valueOf(strArrSplit2[1]).doubleValue(), Double.valueOf(strArrSplit2[0]).doubleValue());
                            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                                latLng = CoordTrans.baiduToGcj(latLng);
                            }
                            arrayList.add(latLng);
                        }
                    }
                    return arrayList;
                }
            }
            return null;
        }

        @Override // com.baidu.mapapi.search.core.RouteStep, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.baidu.mapapi.search.core.RouteStep, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, 1);
            parcel.writeInt(this.f13573d);
            parcel.writeParcelable(this.f13574e, 1);
            parcel.writeParcelable(this.f13575f, 1);
            parcel.writeString(this.f13576g);
            parcel.writeString(this.f13577h);
            parcel.writeString(this.f13578i);
            parcel.writeString(this.f13579j);
            parcel.writeString(this.f13580k);
        }

        public BikingStep(Parcel parcel) {
            super(parcel);
            this.f13573d = parcel.readInt();
            this.f13574e = (RouteNode) parcel.readParcelable(RouteNode.class.getClassLoader());
            this.f13575f = (RouteNode) parcel.readParcelable(RouteNode.class.getClassLoader());
            this.f13576g = parcel.readString();
            this.f13577h = parcel.readString();
            this.f13578i = parcel.readString();
            this.f13579j = parcel.readString();
            this.f13580k = parcel.readString();
        }

        public int getDirection() {
            return this.f13573d;
        }

        public RouteNode getEntrance() {
            return this.f13574e;
        }

        public String getEntranceInstructions() {
            return this.f13577h;
        }

        public RouteNode getExit() {
            return this.f13575f;
        }

        public String getExitInstructions() {
            return this.f13578i;
        }

        public String getInstructions() {
            return this.f13579j;
        }

        public String getRestrictionsInfo() {
            return this.f13581l;
        }

        public int getRestrictionsStatus() {
            return this.f13582m;
        }

        public String getTurnType() {
            return this.f13580k;
        }

        @Override // com.baidu.mapapi.search.core.RouteStep
        public List<LatLng> getWayPoints() {
            if (this.mWayPoints == null) {
                this.mWayPoints = m14646a(this.f13576g);
            }
            return this.mWayPoints;
        }

        public void setDirection(int i11) {
            this.f13573d = i11;
        }

        public void setEntrance(RouteNode routeNode) {
            this.f13574e = routeNode;
        }

        public void setEntranceInstructions(String str) {
            this.f13577h = str;
        }

        public void setExit(RouteNode routeNode) {
            this.f13575f = routeNode;
        }

        public void setExitInstructions(String str) {
            this.f13578i = str;
        }

        public void setInstructions(String str) {
            this.f13579j = str;
        }

        public void setPathString(String str) {
            this.f13576g = str;
        }

        public void setRestrictionsInfo(String str) {
            this.f13581l = str;
        }

        public void setRestrictionsStatus(int i11) {
            this.f13582m = i11;
        }

        public void setTurnType(String str) {
            this.f13580k = str;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.route.BikingRouteLine$a */
    public static class C4929a implements Parcelable.Creator<BikingRouteLine> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BikingRouteLine createFromParcel(Parcel parcel) {
            return new BikingRouteLine(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BikingRouteLine[] newArray(int i11) {
            return new BikingRouteLine[i11];
        }
    }

    public BikingRouteLine() {
    }

    @Override // com.baidu.mapapi.search.core.RouteLine, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BikingRouteLine(Parcel parcel) {
        super(parcel);
    }

    @Override // com.baidu.mapapi.search.core.RouteLine, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        super.setType(RouteLine.TYPE.BIKINGSTEP);
        super.writeToParcel(parcel, 1);
    }

    @Override // com.baidu.mapapi.search.core.RouteLine
    public List<BikingStep> getAllStep() {
        return super.getAllStep();
    }
}
