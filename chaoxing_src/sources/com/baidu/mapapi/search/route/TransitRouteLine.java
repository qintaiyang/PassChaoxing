package com.baidu.mapapi.search.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.RouteLine;
import com.baidu.mapapi.search.core.RouteNode;
import com.baidu.mapapi.search.core.RouteStep;
import com.baidu.mapapi.search.core.TaxiInfo;
import com.baidu.mapapi.search.core.VehicleInfo;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class TransitRouteLine extends RouteLine<TransitStep> implements Parcelable {
    public static final Parcelable.Creator<TransitRouteLine> CREATOR = new C4943a();

    /* renamed from: h */
    private TaxiInfo f13669h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class TransitStep extends RouteStep implements Parcelable {
        public static final Parcelable.Creator<TransitStep> CREATOR = new C4942a();

        /* renamed from: d */
        private VehicleInfo f13670d;

        /* renamed from: e */
        private RouteNode f13671e;

        /* renamed from: f */
        private RouteNode f13672f;

        /* renamed from: g */
        private TransitRouteStepType f13673g;

        /* renamed from: h */
        private String f13674h;

        /* renamed from: i */
        private String f13675i;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public enum TransitRouteStepType {
            BUSLINE,
            SUBWAY,
            WAKLING
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.baidu.mapapi.search.route.TransitRouteLine$TransitStep$a */
        public static class C4942a implements Parcelable.Creator<TransitStep> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public TransitStep createFromParcel(Parcel parcel) {
                return new TransitStep(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public TransitStep[] newArray(int i11) {
                return new TransitStep[i11];
            }
        }

        public TransitStep() {
        }

        @Override // com.baidu.mapapi.search.core.RouteStep, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public TransitStep(Parcel parcel) {
            super(parcel);
            this.f13670d = (VehicleInfo) parcel.readParcelable(VehicleInfo.class.getClassLoader());
            this.f13671e = (RouteNode) parcel.readParcelable(RouteNode.class.getClassLoader());
            this.f13672f = (RouteNode) parcel.readParcelable(RouteNode.class.getClassLoader());
            int i11 = parcel.readInt();
            this.f13673g = i11 == -1 ? null : TransitRouteStepType.values()[i11];
            this.f13674h = parcel.readString();
            this.f13675i = parcel.readString();
        }

        public RouteNode getEntrance() {
            return this.f13671e;
        }

        public RouteNode getExit() {
            return this.f13672f;
        }

        public String getInstructions() {
            return this.f13674h;
        }

        public TransitRouteStepType getStepType() {
            return this.f13673g;
        }

        public VehicleInfo getVehicleInfo() {
            return this.f13670d;
        }

        @Override // com.baidu.mapapi.search.core.RouteStep
        public List<LatLng> getWayPoints() {
            if (this.mWayPoints == null) {
                this.mWayPoints = CoordUtil.decodeLocationList(this.f13675i);
            }
            return this.mWayPoints;
        }

        public void setEntrace(RouteNode routeNode) {
            this.f13671e = routeNode;
        }

        public void setExit(RouteNode routeNode) {
            this.f13672f = routeNode;
        }

        public void setInstructions(String str) {
            this.f13674h = str;
        }

        public void setPathString(String str) {
            this.f13675i = str;
        }

        public void setStepType(TransitRouteStepType transitRouteStepType) {
            this.f13673g = transitRouteStepType;
        }

        public void setVehicleInfo(VehicleInfo vehicleInfo) {
            this.f13670d = vehicleInfo;
        }

        @Override // com.baidu.mapapi.search.core.RouteStep, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            int iOrdinal;
            super.writeToParcel(parcel, i11);
            parcel.writeParcelable(this.f13670d, 1);
            parcel.writeParcelable(this.f13671e, 1);
            parcel.writeParcelable(this.f13672f, 1);
            TransitRouteStepType transitRouteStepType = this.f13673g;
            if (transitRouteStepType == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = transitRouteStepType.ordinal();
            }
            parcel.writeInt(iOrdinal);
            parcel.writeString(this.f13674h);
            parcel.writeString(this.f13675i);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.route.TransitRouteLine$a */
    public static class C4943a implements Parcelable.Creator<TransitRouteLine> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TransitRouteLine createFromParcel(Parcel parcel) {
            return new TransitRouteLine(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TransitRouteLine[] newArray(int i11) {
            return new TransitRouteLine[i11];
        }
    }

    public TransitRouteLine() {
    }

    @Override // com.baidu.mapapi.search.core.RouteLine, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TransitRouteLine(Parcel parcel) {
        super(parcel);
        this.f13669h = (TaxiInfo) parcel.readParcelable(TaxiInfo.class.getClassLoader());
    }

    @Deprecated
    public TaxiInfo getTaxitInfo() {
        return this.f13669h;
    }

    public void setTaxitInfo(TaxiInfo taxiInfo) {
        this.f13669h = taxiInfo;
    }

    @Override // com.baidu.mapapi.search.core.RouteLine, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        super.setType(RouteLine.TYPE.TRANSITSTEP);
        super.writeToParcel(parcel, i11);
        parcel.writeParcelable(this.f13669h, 1);
    }
}
