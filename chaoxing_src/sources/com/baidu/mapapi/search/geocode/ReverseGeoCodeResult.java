package com.baidu.mapapi.search.geocode;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.PoiInfo;
import com.baidu.mapapi.search.core.SearchResult;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ReverseGeoCodeResult extends SearchResult {
    public static final Parcelable.Creator<ReverseGeoCodeResult> CREATOR = new C4920a();

    /* renamed from: a */
    private String f13524a;

    /* renamed from: b */
    private String f13525b;

    /* renamed from: c */
    private AddressComponent f13526c;

    /* renamed from: d */
    private LatLng f13527d;

    /* renamed from: e */
    private int f13528e;

    /* renamed from: f */
    private List<PoiInfo> f13529f;

    /* renamed from: g */
    private String f13530g;

    /* renamed from: h */
    private List<PoiRegionsInfo> f13531h;

    /* renamed from: i */
    private List<RoadInfo> f13532i;

    /* renamed from: j */
    private int f13533j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class AddressComponent implements Parcelable {
        public static final Parcelable.Creator<AddressComponent> CREATOR = new C4917a();
        public int adcode;
        public String city;
        public int cityLevel;
        public int countryCode;
        public String countryCodeIso;
        public String countryCodeIso2;
        public String countryName;
        public String direction;
        public String distance;
        public String district;
        public String province;
        public String street;
        public String streetNumber;
        public String town;
        public String townCode;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.baidu.mapapi.search.geocode.ReverseGeoCodeResult$AddressComponent$a */
        public static class C4917a implements Parcelable.Creator<AddressComponent> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public AddressComponent createFromParcel(Parcel parcel) {
                return new AddressComponent(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public AddressComponent[] newArray(int i11) {
                return new AddressComponent[i11];
            }
        }

        public AddressComponent() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public AddressComponent(Parcel parcel) {
            this.streetNumber = parcel.readString();
            this.street = parcel.readString();
            this.town = parcel.readString();
            this.district = parcel.readString();
            this.city = parcel.readString();
            this.province = parcel.readString();
            this.countryName = parcel.readString();
            this.countryCode = parcel.readInt();
            this.adcode = parcel.readInt();
            this.direction = parcel.readString();
            this.distance = parcel.readString();
            this.countryCodeIso = parcel.readString();
            this.countryCodeIso2 = parcel.readString();
            this.townCode = parcel.readString();
            this.cityLevel = parcel.readInt();
        }

        public String getDirection() {
            return this.direction;
        }

        public String getDistance() {
            return this.distance;
        }

        public String getTown() {
            return this.town;
        }

        public void setDirection(String str) {
            this.direction = str;
        }

        public void setDistance(String str) {
            this.distance = str;
        }

        public void setTown(String str) {
            this.town = str;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeString(this.streetNumber);
            parcel.writeString(this.street);
            parcel.writeString(this.town);
            parcel.writeString(this.district);
            parcel.writeString(this.city);
            parcel.writeString(this.province);
            parcel.writeString(this.countryName);
            parcel.writeInt(this.countryCode);
            parcel.writeInt(this.adcode);
            parcel.writeString(this.direction);
            parcel.writeString(this.distance);
            parcel.writeString(this.countryCodeIso);
            parcel.writeString(this.countryCodeIso2);
            parcel.writeString(this.townCode);
            parcel.writeInt(this.cityLevel);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class PoiRegionsInfo implements Parcelable {
        public static final Parcelable.Creator<PoiRegionsInfo> CREATOR = new C4918a();
        public String directionDesc;
        public String regionName;
        public String regionTag;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.baidu.mapapi.search.geocode.ReverseGeoCodeResult$PoiRegionsInfo$a */
        public static class C4918a implements Parcelable.Creator<PoiRegionsInfo> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public PoiRegionsInfo createFromParcel(Parcel parcel) {
                return new PoiRegionsInfo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public PoiRegionsInfo[] newArray(int i11) {
                return new PoiRegionsInfo[i11];
            }
        }

        public PoiRegionsInfo() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public PoiRegionsInfo(Parcel parcel) {
            this.directionDesc = parcel.readString();
            this.regionName = parcel.readString();
            this.regionTag = parcel.readString();
        }

        public String getDirectionDesc() {
            return this.directionDesc;
        }

        public String getRegionName() {
            return this.regionName;
        }

        public String getRegionTag() {
            return this.regionTag;
        }

        public void setDirectionDesc(String str) {
            this.directionDesc = str;
        }

        public void setRegionName(String str) {
            this.regionName = str;
        }

        public void setRegionTag(String str) {
            this.regionTag = str;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeString(this.directionDesc);
            parcel.writeString(this.regionName);
            parcel.writeString(this.regionTag);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class RoadInfo implements Parcelable {
        public static final Parcelable.Creator<RoadInfo> CREATOR = new C4919a();
        public String distance;
        public String name;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.baidu.mapapi.search.geocode.ReverseGeoCodeResult$RoadInfo$a */
        public static class C4919a implements Parcelable.Creator<RoadInfo> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public RoadInfo createFromParcel(Parcel parcel) {
                return new RoadInfo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public RoadInfo[] newArray(int i11) {
                return new RoadInfo[i11];
            }
        }

        public RoadInfo() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public RoadInfo(Parcel parcel) {
            this.name = parcel.readString();
            this.distance = parcel.readString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeString(this.name);
            parcel.writeString(this.distance);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.geocode.ReverseGeoCodeResult$a */
    public static class C4920a implements Parcelable.Creator<ReverseGeoCodeResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ReverseGeoCodeResult createFromParcel(Parcel parcel) {
            return new ReverseGeoCodeResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ReverseGeoCodeResult[] newArray(int i11) {
            return new ReverseGeoCodeResult[i11];
        }
    }

    public ReverseGeoCodeResult() {
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ReverseGeoCodeResult(Parcel parcel) {
        super(parcel);
        this.f13524a = parcel.readString();
        this.f13525b = parcel.readString();
        this.f13526c = (AddressComponent) parcel.readParcelable(AddressComponent.class.getClassLoader());
        this.f13527d = (LatLng) parcel.readValue(LatLng.class.getClassLoader());
        this.f13529f = parcel.createTypedArrayList(PoiInfo.CREATOR);
        this.f13530g = parcel.readString();
        this.f13531h = parcel.createTypedArrayList(PoiRegionsInfo.CREATOR);
        this.f13532i = parcel.createTypedArrayList(RoadInfo.CREATOR);
    }

    public int getAdcode() {
        return this.f13533j;
    }

    public String getAddress() {
        return this.f13525b;
    }

    public AddressComponent getAddressDetail() {
        return this.f13526c;
    }

    public String getBusinessCircle() {
        return this.f13524a;
    }

    public int getCityCode() {
        return this.f13528e;
    }

    public LatLng getLocation() {
        return this.f13527d;
    }

    public List<PoiInfo> getPoiList() {
        return this.f13529f;
    }

    public List<PoiRegionsInfo> getPoiRegionsInfoList() {
        return this.f13531h;
    }

    public List<RoadInfo> getRoadInfoList() {
        return this.f13532i;
    }

    public String getSematicDescription() {
        return this.f13530g;
    }

    public void setAdcode(int i11) {
        this.f13533j = i11;
    }

    public void setAddress(String str) {
        this.f13525b = str;
    }

    public void setAddressDetail(AddressComponent addressComponent) {
        this.f13526c = addressComponent;
    }

    public void setBusinessCircle(String str) {
        this.f13524a = str;
    }

    public void setCityCode(int i11) {
        this.f13528e = i11;
    }

    public void setLocation(LatLng latLng) {
        this.f13527d = latLng;
    }

    public void setPoiList(List<PoiInfo> list) {
        this.f13529f = list;
    }

    public void setPoiRegionsInfoList(List<PoiRegionsInfo> list) {
        this.f13531h = list;
    }

    public void setRoadInfoList(List<RoadInfo> list) {
        this.f13532i = list;
    }

    public void setSematicDescription(String str) {
        this.f13530g = str;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("ReverseGeoCodeResult: \n");
        stringBuffer.append("businessCircle = ");
        stringBuffer.append(this.f13524a);
        stringBuffer.append("; address = ");
        stringBuffer.append(this.f13525b);
        stringBuffer.append("; location = ");
        stringBuffer.append(this.f13527d);
        stringBuffer.append("; sematicDescription = ");
        stringBuffer.append(this.f13530g);
        if (this.f13526c != null) {
            stringBuffer.append("\n#AddressComponent Info BEGIN# \n");
            stringBuffer.append("streetNumber = ");
            stringBuffer.append(this.f13526c.streetNumber);
            stringBuffer.append("; street = ");
            stringBuffer.append(this.f13526c.street);
            stringBuffer.append("; town = ");
            stringBuffer.append(this.f13526c.town);
            stringBuffer.append("; district = ");
            stringBuffer.append(this.f13526c.district);
            stringBuffer.append("; city = ");
            stringBuffer.append(this.f13526c.city);
            stringBuffer.append("; province = ");
            stringBuffer.append(this.f13526c.province);
            stringBuffer.append("; countryName = ");
            stringBuffer.append(this.f13526c.countryName);
            stringBuffer.append("; countryCode = ");
            stringBuffer.append(this.f13526c.countryCode);
            stringBuffer.append("; adcode = ");
            stringBuffer.append(this.f13526c.adcode);
            stringBuffer.append("; direction = ");
            stringBuffer.append(this.f13526c.direction);
            stringBuffer.append("; distance = ");
            stringBuffer.append(this.f13526c.distance);
            stringBuffer.append("; countryCodeIso = ");
            stringBuffer.append(this.f13526c.countryCodeIso);
            stringBuffer.append("; countryCodeIso2 = ");
            stringBuffer.append(this.f13526c.countryCodeIso2);
            stringBuffer.append("; townCode = ");
            stringBuffer.append(this.f13526c.townCode);
            stringBuffer.append("; cityLevel = ");
            stringBuffer.append(this.f13526c.cityLevel);
            stringBuffer.append("\n#AddressComponent Info END# \n");
        }
        List<PoiRegionsInfo> list = this.f13531h;
        if (list != null && !list.isEmpty()) {
            stringBuffer.append("\n#PoiRegions Info  BEGIN#");
            for (int i11 = 0; i11 < this.f13531h.size(); i11++) {
                PoiRegionsInfo poiRegionsInfo = this.f13531h.get(i11);
                if (poiRegionsInfo != null) {
                    stringBuffer.append("\ndirectionDesc = ");
                    stringBuffer.append(poiRegionsInfo.getDirectionDesc());
                    stringBuffer.append("; regionName = ");
                    stringBuffer.append(poiRegionsInfo.getRegionName());
                    stringBuffer.append("; regionTag = ");
                    stringBuffer.append(poiRegionsInfo.getRegionTag());
                }
            }
            stringBuffer.append("\n#PoiRegions Info  END# \n");
        }
        List<PoiInfo> list2 = this.f13529f;
        if (list2 != null && !list2.isEmpty()) {
            stringBuffer.append("\n #PoiList Info  BEGIN#");
            for (int i12 = 0; i12 < this.f13529f.size(); i12++) {
                PoiInfo poiInfo = this.f13529f.get(i12);
                if (poiInfo != null) {
                    stringBuffer.append("\n address = ");
                    stringBuffer.append(poiInfo.getAddress());
                    stringBuffer.append("; phoneNumber = ");
                    stringBuffer.append(poiInfo.getPhoneNum());
                    stringBuffer.append("; uid = ");
                    stringBuffer.append(poiInfo.getUid());
                    stringBuffer.append("; postCode = ");
                    stringBuffer.append(poiInfo.getPostCode());
                    stringBuffer.append("; name = ");
                    stringBuffer.append(poiInfo.getName());
                    stringBuffer.append("; location = ");
                    stringBuffer.append(poiInfo.getLocation());
                    stringBuffer.append("; city = ");
                    stringBuffer.append(poiInfo.getCity());
                    stringBuffer.append("; direction = ");
                    stringBuffer.append(poiInfo.getDirection());
                    stringBuffer.append("; distance = ");
                    stringBuffer.append(poiInfo.getDistance());
                    if (poiInfo.getParentPoi() != null) {
                        stringBuffer.append("\n parentPoiAddress = ");
                        stringBuffer.append(poiInfo.getParentPoi().getParentPoiAddress());
                        stringBuffer.append("; parentPoiDirection = ");
                        stringBuffer.append(poiInfo.getParentPoi().getParentPoiDirection());
                        stringBuffer.append("; parentPoiDistance = ");
                        stringBuffer.append(poiInfo.getParentPoi().getParentPoiDistance());
                        stringBuffer.append("; parentPoiName = ");
                        stringBuffer.append(poiInfo.getParentPoi().getParentPoiName());
                        stringBuffer.append("; parentPoiTag = ");
                        stringBuffer.append(poiInfo.getParentPoi().getParentPoiTag());
                        stringBuffer.append("; parentPoiUid = ");
                        stringBuffer.append(poiInfo.getParentPoi().getParentPoiUid());
                        stringBuffer.append("; parentPoiLocation = ");
                        stringBuffer.append(poiInfo.getParentPoi().getParentPoiLocation());
                    }
                }
            }
            stringBuffer.append("\n #PoiList Info  END# \n");
        }
        List<RoadInfo> list3 = this.f13532i;
        if (list3 != null && !list3.isEmpty()) {
            stringBuffer.append("\n #RoadInfoList Info  BEGIN#");
            for (int i13 = 0; i13 < this.f13532i.size(); i13++) {
                RoadInfo roadInfo = this.f13532i.get(i13);
                if (roadInfo != null) {
                    stringBuffer.append("; name = ");
                    stringBuffer.append(roadInfo.name);
                    stringBuffer.append("; distance = ");
                    stringBuffer.append(roadInfo.distance);
                }
            }
            stringBuffer.append("\n #RoadInfoList Info  END# \n");
        }
        return stringBuffer.toString();
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeString(this.f13524a);
        parcel.writeString(this.f13525b);
        parcel.writeParcelable(this.f13526c, 0);
        parcel.writeValue(this.f13527d);
        parcel.writeTypedList(this.f13529f);
        parcel.writeString(this.f13530g);
        parcel.writeTypedList(this.f13531h);
        parcel.writeTypedList(this.f13532i);
    }
}
