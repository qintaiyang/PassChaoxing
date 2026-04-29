package com.baidu.mapapi.search.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.BusInfo;
import com.baidu.mapapi.search.core.CoachInfo;
import com.baidu.mapapi.search.core.PlaneInfo;
import com.baidu.mapapi.search.core.PriceInfo;
import com.baidu.mapapi.search.core.RouteLine;
import com.baidu.mapapi.search.core.RouteStep;
import com.baidu.mapapi.search.core.TrainInfo;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class MassTransitRouteLine extends RouteLine<TransitStep> implements Parcelable {
    public static final Parcelable.Creator<MassTransitRouteLine> CREATOR = new C4938a();

    /* renamed from: h */
    private String f13626h;

    /* renamed from: i */
    private double f13627i;

    /* renamed from: j */
    private List<PriceInfo> f13628j;

    /* renamed from: k */
    private List<List<TransitStep>> f13629k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class TransitStep extends RouteStep implements Parcelable {
        public static final Parcelable.Creator<TransitStep> CREATOR = new C4937a();

        /* renamed from: d */
        private List<TrafficCondition> f13630d;

        /* renamed from: e */
        private LatLng f13631e;

        /* renamed from: f */
        private LatLng f13632f;

        /* renamed from: g */
        private TrainInfo f13633g;

        /* renamed from: h */
        private PlaneInfo f13634h;

        /* renamed from: i */
        private CoachInfo f13635i;

        /* renamed from: j */
        private BusInfo f13636j;

        /* renamed from: k */
        private StepVehicleInfoType f13637k;

        /* renamed from: l */
        private String f13638l;

        /* renamed from: m */
        private String f13639m;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public enum StepVehicleInfoType {
            ESTEP_TRAIN(1),
            ESTEP_PLANE(2),
            ESTEP_BUS(3),
            ESTEP_DRIVING(4),
            ESTEP_WALK(5),
            ESTEP_COACH(6);


            /* renamed from: a */
            private int f13640a;

            public int getInt() {
                return this.f13640a;
            }

            StepVehicleInfoType(int i11) {
                this.f13640a = i11;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static class TrafficCondition implements Parcelable {
            public static final Parcelable.Creator<TrafficCondition> CREATOR = new C4936a();

            /* renamed from: a */
            private int f13641a;

            /* renamed from: b */
            private int f13642b;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.baidu.mapapi.search.route.MassTransitRouteLine$TransitStep$TrafficCondition$a */
            public static class C4936a implements Parcelable.Creator<TrafficCondition> {
                @Override // android.os.Parcelable.Creator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public TrafficCondition createFromParcel(Parcel parcel) {
                    return new TrafficCondition(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public TrafficCondition[] newArray(int i11) {
                    return new TrafficCondition[i11];
                }
            }

            public TrafficCondition() {
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public TrafficCondition(Parcel parcel) {
                this.f13641a = parcel.readInt();
                this.f13642b = parcel.readInt();
            }

            public int getTrafficGeoCnt() {
                return this.f13642b;
            }

            public int getTrafficStatus() {
                return this.f13641a;
            }

            public void setTrafficGeoCnt(int i11) {
                this.f13642b = i11;
            }

            public void setTrafficStatus(int i11) {
                this.f13641a = i11;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i11) {
                parcel.writeInt(this.f13641a);
                parcel.writeInt(this.f13642b);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.baidu.mapapi.search.route.MassTransitRouteLine$TransitStep$a */
        public static class C4937a implements Parcelable.Creator<TransitStep> {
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
            this.f13630d = parcel.createTypedArrayList(TrafficCondition.CREATOR);
            this.f13631e = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
            this.f13632f = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
            this.f13633g = (TrainInfo) parcel.readParcelable(TrainInfo.class.getClassLoader());
            this.f13634h = (PlaneInfo) parcel.readParcelable(PlaneInfo.class.getClassLoader());
            this.f13635i = (CoachInfo) parcel.readParcelable(CoachInfo.class.getClassLoader());
            this.f13636j = (BusInfo) parcel.readParcelable(BusInfo.class.getClassLoader());
            switch (parcel.readInt()) {
                case 1:
                    this.f13637k = StepVehicleInfoType.ESTEP_TRAIN;
                    break;
                case 2:
                    this.f13637k = StepVehicleInfoType.ESTEP_PLANE;
                    break;
                case 3:
                    this.f13637k = StepVehicleInfoType.ESTEP_BUS;
                    break;
                case 4:
                    this.f13637k = StepVehicleInfoType.ESTEP_DRIVING;
                    break;
                case 5:
                    this.f13637k = StepVehicleInfoType.ESTEP_WALK;
                    break;
                case 6:
                    this.f13637k = StepVehicleInfoType.ESTEP_COACH;
                    break;
            }
            this.f13638l = parcel.readString();
            this.f13639m = parcel.readString();
        }

        /* renamed from: a */
        private List<LatLng> m14667a(String str) {
            String[] strArrSplit;
            ArrayList arrayList = new ArrayList();
            String[] strArrSplit2 = str.split(";");
            if (strArrSplit2 != null) {
                for (String str2 : strArrSplit2) {
                    if (str2 != null && str2 != "" && (strArrSplit = str2.split(",")) != null && strArrSplit[1] != "" && strArrSplit[0] != "") {
                        LatLng latLng = new LatLng(Double.parseDouble(strArrSplit[1]), Double.parseDouble(strArrSplit[0]));
                        if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                            latLng = CoordTrans.baiduToGcj(latLng);
                        }
                        arrayList.add(latLng);
                    }
                }
            }
            return arrayList;
        }

        public BusInfo getBusInfo() {
            return this.f13636j;
        }

        public CoachInfo getCoachInfo() {
            return this.f13635i;
        }

        public LatLng getEndLocation() {
            return this.f13632f;
        }

        public String getInstructions() {
            return this.f13638l;
        }

        public PlaneInfo getPlaneInfo() {
            return this.f13634h;
        }

        public LatLng getStartLocation() {
            return this.f13631e;
        }

        public List<TrafficCondition> getTrafficConditions() {
            return this.f13630d;
        }

        public TrainInfo getTrainInfo() {
            return this.f13633g;
        }

        public StepVehicleInfoType getVehileType() {
            return this.f13637k;
        }

        @Override // com.baidu.mapapi.search.core.RouteStep
        public List<LatLng> getWayPoints() {
            if (this.mWayPoints == null) {
                this.mWayPoints = m14667a(this.f13639m);
            }
            return this.mWayPoints;
        }

        public void setBusInfo(BusInfo busInfo) {
            this.f13636j = busInfo;
        }

        public void setCoachInfo(CoachInfo coachInfo) {
            this.f13635i = coachInfo;
        }

        public void setEndLocation(LatLng latLng) {
            this.f13632f = latLng;
        }

        public void setInstructions(String str) {
            this.f13638l = str;
        }

        public void setPathString(String str) {
            this.f13639m = str;
        }

        public void setPlaneInfo(PlaneInfo planeInfo) {
            this.f13634h = planeInfo;
        }

        public void setStartLocation(LatLng latLng) {
            this.f13631e = latLng;
        }

        public void setTrafficConditions(List<TrafficCondition> list) {
            this.f13630d = list;
        }

        public void setTrainInfo(TrainInfo trainInfo) {
            this.f13633g = trainInfo;
        }

        public void setVehileType(StepVehicleInfoType stepVehicleInfoType) {
            this.f13637k = stepVehicleInfoType;
        }

        @Override // com.baidu.mapapi.search.core.RouteStep, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeTypedList(this.f13630d);
            parcel.writeParcelable(this.f13631e, i11);
            parcel.writeParcelable(this.f13632f, i11);
            parcel.writeParcelable(this.f13633g, i11);
            parcel.writeParcelable(this.f13634h, i11);
            parcel.writeParcelable(this.f13635i, i11);
            parcel.writeParcelable(this.f13636j, i11);
            parcel.writeInt(this.f13637k.getInt());
            parcel.writeString(this.f13638l);
            parcel.writeString(this.f13639m);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.route.MassTransitRouteLine$a */
    public static class C4938a implements Parcelable.Creator<MassTransitRouteLine> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MassTransitRouteLine createFromParcel(Parcel parcel) {
            return new MassTransitRouteLine(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MassTransitRouteLine[] newArray(int i11) {
            return new MassTransitRouteLine[i11];
        }
    }

    public MassTransitRouteLine() {
        this.f13629k = null;
    }

    @Override // com.baidu.mapapi.search.core.RouteLine, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getArriveTime() {
        return this.f13626h;
    }

    public List<List<TransitStep>> getNewSteps() {
        return this.f13629k;
    }

    public double getPrice() {
        return this.f13627i;
    }

    public List<PriceInfo> getPriceInfo() {
        return this.f13628j;
    }

    public void setArriveTime(String str) {
        this.f13626h = str;
    }

    public void setNewSteps(List<List<TransitStep>> list) {
        this.f13629k = list;
    }

    public void setPrice(double d11) {
        this.f13627i = d11;
    }

    public void setPriceInfo(List<PriceInfo> list) {
        this.f13628j = list;
    }

    public MassTransitRouteLine(Parcel parcel) {
        super(parcel);
        this.f13629k = null;
        int i11 = parcel.readInt();
        this.f13626h = parcel.readString();
        this.f13627i = parcel.readDouble();
        this.f13628j = parcel.createTypedArrayList(PriceInfo.CREATOR);
        if (i11 > 0) {
            this.f13629k = new ArrayList();
            for (int i12 = 0; i12 < i11; i12++) {
                this.f13629k.add(parcel.createTypedArrayList(TransitStep.CREATOR));
            }
        }
    }

    @Override // com.baidu.mapapi.search.core.RouteLine, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int size;
        super.writeToParcel(parcel, i11);
        List<List<TransitStep>> list = this.f13629k;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        parcel.writeInt(size);
        parcel.writeString(this.f13626h);
        parcel.writeDouble(this.f13627i);
        parcel.writeTypedList(this.f13628j);
        Iterator<List<TransitStep>> it = this.f13629k.iterator();
        while (it.hasNext()) {
            parcel.writeTypedList(it.next());
        }
    }
}
